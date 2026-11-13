/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.world.World
 */
package com.hfr.entity.missile;

import com.hfr.entity.logic.EntityBlast;
import com.hfr.entity.missile.EntityMissileBaseCruise;
import com.hfr.main.MainRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class EntityMissileCruise1
extends EntityMissileBaseCruise {
    public EntityMissileCruise1(World p_i1582_1_) {
        super(p_i1582_1_);
    }

    public EntityMissileCruise1(World world, float x, float y, float z, int a, int b) {
        super(world, x, y, z, a, b);
    }

    @Override
    public void onImpact() {
        this.field_70170_p.func_72885_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 10.0f, false, false);
        this.field_70170_p.func_72838_d((Entity)EntityBlast.statFac(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, MainRegistry.t1blast, MainRegistry.t1Damage, 0, 0.0f, false));
    }

    @Override
    public void onForceImpact() {
        super.onForceImpact();
        this.field_70170_p.func_72838_d((Entity)EntityBlast.statFac(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, MainRegistry.t1blast, MainRegistry.t1Damage, 0, 0.0f, false));
    }

    @Override
    public int getMissileType() {
        return 0;
    }

    @Override
    public boolean getIsBreaching() {
        return false;
    }
}

