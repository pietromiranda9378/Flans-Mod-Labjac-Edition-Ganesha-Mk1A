#version 120

uniform sampler2D DiffuseSampler;
uniform float ThermalTime;

varying vec2 texCoord;

float noise(vec2 p) {
    return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453);
}

void main() {
    vec2 cell = floor(texCoord * vec2(820.0, 460.0));
    float snow = noise(cell + floor(ThermalTime * 95.0));
    float band = noise(vec2(floor(texCoord.y * 160.0), floor(ThermalTime * 18.0)));
    float staticValue = mix(snow, band, 0.32);
    gl_FragColor = vec4(vec3(staticValue), 1.0);
}
