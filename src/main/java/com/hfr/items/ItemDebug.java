/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.world.Teleporter
 *  net.minecraft.world.World
 */
package com.hfr.items;

import com.hfr.blocks.ModBlocks;
import com.hfr.dim.MoonTeleporter;
import com.hfr.tileentity.clowder.TileEntityFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.Teleporter;
import net.minecraft.world.World;

public class ItemDebug
extends Item {
    public ItemStack func_77659_a(ItemStack stack, World world, EntityPlayer player) {
        if (!world.field_72995_K && player instanceof EntityPlayerMP) {
            EntityPlayerMP thePlayer = (EntityPlayerMP)player;
            if (!player.func_70093_af()) {
                thePlayer.field_71133_b.func_71203_ab().transferPlayerToDimension(thePlayer, 15, (Teleporter)new MoonTeleporter(thePlayer.func_71121_q()));
            } else {
                System.out.println(player.field_71093_bK);
            }
        }
        return stack;
    }

    public boolean func_77648_a(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int p_77648_7_, float p_77648_8_, float p_77648_9_, float p_77648_10_) {
        if (!world.field_72995_K) {
            if (world.func_147439_a(x, y, z) == ModBlocks.clowder_flag) {
                TileEntityFlag flag = (TileEntityFlag)world.func_147438_o(x, y, z);
                player.func_145747_a((IChatComponent)new ChatComponentText("Is this surrounded? " + !flag.bordersWilderness()));
                return true;
            }
            world.func_72876_a(null, (double)x + 0.1, (double)y + 0.1, (double)z + 0.1, 10.0f, true);
        }
        return true;
    }
}

