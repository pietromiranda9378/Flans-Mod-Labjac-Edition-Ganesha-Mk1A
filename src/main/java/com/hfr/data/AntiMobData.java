/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldSavedData
 */
package com.hfr.data;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;

public class AntiMobData
extends WorldSavedData {
    public List<int[]> list = new ArrayList<int[]>();

    public AntiMobData(String name) {
        super(name);
    }

    public void func_76184_a(NBTTagCompound nbt) {
        int count = nbt.func_74762_e("count");
        for (int i = 0; i < count; ++i) {
            this.addArea(nbt.func_74762_e(i + "_x1"), nbt.func_74762_e(i + "_z1"), nbt.func_74762_e(i + "_x2"), nbt.func_74762_e(i + "_z2"));
        }
    }

    public void func_76187_b(NBTTagCompound nbt) {
        nbt.func_74768_a("count", this.list.size());
        for (int i = 0; i < this.list.size(); ++i) {
            nbt.func_74768_a(i + "_x1", this.list.get(i)[0]);
            nbt.func_74768_a(i + "_z1", this.list.get(i)[1]);
            nbt.func_74768_a(i + "_x2", this.list.get(i)[2]);
            nbt.func_74768_a(i + "_z2", this.list.get(i)[3]);
        }
    }

    public void addArea(int x1, int z1, int x2, int z2) {
        int xa = x1;
        int xb = x2;
        if (x1 > x2) {
            xa = x2;
            xb = x1;
        }
        int za = z1;
        int zb = z2;
        if (z1 > z2) {
            za = z2;
            zb = z1;
        }
        this.list.add(new int[]{xa, za, xb, zb});
        this.func_76185_a();
    }

    public static AntiMobData getData(World worldObj) {
        AntiMobData data = (AntiMobData)worldObj.perWorldStorage.func_75742_a(AntiMobData.class, "hfr_antimob");
        if (data == null) {
            worldObj.perWorldStorage.func_75745_a("hfr_antimob", (WorldSavedData)new AntiMobData("hfr_antimob"));
            data = (AntiMobData)worldObj.perWorldStorage.func_75742_a(AntiMobData.class, "hfr_antimob");
        }
        return data;
    }
}

