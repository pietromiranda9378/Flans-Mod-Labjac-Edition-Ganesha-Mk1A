/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockCrops
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemFood
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.World
 */
package com.hfr.entity;

import com.hfr.blocks.ModBlocks;
import com.hfr.items.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityFarmer
extends EntityLiving {
    private int wheat;
    private int potato;
    private int carrot;
    private int rice;
    private int sugar;
    private int pumpkin;
    private int melon;
    private int fuel;

    public EntityFarmer(World p_i1594_1_) {
        super(p_i1594_1_);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(20.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.25);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.fuel = 6000;
        this.field_70180_af.func_75682_a(16, (Object)0);
    }

    public void setType(int type) {
        this.field_70180_af.func_75692_b(16, (Object)type);
    }

    public int getType() {
        return this.field_70180_af.func_75679_c(16);
    }

    public void func_70636_d() {
        this.func_82168_bl();
        super.func_70636_d();
    }

    protected boolean func_70692_ba() {
        return false;
    }

    public ItemStack func_70694_bm() {
        return new ItemStack(Items.field_151019_K);
    }

    public ItemStack func_71124_b(int p_71124_1_) {
        return null;
    }

    public void func_70062_b(int p_70062_1_, ItemStack p_70062_2_) {
    }

    public ItemStack[] func_70035_c() {
        return new ItemStack[0];
    }

    public void func_70071_h_() {
        super.func_70071_h_();
        if (!this.field_70170_p.field_72995_K) {
            if (this.field_70163_u < 40.0 || !this.field_70170_p.func_72937_j(MathHelper.func_76128_c((double)this.field_70165_t), MathHelper.func_76128_c((double)this.field_70163_u), MathHelper.func_76128_c((double)this.field_70161_v))) {
                this.func_70690_d(new PotionEffect(Potion.field_76420_g.field_76415_H, 10, 0));
                return;
            }
            if (this.field_70173_aa % 100 == 0 && this.fuel > 0) {
                this.func_71038_i();
                this.farm();
                this.func_70691_i(2.5f);
            }
            if (this.fuel == 0) {
                this.func_70690_d(new PotionEffect(Potion.field_76419_f.field_76415_H, 10, 0));
            } else {
                --this.fuel;
            }
        }
    }

    public void farm() {
        int range = 5;
        for (int i = (int)(this.field_70165_t - (double)range - 1.0); i < (int)(this.field_70165_t + (double)range); ++i) {
            for (int j = (int)(this.field_70161_v - (double)range); j <= (int)(this.field_70161_v + (double)range); ++j) {
                Block b = this.field_70170_p.func_147439_a(i, (int)this.field_70163_u, j);
                Block b1 = this.field_70170_p.func_147439_a(i, (int)this.field_70163_u - 1, j);
                Block b2 = this.field_70170_p.func_147439_a(i, (int)this.field_70163_u + 1, j);
                Block b3 = this.field_70170_p.func_147439_a(i, (int)this.field_70163_u + 2, j);
                int meta = this.field_70170_p.func_72805_g(i, (int)this.field_70163_u, j);
                if (b instanceof BlockCrops && meta == 7) {
                    this.field_70170_p.func_147480_a(i, (int)this.field_70163_u, j, false);
                    this.field_70170_p.func_147449_b(i, (int)this.field_70163_u, j, b);
                    this.processCrop(b);
                }
                if (b1 == Blocks.field_150458_ak && !b1.isFertile(this.field_70170_p, i, (int)this.field_70163_u - 1, j)) {
                    this.field_70170_p.func_72921_c(i, (int)this.field_70163_u - 1, j, 6, 3);
                }
                if (!(b1 != Blocks.field_150346_d && b1 != Blocks.field_150349_c || b.func_149721_r() || this.field_70146_Z.nextInt(5) != 0)) {
                    this.field_70170_p.func_72908_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, b1.field_149762_H.func_150498_e(), (b1.field_149762_H.func_150497_c() + 1.0f) / 2.0f, b1.field_149762_H.func_150494_d() * 0.8f);
                    this.field_70170_p.func_147449_b(i, (int)this.field_70163_u - 1, j, Blocks.field_150458_ak);
                }
                if (this.getType() == 1 && (b1 == Blocks.field_150346_d || b1 == Blocks.field_150349_c || b1 == Blocks.field_150354_m) && b == Blocks.field_150436_aH) {
                    if (b3 == Blocks.field_150436_aH) {
                        this.field_70170_p.func_147480_a(i, (int)this.field_70163_u + 2, j, false);
                        this.processCrop(b3);
                    }
                    if (b2 == Blocks.field_150436_aH) {
                        this.field_70170_p.func_147480_a(i, (int)this.field_70163_u + 1, j, false);
                        this.processCrop(b2);
                    }
                }
                if (this.getType() != 2 || b != Blocks.field_150423_aK && b != Blocks.field_150440_ba) continue;
                this.field_70170_p.func_147480_a(i, (int)this.field_70163_u, j, false);
                this.processCrop(b);
            }
        }
    }

    private void processCrop(Block b) {
        int type = this.getType();
        if (b == Blocks.field_150464_aj) {
            this.wheat += 2;
        }
        if (b == Blocks.field_150469_bN) {
            this.potato += 3 * (type == 0 ? 3 : 1);
        }
        if (b == Blocks.field_150459_bM) {
            this.carrot += 3;
        }
        if (b == ModBlocks.rice) {
            this.rice += 2 + (type == 1 ? 2 : 0);
        }
        if (b == Blocks.field_150436_aH) {
            ++this.sugar;
        }
        if (b == Blocks.field_150423_aK) {
            ++this.pumpkin;
        }
        if (b == Blocks.field_150440_ba) {
            ++this.melon;
        }
        if (this.wheat > 192) {
            this.wheat = 192;
        }
        if (this.potato > 192) {
            this.potato = 192;
        }
        if (this.carrot > 192) {
            this.carrot = 192;
        }
        if (this.rice > 192) {
            this.rice = 192;
        }
        if (this.sugar > 128) {
            this.sugar = 128;
        }
        if (this.pumpkin > 128) {
            this.pumpkin = 128;
        }
        if (this.melon > 128) {
            this.melon = 128;
        }
    }

    protected void func_70628_a(boolean p_70628_1_, int p_70628_2_) {
        if (this.wheat > 0) {
            this.func_145779_a(Items.field_151015_O, this.wheat);
        }
        if (this.potato > 0) {
            this.func_145779_a(Items.field_151174_bG, this.potato);
        }
        if (this.carrot > 0) {
            this.func_145779_a(Items.field_151172_bF, this.carrot);
        }
        if (this.rice > 0) {
            this.func_145779_a(ModItems.rice, this.rice);
        }
        if (this.sugar > 0) {
            this.func_145779_a(Items.field_151120_aE, this.sugar);
        }
        if (this.pumpkin > 0) {
            this.func_145779_a(Item.func_150898_a((Block)Blocks.field_150423_aK), this.pumpkin);
        }
        if (this.melon > 0) {
            this.func_145779_a(Item.func_150898_a((Block)Blocks.field_150440_ba), this.melon);
        }
        this.func_70099_a(new ItemStack(Items.field_151019_K, 1, this.field_70146_Z.nextInt(Items.field_151019_K.func_77612_l())), 0.0f);
    }

    public boolean func_70085_c(EntityPlayer player) {
        if (player.func_70694_bm() != null && player.func_70694_bm().func_77973_b() instanceof ItemFood && this.fuel < 72000) {
            this.fuel += ((ItemFood)player.func_70694_bm().func_77973_b()).func_150905_g(player.func_70694_bm()) * 1200;
            this.field_70170_p.func_72956_a((Entity)this, "random.burp", 0.5f, this.field_70146_Z.nextFloat() * 0.1f + 0.9f);
            --player.func_70694_bm().field_77994_a;
            if (player.func_70694_bm().field_77994_a == 0) {
                player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, null);
            }
            return true;
        }
        boolean b = false;
        if (this.wheat > 0) {
            player.field_71071_by.func_70441_a(new ItemStack(Items.field_151015_O, this.wheat));
            this.wheat = 0;
            b = true;
        }
        if (this.potato > 0) {
            player.field_71071_by.func_70441_a(new ItemStack(Items.field_151174_bG, this.potato));
            this.potato = 0;
            b = true;
        }
        if (this.carrot > 0) {
            player.field_71071_by.func_70441_a(new ItemStack(Items.field_151172_bF, this.carrot));
            this.carrot = 0;
            b = true;
        }
        if (this.rice > 0) {
            player.field_71071_by.func_70441_a(new ItemStack(ModItems.rice, this.rice));
            this.rice = 0;
            b = true;
        }
        if (this.sugar > 0) {
            player.field_71071_by.func_70441_a(new ItemStack(Items.field_151120_aE, this.sugar));
            this.sugar = 0;
            b = true;
        }
        if (this.pumpkin > 0) {
            player.field_71071_by.func_70441_a(new ItemStack(Blocks.field_150423_aK, this.pumpkin));
            this.pumpkin = 0;
            b = true;
        }
        if (this.melon > 0) {
            player.field_71071_by.func_70441_a(new ItemStack(Blocks.field_150440_ba, this.melon));
            this.melon = 0;
            b = true;
        }
        if (b) {
            this.field_70170_p.func_72956_a((Entity)this, "mob.chicken.plop", 1.0f, this.field_70146_Z.nextFloat() * 0.1f + 0.9f);
            player.field_71069_bz.func_75142_b();
        } else {
            this.field_70170_p.func_72956_a((Entity)this, "mob.villager.no", 1.0f, 1.0f);
        }
        return b;
    }

    public void func_70037_a(NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        this.wheat = nbt.func_74762_e("wheat");
        this.potato = nbt.func_74762_e("potato");
        this.carrot = nbt.func_74762_e("carrot");
        this.rice = nbt.func_74762_e("rice");
        this.sugar = nbt.func_74762_e("sugar");
        this.pumpkin = nbt.func_74762_e("pumpkin");
        this.melon = nbt.func_74762_e("melon");
        this.fuel = nbt.func_74762_e("fuel");
        this.setType(nbt.func_74762_e("type"));
    }

    public void func_70014_b(NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74768_a("wheat", this.wheat);
        nbt.func_74768_a("potato", this.potato);
        nbt.func_74768_a("carrot", this.carrot);
        nbt.func_74768_a("rice", this.rice);
        nbt.func_74768_a("sugar", this.sugar);
        nbt.func_74768_a("pumpkin", this.pumpkin);
        nbt.func_74768_a("melon", this.melon);
        nbt.func_74768_a("fuel", this.fuel);
        nbt.func_74768_a("type", this.getType());
    }
}

