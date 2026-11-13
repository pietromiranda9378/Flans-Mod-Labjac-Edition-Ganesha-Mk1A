/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.world.World
 */
package com.flansmod.common.guns;

import com.flansmod.common.guns.ItemGun;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class QueuedReload {
    private World world;
    private Entity entity;
    private IInventory inventory;
    private boolean creative;
    private boolean combineAmmoOnReload;
    private boolean ammoToUpperInventory;
    private boolean forceReload;
    public final ItemStack gunStack;
    private boolean didReload = false;
    private float reloadTime = 0.0f;

    public QueuedReload(ItemStack gunStack, float reloadTime, World world, Entity entity, IInventory inventory, boolean creative, boolean forceReload, boolean combineAmmoOnReload, boolean ammoToUpperInventory) {
        this.gunStack = gunStack;
        this.reloadTime = reloadTime;
        this.world = world;
        this.entity = entity;
        this.inventory = inventory;
        this.creative = creative;
        this.forceReload = forceReload;
        this.combineAmmoOnReload = combineAmmoOnReload;
        this.ammoToUpperInventory = ammoToUpperInventory;
    }

    public void decrementReloadTime() {
        if (this.reloadTime > 0.0f) {
            this.reloadTime -= 1.0f;
        }
    }

    public float getReloadTime() {
        return this.reloadTime;
    }

    public void doReload() {
        if (this.didReload || this.gunStack == null) {
            return;
        }
        this.didReload = true;
        ItemGun gun = (ItemGun)this.gunStack.func_77973_b();
        gun.reload(this.gunStack, gun.type, this.world, this.entity, this.inventory, this.creative, this.forceReload, this.combineAmmoOnReload, this.ammoToUpperInventory, this.reloadTime, false);
    }
}

