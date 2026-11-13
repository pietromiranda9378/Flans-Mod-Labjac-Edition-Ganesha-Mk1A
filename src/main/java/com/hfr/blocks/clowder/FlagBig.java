/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.internal.FMLNetworkHandler
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.World
 */
package com.hfr.blocks.clowder;

import com.hfr.items.ModItems;
import com.hfr.main.MainRegistry;
import com.hfr.tileentity.clowder.TileEntityFlagBig;
import cpw.mods.fml.common.network.internal.FMLNetworkHandler;
import java.util.Random;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class FlagBig
extends BlockContainer {
    public FlagBig(Material p_i45386_1_) {
        super(p_i45386_1_);
    }

    public TileEntity func_149915_a(World p_149915_1_, int p_149915_2_) {
        return new TileEntityFlagBig();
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

    public Item func_149650_a(int i, Random r, int j) {
        return null;
    }

    public void func_149689_a(World world, int x, int y, int z, EntityLivingBase player, ItemStack itemStack) {
        int i = MathHelper.func_76128_c((double)((double)(player.field_70177_z * 4.0f / 360.0f) + 0.5)) & 3;
        if (i == 0) {
            world.func_72921_c(x, y, z, 2, 2);
        }
        if (i == 1) {
            world.func_72921_c(x, y, z, 5, 2);
        }
        if (i == 2) {
            world.func_72921_c(x, y, z, 3, 2);
        }
        if (i == 3) {
            world.func_72921_c(x, y, z, 4, 2);
        }
        super.func_149689_a(world, x, y, z, player, itemStack);
    }

    public boolean func_149727_a(World world, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        if (!player.func_70093_af()) {
            ItemStack held = player.func_70694_bm();
            if (held != null) {
                if (held.func_77973_b() == ModItems.hatchet) {
                    TileEntityFlagBig flag;
                    if (held.func_77942_o() && (flag = (TileEntityFlagBig)world.func_147438_o(x, y, z)) != null) {
                        NBTTagCompound nbt = held.field_77990_d;
                        flag.addClaim(nbt.func_74762_e("xCoord1"), nbt.func_74762_e("zCoord1"), nbt.func_74762_e("xCoord2"), nbt.func_74762_e("zCoord2"));
                    }
                    return true;
                }
                if (player.field_71071_by.func_146028_b(ModItems.debug)) {
                    TileEntityFlagBig flag = (TileEntityFlagBig)world.func_147438_o(x, y, z);
                    flag.slots[1] = player.func_70694_bm().func_77946_l();
                    flag.slots[1].field_77994_a = 1;
                    flag.func_70296_d();
                    return true;
                }
            }
            FMLNetworkHandler.openGui((EntityPlayer)player, (Object)MainRegistry.instance, (int)19, (World)world, (int)x, (int)y, (int)z);
            return true;
        }
        return false;
    }
}

