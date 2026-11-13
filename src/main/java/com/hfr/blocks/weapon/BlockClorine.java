/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package com.hfr.blocks.weapon;

import com.hfr.items.ModItems;
import com.hfr.main.MainRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockClorine
extends Block {
    public BlockClorine(Material p_i45394_1_) {
        super(p_i45394_1_);
        this.func_149675_a(true);
    }

    public boolean func_149662_c() {
        return false;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean func_149646_a(IBlockAccess p_149646_1_, int p_149646_2_, int p_149646_3_, int p_149646_4_, int p_149646_5_) {
        return super.func_149646_a(p_149646_1_, p_149646_2_, p_149646_3_, p_149646_4_, p_149646_5_);
    }

    public void func_149674_a(World world, int x, int y, int z, Random rand) {
        world.func_147449_b(x, y, z, Blocks.field_150350_a);
    }

    public AxisAlignedBB func_149668_a(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_) {
        return null;
    }

    public void func_149670_a(World world, int p_149670_2_, int p_149670_3_, int p_149670_4_, Entity entity) {
        if (entity instanceof EntityLivingBase && !BlockClorine.hasMask(entity)) {
            ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76440_q.func_76396_c(), 100, 0));
            ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76436_u.func_76396_c(), 100, 1));
            entity.func_70097_a(MainRegistry.zyklon, 2.0f);
        }
    }

    private static boolean hasMask(Entity e) {
        if (!(e instanceof EntityPlayer)) {
            return false;
        }
        EntityPlayer player = (EntityPlayer)e;
        if (player.field_71071_by.field_70460_b[3] != null && player.field_71071_by.field_70460_b[3].func_77973_b() == ModItems.gas_mask) {
            return true;
        }
        if (player.field_71071_by.field_70460_b[3] != null && player.field_71071_by.field_70460_b[3].func_77973_b() == ModItems.gas_mask_grey) {
            return true;
        }
        return player.field_71071_by.field_70460_b[3] != null && player.field_71071_by.field_70460_b[3].func_77973_b() == ModItems.gas_mask_black;
    }

    public Item func_149650_a(int p_149650_1_, Random p_149650_2_, int p_149650_3_) {
        return null;
    }

    public boolean func_149686_d() {
        return false;
    }

    @SideOnly(value=Side.CLIENT)
    public int func_149701_w() {
        return 1;
    }

    public boolean func_149678_a(int p_149678_1_, boolean p_149678_2_) {
        return false;
    }

    public boolean isReplaceable(IBlockAccess world, int x, int y, int z) {
        return true;
    }
}

