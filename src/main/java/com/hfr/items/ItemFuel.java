/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 */
package com.hfr.items;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class ItemFuel
extends Item {
    public static final int maxLife = 72000000;

    public static int getDura(ItemStack stack) {
        if (stack.func_77942_o()) {
            return stack.field_77990_d.func_74762_e("dura");
        }
        stack.field_77990_d = new NBTTagCompound();
        stack.field_77990_d.func_74768_a("dura", 72000000);
        return 72000000;
    }

    public static void setDura(ItemStack stack, int value) {
        ItemFuel.setTag(stack, value, "dura");
    }

    public static float getPoison(ItemStack stack) {
        return ItemFuel.getTagFloat(stack, "xenon");
    }

    public static void setPoison(ItemStack stack, float value) {
        ItemFuel.setTagFloat(stack, value, "xenon");
    }

    public static int getTag(ItemStack stack, String name) {
        if (stack.func_77942_o()) {
            return stack.field_77990_d.func_74762_e(name);
        }
        stack.field_77990_d = new NBTTagCompound();
        stack.field_77990_d.func_74768_a(name, 0);
        return 0;
    }

    public static float getTagFloat(ItemStack stack, String name) {
        if (stack.func_77942_o()) {
            return stack.field_77990_d.func_74760_g(name);
        }
        stack.field_77990_d = new NBTTagCompound();
        stack.field_77990_d.func_74776_a(name, 0.0f);
        return 0.0f;
    }

    public static void setTag(ItemStack stack, int dura, String name) {
        if (stack.func_77942_o()) {
            stack.field_77990_d.func_74768_a(name, dura);
        }
    }

    public static void setTagFloat(ItemStack stack, float dura, String name) {
        if (stack.func_77942_o()) {
            stack.field_77990_d.func_74776_a(name, dura);
        }
    }

    public void func_77624_a(ItemStack itemstack, EntityPlayer player, List list, boolean bool) {
        list.add("Enrichment: " + ItemFuel.getDura(itemstack) / 72000000 * 100 + "%");
        list.add("Xenon poison: " + ItemFuel.getPoison(itemstack) + "%");
    }
}

