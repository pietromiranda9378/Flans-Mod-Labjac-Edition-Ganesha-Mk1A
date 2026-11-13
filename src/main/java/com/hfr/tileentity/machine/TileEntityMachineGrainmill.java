/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.material.Material
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 */
package com.hfr.tileentity.machine;

import com.hfr.blocks.BlockSpeedy;
import com.hfr.clowder.Clowder;
import com.hfr.clowder.ClowderTerritory;
import com.hfr.items.ModItems;
import com.hfr.tileentity.machine.TileEntityMachineBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.material.Material;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;

public class TileEntityMachineGrainmill
extends TileEntityMachineBase {
    public Clowder owner = null;
    public static final int maxProgress = 60;
    public int progress = 0;
    @SideOnly(value=Side.CLIENT)
    public float rotation;

    public TileEntityMachineGrainmill() {
        super(6);
    }

    @Override
    public String getName() {
        return "container.grainmill";
    }

    @Override
    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.operational()) {
                ClowderTerritory.Ownership o = ClowderTerritory.getOwnerFromInts(this.field_145851_c, this.field_145849_e);
                if (this.owner != o.owner) {
                    if (o != null && o.zone == ClowderTerritory.Zone.FACTION) {
                        if (this.owner != null) {
                            this.owner.addPrestigeGen(-0.1f, this.field_145850_b);
                        }
                        this.owner = o.owner;
                        this.owner.addPrestigeGen(0.1f, this.field_145850_b);
                    } else {
                        if (this.owner != null) {
                            this.owner.addPrestigeGen(-0.1f, this.field_145850_b);
                        }
                        this.owner = null;
                    }
                    this.func_70296_d();
                }
                if (this.hasWheat() && this.hasSpace()) {
                    ++this.progress;
                    if (this.progress >= 60) {
                        this.remWheat();
                        this.addFlour();
                        this.progress = 0;
                        this.func_70296_d();
                    }
                } else {
                    this.progress = 0;
                }
            } else {
                this.progress = 0;
                if (this.owner != null) {
                    this.owner.addPrestigeGen(-0.1f, this.field_145850_b);
                    this.owner = null;
                }
            }
        }
    }

    public boolean operational() {
        for (int i = -1; i <= 1; ++i) {
            for (int j = -1; j <= 1; ++j) {
                if ((this.field_145850_b.func_147439_a(this.field_145851_c + i, this.field_145848_d + 6, this.field_145849_e + j).func_149688_o() == Material.field_151579_a || i == 0 && j == 0) && this.field_145850_b.func_72937_j(this.field_145851_c + i, this.field_145848_d + 6, this.field_145849_e + j)) continue;
                return false;
            }
        }
        for (int x = -1; x <= 1; ++x) {
            for (int z = -1; z <= 1; ++z) {
                if (this.field_145850_b.func_147439_a(this.field_145851_c + x, this.field_145848_d - 1, this.field_145849_e + z) instanceof BlockSpeedy) continue;
                return false;
            }
        }
        return true;
    }

    public boolean hasWheat() {
        for (int i = 0; i < 3; ++i) {
            if (this.slots[i] == null || this.slots[i].func_77973_b() != Items.field_151015_O) continue;
            return true;
        }
        return false;
    }

    public void remWheat() {
        for (int i = 0; i < 3; ++i) {
            if (this.slots[i] == null || this.slots[i].func_77973_b() != Items.field_151015_O) continue;
            this.func_70298_a(i, 1);
            return;
        }
    }

    public boolean hasSpace() {
        for (int i = 3; i < 6; ++i) {
            if (this.slots[i] != null && (this.slots[i] == null || this.slots[i].func_77973_b() != ModItems.flour || this.slots[i].field_77994_a >= this.slots[i].func_77976_d())) continue;
            return true;
        }
        return false;
    }

    public void addFlour() {
        for (int i = 3; i < 6; ++i) {
            if (this.slots[i] != null && this.slots[i].func_77973_b() == ModItems.flour && this.slots[i].field_77994_a < this.slots[i].func_77976_d()) {
                ++this.slots[i].field_77994_a;
                return;
            }
            if (this.slots[i] != null) continue;
            this.slots[i] = new ItemStack(ModItems.flour);
            return;
        }
    }

    @Override
    public void func_145839_a(NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.owner = Clowder.getClowderFromName("owner");
        NBTTagList list = nbt.func_150295_c("items", 10);
        this.slots = new ItemStack[this.func_70302_i_()];
        for (int i = 0; i < list.func_74745_c(); ++i) {
            NBTTagCompound nbt1 = list.func_150305_b(i);
            byte b0 = nbt1.func_74771_c("slot");
            if (b0 < 0 || b0 >= this.slots.length) continue;
            this.slots[b0] = ItemStack.func_77949_a((NBTTagCompound)nbt1);
        }
    }

    @Override
    public void func_145841_b(NBTTagCompound nbt) {
        super.func_145841_b(nbt);
        if (this.owner != null) {
            nbt.func_74778_a("owner", this.owner.name);
        }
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

    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntity.INFINITE_EXTENT_AABB;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
}

