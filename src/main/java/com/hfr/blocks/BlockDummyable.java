/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.blocks;

import com.hfr.handler.MultiblockHandler;
import com.hfr.util.ThreeInts;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public abstract class BlockDummyable
extends BlockContainer {
    public static final int offset = 10;
    public static final int extra = 6;
    public static boolean safeRem = false;
    List<ThreeInts> positions = new ArrayList<ThreeInts>();

    public BlockDummyable(Material mat) {
        super(mat);
        this.func_149675_a(true);
    }

    public void func_149695_a(World world, int x, int y, int z, Block block) {
        super.func_149695_a(world, x, y, z, block);
        if (world.field_72995_K) {
            return;
        }
        int metadata = world.func_72805_g(x, y, z);
        if (metadata >= 6) {
            metadata -= 6;
        }
        ForgeDirection dir = ForgeDirection.getOrientation((int)metadata).getOpposite();
        Block b = world.func_147439_a(x + dir.offsetX, y + dir.offsetY, z + dir.offsetZ);
        if (b != this) {
            world.func_147468_f(x, y, z);
        }
    }

    public void func_149674_a(World world, int x, int y, int z, Random rand) {
        super.func_149674_a(world, x, y, z, rand);
        if (world.field_72995_K) {
            return;
        }
        int metadata = world.func_72805_g(x, y, z);
        if (metadata >= 6) {
            metadata -= 6;
        }
        ForgeDirection dir = ForgeDirection.getOrientation((int)metadata).getOpposite();
        Block b = world.func_147439_a(x + dir.offsetX, y + dir.offsetY, z + dir.offsetZ);
        if (b != this) {
            world.func_147468_f(x, y, z);
        }
    }

    public int[] findCore(World world, int x, int y, int z) {
        this.positions.clear();
        return this.findCoreRec(world, x, y, z);
    }

    public int[] findCoreRec(World world, int x, int y, int z) {
        ThreeInts pos = new ThreeInts(x, y, z);
        int metadata = world.func_72805_g(x, y, z);
        if (metadata >= 6) {
            metadata -= 6;
        }
        if (world.func_147439_a(x, y, z) == this && ForgeDirection.getOrientation((int)metadata) == ForgeDirection.UNKNOWN) {
            return new int[]{x, y, z};
        }
        if (this.positions.contains(pos)) {
            return null;
        }
        ForgeDirection dir = ForgeDirection.getOrientation((int)metadata).getOpposite();
        Block b = world.func_147439_a(x + dir.offsetX, y + dir.offsetY, z + dir.offsetZ);
        if (b != this) {
            return null;
        }
        this.positions.add(pos);
        return this.findCoreRec(world, x + dir.offsetX, y + dir.offsetY, z + dir.offsetZ);
    }

    public void func_149689_a(World world, int x, int y, int z, EntityLivingBase player, ItemStack itemStack) {
        if (!(player instanceof EntityPlayer)) {
            return;
        }
        EntityPlayer pl = (EntityPlayer)player;
        int i = MathHelper.func_76128_c((double)((double)(player.field_70177_z * 4.0f / 360.0f) + 0.5)) & 3;
        int o = -this.getOffset();
        ForgeDirection dir = ForgeDirection.NORTH;
        if (i == 0) {
            dir = ForgeDirection.getOrientation((int)2);
        }
        if (i == 1) {
            dir = ForgeDirection.getOrientation((int)5);
        }
        if (i == 2) {
            dir = ForgeDirection.getOrientation((int)3);
        }
        if (i == 3) {
            dir = ForgeDirection.getOrientation((int)4);
        }
        if (!MultiblockHandler.checkSpace(world, x + dir.offsetX * o, y + dir.offsetY * o, z + dir.offsetZ * o, this.getDimensions(), x, y, z, dir)) {
            world.func_147468_f(x, y, z);
            if (!pl.field_71075_bZ.field_75098_d) {
                ItemStack stack = pl.field_71071_by.field_70462_a[pl.field_71071_by.field_70461_c];
                Item item = Item.func_150898_a((Block)this);
                if (stack == null) {
                    pl.field_71071_by.field_70462_a[pl.field_71071_by.field_70461_c] = new ItemStack((Block)this);
                } else if (stack.func_77973_b() != item || stack.field_77994_a == stack.func_77976_d()) {
                    pl.field_71071_by.func_70441_a(new ItemStack((Block)this));
                } else {
                    ++pl.func_70694_bm().field_77994_a;
                }
            }
            return;
        }
        world.func_147465_d(x + dir.offsetX * o, y + dir.offsetY * o, z + dir.offsetZ * o, (Block)this, dir.ordinal() + 10, 3);
        MultiblockHandler.fillSpace(world, x + dir.offsetX * o, y + dir.offsetY * o, z + dir.offsetZ * o, this.getDimensions(), (Block)this, dir);
        world.func_147464_a(x, y, z, (Block)this, 1);
        world.func_147464_a(x, y, z, (Block)this, 2);
        super.func_149689_a(world, x, y, z, player, itemStack);
    }

    public void makeExtra(World world, int x, int y, int z) {
        if (world.func_147439_a(x, y, z) != this) {
            return;
        }
        int meta = world.func_72805_g(x, y, z);
        if (meta > 5) {
            return;
        }
        safeRem = true;
        world.func_147465_d(x, y, z, (Block)this, meta + 6, 3);
        safeRem = false;
    }

    public boolean hasExtra(int meta) {
        return meta > 5 && meta < 12;
    }

    public void func_149749_a(World world, int x, int y, int z, Block b, int i) {
        if (i < 12 && !safeRem) {
            if (i >= 6) {
                i -= 6;
            }
            ForgeDirection dir = ForgeDirection.getOrientation((int)i).getOpposite();
            int[] pos = this.findCore(world, x + dir.offsetX, y + dir.offsetY, z + dir.offsetZ);
            if (pos != null) {
                world.func_147468_f(pos[0], pos[1], pos[2]);
            }
        }
        super.func_149749_a(world, x, y, z, b, i);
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

    public abstract int[] getDimensions();

    public abstract int getOffset();
}

