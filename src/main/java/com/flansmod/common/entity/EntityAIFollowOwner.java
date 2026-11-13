/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.pathfinding.PathNavigate
 */
package com.flansmod.common.entity;

import com.flansmod.common.entity.EntityFlansBot;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.pathfinding.PathNavigate;

public class EntityAIFollowOwner
extends EntityAIBase {
    private final EntityFlansBot bot;
    private final double speed;
    private final float maxDist;
    private final float minDist;
    private final PathNavigate navigator;
    private EntityLivingBase owner;
    private int pathUpdateTimer;
    private boolean oldAvoidsWater;

    public EntityAIFollowOwner(EntityFlansBot bot, double speed, float minDist, float maxDist) {
        this.bot = bot;
        this.speed = speed;
        this.minDist = minDist;
        this.maxDist = maxDist;
        this.navigator = bot.func_70661_as();
        this.func_75248_a(3);
    }

    public boolean func_75250_a() {
        if (!this.bot.isFollowingOwner) {
            return false;
        }
        if (this.bot.ownerName == null) {
            return false;
        }
        this.owner = this.bot.field_70170_p.func_72924_a(this.bot.ownerName);
        if (this.owner == null) {
            return false;
        }
        return this.bot.func_70068_e((Entity)this.owner) > (double)(this.minDist * this.minDist);
    }

    public boolean func_75253_b() {
        return this.owner != null && this.bot.isFollowingOwner && !this.navigator.func_75500_f() && this.bot.func_70068_e((Entity)this.owner) > (double)(this.maxDist * this.maxDist);
    }

    public void func_75249_e() {
        this.pathUpdateTimer = 0;
        this.oldAvoidsWater = this.navigator.func_75486_a();
        this.navigator.func_75491_a(false);
        this.navigator.func_75497_a((Entity)this.owner, this.speed);
    }

    public void func_75246_d() {
        if (this.owner == null) {
            return;
        }
        this.bot.func_70671_ap().func_75651_a((Entity)this.owner, 10.0f, (float)this.bot.func_70646_bf());
        if (--this.pathUpdateTimer <= 0) {
            this.pathUpdateTimer = 10;
            this.navigator.func_75497_a((Entity)this.owner, this.speed);
        }
    }

    public void func_75251_c() {
        this.owner = null;
        this.navigator.func_75499_g();
        this.navigator.func_75491_a(this.oldAvoidsWater);
    }
}

