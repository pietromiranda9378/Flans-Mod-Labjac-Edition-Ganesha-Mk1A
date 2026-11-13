/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 */
package com.hfr.items;

import com.hfr.entity.projectile.EntityFlare;
import com.hfr.items.ModItems;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class ItemFlaregun
extends Item {
    public ItemStack func_77659_a(ItemStack stack, World world, EntityPlayer player) {
        if (!world.field_72995_K) {
            int state = ItemFlaregun.getState(stack);
            if (state == 0) {
                ItemFlaregun.setState(stack, 1);
                world.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "random.click", 1.0f, 0.75f);
            }
            if (state == 1) {
                if (player.field_71071_by.func_146028_b(ModItems.flare) || player.field_71075_bZ.field_75098_d) {
                    ItemFlaregun.setState(stack, 2);
                    if (!player.field_71075_bZ.field_75098_d) {
                        player.field_71071_by.func_146026_a(ModItems.flare);
                        player.field_71069_bz.func_75142_b();
                    }
                } else {
                    ItemFlaregun.setState(stack, 0);
                }
                world.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "random.click", 1.0f, 0.5f);
            }
            if (state == 2) {
                world.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "mob.ghast.fireball", 1.0f, 1.0f);
                world.func_72838_d((Entity)EntityFlare.statFac(world, player));
                ItemFlaregun.setState(stack, 0);
            }
        }
        return stack;
    }

    public static void setState(ItemStack stack, int state) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74768_a("state", state);
    }

    public static int getState(ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        return stack.func_77978_p().func_74762_e("state");
    }

    public void func_77624_a(ItemStack stack, EntityPlayer player, List list, boolean bool) {
        int state = ItemFlaregun.getState(stack);
        if (state < 2) {
            list.add("[UNLOADED]");
        } else {
            list.add("[LOADED]");
        }
    }
}

