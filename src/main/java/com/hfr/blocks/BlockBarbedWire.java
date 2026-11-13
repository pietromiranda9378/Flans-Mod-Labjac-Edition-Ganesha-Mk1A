/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.World
 */
package com.hfr.blocks;

import com.hfr.main.MainRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class BlockBarbedWire
extends Block {
    public BlockBarbedWire(Material mat) {
        super(mat);
    }

    public void func_149670_a(World world, int x, int y, int z, Entity ent) {
        if (!world.field_72995_K) {
            if (ent.getClass().getCanonicalName().equals("com.flansmod.common.driveables.EntityWheel")) {
                world.func_147480_a(x, y, z, false);
                return;
            }
            if (ent.getClass().getCanonicalName().equals("com.flansmod.common.driveables.EntityVehicle")) {
                world.func_147480_a(x, y, z, false);
                return;
            }
            if (ent.getClass().getCanonicalName().equals("com.flansmod.common.driveables.EntitySeat")) {
                world.func_147480_a(x, y, z, false);
                return;
            }
        }
        ent.func_70110_aj();
        ent.func_70097_a(MainRegistry.wire, 2.0f);
    }

    public boolean func_149662_c() {
        return false;
    }

    public AxisAlignedBB func_149668_a(World world, int x, int y, int z) {
        return null;
    }

    public int func_149645_b() {
        return 10005;
    }

    public boolean func_149686_d() {
        return false;
    }

    public void func_149689_a(World world, int x, int y, int z, EntityLivingBase player, ItemStack itemStack) {
        int i = MathHelper.func_76128_c((double)((double)(player.field_70177_z * 4.0f / 360.0f) + 0.5)) & 3;
        if (i == 0) {
            world.func_72921_c(x, y, z, 5, 2);
        }
        if (i == 1) {
            world.func_72921_c(x, y, z, 3, 2);
        }
        if (i == 2) {
            world.func_72921_c(x, y, z, 4, 2);
        }
        if (i == 3) {
            world.func_72921_c(x, y, z, 2, 2);
        }
    }
}

