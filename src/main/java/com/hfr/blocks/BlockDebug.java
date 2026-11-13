/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.world.World
 */
package com.hfr.blocks;

import com.hfr.clowder.ClowderTerritory;
import com.hfr.tileentity.TileEntityDebug;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;

public class BlockDebug
extends BlockContainer {
    public BlockDebug(Material p_i45386_1_) {
        super(p_i45386_1_);
    }

    public TileEntity func_149915_a(World p_149915_1_, int p_149915_2_) {
        return new TileEntityDebug();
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

    public boolean func_149727_a(World world, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        if (!world.field_72995_K) {
            ClowderTerritory.Ownership owner = ClowderTerritory.getOwnerFromInts(x, z);
            System.out.println((Object)owner.zone);
            if (owner.zone == ClowderTerritory.Zone.WILDERNESS) {
                ClowderTerritory.setZoneForCoord(world, ClowderTerritory.getCoordPair(x, z), ClowderTerritory.Zone.SAFEZONE);
                player.func_145747_a((IChatComponent)new ChatComponentText("NOW SAFE ZONE"));
            } else if (owner.zone == ClowderTerritory.Zone.SAFEZONE) {
                ClowderTerritory.setZoneForCoord(world, ClowderTerritory.getCoordPair(x, z), ClowderTerritory.Zone.WARZONE);
                player.func_145747_a((IChatComponent)new ChatComponentText("NOW WAR ZONE"));
            } else {
                ClowderTerritory.setZoneForCoord(world, ClowderTerritory.getCoordPair(x, z), ClowderTerritory.Zone.WILDERNESS);
                player.func_145747_a((IChatComponent)new ChatComponentText("NOW WILDERNESS"));
            }
            return true;
        }
        return true;
    }
}

