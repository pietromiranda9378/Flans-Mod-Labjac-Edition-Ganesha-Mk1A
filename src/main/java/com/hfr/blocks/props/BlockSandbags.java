/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package com.hfr.blocks.props;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockSandbags
extends Block {
    public BlockSandbags(Material mat) {
        super(mat);
    }

    public boolean func_149662_c() {
        return false;
    }

    public void func_149719_a(IBlockAccess world, int x, int y, int z) {
        float f = 0.0625f;
        if (world.func_72805_g(x, y, z) < 4) {
            this.func_149676_a(4.0f * f, 0.0f, 0.0f, 12.0f * f, 1.0f, 1.0f);
        } else {
            this.func_149676_a(0.0f, 0.0f, 4.0f * f, 1.0f, 1.0f, 12.0f * f);
        }
    }

    public AxisAlignedBB func_149668_a(World world, int x, int y, int z) {
        float f = 0.0625f;
        if (world.func_72805_g(x, y, z) < 4) {
            this.func_149676_a(4.0f * f, 0.0f, 0.0f, 12.0f * f, 1.0f, 1.0f);
            return AxisAlignedBB.func_72330_a((double)((double)x + this.field_149759_B), (double)((double)y + this.field_149760_C), (double)((double)z + this.field_149754_D), (double)((double)x + this.field_149755_E), (double)((double)y + this.field_149756_F), (double)((double)z + this.field_149757_G));
        }
        this.func_149676_a(0.0f, 0.0f, 4.0f * f, 1.0f, 1.0f, 12.0f * f);
        return AxisAlignedBB.func_72330_a((double)((double)x + this.field_149759_B), (double)((double)y + this.field_149760_C), (double)((double)z + this.field_149754_D), (double)((double)x + this.field_149755_E), (double)((double)y + this.field_149756_F), (double)((double)z + this.field_149757_G));
    }

    public int func_149645_b() {
        return 10006;
    }

    public boolean func_149686_d() {
        return false;
    }

    public void func_149689_a(World world, int x, int y, int z, EntityLivingBase player, ItemStack itemStack) {
        int i = MathHelper.func_76128_c((double)((double)(player.field_70177_z * 4.0f / 360.0f) + 0.5)) & 3;
        if (i == 0) {
            world.func_72921_c(x, y, z, 5, 2);
        }
        if (i == 1) {
            world.func_72921_c(x, y, z, 3, 2);
        }
        if (i == 2) {
            world.func_72921_c(x, y, z, 4, 2);
        }
        if (i == 3) {
            world.func_72921_c(x, y, z, 2, 2);
        }
    }
}

