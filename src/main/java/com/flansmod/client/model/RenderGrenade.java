/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.IItemRenderer
 *  net.minecraftforge.client.IItemRenderer$ItemRenderType
 *  net.minecraftforge.client.IItemRenderer$ItemRendererHelper
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.driveables.VehicleType;
import com.flansmod.common.guns.EntityGrenade;
import com.flansmod.common.guns.GrenadeType;
import com.flansmod.common.guns.ItemGrenade;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.IItemRenderer;
import org.lwjgl.opengl.GL11;

public class RenderGrenade
extends Render
implements IItemRenderer {
    public RenderGrenade() {
        this.field_76989_e = 0.1f;
    }

    public void render(EntityGrenade grenade, double d, double d1, double d2, float f, float f1) {
        this.func_110777_b(grenade);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)d), (float)((float)d1), (float)((float)d2));
        GL11.glRotatef((float)270.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        if (grenade.stuck) {
            GL11.glRotatef((float)(180.0f - grenade.axes.getYaw()), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)grenade.axes.getPitch(), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)grenade.axes.getRoll(), (float)1.0f, (float)0.0f, (float)0.0f);
        } else {
            float dRoll;
            float dPitch;
            float dYaw;
            for (dYaw = grenade.axes.getYaw() - grenade.field_70126_B; dYaw > 180.0f; dYaw -= 360.0f) {
            }
            while (dYaw <= -180.0f) {
                dYaw += 360.0f;
            }
            for (dPitch = grenade.axes.getPitch() - grenade.field_70127_C; dPitch > 180.0f; dPitch -= 360.0f) {
            }
            while (dPitch <= -180.0f) {
                dPitch += 360.0f;
            }
            for (dRoll = grenade.axes.getRoll() - grenade.prevRotationRoll; dRoll > 180.0f; dRoll -= 360.0f) {
            }
            while (dRoll <= -180.0f) {
                dRoll += 360.0f;
            }
            GL11.glRotatef((float)(180.0f - grenade.field_70126_B - dYaw * f1), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(grenade.field_70127_C + dPitch * f1), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)(grenade.prevRotationRoll + dRoll * f1), (float)1.0f, (float)0.0f, (float)0.0f);
        }
        ModelBase model = grenade.type.model;
        if (model != null) {
            model.func_78088_a((Entity)grenade, 0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
            this.renderThermalModel(model, grenade);
        }
        VehicleType selectedType = null;
        PlaneType selectedTypeP = null;
        selectedType = VehicleType.getVehicle(grenade.MasterVehicleClient);
        selectedTypeP = PlaneType.getPlane(grenade.MasterVehicleClient);
        if (selectedType != null && selectedType instanceof VehicleType) {
            GL11.glScalef((float)(selectedType.modelScale / 100.0f), (float)(selectedType.modelScale / 100.0f), (float)(selectedType.modelScale / 100.0f));
            GL11.glRotatef((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)30.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glRotatef((float)270.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(FlansModResourceHandler.getTexture(selectedType));
            if (selectedType.model != null) {
                selectedType.model.renderTurretLoss(selectedType);
            }
        }
        if (selectedTypeP != null && selectedTypeP instanceof PlaneType) {
            GL11.glScalef((float)(selectedTypeP.modelScale / 100.0f), (float)(selectedTypeP.modelScale / 100.0f), (float)(selectedTypeP.modelScale / 100.0f));
            GL11.glRotatef((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)30.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glRotatef((float)270.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(FlansModResourceHandler.getTexture(selectedTypeP));
            if (selectedTypeP.model != null && grenade.type.WingGore) {
                selectedTypeP.model.renderWingLoss(selectedTypeP);
            }
        }
        GL11.glPopMatrix();
    }

    private void renderThermalModel(ModelBase model, EntityGrenade grenade) {
        if (!FlansModClient.isThermalVisionActive()) {
            return;
        }
        float lastLightX = OpenGlHelper.lastBrightnessX;
        float lastLightY = OpenGlHelper.lastBrightnessY;
        GL11.glPushAttrib((int)1048575);
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2896);
        GL11.glEnable((int)2929);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDepthMask((boolean)false);
        GL11.glEnable((int)32823);
        GL11.glPolygonOffset((float)-1.0f, (float)-1.0f);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
        GL11.glColor4f((float)1.0f, (float)0.0f, (float)1.0f, (float)0.9f);
        model.func_78088_a((Entity)grenade, 0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)lastLightX, (float)lastLightY);
        GL11.glPopAttrib();
    }

    public void func_76986_a(Entity entity, double d, double d1, double d2, float f, float f1) {
        this.render((EntityGrenade)entity, d, d1, d2, f, f1);
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        ResourceLocation texture = FlansModResourceHandler.getTexture(((EntityGrenade)entity).type);
        if (texture == null) {
            return FlansModResourceHandler.getIcon(((EntityGrenade)entity).type);
        }
        return texture;
    }

    public boolean handleRenderType(ItemStack item, IItemRenderer.ItemRenderType type) {
        switch (type) {
            case EQUIPPED: 
            case EQUIPPED_FIRST_PERSON: 
            case ENTITY: {
                return item != null && item.func_77973_b() instanceof ItemGrenade && ((ItemGrenade)item.func_77973_b()).type.model != null;
            }
        }
        return false;
    }

    public boolean shouldUseRenderHelper(IItemRenderer.ItemRenderType type, ItemStack item, IItemRenderer.ItemRendererHelper helper) {
        return false;
    }

    public void renderItem(IItemRenderer.ItemRenderType type, ItemStack item, Object ... data) {
        GL11.glPushMatrix();
        if (item != null && item.func_77973_b() instanceof ItemGrenade) {
            GrenadeType grenadeType = ((ItemGrenade)item.func_77973_b()).type;
            if (grenadeType.model != null) {
                float scale = 1.0f;
                switch (type) {
                    case ENTITY: {
                        scale = 2.5f;
                        GL11.glRotatef((float)((EntityItem)data[1]).field_70173_aa, (float)0.0f, (float)1.0f, (float)0.0f);
                        GL11.glTranslatef((float)0.0f, (float)0.325f, (float)0.0f);
                        break;
                    }
                    case EQUIPPED: {
                        scale = 1.35f;
                        GL11.glRotatef((float)35.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glRotatef((float)-5.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                        GL11.glTranslatef((float)0.75f, (float)-0.22f, (float)-0.08f);
                        GL11.glTranslatef((float)0.0f, (float)0.25f, (float)0.0f);
                        break;
                    }
                    case EQUIPPED_FIRST_PERSON: {
                        scale = 2.4f;
                        GL11.glRotatef((float)25.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glRotatef((float)-5.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                        GL11.glTranslatef((float)0.15f, (float)0.2f, (float)-0.6f);
                        GL11.glTranslatef((float)0.0f, (float)0.25f, (float)0.0f);
                        break;
                    }
                }
                GL11.glScalef((float)scale, (float)scale, (float)scale);
                Minecraft.func_71410_x().field_71446_o.func_110577_a(FlansModResourceHandler.getTexture(grenadeType));
                ModelBase model = grenadeType.model;
                model.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            }
        }
        GL11.glPopMatrix();
    }
}

