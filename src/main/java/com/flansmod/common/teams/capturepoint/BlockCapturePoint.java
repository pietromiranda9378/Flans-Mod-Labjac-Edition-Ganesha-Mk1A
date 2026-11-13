/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.BlockFence
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package com.flansmod.common.teams.capturepoint;

import com.flansmod.common.FlansMod;
import com.flansmod.common.teams.capturepoint.TileEntityCapturePoint;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockFence;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockCapturePoint
extends BlockContainer {
    public BlockCapturePoint(Material material) {
        super(material);
        this.func_149647_a(FlansMod.tabFlanTeams);
    }

    public TileEntity func_149915_a(World world, int metadata) {
        return new TileEntityCapturePoint();
    }

    public void func_149689_a(World world, int x, int y, int z, EntityLivingBase placer, ItemStack stack) {
        TileEntity tile = world.func_147438_o(x, y, z);
        if (tile instanceof TileEntityCapturePoint) {
            ((TileEntityCapturePoint)tile).setPlacementYaw(placer.field_70177_z);
        }
        super.func_149689_a(world, x, y, z, placer, stack);
    }

    public AxisAlignedBB func_149668_a(World world, int x, int y, int z) {
        return null;
    }

    public boolean func_149662_c() {
        return false;
    }

    public boolean func_149686_d() {
        return false;
    }

    public boolean func_149721_r() {
        return false;
    }

    public boolean func_149655_b(IBlockAccess access, int x, int y, int z) {
        return true;
    }

    public boolean func_149742_c(World world, int x, int y, int z) {
        return World.func_147466_a((IBlockAccess)world, (int)x, (int)(y - 1), (int)z) || BlockFence.func_149825_a((Block)world.func_147439_a(x, y - 1, z));
    }

    public int func_149645_b() {
        return -1;
    }

    public int func_149656_h() {
        return 1;
    }

    public float func_149737_a(EntityPlayer player, World world, int x, int y, int z) {
        return -1.0f;
    }

    public void func_149749_a(World world, int x, int y, int z, Block block, int metadata) {
        TileEntity tile;
        if (!world.field_72995_K && (tile = world.func_147438_o(x, y, z)) instanceof TileEntityCapturePoint) {
            ((TileEntityCapturePoint)tile).onBlockDestroyed();
        }
        super.func_149749_a(world, x, y, z, block, metadata);
    }

    @SideOnly(value=Side.CLIENT)
    public void func_149651_a(IIconRegister register) {
        this.field_149761_L = register.func_94245_a("FlansMod:capturePointIcon");
    }
}

