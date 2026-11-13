/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 */
package com.hfr.tileentity.machine;

import com.hfr.blocks.ModBlocks;
import com.hfr.blocks.door.BlockSeal;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class TileEntityHatch
extends TileEntity {
    public int x;
    public int y;
    public int z;

    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            Block b = this.field_145850_b.func_147439_a(this.x, this.y, this.z);
            if (b != ModBlocks.seal_controller) {
                this.field_145850_b.func_147449_b(this.field_145851_c, this.field_145848_d, this.field_145849_e, Blocks.field_150350_a);
            } else if (BlockSeal.getFrameSize(this.field_145850_b, this.x, this.y, this.z) == 0) {
                this.field_145850_b.func_147449_b(this.field_145851_c, this.field_145848_d, this.field_145849_e, Blocks.field_150350_a);
            }
        }
    }

    public void func_145839_a(NBTTagCompound p_145839_1_) {
        this.x = p_145839_1_.func_74762_e("x1");
        this.y = p_145839_1_.func_74762_e("y1");
        this.z = p_145839_1_.func_74762_e("z1");
    }

    public void func_145841_b(NBTTagCompound p_145841_1_) {
        p_145841_1_.func_74768_a("x1", this.x);
        p_145841_1_.func_74768_a("y1", this.y);
        p_145841_1_.func_74768_a("z1", this.z);
    }

    public void setControllerPos(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
}

