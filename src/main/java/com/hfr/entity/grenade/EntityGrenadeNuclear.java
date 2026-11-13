/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.world.World
 */
package com.hfr.entity.grenade;

import com.hfr.entity.EntityNukeCloudSmall;
import com.hfr.entity.grenade.EntityGrenadeBouncyBase;
import com.hfr.entity.logic.EntityNuclearBlast;
import com.hfr.items.ItemGrenade;
import com.hfr.items.ModItems;
import com.hfr.main.MainRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class EntityGrenadeNuclear
extends EntityGrenadeBouncyBase {
    public EntityGrenadeNuclear(World p_i1773_1_) {
        super(p_i1773_1_);
    }

    public EntityGrenadeNuclear(World p_i1774_1_, EntityLivingBase p_i1774_2_) {
        super(p_i1774_1_, p_i1774_2_);
    }

    public EntityGrenadeNuclear(World p_i1775_1_, double p_i1775_2_, double p_i1775_4_, double p_i1775_6_) {
        super(p_i1775_1_, p_i1775_2_, p_i1775_4_, p_i1775_6_);
    }

    @Override
    public void explode() {
        if (!this.field_70170_p.field_72995_K) {
            this.func_70106_y();
            this.field_70170_p.func_72838_d((Entity)EntityNukeCloudSmall.statFac(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v).scaleMulti(0.75f));
            this.field_70170_p.func_72838_d((Entity)EntityNuclearBlast.statFac(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 35, MainRegistry.nukeStrength, MainRegistry.nukeDist, 70).setSimple(true));
        }
    }

    @Override
    protected int getMaxTimer() {
        return ItemGrenade.getFuseTicks(ModItems.grenade_nuclear);
    }

    @Override
    protected double getBounceMod() {
        return 0.25;
    }
}

