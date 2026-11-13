/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.Loader
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBow
 *  net.minecraft.item.ItemFishingRod
 *  net.minecraft.item.ItemShears
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.ItemSword
 *  net.minecraft.item.ItemTool
 *  net.minecraft.potion.Potion
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.virtualreality;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.RemoteDroneClientControl;
import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.virtualreality.LibidoListener;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.guns.ItemGrenade;
import cpw.mods.fml.common.Loader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class SexDoll
extends Render {
    ModelBiped biped = new ModelBiped();
    private boolean angelicaCompatibilityPass;
    private boolean thermalCompatibilityPass;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void func_76986_a(Entity p_76986_1_, double d, double d1, double d2, float f, float f1) {
        if (Loader.isModLoaded((String)"angelica") && !this.angelicaCompatibilityPass) {
            return;
        }
        if (Minecraft.func_71410_x().field_71474_y.field_74320_O != 0 || RemoteDroneClientControl.getActivePlane() != null) {
            return;
        }
        EntityClientPlayerMP p = Minecraft.func_71410_x().field_71439_g;
        if (p == null || p.field_70154_o instanceof EntitySeat) {
            return;
        }
        float previousLightmapX = OpenGlHelper.lastBrightnessX;
        float previousLightmapY = OpenGlHelper.lastBrightnessY;
        int brightness = p.func_70070_b(f1);
        float playerLightX = brightness & 0xFFFF;
        float playerLightY = brightness >>> 16;
        GL11.glPushAttrib((int)1048575);
        GL11.glPushMatrix();
        try {
            if (this.thermalCompatibilityPass) {
                FlansModClient.applyThermalMaskTexture();
                GL11.glDisable((int)2896);
                GL11.glEnable((int)2929);
                GL11.glEnable((int)3042);
                GL11.glBlendFunc((int)770, (int)1);
                GL11.glDepthMask((boolean)false);
                GL11.glEnable((int)32823);
                GL11.glPolygonOffset((float)-1.0f, (float)-1.0f);
                OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
                GL11.glColor4f((float)1.0f, (float)0.0f, (float)1.0f, (float)0.9f);
            } else {
                GL11.glEnable((int)2896);
                GL11.glEnable((int)2903);
                GL11.glEnable((int)32826);
                OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)playerLightX, (float)playerLightY);
                GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            }
            GL11.glScaled((double)1.0, (double)1.0, (double)1.0);
            GL11.glRotated((double)180.0, (double)1.0, (double)0.0, (double)0.0);
            GL11.glRotated((double)Minecraft.func_71410_x().field_71439_g.field_70177_z, (double)0.0, (double)1.0, (double)0.0);
            GL11.glRotated((double)0.0, (double)1.0, (double)0.0, (double)0.0);
            GL11.glTranslated((double)0.0, (double)0.2, (double)0.4);
            if (p.func_70093_af()) {
                GL11.glTranslated((double)0.0, (double)-0.1, (double)0.0);
            }
            Minecraft.func_71410_x().field_71446_o.func_110577_a(p.func_110306_p());
            double motx = p.field_70159_w;
            double motz = p.field_70179_y;
            double xz = Math.sqrt(Math.pow(motx, 2.0) + Math.pow(motz, 2.0));
            if (xz > 0.18) {
                xz = 0.18;
            }
            this.biped.field_78113_g.field_78795_f = (float)(-(xz * Math.cos((double)Minecraft.func_71386_F() / 100.0) * 10.0));
            this.biped.field_78112_f.field_78795_f = (float)(xz * Math.cos((double)Minecraft.func_71386_F() / 100.0) * 10.0);
            this.biped.field_78113_g.field_78808_h = (float)Math.cos((double)Minecraft.func_71386_F() / 1000.0 + Math.PI) / 10.0f - 0.2f;
            this.biped.field_78112_f.field_78808_h = (float)Math.cos((double)Minecraft.func_71386_F() / 1000.0) / 10.0f + 0.2f;
            if (p.func_70115_ae()) {
                this.biped.field_78124_i.field_78795_f = -1.5f;
                this.biped.field_78123_h.field_78795_f = -1.5f;
                this.biped.field_78124_i.field_78796_g = -0.3f;
                this.biped.field_78123_h.field_78796_g = 0.3f;
            } else {
                this.biped.field_78124_i.field_78796_g = 0.0f;
                this.biped.field_78123_h.field_78796_g = 0.0f;
                this.biped.field_78124_i.field_78795_f = (float)(xz * Math.cos((double)Minecraft.func_71386_F() / 100.0) * 10.0);
                this.biped.field_78123_h.field_78795_f = (float)(-(xz * Math.cos((double)Minecraft.func_71386_F() / 100.0) * 10.0));
            }
            if (p.func_70093_af()) {
                this.biped.field_78115_e.field_78795_f = 0.3f;
                GL11.glPushMatrix();
                GL11.glTranslated((double)0.0, (double)0.0, (double)0.25);
                if (!p.func_70644_a(Potion.field_76441_p)) {
                    this.biped.field_78124_i.func_78785_a(0.0625f);
                    this.biped.field_78123_h.func_78785_a(0.0625f);
                }
                GL11.glPopMatrix();
            } else {
                this.biped.field_78115_e.field_78795_f = 0.0f;
                if (!p.func_70644_a(Potion.field_76441_p)) {
                    this.biped.field_78124_i.func_78785_a(0.0625f);
                    this.biped.field_78123_h.func_78785_a(0.0625f);
                }
            }
            if (!p.func_70644_a(Potion.field_76441_p)) {
                this.biped.field_78115_e.func_78785_a(0.0625f);
            }
            double swing = p.func_70678_g(f1);
            double aa = Math.sin(swing * Math.PI);
            double bb = Math.sin(swing * Math.PI * 2.0);
            this.biped.field_78112_f.field_78808_h = (float)((double)this.biped.field_78112_f.field_78808_h + bb / 2.0);
            this.biped.field_78112_f.field_78795_f = (float)((double)this.biped.field_78112_f.field_78795_f - aa * 1.5);
            float grenadeHold = this.getGrenadeHoldProgress(p.func_70694_bm());
            if (p.func_70694_bm() != null) {
                this.biped.field_78112_f.field_78795_f -= 0.4f;
            }
            if (grenadeHold > 0.0f) {
                float pulse = (float)Math.sin((double)Minecraft.func_71386_F() / 180.0) * 0.04f;
                this.biped.field_78112_f.field_78795_f -= 1.15f * grenadeHold + pulse;
                this.biped.field_78112_f.field_78796_g -= 0.25f * grenadeHold;
                this.biped.field_78112_f.field_78808_h += 0.55f * grenadeHold;
            }
            if (LibidoListener.yenielgoster) {
                if (!p.func_70644_a(Potion.field_76441_p)) {
                    this.biped.field_78113_g.func_78785_a(0.0625f);
                    this.biped.field_78112_f.func_78785_a(0.0625f);
                }
                if (p.func_70694_bm() != null) {
                    GL11.glPushMatrix();
                    EntityItem e = new EntityItem(p.field_70170_p, 0.0, 0.0, 0.0, p.func_70694_bm());
                    e.field_70290_d = 0.0f;
                    double a = Math.cos((double)Minecraft.func_71386_F() / 1000.0) / 22.0 + (double)0.15f;
                    GL11.glRotated((double)180.0, (double)1.0, (double)0.0, (double)0.0);
                    GL11.glTranslated((double)(-0.365 + (double)(0.1f * grenadeHold)), (double)(0.05f * grenadeHold), (double)(-0.05f * grenadeHold));
                    GL11.glRotated((double)(this.biped.field_78112_f.field_78808_h * -50.0f), (double)0.0, (double)0.0, (double)1.0);
                    GL11.glRotated((double)(this.biped.field_78112_f.field_78795_f * 50.0f - 65.0f * grenadeHold), (double)1.0, (double)0.0, (double)0.0);
                    GL11.glTranslated((double)(0.22f * grenadeHold), (double)(-0.8 + (double)(0.38f * grenadeHold)), (double)(-0.32f * grenadeHold));
                    GL11.glRotated((double)(90.0f - 70.0f * grenadeHold), (double)1.0, (double)0.0, (double)0.0);
                    GL11.glRotated((double)(40.0f * grenadeHold), (double)0.0, (double)0.0, (double)1.0);
                    GL11.glTranslated((double)0.0, (double)(0.1 + (double)(0.16f * grenadeHold)), (double)(-0.15 - (double)(0.18f * grenadeHold)));
                    Item it = p.func_70694_bm().func_77973_b();
                    if (it instanceof ItemTool || it instanceof ItemSword || it instanceof ItemBow || it instanceof ItemFishingRod || !(it instanceof ItemShears)) {
                        // empty if block
                    }
                    GL11.glScaled((double)0.75, (double)0.75, (double)0.75);
                    RenderManager.field_78727_a.func_147940_a((Entity)e, 0.0, 0.0, 0.0, 0.0f, 0.0f);
                    GL11.glPopMatrix();
                    Minecraft.func_71410_x().field_71446_o.func_110577_a(p.func_110306_p());
                    GL11.glColor3d((double)1.0, (double)1.0, (double)1.0);
                }
            }
            LibidoListener.sekiller.forEach(t -> {
                int i;
                ModelCustomArmour m = (ModelCustomArmour)t.GetModel();
                Minecraft.func_71410_x().field_71446_o.func_110577_a(new ResourceLocation("flansmod:armor/" + t.armourTextureName + "_" + (t.type == 2 ? "2" : "1") + ".png"));
                if (LibidoListener.yenielgoster) {
                    for (i = 0; i < m.rightArmModel.length; ++i) {
                        m.rightArmModel[i].field_78795_f = this.biped.field_78112_f.field_78795_f;
                        m.rightArmModel[i].field_78796_g = this.biped.field_78112_f.field_78796_g;
                        m.rightArmModel[i].field_78808_h = this.biped.field_78112_f.field_78808_h;
                        m.rightArmModel[i].field_78800_c = this.biped.field_78112_f.field_78800_c;
                        m.rightArmModel[i].field_78797_d = this.biped.field_78112_f.field_78797_d;
                        m.rightArmModel[i].field_78798_e = this.biped.field_78112_f.field_78798_e;
                        m.rightArmModel[i].func_78785_a(0.0625f);
                    }
                    for (i = 0; i < m.leftArmModel.length; ++i) {
                        m.leftArmModel[i].field_78795_f = this.biped.field_78113_g.field_78795_f;
                        m.leftArmModel[i].field_78796_g = this.biped.field_78113_g.field_78796_g;
                        m.leftArmModel[i].field_78808_h = this.biped.field_78113_g.field_78808_h;
                        m.leftArmModel[i].field_78800_c = this.biped.field_78113_g.field_78800_c;
                        m.leftArmModel[i].field_78797_d = this.biped.field_78113_g.field_78797_d;
                        m.leftArmModel[i].field_78798_e = this.biped.field_78113_g.field_78798_e;
                        m.leftArmModel[i].func_78785_a(0.0625f);
                    }
                }
                GL11.glPushMatrix();
                GL11.glTranslated((double)0.0, (double)-0.001, (double)0.0);
                for (i = 0; i < m.bodyModel.length; ++i) {
                    m.bodyModel[i].field_78795_f = this.biped.field_78115_e.field_78795_f;
                    m.bodyModel[i].field_78796_g = this.biped.field_78115_e.field_78796_g;
                    m.bodyModel[i].field_78808_h = this.biped.field_78115_e.field_78808_h;
                    m.bodyModel[i].field_78800_c = this.biped.field_78115_e.field_78800_c;
                    m.bodyModel[i].field_78797_d = this.biped.field_78115_e.field_78797_d;
                    m.bodyModel[i].field_78798_e = this.biped.field_78115_e.field_78798_e;
                    m.bodyModel[i].func_78785_a(0.0625f);
                }
                GL11.glPopMatrix();
                GL11.glPushMatrix();
                if (p.func_70093_af()) {
                    GL11.glTranslated((double)0.0, (double)0.0, (double)0.25);
                }
                for (i = 0; i < m.leftLegModel.length; ++i) {
                    m.leftLegModel[i].field_78795_f = this.biped.field_78124_i.field_78795_f;
                    m.leftLegModel[i].field_78796_g = this.biped.field_78124_i.field_78796_g;
                    m.leftLegModel[i].field_78808_h = this.biped.field_78124_i.field_78808_h;
                    m.leftLegModel[i].field_78800_c = this.biped.field_78124_i.field_78800_c;
                    m.leftLegModel[i].field_78797_d = this.biped.field_78124_i.field_78797_d;
                    m.leftLegModel[i].field_78798_e = this.biped.field_78124_i.field_78798_e;
                    m.leftLegModel[i].func_78785_a(0.0625f);
                }
                for (i = 0; i < m.rightLegModel.length; ++i) {
                    m.rightLegModel[i].field_78795_f = this.biped.field_78123_h.field_78795_f;
                    m.rightLegModel[i].field_78796_g = this.biped.field_78123_h.field_78796_g;
                    m.rightLegModel[i].field_78808_h = this.biped.field_78123_h.field_78808_h;
                    m.rightLegModel[i].field_78800_c = this.biped.field_78123_h.field_78800_c;
                    m.rightLegModel[i].field_78797_d = this.biped.field_78123_h.field_78797_d;
                    m.rightLegModel[i].field_78798_e = this.biped.field_78123_h.field_78798_e;
                    m.rightLegModel[i].func_78785_a(0.0625f);
                }
                GL11.glPopMatrix();
            });
            this.biped.field_78091_s = false;
            GL11.glTranslated((double)1.0, (double)0.0, (double)0.0);
            float f2 = Minecraft.func_71386_F();
        }
        finally {
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)previousLightmapX, (float)previousLightmapY);
            GL11.glPopMatrix();
            GL11.glPopAttrib();
        }
    }

    public void renderAngelicaCompatibilityPass(float partialTicks) {
        Minecraft mc = Minecraft.func_71410_x();
        if (mc == null || mc.field_71439_g == null) {
            return;
        }
        this.angelicaCompatibilityPass = true;
        try {
            this.func_76986_a((Entity)mc.field_71439_g, 0.0, 0.0, 0.0, mc.field_71439_g.field_70177_z, partialTicks);
        }
        finally {
            this.angelicaCompatibilityPass = false;
        }
    }

    public void renderThermalCompatibilityPass(float partialTicks) {
        Minecraft mc = Minecraft.func_71410_x();
        if (mc == null || mc.field_71439_g == null || !FlansModClient.isThermalVisionActive()) {
            return;
        }
        if (RemoteDroneClientControl.getActivePlane() != null) {
            this.renderRemotePlayerThermalTarget(partialTicks);
            return;
        }
        this.angelicaCompatibilityPass = true;
        this.thermalCompatibilityPass = true;
        try {
            this.func_76986_a((Entity)mc.field_71439_g, 0.0, 0.0, 0.0, mc.field_71439_g.field_70177_z, partialTicks);
        }
        finally {
            this.thermalCompatibilityPass = false;
            this.angelicaCompatibilityPass = false;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void renderRemotePlayerThermalTarget(float partialTicks) {
        Minecraft mc = Minecraft.func_71410_x();
        EntityClientPlayerMP player = mc.field_71439_g;
        Render playerRenderer = RenderManager.field_78727_a.func_78713_a((Entity)player);
        if (playerRenderer == null || playerRenderer == this || player.func_82150_aj()) {
            return;
        }
        float previousLightmapX = OpenGlHelper.lastBrightnessX;
        float previousLightmapY = OpenGlHelper.lastBrightnessY;
        GL11.glPushAttrib((int)1048575);
        GL11.glPushMatrix();
        try {
            FlansModClient.applyThermalMaskTexture();
            GL11.glDisable((int)2896);
            GL11.glEnable((int)2929);
            GL11.glEnable((int)3042);
            GL11.glBlendFunc((int)770, (int)1);
            GL11.glDepthMask((boolean)false);
            GL11.glEnable((int)32823);
            GL11.glPolygonOffset((float)-1.0f, (float)-1.0f);
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
            GL11.glColor4f((float)1.0f, (float)0.0f, (float)1.0f, (float)0.9f);
            double x = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * (double)partialTicks - RenderManager.field_78725_b;
            double y = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * (double)partialTicks - RenderManager.field_78726_c;
            double z = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * (double)partialTicks - RenderManager.field_78723_d;
            playerRenderer.func_76986_a((Entity)player, x, y, z, player.field_70177_z, partialTicks);
        }
        finally {
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)previousLightmapX, (float)previousLightmapY);
            GL11.glPopMatrix();
            GL11.glPopAttrib();
        }
    }

    private float getGrenadeHoldProgress(ItemStack stack) {
        float use;
        if (stack == null || !(stack.func_77973_b() instanceof ItemGrenade)) {
            return 0.0f;
        }
        ItemGrenade grenade = (ItemGrenade)stack.func_77973_b();
        if (!grenade.type.holdToThrow) {
            return 0.0f;
        }
        Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71462_r != null || !Mouse.isButtonDown((int)0) && !Mouse.isButtonDown((int)1)) {
            return 0.0f;
        }
        EntityClientPlayerMP player = mc.field_71439_g;
        float f = use = player == null ? 0.0f : (float)Math.min(player.func_71057_bx(), 8) / 8.0f;
        if (use <= 0.0f) {
            use = 1.0f;
        }
        float sway = (float)Math.sin((double)Minecraft.func_71386_F() / 220.0) * 0.04f;
        return Math.max(0.0f, Math.min(1.0f, 0.25f + 0.75f * use + sway));
    }

    protected ResourceLocation func_110775_a(Entity p_110775_1_) {
        return new ResourceLocation("flansmod:textures/asd.png");
    }
}

