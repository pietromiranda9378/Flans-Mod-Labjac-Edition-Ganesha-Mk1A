/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.IIcon
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.blocks.props;

import com.hfr.blocks.BlockDummyable;
import com.hfr.handler.MultiblockHandler;
import com.hfr.tileentity.prop.TileEntityBerlin;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class PropBerlin
extends BlockDummyable {
    @SideOnly(value=Side.CLIENT)
    protected IIcon iconModel;

    public PropBerlin(Material mat) {
        super(mat);
        this.field_149758_A = false;
    }

    public TileEntity func_149915_a(World world, int meta) {
        if (meta >= ForgeDirection.UNKNOWN.ordinal()) {
            return new TileEntityBerlin();
        }
        return null;
    }

    @SideOnly(value=Side.CLIENT)
    public void func_149651_a(IIconRegister iconRegister) {
        this.iconModel = iconRegister.func_94245_a("hfr:berlin_wall");
        this.field_149761_L = iconRegister.func_94245_a("hfr:berlin_wall_icon");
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
        return MultiblockHandler.berlin;
    }

    @Override
    public int getOffset() {
        return 0;
    }

    @Override
    public int func_149645_b() {
        return 10004;
    }
}

