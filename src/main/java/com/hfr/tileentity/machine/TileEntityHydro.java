/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.ISidedInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.TileEntity
 */
package com.hfr.tileentity.machine;

import com.hfr.blocks.ModBlocks;
import com.hfr.items.ModItems;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.tile.AuxElectricityPacket;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;

public class TileEntityHydro
extends TileEntity
implements ISidedInventory {
    public ItemStack[] slots = new ItemStack[1];
    public int power;
    public static final int maxPower = 10000;
    private String customName;
    int rate = 1;
    int maxHeight = 5;
    int maxWidth = 9;

    public int func_70302_i_() {
        return this.slots.length;
    }

    public ItemStack func_70301_a(int i) {
        return this.slots[i];
    }

    public ItemStack func_70304_b(int i) {
        if (this.slots[i] != null) {
            ItemStack itemStack = this.slots[i];
            this.slots[i] = null;
            return itemStack;
        }
        return null;
    }

    public void func_70299_a(int i, ItemStack itemStack) {
        this.slots[i] = itemStack;
        if (itemStack != null && itemStack.field_77994_a > this.func_70297_j_()) {
            itemStack.field_77994_a = this.func_70297_j_();
        }
    }

    public String func_145825_b() {
        return this.func_145818_k_() ? this.customName : "container.hydro";
    }

    public boolean func_145818_k_() {
        return this.customName != null && this.customName.length() > 0;
    }

    public void setCustomName(String name) {
        this.customName = name;
    }

    public int func_70297_j_() {
        return 64;
    }

    public boolean func_70300_a(EntityPlayer player) {
        if (this.field_145850_b.func_147438_o(this.field_145851_c, this.field_145848_d, this.field_145849_e) != this) {
            return false;
        }
        return player.func_70092_e((double)this.field_145851_c + 0.5, (double)this.field_145848_d + 0.5, (double)this.field_145849_e + 0.5) <= 64.0;
    }

    public void func_70295_k_() {
    }

    public void func_70305_f() {
    }

    public boolean func_94041_b(int i, ItemStack itemStack) {
        return true;
    }

    public ItemStack func_70298_a(int i, int j) {
        if (this.slots[i] != null) {
            if (this.slots[i].field_77994_a <= j) {
                ItemStack itemStack = this.slots[i];
                this.slots[i] = null;
                return itemStack;
            }
            ItemStack itemStack1 = this.slots[i].func_77979_a(j);
            if (this.slots[i].field_77994_a == 0) {
                this.slots[i] = null;
            }
            return itemStack1;
        }
        return null;
    }

    public void func_145839_a(NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        NBTTagList list = nbt.func_150295_c("items", 10);
        this.slots = new ItemStack[this.func_70302_i_()];
        for (int i = 0; i < list.func_74745_c(); ++i) {
            NBTTagCompound nbt1 = list.func_150305_b(i);
            byte b0 = nbt1.func_74771_c("slot");
            if (b0 < 0 || b0 >= this.slots.length) continue;
            this.slots[b0] = ItemStack.func_77949_a((NBTTagCompound)nbt1);
        }
    }

    public void func_145841_b(NBTTagCompound nbt) {
        super.func_145841_b(nbt);
        NBTTagList list = new NBTTagList();
        for (int i = 0; i < this.slots.length; ++i) {
            if (this.slots[i] == null) continue;
            NBTTagCompound nbt1 = new NBTTagCompound();
            nbt1.func_74774_a("slot", (byte)i);
            this.slots[i].func_77955_b(nbt1);
            list.func_74742_a((NBTBase)nbt1);
        }
        nbt.func_74782_a("items", (NBTBase)list);
    }

    public int[] func_94128_d(int p_94128_1_) {
        return new int[]{0};
    }

    public boolean func_102007_a(int i, ItemStack itemStack, int j) {
        return this.func_94041_b(i, itemStack);
    }

    public boolean func_102008_b(int i, ItemStack itemStack, int j) {
        return true;
    }

    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            int walls = this.getWallNr();
            int turbines = this.getTurbineNr();
            if (walls > 0 && turbines > 0) {
                this.power += this.getRate(walls, turbines);
            }
            if (this.power >= 10000) {
                this.power -= 10000;
                if (this.slots[0] == null) {
                    this.slots[0] = new ItemStack(ModItems.tidal_energy);
                } else if (this.slots[0].func_77973_b() == ModItems.tidal_energy && this.slots[0].field_77994_a < 64) {
                    ++this.slots[0].field_77994_a;
                }
            }
            PacketDispatcher.wrapper.sendToAll((IMessage)new AuxElectricityPacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.power));
        }
    }

    public int getRate(int walls, int turbines) {
        double bonus = 0.0;
        for (int i = 0; i < turbines; ++i) {
            bonus += 1.0 / Math.pow(2.0, i);
        }
        return (int)((double)(walls * this.rate) * bonus * 0.25);
    }

    public int getWallNr() {
        int counter = 0;
        for (int i = -this.maxWidth; i <= this.maxWidth; ++i) {
            for (int j = -this.maxHeight; j <= this.maxHeight; ++j) {
                Block b = null;
                if (this.func_145832_p() == 3) {
                    b = this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + j, this.field_145849_e + i);
                    if (b == ModBlocks.hydro_core && (i != 0 || j != 0)) {
                        this.field_145850_b.func_147480_a(this.field_145851_c, this.field_145848_d, this.field_145849_e, true);
                        return 0;
                    }
                    if (b != ModBlocks.hydro_wall && b != ModBlocks.hydro_turbine && b != ModBlocks.hydro_core) continue;
                    if (this.field_145850_b.func_147439_a(this.field_145851_c + 1, this.field_145848_d + j, this.field_145849_e + i).func_149688_o() == Material.field_151586_h && this.validFront(this.field_145850_b.func_147439_a(this.field_145851_c - 1, this.field_145848_d + j, this.field_145849_e + i), i % 2 == 0)) {
                        ++counter;
                        continue;
                    }
                    if (!this.validFront(this.field_145850_b.func_147439_a(this.field_145851_c + 1, this.field_145848_d + j, this.field_145849_e + i), i % 2 == 0) || this.field_145850_b.func_147439_a(this.field_145851_c - 1, this.field_145848_d + j, this.field_145849_e + i).func_149688_o() != Material.field_151586_h) continue;
                    ++counter;
                    continue;
                }
                if (this.func_145832_p() != 2) continue;
                b = this.field_145850_b.func_147439_a(this.field_145851_c + i, this.field_145848_d + j, this.field_145849_e);
                if (b == ModBlocks.hydro_core && (i != 0 || j != 0)) {
                    this.field_145850_b.func_147480_a(this.field_145851_c, this.field_145848_d, this.field_145849_e, true);
                    return 0;
                }
                if (b != ModBlocks.hydro_wall && b != ModBlocks.hydro_turbine && b != ModBlocks.hydro_core) continue;
                if (this.field_145850_b.func_147439_a(this.field_145851_c + i, this.field_145848_d + j, this.field_145849_e + 1).func_149688_o() == Material.field_151586_h && this.validFront(this.field_145850_b.func_147439_a(this.field_145851_c + i, this.field_145848_d + j, this.field_145849_e - 1), i % 2 == 0)) {
                    ++counter;
                    continue;
                }
                if (!this.validFront(this.field_145850_b.func_147439_a(this.field_145851_c + i, this.field_145848_d + j, this.field_145849_e + 1), i % 2 == 0) || this.field_145850_b.func_147439_a(this.field_145851_c + i, this.field_145848_d + j, this.field_145849_e - 1).func_149688_o() != Material.field_151586_h) continue;
                ++counter;
            }
        }
        return counter;
    }

    public int getTurbineNr() {
        int counter;
        block5: {
            Block b;
            int i;
            block4: {
                Block b2;
                int i2;
                counter = 0;
                if (this.func_145832_p() != 3) break block4;
                for (i2 = 1; i2 < this.maxWidth && ((b2 = this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d, this.field_145849_e + i2)) == ModBlocks.hydro_wall || b2 == ModBlocks.hydro_turbine); ++i2) {
                    if (b2 == ModBlocks.hydro_wall || i2 % 2 != 0 || b2 != ModBlocks.hydro_turbine || !this.checkTurbineSeg(this.field_145851_c, this.field_145849_e + i2)) continue;
                    ++counter;
                }
                for (i2 = 1; i2 < this.maxWidth && ((b2 = this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d, this.field_145849_e - i2)) == ModBlocks.hydro_wall || b2 == ModBlocks.hydro_turbine); ++i2) {
                    if (b2 == ModBlocks.hydro_wall || i2 % 2 != 0 || b2 != ModBlocks.hydro_turbine || !this.checkTurbineSeg(this.field_145851_c, this.field_145849_e - i2)) continue;
                    ++counter;
                }
                break block5;
            }
            if (this.func_145832_p() != 2) break block5;
            for (i = 1; i < this.maxWidth && ((b = this.field_145850_b.func_147439_a(this.field_145851_c + i, this.field_145848_d, this.field_145849_e)) == ModBlocks.hydro_wall || b == ModBlocks.hydro_turbine); ++i) {
                if (b == ModBlocks.hydro_wall || i % 2 != 0 || b != ModBlocks.hydro_turbine || !this.checkTurbineSeg(this.field_145851_c + i, this.field_145849_e)) continue;
                ++counter;
            }
            for (i = 1; i < this.maxWidth && ((b = this.field_145850_b.func_147439_a(this.field_145851_c - i, this.field_145848_d, this.field_145849_e)) == ModBlocks.hydro_wall || b == ModBlocks.hydro_turbine); ++i) {
                if (b == ModBlocks.hydro_wall || i % 2 != 0 || b != ModBlocks.hydro_turbine || !this.checkTurbineSeg(this.field_145851_c - i, this.field_145849_e)) continue;
                ++counter;
            }
        }
        return counter;
    }

    private boolean validFront(Block b, boolean seg) {
        if (b.func_149688_o() == Material.field_151579_a) {
            return true;
        }
        return seg && b.func_149688_o() == Material.field_151586_h;
    }

    public boolean checkTurbineSeg(int x, int z) {
        Block b0 = this.field_145850_b.func_147439_a(x, this.field_145848_d, z);
        Block b1 = this.field_145850_b.func_147439_a(x, this.field_145848_d + 1, z);
        Block b2 = this.field_145850_b.func_147439_a(x, this.field_145848_d + 2, z);
        return b0 == ModBlocks.hydro_turbine && b1.func_149688_o() == Material.field_151586_h && b2 == ModBlocks.hydro_wall;
    }

    public long getPowerScaled(long i) {
        return (long)this.power * i / 10000L;
    }
}

