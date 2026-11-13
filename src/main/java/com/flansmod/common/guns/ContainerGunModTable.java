/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.world.World
 */
package com.flansmod.common.guns;

import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.InventoryGunModTable;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.SlotGun;
import com.flansmod.common.paintjob.Paintjob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ContainerGunModTable
extends Container {
    public static final int HELD_GUN_EDITOR_SENTINEL = 1196772933;
    private InventoryGunModTable inventory;
    public InventoryPlayer playerInv;
    public World world;
    private final boolean heldGunEditor;
    private final int originalHotbarSlot;

    public ContainerGunModTable(InventoryPlayer i, World w) {
        this(i, w, false);
    }

    public ContainerGunModTable(InventoryPlayer i, World w, boolean loadHeldGun) {
        ItemStack heldItem;
        int col;
        this.playerInv = i;
        this.inventory = new InventoryGunModTable();
        this.world = w;
        this.heldGunEditor = loadHeldGun;
        this.originalHotbarSlot = loadHeldGun ? i.field_70461_c : -1;
        SlotGun gunSlot = new SlotGun((IInventory)this.inventory, 0, 184, 37, null);
        this.func_75146_a(gunSlot);
        for (int k = 0; k < 8; ++k) {
            this.func_75146_a(new SlotGun((IInventory)this.inventory, k + 1, 17 + k * 18, 89, gunSlot));
        }
        for (col = 0; col < 8; ++col) {
            this.func_75146_a(new SlotGun((IInventory)this.inventory, 9 + col, 17 + col * 18, 115 + col * 18, gunSlot));
        }
        for (int row = 0; row < 3; ++row) {
            for (int col2 = 0; col2 < 9; ++col2) {
                this.func_75146_a(new Slot((IInventory)this.playerInv, col2 + row * 9 + 9, 8 + col2 * 18, 154 + row * 18));
            }
        }
        for (col = 0; col < 9; ++col) {
            this.func_75146_a(new Slot((IInventory)this.playerInv, col, 8 + col * 18, 212));
        }
        if (loadHeldGun && (heldItem = this.playerInv.func_70448_g()) != null && heldItem.func_77973_b() instanceof ItemGun && !((ItemGun)heldItem.func_77973_b()).type.deployable) {
            ((ItemGun)heldItem.func_77973_b()).type.getAttachment(heldItem, "scope");
            this.playerInv.func_70299_a(this.originalHotbarSlot, null);
            this.inventory.func_70299_a(0, heldItem);
        }
    }

    public void func_75134_a(EntityPlayer player) {
        super.func_75134_a(player);
        if (this.world.field_72995_K) {
            return;
        }
        ItemStack gunStack = this.inventory.func_70304_b(0);
        if (gunStack == null) {
            return;
        }
        if (this.heldGunEditor && this.originalHotbarSlot >= 0 && player.field_71071_by.func_70301_a(this.originalHotbarSlot) == null) {
            player.field_71071_by.func_70299_a(this.originalHotbarSlot, gunStack);
        } else if (!this.heldGunEditor || !player.field_71071_by.func_70441_a(gunStack)) {
            player.func_71019_a(gunStack, false);
        }
        if (this.heldGunEditor) {
            player.field_71071_by.func_70296_d();
            player.field_71069_bz.func_75142_b();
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
            if (slotID >= 17) {
                return null;
            }
            if (!this.func_75135_a(slotStack, 17, this.field_75151_b.size(), true)) {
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

    public void pressButton(boolean paint, boolean left) {
    }

    public void clickPaintjob(int id) {
        ItemStack gunStack = this.inventory.func_70301_a(0);
        if (gunStack != null && gunStack.func_77973_b() instanceof ItemGun) {
            GunType gunType = ((ItemGun)gunStack.func_77973_b()).type;
            this.clickPaintjob(gunType.getPaintjob(id));
        }
    }

    public void clickPaintjob(Paintjob paintjob) {
        ItemStack gunStack = this.inventory.func_70301_a(0);
        if (gunStack != null && gunStack.func_77973_b() instanceof ItemGun) {
            GunType gunType = ((ItemGun)gunStack.func_77973_b()).type;
            int numDyes = paintjob.dyesNeeded.length;
            if (!this.playerInv.field_70458_d.field_71075_bZ.field_75098_d) {
                ItemStack stack;
                int s;
                int amountNeeded;
                int n;
                for (n = 0; n < numDyes; ++n) {
                    amountNeeded = paintjob.dyesNeeded[n].field_77994_a;
                    for (s = 0; s < this.playerInv.func_70302_i_(); ++s) {
                        stack = this.playerInv.func_70301_a(s);
                        if (stack == null || stack.func_77973_b() != Items.field_151100_aR || stack.func_77960_j() != paintjob.dyesNeeded[n].func_77960_j()) continue;
                        amountNeeded -= stack.field_77994_a;
                    }
                    if (amountNeeded <= 0) continue;
                    return;
                }
                for (n = 0; n < numDyes; ++n) {
                    amountNeeded = paintjob.dyesNeeded[n].field_77994_a;
                    for (s = 0; s < this.playerInv.func_70302_i_(); ++s) {
                        if (amountNeeded <= 0 || (stack = this.playerInv.func_70301_a(s)) == null || stack.func_77973_b() != Items.field_151100_aR || stack.func_77960_j() != paintjob.dyesNeeded[n].func_77960_j()) continue;
                        ItemStack consumed = this.playerInv.func_70298_a(s, amountNeeded);
                        amountNeeded -= consumed.field_77994_a;
                    }
                }
            }
            gunStack.func_77964_b(paintjob.ID);
        }
    }
}

