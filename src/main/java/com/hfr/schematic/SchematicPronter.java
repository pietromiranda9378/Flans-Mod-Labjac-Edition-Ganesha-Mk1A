/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.registry.FMLControlledNamespacedRegistry
 *  cpw.mods.fml.common.registry.GameData
 *  net.minecraft.block.Block
 *  net.minecraft.world.World
 */
package com.hfr.schematic;

import com.hfr.schematic.Schematic;
import cpw.mods.fml.common.registry.FMLControlledNamespacedRegistry;
import cpw.mods.fml.common.registry.GameData;
import net.minecraft.block.Block;
import net.minecraft.world.World;

public class SchematicPronter {
    private static final FMLControlledNamespacedRegistry<Block> BLOCK_REGISTRY = GameData.getBlockRegistry();

    public static void pront(World world, int x, int y, int z, Schematic schem) {
        for (int dx = 0; dx < schem.width; ++dx) {
            for (int dy = 0; dy < schem.height; ++dy) {
                for (int dz = 0; dz < schem.length; ++dz) {
                    Block b = (Block)BLOCK_REGISTRY.func_148754_a((int)schem.blocks[dx][dy][dz]);
                    byte meta = schem.metadata[dx][dy][dz];
                    if (b == null) continue;
                    world.func_147465_d(x + dx, y + dy, z + dz, b, (int)meta, 3);
                }
            }
        }
    }

    public static void delet(World world, int x, int y, int z, Schematic schem) {
        for (int dx = 0; dx < schem.width; ++dx) {
            for (int dy = 0; dy < schem.height; ++dy) {
                for (int dz = 0; dz < schem.length; ++dz) {
                    Block b = (Block)BLOCK_REGISTRY.func_148754_a((int)schem.blocks[dx][dy][dz]);
                    byte meta = schem.metadata[dx][dy][dz];
                    Block wb = world.func_147439_a(x + dx, y + dy, z + dz);
                    int wmeta = world.func_72805_g(x + dx, y + dy, z + dz);
                    if (b == null || b != wb || meta != wmeta) continue;
                    world.func_147468_f(x + dx, y + dy, z + dz);
                }
            }
        }
    }
}

