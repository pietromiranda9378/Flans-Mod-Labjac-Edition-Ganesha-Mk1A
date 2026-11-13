/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.blocks.machine;

import com.hfr.blocks.BlockDummyable;
import com.hfr.handler.MultiblockHandler;
import com.hfr.tileentity.machine.TileEntityMachineWindmill;
import com.hfr.tileentity.machine.TileEntityProxy;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class MachineWindmill
extends BlockDummyable {
    public MachineWindmill(Material p_i45386_1_) {
        super(p_i45386_1_);
    }

    public TileEntity func_149915_a(World world, int meta) {
        if (meta >= 12) {
            return new TileEntityMachineWindmill();
        }
        if (meta >= 6) {
            return new TileEntityProxy();
        }
        return null;
    }

    @Override
    public int func_149645_b() {
        return -1;
    }

    @Override
    public boolean func_149662_c() {
        return false;
    }

    @Override
    public boolean func_149686_d() {
        return false;
    }

    @Override
    public int[] getDimensions() {
        return MultiblockHandler.windmill;
    }

    @Override
    public int getOffset() {
        return 1;
    }

    @Override
    public void func_149689_a(World world, int x, int y, int z, EntityLivingBase player, ItemStack itemStack) {
        super.func_149689_a(world, x, y, z, player, itemStack);
        if (world.field_72995_K) {
            return;
        }
        int k = MathHelper.func_76128_c((double)((double)(player.field_70177_z * 4.0f / 360.0f) + 0.5)) & 3;
        ForgeDirection dir = ForgeDirection.NORTH;
        if (k == 0) {
            dir = ForgeDirection.getOrientation((int)2);
        }
        if (k == 1) {
            dir = ForgeDirection.getOrientation((int)5);
        }
        if (k == 2) {
            dir = ForgeDirection.getOrientation((int)3);
        }
        if (k == 3) {
            dir = ForgeDirection.getOrientation((int)4);
        }
        int xc = x - dir.offsetX * this.getOffset();
        int zc = z - dir.offsetZ * this.getOffset();
        this.makeExtra(world, xc + 1, y, zc);
        this.makeExtra(world, xc - 1, y, zc);
        this.makeExtra(world, xc, y, zc + 1);
        this.makeExtra(world, xc, y, zc - 1);
    }
}

