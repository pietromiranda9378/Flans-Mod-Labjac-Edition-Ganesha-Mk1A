/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.internal.FMLNetworkHandler
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.ISidedInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.world.World
 */
package com.hfr.blocks.machine;

import com.hfr.main.MainRegistry;
import com.hfr.tileentity.machine.TileEntityForceField;
import cpw.mods.fml.common.network.internal.FMLNetworkHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class MachineForceField
extends BlockContainer {
    private final Random field_149933_a = new Random();
    private static boolean keepInventory;

    public MachineForceField(Material p_i45386_1_) {
        super(p_i45386_1_);
    }

    public TileEntity func_149915_a(World p_149915_1_, int p_149915_2_) {
        return new TileEntityForceField();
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

    public boolean func_149727_a(World world, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        if (!player.func_70093_af()) {
            FMLNetworkHandler.openGui((EntityPlayer)player, (Object)MainRegistry.instance, (int)2, (World)world, (int)x, (int)y, (int)z);
            return true;
        }
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public void func_149734_b(World world, int x, int y, int z, Random rand) {
        block4: {
            TileEntityForceField te;
            block3: {
                te = (TileEntityForceField)world.func_147438_o(x, y, z);
                if (!te.isOn || te.cooldown != 0 || te.storage.getEnergyStored() <= 0) break block3;
                for (int i = 0; i < 4; ++i) {
                    float f = x;
                    float f1 = (float)y + 2.0f;
                    float f2 = z;
                    float f3 = 0.52f;
                    float f4 = rand.nextFloat();
                    float f5 = rand.nextFloat();
                    if (te.color == 0xFF0000) {
                        world.func_72869_a("lava", (double)(f + f4), (double)f1, (double)(f2 + f5), 0.0, 0.0, 0.0);
                        continue;
                    }
                    world.func_72869_a("reddust", (double)(f + f4), (double)f1, (double)(f2 + f5), 0.0, 0.0, 0.0);
                }
                break block4;
            }
            if (te.cooldown <= 0) break block4;
            for (int i = 0; i < 4; ++i) {
                float f = x;
                float f1 = (float)y + 2.0f;
                float f2 = z;
                float f3 = 0.52f;
                float f4 = rand.nextFloat();
                float f5 = rand.nextFloat();
                world.func_72869_a("smoke", (double)(f + f4), (double)f1, (double)(f2 + f5), 0.0, 0.0, 0.0);
            }
        }
    }

    public void func_149749_a(World p_149749_1_, int p_149749_2_, int p_149749_3_, int p_149749_4_, Block p_149749_5_, int p_149749_6_) {
        ISidedInventory tileentityfurnace;
        if (!keepInventory && (tileentityfurnace = (ISidedInventory)p_149749_1_.func_147438_o(p_149749_2_, p_149749_3_, p_149749_4_)) != null) {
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
                    EntityItem entityitem = new EntityItem(p_149749_1_, (double)((float)p_149749_2_ + f), (double)((float)p_149749_3_ + f1), (double)((float)p_149749_4_ + f2), new ItemStack(itemstack.func_77973_b(), j1, itemstack.func_77960_j()));
                    if (itemstack.func_77942_o()) {
                        entityitem.func_92059_d().func_77982_d((NBTTagCompound)itemstack.func_77978_p().func_74737_b());
                    }
                    float f3 = 0.05f;
                    entityitem.field_70159_w = (float)this.field_149933_a.nextGaussian() * f3;
                    entityitem.field_70181_x = (float)this.field_149933_a.nextGaussian() * f3 + 0.2f;
                    entityitem.field_70179_y = (float)this.field_149933_a.nextGaussian() * f3;
                    p_149749_1_.func_72838_d((Entity)entityitem);
                }
            }
            p_149749_1_.func_147453_f(p_149749_2_, p_149749_3_, p_149749_4_, p_149749_5_);
        }
        super.func_149749_a(p_149749_1_, p_149749_2_, p_149749_3_, p_149749_4_, p_149749_5_, p_149749_6_);
    }
}

