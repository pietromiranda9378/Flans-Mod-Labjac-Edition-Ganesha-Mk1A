/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.world.World
 */
package com.hfr.items;

import com.hfr.blocks.ModBlocks;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;

public class ItemOilDetector
extends Item {
    public void func_77624_a(ItemStack itemstack, EntityPlayer player, List list, boolean bool) {
        list.add("Right click to scan for oil.");
        list.add("Scanner can only detect larger deposits!");
    }

    public ItemStack func_77659_a(ItemStack stack, World world, EntityPlayer player) {
        int i;
        boolean oil = false;
        boolean direct = false;
        int x = (int)player.field_70165_t;
        int y = (int)player.field_70163_u;
        int z = (int)player.field_70161_v;
        for (i = y + 15; i > 5; --i) {
            if (world.func_147439_a(x, i, z) != ModBlocks.ore_oil) continue;
            direct = true;
        }
        for (i = y + 15; i > 5; --i) {
            if (world.func_147439_a(x + 5, i, z) != ModBlocks.ore_oil) continue;
            oil = true;
        }
        for (i = y + 15; i > 5; --i) {
            if (world.func_147439_a(x - 5, i, z) != ModBlocks.ore_oil) continue;
            oil = true;
        }
        for (i = y + 15; i > 5; --i) {
            if (world.func_147439_a(x, i, z + 5) != ModBlocks.ore_oil) continue;
            oil = true;
        }
        for (i = y + 15; i > 5; --i) {
            if (world.func_147439_a(x, i, z - 5) != ModBlocks.ore_oil) continue;
            oil = true;
        }
        for (i = y + 15; i > 10; --i) {
            if (world.func_147439_a(x + 10, i, z) != ModBlocks.ore_oil) continue;
            oil = true;
        }
        for (i = y + 15; i > 10; --i) {
            if (world.func_147439_a(x - 10, i, z) != ModBlocks.ore_oil) continue;
            oil = true;
        }
        for (i = y + 15; i > 10; --i) {
            if (world.func_147439_a(x, i, z + 10) != ModBlocks.ore_oil) continue;
            oil = true;
        }
        for (i = y + 15; i > 10; --i) {
            if (world.func_147439_a(x, i, z - 10) != ModBlocks.ore_oil) continue;
            oil = true;
        }
        for (i = y + 15; i > 5; --i) {
            if (world.func_147439_a(x + 5, i, z + 5) != ModBlocks.ore_oil) continue;
            oil = true;
        }
        for (i = y + 15; i > 5; --i) {
            if (world.func_147439_a(x - 5, i, z + 5) != ModBlocks.ore_oil) continue;
            oil = true;
        }
        for (i = y + 15; i > 5; --i) {
            if (world.func_147439_a(x + 5, i, z - 5) != ModBlocks.ore_oil) continue;
            oil = true;
        }
        for (i = y + 15; i > 5; --i) {
            if (world.func_147439_a(x - 5, i, z - 5) != ModBlocks.ore_oil) continue;
            oil = true;
        }
        if (direct) {
            oil = true;
        }
        if (world.field_72995_K) {
            if (oil) {
                player.func_145747_a((IChatComponent)new ChatComponentText("Oil deposit detected!"));
                if (direct) {
                    player.func_145747_a((IChatComponent)new ChatComponentText("Oil deposit directly below!"));
                }
            } else {
                player.func_145747_a((IChatComponent)new ChatComponentText("No oil detected."));
            }
        }
        world.func_72956_a((Entity)player, "hfr:item.techBleep", 1.0f, 1.0f);
        player.func_71038_i();
        return stack;
    }
}

