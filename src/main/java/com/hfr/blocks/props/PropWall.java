/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.IIcon
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.blocks.props;

import com.hfr.blocks.BlockDummyable;
import com.hfr.blocks.ModBlocks;
import com.hfr.handler.MultiblockHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class PropWall
extends BlockDummyable {
    @SideOnly(value=Side.CLIENT)
    protected IIcon iconModel;

    public PropWall(Material mat) {
        super(mat);
        this.field_149758_A = false;
    }

    public TileEntity func_149915_a(World world, int meta) {
        return null;
    }

    @SideOnly(value=Side.CLIENT)
    public void func_149651_a(IIconRegister iconRegister) {
        if (this == ModBlocks.stone_wall) {
            this.iconModel = iconRegister.func_94245_a("hfr:stone_wall");
            this.field_149761_L = iconRegister.func_94245_a("hfr:stone_wall_icon");
        }
        if (this == ModBlocks.brick_wall) {
            this.iconModel = iconRegister.func_94245_a("hfr:brick_wall");
            this.field_149761_L = iconRegister.func_94245_a("hfr:brick_wall_icon");
        }
        if (this == ModBlocks.great_wall) {
            this.iconModel = iconRegister.func_94245_a("hfr:great_wall");
            this.field_149761_L = iconRegister.func_94245_a("hfr:great_wall_icon");
        }
    }

    @SideOnly(value=Side.CLIENT)
    public IIcon func_149691_a(int side, int meta) {
        if (side == 0) {
            return this.iconModel;
        }
        return this.field_149761_L;
    }

    @Override
    public int[] getDimensions() {
        return MultiblockHandler.wall;
    }

    @Override
    public int getOffset() {
        return 0;
    }

    public AxisAlignedBB func_149668_a(World world, int x, int y, int z) {
        float f = 0.0625f;
        if (world.func_72805_g(x, y, z) == ForgeDirection.UP.ordinal() && world.func_147439_a(x, y + 1, z) != this) {
            return AxisAlignedBB.func_72330_a((double)x, (double)y, (double)z, (double)(x + 1), (double)((float)y + f * 10.0f), (double)(z + 1));
        }
        return AxisAlignedBB.func_72330_a((double)x, (double)y, (double)z, (double)(x + 1), (double)(y + 1), (double)(z + 1));
    }

    public void func_149719_a(IBlockAccess world, int x, int y, int z) {
        float f = 0.0625f;
        if (world.func_72805_g(x, y, z) == ForgeDirection.UP.ordinal() && world.func_147439_a(x, y + 1, z) != this) {
            this.func_149676_a(0.0f, 0.0f, 0.0f, 1.0f, f * 10.0f, 1.0f);
        } else {
            this.func_149676_a(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    @Override
    public int func_149645_b() {
        return 10003;
    }
}

