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

import com.hfr.blocks.ModBlocks;
import com.hfr.blocks.weapon.LaunchPad;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class ItemDetonator
extends Item {
    public void func_77624_a(ItemStack itemstack, EntityPlayer player, List list, boolean bool) {
        list.add("Shift right-click to set position,");
        list.add("right-click to detonate!");
        if (itemstack.func_77978_p() == null) {
            list.add("No position set!");
        } else {
            list.add("Set pos to " + itemstack.field_77990_d.func_74762_e("x") + ", " + itemstack.field_77990_d.func_74762_e("y") + ", " + itemstack.field_77990_d.func_74762_e("z"));
        }
    }

    public boolean func_77648_a(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int p_77648_7_, float p_77648_8_, float p_77648_9_, float p_77648_10_) {
        if (stack.field_77990_d == null) {
            stack.field_77990_d = new NBTTagCompound();
        }
        if (player.func_70093_af()) {
            stack.field_77990_d.func_74768_a("x", x);
            stack.field_77990_d.func_74768_a("y", y);
            stack.field_77990_d.func_74768_a("z", z);
            world.func_72956_a((Entity)player, "hfr:item.techBoop", 2.0f, 1.0f);
            return true;
        }
        return false;
    }

    public ItemStack func_77659_a(ItemStack stack, World world, EntityPlayer player) {
        if (stack.field_77990_d != null) {
            int z;
            int y;
            int x = stack.field_77990_d.func_74762_e("x");
            if (world.func_147439_a(x, y = stack.field_77990_d.func_74762_e("y"), z = stack.field_77990_d.func_74762_e("z")) == ModBlocks.launch_pad) {
                world.func_72956_a((Entity)player, "hfr:item.techBleep", 1.0f, 1.0f);
                if (!world.field_72995_K) {
                    ((LaunchPad)world.func_147439_a(x, y, z)).explode(world, x, y, z);
                }
            } else if (world.func_147439_a(x, y, z) == Blocks.field_150335_W) {
                world.func_72956_a((Entity)player, "hfr:item.techBleep", 1.0f, 1.0f);
                if (!world.field_72995_K) {
                    Blocks.field_150335_W.func_149664_b(world, x, y, z, 1);
                    world.func_147468_f(x, y, z);
                }
            } else {
                world.func_72956_a((Entity)player, "hfr:item.techBoop", 2.0f, 1.0f);
            }
        }
        return stack;
    }
}

