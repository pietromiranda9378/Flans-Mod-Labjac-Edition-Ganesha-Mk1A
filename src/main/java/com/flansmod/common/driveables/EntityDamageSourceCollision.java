/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.EntityDamageSource
 */
package com.flansmod.common.driveables;

import com.flansmod.common.driveables.EntityDriveable;
import net.minecraft.entity.Entity;
import net.minecraft.util.EntityDamageSource;

public class EntityDamageSourceCollision
extends EntityDamageSource {
    public EntityDriveable source;

    public EntityDamageSourceCollision(EntityDriveable driveable) {
        super(driveable.getDriveableType().shortName, (Entity)driveable);
        this.source = driveable;
    }
}

