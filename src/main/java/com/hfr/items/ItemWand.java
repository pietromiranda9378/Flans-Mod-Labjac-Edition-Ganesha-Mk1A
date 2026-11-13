/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 */
package com.hfr.items;

import com.hfr.data.AntiMobData;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class ItemWand
extends Item {
    public boolean func_77648_a(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side, float hitX, float hitY, float hitZ) {
        if (world.func_147439_a(x, y, z) == Blocks.field_150451_bX) {
            if (!world.field_72995_K) {
                AntiMobData.getData((World)world).list.clear();
                AntiMobData.getData(world).func_76185_a();
            }
            world.func_72956_a((Entity)player, "hfr:item.toggle", 0.25f, 0.5f);
            return true;
        }
        if (!stack.func_77942_o()) {
            stack.field_77990_d = new NBTTagCompound();
            stack.field_77990_d.func_74768_a("xCoord", x);
            stack.field_77990_d.func_74768_a("zCoord", z);
            world.func_72956_a((Entity)player, "hfr:item.techBoop", 1.0f, 1.0f);
        } else {
            if (!world.field_72995_K) {
                AntiMobData.getData(world).addArea(stack.field_77990_d.func_74762_e("xCoord"), stack.field_77990_d.func_74762_e("zCoord"), x, z);
            }
            world.func_72956_a((Entity)player, "hfr:item.techBleep", 1.0f, 1.0f);
            stack.field_77990_d = null;
        }
        return true;
    }

    public void func_77624_a(ItemStack itemstack, EntityPlayer player, List list, boolean bool) {
        if (itemstack.field_77990_d != null) {
            list.add("POS:");
            list.add("X: " + String.valueOf(itemstack.field_77990_d.func_74762_e("xCoord")));
            list.add("Z: " + String.valueOf(itemstack.field_77990_d.func_74762_e("zCoord")));
        } else {
            list.add("Please select a starting position.");
        }
    }
}

