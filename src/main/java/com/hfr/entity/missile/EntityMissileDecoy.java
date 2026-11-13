/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityTNTPrimed
 *  net.minecraft.world.World
 */
package com.hfr.entity.missile;

import com.hfr.entity.missile.EntityMissileBaseSimple;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.world.World;

public class EntityMissileDecoy
extends EntityMissileBaseSimple {
    public EntityMissileDecoy(World p_i1582_1_) {
        super(p_i1582_1_);
    }

    public EntityMissileDecoy(World world, float x, float y, float z, int a, int b) {
        super(world, x, y, z, a, b);
    }

    @Override
    public void onImpact() {
        EntityTNTPrimed scapegoat = new EntityTNTPrimed(this.field_70170_p);
        this.field_70170_p.func_72885_a((Entity)scapegoat, this.field_70165_t, this.field_70163_u, this.field_70161_v, 10.0f, false, false);
    }

    @Override
    public int getMissileType() {
        return 2;
    }

    @Override
    public boolean getIsBreaching() {
        return false;
    }
}

