/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.item.Item
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.world.World
 */
package com.hfr.blocks.door;

import com.hfr.tileentity.machine.TileEntityHatch;
import java.util.Random;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class BlockHatch
extends BlockContainer {
    public BlockHatch(Material p_i45386_1_) {
        super(p_i45386_1_);
    }

    public TileEntity func_149915_a(World p_149915_1_, int p_149915_2_) {
        return null;
    }

    public Item func_149650_a(int i, Random r, int j) {
        return null;
    }

    public void setControllerPos(World world, int x, int y, int z, int cX, int cY, int cZ) {
        TileEntity te = world.func_147438_o(x, y, z);
        if (te != null && te instanceof TileEntityHatch) {
            ((TileEntityHatch)te).setControllerPos(cX, cY, cZ);
        }
    }
}

