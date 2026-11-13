/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.inventory.ISidedInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 */
package com.hfr.tileentity.machine;

import com.hfr.data.StockData;
import com.hfr.items.ModItems;
import com.hfr.main.MainRegistry;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.tile.StockPacket;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;

public class TileEntityMachineMarket
extends TileEntity
implements ISidedInventory {
    public ItemStack[] slots = new ItemStack[6];
    private String customName;
    public static List<StockData.Stock> stocks = new ArrayList<StockData.Stock>();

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
        return this.func_145818_k_() ? this.customName : "container.machineMarket";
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
        return false;
    }

    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            StockData data = StockData.getData(this.field_145850_b);
            List list = this.field_145850_b.func_72872_a(EntityPlayer.class, AxisAlignedBB.func_72330_a((double)(this.field_145851_c - 10), (double)(this.field_145848_d - 10), (double)(this.field_145849_e - 10), (double)(this.field_145851_c + 10), (double)(this.field_145848_d + 10), (double)(this.field_145849_e + 10)));
            block0: for (EntityPlayer player : list) {
                int i = 0;
                while (true) {
                    if (i >= StockData.stocks.size()) continue block0;
                    StockData.Stock stock = StockData.stocks.get(i);
                    int shares = data.getShares(player.getDisplayName(), stock);
                    PacketDispatcher.wrapper.sendTo((IMessage)new StockPacket(stock.name, stock.shortname, stock.value, shares, i), (EntityPlayerMP)player);
                    ++i;
                }
            }
        }
    }

    public void buyStock(StockData.Stock stock, String player) {
        int price = (int)Math.ceil(stock.value[14]);
        int coins = 0;
        for (int i = 0; i < 3; ++i) {
            if (this.slots[i] == null || this.slots[i].func_77973_b() != ModItems.coin) continue;
            coins += this.slots[i].field_77994_a;
        }
        if (coins < price) {
            return;
        }
        StockData data = StockData.getData(this.field_145850_b);
        int stocks = data.getShares(player, stock);
        if (stocks >= MainRegistry.stockCap) {
            return;
        }
        data.setShares(player, stock, stocks + 1);
        block1: for (int i = 0; i < price; ++i) {
            for (int j = 0; j < 3; ++j) {
                if (this.slots[j] == null || this.slots[j].func_77973_b() != ModItems.coin) continue;
                this.func_70298_a(j, 1);
                continue block1;
            }
        }
    }

    public void sellStock(StockData.Stock stock, String player) {
        int price = (int)Math.floor(stock.value[14]);
        int space = 0;
        for (int i = 3; i < 6; ++i) {
            if (this.slots[i] != null && this.slots[i].func_77973_b() == ModItems.coin) {
                space += 64 - this.slots[i].field_77994_a;
            }
            if (this.slots[i] != null) continue;
            space += 64;
        }
        if (space < price) {
            return;
        }
        StockData data = StockData.getData(this.field_145850_b);
        int stocks = data.getShares(player, stock);
        if (stocks == 0) {
            return;
        }
        data.setShares(player, stock, stocks - 1);
        block1: for (int i = 0; i < price; ++i) {
            for (int j = 3; j < 6; ++j) {
                if (this.slots[j] != null && this.slots[j].func_77973_b() == ModItems.coin && this.slots[j].field_77994_a < 64) {
                    this.func_70298_a(j, -1);
                    continue block1;
                }
                if (this.slots[j] != null) continue;
                this.slots[j] = new ItemStack(ModItems.coin);
                continue block1;
            }
        }
    }

    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntity.INFINITE_EXTENT_AABB;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
}

