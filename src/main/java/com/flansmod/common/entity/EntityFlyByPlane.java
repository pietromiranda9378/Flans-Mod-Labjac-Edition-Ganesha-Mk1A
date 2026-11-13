/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.BiomeGenBase
 */
package com.flansmod.common.entity;

import com.flansmod.common.driveables.DriveableData;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.PlaneType;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class EntityFlyByPlane
extends EntityPlane {
    public EntityFlyByPlane(World world) {
        super(world);
    }

    public EntityFlyByPlane(World world, double x, double y, double z, PlaneType type, DriveableData data) {
        super(world, x, y, z, type, data);
    }

    public EntityFlyByPlane(World world, double x, double y, double z, float yaw, float pitch, float roll, PlaneType type, DriveableData data) {
        super(world, x, y, z, yaw, pitch, roll, type, data);
    }

    @Override
    public void func_70071_h_() {
        this.throttle = this.getFlyByThrottle();
        if (this.driveableData != null) {
            this.driveableData.fuelInTank = 1000.0f;
        }
        this.varGear = false;
        super.func_70071_h_();
    }

    protected float getFlyByThrottle() {
        return 1.0f;
    }

    private float getBiomeHeight(BiomeGenBase biome) {
        if (biome == BiomeGenBase.field_76769_d) {
            return 80.0f;
        }
        if (biome == BiomeGenBase.field_150575_M || biome == BiomeGenBase.field_76776_l) {
            return 80.0f;
        }
        if (biome == BiomeGenBase.field_76780_h) {
            return 120.0f;
        }
        return 128.0f;
    }

    @Override
    public boolean hasFuel() {
        return true;
    }

    @Override
    public boolean hasEnoughFuel() {
        return true;
    }
}

