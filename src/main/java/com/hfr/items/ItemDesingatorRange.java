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
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.Vec3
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
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ItemDesingatorRange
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

    public ItemStack func_77659_a(ItemStack stack, World world, EntityPlayer player) {
        MovingObjectPosition pos = ItemDesingatorRange.rayTrace(player, 300.0, 1.0f);
        int x = pos.field_72311_b;
        int y = pos.field_72312_c;
        int z = pos.field_72309_d;
        if (!(world.func_147439_a(x, y, z) instanceof LaunchPad)) {
            if (stack.field_77990_d == null) {
                stack.field_77990_d = new NBTTagCompound();
            }
            stack.field_77990_d.func_74768_a("xCoord", x);
            stack.field_77990_d.func_74768_a("zCoord", z);
            if (world.field_72995_K) {
                player.func_145747_a((IChatComponent)new ChatComponentText("Position set to X:" + x + ", Z:" + z));
            }
            world.func_72956_a((Entity)player, "hfr:item.techBleep", 1.0f, 1.0f);
            return stack;
        }
        return stack;
    }

    public static MovingObjectPosition rayTrace(EntityPlayer player, double d, float f) {
        Vec3 vec3 = ItemDesingatorRange.getPosition(f, player);
        vec3.field_72448_b += (double)player.eyeHeight;
        Vec3 vec31 = player.func_70676_i(f);
        Vec3 vec32 = vec3.func_72441_c(vec31.field_72450_a * d, vec31.field_72448_b * d, vec31.field_72449_c * d);
        return player.field_70170_p.func_147447_a(vec3, vec32, false, false, true);
    }

    public static Vec3 getPosition(float par1, EntityPlayer player) {
        if (par1 == 1.0f) {
            return Vec3.func_72443_a((double)player.field_70165_t, (double)(player.field_70163_u + (double)(player.func_70047_e() - player.getDefaultEyeHeight())), (double)player.field_70161_v);
        }
        double d0 = player.field_70169_q + (player.field_70165_t - player.field_70169_q) * (double)par1;
        double d1 = player.field_70167_r + (player.field_70163_u - player.field_70167_r) * (double)par1 + (double)(player.func_70047_e() - player.getDefaultEyeHeight());
        double d2 = player.field_70166_s + (player.field_70161_v - player.field_70166_s) * (double)par1;
        return Vec3.func_72443_a((double)d0, (double)d1, (double)d2);
    }
}

