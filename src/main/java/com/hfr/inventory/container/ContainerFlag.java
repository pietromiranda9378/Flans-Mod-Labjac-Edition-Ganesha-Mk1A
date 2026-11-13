/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 */
package com.hfr.inventory.container;

import com.hfr.tileentity.clowder.TileEntityFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;

public class ContainerFlag
extends Container {
    private TileEntityFlag diFurnace;

    public ContainerFlag(InventoryPlayer invPlayer, TileEntityFlag tedf) {
        this.diFurnace = tedf;
    }

    public boolean func_75145_c(EntityPlayer player) {
        return this.diFurnace.func_70300_a(player);
    }
}

