/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.MovingObjectPosition$MovingObjectType
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.hfr.ai;

import com.hfr.main.MainRegistry;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityAIBreaking
extends EntityAIBase {
    EntityLivingBase target;
    int[] markedLoc;
    EntityLiving entityDigger;
    int digTick = 0;
    int scanTick = 0;

    public EntityAIBreaking(EntityLiving entity) {
        this.entityDigger = entity;
    }

    public boolean func_75250_a() {
        this.target = this.entityDigger.func_70638_az();
        if (this.target != null && this.entityDigger.func_70661_as().func_75500_f() && (double)this.entityDigger.func_70032_d((Entity)this.target) > 1.0 && (this.target.field_70122_E || !this.entityDigger.func_70685_l((Entity)this.target))) {
            MovingObjectPosition mop = this.GetNextObstical((EntityLivingBase)this.entityDigger, 2.0);
            if (mop == null || mop.field_72313_a != MovingObjectPosition.MovingObjectType.BLOCK) {
                return false;
            }
            Block block = this.entityDigger.field_70170_p.func_147439_a(mop.field_72311_b, mop.field_72312_c, mop.field_72309_d);
            if (MainRegistry.GriefEntry.getEntry(block) != -1) {
                this.markedLoc = new int[]{mop.field_72311_b, mop.field_72312_c, mop.field_72309_d};
                return true;
            }
        }
        return false;
    }

    public boolean func_75253_b() {
        if (this.markedLoc != null) {
            Vec3 vector = Vec3.func_72443_a((double)((double)this.markedLoc[0] - this.entityDigger.field_70165_t), (double)((double)this.markedLoc[1] - (this.entityDigger.field_70163_u + (double)this.entityDigger.func_70047_e())), (double)((double)this.markedLoc[2] - this.entityDigger.field_70161_v));
            return this.entityDigger != null && this.entityDigger.func_70089_S() && vector.func_72433_c() <= 4.0;
        }
        return false;
    }

    public void func_75246_d() {
        MovingObjectPosition mop = null;
        if (this.entityDigger.field_70173_aa % 10 == 0) {
            mop = this.GetNextObstical((EntityLivingBase)this.entityDigger, 2.0);
        }
        if (mop != null && mop.field_72313_a == MovingObjectPosition.MovingObjectType.BLOCK) {
            this.markedLoc = new int[]{mop.field_72311_b, mop.field_72312_c, mop.field_72309_d};
        }
        if (this.markedLoc == null || this.markedLoc.length != 3 || this.entityDigger.field_70170_p.func_147439_a(this.markedLoc[0], this.markedLoc[1], this.markedLoc[2]) == Blocks.field_150350_a) {
            this.digTick = 0;
            return;
        }
        Block block = this.entityDigger.field_70170_p.func_147439_a(this.markedLoc[0], this.markedLoc[1], this.markedLoc[2]);
        ++this.digTick;
        int health = MainRegistry.GriefEntry.getEntry(block);
        if (health <= 0) {
            this.markedLoc = null;
            return;
        }
        float str = (float)this.digTick * 0.05f / (float)health;
        if (str >= 1.0f) {
            this.digTick = 0;
            ItemStack item = this.entityDigger.func_71124_b(0);
            boolean canHarvest = false;
            this.entityDigger.field_70170_p.func_147480_a(this.markedLoc[0], this.markedLoc[1], this.markedLoc[2], canHarvest);
            this.markedLoc = null;
            if (this.target != null) {
                this.entityDigger.func_70661_as().func_75484_a(this.entityDigger.func_70661_as().func_75494_a((Entity)this.target), 1.0);
            }
        } else if (this.digTick % 5 == 0) {
            this.entityDigger.field_70170_p.func_72956_a((Entity)this.entityDigger, block.field_149762_H.func_150498_e(), block.field_149762_H.func_150497_c() + 1.0f, block.field_149762_H.func_150494_d());
            this.entityDigger.func_71038_i();
            this.entityDigger.field_70170_p.func_147443_d(this.entityDigger.func_145782_y(), this.markedLoc[0], this.markedLoc[1], this.markedLoc[2], (int)(str * 10.0f));
        }
    }

    public void func_75251_c() {
        this.markedLoc = null;
        this.digTick = 0;
    }

    public MovingObjectPosition GetNextObstical(EntityLivingBase entityLiving, double dist) {
        float f = 1.0f;
        float f1 = entityLiving.field_70127_C + (entityLiving.field_70125_A - entityLiving.field_70127_C) * f;
        float f2 = entityLiving.field_70126_B + (entityLiving.field_70177_z - entityLiving.field_70126_B) * f;
        int digWidth = MathHelper.func_76143_f((double)entityLiving.field_70130_N);
        int digHeight = MathHelper.func_76143_f((double)entityLiving.field_70131_O);
        int passMax = digWidth * digWidth * digHeight;
        int x = this.scanTick % digWidth - digWidth / 2;
        double rayX = (double)x + entityLiving.field_70165_t;
        int y = this.scanTick / (digWidth * digWidth);
        double rayY = (double)y + entityLiving.field_70163_u;
        int z = this.scanTick % (digWidth * digWidth) / digWidth - digWidth / 2;
        double rayZ = (double)z + entityLiving.field_70161_v;
        MovingObjectPosition mop = EntityAIBreaking.RayCastBlocks(entityLiving.field_70170_p, rayX, rayY, rayZ, f2, f1, dist, false);
        if (mop != null && mop.field_72313_a == MovingObjectPosition.MovingObjectType.BLOCK) {
            Block block = entityLiving.field_70170_p.func_147439_a(mop.field_72311_b, mop.field_72312_c, mop.field_72309_d);
            if (MainRegistry.GriefEntry.getEntry(block) > 0) {
                this.scanTick = 0;
                return mop;
            }
            this.scanTick = (this.scanTick + 1) % passMax;
            return null;
        }
        this.scanTick = (this.scanTick + 1) % passMax;
        return null;
    }

    public static MovingObjectPosition RayCastBlocks(World world, double x, double y, double z, float yaw, float pitch, double dist, boolean liquids) {
        Vec3 vec3 = Vec3.func_72443_a((double)x, (double)y, (double)z);
        float f3 = MathHelper.func_76134_b((float)(-yaw * ((float)Math.PI / 180) - (float)Math.PI));
        float f4 = MathHelper.func_76126_a((float)(-yaw * ((float)Math.PI / 180) - (float)Math.PI));
        float f5 = -MathHelper.func_76134_b((float)(-pitch * ((float)Math.PI / 180)));
        float f6 = MathHelper.func_76126_a((float)(-pitch * ((float)Math.PI / 180)));
        float f7 = f4 * f5;
        float f8 = f3 * f5;
        double d3 = dist;
        Vec3 vec31 = vec3.func_72441_c((double)f7 * d3, (double)f6 * d3, (double)f8 * d3);
        return EntityAIBreaking.RayCastBlocks(world, vec3, vec31, liquids);
    }

    public static MovingObjectPosition RayCastBlocks(World world, Vec3 vector1, Vec3 vector2, boolean liquids) {
        return world.func_147447_a(vector1, vector2, liquids, !liquids, false);
    }
}

