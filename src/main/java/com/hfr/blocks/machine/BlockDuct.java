/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package com.hfr.blocks.machine;

import com.hfr.tileentity.machine.TileEntityDuct;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockDuct
extends BlockContainer {
    public BlockDuct(Material p_i45386_1_) {
        super(p_i45386_1_);
        float p = 0.0625f;
        this.func_149676_a(11.0f * p / 2.0f, 11.0f * p / 2.0f, 11.0f * p / 2.0f, 1.0f - 11.0f * p / 2.0f, 1.0f - 11.0f * p / 2.0f, 1.0f - 11.0f * p / 2.0f);
        this.field_149783_u = true;
    }

    public AxisAlignedBB func_149668_a(World world, int x, int y, int z) {
        TileEntityDuct cable;
        if (world.func_147438_o(x, y, z) instanceof TileEntityDuct && (cable = (TileEntityDuct)world.func_147438_o(x, y, z)) != null) {
            float p = 0.0625f;
            float minX = 11.0f * p / 2.0f - (cable.connections[5] != null ? 11.0f * p / 2.0f : 0.0f);
            float minY = 11.0f * p / 2.0f - (cable.connections[1] != null ? 11.0f * p / 2.0f : 0.0f);
            float minZ = 11.0f * p / 2.0f - (cable.connections[2] != null ? 11.0f * p / 2.0f : 0.0f);
            float maxX = 1.0f - 11.0f * p / 2.0f + (cable.connections[3] != null ? 11.0f * p / 2.0f : 0.0f);
            float maxY = 1.0f - 11.0f * p / 2.0f + (cable.connections[0] != null ? 11.0f * p / 2.0f : 0.0f);
            float maxZ = 1.0f - 11.0f * p / 2.0f + (cable.connections[4] != null ? 11.0f * p / 2.0f : 0.0f);
            this.func_149676_a(minX, minY, minZ, maxX, maxY, maxZ);
        }
        return AxisAlignedBB.func_72330_a((double)((double)x + this.field_149759_B), (double)((double)y + this.field_149760_C), (double)((double)z + this.field_149754_D), (double)((double)x + this.field_149755_E), (double)((double)y + this.field_149756_F), (double)((double)z + this.field_149757_G));
    }

    public void func_149719_a(IBlockAccess world, int x, int y, int z) {
        TileEntityDuct cable;
        if (world.func_147438_o(x, y, z) instanceof TileEntityDuct && (cable = (TileEntityDuct)world.func_147438_o(x, y, z)) != null) {
            float p = 0.0625f;
            float minX = 11.0f * p / 2.0f - (cable.connections[5] != null ? 11.0f * p / 2.0f : 0.0f);
            float minY = 11.0f * p / 2.0f - (cable.connections[1] != null ? 11.0f * p / 2.0f : 0.0f);
            float minZ = 11.0f * p / 2.0f - (cable.connections[2] != null ? 11.0f * p / 2.0f : 0.0f);
            float maxX = 1.0f - 11.0f * p / 2.0f + (cable.connections[3] != null ? 11.0f * p / 2.0f : 0.0f);
            float maxY = 1.0f - 11.0f * p / 2.0f + (cable.connections[0] != null ? 11.0f * p / 2.0f : 0.0f);
            float maxZ = 1.0f - 11.0f * p / 2.0f + (cable.connections[4] != null ? 11.0f * p / 2.0f : 0.0f);
            this.func_149676_a(minX, minY, minZ, maxX, maxY, maxZ);
        }
    }

    public TileEntity func_149915_a(World p_149915_1_, int p_149915_2_) {
        return new TileEntityDuct();
    }

    public int func_149645_b() {
        return -1;
    }

    public boolean func_149662_c() {
        return false;
    }

    public boolean func_149686_d() {
        return false;
    }
}

