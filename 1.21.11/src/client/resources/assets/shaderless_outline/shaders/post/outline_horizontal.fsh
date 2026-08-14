#version 330

uniform sampler2D InSampler;
layout(std140) uniform SamplerInfo { vec2 OutSize; vec2 InSize; };
layout(std140) uniform OutlineConfig { float Radius; };
in vec2 texCoord;
out vec4 fragColor;

void consider(vec4 sampleColor, float distance, inout float bestDistance, inout vec3 bestColor) {
    if (sampleColor.a > 0.01 && distance < bestDistance) {
        bestDistance = distance;
        bestColor = sampleColor.rgb;
    }
}

void main() {
    vec2 oneTexel = 1.0 / InSize;
    float bestDistance = Radius + 1.0;
    vec3 bestColor = vec3(0.0);
    consider(texture(InSampler, texCoord), 0.0, bestDistance, bestColor);

    for (int i = 1; i <= 10; ++i) {
        if (float(i) > Radius) break;
        vec2 offset = vec2(oneTexel.x * float(i), 0.0);
        consider(texture(InSampler, texCoord + offset), float(i), bestDistance, bestColor);
        consider(texture(InSampler, texCoord - offset), float(i), bestDistance, bestColor);
    }

    float encodedDistance = bestDistance <= Radius ? 1.0 - bestDistance / (Radius + 1.0) : 0.0;
    fragColor = vec4(bestColor, encodedDistance);
}
