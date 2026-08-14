#version 150

uniform sampler2D InSampler;
uniform float Radius;
in vec2 texCoord;
in vec2 oneTexel;
out vec4 fragColor;

void consider(vec4 sampleColor, float verticalDistance, inout float bestDistanceSquared, inout vec3 bestColor) {
    if (sampleColor.a > 0.0) {
        float horizontalDistance = (1.0 - sampleColor.a) * (Radius + 1.0);
        float distanceSquared = horizontalDistance * horizontalDistance + verticalDistance * verticalDistance;
        if (distanceSquared < bestDistanceSquared) {
            bestDistanceSquared = distanceSquared;
            bestColor = sampleColor.rgb;
        }
    }
}

void main() {
    vec4 center = texture(InSampler, texCoord);
    bool insideOriginalMask = center.a > 0.999;
    float bestDistanceSquared = (Radius + 1.0) * (Radius + 1.0);
    vec3 bestColor = vec3(0.0);
    consider(center, 0.0, bestDistanceSquared, bestColor);

    for (int i = 1; i <= 10; ++i) {
        if (float(i) > Radius) break;
        vec2 offset = vec2(0.0, oneTexel.y * float(i));
        consider(texture(InSampler, texCoord + offset), float(i), bestDistanceSquared, bestColor);
        consider(texture(InSampler, texCoord - offset), float(i), bestDistanceSquared, bestColor);
    }

    float edge = !insideOriginalMask && bestDistanceSquared <= Radius * Radius + 0.01 ? 1.0 : 0.0;
    fragColor = vec4(bestColor, edge);
}
