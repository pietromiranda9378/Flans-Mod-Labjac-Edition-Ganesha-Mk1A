/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.inventory.ISidedInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.IBlockAccess
 *  net.minecraftforge.common.util.ForgeDirection
 *  net.minecraftforge.oredict.OreDictionary
 */
package com.hfr.tileentity.machine;

import cofh.api.energy.EnergyStorage;
import cofh.api.energy.IEnergyContainerItem;
import cofh.api.energy.IEnergyHandler;
import com.hfr.blocks.ModBlocks;
import com.hfr.items.ModItems;
import com.hfr.main.MainRegistry;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.tile.AuxElectricityPacket;
import com.hfr.packet.tile.AuxGaugePacket;
import com.hfr.util.PipeUtil;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraftforge.oredict.OreDictionary;

public class TileEntityMachineDerrick
extends TileEntity
implements ISidedInventory,
IEnergyHandler {
    private ItemStack[] slots;
    public EnergyStorage storage = new EnergyStorage(MainRegistry.derrickBuffer, MainRegistry.derrickBuffer / 100, MainRegistry.derrickBuffer / 100);
    public int oil;
    public static final int maxOil = 32000;
    public int gas;
    public static final int maxGas = 32000;
    public int warning;
    public int warning2;
    public int age = 0;
    public boolean token = false;
    private static final int[] slots_top = new int[]{1};
    private static final int[] slots_bottom = new int[]{2, 0};
    private static final int[] slots_side = new int[]{0};
    Random rand = new Random();
    private String customName;
    int steps = 0;
    List<int[]> list = new ArrayList<int[]>();

    public TileEntityMachineDerrick() {
        this.slots = new ItemStack[5];
    }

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
        return this.func_145818_k_() ? this.customName : "container.oilWell";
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
        return player.func_70092_e((double)this.field_145851_c + 0.5, (double)this.field_145848_d + 0.5, (double)this.field_145849_e + 0.5) <= 128.0;
    }

    public void func_70295_k_() {
    }

    public void func_70305_f() {
    }

    public boolean func_94041_b(int i, ItemStack itemStack) {
        return false;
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
        this.storage.readFromNBT(nbt);
        this.age = nbt.func_74762_e("age");
        this.oil = nbt.func_74762_e("oil");
        this.gas = nbt.func_74762_e("gas");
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
        this.storage.writeToNBT(nbt);
        nbt.func_74768_a("age", this.age);
        nbt.func_74768_a("oil", this.oil);
        nbt.func_74768_a("gas", this.gas);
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
        return p_94128_1_ == 0 ? slots_bottom : (p_94128_1_ == 1 ? slots_top : slots_side);
    }

    public boolean func_102007_a(int i, ItemStack itemStack, int j) {
        return this.func_94041_b(i, itemStack);
    }

    public boolean func_102008_b(int i, ItemStack itemStack, int j) {
        return false;
    }

    public long getPowerScaled(long i) {
        return (long)this.storage.getEnergyStored() * i / (long)this.storage.getMaxEnergyStored();
    }

    public long getOilScaled(int i) {
        return this.oil * i / 32000;
    }

    public long getGasScaled(int i) {
        return this.gas * i / 32000;
    }

    public void func_145845_h() {
        int timer = MainRegistry.derrickTimer;
        ++this.age;
        if (this.age >= timer) {
            this.age = 0;
        }
        if (!this.field_145850_b.field_72995_K) {
            if (this.age == timer - 1) {
                PipeUtil.initOil(this, this.field_145850_b, this.field_145851_c, this.field_145848_d, this.field_145849_e);
                PipeUtil.initGas(this, this.field_145850_b, this.field_145851_c, this.field_145848_d, this.field_145849_e);
            }
            if (this.slots[0] != null && this.slots[0].func_77973_b() == ModItems.battery) {
                this.storage.setEnergyStored(this.storage.getMaxEnergyStored());
            }
            if (this.slots[0] != null && this.slots[0].func_77973_b() instanceof IEnergyContainerItem) {
                IEnergyContainerItem item = (IEnergyContainerItem)this.slots[0].func_77973_b();
                int extract = Math.min(this.storage.getMaxEnergyStored() - this.storage.getEnergyStored(), item.getEnergyStored(this.slots[0]));
                int e = item.extractEnergy(this.slots[0], extract, false);
                this.storage.setEnergyStored(this.storage.getEnergyStored() + e);
            }
            if (this.slots[1] != null && this.slots[1].func_77973_b() == ModItems.canister_empty && this.oil >= 1000) {
                if (this.slots[2] != null && this.slots[2].func_77973_b() == ModItems.canister_oil && this.slots[2].field_77994_a < this.slots[2].func_77976_d()) {
                    this.func_70298_a(1, 1);
                    ++this.slots[2].field_77994_a;
                    this.oil -= 1000;
                }
                if (this.slots[2] == null) {
                    this.func_70298_a(1, 1);
                    this.slots[2] = new ItemStack(ModItems.canister_oil);
                    this.oil -= 1000;
                }
            }
            if (this.slots[3] != null && this.slots[3].func_77973_b() == ModItems.gas_empty && this.gas >= 1000) {
                if (this.slots[4] != null && this.slots[4].func_77973_b() == ModItems.gas_natural && this.slots[4].field_77994_a < this.slots[4].func_77976_d()) {
                    this.func_70298_a(3, 1);
                    ++this.slots[4].field_77994_a;
                    this.gas -= 1000;
                }
                if (this.slots[4] == null) {
                    this.func_70298_a(3, 1);
                    this.slots[4] = new ItemStack(ModItems.gas_natural);
                    this.gas -= 1000;
                }
            }
            this.pipe(this.token);
            this.token = false;
            if (this.storage.getEnergyStored() >= MainRegistry.derrickUse) {
                if (this.age == timer - 1) {
                    this.warning = 0;
                    for (int i = this.field_145848_d - 1; i > this.field_145848_d - 1 - 100; --i) {
                        if (i <= 5) {
                            this.warning = 2;
                            break;
                        }
                        Block b = this.field_145850_b.func_147439_a(this.field_145851_c, i, this.field_145849_e);
                        if (b == ModBlocks.oil_pipe) continue;
                        if ((b == ModBlocks.ore_oil || b == ModBlocks.ore_oil_empty) && this.oil < 32000 && this.gas < 32000) {
                            if (this.succ(this.field_145851_c, i, this.field_145849_e)) {
                                this.oil += 500;
                                if (this.oil > 32000) {
                                    this.oil = 32000;
                                }
                                this.gas += this.rand.nextInt(501);
                                if (this.gas > 32000) {
                                    this.gas = 32000;
                                }
                                this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "game.neutral.swim.splash", 2.0f, 0.5f);
                                break;
                            }
                            this.token = true;
                            break;
                        }
                        this.warning = 1;
                        break;
                    }
                }
                this.storage.extractEnergy(MainRegistry.derrickUse, false);
            } else {
                this.warning = 1;
            }
            this.warning2 = 0;
            PacketDispatcher.wrapper.sendToAll((IMessage)new AuxElectricityPacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.storage.getEnergyStored()));
            PacketDispatcher.wrapper.sendToAll((IMessage)new AuxGaugePacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.oil, 0));
            PacketDispatcher.wrapper.sendToAll((IMessage)new AuxGaugePacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.gas, 1));
        }
    }

    private void pipe(boolean bool) {
        for (int i = this.field_145848_d - 1; i > this.field_145848_d - 1 - 100; --i) {
            Block b = this.field_145850_b.func_147439_a(this.field_145851_c, i, this.field_145849_e);
            if (b == ModBlocks.oil_pipe) continue;
            if (b != Blocks.field_150350_a && b != Blocks.field_150349_c && b != Blocks.field_150346_d && (b != ModBlocks.ore_oil_empty || !this.token) && b != Blocks.field_150348_b && b != Blocks.field_150354_m && b != Blocks.field_150322_A && b != Blocks.field_150435_aG && b != Blocks.field_150405_ch && b != Blocks.field_150406_ce && b != Blocks.field_150351_n && !this.isOre(b, this.field_145850_b.func_72805_g(this.field_145851_c, i, this.field_145849_e)) && !b.isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c, i, this.field_145849_e)) break;
            this.field_145850_b.func_147449_b(this.field_145851_c, i, this.field_145849_e, ModBlocks.oil_pipe);
            this.warning = 0;
            if (i != this.field_145848_d - 100) break;
            this.warning = 2;
            break;
        }
    }

    public boolean isOre(Block b, int meta) {
        int[] ids = OreDictionary.getOreIDs((ItemStack)new ItemStack(b, 1, meta));
        for (int i = 0; i < ids.length; ++i) {
            String s = OreDictionary.getOreName((int)ids[i]);
            if (s.length() <= 3 || !s.substring(0, 3).equals("ore")) continue;
            return true;
        }
        return false;
    }

    public boolean succ(int x, int y, int z) {
        int c;
        int b;
        int i;
        int a;
        this.list.clear();
        this.steps = 0;
        this.succ1(x, y, z);
        this.steps = 0;
        this.succ2(x, y, z);
        if (!this.list.isEmpty() && this.field_145850_b.func_147439_a(a = this.list.get(i = this.rand.nextInt(this.list.size()))[0], b = this.list.get(i)[1], c = this.list.get(i)[2]) == ModBlocks.ore_oil) {
            this.field_145850_b.func_147449_b(a, b, c, ModBlocks.ore_oil_empty);
            return true;
        }
        return false;
    }

    public void succInit1(int x, int y, int z) {
        ArrayList indices = new ArrayList(){
            {
                this.add(0);
                this.add(1);
                this.add(2);
                this.add(3);
                this.add(4);
                this.add(5);
            }
        };
        Collections.shuffle(indices);
        for (Integer i : indices) {
            switch (i) {
                case 0: {
                    this.succ1(x + 1, y, z);
                    break;
                }
                case 1: {
                    this.succ1(x - 1, y, z);
                    break;
                }
                case 2: {
                    this.succ1(x, y + 1, z);
                    break;
                }
                case 3: {
                    this.succ1(x, y - 1, z);
                    break;
                }
                case 4: {
                    this.succ1(x, y, z + 1);
                    break;
                }
                case 5: {
                    this.succ1(x, y, z - 1);
                }
            }
        }
    }

    public void succInit2(int x, int y, int z) {
        ArrayList indices = new ArrayList(){
            {
                this.add(0);
                this.add(1);
                this.add(2);
                this.add(3);
                this.add(4);
                this.add(5);
            }
        };
        Collections.shuffle(indices);
        for (Integer i : indices) {
            switch (i) {
                case 0: {
                    this.succ2(x + 1, y, z);
                    break;
                }
                case 1: {
                    this.succ2(x - 1, y, z);
                    break;
                }
                case 2: {
                    this.succ2(x, y + 1, z);
                    break;
                }
                case 3: {
                    this.succ2(x, y - 1, z);
                    break;
                }
                case 4: {
                    this.succ2(x, y, z + 1);
                    break;
                }
                case 5: {
                    this.succ2(x, y, z - 1);
                }
            }
        }
    }

    public void succ1(int x, int y, int z) {
        ++this.steps;
        if (this.steps > MainRegistry.derrickLimiter) {
            return;
        }
        if (this.field_145850_b.func_147439_a(x, y, z) == ModBlocks.ore_oil_empty && this.field_145850_b.func_72805_g(x, y, z) == 0) {
            this.field_145850_b.func_72921_c(x, y, z, 1, 2);
            this.succInit1(x, y, z);
        }
    }

    public void succ2(int x, int y, int z) {
        ++this.steps;
        if (this.steps > MainRegistry.derrickLimiter) {
            return;
        }
        if (this.field_145850_b.func_147439_a(x, y, z) == ModBlocks.ore_oil_empty && this.field_145850_b.func_72805_g(x, y, z) == 1) {
            this.field_145850_b.func_72921_c(x, y, z, 0, 2);
            this.succInit2(x, y, z);
        } else if (this.field_145850_b.func_147439_a(x, y, z) == ModBlocks.ore_oil) {
            this.list.add(new int[]{x, y, z});
        }
    }

    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntity.INFINITE_EXTENT_AABB;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }

    @Override
    public boolean canConnectEnergy(ForgeDirection from) {
        return from != ForgeDirection.UP && from != ForgeDirection.UNKNOWN;
    }

    @Override
    public int receiveEnergy(ForgeDirection from, int maxReceive, boolean simulate) {
        return this.storage.receiveEnergy(maxReceive, simulate);
    }

    @Override
    public int getEnergyStored(ForgeDirection from) {
        return this.storage.getEnergyStored();
    }

    @Override
    public int getMaxEnergyStored(ForgeDirection from) {
        return this.storage.getMaxEnergyStored();
    }

    @Override
    public int extractEnergy(ForgeDirection from, int maxExtract, boolean simulate) {
        double toSend = Math.min(this.storage.getEnergyStored(), this.storage.getMaxExtract());
        if (!simulate) {
            this.storage.setEnergyStored(this.storage.getEnergyStored() - (int)Math.round(toSend));
        }
        return (int)Math.round(toSend);
    }
}

