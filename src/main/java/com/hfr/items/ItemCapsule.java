/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 */
package com.hfr.items;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class ItemCapsule
extends Item {
    @SideOnly(value=Side.CLIENT)
    public void func_77624_a(ItemStack stack, EntityPlayer player, List list, boolean debug) {
        int time = 200 - this.getTimer(stack);
        list.add(time / 20 + "s");
    }

    public void func_77663_a(ItemStack stack, World world, Entity entity, int i, boolean b) {
        if (!world.field_72995_K) {
            int timer = this.getTimer(stack) + 1;
            if (timer <= 200) {
                this.setTimer(stack, timer);
            }
            if (timer == 200) {
                --stack.field_77994_a;
                world.func_72876_a(null, entity.field_70165_t, entity.field_70163_u + (double)(entity.field_70131_O / 2.0f), entity.field_70161_v, 10.0f, false);
                for (int k = 0; k < 15; ++k) {
                    world.func_72876_a(null, entity.field_70165_t + entity.field_70170_p.field_73012_v.nextGaussian(), entity.field_70163_u + entity.field_70170_p.field_73012_v.nextDouble() + (double)entity.field_70131_O, entity.field_70161_v + entity.field_70170_p.field_73012_v.nextGaussian(), 2.0f, false);
                }
                if (entity instanceof EntityPlayer) {
                    ((EntityPlayer)entity).field_71071_by.func_70436_m();
                }
            }
        } else if (entity.field_70170_p.field_73012_v.nextInt(10) == 0) {
            world.func_72869_a("lava", entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 0.0, 0.0, 0.0);
        }
    }

    private void setTimer(ItemStack stack, int time) {
        if (!stack.func_77942_o()) {
            stack.field_77990_d = new NBTTagCompound();
        }
        stack.field_77990_d.func_74768_a("timer", time);
    }

    private int getTimer(ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.field_77990_d = new NBTTagCompound();
        }
        return stack.field_77990_d.func_74762_e("timer");
    }

    public boolean onEntityItemUpdate(EntityItem entityItem) {
        entityItem.func_70106_y();
        return true;
    }
}

