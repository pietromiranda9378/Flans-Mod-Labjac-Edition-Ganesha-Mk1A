/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.Vec3
 */
package com.hfr.ai;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;

public class EntityAI_MLPF
extends EntityAIBase {
    private Class targetClass;
    private EntityLivingBase target;
    private EntityLiving mover;
    private final Sorter theNearestAttackableTargetSorter;
    private int range;
    private int distance;
    private static final int vertical = 10;
    private double speed;

    public EntityAI_MLPF(EntityLiving entity, Class targetClass, int range, double speed, int distance) {
        this.mover = entity;
        this.targetClass = targetClass;
        this.range = range;
        this.speed = speed;
        this.distance = distance;
        this.theNearestAttackableTargetSorter = new Sorter((Entity)entity);
    }

    public boolean func_75250_a() {
        if (this.mover.func_70681_au().nextInt(100) < 5 && this.mover.func_70638_az() == null) {
            this.calculateTarget();
            return this.target != null;
        }
        return false;
    }

    public void func_75249_e() {
        Vec3 vec = Vec3.func_72443_a((double)(this.target.field_70165_t - this.mover.field_70165_t), (double)(this.target.field_70163_u - this.mover.field_70163_u), (double)(this.target.field_70161_v - this.mover.field_70161_v));
        int range = this.distance;
        vec = vec.func_72432_b();
        vec.field_72450_a *= (double)range;
        vec.field_72448_b *= (double)range;
        vec.field_72449_c *= (double)range;
        double x = this.mover.field_70165_t + vec.field_72450_a;
        double y = this.mover.field_70163_u + vec.field_72448_b - 5.0 + (double)this.mover.func_70681_au().nextInt(11);
        double z = this.mover.field_70161_v + vec.field_72449_c;
        boolean success = this.mover.func_70661_as().func_75492_a(x, y, z, this.speed);
    }

    public boolean func_75253_b() {
        return !this.mover.func_70661_as().func_75500_f();
    }

    public void func_75251_c() {
        this.target = null;
    }

    private void calculateTarget() {
        List list = this.mover.field_70170_p.func_72872_a(this.targetClass, AxisAlignedBB.func_72330_a((double)(this.mover.field_70165_t - (double)this.range), (double)(this.mover.field_70163_u - 10.0), (double)(this.mover.field_70161_v - (double)this.range), (double)(this.mover.field_70165_t + (double)this.range), (double)(this.mover.field_70163_u + 10.0), (double)(this.mover.field_70161_v + (double)this.range)));
        Collections.sort(list, this.theNearestAttackableTargetSorter);
        if (!list.isEmpty()) {
            this.target = (EntityLivingBase)list.get(0);
        }
    }

    public static class Sorter
    implements Comparator {
        private final Entity theEntity;

        public Sorter(Entity p_i1662_1_) {
            this.theEntity = p_i1662_1_;
        }

        public int compare(Entity p_compare_1_, Entity p_compare_2_) {
            double d1;
            double d0 = this.theEntity.func_70068_e(p_compare_1_);
            return d0 < (d1 = this.theEntity.func_70068_e(p_compare_2_)) ? -1 : (d0 > d1 ? 1 : 0);
        }

        public int compare(Object p_compare_1_, Object p_compare_2_) {
            return this.compare((Entity)p_compare_1_, (Entity)p_compare_2_);
        }
    }
}

