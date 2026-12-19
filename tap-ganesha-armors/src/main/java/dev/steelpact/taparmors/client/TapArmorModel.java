package dev.steelpact.taparmors.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

import java.util.List;

public class TapArmorModel extends HumanoidModel<LivingEntity> {
    private final String meshId;
    private final float modelScale;
    private final float tintR;
    private final float tintG;
    private final float tintB;

    public TapArmorModel(String meshId, float modelScale, int colorRgb) {
        super(HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F).getRoot().bake(64, 32));
        this.meshId = meshId;
        this.modelScale = modelScale <= 0.001F ? 1.0F : modelScale;
        this.tintR = ((colorRgb >> 16) & 0xFF) / 255.0F;
        this.tintG = ((colorRgb >> 8) & 0xFF) / 255.0F;
        this.tintB = (colorRgb & 0xFF) / 255.0F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float r, float g, float b, float a) {
        TapMesh mesh = TapMeshLoader.get(meshId);
        if (mesh == null) {
            super.renderToBuffer(poseStack, buffer, packedLight, packedOverlay, r * tintR, g * tintG, b * tintB, a);
            return;
        }

        float fr = r * tintR;
        float fg = g * tintG;
        float fb = b * tintB;

        poseStack.pushPose();
        if (modelScale != 1.0F) {
            poseStack.scale(modelScale, modelScale, modelScale);
        }

        boolean singleArmOnly = !this.body.visible && !this.head.visible
            && !this.leftLeg.visible && !this.rightLeg.visible
            && (this.leftArm.visible ^ this.rightArm.visible);

        if (singleArmOnly) {
            if (this.leftArm.visible) {
                renderPart(poseStack, buffer, mesh.parts[TapMesh.PART_LEFT_ARM], this.leftArm, packedLight, packedOverlay, fr, fg, fb, a, true);
            } else {
                renderPart(poseStack, buffer, mesh.parts[TapMesh.PART_RIGHT_ARM], this.rightArm, packedLight, packedOverlay, fr, fg, fb, a, true);
            }
        } else {
            // Full uniform meshes pack torso, arms, legs & boots together on CHEST/LEGS slots.
            // Ignore HumanoidArmorLayer slot-visibility flags on head/body/legs so pants & shoes
            // never disappear, while still respecting leftArm/rightArm visibility so FPP sleeves hide.
            renderPart(poseStack, buffer, mesh.parts[TapMesh.PART_HEAD], this.head, packedLight, packedOverlay, fr, fg, fb, a, false);
            renderPart(poseStack, buffer, mesh.parts[TapMesh.PART_BODY], this.body, packedLight, packedOverlay, fr, fg, fb, a, false);
            renderPart(poseStack, buffer, mesh.parts[TapMesh.PART_LEFT_ARM], this.leftArm, packedLight, packedOverlay, fr, fg, fb, a, true);
            renderPart(poseStack, buffer, mesh.parts[TapMesh.PART_RIGHT_ARM], this.rightArm, packedLight, packedOverlay, fr, fg, fb, a, true);
            renderPart(poseStack, buffer, mesh.parts[TapMesh.PART_LEFT_LEG], this.leftLeg, packedLight, packedOverlay, fr, fg, fb, a, false);
            renderPart(poseStack, buffer, mesh.parts[TapMesh.PART_RIGHT_LEG], this.rightLeg, packedLight, packedOverlay, fr, fg, fb, a, false);

            if (!mesh.parts[TapMesh.PART_SKIRT_FRONT].isEmpty()) {
                renderSkirt(poseStack, buffer, mesh.parts[TapMesh.PART_SKIRT_FRONT],
                    Math.min(this.leftLeg.xRot, this.rightLeg.xRot), packedLight, packedOverlay, fr, fg, fb, a);
            }
            if (!mesh.parts[TapMesh.PART_SKIRT_REAR].isEmpty()) {
                renderSkirt(poseStack, buffer, mesh.parts[TapMesh.PART_SKIRT_REAR],
                    Math.max(this.leftLeg.xRot, this.rightLeg.xRot), packedLight, packedOverlay, fr, fg, fb, a);
            }
        }

        poseStack.popPose();
    }

    private void renderPart(PoseStack poseStack, VertexConsumer buffer, List<TapMesh.Quad> quads, ModelPart part,
                            int packedLight, int packedOverlay, float r, float g, float b, float a, boolean respectVisibility) {
        if ((respectVisibility && !part.visible) || quads.isEmpty()) return;
        poseStack.pushPose();
        poseStack.translate(part.x / 16.0F / modelScale, part.y / 16.0F / modelScale, part.z / 16.0F / modelScale);
        if (part.zRot != 0.0F) poseStack.mulPose(Axis.ZP.rotation(part.zRot));
        if (part.yRot != 0.0F) poseStack.mulPose(Axis.YP.rotation(part.yRot));
        if (part.xRot != 0.0F) poseStack.mulPose(Axis.XP.rotation(part.xRot));
        emitQuads(poseStack, buffer, quads, packedLight, packedOverlay, r, g, b, a);
        poseStack.popPose();
    }

    private void renderSkirt(PoseStack poseStack, VertexConsumer buffer, List<TapMesh.Quad> quads, float xRot,
                             int packedLight, int packedOverlay, float r, float g, float b, float a) {
        poseStack.pushPose();
        float midX = (this.leftLeg.x + this.rightLeg.x) * 0.5F / 16.0F / modelScale;
        float midY = (this.leftLeg.y + this.rightLeg.y) * 0.5F / 16.0F / modelScale;
        float midZ = (this.leftLeg.z + this.rightLeg.z) * 0.5F / 16.0F / modelScale;
        poseStack.translate(midX, midY, midZ);
        if (this.leftLeg.zRot != 0.0F) poseStack.mulPose(Axis.ZP.rotation(this.leftLeg.zRot));
        if (this.leftLeg.yRot != 0.0F) poseStack.mulPose(Axis.YP.rotation(this.leftLeg.yRot));
        if (xRot != 0.0F) poseStack.mulPose(Axis.XP.rotation(xRot));
        emitQuads(poseStack, buffer, quads, packedLight, packedOverlay, r, g, b, a);
        poseStack.popPose();
    }

    public static void emitQuads(PoseStack poseStack, VertexConsumer buffer, List<TapMesh.Quad> quads,
                                  int packedLight, int packedOverlay, float r, float g, float b, float a) {
        PoseStack.Pose pose = poseStack.last();
        Matrix4f mat = pose.pose();
        Matrix3f nrm = pose.normal();
        for (TapMesh.Quad q : quads) {
            for (int i = 0; i < 4; i++) {
                buffer.vertex(mat, q.vx[i], q.vy[i], q.vz[i])
                      .color(r, g, b, a)
                      .uv(q.vu[i], q.vv[i])
                      .overlayCoords(packedOverlay)
                      .uv2(packedLight)
                      .normal(nrm, q.nx, q.ny, q.nz)
                      .endVertex();
            }
        }
    }
}
