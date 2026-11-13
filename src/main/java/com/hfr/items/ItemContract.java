/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.Facing
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.MovingObjectPosition$MovingObjectType
 *  net.minecraft.world.World
 */
package com.hfr.items;

import com.hfr.entity.EntityFarmer;
import com.hfr.items.ModItems;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Facing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class ItemContract
extends Item {
    public ItemContract() {
        this.func_77627_a(true);
    }

    @SideOnly(value=Side.CLIENT)
    public void func_150895_a(Item item, CreativeTabs tab, List list) {
        for (int i = 0; i < 3; ++i) {
            list.add(new ItemStack(ModItems.farmer, 1, i));
        }
    }

    public boolean func_77648_a(ItemStack p_77648_1_, EntityPlayer p_77648_2_, World p_77648_3_, int p_77648_4_, int p_77648_5_, int p_77648_6_, int p_77648_7_, float p_77648_8_, float p_77648_9_, float p_77648_10_) {
        Entity entity;
        if (p_77648_3_.field_72995_K) {
            return true;
        }
        Block block = p_77648_3_.func_147439_a(p_77648_4_, p_77648_5_, p_77648_6_);
        p_77648_4_ += Facing.field_71586_b[p_77648_7_];
        p_77648_5_ += Facing.field_71587_c[p_77648_7_];
        p_77648_6_ += Facing.field_71585_d[p_77648_7_];
        double d0 = 0.0;
        if (p_77648_7_ == 1 && block.func_149645_b() == 11) {
            d0 = 0.5;
        }
        if ((entity = ItemContract.spawnCreature(p_77648_3_, p_77648_1_.func_77960_j(), (double)p_77648_4_ + 0.5, (double)p_77648_5_ + d0, (double)p_77648_6_ + 0.5)) != null) {
            if (entity instanceof EntityLivingBase && p_77648_1_.func_82837_s()) {
                ((EntityLiving)entity).func_94058_c(p_77648_1_.func_82833_r());
            }
            if (!p_77648_2_.field_71075_bZ.field_75098_d) {
                --p_77648_1_.field_77994_a;
            }
        }
        return true;
    }

    public ItemStack func_77659_a(ItemStack p_77659_1_, World p_77659_2_, EntityPlayer p_77659_3_) {
        if (p_77659_2_.field_72995_K) {
            return p_77659_1_;
        }
        MovingObjectPosition movingobjectposition = this.func_77621_a(p_77659_2_, p_77659_3_, true);
        if (movingobjectposition == null) {
            return p_77659_1_;
        }
        if (movingobjectposition.field_72313_a == MovingObjectPosition.MovingObjectType.BLOCK) {
            Entity entity;
            int i = movingobjectposition.field_72311_b;
            int j = movingobjectposition.field_72312_c;
            int k = movingobjectposition.field_72309_d;
            if (!p_77659_2_.func_72962_a(p_77659_3_, i, j, k)) {
                return p_77659_1_;
            }
            if (!p_77659_3_.func_82247_a(i, j, k, movingobjectposition.field_72310_e, p_77659_1_)) {
                return p_77659_1_;
            }
            if (p_77659_2_.func_147439_a(i, j, k) instanceof BlockLiquid && (entity = ItemContract.spawnCreature(p_77659_2_, p_77659_1_.func_77960_j(), i, j, k)) != null) {
                if (entity instanceof EntityLivingBase && p_77659_1_.func_82837_s()) {
                    ((EntityLiving)entity).func_94058_c(p_77659_1_.func_82833_r());
                }
                if (!p_77659_3_.field_71075_bZ.field_75098_d) {
                    --p_77659_1_.field_77994_a;
                }
            }
        }
        return p_77659_1_;
    }

    public static Entity spawnCreature(World world, int i, double x, double y, double z) {
        EntityFarmer entityliving = new EntityFarmer(world);
        entityliving.func_70012_b(x, y, z, MathHelper.func_76142_g((float)(world.field_73012_v.nextFloat() * 360.0f)), 0.0f);
        entityliving.field_70759_as = entityliving.field_70177_z;
        entityliving.field_70761_aq = entityliving.field_70177_z;
        entityliving.func_110161_a(null);
        entityliving.setType(i);
        world.func_72838_d((Entity)entityliving);
        return entityliving;
    }

    public void func_77624_a(ItemStack stack, EntityPlayer player, List list, boolean bool) {
        list.add("Spawns a farmer NPC that automatically");
        list.add("cares for crop fields. Requires food,");
        list.add("sky access and love.");
        list.add("");
        switch (stack.func_77960_j()) {
            case 0: {
                list.add("O'Brien - Extra Potato Yield");
                break;
            }
            case 1: {
                list.add("Nghi\u00eam - Can Harvest Sugar Cane, Extra Rice Yield");
                break;
            }
            case 2: {
                list.add("Davis - Can Harvest Melons and Pumpkins");
            }
        }
    }
}

