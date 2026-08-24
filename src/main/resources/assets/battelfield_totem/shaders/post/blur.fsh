#version 330

#moj_import <minecraft:globals.glsl>

uniform sampler2D inSampler;

layout(std140) uniform SamplerInfo {
    vec2 outSize;
    vec2 inSize;
};

layout(std140) uniform BlurConfig {
    float radius;
};

in vec2 texCoord;
out vec4 fragColor;

void main() {
    vec2 oneTexel = 1.0 / inSize;
    vec4 sum = vec4(0.0);
    float count = 0.0;

    for (float x = -radius; x <= radius; x++) {
        for (float y = -radius; y <= radius; y++) {
            sum += texture(inSampler, texCoord + vec2(x,y) * oneTexel);
            count++;
        }
    }

    fragColor = sum / count;
}