/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 */
package com.hfr.tileentity.machine;

import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;

public class TileEntityTeleporter
extends TileEntity {
    public int tX = -1;
    public int tY = -1;
    public int tZ = -1;

    public void func_145845_h() {
        block3: {
            block2: {
                if (this.field_145850_b.field_72995_K) break block2;
                if (this.tY <= -1) break block3;
                List players = this.field_145850_b.func_72872_a(EntityPlayerMP.class, AxisAlignedBB.func_72330_a((double)((float)this.field_145851_c + 0.25f), (double)(this.field_145848_d + 1), (double)((float)this.field_145849_e + 0.25f), (double)((float)this.field_145851_c + 0.75f), (double)(this.field_145848_d + 2), (double)((float)this.field_145849_e + 0.75f)));
                for (EntityPlayerMP player : players) {
                    this.field_145850_b.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "mob.endermen.portal", 1.0f, 1.0f);
                    player.func_70078_a(null);
                    player.field_71135_a.func_147364_a((double)this.tX + 0.5, (double)(this.tY + 1), (double)this.tZ + 0.5, player.field_70177_z, player.field_70125_A);
                    this.field_145850_b.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "mob.endermen.portal", 1.0f, 1.0f);
                }
                break block3;
            }
            for (int i = 0; i < 3; ++i) {
                double x = (double)this.field_145851_c + 0.5 + this.field_145850_b.field_73012_v.nextGaussian() * 0.25;
                double y = (double)(this.field_145848_d + 1) + this.field_145850_b.field_73012_v.nextDouble() * 2.0;
                double z = (double)this.field_145849_e + 0.5 + this.field_145850_b.field_73012_v.nextGaussian() * 0.25;
                this.field_145850_b.func_72869_a("reddust", x, y, z, (double)0.4f, (double)0.8f, 1.0);
            }
        }
    }

    public void func_145839_a(NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.tX = nbt.func_74762_e("tX");
        this.tY = nbt.func_74762_e("tY");
        this.tZ = nbt.func_74762_e("tZ");
    }

    public void func_145841_b(NBTTagCompound nbt) {
        super.func_145841_b(nbt);
        nbt.func_74768_a("tX", this.tX);
        nbt.func_74768_a("tY", this.tY);
        nbt.func_74768_a("tZ", this.tZ);
    }
}

