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

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;

public class ItemHatchet
extends Item {
    public boolean func_77648_a(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side, float hitX, float hitY, float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        if (!stack.func_77942_o()) {
            stack.field_77990_d = new NBTTagCompound();
        }
        if (player.func_70093_af()) {
            stack.field_77990_d.func_74768_a("xCoord2", x);
            stack.field_77990_d.func_74768_a("zCoord2", z);
            player.func_146105_b((IChatComponent)new ChatComponentText("Set second position!"));
        } else {
            stack.field_77990_d.func_74768_a("xCoord1", x);
            stack.field_77990_d.func_74768_a("zCoord1", z);
            player.func_146105_b((IChatComponent)new ChatComponentText("Set first position!"));
        }
        world.func_72956_a((Entity)player, "hfr:item.techBoop", 1.0f, 1.0f);
        return true;
    }

    public void func_77624_a(ItemStack itemstack, EntityPlayer player, List list, boolean bool) {
        list.add("Right-click block to set first position");
        list.add("Sneak-click block to set second position");
        list.add("");
        list.add("Click on a province flag to add chunks");
        list.add("Adding chunks will also regenerate the claim");
        if (itemstack.field_77990_d != null) {
            list.add("");
            list.add("POS:");
            list.add("X1: " + String.valueOf(itemstack.field_77990_d.func_74762_e("xCoord1")));
            list.add("Z1: " + String.valueOf(itemstack.field_77990_d.func_74762_e("zCoord1")));
            list.add("X2: " + String.valueOf(itemstack.field_77990_d.func_74762_e("xCoord2")));
            list.add("Z2: " + String.valueOf(itemstack.field_77990_d.func_74762_e("zCoord2")));
        }
    }
}

