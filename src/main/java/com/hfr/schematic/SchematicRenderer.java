/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.registry.FMLControlledNamespacedRegistry
 *  cpw.mods.fml.common.registry.GameData
 *  net.minecraft.block.Block
 *  net.minecraft.client.renderer.RenderBlocks
 *  net.minecraft.init.Blocks
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.schematic;

import com.hfr.schematic.Schematic;
import cpw.mods.fml.common.registry.FMLControlledNamespacedRegistry;
import cpw.mods.fml.common.registry.GameData;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.init.Blocks;
import org.lwjgl.opengl.GL11;

public class SchematicRenderer {
    private static final FMLControlledNamespacedRegistry<Block> BLOCK_REGISTRY = GameData.getBlockRegistry();
    protected static final RenderBlocks field_94145_f = new RenderBlocks();

    public static void render(Schematic schem, float f0, double x, double y, double z, double cap) {
        GL11.glPushMatrix();
        GL11.glTranslatef((float)0.0f, (float)0.4375f, (float)0.0f);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)768);
        GL11.glDisable((int)3008);
        for (int dx = 0; dx < schem.width; ++dx) {
            for (int dy = 0; dy < schem.height; ++dy) {
                for (int dz = 0; dz < schem.length; ++dz) {
                    Block b;
                    double cx = x + (double)dx;
                    double cy = y + (double)dy;
                    double cz = z + (double)dz;
                    if (Math.sqrt(Math.pow(cx, 2.0) + Math.pow(cy, 2.0) + Math.pow(cz, 2.0)) > cap || (b = (Block)BLOCK_REGISTRY.func_148754_a((int)schem.blocks[dx][dy][dz])) == Blocks.field_150350_a) continue;
                    byte meta = schem.metadata[dx][dy][dz];
                    GL11.glTranslatef((float)dx, (float)dy, (float)dz);
                    GL11.glPushMatrix();
                    field_94145_f.func_147800_a(b, (int)meta, 1.0f);
                    GL11.glPopMatrix();
                    GL11.glTranslatef((float)(-dx), (float)(-dy), (float)(-dz));
                }
            }
        }
        GL11.glDisable((int)3042);
        GL11.glEnable((int)3008);
        GL11.glPopMatrix();
    }
}

