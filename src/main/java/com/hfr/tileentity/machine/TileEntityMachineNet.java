/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.ISidedInventory
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.biome.BiomeGenBase
 */
package com.hfr.tileentity.machine;

import com.hfr.items.ModItems;
import com.hfr.main.MainRegistry;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.tile.AuxGaugePacket;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.biome.BiomeGenBase;

public class TileEntityMachineNet
extends TileEntity
implements ISidedInventory {
    public ItemStack[] slots = new ItemStack[5];
    public boolean isJammed = false;
    private String customName;
    int rate = 1;

    public int func_70302_i_() {
        return this.slots.length;
    }

    public ItemStack func_70301_a(int i) {
        return this.slots[i];
    }

    public ItemStack func_70304_b(int i) {
        if (this.slots[i] != null) {
            ItemStack itemStack = this.slots[i];
            this.slots[i] = null;
            return itemStack;
        }
        return null;
    }

    public void func_70299_a(int i, ItemStack itemStack) {
        this.slots[i] = itemStack;
        if (itemStack != null && itemStack.field_77994_a > this.func_70297_j_()) {
            itemStack.field_77994_a = this.func_70297_j_();
        }
    }

    public String func_145825_b() {
        return this.func_145818_k_() ? this.customName : "container.machineNet";
    }

    public boolean func_145818_k_() {
        return this.customName != null && this.customName.length() > 0;
    }

    public void setCustomName(String name) {
        this.customName = name;
    }

    public int func_70297_j_() {
        return 64;
    }

    public boolean func_70300_a(EntityPlayer player) {
        if (this.field_145850_b.func_147438_o(this.field_145851_c, this.field_145848_d, this.field_145849_e) != this) {
            return false;
        }
        return player.func_70092_e((double)this.field_145851_c + 0.5, (double)this.field_145848_d + 0.5, (double)this.field_145849_e + 0.5) <= 64.0;
    }

    public void func_70295_k_() {
    }

    public void func_70305_f() {
    }

    public boolean func_94041_b(int i, ItemStack itemStack) {
        return true;
    }

    public ItemStack func_70298_a(int i, int j) {
        if (this.slots[i] != null) {
            if (this.slots[i].field_77994_a <= j) {
                ItemStack itemStack = this.slots[i];
                this.slots[i] = null;
                return itemStack;
            }
            ItemStack itemStack1 = this.slots[i].func_77979_a(j);
            if (this.slots[i].field_77994_a == 0) {
                this.slots[i] = null;
            }
            return itemStack1;
        }
        return null;
    }

    public void func_145839_a(NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        NBTTagList list = nbt.func_150295_c("items", 10);
        this.slots = new ItemStack[this.func_70302_i_()];
        for (int i = 0; i < list.func_74745_c(); ++i) {
            NBTTagCompound nbt1 = list.func_150305_b(i);
            byte b0 = nbt1.func_74771_c("slot");
            if (b0 < 0 || b0 >= this.slots.length) continue;
            this.slots[b0] = ItemStack.func_77949_a((NBTTagCompound)nbt1);
        }
    }

    public void func_145841_b(NBTTagCompound nbt) {
        super.func_145841_b(nbt);
        NBTTagList list = new NBTTagList();
        for (int i = 0; i < this.slots.length; ++i) {
            if (this.slots[i] == null) continue;
            NBTTagCompound nbt1 = new NBTTagCompound();
            nbt1.func_74774_a("slot", (byte)i);
            this.slots[i].func_77955_b(nbt1);
            list.func_74742_a((NBTBase)nbt1);
        }
        nbt.func_74782_a("items", (NBTBase)list);
    }

    public int[] func_94128_d(int p_94128_1_) {
        return new int[]{0};
    }

    public boolean func_102007_a(int i, ItemStack itemStack, int j) {
        return this.func_94041_b(i, itemStack);
    }

    public boolean func_102008_b(int i, ItemStack itemStack, int j) {
        return false;
    }

    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.operational() && this.hasSpace() && this.slots[4] == null) {
                int fishrate = MainRegistry.averageFishrate;
                BiomeGenBase b = this.field_145850_b.func_72807_a(this.field_145851_c, this.field_145849_e);
                if (b == BiomeGenBase.field_76771_b || b == BiomeGenBase.field_150575_M) {
                    fishrate = MainRegistry.superFishrate;
                }
                if (b == BiomeGenBase.field_76781_i) {
                    fishrate = MainRegistry.goodFishrate;
                }
                if (b == BiomeGenBase.field_76769_d || b == BiomeGenBase.field_76786_s || b == BiomeGenBase.field_150589_Z || b == BiomeGenBase.field_150608_ab || b == BiomeGenBase.field_150607_aa || b == BiomeGenBase.field_76770_e || b == BiomeGenBase.field_150588_X || b == BiomeGenBase.field_150587_Y || b == BiomeGenBase.field_76783_v || b == BiomeGenBase.field_150580_W || b == BiomeGenBase.field_76778_j) {
                    fishrate = MainRegistry.crapFishrate;
                }
                if (this.field_145850_b.field_73012_v.nextInt(fishrate * 20) == 0) {
                    Item fish = Items.field_151115_aP;
                    if (this.field_145850_b.field_73012_v.nextInt(100) < MainRegistry.whaleChance) {
                        fish = ModItems.whale_meat;
                    }
                    for (int i = 0; i < 4; ++i) {
                        if (this.slots[i] == null) {
                            this.slots[i] = new ItemStack(fish);
                            break;
                        }
                        if (this.slots[i].func_77973_b() != fish || this.slots[i].field_77994_a >= this.slots[i].func_77976_d()) continue;
                        ++this.slots[i].field_77994_a;
                        break;
                    }
                }
                if (this.field_145850_b.field_73012_v.nextInt(MainRegistry.jamRate * 20) == 0) {
                    int i = this.field_145850_b.field_73012_v.nextInt(10);
                    this.slots[4] = i < 5 ? new ItemStack(Items.field_151055_y).func_151001_c("Driftwood") : (i < 7 ? new ItemStack(Blocks.field_150345_g) : (i < 9 ? new ItemStack(Blocks.field_150392_bi) : new ItemStack(Items.field_151103_aS).func_151001_c("Rattle Me Bones")));
                }
            }
            PacketDispatcher.wrapper.sendToAll((IMessage)new AuxGaugePacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.slots[4] == null ? 0 : 1, 0));
        }
    }

    public boolean operational() {
        for (int i = -2; i <= 2; ++i) {
            for (int j = -2; j <= 2; ++j) {
                if ((this.field_145850_b.func_147439_a(this.field_145851_c + i, this.field_145848_d, this.field_145849_e + j).func_149688_o() == Material.field_151579_a || i == 0 && j == 0) && this.field_145850_b.func_72937_j(this.field_145851_c + i, this.field_145848_d, this.field_145849_e + j)) continue;
                return false;
            }
        }
        for (int x = -2; x <= 2; ++x) {
            for (int y = -3; y < 0; ++y) {
                for (int z = -2; z <= 2; ++z) {
                    if (this.field_145850_b.func_147439_a(this.field_145851_c + x, this.field_145848_d + y, this.field_145849_e + z).func_149688_o() == Material.field_151586_h) continue;
                    return false;
                }
            }
        }
        return true;
    }

    public boolean hasSpace() {
        for (int i = 0; i < 4; ++i) {
            if (this.slots[i] != null && (this.slots[i] == null || this.slots[i].func_77973_b() != Items.field_151115_aP || this.slots[i].field_77994_a >= this.slots[i].func_77976_d()) && (this.slots[i] == null || this.slots[i].func_77973_b() != ModItems.whale_meat || this.slots[i].field_77994_a >= this.slots[i].func_77976_d())) continue;
            return true;
        }
        return false;
    }

    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntity.INFINITE_EXTENT_AABB;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
}

