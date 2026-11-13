/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.world.World
 */
package com.flansmod.common.driveables;

import com.flansmod.common.driveables.DriveableData;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.PlaneType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class EntityRemoteDronePlane
extends EntityPlane {
    public EntityRemoteDronePlane(World world) {
        super(world);
        this.field_98038_p = true;
    }

    public EntityRemoteDronePlane(World world, double x, double y, double z, PlaneType type, DriveableData data) {
        super(world, x, y, z, type, data);
        this.field_98038_p = true;
    }

    public EntityRemoteDronePlane(World world, double x, double y, double z, float yaw, float pitch, float roll, PlaneType type, DriveableData data) {
        super(world, x, y, z, yaw, pitch, roll, type, data);
        this.field_98038_p = true;
    }

    public EntityRemoteDronePlane(World world, double x, double y, double z, EntityPlayer placer, PlaneType type, DriveableData data) {
        super(world, x, y, z, placer, type, data);
        this.field_98038_p = true;
    }

    public EntityRemoteDronePlane(World world, double x, double y, double z, EntityPlayer placer, PlaneType type, DriveableData data, Boolean landPlaced) {
        super(world, x, y, z, placer, type, data, landPlaced);
        this.field_98038_p = true;
    }

    @Override
    public boolean func_70112_a(double distanceSquared) {
        return distanceSquared < 1.0E12;
    }
}

