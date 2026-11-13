/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.world.World
 */
package com.hfr.entity.missile;

import com.hfr.entity.logic.EntityEMP;
import com.hfr.entity.missile.EntityMissileBaseSimple;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class EntityMissileEMPStrong
extends EntityMissileBaseSimple {
    public EntityMissileEMPStrong(World p_i1582_1_) {
        super(p_i1582_1_);
    }

    public EntityMissileEMPStrong(World world, float x, float y, float z, int a, int b) {
        super(world, x, y, z, a, b);
    }

    @Override
    public void onImpact() {
        this.field_70170_p.func_72885_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 5.0f, false, false);
        EntityEMP emp = new EntityEMP(this.field_70170_p);
        emp.field_70165_t = this.field_70165_t;
        emp.field_70163_u = this.field_70163_u;
        emp.field_70161_v = this.field_70161_v;
        this.field_70170_p.func_72838_d((Entity)emp);
    }

    @Override
    public void onForceImpact() {
        super.onForceImpact();
        this.onImpact();
    }

    @Override
    public int getMissileType() {
        return 1;
    }

    @Override
    public boolean getIsBreaching() {
        return false;
    }
}

