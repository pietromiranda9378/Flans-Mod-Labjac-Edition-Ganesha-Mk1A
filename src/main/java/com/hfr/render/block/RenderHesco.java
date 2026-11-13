/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler
 *  net.minecraft.block.Block
 *  net.minecraft.client.renderer.RenderBlocks
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.util.IIcon
 *  net.minecraft.world.IBlockAccess
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.block;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import org.lwjgl.opengl.GL11;

public class RenderHesco
implements ISimpleBlockRenderingHandler {
    public void renderInventoryBlock(Block block, int metadata, int modelId, RenderBlocks renderer) {
        IIcon side = block.func_149691_a(0, metadata);
        IIcon top = block.func_149691_a(1, metadata);
        Tessellator tessellator = Tessellator.field_78398_a;
        GL11.glPushMatrix();
        GL11.glTranslatef((float)-0.5f, (float)-0.5f, (float)-0.5f);
        GL11.glEnable((int)2884);
        tessellator.func_78382_b();
        tessellator.func_78386_a(1.0f, 1.0f, 1.0f);
        tessellator.func_78375_b(0.0f, -1.0f, 0.0f);
        this.addVertex(tessellator, side, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        this.addVertex(tessellator, side, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        this.addVertex(tessellator, side, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        this.addVertex(tessellator, side, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f);
        tessellator.func_78375_b(0.0f, 1.0f, 0.0f);
        this.addVertex(tessellator, top, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f);
        this.addVertex(tessellator, top, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f);
        this.addVertex(tessellator, top, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f);
        this.addVertex(tessellator, top, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f);
        tessellator.func_78375_b(0.0f, 0.0f, -1.0f);
        this.addVertex(tessellator, side, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        this.addVertex(tessellator, side, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f);
        this.addVertex(tessellator, side, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f);
        this.addVertex(tessellator, side, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        tessellator.func_78375_b(0.0f, 0.0f, 1.0f);
        this.addVertex(tessellator, side, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f);
        this.addVertex(tessellator, side, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f);
        this.addVertex(tessellator, side, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f);
        this.addVertex(tessellator, side, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f);
        tessellator.func_78375_b(-1.0f, 0.0f, 0.0f);
        this.addVertex(tessellator, side, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f);
        this.addVertex(tessellator, side, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f);
        this.addVertex(tessellator, side, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f);
        this.addVertex(tessellator, side, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        tessellator.func_78375_b(1.0f, 0.0f, 0.0f);
        this.addVertex(tessellator, side, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        this.addVertex(tessellator, side, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f);
        this.addVertex(tessellator, side, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f);
        this.addVertex(tessellator, side, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f);
        tessellator.func_78381_a();
        GL11.glDisable((int)2884);
        GL11.glPopMatrix();
    }

    private void addVertex(Tessellator tessellator, IIcon icon, float x, float y, float z, float u, float v) {
        tessellator.func_78374_a((double)x, (double)y, (double)z, (double)icon.func_94214_a((double)(u * 16.0f)), (double)icon.func_94207_b((double)(v * 16.0f)));
    }

    public boolean renderWorldBlock(IBlockAccess world, int x, int y, int z, Block block, int modelId, RenderBlocks renderer) {
        return renderer.func_147784_q(block, x, y, z);
    }

    public boolean shouldRender3DInInventory(int modelId) {
        return true;
    }

    public int getRenderId() {
        return 10008;
    }
}

