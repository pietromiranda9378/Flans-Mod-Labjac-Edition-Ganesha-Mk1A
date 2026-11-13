/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Vec3
 */
package com.hfr.tmt;

import com.hfr.tmt.PositionTransformVertex;
import net.minecraft.util.Vec3;

public abstract class TransformGroup {
    public abstract double getWeight();

    public abstract Vec3 doTransformation(PositionTransformVertex var1);
}

