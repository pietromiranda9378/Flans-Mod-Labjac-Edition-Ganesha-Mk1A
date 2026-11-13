/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.driveables;

import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.vector.Vector3f;

public class CollisionBox {
    public float x;
    public float y;
    public float z;
    public float w;
    public float h;
    public float d;
    public int health;
    public int armor;
    public int compArmor;
    public int animal;
    public int crew;
    public EnumDriveablePart part;

    public CollisionBox(int health, int x, int y, int z, int w, int h, int d, int armor, int compArmor, int animal, int crew) {
        this.health = health;
        this.x = (float)x / 16.0f;
        this.y = (float)y / 16.0f;
        this.z = (float)z / 16.0f;
        this.w = (float)w / 16.0f;
        this.h = (float)h / 16.0f;
        this.d = (float)d / 16.0f;
        this.armor = armor;
        this.compArmor = compArmor;
        this.animal = animal;
        this.crew = crew;
    }

    public Vector3f getCentre() {
        return new Vector3f(this.x + this.w / 2.0f, this.y + this.h / 2.0f, this.z + this.d / 2.0f);
    }
}

