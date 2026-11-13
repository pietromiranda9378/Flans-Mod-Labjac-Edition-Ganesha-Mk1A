#version 120

uniform sampler2D DiffuseSampler;
uniform float ThermalTime;

varying vec2 texCoord;
varying vec2 oneTexel;

float noise(vec2 p) {
    return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453);
}

void main() {
    float rowNoise = noise(vec2(floor(texCoord.y * 160.0), floor(ThermalTime * 3.0)));
    float blockNoise = noise(floor(texCoord * vec2(160.0, 90.0)) + floor(ThermalTime * 4.0));
    float wave = sin(texCoord.y * 44.0 + texCoord.x * 8.0 + ThermalTime * 2.0) * 0.002;
    float smear = wave + (rowNoise - 0.5) * 0.0025 + (blockNoise - 0.5) * 0.0014;
    vec2 sampleCoord = vec2(clamp(texCoord.x + smear, 0.0, 1.0), texCoord.y);
    vec4 centerColor = texture2D(DiffuseSampler, sampleCoord);
    float brightness = (centerColor.r + centerColor.g + centerColor.b) / 3.0;
    float maxChannel = max(max(centerColor.r, centerColor.g), centerColor.b);
    float minChannel = min(min(centerColor.r, centerColor.g), centerColor.b);
    float saturation = maxChannel - minChannel;
    // Rain and other late translucent passes blend toward neutral after the
    // thermal mask is drawn. Detect the marker by its red/blue chroma margin
    // so that neutral blending cannot erase a hot target classification.
    bool isTargetViolet = centerColor.r > 0.55 && centerColor.b > 0.55 &&
                         centerColor.r - centerColor.g > 0.12 &&
                         centerColor.b - centerColor.g > 0.12;
    if (isTargetViolet) {
        float hotNoise = (blockNoise - 0.5) * 0.025;
        gl_FragColor = vec4(0.25, clamp(0.98 + hotNoise, 0.0, 1.0), 0.25, centerColor.a);
    } else {
        float green = dot(centerColor.rgb, vec3(0.299, 0.587, 0.114)) * 0.38;
        float grain = (blockNoise - 0.5) * 0.034;
        float scanline = sin(texCoord.y * 680.0 + ThermalTime * 6.0) * 0.014;
        float dropout = step(0.996, rowNoise) * -0.018;
        green = clamp(green + grain + scanline + dropout, 0.0, 1.0);
        gl_FragColor = vec4(0.0, green, 0.0, centerColor.a);
    }
}
