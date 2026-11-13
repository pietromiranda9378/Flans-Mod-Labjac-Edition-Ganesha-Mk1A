/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityTNTPrimed
 *  net.minecraft.world.World
 */
package com.hfr.entity.missile;

import com.hfr.entity.logic.EntityBlast;
import com.hfr.entity.missile.EntityMissileBaseSimple;
import com.hfr.main.MainRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.world.World;

public class EntityMissileIncendiaryStrong
extends EntityMissileBaseSimple {
    public EntityMissileIncendiaryStrong(World p_i1582_1_) {
        super(p_i1582_1_);
    }

    public EntityMissileIncendiaryStrong(World world, float x, float y, float z, int a, int b) {
        super(world, x, y, z, a, b);
    }

    @Override
    public void onImpact() {
        EntityTNTPrimed scapegoat = new EntityTNTPrimed(this.field_70170_p);
        this.field_70170_p.func_72885_a((Entity)scapegoat, this.field_70165_t, this.field_70163_u, this.field_70161_v, 25.0f, true, true);
        this.field_70170_p.func_72838_d((Entity)EntityBlast.statFac(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, MainRegistry.t2blast, MainRegistry.t2Damage, 10, 10.0f, true));
    }

    @Override
    public void onForceImpact() {
        super.onForceImpact();
        this.field_70170_p.func_72838_d((Entity)EntityBlast.statFac(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, MainRegistry.t2blast, MainRegistry.t2Damage, 0, 0.0f, false));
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

