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
import com.hfr.blocks.ModBlocks;
import com.hfr.clowder.ClowderTerritory;
import com.hfr.handler.MultiblockHandler;
import com.hfr.tileentity.prop.TileEntityProp;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class PropTent
extends BlockDummyable {
    public PropTent(Material mat) {
        super(mat);
    }

    public TileEntity func_149915_a(World world, int meta) {
        if (meta >= ForgeDirection.UNKNOWN.ordinal()) {
            return new TileEntityProp();
        }
        return null;
    }

    @Override
    public int[] getDimensions() {
        return MultiblockHandler.tent;
    }

    @Override
    public int getOffset() {
        return 2;
    }

    @Override
    public void func_149749_a(World world, int x, int y, int z, Block b, int i) {
        ClowderTerritory.Ownership owner;
        if (i >= ForgeDirection.UNKNOWN.ordinal() && (owner = ClowderTerritory.getOwnerFromInts(x, z)) != null && owner.zone == ClowderTerritory.Zone.FACTION) {
            TileEntityProp tent = (TileEntityProp)world.func_147438_o(x, y, z);
            if (this == ModBlocks.tp_tent && tent != null) {
                owner.owner.warps.remove(tent.warp);
                owner.owner.save(world);
            }
            if (tent.operational()) {
                owner.owner.addPrestigeGen(-0.1f, world);
            }
        }
        super.func_149749_a(world, x, y, z, b, i);
    }
}

