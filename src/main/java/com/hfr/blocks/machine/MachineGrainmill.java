/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.internal.FMLNetworkHandler
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.ISidedInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.blocks.machine;

import com.hfr.blocks.BlockDummyable;
import com.hfr.clowder.ClowderTerritory;
import com.hfr.handler.MultiblockHandler;
import com.hfr.main.MainRegistry;
import com.hfr.tileentity.machine.TileEntityMachineGrainmill;
import cpw.mods.fml.common.network.internal.FMLNetworkHandler;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class MachineGrainmill
extends BlockDummyable {
    private final Random field_149933_a = new Random();
    private static boolean keepInventory;

    public MachineGrainmill(Material mat) {
        super(mat);
    }

    public TileEntity func_149915_a(World world, int meta) {
        if (meta >= ForgeDirection.UNKNOWN.ordinal()) {
            return new TileEntityMachineGrainmill();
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

    @Override
    public int[] getDimensions() {
        return MultiblockHandler.mill;
    }

    @Override
    public int getOffset() {
        return 1;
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
            FMLNetworkHandler.openGui((EntityPlayer)player, (Object)MainRegistry.instance, (int)20, (World)world, (int)pos[0], (int)pos[1], (int)pos[2]);
            return true;
        }
        return true;
    }

    @Override
    public void func_149749_a(World world, int x, int y, int z, Block p_149749_5_, int i) {
        TileEntityMachineGrainmill statue;
        ClowderTerritory.Ownership owner;
        ISidedInventory tileentityfurnace;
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
        if (i >= ForgeDirection.UNKNOWN.ordinal() && (owner = ClowderTerritory.getOwnerFromInts(x, z)) != null && owner.zone == ClowderTerritory.Zone.FACTION && (statue = (TileEntityMachineGrainmill)world.func_147438_o(x, y, z)).operational()) {
            owner.owner.addPrestigeGen(-0.1f, world);
        }
        super.func_149749_a(world, x, y, z, p_149749_5_, i);
    }
}

