/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 */
package com.flansmod.client;

import net.minecraft.entity.Entity;

public interface IDynamicLightSource {
    public Entity getAttachmentEntity();

    public int getLightLevel();
}

