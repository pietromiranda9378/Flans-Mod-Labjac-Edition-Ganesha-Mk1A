/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.init.Blocks
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.BiomeGenBase
 *  net.minecraft.world.biome.BiomeGenBase$Height
 */
package com.hfr.dim;

import com.hfr.blocks.ModBlocks;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeGenMoon
extends BiomeGenBase {
    public static final BiomeGenBase.Height height = new BiomeGenBase.Height(0.125f, 0.05f);

    public BiomeGenMoon(int id) {
        super(id);
        this.func_76735_a("Moon");
        this.func_76745_m();
        this.field_76762_K.clear();
        this.field_76761_J.clear();
        this.field_76755_L.clear();
        this.field_82914_M.clear();
        this.field_76760_I.field_76808_K = false;
        this.func_150570_a(height);
        this.field_76752_A = ModBlocks.soil_moon;
        this.field_76753_B = ModBlocks.soil_moon;
    }

    public void func_150573_a(World world, Random rand, Block[] blocks, byte[] meta, int x, int z, double noise) {
        boolean flag = true;
        Block block = this.field_76752_A;
        byte b0 = (byte)(this.field_150604_aj & 0xFF);
        Block block1 = this.field_76753_B;
        int k = -1;
        int l = (int)(noise / 3.0 + 3.0 + rand.nextDouble() * 0.25);
        int i1 = x & 0xF;
        int j1 = z & 0xF;
        int k1 = blocks.length / 256;
        for (int l1 = 255; l1 >= 0; --l1) {
            int i2 = (j1 * 16 + i1) * k1 + l1;
            if (l1 <= 0 + rand.nextInt(5)) {
                blocks[i2] = Blocks.field_150357_h;
                continue;
            }
            Block block2 = blocks[i2];
            if (block2 != null && block2.func_149688_o() != Material.field_151579_a) {
                if (block2 != Blocks.field_150348_b) continue;
                if (k == -1) {
                    if (l <= 0) {
                        block = null;
                        b0 = 0;
                        block1 = Blocks.field_150348_b;
                    } else if (l1 >= 59 && l1 <= 64) {
                        block = this.field_76752_A;
                        b0 = (byte)(this.field_150604_aj & 0xFF);
                        block1 = this.field_76753_B;
                    }
                    if (l1 < 63 && (block == null || block.func_149688_o() == Material.field_151579_a)) {
                        if (this.func_150564_a(x, l1, z) < 0.15f) {
                            block = this.field_76752_A;
                            b0 = 0;
                        } else {
                            block = this.field_76752_A;
                            b0 = 0;
                        }
                    }
                    k = l;
                    if (l1 >= 62) {
                        blocks[i2] = block;
                        meta[i2] = b0;
                        continue;
                    }
                    if (l1 < 56 - l) {
                        block = null;
                        block1 = Blocks.field_150348_b;
                        blocks[i2] = Blocks.field_150351_n;
                        continue;
                    }
                    blocks[i2] = block1;
                    continue;
                }
                if (k <= 0) continue;
                blocks[i2] = block1;
                if (--k != 0 || block1 != Blocks.field_150354_m) continue;
                k = rand.nextInt(4) + Math.max(0, l1 - 63);
                block1 = Blocks.field_150322_A;
                continue;
            }
            k = -1;
        }
    }
}

