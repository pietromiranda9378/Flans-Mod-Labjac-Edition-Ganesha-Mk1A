/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.projectile.EntityFishHook
 *  net.minecraft.item.ItemStack
 *  net.minecraft.world.World
 */
package com.flansmod.common.teams;

import com.flansmod.common.teams.ITeamBase;
import com.flansmod.common.teams.ITeamObject;
import com.flansmod.common.teams.ItemOpStick;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class EntityConnectingLine
extends EntityFishHook {
    public Object connectedTo;

    public EntityConnectingLine(World world) {
        super(world);
    }

    public EntityConnectingLine(World world, EntityPlayer player, ITeamBase base) {
        super(world);
        this.field_146043_c = this;
        this.field_70158_ak = true;
        this.field_146042_b = player;
        this.field_146042_b.field_71104_cf = this;
        this.func_70105_a(0.25f, 0.25f);
        this.func_70107_b(base.getPosX(), base.getPosY(), base.getPosZ());
        this.field_70129_M = 0.0f;
        this.field_70159_w = 0.0;
        this.field_70179_y = 0.0;
        this.field_70181_x = 0.0;
        this.connectedTo = base;
    }

    public EntityConnectingLine(World world, EntityPlayer player, ITeamObject object) {
        super(world);
        this.field_146043_c = this;
        this.field_70158_ak = true;
        this.field_146042_b = player;
        this.field_146042_b.field_71104_cf = this;
        this.func_70105_a(0.25f, 0.25f);
        this.func_70107_b(object.getPosX(), object.getPosY(), object.getPosZ());
        this.field_70129_M = 0.0f;
        this.field_70159_w = 0.0;
        this.field_70179_y = 0.0;
        this.field_70181_x = 0.0;
        this.connectedTo = object;
    }

    public void func_70071_h_() {
        ItemStack currentItemstack = this.field_146042_b.field_71071_by.func_70448_g();
        if (currentItemstack == null || !(currentItemstack.func_77973_b() instanceof ItemOpStick) || currentItemstack.func_77960_j() != 1) {
            this.func_70106_y();
            this.field_146042_b.field_71104_cf = null;
        }
    }
}

