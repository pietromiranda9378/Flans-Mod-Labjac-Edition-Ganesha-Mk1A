/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.world.World
 */
package com.hfr.entity.missile;

import com.hfr.entity.EntityNukeCloudSmall;
import com.hfr.entity.logic.EntityNuclearBlast;
import com.hfr.entity.missile.EntityMissileBaseSimple;
import com.hfr.main.MainRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class EntityMissileNuclear
extends EntityMissileBaseSimple {
    public EntityMissileNuclear(World p_i1582_1_) {
        super(p_i1582_1_);
    }

    public EntityMissileNuclear(World world, float x, float y, float z, int a, int b) {
        super(world, x, y, z, a, b);
    }

    @Override
    public void onImpact() {
        this.field_70170_p.func_72838_d((Entity)EntityNukeCloudSmall.statFac(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v).scaleMulti(2.5f));
        this.field_70170_p.func_72838_d((Entity)EntityNuclearBlast.statFac(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, MainRegistry.nukeRadius, MainRegistry.nukeStrength, MainRegistry.nukeDist, MainRegistry.nukeKill));
    }

    @Override
    public void onForceImpact() {
        super.onForceImpact();
        this.onImpact();
    }

    @Override
    public int getMissileType() {
        return 2;
    }

    @Override
    public boolean getIsBreaching() {
        return true;
    }
}

