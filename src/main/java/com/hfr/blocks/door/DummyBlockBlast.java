/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.item.Item
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.world.World
 */
package com.hfr.blocks.door;

import com.hfr.blocks.ModBlocks;
import com.hfr.tileentity.machine.TileEntityDummy;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class DummyBlockBlast
extends BlockContainer {
    public static boolean safeBreak = false;

    public DummyBlockBlast(Material p_i45386_1_) {
        super(p_i45386_1_);
    }

    public TileEntity func_149915_a(World p_149915_1_, int p_149915_2_) {
        return new TileEntityDummy();
    }

    public void func_149749_a(World world, int x, int y, int z, Block block, int i) {
        TileEntity te;
        if (!safeBreak && (te = world.func_147438_o(x, y, z)) != null && te instanceof TileEntityDummy) {
            int a = ((TileEntityDummy)te).targetX;
            int b = ((TileEntityDummy)te).targetY;
            int c = ((TileEntityDummy)te).targetZ;
            if (!world.field_72995_K) {
                world.func_147480_a(a, b, c, true);
            }
        }
        world.func_147475_p(x, y, z);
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

    public Item func_149650_a(int p_149650_1_, Random p_149650_2_, int p_149650_3_) {
        return null;
    }

    @SideOnly(value=Side.CLIENT)
    public Item func_149694_d(World world, int x, int y, int z) {
        return Item.func_150898_a((Block)ModBlocks.blast_door);
    }
}

