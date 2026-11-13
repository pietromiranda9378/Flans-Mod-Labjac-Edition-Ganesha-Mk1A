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

public class ResourceData
extends WorldSavedData {
    public List<int[]> iron = new ArrayList<int[]>();
    public List<int[]> coal = new ArrayList<int[]>();

    public ResourceData(String name) {
        super(name);
    }

    public void func_76184_a(NBTTagCompound nbt) {
        int ironcount = nbt.func_74762_e("ironcount");
        for (int i = 0; i < ironcount; ++i) {
            this.addArea(nbt.func_74762_e(i + "_x1iron"), nbt.func_74762_e(i + "_z1iron"), nbt.func_74762_e(i + "_x2iron"), nbt.func_74762_e(i + "_z2iron"), this.iron);
        }
        int coalcount = nbt.func_74762_e("coalcount");
        for (int i = 0; i < coalcount; ++i) {
            this.addArea(nbt.func_74762_e(i + "_x1coal"), nbt.func_74762_e(i + "_z1coal"), nbt.func_74762_e(i + "_x2coal"), nbt.func_74762_e(i + "_z2coal"), this.coal);
        }
    }

    public void func_76187_b(NBTTagCompound nbt) {
        int i;
        nbt.func_74768_a("ironcount", this.iron.size());
        for (i = 0; i < this.iron.size(); ++i) {
            nbt.func_74768_a(i + "_x1iron", this.iron.get(i)[0]);
            nbt.func_74768_a(i + "_z1iron", this.iron.get(i)[1]);
            nbt.func_74768_a(i + "_x2iron", this.iron.get(i)[2]);
            nbt.func_74768_a(i + "_z2iron", this.iron.get(i)[3]);
        }
        nbt.func_74768_a("coalcount", this.coal.size());
        for (i = 0; i < this.coal.size(); ++i) {
            nbt.func_74768_a(i + "_x1coal", this.coal.get(i)[0]);
            nbt.func_74768_a(i + "_z1coal", this.coal.get(i)[1]);
            nbt.func_74768_a(i + "_x2coal", this.coal.get(i)[2]);
            nbt.func_74768_a(i + "_z2coal", this.coal.get(i)[3]);
        }
    }

    public void addArea(int x1, int z1, int x2, int z2, List<int[]> list) {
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
        list.add(new int[]{xa, za, xb, zb});
        this.func_76185_a();
    }

    public boolean isInArea(int x, int z, List<int[]> list) {
        for (int[] coord : list) {
            if (x < coord[0] || z < coord[1] || x > coord[2] || z > coord[3]) continue;
            return true;
        }
        return false;
    }

    public static ResourceData getData(World worldObj) {
        ResourceData data = (ResourceData)worldObj.perWorldStorage.func_75742_a(ResourceData.class, "hfr_ore");
        if (data == null) {
            worldObj.perWorldStorage.func_75745_a("hfr_ore", (WorldSavedData)new ResourceData("hfr_ore"));
            data = (ResourceData)worldObj.perWorldStorage.func_75742_a(ResourceData.class, "hfr_ore");
        }
        return data;
    }
}

