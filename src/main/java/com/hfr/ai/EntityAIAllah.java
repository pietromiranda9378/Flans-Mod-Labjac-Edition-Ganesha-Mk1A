/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.monster.EntityCreeper
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.MovingObjectPosition$MovingObjectType
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.hfr.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityAIAllah
extends EntityAIBase {
    EntityLivingBase target;
    EntityCreeper entityDigger;

    public EntityAIAllah(EntityCreeper entity) {
        this.entityDigger = entity;
    }

    public boolean func_75250_a() {
        Vec3 vec31;
        Vec3 vec3;
        MovingObjectPosition mop;
        this.target = this.entityDigger.func_70638_az();
        if (this.entityDigger.field_70173_aa % 10 == 0 && this.target != null && this.entityDigger.func_70661_as().func_75500_f() && (double)this.entityDigger.func_70032_d((Entity)this.target) > 1.0 && (this.target.field_70122_E || !this.entityDigger.func_70685_l((Entity)this.target)) && (mop = EntityAIAllah.RayCastBlocks(this.entityDigger.field_70170_p, vec3 = Vec3.func_72443_a((double)this.entityDigger.field_70165_t, (double)(this.entityDigger.field_70163_u + (double)this.entityDigger.func_70047_e()), (double)this.entityDigger.field_70161_v), vec31 = Vec3.func_72443_a((double)this.target.field_70165_t, (double)(this.target.field_70163_u + (double)this.target.func_70047_e()), (double)this.target.field_70161_v), false)) != null) {
            Vec3 vec32 = Vec3.func_72443_a((double)(mop.field_72307_f.field_72450_a - this.entityDigger.field_70165_t), (double)(mop.field_72307_f.field_72448_b - (this.entityDigger.field_70163_u + (double)this.entityDigger.func_70047_e())), (double)(mop.field_72307_f.field_72449_c - this.entityDigger.field_70161_v));
            return mop != null && mop.field_72313_a == MovingObjectPosition.MovingObjectType.BLOCK && vec32.func_72433_c() <= 3.0;
        }
        return false;
    }

    public boolean func_75253_b() {
        return this.target != null && this.entityDigger != null && this.target.func_70089_S() && this.entityDigger.func_70089_S() && this.entityDigger.func_70661_as().func_75500_f() && (double)this.entityDigger.func_70032_d((Entity)this.target) > 1.0 && (this.target.field_70122_E || !this.entityDigger.func_70685_l((Entity)this.target));
    }

    public void func_75246_d() {
        this.entityDigger.func_146079_cb();
    }

    public void func_75251_c() {
    }

    public static MovingObjectPosition RayCastBlocks(World world, Vec3 vector1, Vec3 vector2, boolean liquids) {
        return world.func_147447_a(vector1, vector2, liquids, !liquids, false);
    }
}

