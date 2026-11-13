/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.blocks.props;

import com.hfr.blocks.BlockDummyable;
import com.hfr.clowder.ClowderTerritory;
import com.hfr.handler.MultiblockHandler;
import com.hfr.tileentity.prop.TileEntityStatue;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class PropStatue
extends BlockDummyable {
    public PropStatue(Material mat) {
        super(mat);
    }

    public TileEntity func_149915_a(World world, int meta) {
        if (meta >= ForgeDirection.UNKNOWN.ordinal()) {
            return new TileEntityStatue();
        }
        return null;
    }

    @Override
    public int[] getDimensions() {
        return MultiblockHandler.statue;
    }

    @Override
    public int getOffset() {
        return 1;
    }

    @Override
    public void func_149749_a(World world, int x, int y, int z, Block b, int i) {
        TileEntityStatue statue;
        ClowderTerritory.Ownership owner;
        if (i >= ForgeDirection.UNKNOWN.ordinal() && (owner = ClowderTerritory.getOwnerFromInts(x, z)) != null && owner.zone == ClowderTerritory.Zone.FACTION && (statue = (TileEntityStatue)world.func_147438_o(x, y, z)).operational()) {
            owner.owner.addPrestigeGen(-0.5f, world);
        }
        super.func_149749_a(world, x, y, z, b, i);
    }
}

