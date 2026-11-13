/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.Vec3
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.model.RenderGun;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.EntityGuidanceWire;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.vector.Vector3f;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public class RenderGuidanceWire
extends Render {
    private static final ResourceLocation ENDPOINT_TEXTURE = new ResourceLocation("flansmod", "particle/trail.png");
    private static final double ORIGIN_SIDE_OFFSET = 0.1;
    private static final double PROJECTILE_REAR_OFFSET = 0.24;
    private static final double BEACON_CORE_RADIUS = 0.15;
    private static final double BEACON_GLOW_RADIUS = 0.62;
    private static final double BEACON_TAIL_STEP = 0.19;
    private static final int BEACON_SEGMENTS = 16;
    private static final int CABLE_FADE_TICKS = 40;

    public RenderGuidanceWire() {
        this.field_76989_e = 0.0f;
    }

    public void func_76986_a(Entity entity, double x, double y, double z, float yaw, float partialTicks) {
        double ownerZ;
        double ownerY;
        double ownerX;
        Vec3 gunOrigin;
        if (!(entity instanceof EntityGuidanceWire)) {
            return;
        }
        EntityGuidanceWire wire = (EntityGuidanceWire)entity;
        Entity ownerEntity = wire.getWireOwner();
        EntityPlayer owner = ownerEntity instanceof EntityPlayer ? (EntityPlayer)ownerEntity : null;
        double targetX = wire.field_70169_q + (wire.field_70165_t - wire.field_70169_q) * (double)partialTicks;
        double targetY = wire.field_70167_r + (wire.field_70163_u - wire.field_70167_r) * (double)partialTicks;
        double targetZ = wire.field_70166_s + (wire.field_70161_v - wire.field_70166_s) * (double)partialTicks;
        Entity projectile = wire.getWiredProjectile();
        if (projectile != null && !projectile.field_70128_L && projectile.field_70170_p == wire.field_70170_p) {
            double projectileX = projectile.field_70169_q + (projectile.field_70165_t - projectile.field_70169_q) * (double)partialTicks;
            double projectileY = projectile.field_70167_r + (projectile.field_70163_u - projectile.field_70167_r) * (double)partialTicks;
            double projectileZ = projectile.field_70166_s + (projectile.field_70161_v - projectile.field_70166_s) * (double)partialTicks;
            if (Double.isFinite(projectileX) && Double.isFinite(projectileY) && Double.isFinite(projectileZ)) {
                targetX = projectileX;
                targetY = projectileY;
                targetZ = projectileZ;
            }
        }
        double renderX = x + targetX - (wire.field_70169_q + (wire.field_70165_t - wire.field_70169_q) * (double)partialTicks);
        double renderY = y + targetY - (wire.field_70167_r + (wire.field_70163_u - wire.field_70167_r) * (double)partialTicks);
        double renderZ = z + targetZ - (wire.field_70166_s + (wire.field_70161_v - wire.field_70166_s) * (double)partialTicks);
        Vec3 mountedOrigin = wire.getMountedWireOrigin(partialTicks);
        boolean usingGunOrigin = false;
        Vec3 vec3 = gunOrigin = owner == null ? null : this.getFirstPersonGunOrigin(owner, partialTicks);
        if (gunOrigin != null) {
            ownerX = gunOrigin.field_72450_a;
            ownerY = gunOrigin.field_72448_b;
            ownerZ = gunOrigin.field_72449_c;
            usingGunOrigin = true;
        } else if (mountedOrigin != null) {
            ownerX = mountedOrigin.field_72450_a;
            ownerY = mountedOrigin.field_72448_b;
            ownerZ = mountedOrigin.field_72449_c;
        } else if (owner != null) {
            Vec3 fallbackOrigin = this.getLegacyWireOrigin(owner, partialTicks);
            ownerX = fallbackOrigin.field_72450_a;
            ownerY = fallbackOrigin.field_72448_b;
            ownerZ = fallbackOrigin.field_72449_c;
        } else {
            List<EntityGuidanceWire.CablePoint> points = wire.getCablePoints();
            if (points.isEmpty()) {
                return;
            }
            ownerX = points.get((int)0).x;
            ownerY = points.get((int)0).y;
            ownerZ = points.get((int)0).z;
        }
        Vec3 travelDirection = wire.getRenderTravelDirection();
        if (travelDirection == null) {
            travelDirection = Vec3.func_72443_a((double)0.0, (double)0.0, (double)1.0);
        }
        Vec3 side = this.getProjectileSide(travelDirection);
        if (!usingGunOrigin) {
            ownerX += side.field_72450_a * 0.1;
            ownerY += side.field_72448_b * 0.1;
            ownerZ += side.field_72449_c * 0.1;
        }
        double lineTargetX = renderX - travelDirection.field_72450_a * 0.24;
        double lineTargetY = renderY - travelDirection.field_72448_b * 0.24;
        double lineTargetZ = renderZ - travelDirection.field_72449_c * 0.24;
        if (wire.isCableLive()) {
            this.drawGuidanceBeacon(lineTargetX, lineTargetY, lineTargetZ, travelDirection);
        }
        GL11.glPushAttrib((int)24837);
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2896);
        GL11.glDisable((int)2884);
        GL11.glEnable((int)2929);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDepthMask((boolean)false);
        double offsetX = x - (wire.field_70169_q + (wire.field_70165_t - wire.field_70169_q) * (double)partialTicks);
        double offsetY = y - (wire.field_70167_r + (wire.field_70163_u - wire.field_70167_r) * (double)partialTicks);
        double offsetZ = z - (wire.field_70166_s + (wire.field_70161_v - wire.field_70166_s) * (double)partialTicks);
        Vec3 anchor = Vec3.func_72443_a((double)(ownerX + offsetX), (double)(ownerY + offsetY), (double)(ownerZ + offsetZ));
        Vec3 tip = Vec3.func_72443_a((double)(targetX - travelDirection.field_72450_a * 0.24 + offsetX), (double)(targetY - travelDirection.field_72448_b * 0.24 + offsetY), (double)(targetZ - travelDirection.field_72449_c * 0.24 + offsetZ));
        float fade = wire.getFadeTicks() < 0 ? 1.0f : Math.max(0.0f, 1.0f - ((float)wire.getFadeTicks() + partialTicks) / 40.0f);
        this.drawCable(wire, anchor, tip, side, offsetX, offsetY, offsetZ, partialTicks, 1.3f, 0.08f, fade * 0.78f);
        this.drawCable(wire, anchor, tip, side, offsetX, offsetY, offsetZ, partialTicks, 0.7f, 0.18f, fade * 0.84f);
        GL11.glPopAttrib();
    }

    private Vec3 getProjectileSide(Vec3 forward) {
        Vec3 side = Vec3.func_72443_a((double)0.0, (double)1.0, (double)0.0).func_72431_c(forward);
        double length = Math.sqrt(side.field_72450_a * side.field_72450_a + side.field_72448_b * side.field_72448_b + side.field_72449_c * side.field_72449_c);
        if (length < 1.0E-4) {
            return Vec3.func_72443_a((double)1.0, (double)0.0, (double)0.0);
        }
        return Vec3.func_72443_a((double)(side.field_72450_a / length), (double)(side.field_72448_b / length), (double)(side.field_72449_c / length));
    }

    private void drawGuidanceBeacon(double x, double y, double z, Vec3 travelDirection) {
        GL11.glPushAttrib((int)28929);
        GL11.glPushMatrix();
        GL11.glTranslated((double)x, (double)y, (double)z);
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2896);
        GL11.glDisable((int)2884);
        GL11.glEnable((int)2929);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)1);
        GL11.glDepthMask((boolean)false);
        GL11.glRotatef((float)(180.0f - this.field_76990_c.field_78735_i), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(-this.field_76990_c.field_78732_j), (float)1.0f, (float)0.0f, (float)0.0f);
        Tessellator tessellator = Tessellator.field_78398_a;
        boolean thermal = FlansModClient.isThermalVisionActive();
        if (thermal) {
            this.drawBeaconDisc(tessellator, 0.62, 1.0f, 0.0f, 1.0f, 0.92f, 1.0f, 0.0f, 1.0f, 0.18f);
            this.drawBeaconDisc(tessellator, 0.15, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.75f);
            this.drawBeaconDisc(tessellator, 0.063, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.95f);
        } else {
            this.drawBeaconDisc(tessellator, 0.62, 1.0f, 0.55f, 0.24f, 0.72f, 1.0f, 0.08f, 0.01f, 0.06f);
            this.drawBeaconDisc(tessellator, 0.15, 1.0f, 0.94f, 0.72f, 1.0f, 1.0f, 0.28f, 0.03f, 0.42f);
            this.drawBeaconDisc(tessellator, 0.063, 1.0f, 1.0f, 0.98f, 1.0f, 1.0f, 0.78f, 0.24f, 0.88f);
        }
        GL11.glPopMatrix();
        this.drawBeaconTrailDisc(x - travelDirection.field_72450_a * 0.19, y - travelDirection.field_72448_b * 0.19, z - travelDirection.field_72449_c * 0.19, 0.108, thermal ? 0.2f : 0.055f, thermal);
        this.drawBeaconTrailDisc(x - travelDirection.field_72450_a * 0.19 * 2.0, y - travelDirection.field_72448_b * 0.19 * 2.0, z - travelDirection.field_72449_c * 0.19 * 2.0, 0.072, thermal ? 0.09f : 0.02f, thermal);
        GL11.glPopAttrib();
    }

    private void drawBeaconTrailDisc(double x, double y, double z, double radius, float alpha, boolean thermal) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)x, (double)y, (double)z);
        GL11.glRotatef((float)(180.0f - this.field_76990_c.field_78735_i), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(-this.field_76990_c.field_78732_j), (float)1.0f, (float)0.0f, (float)0.0f);
        if (thermal) {
            this.drawBeaconDisc(Tessellator.field_78398_a, radius, 1.0f, 0.0f, 1.0f, Math.min(1.0f, alpha * 2.0f), 1.0f, 0.0f, 1.0f, 0.2f);
        } else {
            this.drawBeaconDisc(Tessellator.field_78398_a, radius, 1.0f, 0.24f, 0.02f, alpha * 1.25f, 1.0f, 0.01f, 0.0f, 0.025f);
        }
        GL11.glPopMatrix();
    }

    private void drawBeaconDisc(Tessellator tessellator, double radius, float centerRed, float centerGreen, float centerBlue, float centerAlpha, float edgeRed, float edgeGreen, float edgeBlue, float edgeAlpha) {
        tessellator.func_78371_b(6);
        tessellator.func_78369_a(centerRed, centerGreen, centerBlue, centerAlpha);
        tessellator.func_78377_a(0.0, 0.0, 0.0);
        for (int i = 0; i <= 16; ++i) {
            double angle = Math.PI * 2 * (double)i / 16.0;
            tessellator.func_78369_a(edgeRed, edgeGreen, edgeBlue, edgeAlpha);
            tessellator.func_78377_a(Math.cos(angle) * radius, Math.sin(angle) * radius, 0.0);
        }
        tessellator.func_78381_a();
    }

    private void drawCable(EntityGuidanceWire wire, Vec3 anchor, Vec3 tip, Vec3 side, double offsetX, double offsetY, double offsetZ, float partialTicks, float width, float shade, float alpha) {
        List<EntityGuidanceWire.CablePoint> points = wire.getCablePoints();
        if (points.isEmpty() || alpha <= 0.0f) {
            return;
        }
        GL11.glLineWidth((float)width);
        Tessellator tessellator = Tessellator.field_78398_a;
        tessellator.func_78371_b(1);
        tessellator.func_78369_a(shade, shade, shade, alpha);
        Vec3 previous = anchor;
        for (int i = 0; i < points.size(); ++i) {
            EntityGuidanceWire.CablePoint point = points.get(i);
            Vec3 current = this.settledPoint(wire, point, offsetX, offsetY, offsetZ, partialTicks);
            double age = (float)wire.field_70173_aa + partialTicks - (float)point.laidTick;
            double ground = i == 0 ? point.groundY : Math.min(point.groundY, points.get((int)(i - 1)).groundY);
            this.drawLaunchCurl(tessellator, previous, current, Math.max(0.0, 1.0 - age / 36.0), (double)((float)wire.field_70173_aa + partialTicks) * 0.65 + (double)point.laidTick * 0.9, ground + offsetY);
            previous = current;
        }
        if (wire.isCableLive()) {
            tessellator.func_78377_a(previous.field_72450_a, previous.field_72448_b, previous.field_72449_c);
            tessellator.func_78377_a(tip.field_72450_a, tip.field_72448_b, tip.field_72449_c);
        }
        tessellator.func_78381_a();
    }

    private Vec3 settledPoint(EntityGuidanceWire wire, EntityGuidanceWire.CablePoint point, double offsetX, double offsetY, double offsetZ, float partialTicks) {
        double age = Math.max(0.0, (double)((float)wire.field_70173_aa + partialTicks - (float)point.laidTick));
        double x = point.previousX + (point.x - point.previousX) * (double)partialTicks;
        double y = point.previousY + (point.y - point.previousY) * (double)partialTicks;
        double z = point.previousZ + (point.z - point.previousZ) * (double)partialTicks;
        if (age > 6.0) {
            y = Math.max(point.groundY, y - Math.min(24.0, (age - 6.0) * (age - 6.0) * 0.045));
        }
        return Vec3.func_72443_a((double)(x + offsetX), (double)(y + offsetY), (double)(z + offsetZ));
    }

    private void drawLaunchCurl(Tessellator tessellator, Vec3 start, Vec3 end, double strength, double spin, double ground) {
        double dx = end.field_72450_a - start.field_72450_a;
        double dy = end.field_72448_b - start.field_72448_b;
        double dz = end.field_72449_c - start.field_72449_c;
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
        Vec3 forward = this.normalize(Vec3.func_72443_a((double)dx, (double)dy, (double)dz));
        Vec3 side = this.getProjectileSide(forward);
        Vec3 up = this.normalize(forward.func_72431_c(side));
        int segments = strength <= 0.0 ? 1 : Math.max(8, Math.min(32, (int)Math.ceil(length * 8.0)));
        double cycles = Math.min(3.0, Math.max(0.5, length / 3.0));
        Vec3 previous = start;
        for (int i = 1; i <= segments; ++i) {
            double t = (double)i / (double)segments;
            double envelope = Math.sin(Math.PI * t) * strength * strength * Math.min(0.8, length * 0.3);
            double phase = t * Math.PI * 2.0 * cycles - spin;
            double lateral = Math.sin(phase) * envelope;
            double vertical = Math.cos(phase) * envelope * 0.75;
            Vec3 current = Vec3.func_72443_a((double)(start.field_72450_a + dx * t + side.field_72450_a * lateral + up.field_72450_a * vertical), (double)Math.max(Math.min(ground, Math.min(start.field_72448_b, end.field_72448_b)), start.field_72448_b + dy * t + up.field_72448_b * vertical), (double)(start.field_72449_c + dz * t + side.field_72449_c * lateral + up.field_72449_c * vertical));
            tessellator.func_78377_a(previous.field_72450_a, previous.field_72448_b, previous.field_72449_c);
            tessellator.func_78377_a(current.field_72450_a, current.field_72448_b, current.field_72449_c);
            previous = current;
        }
    }

    private Vec3 getFirstPersonGunOrigin(EntityPlayer owner, float partialTicks) {
        boolean hasMuzzlePoint;
        AttachmentType gripAttachment;
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71439_g != owner || minecraft.field_71474_y.field_74320_O != 0) {
            return null;
        }
        ItemStack held = owner.func_70694_bm();
        if (held == null || !(held.func_77973_b() instanceof ItemGun)) {
            return null;
        }
        ItemGun itemGun = (ItemGun)held.func_77973_b();
        GunType gunType = itemGun.type;
        if (gunType == null || gunType.model == null) {
            return null;
        }
        if (gunType.hasScopeOverlay && FlansModClient.zoomProgress > 0.9f) {
            return null;
        }
        ModelGun model = gunType.model;
        AttachmentType barrelAttachment = gunType.getBarrel(held);
        Vector3f muzzle = this.getGunMuzzlePoint(model, barrelAttachment, gripAttachment = gunType.getGrip(held));
        if (muzzle == null) {
            return null;
        }
        boolean bl = hasMuzzlePoint = Math.abs(muzzle.x) > 1.0E-4f || Math.abs(muzzle.y) > 1.0E-4f || Math.abs(muzzle.z) > 1.0E-4f;
        if (!hasMuzzlePoint) {
            Vector3f barrelPoint = model.barrelAttachPoint;
            if (barrelPoint == null || Math.abs(barrelPoint.x) < 1.0E-4f && Math.abs(barrelPoint.y) < 1.0E-4f && Math.abs(barrelPoint.z) < 1.0E-4f) {
                return null;
            }
            muzzle = new Vector3f(barrelPoint.x + 0.25f, barrelPoint.y, barrelPoint.z);
        }
        float zoom = FlansModClient.lastZoomProgress + (FlansModClient.zoomProgress - FlansModClient.lastZoomProgress) * RenderGun.smoothing;
        float stance = FlansModClient.lastStanceProgress + (FlansModClient.stanceProgress - FlansModClient.lastStanceProgress) * RenderGun.smoothing;
        float mouseX = FlansModClient.lastMouseOffsetX + (FlansModClient.mouseOffsetX - FlansModClient.lastMouseOffsetX) * RenderGun.smoothing;
        float mouseY = FlansModClient.lastMouseOffsetY + (FlansModClient.mouseOffsetY - FlansModClient.lastMouseOffsetY) * RenderGun.smoothing;
        float adsSwayMultiplier = 1.0f - zoom * 0.925f;
        Vec3 local = Vec3.func_72443_a((double)(muzzle.x * gunType.modelScale), (double)(muzzle.y * gunType.modelScale), (double)(muzzle.z * gunType.modelScale));
        local = this.rotateZ(local, -(mouseY *= 5.0f * adsSwayMultiplier));
        local = this.rotateY(local, -(mouseX *= 5.0f * adsSwayMultiplier));
        local = this.add(local, (model.crouchZoom + model.zoomModifier) * zoom, (model.zoomOffsetY - 0.03f) * zoom, model.zoomOffsetZ * zoom);
        local = this.add(local, 0.0, 0.005 * (double)(FlansModClient.lastJumpProgress + (FlansModClient.jumpProgress - FlansModClient.lastJumpProgress) * RenderGun.smoothing), 0.0);
        if (gunType.hasScopeOverlay) {
            local = this.add(local, -0.35 * (double)zoom, -0.05 * (double)zoom, 0.0);
        }
        local = this.rotateZ(local, 4.5f * zoom);
        local = this.add(local, 0.15 + (double)model.offsetX, 0.2 + (double)model.offsetY + (0.205 - (double)model.offsetY) * (double)zoom, -0.8 + (double)model.offsetZ - (0.205 + (double)model.offsetZ) * (double)zoom);
        local = this.add(local, model.stanceTranslate.x * stance, (double)(model.stanceTranslate.y * stance) - 0.03 * (double)zoom, model.stanceTranslate.z * stance);
        local = this.rotateY(local, -5.0);
        local = this.rotateX(local, 5.0);
        local = this.rotateX(local, -5.0f + model.stanceRotate.y * stance);
        local = this.rotateY(local, model.stanceRotate.x * stance);
        local = this.rotateZ(local, 25.0f - 5.0f * zoom + model.stanceRotate.z * stance);
        EntityPlayer viewEntity = minecraft.field_71451_h == null ? owner : minecraft.field_71451_h;
        double cameraX = viewEntity.field_70169_q + (viewEntity.field_70165_t - viewEntity.field_70169_q) * (double)partialTicks;
        double cameraY = viewEntity.field_70167_r + (viewEntity.field_70163_u - viewEntity.field_70167_r) * (double)partialTicks;
        double cameraZ = viewEntity.field_70166_s + (viewEntity.field_70161_v - viewEntity.field_70166_s) * (double)partialTicks;
        if (viewEntity == owner) {
            cameraY += (double)owner.func_70047_e();
        }
        float yaw = viewEntity.field_70126_B + (viewEntity.field_70177_z - viewEntity.field_70126_B) * partialTicks;
        float pitch = viewEntity.field_70127_C + (viewEntity.field_70125_A - viewEntity.field_70127_C) * partialTicks;
        double yawRadians = (double)yaw * Math.PI / 180.0;
        double pitchRadians = (double)pitch * Math.PI / 180.0;
        Vec3 forward = Vec3.func_72443_a((double)(-Math.sin(yawRadians) * Math.cos(pitchRadians)), (double)(-Math.sin(pitchRadians)), (double)(Math.cos(yawRadians) * Math.cos(pitchRadians)));
        Vec3 right = Vec3.func_72443_a((double)Math.cos(yawRadians), (double)0.0, (double)Math.sin(yawRadians));
        Vec3 up = forward.func_72431_c(right);
        up = this.normalize(up);
        return Vec3.func_72443_a((double)(cameraX + right.field_72450_a * local.field_72450_a + up.field_72450_a * local.field_72448_b - forward.field_72450_a * local.field_72449_c), (double)(cameraY + right.field_72448_b * local.field_72450_a + up.field_72448_b * local.field_72448_b - forward.field_72448_b * local.field_72449_c), (double)(cameraZ + right.field_72449_c * local.field_72450_a + up.field_72449_c * local.field_72448_b - forward.field_72449_c * local.field_72449_c));
    }

    private Vector3f getGunMuzzlePoint(ModelGun model, AttachmentType barrelAttachment, AttachmentType gripAttachment) {
        Vector3f base;
        Vector3f vector3f = base = model.muzzleFlashPoint == null ? Vector3f.Zero : model.muzzleFlashPoint;
        if (barrelAttachment != null && barrelAttachment.model != null && barrelAttachment.model.attachmentFlashOffset != null) {
            Vector3f offset = barrelAttachment.model.attachmentFlashOffset;
            return new Vector3f(base.x + offset.x, base.y + offset.y, base.z + offset.z);
        }
        if (gripAttachment != null && gripAttachment.model != null && gripAttachment.model.attachmentFlashOffset != null) {
            Vector3f offset = gripAttachment.model.attachmentFlashOffset;
            return new Vector3f(base.x + offset.x, base.y + offset.y, base.z + offset.z);
        }
        Vector3f offset = model.defaultBarrelFlashPoint == null ? Vector3f.Zero : model.defaultBarrelFlashPoint;
        return new Vector3f(base.x + offset.x, base.y + offset.y, base.z + offset.z);
    }

    private Vec3 getLegacyWireOrigin(EntityPlayer owner, float partialTicks) {
        Minecraft minecraft = Minecraft.func_71410_x();
        double originX = owner.field_70169_q + (owner.field_70165_t - owner.field_70169_q) * (double)partialTicks;
        double originY = owner.field_70167_r + (owner.field_70163_u - owner.field_70167_r) * (double)partialTicks;
        double originZ = owner.field_70166_s + (owner.field_70161_v - owner.field_70166_s) * (double)partialTicks;
        if (minecraft.field_71439_g == owner && minecraft.field_71474_y.field_74320_O == 0) {
            float swing = owner.func_70678_g(partialTicks);
            float swingSin = (float)Math.sin(Math.sqrt(Math.max(0.0f, swing)) * Math.PI);
            Vec3 hand = Vec3.func_72443_a((double)-0.5, (double)0.03, (double)0.8);
            float pitch = owner.field_70127_C + (owner.field_70125_A - owner.field_70127_C) * partialTicks;
            float yaw = owner.field_70126_B + (owner.field_70177_z - owner.field_70126_B) * partialTicks;
            hand.func_72440_a(-pitch * (float)Math.PI / 180.0f);
            hand.func_72442_b(-yaw * (float)Math.PI / 180.0f);
            hand.func_72442_b(swingSin * 0.5f);
            hand.func_72440_a(-swingSin * 0.7f);
            return Vec3.func_72443_a((double)(originX + hand.field_72450_a), (double)(originY + hand.field_72448_b), (double)(originZ + hand.field_72449_c));
        }
        float bodyYaw = owner.field_70760_ar + (owner.field_70761_aq - owner.field_70760_ar) * partialTicks;
        double sin = Math.sin((double)bodyYaw * Math.PI / 180.0);
        double cos = Math.cos((double)bodyYaw * Math.PI / 180.0);
        return Vec3.func_72443_a((double)(originX - cos * 0.35 - sin * 0.85), (double)(originY + (double)owner.func_70047_e() - 0.45), (double)(originZ - sin * 0.35 + cos * 0.85));
    }

    private Vec3 add(Vec3 value, double x, double y, double z) {
        return Vec3.func_72443_a((double)(value.field_72450_a + x), (double)(value.field_72448_b + y), (double)(value.field_72449_c + z));
    }

    private Vec3 rotateX(Vec3 value, double degrees) {
        double radians = degrees * Math.PI / 180.0;
        double sin = Math.sin(radians);
        double cos = Math.cos(radians);
        return Vec3.func_72443_a((double)value.field_72450_a, (double)(value.field_72448_b * cos - value.field_72449_c * sin), (double)(value.field_72448_b * sin + value.field_72449_c * cos));
    }

    private Vec3 rotateY(Vec3 value, double degrees) {
        double radians = degrees * Math.PI / 180.0;
        double sin = Math.sin(radians);
        double cos = Math.cos(radians);
        return Vec3.func_72443_a((double)(value.field_72450_a * cos + value.field_72449_c * sin), (double)value.field_72448_b, (double)(-value.field_72450_a * sin + value.field_72449_c * cos));
    }

    private Vec3 rotateZ(Vec3 value, double degrees) {
        double radians = degrees * Math.PI / 180.0;
        double sin = Math.sin(radians);
        double cos = Math.cos(radians);
        return Vec3.func_72443_a((double)(value.field_72450_a * cos - value.field_72448_b * sin), (double)(value.field_72450_a * sin + value.field_72448_b * cos), (double)value.field_72449_c);
    }

    private Vec3 normalize(Vec3 value) {
        double length = Math.sqrt(value.field_72450_a * value.field_72450_a + value.field_72448_b * value.field_72448_b + value.field_72449_c * value.field_72449_c);
        if (length < 1.0E-4) {
            return Vec3.func_72443_a((double)0.0, (double)1.0, (double)0.0);
        }
        return Vec3.func_72443_a((double)(value.field_72450_a / length), (double)(value.field_72448_b / length), (double)(value.field_72449_c / length));
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        return ENDPOINT_TEXTURE;
    }
}

