/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.ISidedInventory
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 */
package com.hfr.tileentity.machine;

import com.hfr.items.ModItems;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.tile.AuxGaugePacket;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;

public class TileEntityTank
extends TileEntity
implements ISidedInventory {
    private ItemStack[] slots = new ItemStack[4];
    private static final int[] slots_top = new int[]{0};
    private static final int[] slots_bottom = new int[]{0};
    private static final int[] slots_side = new int[]{0};
    public int type;
    public int fill;
    public static final int maxFill = 2000000;
    public static final int FLUID_OIL = 0;
    public static final int FLUID_GAS = 1;
    public static final int FLUID_HEAVY = 2;
    public static final int FLUID_DIESEL = 3;
    public static final int FLUID_KEROSENE = 4;
    public static final int FLUID_PETROLEUM = 5;
    private String customName;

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
        return this.func_145818_k_() ? this.customName : "container.tank";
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
        return false;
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
        this.fill = nbt.func_74762_e("fill");
        this.type = nbt.func_74762_e("type");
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
        nbt.func_74768_a("fill", this.fill);
        nbt.func_74768_a("type", this.type);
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
        return p_94128_1_ == 0 ? slots_bottom : (p_94128_1_ == 1 ? slots_top : slots_side);
    }

    public boolean func_102007_a(int i, ItemStack itemStack, int j) {
        return this.func_94041_b(i, itemStack);
    }

    public boolean func_102008_b(int i, ItemStack itemStack, int j) {
        return false;
    }

    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.fill == 0 && this.slots[0] != null) {
                if (this.slots[0].func_77973_b() == ModItems.canister_oil) {
                    this.type = 0;
                }
                if (this.slots[0].func_77973_b() == ModItems.gas_natural) {
                    this.type = 1;
                }
                if (this.slots[0].func_77973_b() == ModItems.canister_petroil) {
                    this.type = 2;
                }
                if (this.slots[0].func_77973_b() == ModItems.canister_diesel) {
                    this.type = 3;
                }
                if (this.slots[0].func_77973_b() == ModItems.canister_kerosene) {
                    this.type = 4;
                }
                if (this.slots[0].func_77973_b() == ModItems.gas_petroleum) {
                    this.type = 5;
                }
            }
            Item full = ModItems.canister_oil;
            Item empty = ModItems.canister_empty;
            switch (this.type) {
                case 1: {
                    full = ModItems.gas_natural;
                    empty = ModItems.gas_empty;
                    break;
                }
                case 5: {
                    full = ModItems.gas_petroleum;
                    empty = ModItems.gas_empty;
                    break;
                }
                case 2: {
                    full = ModItems.canister_petroil;
                    break;
                }
                case 3: {
                    full = ModItems.canister_diesel;
                    break;
                }
                case 4: {
                    full = ModItems.canister_kerosene;
                }
            }
            if (this.slots[0] != null && this.slots[0].func_77973_b() == full && this.fill + 1000 <= 2000000) {
                if (this.slots[1] != null && this.slots[1].func_77973_b() == empty && this.slots[1].field_77994_a < this.slots[1].func_77976_d()) {
                    this.func_70298_a(0, 1);
                    ++this.slots[1].field_77994_a;
                    this.fill += 1000;
                } else if (this.slots[1] == null) {
                    this.func_70298_a(0, 1);
                    this.slots[1] = new ItemStack(empty);
                    this.fill += 1000;
                }
            }
            if (this.fill >= 1000 && this.slots[2] != null && this.slots[2].func_77973_b() == empty) {
                if (this.slots[3] != null && this.slots[3].func_77973_b() == full && this.slots[3].field_77994_a < this.slots[3].func_77976_d()) {
                    this.func_70298_a(2, 1);
                    ++this.slots[3].field_77994_a;
                    this.fill -= 1000;
                }
                if (this.slots[3] == null) {
                    this.func_70298_a(2, 1);
                    this.slots[3] = new ItemStack(full);
                    this.fill -= 1000;
                }
            }
            PacketDispatcher.wrapper.sendToAll((IMessage)new AuxGaugePacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.fill, 0));
            PacketDispatcher.wrapper.sendToAll((IMessage)new AuxGaugePacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.type, 1));
        }
    }

    public long getFillScaled(long i) {
        return (long)this.fill * i / 2000000L;
    }

    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntity.INFINITE_EXTENT_AABB;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
}

