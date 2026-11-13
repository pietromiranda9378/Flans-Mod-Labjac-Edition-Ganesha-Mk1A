/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.world.World
 */
package com.flansmod.common.driveables;

import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.SlotDriveableAmmunition;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ContainerDriveableInventory
extends Container {
    public InventoryPlayer inventory;
    public World world;
    public EntityDriveable plane;
    public int numItems;
    public int screen;
    public int maxScroll;
    public int scroll;
    public DriveableType type;

    public ContainerDriveableInventory(InventoryPlayer inventoryplayer, World worldy, EntityDriveable entPlane, int i) {
        this.inventory = inventoryplayer;
        this.world = worldy;
        this.plane = entPlane;
        this.type = this.plane.getDriveableType();
        this.screen = i;
        this.numItems = 0;
        switch (i) {
            case 0: {
                this.numItems = this.plane.driveableData.numGuns;
                this.maxScroll = this.numItems > 3 ? this.numItems - 3 : 0;
                break;
            }
            case 1: {
                this.numItems = this.plane.getDriveableType().numBombSlots;
                this.maxScroll = (this.numItems + 7) / 8 > 3 ? (this.numItems + 7) / 8 - 3 : 0;
                break;
            }
            case 2: {
                this.numItems = this.plane.getDriveableType().numCargoSlots;
                this.maxScroll = (this.numItems + 7) / 8 > 3 ? (this.numItems + 7) / 8 - 3 : 0;
                break;
            }
            case 3: {
                this.numItems = this.plane.getDriveableType().numMissileSlots;
                this.maxScroll = (this.numItems + 7) / 8 > 3 ? (this.numItems + 7) / 8 - 3 : 0;
            }
        }
        switch (this.screen) {
            case 0: {
                int slotsDone = 0;
                for (int j = 0; j < this.plane.driveableData.numGuns; ++j) {
                    int yPos = -1000;
                    if (slotsDone < 3 + this.scroll && slotsDone >= this.scroll) {
                        yPos = 25 + 19 * slotsDone;
                    }
                    this.func_75146_a(new SlotDriveableAmmunition(this.plane.driveableData, j, 29, yPos, this.type.filterAmmunition, this.plane.flying));
                    ++slotsDone;
                }
                break;
            }
            case 1: 
            case 2: 
            case 3: {
                int startSlot = this.plane.driveableData.getBombInventoryStart();
                if (this.screen == 2) {
                    startSlot = this.plane.driveableData.getCargoInventoryStart();
                }
                if (this.screen == 3) {
                    startSlot = this.plane.driveableData.getMissileInventoryStart();
                }
                int m = (this.numItems + 7) / 8;
                for (int row = 0; row < m; ++row) {
                    int yPos = -1000;
                    if (row < 3 + this.scroll && row >= this.scroll) {
                        yPos = 25 + 19 * (row - this.scroll);
                    }
                    for (int col = 0; col < ((row + this.scroll + 1) * 8 <= this.numItems ? 8 : this.numItems % 8); ++col) {
                        this.func_75146_a(new SlotDriveableAmmunition(this.plane.driveableData, startSlot + row * 8 + col, 10 + 18 * col, yPos, this.type.filterAmmunition, this.plane.flying));
                    }
                }
                break;
            }
        }
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.func_75146_a(new Slot((IInventory)inventoryplayer, col + row * 9 + 9, 8 + col * 18, 98 + row * 18));
            }
        }
        for (int col = 0; col < 9; ++col) {
            this.func_75146_a(new Slot((IInventory)inventoryplayer, col, 8 + col * 18, 156));
        }
    }

    public void updateScroll(int scrololol) {
        this.scroll = scrololol;
        switch (this.screen) {
            case 0: {
                int slotsDone = 0;
                for (int i = 0; i < this.plane.driveableData.numGuns; ++i) {
                    int yPos = -1000;
                    if (slotsDone < 3 + this.scroll && slotsDone >= this.scroll) {
                        yPos = 25 + 19 * (slotsDone - this.scroll);
                    }
                    ((Slot)this.field_75151_b.get((int)slotsDone)).field_75221_f = yPos;
                    ++slotsDone;
                }
                break;
            }
            case 1: 
            case 2: 
            case 3: {
                int m = (this.numItems + 7) / 8;
                for (int row = 0; row < m; ++row) {
                    int yPos = -1000;
                    if (row < 3 + this.scroll && row >= this.scroll) {
                        yPos = 25 + 19 * (row - this.scroll);
                    }
                    for (int col = 0; col < ((row + 1) * 8 <= this.numItems ? 8 : this.numItems % 8); ++col) {
                        ((Slot)this.field_75151_b.get((int)(row * 8 + col))).field_75221_f = yPos;
                    }
                }
                break;
            }
        }
    }

    public boolean func_75145_c(EntityPlayer entityplayer) {
        return true;
    }

    public ItemStack func_82846_b(EntityPlayer player, int slotID) {
        ItemStack stack = null;
        Slot currentSlot = (Slot)this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (slotID >= this.numItems ? !this.func_75135_a(slotStack, 0, this.numItems, false) : !this.func_75135_a(slotStack, this.numItems, this.field_75151_b.size(), true)) {
                return null;
            }
            if (slotStack.field_77994_a == 0) {
                currentSlot.func_75215_d(null);
            } else {
                currentSlot.func_75218_e();
            }
            if (slotStack.field_77994_a == stack.field_77994_a) {
                return null;
            }
            currentSlot.func_82870_a(player, slotStack);
        }
        return stack;
    }

    protected boolean func_75135_a(ItemStack stack, int startIndex, int endIndex, boolean reverseDirection) {
        boolean flag = false;
        int i = startIndex;
        if (reverseDirection) {
            i = endIndex - 1;
        }
        if (stack.func_77985_e()) {
            while (stack.field_77994_a > 0 && (!reverseDirection && i < endIndex || reverseDirection && i >= startIndex)) {
                Slot slot = (Slot)this.field_75151_b.get(i);
                ItemStack itemstack = slot.func_75211_c();
                int maxLimit = Math.min(stack.func_77976_d(), slot.func_75219_a());
                if (itemstack != null && ItemStack.func_77989_b((ItemStack)stack, (ItemStack)itemstack)) {
                    int j = itemstack.field_77994_a + stack.field_77994_a;
                    if (j <= maxLimit) {
                        stack.field_77994_a = 0;
                        itemstack.field_77994_a = j;
                        slot.func_75218_e();
                        flag = true;
                    } else if (itemstack.field_77994_a < maxLimit) {
                        stack.field_77994_a = maxLimit;
                        itemstack.field_77994_a = maxLimit;
                        slot.func_75218_e();
                        flag = true;
                    }
                }
                if (reverseDirection) {
                    --i;
                    continue;
                }
                ++i;
            }
        }
        if (stack.field_77994_a > 0) {
            i = reverseDirection ? endIndex - 1 : startIndex;
            while (!reverseDirection && i < endIndex || reverseDirection && i >= startIndex) {
                Slot slot1 = (Slot)this.field_75151_b.get(i);
                ItemStack itemstack1 = slot1.func_75211_c();
                if (itemstack1 == null && slot1.func_75214_a(stack)) {
                    if (stack.field_77994_a <= slot1.func_75219_a()) {
                        slot1.func_75215_d(stack.func_77946_l());
                        slot1.func_75218_e();
                        stack.field_77994_a = 0;
                        flag = true;
                        break;
                    }
                    itemstack1 = stack.func_77946_l();
                    stack.field_77994_a -= slot1.func_75219_a();
                    itemstack1.field_77994_a = slot1.func_75219_a();
                    slot1.func_75215_d(itemstack1);
                    slot1.func_75218_e();
                    flag = true;
                }
                if (reverseDirection) {
                    --i;
                    continue;
                }
                ++i;
            }
        }
        return flag;
    }
}

