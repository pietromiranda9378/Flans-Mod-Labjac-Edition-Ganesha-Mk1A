/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.world.World
 */
package com.hfr.items;

import com.hfr.entity.projectile.EntityPak;
import com.hfr.items.ModItems;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemPakker
extends Item {
    public ItemStack func_77659_a(ItemStack stack, World world, EntityPlayer player) {
        if (!world.field_72995_K && (player.field_71071_by.func_146028_b(ModItems.pak_rocket) || player.field_71075_bZ.field_75098_d)) {
            if (!player.field_71075_bZ.field_75098_d) {
                player.field_71071_by.func_146026_a(ModItems.pak_rocket);
                player.field_71069_bz.func_75142_b();
            }
            world.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "hfr:item.launch", 10.0f, 1.0f);
            world.func_72838_d((Entity)EntityPak.statFac(world, player));
        }
        return stack;
    }

    public void func_77624_a(ItemStack stack, EntityPlayer player, List list, boolean bool) {
        list.add("Admin Tool");
        list.add("");
        list.add("For testing all sorts of things from afar");
        list.add("Current thing being tested:");
        list.add("   Death");
    }
}

