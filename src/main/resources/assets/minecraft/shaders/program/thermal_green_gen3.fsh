#version 120

uniform sampler2D DiffuseSampler;
uniform float ThermalTime;

varying vec2 texCoord;
varying vec2 oneTexel;

float noise(vec2 p) {
    return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453);
}

void main() {
    float wave = sin(texCoord.y * 52.0 + ThermalTime * 1.5) * 0.00075;
    vec2 sampleCoord = vec2(clamp(texCoord.x + wave, 0.0, 1.0), texCoord.y);
    vec4 centerColor = texture2D(DiffuseSampler, sampleCoord) * 0.82;
    centerColor += texture2D(DiffuseSampler, sampleCoord + vec2(oneTexel.x * 1.0, 0.0)) * 0.09;
    centerColor += texture2D(DiffuseSampler, sampleCoord - vec2(oneTexel.x * 1.0, 0.0)) * 0.09;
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
        gl_FragColor = vec4(0.25, 1.0, 0.25, centerColor.a);
    } else {
        float gray = dot(centerColor.rgb, vec3(0.299, 0.587, 0.114));
        float green = gray * 0.42;
        float grain = (noise(floor(texCoord * vec2(420.0, 240.0)) + floor(ThermalTime * 3.0)) - 0.5) * 0.011;
        float scanline = sin(texCoord.y * 760.0 + ThermalTime * 4.0) * 0.004;
        green = clamp(green + grain + scanline, 0.0, 1.0);
        gl_FragColor = vec4(0.0, green, 0.0, centerColor.a);
    }
}
