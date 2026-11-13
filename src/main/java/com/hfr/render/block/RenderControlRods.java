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
 *  net.minecraftforge.client.model.obj.WavefrontObject
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.block;

import com.hfr.main.ResourceManager;
import com.hfr.render.block.ObjUtil;
import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.client.model.obj.WavefrontObject;
import org.lwjgl.opengl.GL11;

public class RenderControlRods
implements ISimpleBlockRenderingHandler {
    public void renderInventoryBlock(Block block, int metadata, int modelId, RenderBlocks renderer) {
        GL11.glPushMatrix();
        Tessellator tessellator = Tessellator.field_78398_a;
        IIcon iicon = block.func_149691_a(0, 0);
        tessellator.func_78386_a(1.0f, 1.0f, 1.0f);
        if (renderer.func_147744_b()) {
            iicon = renderer.field_147840_d;
        }
        GL11.glTranslated((double)0.0, (double)-0.5, (double)0.0);
        GL11.glScaled((double)0.85, (double)0.85, (double)0.85);
        tessellator.func_78382_b();
        ObjUtil.renderWithIcon((WavefrontObject)ResourceManager.rbmk_rods_base, iicon, tessellator, 0.0f, false);
        ObjUtil.renderWithIcon((WavefrontObject)ResourceManager.rbmk_rods, iicon, tessellator, 0.0f, false);
        tessellator.func_78381_a();
        GL11.glPopMatrix();
    }

    public boolean renderWorldBlock(IBlockAccess world, int x, int y, int z, Block block, int modelId, RenderBlocks renderer) {
        Tessellator tessellator = Tessellator.field_78398_a;
        IIcon iicon = block.func_149691_a(0, world.func_72805_g(x, y, z));
        tessellator.func_78380_c(block.func_149677_c(world, x, y, z));
        tessellator.func_78386_a(1.0f, 1.0f, 1.0f);
        if (renderer.func_147744_b()) {
            iicon = renderer.field_147840_d;
        }
        tessellator.func_78372_c((float)x + 0.5f, (float)y, (float)z + 0.5f);
        ObjUtil.renderWithIcon((WavefrontObject)ResourceManager.rbmk_rods_base, iicon, tessellator, 0.0f, true);
        tessellator.func_78372_c((float)(-x) - 0.5f, (float)(-y), (float)(-z) - 0.5f);
        return true;
    }

    public boolean shouldRender3DInInventory(int modelId) {
        return true;
    }

    public int getRenderId() {
        return 10001;
    }
}

