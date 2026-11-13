#version 120

uniform sampler2D DiffuseSampler;
uniform float ThermalTime;

varying vec2 texCoord;

float noise(vec2 p) {
    return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453);
}

void main() {
    float wobble = sin(texCoord.y * 90.0 + ThermalTime * 3.0) * 0.0004;
    vec2 sampleCoord = vec2(clamp(texCoord.x + wobble, 0.0, 1.0), texCoord.y);
    vec3 color = texture2D(DiffuseSampler, sampleCoord).rgb;
    float scanline = sin(texCoord.y * 720.0 + ThermalTime * 4.0) * 0.010;
    float grain = (noise(floor(texCoord * vec2(640.0, 360.0)) + floor(ThermalTime * 30.0)) - 0.5) * 0.012;
    float edge = length(texCoord - vec2(0.5)) * 1.414;
    float vignette = 1.0 - smoothstep(0.55, 1.0, edge) * 0.08;
    color = (color - 0.5) * 1.03 + 0.5;
    color = clamp((color + scanline + grain) * vignette, 0.0, 1.0);
    gl_FragColor = vec4(color, 1.0);
}
