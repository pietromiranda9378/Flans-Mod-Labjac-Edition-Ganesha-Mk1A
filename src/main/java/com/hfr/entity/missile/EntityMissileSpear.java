/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 */
package com.hfr.entity.missile;

import com.hfr.entity.missile.EntityMissileBaseCruise;
import com.hfr.handler.SLBMHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class EntityMissileSpear
extends EntityMissileBaseCruise {
    public int strength;
    public int type;

    public EntityMissileSpear(World p_i1582_1_) {
        super(p_i1582_1_);
    }

    public EntityMissileSpear(World world, float x, float y, float z, int a, int b, int strength, int type) {
        super(world, x, y, z, a, b);
        this.strength = strength;
        this.type = type;
    }

    @Override
    public void onImpact() {
        SLBMHandler.explode(this, this.strength, this.type);
    }

    @Override
    public int getMissileType() {
        return 1;
    }

    @Override
    protected void func_70037_a(NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        this.strength = nbt.func_74762_e("strength");
        this.type = nbt.func_74762_e("type");
    }

    @Override
    protected void func_70014_b(NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74768_a("strength", this.strength);
        nbt.func_74768_a("type", this.type);
    }

    @Override
    public boolean getIsBreaching() {
        return false;
    }
}

