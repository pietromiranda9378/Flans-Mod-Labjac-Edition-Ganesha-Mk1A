/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.blocks;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockRope
extends Block {
    protected BlockRope(Material mat) {
        super(mat);
    }

    public boolean func_149662_c() {
        return false;
    }

    public boolean func_149686_d() {
        return false;
    }

    public int func_149645_b() {
        return 10007;
    }

    public boolean isLadder(IBlockAccess world, int x, int y, int z, EntityLivingBase entity) {
        return true;
    }

    public AxisAlignedBB func_149668_a(World world, int x, int y, int z) {
        this.func_149719_a((IBlockAccess)world, x, y, z);
        return super.func_149668_a(world, x, y, z);
    }

    public void func_149719_a(IBlockAccess world, int x, int y, int z) {
        this.func_149797_b(world.func_72805_g(x, y, z));
    }

    @SideOnly(value=Side.CLIENT)
    public AxisAlignedBB func_149633_g(World world, int x, int y, int z) {
        this.func_149719_a((IBlockAccess)world, x, y, z);
        return super.func_149633_g(world, x, y, z);
    }

    public void func_149797_b(int meta) {
        float f = 0.125f;
        if (meta == 2) {
            this.func_149676_a(0.25f, 0.0f, 1.0f - f, 0.75f, 1.0f, 1.0f);
        }
        if (meta == 3) {
            this.func_149676_a(0.25f, 0.0f, 0.0f, 0.75f, 1.0f, f);
        }
        if (meta == 4) {
            this.func_149676_a(1.0f - f, 0.0f, 0.25f, 1.0f, 1.0f, 0.75f);
        }
        if (meta == 5) {
            this.func_149676_a(0.0f, 0.0f, 0.25f, f, 1.0f, 0.75f);
        }
    }

    public boolean func_149742_c(World world, int x, int y, int z) {
        return !world.func_147437_c(x - 1, y, z) && !world.func_147437_c(x + 1, y, z) && !world.func_147437_c(x, y, z - 1) && !world.func_147437_c(x, y, z + 1);
    }

    public int func_149660_a(World p_149660_1_, int p_149660_2_, int p_149660_3_, int p_149660_4_, int p_149660_5_, float p_149660_6_, float p_149660_7_, float p_149660_8_, int p_149660_9_) {
        int j1 = p_149660_9_;
        if ((p_149660_9_ == 0 || p_149660_5_ == 2) && p_149660_1_.isSideSolid(p_149660_2_, p_149660_3_, p_149660_4_ + 1, ForgeDirection.NORTH)) {
            j1 = 2;
        }
        if ((j1 == 0 || p_149660_5_ == 3) && p_149660_1_.isSideSolid(p_149660_2_, p_149660_3_, p_149660_4_ - 1, ForgeDirection.SOUTH)) {
            j1 = 3;
        }
        if ((j1 == 0 || p_149660_5_ == 4) && p_149660_1_.isSideSolid(p_149660_2_ + 1, p_149660_3_, p_149660_4_, ForgeDirection.WEST)) {
            j1 = 4;
        }
        if ((j1 == 0 || p_149660_5_ == 5) && p_149660_1_.isSideSolid(p_149660_2_ - 1, p_149660_3_, p_149660_4_, ForgeDirection.EAST)) {
            j1 = 5;
        }
        return j1;
    }

    public void func_149695_a(World world, int x, int y, int z, Block block) {
        int l = world.func_72805_g(x, y, z);
        boolean flag = false;
        if (l == 2 && !world.func_147437_c(x, y, z + 1)) {
            flag = true;
        }
        if (l == 3 && !world.func_147437_c(x, y, z - 1)) {
            flag = true;
        }
        if (l == 4 && !world.func_147437_c(x + 1, y, z)) {
            flag = true;
        }
        if (l == 5 && !world.func_147437_c(x - 1, y, z)) {
            flag = true;
        }
        if (this == world.func_147439_a(x, y + 1, z) && l == world.func_72805_g(x, y + 1, z)) {
            flag = true;
        }
        if (!flag) {
            world.func_147480_a(x, y, z, false);
        }
        super.func_149695_a(world, x, y, z, block);
    }

    public void func_149674_a(World world, int x, int y, int z, Random rand) {
        world.func_147480_a(x, y, z, false);
    }
}

