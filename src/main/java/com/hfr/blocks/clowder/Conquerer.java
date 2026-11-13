/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.World
 */
package com.hfr.blocks.clowder;

import com.hfr.blocks.ModBlocks;
import com.hfr.clowder.Clowder;
import com.hfr.clowder.ClowderTerritory;
import com.hfr.tileentity.clowder.TileEntityConquerer;
import com.hfr.tileentity.clowder.TileEntityFlagBig;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class Conquerer
extends BlockContainer {
    public Conquerer(Material mat) {
        super(mat);
    }

    public TileEntity func_149915_a(World world, int meta) {
        return new TileEntityConquerer();
    }

    public int func_149645_b() {
        return -1;
    }

    public boolean func_149662_c() {
        return false;
    }

    public boolean func_149686_d() {
        return false;
    }

    public void func_149689_a(World world, int x, int y, int z, EntityLivingBase player, ItemStack itemStack) {
        int i = MathHelper.func_76128_c((double)((double)(player.field_70177_z * 4.0f / 360.0f) + 0.5)) & 3;
        if (i == 0) {
            world.func_72921_c(x, y, z, 2, 2);
        }
        if (i == 1) {
            world.func_72921_c(x, y, z, 5, 2);
        }
        if (i == 2) {
            world.func_72921_c(x, y, z, 3, 2);
        }
        if (i == 3) {
            world.func_72921_c(x, y, z, 4, 2);
        }
        if (player instanceof EntityPlayer && !world.field_72995_K) {
            Clowder clowder;
            TileEntityConquerer flag = (TileEntityConquerer)world.func_147438_o(x, y, z);
            flag.owner = clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
            if (clowder != null && flag.checkBorder(x, z) && flag.canSeeSky() && this.noProximity(world, x, y, z, clowder)) {
                ClowderTerritory.CoordPair loc = ClowderTerritory.getCoordPair(x, z);
                ClowderTerritory.Ownership owner = ClowderTerritory.getOwnerFromCoords(loc);
                ClowderTerritory.TerritoryMeta meta = ClowderTerritory.territories.get(ClowderTerritory.coordsToCode(new ClowderTerritory.CoordPair(player.field_70176_ah, player.field_70164_aj)));
                TileEntityFlagBig flaggy = null;
                if (flaggy instanceof TileEntityFlagBig) {
                    flaggy = (TileEntityFlagBig)world.func_147438_o(meta.flagX, meta.flagY, meta.flagZ);
                }
                if (owner.owner != null && clowder.vassalTarget && clowder.enemy == owner.owner && !clowder.enemy.isRaidable()) {
                    flag.owner = null;
                    ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "If targetting a vassal, the master's land is safe when the master is offline!"));
                } else if (clowder.allies.containsKey(owner.owner)) {
                    flag.owner = null;
                    ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "This land belongs to our ally " + owner.owner.name + "!"));
                } else if (owner.owner != null && clowder.vassalTarget && clowder.enemy == owner.owner.suzerain && owner.owner.bitch) {
                    flag.owner = null;
                    ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "You cannot capture from another man's bitch, but you can use raiding weapons against their land!"));
                } else if (clowder.bitch && owner.owner != clowder.suzerain) {
                    flag.owner = null;
                    ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Bitches can only capture land during revolts from their master!"));
                } else if (flaggy != null && flaggy.holyLand && flag.owner != null && flag.owner.getWartime() > 0.0f) {
                    flag.owner = null;
                    ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "This territory is part of " + owner.owner.name + "'s core heartland!"));
                    ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "We can't get away with taking it during a border skirmish, we must wait until a true war!"));
                } else if (owner.owner != null && clowder.enemy == owner.owner && clowder.getWartime() > 0.0f || owner.owner != null && owner.owner.enemy == clowder && owner.owner.getWartime() > 0.0f || owner.owner.suzerain != null && clowder.enemy == owner.owner.suzerain && clowder.getWartime() > 0.0f || owner.owner.suzerain != null && owner.owner.suzerain.enemy == clowder && owner.owner.suzerain.getWartime() > 0.0f || owner.owner != null && clowder != null && !clowder.paxBritannica && clowder.totalenKrieg && owner.owner.totalenKrieg) {
                    flag.func_70296_d();
                } else {
                    flag.owner = null;
                    ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "You are not at war with this faction! Use /c skirmish *name* or wait until total war time!"));
                }
            } else {
                flag.owner = null;
                ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "You won't be able to raise this flag. This may be due to:"));
                ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "-You not being in any faction"));
                ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "-The flag not having sky access"));
                ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "-The flag not being in a foreign border chunk"));
                ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "-The flag being too close to another conquest flag"));
            }
        }
        super.func_149689_a(world, x, y, z, player, itemStack);
    }

    public boolean noProximity(World world, int x, int y, int z, Clowder clowder) {
        int range = 4;
        for (int ix = x - range; ix <= x + range; ++ix) {
            for (int iy = y - 3; iy <= y + 3; ++iy) {
                for (int iz = z - range; iz <= z + range; ++iz) {
                    if (ix == x && iy == y && iz == z || world.func_147439_a(ix, iy, iz) != ModBlocks.clowder_conquerer || !(world.func_147438_o(ix, iy, iz) instanceof TileEntityConquerer) || ((TileEntityConquerer)world.func_147438_o((int)ix, (int)iy, (int)iz)).owner != clowder) continue;
                    return false;
                }
            }
        }
        return true;
    }

    public void func_149749_a(World world, int x, int y, int z, Block b, int i) {
        TileEntityConquerer flag = (TileEntityConquerer)world.func_147438_o(x, y, z);
        if (flag == null || flag.owner != null) {
            // empty if block
        }
        super.func_149749_a(world, x, y, z, b, i);
    }
}

