/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.projectile.EntityThrowable
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.MovingObjectPosition$MovingObjectType
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.entity.grenade;

import com.hfr.blocks.ModBlocks;
import com.hfr.items.ModItems;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class EntityHook
extends EntityThrowable {
    public EntityHook(World world) {
        super(world);
    }

    public EntityHook(World world, EntityLivingBase thrower) {
        super(world, thrower);
    }

    protected void func_70088_a() {
    }

    protected void func_70184_a(MovingObjectPosition pos) {
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        this.func_70106_y();
        if (pos.field_72313_a == MovingObjectPosition.MovingObjectType.ENTITY) {
            pos.field_72308_g.func_70097_a(DamageSource.field_76377_j, 0.0f);
            this.func_145779_a(ModItems.hook, 1);
        } else if (pos.field_72313_a == MovingObjectPosition.MovingObjectType.ENTITY) {
            this.func_145779_a(ModItems.hook, 1);
        } else {
            ForgeDirection dir = ForgeDirection.getOrientation((int)pos.field_72310_e);
            if (dir == ForgeDirection.UP || dir == ForgeDirection.DOWN || dir == ForgeDirection.UNKNOWN) {
                this.func_145779_a(ModItems.hook, 1);
                return;
            }
            int x = pos.field_72311_b;
            int y = pos.field_72312_c;
            int z = pos.field_72309_d;
            if (this.field_70170_p.func_147439_a(x, y, z) == ModBlocks.rope) {
                this.func_145779_a(ModItems.hook, 1);
                return;
            }
            if (!this.field_70170_p.func_147439_a(x += dir.offsetX, y += dir.offsetY, z += dir.offsetZ).isReplaceable((IBlockAccess)this.field_70170_p, x, y, z)) {
                this.func_145779_a(ModItems.hook, 1);
                return;
            }
            int meta = dir.ordinal();
            for (int i = 0; i < 10 && this.field_70170_p.func_147439_a(x, y - i, z).isReplaceable((IBlockAccess)this.field_70170_p, x, y - 1, z); ++i) {
                this.field_70170_p.func_147465_d(x, y - i, z, ModBlocks.rope, meta, 3);
                this.field_70170_p.func_147464_a(x, y - i, z, ModBlocks.rope, 400);
            }
        }
    }
}

