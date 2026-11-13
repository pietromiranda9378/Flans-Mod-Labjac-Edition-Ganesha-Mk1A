/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.world.World
 */
package com.hfr.items;

import com.hfr.clowder.Clowder;
import com.hfr.clowder.ClowderTerritory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;

public class ItemMap
extends Item {
    public ItemStack func_77659_a(ItemStack stack, World world, EntityPlayer player) {
        if (!world.field_72995_K) {
            int size = 7;
            this.printSep(size, player);
            String part = "";
            for (int z = -size; z <= size; ++z) {
                for (int x = -size; x <= size; ++x) {
                    ClowderTerritory.CoordPair coords = ClowderTerritory.getCoordPair((int)player.field_70165_t + x * 16, (int)player.field_70161_v + z * 16);
                    ClowderTerritory.TerritoryMeta meta = ClowderTerritory.getMetaFromCoords(coords);
                    String character = "#";
                    if (x == 0 && z == 0) {
                        character = "\u263a";
                    }
                    if (meta != null) {
                        if (meta.owner.zone == ClowderTerritory.Zone.SAFEZONE) {
                            part = part + EnumChatFormatting.GREEN + character;
                        } else if (meta.owner.zone == ClowderTerritory.Zone.WARZONE) {
                            part = part + EnumChatFormatting.DARK_RED + character;
                        }
                        if (meta.owner.zone != ClowderTerritory.Zone.FACTION) continue;
                        Clowder c = Clowder.getClowderFromPlayer(player);
                        if (meta.owner.owner == c) {
                            part = part + EnumChatFormatting.DARK_BLUE + character;
                            continue;
                        }
                        part = part + EnumChatFormatting.GOLD + character;
                        continue;
                    }
                    part = part + EnumChatFormatting.RESET + character;
                }
                player.func_146105_b((IChatComponent)new ChatComponentText(part));
                part = "";
            }
            this.printSep(size, player);
        }
        return stack;
    }

    private void printSep(int size, EntityPlayer player) {
        String part = "";
        for (int i = -size; i <= size; ++i) {
            part = part + "=";
        }
        player.func_146105_b((IChatComponent)new ChatComponentText(part));
    }
}

