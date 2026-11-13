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
import com.hfr.items.ModItems;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;

public class ItemRepair
extends Item {
    int heal = 10;

    public ItemRepair(int heal) {
        this.heal = heal;
    }

    public void func_77624_a(ItemStack stack, EntityPlayer player, List list, boolean bool) {
        if (this == ModItems.repair_1) {
            list.add("It's like a band-aid, but for walls!");
        }
        if (this == ModItems.repair_2) {
            list.add("Basically rock glue");
        }
        if (this == ModItems.repair_3) {
            list.add("Comes with enough glue to make the plate stick");
        }
        list.add("+" + this.heal + " HP for damaged blocks");
    }

    public boolean func_77648_a(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side, float hitX, float hitY, float hitZ) {
        if (!world.field_72995_K) {
            int meta;
            Block b = world.func_147439_a(x, y, z);
            int health = BobbyBreaker.getResistanceValue(b, meta = world.func_72805_g(x, y, z));
            if (health == 0) {
                player.func_146105_b((IChatComponent)new ChatComponentText("This block cannot be repaired."));
                return false;
            }
            float damage = BobbyBreaker.getValue(x, y, z, world.field_73011_w.field_76574_g);
            if (damage == -1.0f) {
                player.func_146105_b((IChatComponent)new ChatComponentText("This block is already at full health."));
                return false;
            }
            if ((damage += (float)this.heal) >= (float)health) {
                player.func_146105_b((IChatComponent)new ChatComponentText("This block has been fully repaired."));
                BobbyBreaker.removeEntry(x, y, z, world.field_73011_w.field_76574_g);
            } else {
                BobbyBreaker.setValue(x, y, z, world.field_73011_w.field_76574_g, damage);
            }
            int key = 1;
            key = 31 * key + x;
            key = 31 * key + y;
            key = 31 * key + z;
            int dmg = 10 - (int)Math.ceil(damage / (float)health * 10.0f);
            world.func_147443_d(key, x, y, z, dmg);
            --stack.field_77994_a;
            if (stack.field_77994_a == 0) {
                stack = null;
            }
        }
        return true;
    }
}

