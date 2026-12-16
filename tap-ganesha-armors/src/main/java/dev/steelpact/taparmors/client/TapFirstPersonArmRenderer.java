package dev.steelpact.taparmors.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.steelpact.taparmors.TapArmorDefinition;
import dev.steelpact.taparmors.TapArmorItem;
import dev.steelpact.taparmors.TapArmorsMod;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.event.RenderArmEvent;
import net.minecraftforge.common.MinecraftForge;

import java.util.List;

public class TapFirstPersonArmRenderer {
    public static void register() {
        MinecraftForge.EVENT_BUS.addListener(TapFirstPersonArmRenderer::onRenderArm);
    }

    private static void onRenderArm(RenderArmEvent event) {
        AbstractClientPlayer player = event.getPlayer();
        if (player == null) return;
        if (isHoldingFirearm(player)) return;

        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        if (!(chest.getItem() instanceof TapArmorItem tapItem)) return;

        TapArmorDefinition def = tapItem.getDefinition();
        if (def == null || def.meshId == null || def.meshId.isEmpty()) return;

        TapMesh mesh = TapMeshLoader.get(def.meshId);
        if (mesh == null) return;

        List<TapMesh.Quad> quads = (event.getArm() == HumanoidArm.LEFT)
            ? mesh.parts[TapMesh.PART_LEFT_ARM]
            : mesh.parts[TapMesh.PART_RIGHT_ARM];
        if (quads == null || quads.isEmpty()) return;

        boolean slim = "slim".equals(player.getModelName());
        float ax = (event.getArm() == HumanoidArm.LEFT) ? 5.0F : -5.0F;
        float ay = slim ? 2.5F : 2.0F;

        float r = ((def.colorRgb >> 16) & 0xFF) / 255.0F;
        float g = ((def.colorRgb >> 8) & 0xFF) / 255.0F;
        float b = (def.colorRgb & 0xFF) / 255.0F;
        float scale = def.modelScale <= 0.001F ? 1.0F : def.modelScale;

        ResourceLocation tex = ResourceLocation.fromNamespaceAndPath(
            TapArmorsMod.MOD_ID,
            "textures/armor/" + def.textureId + ".png"
        );
        VertexConsumer vc = event.getMultiBufferSource().getBuffer(RenderType.armorCutoutNoCull(tex));

        PoseStack poseStack = event.getPoseStack();
        poseStack.pushPose();
        poseStack.translate(ax / 16.0F, ay / 16.0F, 0.0F);
        if (scale != 1.0F) {
            poseStack.scale(scale, scale, scale);
        }
        TapArmorModel.emitQuads(poseStack, vc, quads, event.getPackedLight(), OverlayTexture.NO_OVERLAY, r, g, b, 1.0F);
        poseStack.popPose();
    }

    private static boolean isHoldingFirearm(AbstractClientPlayer player) {
        return isFirearmStack(player.getMainHandItem()) || isFirearmStack(player.getOffhandItem());
    }

    private static boolean isFirearmStack(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return false;
        Class<?> cls = stack.getItem().getClass();
        if (cls.getName().startsWith("com.atsuishio.superbwarfare.item.gun.")) {
            return true;
        }
        return implementsInterface(cls, "com.tacz.guns.api.item.IGun");
    }

    private static boolean implementsInterface(Class<?> cls, String targetName) {
        for (Class<?> cur = cls; cur != null; cur = cur.getSuperclass()) {
            for (Class<?> iface : cur.getInterfaces()) {
                if (targetName.equals(iface.getName()) || implementsInterface(iface, targetName)) {
                    return true;
                }
            }
        }
        return false;
    }
}
