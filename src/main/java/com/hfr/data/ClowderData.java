/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldSavedData
 */
package com.hfr.data;

import com.hfr.clowder.Clowder;
import com.hfr.clowder.ClowderTerritory;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;

public class ClowderData
extends WorldSavedData {
    static ClowderData data = null;

    public ClowderData(String name) {
        super(name);
    }

    public void func_76184_a(NBTTagCompound nbt) {
        Clowder.readFromNBT(nbt);
        ClowderTerritory.readFromNBT(nbt);
    }

    public void func_76187_b(NBTTagCompound nbt) {
        Clowder.writeToNBT(nbt);
        ClowderTerritory.writeToNBT(nbt);
    }

    public static ClowderData getData(World worldObj) {
        if (worldObj.field_73011_w.field_76574_g == 0) {
            data = (ClowderData)worldObj.perWorldStorage.func_75742_a(ClowderData.class, "hfr_clowder");
            if (data == null) {
                worldObj.perWorldStorage.func_75745_a("hfr_clowder", (WorldSavedData)new ClowderData("hfr_clowder"));
                data = (ClowderData)worldObj.perWorldStorage.func_75742_a(ClowderData.class, "hfr_clowder");
            }
            return data;
        }
        return null;
    }
}

