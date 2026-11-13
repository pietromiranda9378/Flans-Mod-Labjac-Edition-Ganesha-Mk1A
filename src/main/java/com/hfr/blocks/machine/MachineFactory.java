/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.internal.FMLNetworkHandler
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.ISidedInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.blocks.machine;

import com.hfr.blocks.BlockDummyable;
import com.hfr.handler.MultiblockHandler;
import com.hfr.main.MainRegistry;
import com.hfr.tileentity.machine.TileEntityMachineFactory;
import com.hfr.tileentity.machine.TileEntityProxy;
import cpw.mods.fml.common.network.internal.FMLNetworkHandler;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class MachineFactory
extends BlockDummyable {
    private final Random field_149933_a = new Random();
    private static boolean keepInventory;

    public MachineFactory(Material p_i45386_1_) {
        super(p_i45386_1_);
    }

    public TileEntity func_149915_a(World world, int meta) {
        if (meta >= 12) {
            return new TileEntityMachineFactory();
        }
        if (meta >= 6) {
            return new TileEntityProxy();
        }
        return null;
    }

    @Override
    public int func_149645_b() {
        return -1;
    }

    @Override
    public boolean func_149662_c() {
        return false;
    }

    @Override
    public boolean func_149686_d() {
        return false;
    }

    public boolean func_149727_a(World world, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        if (!player.func_70093_af()) {
            int[] pos = this.findCore(world, x, y, z);
            if (pos == null) {
                return false;
            }
            FMLNetworkHandler.openGui((EntityPlayer)player, (Object)MainRegistry.instance, (int)25, (World)world, (int)pos[0], (int)pos[1], (int)pos[2]);
            return true;
        }
        return true;
    }

    @Override
    public void func_149749_a(World world, int x, int y, int z, Block p_149749_5_, int i) {
        ISidedInventory tileentityfurnace;
        if (i < 12) {
            super.func_149749_a(world, x, y, z, p_149749_5_, i);
            return;
        }
        if (!keepInventory && (tileentityfurnace = (ISidedInventory)world.func_147438_o(x, y, z)) != null) {
            for (int i1 = 0; i1 < tileentityfurnace.func_70302_i_(); ++i1) {
                ItemStack itemstack = tileentityfurnace.func_70301_a(i1);
                if (itemstack == null) continue;
                float f = this.field_149933_a.nextFloat() * 0.8f + 0.1f;
                float f1 = this.field_149933_a.nextFloat() * 0.8f + 0.1f;
                float f2 = this.field_149933_a.nextFloat() * 0.8f + 0.1f;
                while (itemstack.field_77994_a > 0) {
                    int j1 = this.field_149933_a.nextInt(21) + 10;
                    if (j1 > itemstack.field_77994_a) {
                        j1 = itemstack.field_77994_a;
                    }
                    itemstack.field_77994_a -= j1;
                    EntityItem entityitem = new EntityItem(world, (double)((float)x + f), (double)((float)y + f1), (double)((float)z + f2), new ItemStack(itemstack.func_77973_b(), j1, itemstack.func_77960_j()));
                    if (itemstack.func_77942_o()) {
                        entityitem.func_92059_d().func_77982_d((NBTTagCompound)itemstack.func_77978_p().func_74737_b());
                    }
                    float f3 = 0.05f;
                    entityitem.field_70159_w = (float)this.field_149933_a.nextGaussian() * f3;
                    entityitem.field_70181_x = (float)this.field_149933_a.nextGaussian() * f3 + 0.2f;
                    entityitem.field_70179_y = (float)this.field_149933_a.nextGaussian() * f3;
                    world.func_72838_d((Entity)entityitem);
                }
            }
            world.func_147453_f(x, y, z, p_149749_5_);
        }
        super.func_149749_a(world, x, y, z, p_149749_5_, i);
    }

    @Override
    public int[] getDimensions() {
        return MultiblockHandler.uni;
    }

    @Override
    public int getOffset() {
        return 4;
    }

    @Override
    public void func_149689_a(World world, int x, int y, int z, EntityLivingBase player, ItemStack itemStack) {
        super.func_149689_a(world, x, y, z, player, itemStack);
        if (world.field_72995_K) {
            return;
        }
        int k = MathHelper.func_76128_c((double)((double)(player.field_70177_z * 4.0f / 360.0f) + 0.5)) & 3;
        ForgeDirection dir = ForgeDirection.NORTH;
        if (k == 0) {
            dir = ForgeDirection.getOrientation((int)2);
        }
        if (k == 1) {
            dir = ForgeDirection.getOrientation((int)5);
        }
        if (k == 2) {
            dir = ForgeDirection.getOrientation((int)3);
        }
        if (k == 3) {
            dir = ForgeDirection.getOrientation((int)4);
        }
        int xc = x - dir.offsetX * this.getOffset();
        int zc = z - dir.offsetZ * this.getOffset();
        for (int i = -4; i <= 4; ++i) {
            for (int j = -4; j <= 4; ++j) {
                if (i != -4 && i != 4 && j != -4 && j != 4) continue;
                this.makeExtra(world, xc + i, y, zc + j);
            }
        }
    }
}

