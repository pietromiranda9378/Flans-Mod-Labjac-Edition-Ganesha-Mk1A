/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.common.util.ForgeDirection
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.tileentity;

import com.hfr.blocks.ModBlocks;
import com.hfr.tileentity.machine.TileEntityDuct;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.util.ForgeDirection;
import org.lwjgl.opengl.GL11;

public class RenderDuct
extends TileEntitySpecialRenderer {
    public ResourceLocation oil = new ResourceLocation("hfr", "textures/blocks/oil_duct.png");
    public ResourceLocation gas = new ResourceLocation("hfr", "textures/blocks/gas_duct.png");
    float pixel = 0.0625f;
    float textureP = 0.03125f;

    public void func_147500_a(TileEntity tileentity, double offsetX, double offsetY, double offsetZ, float f) {
        GL11.glTranslated((double)offsetX, (double)offsetY, (double)offsetZ);
        GL11.glDisable((int)2896);
        if (tileentity.func_145838_q() == ModBlocks.oil_duct) {
            this.func_147499_a(this.oil);
        } else {
            this.func_147499_a(this.gas);
        }
        this.drawCore(tileentity);
        TileEntityDuct cable = (TileEntityDuct)tileentity;
        for (int i = 0; i < cable.connections.length; ++i) {
            if (cable.connections[i] == null) continue;
            this.drawConnection(cable.connections[i]);
        }
        GL11.glTranslated((double)(-offsetX), (double)(-offsetY), (double)(-offsetZ));
        GL11.glEnable((int)2896);
    }

    public void drawCore(TileEntity tileentity) {
        Tessellator tesseract = Tessellator.field_78398_a;
        tesseract.func_78382_b();
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(0.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(0.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(0.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(0.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(0.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(0.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(0.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(0.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(0.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(0.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(0.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(0.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78381_a();
    }

    public void drawConnection(ForgeDirection direction) {
        Tessellator tesseract = Tessellator.field_78398_a;
        tesseract.func_78382_b();
        GL11.glTranslatef((float)0.5f, (float)0.5f, (float)0.5f);
        if (direction.equals((Object)ForgeDirection.UP)) {
            // empty if block
        }
        if (direction.equals((Object)ForgeDirection.DOWN)) {
            GL11.glRotatef((float)180.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        }
        if (direction.equals((Object)ForgeDirection.NORTH)) {
            GL11.glRotatef((float)270.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        }
        if (direction.equals((Object)ForgeDirection.SOUTH)) {
            GL11.glRotatef((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        }
        if (direction.equals((Object)ForgeDirection.EAST)) {
            GL11.glRotatef((float)270.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        }
        if (direction.equals((Object)ForgeDirection.WEST)) {
            GL11.glRotatef((float)90.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        }
        GL11.glTranslatef((float)-0.5f, (float)-0.5f, (float)-0.5f);
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), 1.0, (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(10.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), 1.0, (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(10.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), 1.0, (double)(11.0f * this.pixel / 2.0f), (double)(10.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), 1.0, (double)(11.0f * this.pixel / 2.0f), (double)(10.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), 1.0, (double)(11.0f * this.pixel / 2.0f), (double)(10.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), 1.0, (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(10.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), 1.0, (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(10.0f * this.textureP), (double)(5.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), 1.0, (double)(11.0f * this.pixel / 2.0f), (double)(10.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78374_a((double)(11.0f * this.pixel / 2.0f), (double)(1.0f - 11.0f * this.pixel / 2.0f), (double)(11.0f * this.pixel / 2.0f), (double)(5.0f * this.textureP), (double)(0.0f * this.textureP));
        tesseract.func_78381_a();
        GL11.glTranslatef((float)0.5f, (float)0.5f, (float)0.5f);
        if (direction.equals((Object)ForgeDirection.UP)) {
            // empty if block
        }
        if (direction.equals((Object)ForgeDirection.DOWN)) {
            GL11.glRotatef((float)-180.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        }
        if (direction.equals((Object)ForgeDirection.NORTH)) {
            GL11.glRotatef((float)-270.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        }
        if (direction.equals((Object)ForgeDirection.SOUTH)) {
            GL11.glRotatef((float)-90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        }
        if (direction.equals((Object)ForgeDirection.EAST)) {
            GL11.glRotatef((float)-270.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        }
        if (direction.equals((Object)ForgeDirection.WEST)) {
            GL11.glRotatef((float)-90.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        }
        GL11.glTranslatef((float)-0.5f, (float)-0.5f, (float)-0.5f);
    }
}

