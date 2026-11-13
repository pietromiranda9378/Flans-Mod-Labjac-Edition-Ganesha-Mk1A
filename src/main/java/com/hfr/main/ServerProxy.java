/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 */
package com.hfr.main;

import com.hfr.rvi.RVICommon;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class ServerProxy {
    public static final int SFX_RAILGUN = 0;
    public static final int SFX_BORDER = 1;

    public void registerRenderInfo() {
    }

    public void registerTileEntitySpecialRenderer() {
    }

    public void howDoIUseTheZOMG(World world, double posX, double posY, double posZ, int type) {
    }

    public void addBlip(float x, float y, float z, float posX, float posZ, int type, float distance) {
    }

    public void addRVIs(List<RVICommon.Indicator> indicators) {
    }

    public void addRVIDeath(RVICommon.DeathTransition transition) {
    }

    public void clearBlips(boolean sufficient, boolean enabled, int offset, int range) {
    }

    public boolean isPressed(int id) {
        return false;
    }

    public void spawnSFX(World world, double posX, double posY, double posZ, int type, Object payload) {
    }

    public void spawnEFX(double posX, double posY, double posZ, float pow) {
    }

    public void updateFlag(ResourceLocation flag, ResourceLocation overlay, int color, String name, String title, Boolean holyland) {
    }

    public void openURL(String url) {
    }

    public void effectNT(NBTTagCompound nbt) {
    }
}

