/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.texture.TextureManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.IItemRenderer
 *  net.minecraftforge.client.IItemRenderer$ItemRenderType
 *  net.minecraftforge.client.IItemRenderer$ItemRendererHelper
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.ClientPerformanceGovernor;
import com.flansmod.client.FlansModClient;
import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.client.ThermalTeamStrobe;
import com.flansmod.client.model.AnimTrackLink;
import com.flansmod.client.model.ModelDriveable;
import com.flansmod.client.model.ModelVehicle;
import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.ItemVehicle;
import com.flansmod.common.driveables.ShootPoint;
import com.flansmod.common.driveables.VehicleType;
import com.flansmod.common.guns.BulletType;
import com.flansmod.common.guns.ItemBullet;
import com.flansmod.common.paintjob.Paintjob;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.vector.Vector3f;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.IItemRenderer;
import org.lwjgl.opengl.GL11;

public class RenderVehicle
extends Render
implements IItemRenderer {
    private float thermalOverlayLastX;
    private float thermalOverlayLastY;

    public RenderVehicle() {
        this.field_76989_e = 1.0f;
    }

    public void render(EntityVehicle vehicle, double d, double d1, double d2, float f, float f1) {
        boolean renderArtilleryAid;
        boolean renderFancyTrackLinks;
        float dRoll;
        float dPitch;
        float dYaw;
        if (vehicle.field_70154_o != null && vehicle.field_70154_o.getClass().toString().indexOf("mcheli.aircraft.MCH_EntitySeat") > 0) {
            return;
        }
        this.func_110777_b(vehicle);
        VehicleType type = vehicle.getVehicleType();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)d), (float)((float)d1), (float)((float)d2));
        for (dYaw = vehicle.axes.getYaw() - vehicle.field_70126_B; dYaw > 180.0f; dYaw -= 360.0f) {
        }
        while (dYaw <= -180.0f) {
            dYaw += 360.0f;
        }
        for (dPitch = vehicle.axes.getPitch() - vehicle.field_70127_C; dPitch > 180.0f; dPitch -= 360.0f) {
        }
        while (dPitch <= -180.0f) {
            dPitch += 360.0f;
        }
        for (dRoll = vehicle.axes.getRoll() - vehicle.prevRotationRoll; dRoll > 180.0f; dRoll -= 360.0f) {
        }
        while (dRoll <= -180.0f) {
            dRoll += 360.0f;
        }
        GL11.glRotatef((float)(180.0f - vehicle.field_70126_B - dYaw * f1), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(vehicle.field_70127_C + dPitch * f1), (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glRotatef((float)(vehicle.prevRotationRoll + dRoll * f1), (float)1.0f, (float)0.0f, (float)0.0f);
        GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glPushMatrix();
        ModelVehicle modVehicle = null;
        GL11.glPushMatrix();
        float recoilDPos = (float)Math.sin(Math.toRadians(vehicle.recoilPos)) - (float)Math.sin(Math.toRadians(vehicle.lastRecoilPos));
        float recoilPos = (float)Math.sin(Math.toRadians(vehicle.lastRecoilPos)) + recoilDPos * f1;
        float distance = vehicle.func_70032_d((Entity)Minecraft.func_71410_x().field_71439_g);
        boolean usingLongRangeModel = distance > 40.0f && type.modelShitty != null;
        modVehicle = (ModelVehicle)(usingLongRangeModel ? type.modelShitty : type.model);
        if (usingLongRangeModel && type.textureShitty != null && type.textureShitty.length() > 0) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(FlansModResourceHandler.getAuxiliaryTexture(type.textureShitty));
        }
        float tankerinoYaw = 0.0f;
        if (vehicle.getVehicleType().marioKart && ((double)vehicle.throttlePeepee > 0.01 || vehicle.throttlePeepee < -0.01f)) {
            GL11.glRotatef((float)(2.0f * vehicle.throttlePeepee * vehicle.getVehicleType().animationMultiplier), (float)0.0f, (float)0.0f, (float)1.0f);
        }
        if (vehicle.getVehicleType().marioKart && (double)vehicle.throttlePeepee > -0.01 && (double)vehicle.throttlePeepee <= 0.01 && ((double)vehicle.throttle > 0.005 || vehicle.throttle < -0.005f)) {
            GL11.glRotatef((float)(-1.5f * vehicle.throttle * vehicle.getVehicleType().animationMultiplier), (float)0.0f, (float)0.0f, (float)1.0f);
        }
        if (vehicle.throttle > 0.0f) {
            GL11.glRotatef((float)(0.5f * vehicle.throttle * vehicle.throttle * vehicle.wheelsYaw * vehicle.getVehicleType().driftMultiplier), (float)1.0f, (float)0.0f, (float)0.0f);
        }
        if (type.turretOrigin != null && vehicle.isPartIntact(EnumDriveablePart.turret) && vehicle.seats != null && vehicle.seats[0] != null) {
            tankerinoYaw = vehicle.seats[0].looking.getYaw();
            if ((double)vehicle.backwardsTimer > 0.05 && !vehicle.epicShip && !vehicle.getVehicleType().canDive) {
                GL11.glTranslatef((float)0.0f, (float)(-0.03f * vehicle.recoilEnergy), (float)0.0f);
                if (tankerinoYaw < 23.0f && tankerinoYaw >= -22.0f) {
                    GL11.glRotatef((float)vehicle.recoilEnergy, (float)0.0f, (float)0.0f, (float)1.0f);
                } else if (tankerinoYaw < 68.0f && tankerinoYaw >= 23.0f) {
                    GL11.glRotatef((float)(vehicle.recoilEnergy * 0.7f), (float)-1.0f, (float)0.0f, (float)1.0f);
                } else if (tankerinoYaw < 113.0f && tankerinoYaw >= 68.0f) {
                    GL11.glRotatef((float)vehicle.recoilEnergy, (float)-1.0f, (float)0.0f, (float)0.0f);
                } else if (tankerinoYaw < 158.0f && tankerinoYaw >= 113.0f) {
                    GL11.glRotatef((float)(vehicle.recoilEnergy * 0.7f), (float)-1.0f, (float)0.0f, (float)-1.0f);
                } else if (tankerinoYaw < 203.0f && tankerinoYaw >= 158.0f || tankerinoYaw > -180.0f && tankerinoYaw < -158.0f) {
                    GL11.glRotatef((float)vehicle.recoilEnergy, (float)0.0f, (float)0.0f, (float)-1.0f);
                } else if (tankerinoYaw < -113.0f && tankerinoYaw >= -158.0f) {
                    GL11.glRotatef((float)(vehicle.recoilEnergy * 0.7f), (float)1.0f, (float)0.0f, (float)-1.0f);
                } else if (tankerinoYaw < -68.0f && tankerinoYaw >= -113.0f) {
                    GL11.glRotatef((float)vehicle.recoilEnergy, (float)1.0f, (float)0.0f, (float)0.0f);
                } else if (tankerinoYaw < -23.0f && tankerinoYaw >= -68.0f) {
                    GL11.glRotatef((float)(vehicle.recoilEnergy * 0.7f), (float)1.0f, (float)0.0f, (float)1.0f);
                } else {
                    GL11.glRotatef((float)vehicle.recoilEnergy, (float)0.0f, (float)0.0f, (float)1.0f);
                }
            }
        }
        if (!(vehicle.isPartIntact(EnumDriveablePart.frontRightWheel) || vehicle.isPartIntact(EnumDriveablePart.frontLeftWheel) || vehicle.isPartIntact(EnumDriveablePart.backRightWheel) || vehicle.isPartIntact(EnumDriveablePart.backLeftWheel))) {
            GL11.glTranslatef((float)0.0f, (float)-0.5f, (float)0.0f);
        }
        if (!vehicle.isPartIntact(EnumDriveablePart.rightTrack) && !vehicle.isPartIntact(EnumDriveablePart.leftTrack)) {
            GL11.glTranslatef((float)0.0f, (float)-0.5f, (float)0.0f);
        }
        if (!vehicle.isPartIntact(EnumDriveablePart.frontRightWheel) && !vehicle.isPartIntact(EnumDriveablePart.frontLeftWheel)) {
            GL11.glRotatef((float)8.0f, (float)0.0f, (float)0.0f, (float)-1.0f);
        }
        if (!vehicle.isPartIntact(EnumDriveablePart.backRightWheel) && !vehicle.isPartIntact(EnumDriveablePart.backLeftWheel)) {
            GL11.glRotatef((float)8.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        }
        float number = 1.0f;
        if (type.shiftSides) {
            number = -1.0f;
        }
        if (!vehicle.isPartIntact(EnumDriveablePart.rightTrack) || !vehicle.isPartIntact(EnumDriveablePart.frontRightWheel) && !vehicle.isPartIntact(EnumDriveablePart.backRightWheel)) {
            GL11.glRotatef((float)8.0f, (float)(1.0f * number), (float)0.0f, (float)0.0f);
        }
        if (!vehicle.isPartIntact(EnumDriveablePart.leftTrack) || !vehicle.isPartIntact(EnumDriveablePart.frontLeftWheel) && !vehicle.isPartIntact(EnumDriveablePart.backLeftWheel)) {
            GL11.glRotatef((float)8.0f, (float)(-1.0f * number), (float)0.0f, (float)0.0f);
        }
        if (vehicle.Evolving) {
            float sneed = (float)Math.sin(vehicle.dynamicScale);
            GL11.glColor4f((float)1.0f, (float)(sneed * 1.0f), (float)(sneed * 1.0f), (float)(sneed * 1.0f));
        }
        if (vehicle.field_70173_aa < 40) {
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)((float)vehicle.field_70173_aa / 40.0f));
        }
        float scaleMultiplier = (float)vehicle.dynamicScale / 100.0f;
        GL11.glScalef((float)(type.modelScale * scaleMultiplier), (float)(type.modelScale * scaleMultiplier), (float)(type.modelScale * scaleMultiplier));
        if (modVehicle != null && !vehicle.ugly) {
            modVehicle.render(vehicle, f1);
            this.renderThermalOverlay(modVehicle, vehicle, f1);
        }
        boolean hasStaticTrackShell = modVehicle != null && (modVehicle.leftTrackModel.length > 0 || modVehicle.rightTrackModel.length > 0);
        boolean bl = renderFancyTrackLinks = modVehicle != null && (!hasStaticTrackShell || FlansMod.clientFancyTrackDetailDistance <= 0.0f || distance <= FlansMod.clientFancyTrackDetailDistance);
        if (renderFancyTrackLinks && modVehicle.isFancyTrackIntact(vehicle, false) && !vehicle.ugly) {
            this.renderFancyTrackSide(modVehicle, vehicle, f1, false);
        }
        if (renderFancyTrackLinks && modVehicle.isFancyTrackIntact(vehicle, true) && !vehicle.ugly) {
            this.renderFancyTrackSide(modVehicle, vehicle, f1, true);
        }
        if (type.turretOrigin != null && vehicle.isPartIntact(EnumDriveablePart.turret) && vehicle.seats != null && vehicle.seats[0] != null) {
            boolean useStableRenderAngles = vehicle.seats[0].isTurretStabilizerEnabled();
            float pitch = vehicle.seats[0].looking.getPitch();
            for (dYaw = vehicle.seats[0].looking.getYaw() - vehicle.seats[0].prevLooking.getYaw(); dYaw > 180.0f; dYaw -= 360.0f) {
            }
            while (dYaw <= -180.0f) {
                dYaw += 360.0f;
            }
            float yaw = useStableRenderAngles ? vehicle.seats[0].getRenderTurretYaw(f1) : vehicle.seats[0].prevLooking.getYaw() + dYaw * f1;
            GL11.glTranslatef((float)type.turretOrigin.x, (float)type.turretOrigin.y, (float)type.turretOrigin.z);
            GL11.glRotatef((float)(-yaw), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glTranslatef((float)(-type.turretOrigin.x), (float)(-type.turretOrigin.y), (float)(-type.turretOrigin.z));
            if (modVehicle != null && !vehicle.ugly) {
                modVehicle.renderTurret(0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f, vehicle, f1);
                this.renderThermalTurretOverlay(modVehicle, vehicle, f1);
            }
            if (modVehicle != null && !vehicle.ugly) {
                GL11.glTranslatef((float)modVehicle.barrelAttach.x, (float)modVehicle.barrelAttach.y, (float)(-modVehicle.barrelAttach.z));
                float bPitch = vehicle.seats[0].looking.getPitch() - vehicle.seats[0].prevLooking.getPitch();
                float aPitch = useStableRenderAngles ? vehicle.seats[0].getRenderTurretPitch(f1) : vehicle.seats[0].prevLooking.getPitch() + bPitch * f1;
                GL11.glRotatef((float)(-aPitch), (float)0.0f, (float)0.0f, (float)1.0f);
                if (vehicle.ticksRepairing > 1) {
                    GL11.glTranslatef((float)(recoilPos * -0.3125f), (float)0.0f, (float)0.0f);
                }
                float animatedBarrelRecoil = vehicle.prevAnimatedBarrelRecoilEnergy + (vehicle.animatedBarrelRecoilEnergy - vehicle.prevAnimatedBarrelRecoilEnergy) * f1;
                float barrelRecoil = Math.max(vehicle.barrelRecoilEnergy, animatedBarrelRecoil);
                GL11.glTranslatef((float)(barrelRecoil * -0.5625f), (float)0.0f, (float)0.0f);
                modVehicle.renderAnimBarrel(0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f, vehicle, f1);
                this.renderThermalBarrelOverlay(modVehicle, vehicle, f1);
            }
        }
        GL11.glPopMatrix();
        if ((vehicle.getDriveableType().walterGunRange || vehicle.getDriveableType().walterMortar) && Minecraft.func_71410_x() != null) {
            GL11.glPushMatrix();
            Minecraft mc = Minecraft.func_71410_x();
            if (mc.field_71439_g != null && mc.field_71439_g.field_70154_o != null && mc.field_71439_g.field_70154_o instanceof EntitySeat && vehicle.seats[0] != null && vehicle.seats[0].field_70153_n != null && vehicle.seats[0].field_70153_n instanceof EntityPlayer && ((EntityPlayer)vehicle.seats[0].field_70153_n).getDisplayName() == mc.field_71439_g.getDisplayName()) {
                float pitch = -vehicle.seats[0].looking.getPitch();
                float WalterRange = -0.3228f * (pitch * pitch) + 29.3893f * pitch - 76.1646f;
                if (vehicle.getDriveableType().walterMortar) {
                    WalterRange = -0.1035f * (pitch * pitch) + 8.6336f * pitch + 53.001f;
                }
                if (TeamsManager.shellsEnabled) {
                    ItemStack bulletStack;
                    ItemBullet item;
                    int slot = -1;
                    for (int i = vehicle.getDriveableData().getMissileInventoryStart(); i < vehicle.getDriveableData().getMissileInventoryStart() + type.numMissileSlots; ++i) {
                        ItemStack shell = vehicle.getDriveableData().func_70301_a(i);
                        if (shell == null || !(shell.func_77973_b() instanceof ItemBullet)) continue;
                        slot = i;
                    }
                    if (slot != -1 && (item = (ItemBullet)(bulletStack = vehicle.driveableData.func_70301_a(slot)).func_77973_b()) instanceof ItemBullet && item.type.model != null && (vehicle.getDriveableType().walterGunRange || vehicle.getDriveableType().walterMortar)) {
                        BulletType gunType = item.type;
                        ModelBase modelo = item.type.model;
                        TextureManager texturemanager = Minecraft.func_71410_x().func_110434_K();
                        texturemanager.func_110577_a(FlansModResourceHandler.getTexture(gunType));
                        IItemRenderer.ItemRenderType typerino = IItemRenderer.ItemRenderType.ENTITY;
                        if (vehicle.seats[0] != null) {
                            float yaw = vehicle.seats[0].prevLooking.getYaw() + dYaw * f1;
                            GL11.glRotatef((float)(-yaw), (float)0.0f, (float)1.0f, (float)0.0f);
                        }
                        GL11.glRotatef((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                        GL11.glTranslatef((float)WalterRange, (float)0.0f, (float)0.0f);
                        GL11.glRotatef((float)-90.0f, (float)-90.0f, (float)1.0f, (float)0.0f);
                        GL11.glTranslatef((float)0.0f, (float)0.0f, (float)0.0f);
                        GL11.glScalef((float)3.0f, (float)3.0f, (float)3.0f);
                        modelo.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                        GL11.glTranslatef((float)0.0f, (float)-3.0f, (float)0.0f);
                        GL11.glScalef((float)2.0f, (float)2.0f, (float)2.0f);
                        modelo.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                        GL11.glTranslatef((float)0.0f, (float)-3.0f, (float)0.0f);
                        GL11.glScalef((float)2.0f, (float)2.0f, (float)2.0f);
                        modelo.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                        GL11.glTranslatef((float)0.0f, (float)-3.0f, (float)0.0f);
                        GL11.glScalef((float)2.0f, (float)2.0f, (float)2.0f);
                        modelo.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                        GL11.glTranslatef((float)0.0f, (float)-3.0f, (float)0.0f);
                        GL11.glScalef((float)2.0f, (float)2.0f, (float)2.0f);
                        modelo.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                        GL11.glTranslatef((float)0.0f, (float)-3.0f, (float)0.0f);
                        GL11.glScalef((float)2.0f, (float)2.0f, (float)2.0f);
                        modelo.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                    }
                }
            }
            GL11.glPopMatrix();
        }
        if (TeamsManager.shellsEnabled) {
            ItemStack bulletStack;
            ItemBullet item;
            int i;
            int slot = -1;
            for (i = vehicle.getDriveableData().getMissileInventoryStart(); i < vehicle.getDriveableData().getMissileInventoryStart() + type.numMissileSlots; ++i) {
                ItemStack shell = vehicle.getDriveableData().func_70301_a(i);
                if (shell == null || !(shell.func_77973_b() instanceof ItemBullet)) continue;
                slot = i;
            }
            for (i = vehicle.getDriveableData().getBombInventoryStart(); i < vehicle.getDriveableData().getBombInventoryStart() + type.numBombSlots; ++i) {
                ItemStack bomb = vehicle.getDriveableData().func_70301_a(i);
                if (bomb == null || !(bomb.func_77973_b() instanceof ItemBullet)) continue;
                slot = i;
            }
            if (slot != -1 && (item = (ItemBullet)(bulletStack = vehicle.driveableData.func_70301_a(slot)).func_77973_b()) instanceof ItemBullet && item.type.model != null && (type.missilePrimaryAuto || type.missileSecondaryAuto)) {
                BulletType gunType = item.type;
                ModelBase modelo = item.type.model;
                TextureManager texturemanager = Minecraft.func_71410_x().func_110434_K();
                if (item.type.hasLauncherModel) {
                    modelo = item.type.launcherMesh;
                    texturemanager.func_110577_a(FlansModResourceHandler.getAlternateTexture(gunType));
                }
                texturemanager.func_110577_a(FlansModResourceHandler.getTexture(gunType));
                IItemRenderer.ItemRenderType typerino = IItemRenderer.ItemRenderType.ENTITY;
                float x = 0.0f;
                float y = 0.0f;
                float z = 0.0f;
                float lastX = x;
                float lastY = y;
                float lastZ = z;
                ArrayList thisone = null;
                if (type.missilePrimaryAuto) {
                    thisone = type.shootPointsPrimary;
                } else if (type.missileSecondaryAuto) {
                    thisone = type.shootPointsSecondary;
                }
                if (thisone != null && thisone.size() > 0) {
                    GL11.glRotatef((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                    GL11.glRotatef((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                    for (int i2 = 0; i2 < thisone.size(); ++i2) {
                        ShootPoint point = (ShootPoint)thisone.get(i2);
                        x = point.rootPos.position.x;
                        y = point.rootPos.position.y;
                        z = point.rootPos.position.z;
                        if (point == null || point.rootPos == null || point.rootPos.part == null || !vehicle.isPartIntact(point.rootPos.part)) continue;
                        GL11.glTranslatef((float)(lastZ - z), (float)(-(lastX - x)), (float)(lastY - y));
                        lastX = x;
                        lastY = y;
                        lastZ = z;
                        modelo.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                    }
                }
            }
        }
        GL11.glPushMatrix();
        if (FlansMod.DEBUG && type.turretOrigin != null && vehicle.isPartIntact(EnumDriveablePart.turret) && vehicle.seats != null && vehicle.seats[0] != null) {
            for (dYaw = vehicle.seats[0].looking.getYaw() - vehicle.seats[0].prevLooking.getYaw(); dYaw > 180.0f; dYaw -= 360.0f) {
            }
            while (dYaw <= -180.0f) {
                dYaw += 360.0f;
            }
            float yaw = vehicle.seats[0].prevLooking.getYaw() + dYaw * f1;
            GL11.glTranslatef((float)type.turretOrigin.x, (float)type.turretOrigin.y, (float)type.turretOrigin.z);
            GL11.glRotatef((float)(-yaw), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(-vehicle.seats[0].looking.getPitch()), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glTranslatef((float)(-type.turretOrigin.x), (float)(-type.turretOrigin.y), (float)(-type.turretOrigin.z));
            GL11.glColor4f((float)0.0f, (float)0.0f, (float)1.0f, (float)0.3f);
            for (ShootPoint point : type.shootPointsPrimary) {
                if (point.rootPos.part != EnumDriveablePart.turret) continue;
                RenderVehicle.func_76980_a((AxisAlignedBB)AxisAlignedBB.func_72330_a((double)(point.rootPos.position.x - 0.25f), (double)(point.rootPos.position.y - 0.25f), (double)(point.rootPos.position.z - 0.25f), (double)(point.rootPos.position.x + 0.25f), (double)(point.rootPos.position.y + 0.25f), (double)(point.rootPos.position.z + 0.25f)));
            }
            GL11.glColor4f((float)0.0f, (float)1.0f, (float)0.0f, (float)0.3f);
            for (ShootPoint point : type.shootPointsSecondary) {
                if (point.rootPos.part != EnumDriveablePart.turret) continue;
                RenderVehicle.func_76980_a((AxisAlignedBB)AxisAlignedBB.func_72330_a((double)(point.rootPos.position.x - 0.25f), (double)(point.rootPos.position.y - 0.25f), (double)(point.rootPos.position.z - 0.25f), (double)(point.rootPos.position.x + 0.25f), (double)(point.rootPos.position.y + 0.25f), (double)(point.rootPos.position.z + 0.25f)));
            }
        }
        GL11.glPopMatrix();
        if (modVehicle != null) {
            GL11.glPushMatrix();
            GL11.glTranslatef((float)modVehicle.drillHeadOrigin.x, (float)modVehicle.drillHeadOrigin.y, (float)modVehicle.drillHeadOrigin.z);
            GL11.glRotatef((float)(vehicle.harvesterAngle * 50.0f), (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glTranslatef((float)(-modVehicle.drillHeadOrigin.x), (float)(-modVehicle.drillHeadOrigin.y), (float)(-modVehicle.drillHeadOrigin.z));
            modVehicle.renderDrillBit(vehicle, f1);
            GL11.glPopMatrix();
        }
        if (modVehicle != null) {
            Vector3f newRot = this.Interpolate(vehicle.doorRot, vehicle.prevDoorRot, f1);
            Vector3f newPos = this.Interpolate(vehicle.doorPos, vehicle.prevDoorPos, f1);
            GL11.glPushMatrix();
            GL11.glTranslatef((float)(modVehicle.doorAttach.x + newPos.x / 16.0f), (float)(modVehicle.doorAttach.y + newPos.y / 16.0f), (float)(-modVehicle.doorAttach.z + newPos.z / 16.0f));
            GL11.glRotatef((float)newRot.x, (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glRotatef((float)(-newRot.y), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)newRot.z, (float)0.0f, (float)0.0f, (float)1.0f);
            modVehicle.renderDoor(vehicle, 0.0625f);
            GL11.glPopMatrix();
            Vector3f newRot2 = this.Interpolate(vehicle.door2Rot, vehicle.prevDoor2Rot, f1);
            Vector3f newPos2 = this.Interpolate(vehicle.door2Pos, vehicle.prevDoor2Pos, f1);
            GL11.glPushMatrix();
            GL11.glTranslatef((float)(modVehicle.door2Attach.x + newPos2.x / 16.0f), (float)(modVehicle.door2Attach.y + newPos2.y / 16.0f), (float)(-modVehicle.door2Attach.z + newPos2.z / 16.0f));
            GL11.glRotatef((float)newRot2.x, (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glRotatef((float)(-newRot2.y), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)newRot2.z, (float)0.0f, (float)0.0f, (float)1.0f);
            modVehicle.renderDoor2(vehicle, 0.0625f);
            GL11.glPopMatrix();
        }
        GL11.glPopMatrix();
        boolean renderVehicleDebugGeometry = FlansMod.DEBUG;
        boolean renderShieldGeometry = false;
        if (!renderVehicleDebugGeometry && vehicle.getDriveableData() != null && vehicle.getDriveableData().parts != null) {
            for (DriveablePart part : vehicle.getDriveableData().parts.values()) {
                if (part == null || part.box == null || part.type != EnumDriveablePart.shield) continue;
                renderShieldGeometry = true;
                break;
            }
        }
        boolean bl2 = renderArtilleryAid = type.walterGunRange || type.walterMortar;
        if (renderVehicleDebugGeometry || renderShieldGeometry || renderArtilleryAid || vehicle.ugly) {
            if (vehicle.ugly) {
                GL11.glDisable((int)3553);
                GL11.glDisable((int)3042);
                GL11.glEnable((int)2929);
                GL11.glDepthMask((boolean)true);
                GL11.glEnable((int)2896);
                GL11.glEnable((int)2903);
                GL11.glColor4f((float)0.25f, (float)0.25f, (float)0.25f, (float)1.0f);
            } else {
                GL11.glDisable((int)3553);
                GL11.glEnable((int)3042);
                GL11.glDisable((int)2929);
                GL11.glColor4f((float)1.0f, (float)0.0f, (float)0.0f, (float)0.3f);
            }
            GL11.glScalef((float)1.0f, (float)1.0f, (float)1.0f);
            if (renderArtilleryAid && Minecraft.func_71410_x() != null) {
                Minecraft mc = Minecraft.func_71410_x();
                if (mc.field_71439_g != null && mc.field_71439_g.field_70154_o != null && mc.field_71439_g.field_70154_o instanceof EntitySeat && vehicle.seats != null && vehicle.seats.length > 0 && vehicle.seats[0].field_70153_n != null && vehicle.seats[0].field_70153_n instanceof EntityPlayer && ((EntityPlayer)vehicle.seats[0].field_70153_n).getDisplayName().equals(mc.field_71439_g.getDisplayName())) {
                    GL11.glColor4f((float)0.0f, (float)2.0f, (float)2.0f, (float)0.3f);
                    float pitch = -vehicle.seats[0].looking.getPitch();
                    float WalterRange = -0.3228f * (pitch * pitch) + 29.3893f * pitch - 76.1646f;
                    if (vehicle.getDriveableType().walterMortar) {
                        WalterRange = -0.1035f * (pitch * pitch) + 8.6336f * pitch + 53.001f;
                    }
                    if (vehicle.seats[0] != null) {
                        float yaw = vehicle.seats[0].prevLooking.getYaw() + dYaw * f1;
                        GL11.glRotatef((float)(-yaw), (float)0.0f, (float)1.0f, (float)0.0f);
                    }
                    if (WalterRange < 0.0f) {
                        WalterRange = 0.0f;
                    }
                    RenderVehicle.func_76980_a((AxisAlignedBB)AxisAlignedBB.func_72330_a((double)(-1.0f + WalterRange), (double)0.0, (double)-1.0, (double)(1.0f + WalterRange), (double)1.0, (double)1.0));
                    RenderVehicle.func_76980_a((AxisAlignedBB)AxisAlignedBB.func_72330_a((double)(-2.0f + WalterRange), (double)1.0, (double)-2.0, (double)(2.0f + WalterRange), (double)2.0, (double)2.0));
                    RenderVehicle.func_76980_a((AxisAlignedBB)AxisAlignedBB.func_72330_a((double)(-2.5f + WalterRange), (double)2.0, (double)-2.5, (double)(2.5f + WalterRange), (double)3.0, (double)2.5));
                    RenderVehicle.func_76980_a((AxisAlignedBB)AxisAlignedBB.func_72330_a((double)(-3.0f + WalterRange), (double)3.0, (double)-3.0, (double)(3.0f + WalterRange), (double)4.0, (double)3.0));
                    RenderVehicle.func_76980_a((AxisAlignedBB)AxisAlignedBB.func_72330_a((double)(-3.5f + WalterRange), (double)4.0, (double)-3.5, (double)(3.5f + WalterRange), (double)5.0, (double)3.5));
                    RenderVehicle.func_76980_a((AxisAlignedBB)AxisAlignedBB.func_72330_a((double)(-0.5f + WalterRange), (double)5.0, (double)-0.5, (double)(0.5f + WalterRange), (double)450.0, (double)0.5));
                }
            }
            for (DriveablePart part : vehicle.getDriveableData().parts.values()) {
                if (part == null || part.box == null || !renderVehicleDebugGeometry && !vehicle.ugly && part.type != EnumDriveablePart.shield) continue;
                float flux = 0.1f;
                flux = flux > 0.1f || flux < -0.1f ? 0.1f : (float)Math.sin((float)vehicle.field_70173_aa / 10.0f);
                float red = 0.5f;
                if (vehicle.shieldHitTimer > 0 || part.health <= 0 && part.maxHealth > 0 && part.type == EnumDriveablePart.shield) {
                    red = (float)vehicle.shieldHitTimer / 2.0f;
                    flux = (float)vehicle.shieldHitTimer / 2.0f;
                } else {
                    red = 0.5f;
                }
                if (part.type == EnumDriveablePart.shield && !FlansMod.DEBUG) {
                    GL11.glColor4f((float)red, (float)(red / 5.0f + 0.4f), (float)(5.0f * red), (float)Math.abs(flux * 0.5f));
                }
                if (renderVehicleDebugGeometry || vehicle.ugly) {
                    if (vehicle.ugly) {
                        GL11.glColor4f((float)0.25f, (float)0.25f, (float)0.25f, (float)1.0f);
                    } else if (part.type == EnumDriveablePart.weakSpot || part.type == EnumDriveablePart.weakSpot2 || part.type == EnumDriveablePart.weakSpot3 || part.type == EnumDriveablePart.turretWeak || part.type == EnumDriveablePart.turretWeak2) {
                        GL11.glColor4f((float)3.0f, (float)0.0f, (float)0.0f, (float)0.5f);
                    } else if (part.type == EnumDriveablePart.engine || part.type == EnumDriveablePart.leftTrack || part.type == EnumDriveablePart.rightTrack || part.type == EnumDriveablePart.frontLeftWheel || part.type == EnumDriveablePart.frontRightWheel || part.type == EnumDriveablePart.backLeftWheel || part.type == EnumDriveablePart.backRightWheel) {
                        GL11.glColor4f((float)0.0f, (float)0.0f, (float)2.0f, (float)0.3f);
                    } else if (part.type == EnumDriveablePart.core || part.type == EnumDriveablePart.citadel || part.type == EnumDriveablePart.midsection || part.type == EnumDriveablePart.bow || part.type == EnumDriveablePart.stern || part.type == EnumDriveablePart.left || part.type == EnumDriveablePart.right || part.type == EnumDriveablePart.superstructure || part.type == EnumDriveablePart.turret) {
                        GL11.glColor4f((float)0.0f, (float)2.0f, (float)2.0f, (float)0.3f);
                    } else if (part.type == EnumDriveablePart.shield) {
                        GL11.glColor4f((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f);
                    } else {
                        GL11.glColor4f((float)1.5f, (float)1.5f, (float)0.0f, (float)0.2f);
                    }
                }
                if (vehicle.ugly) {
                    double x1 = part.box.x;
                    double y1 = part.box.y;
                    double z1 = part.box.z;
                    double x2 = part.box.x + part.box.w;
                    double y2 = part.box.y + part.box.h;
                    double z2 = part.box.z + part.box.d;
                    Tessellator tessellator = Tessellator.field_78398_a;
                    tessellator.func_78382_b();
                    tessellator.func_78375_b(0.0f, -1.0f, 0.0f);
                    tessellator.func_78377_a(x1, y1, z1);
                    tessellator.func_78377_a(x2, y1, z1);
                    tessellator.func_78377_a(x2, y1, z2);
                    tessellator.func_78377_a(x1, y1, z2);
                    tessellator.func_78375_b(0.0f, 1.0f, 0.0f);
                    tessellator.func_78377_a(x1, y2, z1);
                    tessellator.func_78377_a(x1, y2, z2);
                    tessellator.func_78377_a(x2, y2, z2);
                    tessellator.func_78377_a(x2, y2, z1);
                    tessellator.func_78375_b(0.0f, 0.0f, -1.0f);
                    tessellator.func_78377_a(x1, y1, z1);
                    tessellator.func_78377_a(x1, y2, z1);
                    tessellator.func_78377_a(x2, y2, z1);
                    tessellator.func_78377_a(x2, y1, z1);
                    tessellator.func_78375_b(0.0f, 0.0f, 1.0f);
                    tessellator.func_78377_a(x1, y1, z2);
                    tessellator.func_78377_a(x2, y1, z2);
                    tessellator.func_78377_a(x2, y2, z2);
                    tessellator.func_78377_a(x1, y2, z2);
                    tessellator.func_78375_b(-1.0f, 0.0f, 0.0f);
                    tessellator.func_78377_a(x1, y1, z1);
                    tessellator.func_78377_a(x1, y1, z2);
                    tessellator.func_78377_a(x1, y2, z2);
                    tessellator.func_78377_a(x1, y2, z1);
                    tessellator.func_78375_b(1.0f, 0.0f, 0.0f);
                    tessellator.func_78377_a(x2, y1, z1);
                    tessellator.func_78377_a(x2, y2, z1);
                    tessellator.func_78377_a(x2, y2, z2);
                    tessellator.func_78377_a(x2, y1, z2);
                    tessellator.func_78381_a();
                    continue;
                }
                RenderVehicle.func_76980_a((AxisAlignedBB)AxisAlignedBB.func_72330_a((double)part.box.x, (double)part.box.y, (double)part.box.z, (double)(part.box.x + part.box.w), (double)(part.box.y + part.box.h), (double)(part.box.z + part.box.d)));
            }
            if (renderVehicleDebugGeometry) {
                GL11.glColor4f((float)0.0f, (float)0.0f, (float)1.0f, (float)0.3f);
                for (ShootPoint point : type.shootPointsPrimary) {
                    if (point.rootPos.part == EnumDriveablePart.turret) continue;
                    RenderVehicle.func_76980_a((AxisAlignedBB)AxisAlignedBB.func_72330_a((double)(point.rootPos.position.x - 0.25f), (double)(point.rootPos.position.y - 0.25f), (double)(point.rootPos.position.z - 0.25f), (double)(point.rootPos.position.x + 0.25f), (double)(point.rootPos.position.y + 0.25f), (double)(point.rootPos.position.z + 0.25f)));
                }
                GL11.glColor4f((float)0.0f, (float)1.0f, (float)0.0f, (float)0.3f);
                for (ShootPoint point : type.shootPointsSecondary) {
                    if (point.rootPos.part == EnumDriveablePart.turret) continue;
                    RenderVehicle.func_76980_a((AxisAlignedBB)AxisAlignedBB.func_72330_a((double)(point.rootPos.position.x - 0.25f), (double)(point.rootPos.position.y - 0.25f), (double)(point.rootPos.position.z - 0.25f), (double)(point.rootPos.position.x + 0.25f), (double)(point.rootPos.position.y + 0.25f), (double)(point.rootPos.position.z + 0.25f)));
                }
            }
            if (vehicle.ugly) {
                GL11.glDisable((int)2903);
                GL11.glDisable((int)2896);
            }
            GL11.glEnable((int)3553);
            GL11.glEnable((int)2929);
            GL11.glDisable((int)3042);
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        }
        GL11.glPopMatrix();
    }

    public void func_76986_a(Entity entity, double d, double d1, double d2, float f, float f1) {
        this.render((EntityVehicle)entity, d, d1, d2, f, f1);
    }

    private void renderThermalOverlay(ModelVehicle model, EntityVehicle vehicle, float partialTicks) {
        if (!FlansModClient.isThermalVisionActive()) {
            return;
        }
        boolean friendlyColdPhase = ThermalTeamStrobe.isFriendlyDriveable(vehicle) && !ThermalTeamStrobe.isFlashOn(partialTicks);
        float lastX = OpenGlHelper.lastBrightnessX;
        float lastY = OpenGlHelper.lastBrightnessY;
        GL11.glPushAttrib((int)1048575);
        GL11.glPushMatrix();
        if (friendlyColdPhase) {
            FlansModClient.applyThermalColdMaskTexture();
        } else {
            FlansModClient.applyThermalMaskTexture();
        }
        GL11.glDisable((int)2896);
        GL11.glEnable((int)2929);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDepthMask((boolean)false);
        GL11.glEnable((int)32823);
        GL11.glPolygonOffset((float)-1.0f, (float)-1.0f);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
        GL11.glColor4f((float)1.0f, (float)0.0f, (float)1.0f, (float)0.9f);
        model.render(vehicle, partialTicks);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)lastX, (float)lastY);
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }

    private void renderThermalTurretOverlay(ModelVehicle model, EntityVehicle vehicle, float partialTicks) {
        if (!this.beginThermalOverlay(vehicle, partialTicks)) {
            return;
        }
        model.renderTurret(0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f, vehicle, partialTicks);
        this.endThermalOverlay();
    }

    private void renderThermalBarrelOverlay(ModelVehicle model, EntityVehicle vehicle, float partialTicks) {
        if (!this.beginThermalOverlay(vehicle, partialTicks)) {
            return;
        }
        model.renderAnimBarrel(0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f, vehicle, partialTicks);
        this.endThermalOverlay();
    }

    private void renderFancyTrackSide(ModelVehicle model, EntityVehicle vehicle, float partialTicks, boolean right) {
        AnimTrackLink[] links = right ? vehicle.trackLinksRight : vehicle.trackLinksLeft;
        boolean thermal = FlansModClient.isThermalVisionActive();
        boolean batchTracks = ClientPerformanceGovernor.shouldBatchFancyTracks();
        for (int pass = 0; pass < (thermal ? 2 : 1) && (pass != 1 || this.beginThermalOverlay(vehicle, partialTicks)); ++pass) {
            if (batchTracks) {
                model.renderFancyTracksBatched(vehicle, right);
            } else {
                for (int i = 0; i < links.length; ++i) {
                    AnimTrackLink link = links[i];
                    GL11.glPushMatrix();
                    GL11.glTranslatef((float)(link.position.x / 16.0f), (float)(link.position.y / 16.0f), (float)(link.position.z / 16.0f));
                    GL11.glRotatef((float)(RenderVehicle.normalizeDegrees(link.zRot) * 57.29578f), (float)0.0f, (float)0.0f, (float)1.0f);
                    model.renderFancyTracks(vehicle, partialTicks, right, i);
                    GL11.glPopMatrix();
                }
            }
            if (pass != 1) continue;
            this.endThermalOverlay();
        }
    }

    private static float normalizeDegrees(float angle) {
        if ((angle %= 360.0f) > 180.0f) {
            return angle - 360.0f;
        }
        if (angle <= -180.0f) {
            return angle + 360.0f;
        }
        return angle;
    }

    private boolean beginThermalOverlay(EntityVehicle vehicle, float partialTicks) {
        if (!FlansModClient.isThermalVisionActive()) {
            return false;
        }
        boolean friendlyColdPhase = ThermalTeamStrobe.isFriendlyDriveable(vehicle) && !ThermalTeamStrobe.isFlashOn(partialTicks);
        this.thermalOverlayLastX = OpenGlHelper.lastBrightnessX;
        this.thermalOverlayLastY = OpenGlHelper.lastBrightnessY;
        GL11.glPushAttrib((int)1048575);
        GL11.glPushMatrix();
        if (friendlyColdPhase) {
            FlansModClient.applyThermalColdMaskTexture();
        } else {
            FlansModClient.applyThermalMaskTexture();
        }
        GL11.glDisable((int)2896);
        GL11.glEnable((int)2929);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDepthMask((boolean)false);
        GL11.glEnable((int)32823);
        GL11.glPolygonOffset((float)-1.0f, (float)-1.0f);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
        GL11.glColor4f((float)1.0f, (float)0.0f, (float)1.0f, (float)0.9f);
        return true;
    }

    private void endThermalOverlay() {
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)this.thermalOverlayLastX, (float)this.thermalOverlayLastY);
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        DriveableType type = ((EntityDriveable)entity).getDriveableType();
        Paintjob paintjob = type.getPaintjob(((EntityDriveable)entity).getDriveableData().paintjobID);
        return FlansModResourceHandler.getPaintjobTexture(paintjob);
    }

    public boolean handleRenderType(ItemStack item, IItemRenderer.ItemRenderType type) {
        switch (type) {
            case EQUIPPED: 
            case EQUIPPED_FIRST_PERSON: 
            case ENTITY: {
                return Minecraft.func_71410_x().field_71474_y.field_74347_j && item != null && item.func_77973_b() instanceof ItemVehicle && ((ItemVehicle)item.func_77973_b()).type.model != null;
            }
        }
        return false;
    }

    public boolean shouldUseRenderHelper(IItemRenderer.ItemRenderType type, ItemStack item, IItemRenderer.ItemRendererHelper helper) {
        return false;
    }

    public void renderItem(IItemRenderer.ItemRenderType type, ItemStack item, Object ... data) {
        GL11.glPushMatrix();
        if (item != null && item.func_77973_b() instanceof ItemVehicle) {
            VehicleType vehicleType = ((ItemVehicle)item.func_77973_b()).type;
            if (vehicleType.model != null) {
                float scale = 0.5f;
                switch (type) {
                    case ENTITY: {
                        scale = 1.5f;
                        GL11.glRotatef((float)((EntityItem)data[1]).field_70173_aa, (float)0.0f, (float)1.0f, (float)0.0f);
                        break;
                    }
                    case EQUIPPED: {
                        GL11.glRotatef((float)15.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glRotatef((float)15.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                        GL11.glRotatef((float)270.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                        GL11.glTranslatef((float)0.0f, (float)0.15f, (float)-0.4f);
                        scale = 1.0f;
                        break;
                    }
                    case EQUIPPED_FIRST_PERSON: {
                        GL11.glRotatef((float)25.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glRotatef((float)-5.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                        GL11.glTranslatef((float)0.15f, (float)0.45f, (float)-0.6f);
                        break;
                    }
                }
                GL11.glScalef((float)(scale / vehicleType.cameraDistance), (float)(scale / vehicleType.cameraDistance), (float)(scale / vehicleType.cameraDistance));
                Minecraft.func_71410_x().field_71446_o.func_110577_a(FlansModResourceHandler.getPaintjobTexture(vehicleType.getPaintjob(item.func_77960_j())));
                ModelDriveable model = vehicleType.model;
                model.renderMini(vehicleType);
            }
        }
        GL11.glPopMatrix();
    }

    public Vector3f Interpolate(Vector3f current, Vector3f prev, float f1) {
        Vector3f result = new Vector3f(prev.x + (current.x - prev.x) * f1, prev.y + (current.y - prev.y) * f1, prev.z + (current.z - prev.z) * f1);
        return result;
    }
}

