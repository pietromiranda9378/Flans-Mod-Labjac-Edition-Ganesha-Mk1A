/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.internal.FMLNetworkHandler
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.World
 */
package com.hfr.blocks.weapon;

import com.hfr.entity.missile.EntityMissileAT;
import com.hfr.entity.missile.EntityMissileAntiBallistic;
import com.hfr.entity.missile.EntityMissileBurst;
import com.hfr.entity.missile.EntityMissileCruise1;
import com.hfr.entity.missile.EntityMissileDecoy;
import com.hfr.entity.missile.EntityMissileDevon1;
import com.hfr.entity.missile.EntityMissileDevon2;
import com.hfr.entity.missile.EntityMissileDevon3;
import com.hfr.entity.missile.EntityMissileEMPStrong;
import com.hfr.entity.missile.EntityMissileGeneric;
import com.hfr.entity.missile.EntityMissileIncendiary;
import com.hfr.entity.missile.EntityMissileIncendiaryStrong;
import com.hfr.entity.missile.EntityMissileInferno;
import com.hfr.entity.missile.EntityMissileNuclear;
import com.hfr.entity.missile.EntityMissileStrong;
import com.hfr.items.ModItems;
import com.hfr.main.MainRegistry;
import com.hfr.tileentity.weapon.TileEntityLaunchPad;
import cpw.mods.fml.common.network.internal.FMLNetworkHandler;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class LaunchPad
extends BlockContainer {
    public TileEntityLaunchPad tetn = new TileEntityLaunchPad();
    public static boolean keepInventory = false;
    private static final Random field_149933_a = new Random();

    public LaunchPad(Material p_i45386_1_) {
        super(p_i45386_1_);
    }

    public TileEntity func_149915_a(World p_149915_1_, int p_149915_2_) {
        return new TileEntityLaunchPad();
    }

    public void func_149749_a(World p_149749_1_, int p_149749_2_, int p_149749_3_, int p_149749_4_, Block p_149749_5_, int p_149749_6_) {
        TileEntityLaunchPad tileentityfurnace;
        if (!keepInventory && (tileentityfurnace = (TileEntityLaunchPad)p_149749_1_.func_147438_o(p_149749_2_, p_149749_3_, p_149749_4_)) != null) {
            for (int i1 = 0; i1 < tileentityfurnace.func_70302_i_(); ++i1) {
                ItemStack itemstack = tileentityfurnace.func_70301_a(i1);
                if (itemstack == null) continue;
                float f = field_149933_a.nextFloat() * 0.8f + 0.1f;
                float f1 = field_149933_a.nextFloat() * 0.8f + 0.1f;
                float f2 = field_149933_a.nextFloat() * 0.8f + 0.1f;
                while (itemstack.field_77994_a > 0) {
                    int j1 = field_149933_a.nextInt(21) + 10;
                    if (j1 > itemstack.field_77994_a) {
                        j1 = itemstack.field_77994_a;
                    }
                    itemstack.field_77994_a -= j1;
                    EntityItem entityitem = new EntityItem(p_149749_1_, (double)((float)p_149749_2_ + f), (double)((float)p_149749_3_ + f1), (double)((float)p_149749_4_ + f2), new ItemStack(itemstack.func_77973_b(), j1, itemstack.func_77960_j()));
                    if (itemstack.func_77942_o()) {
                        entityitem.func_92059_d().func_77982_d((NBTTagCompound)itemstack.func_77978_p().func_74737_b());
                    }
                    float f3 = 0.05f;
                    entityitem.field_70159_w = (float)field_149933_a.nextGaussian() * f3;
                    entityitem.field_70181_x = (float)field_149933_a.nextGaussian() * f3 + 0.2f;
                    entityitem.field_70179_y = (float)field_149933_a.nextGaussian() * f3;
                    p_149749_1_.func_72838_d((Entity)entityitem);
                }
            }
            p_149749_1_.func_147453_f(p_149749_2_, p_149749_3_, p_149749_4_, p_149749_5_);
        }
        super.func_149749_a(p_149749_1_, p_149749_2_, p_149749_3_, p_149749_4_, p_149749_5_, p_149749_6_);
    }

    public boolean func_149727_a(World world, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        if (!player.func_70093_af()) {
            TileEntityLaunchPad entity = (TileEntityLaunchPad)world.func_147438_o(x, y, z);
            if (entity != null) {
                FMLNetworkHandler.openGui((EntityPlayer)player, (Object)MainRegistry.instance, (int)3, (World)world, (int)x, (int)y, (int)z);
            }
            return true;
        }
        return false;
    }

    public void func_149695_a(World p_149695_1_, int x, int y, int z, Block p_149695_5_) {
        if (p_149695_1_.func_72864_z(x, y, z) && !p_149695_1_.field_72995_K) {
            this.explode(p_149695_1_, x, y, z);
        }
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

    public void func_149689_a(World world, int x, int y, int z, EntityLivingBase player, ItemStack itemStack) {
        int i = MathHelper.func_76128_c((double)((double)(player.field_70177_z * 4.0f / 360.0f) + 0.5)) & 3;
        if (i == 0) {
            world.func_72921_c(x, y, z, 5, 2);
        }
        if (i == 1) {
            world.func_72921_c(x, y, z, 3, 2);
        }
        if (i == 2) {
            world.func_72921_c(x, y, z, 4, 2);
        }
        if (i == 3) {
            world.func_72921_c(x, y, z, 2, 2);
        }
    }

    public void explode(World p_149695_1_, int x, int y, int z) {
        int re = MainRegistry.padUse;
        TileEntityLaunchPad entity = (TileEntityLaunchPad)p_149695_1_.func_147438_o(x, y, z);
        if (entity.slots[1] != null && (entity.slots[1].func_77973_b() == ModItems.designator || entity.slots[1].func_77973_b() == ModItems.designator_range || entity.slots[1].func_77973_b() == ModItems.designator_manual) && entity.slots[1].field_77990_d != null) {
            Entity missile;
            int xCoord = entity.slots[1].field_77990_d.func_74762_e("xCoord");
            int zCoord = entity.slots[1].field_77990_d.func_74762_e("zCoord");
            if (xCoord == entity.field_145851_c && zCoord == entity.field_145849_e) {
                ++xCoord;
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_at_1 && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileAT(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_he_1 && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileGeneric(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_he_2 && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileStrong(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_he_3 && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileBurst(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_incendiary_1 && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileIncendiary(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_incendiary_2 && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileIncendiaryStrong(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_incendiary_3 && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileInferno(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_emp && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileEMPStrong(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_decoy && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileDecoy(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_nuclear && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileNuclear(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_devon_1 && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileDevon1(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_devon_2 && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileDevon2(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_devon_3 && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileDevon3(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
            if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_cruise_at_1 && entity.storage.getEnergyStored() >= re) {
                missile = new EntityMissileCruise1(p_149695_1_, (float)x + 0.5f, (float)y + 2.0f, (float)z + 0.5f, xCoord, zCoord);
                if (!p_149695_1_.field_72995_K) {
                    p_149695_1_.func_72838_d(missile);
                }
                entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
                entity.slots[0] = null;
                p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
            }
        }
        if (entity.slots[0] != null && entity.slots[0].func_77973_b() == ModItems.missile_ab && entity.storage.getEnergyStored() >= re) {
            EntityMissileAntiBallistic missile = new EntityMissileAntiBallistic(p_149695_1_);
            missile.field_70165_t = (float)x + 0.5f;
            missile.field_70163_u = (float)y + 0.5f;
            missile.field_70161_v = (float)z + 0.5f;
            if (!p_149695_1_.field_72995_K) {
                p_149695_1_.func_72838_d((Entity)missile);
            }
            entity.storage.setEnergyStored(entity.storage.getEnergyStored() - re);
            entity.slots[0] = null;
            p_149695_1_.func_72908_a((double)x, (double)y, (double)z, "hfr:weapon.missileTakeOff", 2.0f, 1.0f);
        }
    }
}

