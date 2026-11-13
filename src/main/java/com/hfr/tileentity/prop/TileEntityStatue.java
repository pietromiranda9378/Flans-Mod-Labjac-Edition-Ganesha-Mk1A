/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.tileentity.prop;

import com.hfr.blocks.BlockDummyable;
import com.hfr.blocks.BlockSpeedy;
import com.hfr.clowder.Clowder;
import com.hfr.clowder.ClowderTerritory;
import com.hfr.handler.MultiblockHandler;
import com.hfr.tileentity.machine.TileEntityMachineBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraftforge.common.util.ForgeDirection;

public class TileEntityStatue
extends TileEntityMachineBase {
    public Clowder owner = null;

    public TileEntityStatue() {
        super(0);
    }

    @Override
    public String getName() {
        return "statue";
    }

    @Override
    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.operational()) {
                ClowderTerritory.Ownership o = ClowderTerritory.getOwnerFromInts(this.field_145851_c, this.field_145849_e);
                if (this.owner != o.owner) {
                    if (o != null && o.zone == ClowderTerritory.Zone.FACTION) {
                        if (this.owner != null) {
                            this.owner.addPrestigeGen(-0.5f, this.field_145850_b);
                        }
                        this.owner = o.owner;
                        this.owner.addPrestigeGen(0.5f, this.field_145850_b);
                    } else {
                        if (this.owner != null) {
                            this.owner.addPrestigeGen(-0.5f, this.field_145850_b);
                        }
                        this.owner = null;
                    }
                    this.func_70296_d();
                }
            } else if (this.owner != null) {
                this.owner.addPrestigeGen(-0.5f, this.field_145850_b);
                this.owner = null;
                this.func_70296_d();
            }
        }
    }

    public boolean operational() {
        Block b = this.func_145838_q();
        if (!(b instanceof BlockDummyable)) {
            return false;
        }
        BlockDummyable dummy = (BlockDummyable)b;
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

    @Override
    public void func_145839_a(NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.owner = Clowder.getClowderFromName(nbt.func_74779_i("owner"));
    }

    @Override
    public void func_145841_b(NBTTagCompound nbt) {
        super.func_145841_b(nbt);
        if (this.owner != null) {
            nbt.func_74778_a("owner", this.owner.name);
        }
    }

    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntity.INFINITE_EXTENT_AABB;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
}

