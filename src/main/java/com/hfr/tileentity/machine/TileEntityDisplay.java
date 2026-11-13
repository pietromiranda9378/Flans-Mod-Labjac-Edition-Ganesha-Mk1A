/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.NetworkRegistry$TargetPoint
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 */
package com.hfr.tileentity.machine;

import com.hfr.data.StockData;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.tile.StockDisplayPacket;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;

public class TileEntityDisplay
extends TileEntity {
    public int selected = 0;
    public StockData.Stock stock;

    public void func_145839_a(NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.selected = nbt.func_74762_e("selected");
    }

    public void func_145841_b(NBTTagCompound nbt) {
        super.func_145841_b(nbt);
        nbt.func_74768_a("selected", this.selected);
    }

    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            StockData data = StockData.getData(this.field_145850_b);
            int i = this.selected % StockData.stocks.size();
            StockData.Stock stock = data.getByInt(i);
            PacketDispatcher.wrapper.sendToAllAround((IMessage)new StockDisplayPacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, stock.name, stock.shortname, stock.value, i), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.field_76574_g, (double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, 100.0));
        }
    }

    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntity.INFINITE_EXTENT_AABB;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
}

