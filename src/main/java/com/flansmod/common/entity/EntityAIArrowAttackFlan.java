/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.IRangedAttackMob
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.util.MathHelper
 */
package com.flansmod.common.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.util.MathHelper;

public class EntityAIArrowAttackFlan
extends EntityAIBase {
    private final EntityLiving entityHost;
    private final IRangedAttackMob rangedAttackEntityHost;
    private EntityLivingBase attackTarget;
    private int rangedAttackTime = -1;
    private double entityMoveSpeed;
    private int targets;
    private int minRangedAttackTime;
    private int maxRangedAttackTime;
    private float maxRange;
    private float maxRangeSquare;
    private static final String __OBFID = "CL_00001609";

    public EntityAIArrowAttackFlan(IRangedAttackMob attackMob, double speedWhileShooting, int BetweenShots, float Floater) {
        this(attackMob, speedWhileShooting, BetweenShots, BetweenShots, Floater);
    }

    public EntityAIArrowAttackFlan(IRangedAttackMob mob, double moveSpeed, int BetweenShots, int BetweenShotsMax, float maxRange) {
        if (!(mob instanceof EntityLivingBase)) {
            throw new IllegalArgumentException("ArrowAttackGoal requires Mob implements RangedAttackMob");
        }
        this.rangedAttackEntityHost = mob;
        this.entityHost = (EntityLiving)mob;
        this.entityMoveSpeed = moveSpeed;
        this.minRangedAttackTime = BetweenShots;
        this.maxRangedAttackTime = BetweenShotsMax;
        this.maxRange = maxRange;
        this.maxRangeSquare = maxRange * maxRange;
        this.func_75248_a(3);
    }

    public boolean func_75250_a() {
        EntityLivingBase entitylivingbase = this.entityHost.func_70638_az();
        if (entitylivingbase == null) {
            return false;
        }
        this.attackTarget = entitylivingbase;
        return true;
    }

    public boolean func_75253_b() {
        return this.func_75250_a() || !this.entityHost.func_70661_as().func_75500_f();
    }

    public void func_75251_c() {
        this.attackTarget = null;
        this.targets = 0;
        this.rangedAttackTime = -1;
    }

    public void func_75246_d() {
        double d0 = this.entityHost.func_70092_e(this.attackTarget.field_70165_t, this.attackTarget.field_70121_D.field_72338_b, this.attackTarget.field_70161_v);
        boolean flag = this.entityHost.func_70635_at().func_75522_a((Entity)this.attackTarget);
        this.targets = flag ? ++this.targets : 0;
        if (d0 <= (double)this.maxRangeSquare && this.targets >= 20) {
            this.entityHost.func_70661_as().func_75499_g();
        } else {
            this.entityHost.func_70661_as().func_75497_a((Entity)this.attackTarget, this.entityMoveSpeed);
        }
        this.entityHost.func_70671_ap().func_75651_a((Entity)this.attackTarget, 30.0f, 30.0f);
        if (--this.rangedAttackTime == 0) {
            float f;
            if (d0 > (double)this.maxRangeSquare || !flag) {
                return;
            }
            float f1 = f = MathHelper.func_76133_a((double)d0) / this.maxRange;
            if (f < 0.1f) {
                f1 = 0.1f;
            }
            if (f1 > 1.0f) {
                f1 = 1.0f;
            }
            this.rangedAttackEntityHost.func_82196_d(this.attackTarget, f1);
            this.rangedAttackTime = MathHelper.func_76141_d((float)(f * (float)(this.maxRangedAttackTime - this.minRangedAttackTime) + (float)this.minRangedAttackTime));
        } else if (this.rangedAttackTime < 0) {
            float f = MathHelper.func_76133_a((double)d0) / this.maxRange;
            this.rangedAttackTime = MathHelper.func_76141_d((float)(f * (float)(this.maxRangedAttackTime - this.minRangedAttackTime) + (float)this.minRangedAttackTime));
        }
    }
}

