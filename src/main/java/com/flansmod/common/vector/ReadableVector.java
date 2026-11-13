/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.vector;

import com.flansmod.common.vector.Vector;
import java.nio.FloatBuffer;

public interface ReadableVector {
    public float length();

    public float lengthSquared();

    public Vector store(FloatBuffer var1);
}

