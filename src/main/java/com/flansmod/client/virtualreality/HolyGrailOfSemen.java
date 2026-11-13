/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.entity.Entity
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 */
package com.flansmod.client.virtualreality;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class HolyGrailOfSemen
extends Entity {
    public HolyGrailOfSemen(World worldIn) {
        super(worldIn);
        this.func_70105_a(1.0f, 1.86f);
        this.field_70158_ak = true;
    }

    public void func_70071_h_() {
        EntityClientPlayerMP p = Minecraft.func_71410_x().field_71439_g;
        if (p == null || !p.func_70089_S()) {
            this.func_70106_y();
            return;
        }
        this.field_70165_t = p.field_70165_t;
        this.field_70163_u = p.field_70163_u;
        this.field_70161_v = p.field_70161_v;
        super.func_70071_h_();
    }

    protected void func_70088_a() {
    }

    protected void func_70037_a(NBTTagCompound p_70037_1_) {
    }

    protected void func_70014_b(NBTTagCompound p_70014_1_) {
    }
}

