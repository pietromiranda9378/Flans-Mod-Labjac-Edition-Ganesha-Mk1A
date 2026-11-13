/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.world.World
 */
package com.hfr.items;

import com.hfr.entity.grenade.EntityGrenadeBoxcar;
import com.hfr.entity.grenade.EntityGrenadeGas;
import com.hfr.entity.grenade.EntityGrenadeNuclear;
import com.hfr.entity.grenade.EntityHook;
import com.hfr.items.ModItems;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemGrenade
extends Item {
    public int fuse = 4;

    public ItemGrenade(int fuse) {
        this.field_77777_bU = 16;
        this.fuse = fuse;
    }

    public ItemStack func_77659_a(ItemStack p_77659_1_, World p_77659_2_, EntityPlayer p_77659_3_) {
        if (!p_77659_3_.field_71075_bZ.field_75098_d) {
            --p_77659_1_.field_77994_a;
        }
        p_77659_2_.func_72956_a((Entity)p_77659_3_, "random.bow", 0.5f, 0.4f / (field_77697_d.nextFloat() * 0.4f + 0.8f));
        if (!p_77659_2_.field_72995_K) {
            if (this == ModItems.grenade_gas) {
                p_77659_2_.func_72838_d((Entity)new EntityGrenadeGas(p_77659_2_, (EntityLivingBase)p_77659_3_));
            }
            if (this == ModItems.grenade_nuclear) {
                p_77659_2_.func_72838_d((Entity)new EntityGrenadeNuclear(p_77659_2_, (EntityLivingBase)p_77659_3_));
            }
            if (this == ModItems.grenade_boxcar) {
                p_77659_2_.func_72838_d((Entity)new EntityGrenadeBoxcar(p_77659_2_, (EntityLivingBase)p_77659_3_));
            }
            if (this == ModItems.hook) {
                p_77659_2_.func_72838_d((Entity)new EntityHook(p_77659_2_, (EntityLivingBase)p_77659_3_));
            }
        }
        return p_77659_1_;
    }

    private String translateFuse() {
        if (this.fuse == -1) {
            return "Impact";
        }
        if (this.fuse == 0) {
            return "Instant";
        }
        return this.fuse + "s";
    }

    public static int getFuseTicks(Item grenade) {
        return ((ItemGrenade)grenade).fuse * 20;
    }

    public void func_77624_a(ItemStack itemstack, EntityPlayer player, List list, boolean bool) {
        list.add("Fuse: " + this.translateFuse());
        list.add("");
        if (this == ModItems.grenade_gas) {
            list.add("GAS GAS GAS");
        }
        if (this == ModItems.grenade_nuclear) {
            list.add("(Dash-Algorithm)");
        }
        if (this == ModItems.grenade_boxcar) {
            list.add("The ultimate admin abuse.");
            list.add("Pip's finest. (Config Algorithm)");
        }
    }
}

