/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.tileentity.prop;

import com.hfr.blocks.BlockDummyable;
import com.hfr.blocks.BlockSpeedy;
import com.hfr.blocks.ModBlocks;
import com.hfr.clowder.Clowder;
import com.hfr.clowder.ClowderTerritory;
import com.hfr.handler.MultiblockHandler;
import com.hfr.main.MainRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraftforge.common.util.ForgeDirection;

public class TileEntityProp
extends TileEntity {
    public String warp = "";
    public Clowder owner = null;

    public void func_145845_h() {
        List entities;
        if (this.func_145838_q() == ModBlocks.berlin_wall) {
            boolean rot = this.func_145832_p() == 12 || this.func_145832_p() == 13;
            entities = this.field_145850_b.func_72872_a(Entity.class, AxisAlignedBB.func_72330_a((double)(this.field_145851_c - (rot ? 1 : 0)), (double)(this.field_145848_d + 6), (double)(this.field_145849_e - (rot ? 0 : 1)), (double)(this.field_145851_c + (rot ? 2 : 1)), (double)(this.field_145848_d + 7), (double)(this.field_145849_e + (rot ? 1 : 2))));
            for (Entity entity : entities) {
                entity.func_70110_aj();
                entity.func_70097_a(MainRegistry.wire, 2.5f);
            }
        }
        if (!this.field_145850_b.field_72995_K) {
            if (this.func_145838_q() == ModBlocks.med_tent && this.operational()) {
                int radius = 5;
                entities = this.field_145850_b.func_72872_a(EntityLivingBase.class, AxisAlignedBB.func_72330_a((double)((double)this.field_145851_c + 0.5 - (double)radius), (double)this.field_145848_d, (double)((double)this.field_145849_e + 0.5 - (double)radius), (double)((double)this.field_145851_c + 0.5 + (double)radius), (double)(this.field_145848_d + 3), (double)((double)this.field_145849_e + 0.5 + (double)radius)));
                for (Entity entity : entities) {
                    entity.func_70690_d(new PotionEffect(Potion.field_76428_l.field_76415_H, 100, 2));
                }
            }
            ClowderTerritory.Ownership o = ClowderTerritory.getOwnerFromInts(this.field_145851_c, this.field_145849_e);
            if (!(this.warp.isEmpty() || this.operational() && o != null && o.zone == ClowderTerritory.Zone.FACTION && o.owner.warps.containsKey(this.warp))) {
                if (this.owner != null) {
                    this.owner.warps.remove(this.warp);
                }
                this.warp = "";
                this.func_70296_d();
            }
            if (this.func_145838_q() == ModBlocks.tp_tent || this.func_145838_q() == ModBlocks.med_tent) {
                if (this.operational()) {
                    if (this.owner != o.owner) {
                        if (this.owner != null) {
                            this.owner.warps.remove(this.warp);
                            this.warp = "";
                        }
                        if (o != null && o.zone == ClowderTerritory.Zone.FACTION) {
                            if (this.owner != null) {
                                this.owner.addPrestigeGen(-0.1f, this.field_145850_b);
                            }
                            this.owner = o.owner;
                            this.owner.addPrestigeGen(0.1f, this.field_145850_b);
                        } else {
                            if (this.owner != null) {
                                this.owner.addPrestigeGen(-0.1f, this.field_145850_b);
                            }
                            this.owner = null;
                        }
                        this.func_70296_d();
                    }
                } else if (this.owner != null) {
                    this.owner.addPrestigeGen(-0.1f, this.field_145850_b);
                    this.owner = null;
                    this.func_70296_d();
                }
            }
        }
    }

    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntity.INFINITE_EXTENT_AABB;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }

    public boolean operational() {
        BlockDummyable dummy = (BlockDummyable)this.func_145838_q();
        int[] dim = MultiblockHandler.rotate(dummy.getDimensions(), ForgeDirection.getOrientation((int)(this.func_145832_p() - 10)));
        int n = dim[2];
        int s = dim[3];
        int w = dim[4];
        int e = dim[5];
        for (int i = -w; i <= e; ++i) {
            for (int j = -n; j <= s; ++j) {
                if ((this.field_145850_b.func_147439_a(this.field_145851_c + i, this.field_145848_d + 4, this.field_145849_e + j).func_149688_o() == Material.field_151579_a || i == 0 && j == 0) && this.field_145850_b.func_72937_j(this.field_145851_c + i, this.field_145848_d + 4, this.field_145849_e + j)) continue;
                return false;
            }
        }
        for (int x = -w; x <= e; ++x) {
            for (int z = -n; z <= s; ++z) {
                if (this.field_145850_b.func_147439_a(this.field_145851_c + x, this.field_145848_d - 1, this.field_145849_e + z) instanceof BlockSpeedy) continue;
                return false;
            }
        }
        return true;
    }

    public void func_145839_a(NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.owner = Clowder.getClowderFromName(nbt.func_74779_i("owner"));
        this.warp = nbt.func_74779_i("warp");
    }

    public void func_145841_b(NBTTagCompound nbt) {
        super.func_145841_b(nbt);
        if (this.owner != null) {
            nbt.func_74778_a("owner", this.owner.name);
        }
        if (!this.warp.isEmpty()) {
            nbt.func_74778_a("warp", this.warp);
        }
    }
}

