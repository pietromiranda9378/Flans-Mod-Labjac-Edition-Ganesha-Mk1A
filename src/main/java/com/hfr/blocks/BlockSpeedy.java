/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.world.World
 */
package com.hfr.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class BlockSpeedy
extends Block {
    double speed = 0.0;

    protected BlockSpeedy(Material p_i45394_1_, double speed) {
        super(p_i45394_1_);
        this.speed = speed;
    }

    public void func_149724_b(World world, int x, int y, int z, Entity e) {
        if (e instanceof EntityPlayer) {
            double tan = Math.atan2(e.field_70159_w, e.field_70179_y);
            e.field_70159_w += Math.sin(tan) * this.speed;
            e.field_70179_y += Math.cos(tan) * this.speed;
        }
    }
}

