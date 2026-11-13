/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.EntityHorse
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.Vec3
 */
package com.hfr.items;

import com.hfr.items.ModItems;
import com.hfr.main.MainRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;

public class ItemCan
extends Item {
    public boolean func_111207_a(ItemStack stack, EntityPlayer player, EntityLivingBase entity) {
        if (entity instanceof EntityHorse) {
            ((EntityHorse)entity).func_110231_cz();
            Vec3 vec = entity.func_70040_Z();
            vec.field_72448_b = 0.5;
            for (int i = 0; i < 25; ++i) {
                double vel = player.func_70681_au().nextDouble();
                MainRegistry.proxy.spawnSFX(player.field_70170_p, entity.field_70165_t, entity.field_70163_u + 0.75, entity.field_70161_v, 3, new double[]{vec.field_72450_a * vel, vec.field_72448_b * vel, vec.field_72449_c * vel});
            }
            player.field_70170_p.func_72956_a((Entity)player, "hfr:item.milk", 1.0f, 1.0f);
            --stack.field_77994_a;
            if (!player.field_71071_by.func_70441_a(new ItemStack(ModItems.canned_jizz))) {
                player.func_71019_a(new ItemStack(ModItems.canned_jizz), true);
            }
            return true;
        }
        return false;
    }
}

