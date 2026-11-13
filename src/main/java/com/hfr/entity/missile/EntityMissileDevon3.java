/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityTNTPrimed
 *  net.minecraft.world.World
 */
package com.hfr.entity.missile;

import com.hfr.entity.EntityNukeCloudSmall;
import com.hfr.entity.logic.EntityBlast;
import com.hfr.entity.missile.EntityMissileBaseCruise;
import com.hfr.main.MainRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.world.World;

public class EntityMissileDevon3
extends EntityMissileBaseCruise {
    public EntityMissileDevon3(World p_i1582_1_) {
        super(p_i1582_1_);
    }

    public EntityMissileDevon3(World world, float x, float y, float z, int a, int b) {
        super(world, x, y, z, a, b);
    }

    @Override
    public void onImpact() {
        EntityTNTPrimed scapegoat = new EntityTNTPrimed(this.field_70170_p);
        for (int i = 0; i < 5; ++i) {
            this.field_70170_p.func_72876_a((Entity)scapegoat, this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0f, true);
        }
        this.field_70170_p.func_72838_d((Entity)EntityNukeCloudSmall.statFac(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v));
        this.field_70170_p.func_72838_d((Entity)EntityBlast.statFac(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, MainRegistry.t3blast, MainRegistry.t3Damage, 15, 20.0f, false));
    }

    @Override
    public void onForceImpact() {
        super.onForceImpact();
        this.field_70170_p.func_72838_d((Entity)EntityBlast.statFac(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, MainRegistry.t3blast, MainRegistry.t3Damage, 0, 0.0f, false));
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

