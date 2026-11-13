/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.internal.FMLNetworkHandler
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.IIcon
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.World
 */
package com.hfr.blocks.machine;

import com.hfr.main.MainRegistry;
import com.hfr.tileentity.machine.TileEntityMachineBuilder;
import cpw.mods.fml.common.network.internal.FMLNetworkHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class MachineBuilder
extends BlockContainer {
    @SideOnly(value=Side.CLIENT)
    private IIcon iconTop;

    public MachineBuilder(Material p_i45386_1_) {
        super(p_i45386_1_);
    }

    public TileEntity func_149915_a(World p_149915_1_, int p_149915_2_) {
        return new TileEntityMachineBuilder();
    }

    @SideOnly(value=Side.CLIENT)
    public void func_149651_a(IIconRegister iconRegister) {
        this.iconTop = iconRegister.func_94245_a("hfr:builder_top");
        this.field_149761_L = iconRegister.func_94245_a("hfr:builder_side");
    }

    @SideOnly(value=Side.CLIENT)
    public IIcon func_149691_a(int side, int metadata) {
        return side == 1 ? this.iconTop : (side == 0 ? this.iconTop : this.field_149761_L);
    }

    public boolean func_149727_a(World world, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        if (!player.func_70093_af()) {
            FMLNetworkHandler.openGui((EntityPlayer)player, (Object)MainRegistry.instance, (int)14, (World)world, (int)x, (int)y, (int)z);
            return true;
        }
        TileEntityMachineBuilder builder = (TileEntityMachineBuilder)world.func_147438_o(x, y, z);
        int i = MathHelper.func_76128_c((double)((double)(player.field_70177_z * 4.0f / 360.0f) + 0.5)) & 3;
        if (builder.preview == null) {
            return false;
        }
        if (i == 0) {
            do {
                ++builder.oz;
            } while (builder.doesIntersect());
        }
        if (i == 1) {
            do {
                --builder.ox;
            } while (builder.doesIntersect());
        }
        if (i == 2) {
            do {
                --builder.oz;
            } while (builder.doesIntersect());
        }
        if (i == 3) {
            do {
                ++builder.ox;
            } while (builder.doesIntersect());
        }
        return true;
    }

    public int func_149645_b() {
        return 0;
    }

    public boolean func_149662_c() {
        return false;
    }

    public boolean func_149686_d() {
        return false;
    }
}

