/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.FMLClientHandler
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.IRenderHandler
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.dim;

import cpw.mods.fml.client.FMLClientHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.IRenderHandler;
import org.lwjgl.opengl.GL11;

public class SkyProviderMoon
extends IRenderHandler {
    private static final ResourceLocation earth = new ResourceLocation("hfr:textures/sky/earth.png");
    private static final ResourceLocation sun = new ResourceLocation("minecraft:textures/environment/sun.png");

    public void render(float partialTicks, WorldClient world, Minecraft mc) {
        GL11.glPushMatrix();
        GL11.glDepthMask((boolean)false);
        Tessellator tessellator = Tessellator.field_78398_a;
        GL11.glEnable((int)3553);
        GL11.glBlendFunc((int)770, (int)1);
        GL11.glPushMatrix();
        GL11.glRotatef((float)60.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        GL11.glRotatef((float)-90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(world.func_72826_c(partialTicks) * 360.0f), (float)1.0f, (float)0.0f, (float)0.0f);
        float var12 = 30.0f;
        FMLClientHandler.instance().getClient().field_71446_o.func_110577_a(sun);
        tessellator.func_78382_b();
        tessellator.func_78374_a((double)(-var12), 150.0, (double)(-var12), 0.0, 0.0);
        tessellator.func_78374_a((double)var12, 150.0, (double)(-var12), 0.0, 1.0);
        tessellator.func_78374_a((double)var12, 150.0, (double)var12, 1.0, 1.0);
        tessellator.func_78374_a((double)(-var12), 150.0, (double)var12, 1.0, 0.0);
        tessellator.func_78381_a();
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glDisable((int)3042);
        int size = 15;
        FMLClientHandler.instance().getClient().field_71446_o.func_110577_a(earth);
        tessellator.func_78382_b();
        tessellator.func_78374_a((double)size, (double)(-size + 15), 100.0, 0.0, 1.0);
        tessellator.func_78374_a((double)(-size), (double)(-size + 15), 100.0, 1.0, 1.0);
        tessellator.func_78374_a((double)(-size), (double)(size + 15), 100.0, 1.0, 0.0);
        tessellator.func_78374_a((double)size, (double)(size + 15), 100.0, 0.0, 0.0);
        tessellator.func_78381_a();
        GL11.glPopMatrix();
        GL11.glDepthMask((boolean)true);
        GL11.glPopMatrix();
    }
}

