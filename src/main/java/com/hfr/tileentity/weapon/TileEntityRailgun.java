/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.ISidedInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.Vec3
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.tileentity.weapon;

import cofh.api.energy.EnergyStorage;
import cofh.api.energy.IEnergyContainerItem;
import cofh.api.energy.IEnergyHandler;
import com.hfr.entity.projectile.EntityRailgunBlast;
import com.hfr.items.ModItems;
import com.hfr.main.MainRegistry;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.tile.AuxElectricityPacket;
import com.hfr.packet.tile.AuxGaugePacket;
import com.hfr.packet.tile.RailgunRotationPacket;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraftforge.common.util.ForgeDirection;

public class TileEntityRailgun
extends TileEntity
implements ISidedInventory,
IEnergyHandler {
    private ItemStack[] slots;
    private static final int[] slots_top = new int[]{0};
    private static final int[] slots_bottom = new int[]{0};
    private static final int[] slots_side = new int[]{0};
    public EnergyStorage storage = new EnergyStorage(MainRegistry.railgunBuffer, MainRegistry.railgunBuffer / 100, MainRegistry.railgunBuffer / 100);
    public long startTime;
    public long fireTime;
    public float lastPitch;
    public float lastYaw;
    public static int cooldownDurationMillis = 5000;
    public static int cooldownDurationTicks = 100;
    public float pitch;
    public float yaw;
    public int delay;
    public int fireDelay;
    private String customName;

    public TileEntityRailgun() {
        this.slots = new ItemStack[3];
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
        return this.func_145818_k_() ? this.customName : "container.railgun";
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
        this.slots = new ItemStack[this.func_70302_i_()];
        this.storage.readFromNBT(nbt);
        this.pitch = nbt.func_74760_g("pitch");
        this.yaw = nbt.func_74760_g("yaw");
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
        this.storage.writeToNBT(nbt);
        nbt.func_74776_a("pitch", this.pitch);
        nbt.func_74776_a("yaw", this.yaw);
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

    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.delay > 0) {
                --this.delay;
            }
            if (this.fireDelay > 0) {
                --this.fireDelay;
                if (this.fireDelay == 0) {
                    this.tryFire();
                }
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
            PacketDispatcher.wrapper.sendToAll((IMessage)new AuxElectricityPacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.storage.getEnergyStored()));
            PacketDispatcher.wrapper.sendToAll((IMessage)new RailgunRotationPacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.pitch, this.yaw));
        }
    }

    public boolean setAngles(boolean miss) {
        if (this.slots[1] != null && (this.slots[1].func_77973_b() == ModItems.designator || this.slots[1].func_77973_b() == ModItems.designator_range || this.slots[1].func_77973_b() == ModItems.designator_manual) && this.slots[1].field_77990_d != null) {
            int x = this.slots[1].field_77990_d.func_74762_e("xCoord");
            int z = this.slots[1].field_77990_d.func_74762_e("zCoord");
            Vec3 vec = Vec3.func_72443_a((double)(x - this.field_145851_c), (double)0.0, (double)(z - this.field_145849_e));
            Vec3 unit = Vec3.func_72443_a((double)1.0, (double)0.0, (double)0.0);
            if (miss) {
                vec.func_72442_b((float)(this.field_145850_b.field_73012_v.nextGaussian() * Math.PI / 45.0));
            }
            if (vec.func_72433_c() < 1.0 || vec.func_72433_c() > 9000.0) {
                return false;
            }
            double yawUpper = vec.field_72450_a * unit.field_72450_a;
            double yawLower = vec.func_72433_c();
            float yaw = (float)Math.acos(yawUpper / yawLower);
            float pitch = (float)(Math.asin(vec.func_72433_c() * 9.81 / 90000.0) / 2.0);
            float newYaw = (float)((double)yaw * 180.0 / Math.PI);
            float newPitch = (float)((double)pitch * 180.0 / Math.PI) - 90.0f;
            if (vec.field_72449_c > 0.0) {
                newYaw = 0.0f - (float)((double)yaw * 180.0 / Math.PI);
            }
            if (newYaw != this.yaw || newPitch != this.pitch) {
                this.yaw = newYaw;
                this.pitch = newPitch;
                this.delay = cooldownDurationTicks;
                return true;
            }
        }
        return false;
    }

    public boolean canFire() {
        int required = MainRegistry.railgunUse;
        return this.slots[2] != null && this.slots[2].func_77973_b() == ModItems.charge_railgun && this.storage.getEnergyStored() >= required;
    }

    public void tryFire() {
        if (this.canFire()) {
            this.fire();
            this.slots[2] = null;
            this.storage.setEnergyStored(this.storage.getEnergyStored() - MainRegistry.railgunUse);
            PacketDispatcher.wrapper.sendToAll((IMessage)new AuxGaugePacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, 0, 0));
        } else {
            this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.buttonNo", 1.0f, 1.0f);
        }
    }

    public void fire() {
        Vec3 vec = Vec3.func_72443_a((double)6.0, (double)0.0, (double)0.0);
        vec.func_72446_c((float)((double)this.pitch * Math.PI / 180.0));
        vec.func_72442_b((float)((double)this.yaw * Math.PI / 180.0));
        double fX = (double)this.field_145851_c + 0.5 + vec.field_72450_a;
        double fY = (double)(this.field_145848_d + 1) + vec.field_72448_b;
        double fZ = (double)this.field_145849_e + 0.5 + vec.field_72449_c;
        vec = vec.func_72432_b();
        double motionX = vec.field_72450_a * 15.0;
        double motionY = vec.field_72448_b * 15.0;
        double motionZ = vec.field_72449_c * 15.0;
        EntityRailgunBlast fart = new EntityRailgunBlast(this.field_145850_b);
        fart.field_70165_t = fX;
        fart.field_70163_u = fY;
        fart.field_70161_v = fZ;
        fart.field_70159_w = motionX;
        fart.field_70181_x = motionY;
        fart.field_70179_y = motionZ;
        fart.rotation();
        this.field_145850_b.func_72838_d((Entity)fart);
        this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.railgunFire", 100.0f, 1.0f);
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
        return from == ForgeDirection.DOWN;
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

    public long getPowerScaled(long i) {
        return (long)this.storage.getEnergyStored() * i / (long)this.storage.getMaxEnergyStored();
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

