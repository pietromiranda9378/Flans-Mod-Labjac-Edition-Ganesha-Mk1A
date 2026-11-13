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

public class RenderBerliner
implements ISimpleBlockRenderingHandler {
    public boolean renderWorldBlock(IBlockAccess world, int x, int y, int z, Block block, int modelId, RenderBlocks renderer) {
        Tessellator tessellator = Tessellator.field_78398_a;
        IIcon iicon = block.func_149691_a(0, world.func_72805_g(x, y, z));
        tessellator.func_78380_c(block.func_149677_c(world, x, y, z));
        tessellator.func_78386_a(1.0f, 1.0f, 1.0f);
        if (renderer.func_147744_b()) {
            iicon = renderer.field_147840_d;
        }
        if (world.func_72805_g(x, y, z) < 12) {
            return true;
        }
        float rot = 0.0f;
        float p = 0.0625f;
        float offX = x;
        float offY = y;
        float offZ = z;
        switch (world.func_72805_g(x, y, z) - 10) {
            case 2: {
                rot = 90.0f;
                offX += 1.0f;
                offZ += 0.5f;
                break;
            }
            case 4: {
                rot = 180.0f;
                offX += 0.5f;
                break;
            }
            case 3: {
                rot = 270.0f;
                offZ += 0.5f;
                break;
            }
            case 5: {
                rot = 0.0f;
                offX += 0.5f;
                offZ += 1.0f;
            }
        }
        tessellator.func_78372_c(offX, offY, offZ);
        ObjUtil.renderWithIcon((WavefrontObject)ResourceManager.berliner, iicon, tessellator, (float)((double)rot * Math.PI / 180.0), true);
        tessellator.func_78372_c(-offX, -offY, -offZ);
        return true;
    }

    public boolean shouldRender3DInInventory(int modelId) {
        return false;
    }

    public int getRenderId() {
        return 10004;
    }

    public void renderInventoryBlock(Block block, int metadata, int modelId, RenderBlocks renderer) {
    }
}

