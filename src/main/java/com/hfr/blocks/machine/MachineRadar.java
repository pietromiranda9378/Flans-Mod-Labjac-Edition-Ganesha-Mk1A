/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.internal.FMLNetworkHandler
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package com.hfr.blocks.machine;

import com.hfr.main.MainRegistry;
import com.hfr.tileentity.machine.TileEntityMachineRadar;
import cpw.mods.fml.common.network.internal.FMLNetworkHandler;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class MachineRadar
extends BlockContainer {
    public MachineRadar(Material p_i45386_1_) {
        super(p_i45386_1_);
    }

    public TileEntity func_149915_a(World p_149915_1_, int p_149915_2_) {
        return new TileEntityMachineRadar();
    }

    public int func_149645_b() {
        return -1;
    }

    public boolean func_149662_c() {
        return false;
    }

    public boolean func_149686_d() {
        return false;
    }

    public boolean func_149727_a(World world, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        if (!player.func_70093_af()) {
            TileEntityMachineRadar entity = (TileEntityMachineRadar)world.func_147438_o(x, y, z);
            if (entity != null) {
                FMLNetworkHandler.openGui((EntityPlayer)player, (Object)MainRegistry.instance, (int)0, (World)world, (int)x, (int)y, (int)z);
            }
            return true;
        }
        return false;
    }

    public boolean func_149744_f() {
        return !MainRegistry.comparator;
    }

    public int func_149709_b(IBlockAccess world, int x, int y, int z, int m) {
        if (MainRegistry.comparator) {
            return 0;
        }
        TileEntityMachineRadar entity = (TileEntityMachineRadar)world.func_147438_o(x, y, z);
        return entity.getRedPower();
    }

    public int func_149748_c(IBlockAccess world, int x, int y, int z, int m) {
        if (MainRegistry.comparator) {
            return 0;
        }
        return this.func_149709_b(world, x, y, z, m);
    }

    public boolean func_149740_M() {
        return MainRegistry.comparator;
    }

    public int func_149736_g(World world, int x, int y, int z, int m) {
        if (!MainRegistry.comparator) {
            return 0;
        }
        TileEntityMachineRadar entity = (TileEntityMachineRadar)world.func_147438_o(x, y, z);
        return entity.getRedPower();
    }
}

