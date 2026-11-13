/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.world.World
 */
package com.hfr.items;

import com.hfr.blocks.weapon.LaunchPad;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;

public class ItemDesingator
extends Item {
    public void func_77622_d(ItemStack p_77622_1_, World p_77622_2_, EntityPlayer p_77622_3_) {
        p_77622_1_.field_77990_d = new NBTTagCompound();
        p_77622_1_.field_77990_d.func_74768_a("xCoord", 0);
        p_77622_1_.field_77990_d.func_74768_a("zCoord", 0);
    }

    public void func_77624_a(ItemStack itemstack, EntityPlayer player, List list, boolean bool) {
        if (itemstack.field_77990_d != null) {
            list.add("Target Coordinates:");
            list.add("X: " + String.valueOf(itemstack.field_77990_d.func_74762_e("xCoord")));
            list.add("Z: " + String.valueOf(itemstack.field_77990_d.func_74762_e("zCoord")));
        } else {
            list.add("Please select a target.");
        }
    }

    public boolean func_77648_a(ItemStack p_77648_1_, EntityPlayer p_77648_2_, World p_77648_3_, int p_77648_4_, int p_77648_5_, int p_77648_6_, int p_77648_7_, float p_77648_8_, float p_77648_9_, float p_77648_10_) {
        if (!(p_77648_3_.func_147439_a(p_77648_4_, p_77648_5_, p_77648_6_) instanceof LaunchPad)) {
            if (p_77648_1_.field_77990_d != null) {
                p_77648_1_.field_77990_d.func_74768_a("xCoord", p_77648_4_);
                p_77648_1_.field_77990_d.func_74768_a("zCoord", p_77648_6_);
            } else {
                p_77648_1_.field_77990_d = new NBTTagCompound();
                p_77648_1_.field_77990_d.func_74768_a("xCoord", p_77648_4_);
                p_77648_1_.field_77990_d.func_74768_a("zCoord", p_77648_6_);
            }
            if (p_77648_3_.field_72995_K) {
                p_77648_2_.func_145747_a((IChatComponent)new ChatComponentText("Position set!"));
            }
            p_77648_3_.func_72956_a((Entity)p_77648_2_, "hfr:item.techBleep", 1.0f, 1.0f);
            return true;
        }
        return false;
    }
}

