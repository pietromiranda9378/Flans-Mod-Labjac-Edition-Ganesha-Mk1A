/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.world.World
 */
package com.hfr.items;

import com.hfr.handler.BobbyBreaker;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;

public class ItemScanner
extends Item {
    public void func_77624_a(ItemStack stack, EntityPlayer player, List list, boolean bool) {
        list.add("Checks bobby breaker damage values");
    }

    public boolean func_77648_a(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side, float hitX, float hitY, float hitZ) {
        if (!world.field_72995_K) {
            int meta;
            Block b = world.func_147439_a(x, y, z);
            int health = BobbyBreaker.getResistanceValue(b, meta = world.func_72805_g(x, y, z));
            if (health == 0) {
                player.func_146105_b((IChatComponent)new ChatComponentText("This block does not have any additional resistance values."));
                return false;
            }
            float damage = BobbyBreaker.getValue(x, y, z, world.field_73011_w.field_76574_g);
            if (damage == -1.0f) {
                damage = health;
            }
            damage = (float)((int)(damage * 10.0f)) / 10.0f;
            float percent = (float)((int)(damage / (float)health * 1000.0f)) / 10.0f;
            player.func_146105_b((IChatComponent)new ChatComponentText("Health: [" + damage + "/" + health + ".0] \u2259 " + percent + "%"));
        }
        return true;
    }
}

