/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 */
package com.flansmod.common.driveables;

import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.guns.ItemBullet;
import com.flansmod.common.parts.ItemPart;
import com.flansmod.common.parts.PartType;
import java.util.HashMap;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;

public class DriveableData
implements IInventory {
    public String type;
    public int numGuns;
    public int numBombs;
    public int numMissiles;
    public int numCargo;
    public ItemStack[] ammo;
    public ItemStack[] bombs;
    public ItemStack[] missiles;
    public ItemStack[] cargo;
    public PartType engine;
    public ItemStack fuel;
    public float fuelInTank;
    public float depth;
    public int totalCrew = 1;
    public int notFlooding = 1;
    public int notFloodingMax = 1;
    public int maximumCrew = 1;
    public float fakeReloadShell;
    public float fakeReloadMissile;
    public boolean flying = false;
    public float addedWeight = 0.0f;
    public int overheat = 0;
    public int overheatSuffer = 0;
    public int sinkingTimer = 0;
    public int sinkLimit = 400;
    public int repairingTimer = 0;
    public int repairLimit = 40;
    public HashMap<EnumDriveablePart, DriveablePart> parts = new HashMap();
    public boolean inventoryChanged = false;
    public int originX = 0;
    public int originY = 69;
    public int originZ = 0;
    public String puppy;
    public int morale = 1;
    public int panicTimer = 0;
    public int landBrake = 0;
    public int paintjobID;
    public int thermalTimer = 0;
    public int scopeTimer = 0;
    public int targetSwitchTimer = 0;
    public String seatBelt = "null";
    public int WarpLimit = 1;
    public int NPCtroops = 0;
    public int carrierTip = 0;
    public int catapult = 0;

    public DriveableData(NBTTagCompound tags, int paintjobID) {
        this(tags);
        this.paintjobID = paintjobID;
    }

    public DriveableData(NBTTagCompound tags) {
        this.readFromNBT(tags);
    }

    public void readFromNBT(NBTTagCompound tag) {
        int i;
        if (tag == null) {
            return;
        }
        if (!tag.func_74764_b("Type")) {
            return;
        }
        this.type = tag.func_74779_i("Type");
        DriveableType dType = DriveableType.getDriveable(this.type);
        this.numBombs = dType.numBombSlots;
        this.numCargo = dType.numCargoSlots;
        this.numMissiles = dType.numMissileSlots;
        this.numGuns = dType.ammoSlots();
        this.engine = PartType.getPart(tag.func_74779_i("Engine"));
        this.paintjobID = tag.func_74762_e("Paint");
        this.ammo = new ItemStack[this.numGuns];
        this.bombs = new ItemStack[this.numBombs];
        this.missiles = new ItemStack[this.numMissiles];
        this.cargo = new ItemStack[this.numCargo];
        for (i = 0; i < this.numGuns; ++i) {
            this.ammo[i] = ItemStack.func_77949_a((NBTTagCompound)tag.func_74775_l("Ammo " + i));
        }
        for (i = 0; i < this.numBombs; ++i) {
            this.bombs[i] = ItemStack.func_77949_a((NBTTagCompound)tag.func_74775_l("Bombs " + i));
        }
        for (i = 0; i < this.numMissiles; ++i) {
            this.missiles[i] = ItemStack.func_77949_a((NBTTagCompound)tag.func_74775_l("Missiles " + i));
        }
        for (i = 0; i < this.numCargo; ++i) {
            this.cargo[i] = ItemStack.func_77949_a((NBTTagCompound)tag.func_74775_l("Cargo " + i));
        }
        this.fuel = ItemStack.func_77949_a((NBTTagCompound)tag.func_74775_l("Fuel"));
        this.fuelInTank = tag.func_74762_e("FuelInTank");
        for (EnumDriveablePart part : EnumDriveablePart.values()) {
            this.parts.put(part, new DriveablePart(part, dType.health.get((Object)part)));
            this.parts.put(part, new DriveablePart(part, dType.crew.get((Object)part)));
        }
        for (DriveablePart part : this.parts.values()) {
            part.readFromNBT(tag);
        }
        this.recalculateCrewTotals(dType);
        if (!tag.func_74764_b("seatBelt")) {
            this.seatBelt = "null";
            return;
        }
        this.seatBelt = tag.func_74779_i("seatBelt");
        this.seatBelt = tag.func_74779_i("seatBelt");
        this.WarpLimit = !tag.func_74764_b("WarpLimiterino") ? dType.numPassengers : tag.func_74762_e("WarpLimiterino");
        this.NPCtroops = !tag.func_74764_b("NPCtrooperino") ? this.totalCrew : tag.func_74762_e("NPCtrooperino");
    }

    public void writeToNBT(NBTTagCompound tag) {
        int i;
        tag.func_74778_a("Type", this.type);
        tag.func_74778_a("Engine", this.engine.shortName);
        tag.func_74768_a("Paint", this.paintjobID);
        for (i = 0; i < this.ammo.length; ++i) {
            if (this.ammo[i] == null) continue;
            tag.func_74782_a("Ammo " + i, (NBTBase)this.ammo[i].func_77955_b(new NBTTagCompound()));
        }
        for (i = 0; i < this.bombs.length; ++i) {
            if (this.bombs[i] == null) continue;
            tag.func_74782_a("Bombs " + i, (NBTBase)this.bombs[i].func_77955_b(new NBTTagCompound()));
        }
        for (i = 0; i < this.missiles.length; ++i) {
            if (this.missiles[i] == null) continue;
            tag.func_74782_a("Missiles " + i, (NBTBase)this.missiles[i].func_77955_b(new NBTTagCompound()));
        }
        for (i = 0; i < this.cargo.length; ++i) {
            if (this.cargo[i] == null) continue;
            tag.func_74782_a("Cargo " + i, (NBTBase)this.cargo[i].func_77955_b(new NBTTagCompound()));
        }
        if (this.fuel != null) {
            tag.func_74782_a("Fuel", (NBTBase)this.fuel.func_77955_b(new NBTTagCompound()));
        }
        tag.func_74768_a("FuelInTank", (int)this.fuelInTank);
        for (DriveablePart part : this.parts.values()) {
            part.writeToNBT(tag);
        }
        tag.func_74778_a("seatBelt", this.seatBelt);
        tag.func_74768_a("WarpLimiterino", this.WarpLimit);
    }

    public void recalculateCrewTotals(DriveableType dType) {
        int countedCrew = 0;
        int countedMaxCrew = 0;
        for (DriveablePart part : this.parts.values()) {
            if (part == null) continue;
            if (part.maxCrew < 0) {
                part.maxCrew = 0;
            }
            if (part.crew < 0) {
                part.crew = 0;
            }
            if (part.crew > part.maxCrew) {
                part.crew = part.maxCrew;
            }
            countedMaxCrew += part.maxCrew;
            if (part.dead) continue;
            countedCrew += part.crew;
        }
        DriveablePart core = this.parts.get((Object)EnumDriveablePart.core);
        if (dType != null && dType.mobileInfantry && core != null && core.maxCrew > 1) {
            this.maximumCrew = Math.max(core.maxCrew, 1);
            this.totalCrew = Math.min(Math.max(core.crew, 0), this.maximumCrew);
            return;
        }
        this.maximumCrew = Math.max(countedMaxCrew, 1);
        this.totalCrew = Math.max(countedCrew, 0);
    }

    public int func_70302_i_() {
        return this.getFuelSlot() + 1;
    }

    public ItemStack func_70301_a(int i) {
        ItemStack[] inv = this.ammo;
        if (i >= this.ammo.length) {
            inv = this.bombs;
            if ((i -= this.ammo.length) >= this.bombs.length) {
                inv = this.missiles;
                if ((i -= this.bombs.length) >= this.missiles.length) {
                    inv = this.cargo;
                    if ((i -= this.missiles.length) >= this.cargo.length) {
                        return this.fuel;
                    }
                }
            }
        }
        return inv[i];
    }

    public ItemStack func_70298_a(int i, int j) {
        ItemStack[] inv = this.ammo;
        if (i >= this.ammo.length) {
            inv = this.bombs;
            if ((i -= this.ammo.length) >= this.bombs.length) {
                inv = this.missiles;
                if ((i -= this.bombs.length) >= this.missiles.length) {
                    inv = this.cargo;
                    if ((i -= this.missiles.length) >= this.cargo.length) {
                        i -= this.cargo.length;
                        inv = new ItemStack[]{this.fuel};
                        this.func_70299_a(this.getFuelSlot(), null);
                    }
                }
            }
        }
        if (inv[i] != null) {
            if (inv[i].field_77994_a <= j) {
                ItemStack itemstack = inv[i];
                inv[i] = null;
                return itemstack;
            }
            ItemStack itemstack1 = inv[i].func_77979_a(j);
            if (inv[i].field_77994_a <= 0) {
                inv[i] = null;
            }
            return itemstack1;
        }
        return null;
    }

    public ItemStack func_70304_b(int i) {
        return this.func_70301_a(i);
    }

    public void func_70299_a(int i, ItemStack stack) {
        if (stack != null) {
            this.inventoryChanged = true;
        }
        ItemStack[] inv = this.ammo;
        if (i >= this.ammo.length) {
            inv = this.bombs;
            if ((i -= this.ammo.length) >= this.bombs.length) {
                inv = this.missiles;
                if ((i -= this.bombs.length) >= this.missiles.length) {
                    inv = this.cargo;
                    if ((i -= this.missiles.length) >= this.cargo.length) {
                        this.fuel = stack;
                        return;
                    }
                }
            }
        }
        inv[i] = stack;
    }

    public String func_145825_b() {
        return "Flan's Secret Data";
    }

    public int func_70297_j_() {
        return 64;
    }

    public void func_70296_d() {
    }

    public boolean func_70300_a(EntityPlayer player) {
        return true;
    }

    public void func_70295_k_() {
    }

    public void func_70305_f() {
    }

    public int getAmmoInventoryStart() {
        return 0;
    }

    public int getBombInventoryStart() {
        return this.ammo.length;
    }

    public int getMissileInventoryStart() {
        return this.ammo.length + this.bombs.length;
    }

    public int getCargoInventoryStart() {
        return this.ammo.length + this.bombs.length + this.missiles.length;
    }

    public int getFuelSlot() {
        return this.ammo.length + this.bombs.length + this.missiles.length + this.cargo.length;
    }

    public boolean func_145818_k_() {
        return false;
    }

    public boolean func_94041_b(int i, ItemStack itemstack) {
        if (i < this.getBombInventoryStart() && itemstack != null && itemstack.func_77973_b() instanceof ItemBullet) {
            return true;
        }
        if (i >= this.getBombInventoryStart() && i < this.getMissileInventoryStart() && itemstack != null && itemstack.func_77973_b() instanceof ItemBullet) {
            return true;
        }
        if (i >= this.getMissileInventoryStart() && i < this.getCargoInventoryStart() && itemstack != null && itemstack.func_77973_b() instanceof ItemBullet) {
            return true;
        }
        if (i >= this.getCargoInventoryStart() && i < this.getFuelSlot()) {
            return true;
        }
        return i == this.getFuelSlot() && itemstack != null && itemstack.func_77973_b() instanceof ItemPart && ((ItemPart)itemstack.func_77973_b()).type.category == 9;
    }
}

