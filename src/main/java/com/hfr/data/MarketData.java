/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldSavedData
 */
package com.hfr.data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;

public class MarketData
extends WorldSavedData {
    public HashMap<String, List<Offer>> offers = new HashMap();

    public MarketData() {
        super("hfr_market");
    }

    public MarketData(String name) {
        super(name);
    }

    public static MarketData getData(World worldObj) {
        MarketData data = (MarketData)worldObj.perWorldStorage.func_75742_a(MarketData.class, "hfr_market");
        if (data == null) {
            worldObj.perWorldStorage.func_75745_a("hfr_market", (WorldSavedData)new MarketData());
            data = (MarketData)worldObj.perWorldStorage.func_75742_a(MarketData.class, "hfr_market");
        }
        return data;
    }

    public void func_76184_a(NBTTagCompound nbt) {
        int count = nbt.func_74762_e("count");
        this.readMarkets(nbt, count);
    }

    public void readMarkets(NBTTagCompound nbt, int count) {
        for (int index = 0; index < count; ++index) {
            String name = nbt.func_74779_i("market_" + index);
            int offerCount = nbt.func_74762_e("offercount_" + index);
            for (int off = 0; off < offerCount; ++off) {
                this.readOffers(nbt, name, off);
            }
        }
    }

    public void readMarketFromPacket(NBTTagCompound nbt) {
        String name = nbt.func_74779_i("market");
        int offerCount = nbt.func_74762_e("offercount");
        for (int off = 0; off < offerCount; ++off) {
            this.readOffers(nbt, name, off);
        }
    }

    public void readOffers(NBTTagCompound nbt, String name, int index) {
        ItemStack[] slots = new ItemStack[4];
        NBTTagList list = nbt.func_150295_c("items" + name + index, 10);
        for (int j = 0; j < list.func_74745_c(); ++j) {
            NBTTagCompound nbt1 = list.func_150305_b(j);
            byte b0 = nbt1.func_74771_c("slot" + index);
            if (b0 < 0 || b0 >= slots.length) continue;
            slots[b0] = ItemStack.func_77949_a((NBTTagCompound)nbt1);
        }
        int capacity = nbt.func_74762_e("items" + name + index);
        List<Offer> offers = this.offers.get(name);
        if (offers == null) {
            offers = new ArrayList<Offer>();
        }
        offers.add(new Offer(slots, capacity));
        this.offers.put(name, offers);
    }

    public void func_76187_b(NBTTagCompound nbt) {
        nbt.func_74768_a("count", this.offers.size());
        this.writeMarkets(nbt);
    }

    public void writeMarkets(NBTTagCompound nbt) {
        int index = 0;
        for (Map.Entry<String, List<Offer>> entry : this.offers.entrySet()) {
            nbt.func_74778_a("market_" + index, entry.getKey());
            nbt.func_74768_a("offercount_" + index, entry.getValue().size());
            this.writeOffers(nbt, entry.getKey(), entry.getValue());
            ++index;
        }
    }

    public void writeMarketFromName(NBTTagCompound nbt, String name) {
        List<Offer> market = this.offers.get(name);
        if (market == null) {
            return;
        }
        nbt.func_74778_a("market", name);
        nbt.func_74768_a("offercount", market.size());
        this.writeOffers(nbt, name, market);
    }

    public void writeOffers(NBTTagCompound nbt, String name, List<Offer> offers) {
        for (int index = 0; index < offers.size(); ++index) {
            NBTTagList list = new NBTTagList();
            Offer offer = offers.get(index);
            ItemStack[] items = offer.offer;
            for (int i = 0; i < items.length; ++i) {
                if (items[i] == null) continue;
                NBTTagCompound nbt1 = new NBTTagCompound();
                nbt1.func_74774_a("slot" + index, (byte)i);
                items[i].func_77955_b(nbt1);
                list.func_74742_a((NBTBase)nbt1);
            }
            nbt.func_74782_a("items" + name + index, (NBTBase)list);
            nbt.func_74768_a("count" + name + index, offer.capacity);
        }
    }

    public static class Offer {
        public ItemStack[] offer;
        public int capacity;

        public Offer(ItemStack[] offer) {
            this.offer = offer;
            this.capacity = 0;
        }

        public Offer(ItemStack[] offer, int capacity) {
            this.offer = offer;
            this.capacity = capacity;
        }
    }
}

