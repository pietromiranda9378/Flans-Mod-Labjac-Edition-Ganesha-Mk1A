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

import com.hfr.blocks.ModBlocks;
import com.hfr.tileentity.machine.TileEntityTeleporter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class ItemRemote
extends Item {
    public boolean func_77648_a(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int p_77648_7_, float p_77648_8_, float p_77648_9_, float p_77648_10_) {
        if (world.func_147439_a(x, y, z) == ModBlocks.teleporter) {
            if (stack.field_77990_d == null) {
                return false;
            }
            TileEntityTeleporter port = (TileEntityTeleporter)world.func_147438_o(x, y, z);
            port.tX = stack.field_77990_d.func_74762_e("x");
            port.tY = stack.field_77990_d.func_74762_e("y");
            port.tZ = stack.field_77990_d.func_74762_e("z");
            port.func_70296_d();
            world.func_72956_a((Entity)player, "hfr:item.techBleep", 2.0f, 1.0f);
            return true;
        }
        if (stack.field_77990_d == null) {
            stack.field_77990_d = new NBTTagCompound();
        }
        stack.field_77990_d.func_74768_a("x", x);
        stack.field_77990_d.func_74768_a("y", y);
        stack.field_77990_d.func_74768_a("z", z);
        world.func_72956_a((Entity)player, "hfr:item.techBoop", 2.0f, 1.0f);
        return true;
    }
}

