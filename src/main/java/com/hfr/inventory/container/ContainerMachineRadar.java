/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.ICrafting
 */
package com.hfr.inventory.container;

import com.hfr.tileentity.machine.TileEntityMachineRadar;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ICrafting;

public class ContainerMachineRadar
extends Container {
    private TileEntityMachineRadar radar;

    public ContainerMachineRadar(InventoryPlayer invPlayer, TileEntityMachineRadar tedf) {
        this.radar = tedf;
    }

    public void func_75132_a(ICrafting crafting) {
        super.func_75132_a(crafting);
    }

    public boolean func_75145_c(EntityPlayer player) {
        return true;
    }
}

