/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.NetworkRegistry$TargetPoint
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 */
package com.hfr.tileentity.machine;

import com.hfr.items.ModItems;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.tile.AuxGaugePacket;
import com.hfr.packet.tile.BuilderPacket;
import com.hfr.schematic.Schematic;
import com.hfr.schematic.SchematicPronter;
import com.hfr.tileentity.machine.TileEntityMachineBase;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;

public class TileEntityMachineBuilder
extends TileEntityMachineBase {
    public Schematic preview;
    public int ox = 1;
    public int oz = 1;
    public int lock = -1;
    public static List<SchemOffer> offers = new ArrayList<SchemOffer>();

    public TileEntityMachineBuilder() {
        super(1);
    }

    @Override
    public String getName() {
        return "container.builder";
    }

    @Override
    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.preview != null) {
                if (this.ox > 1) {
                    this.ox = 1;
                }
                if (this.oz > 1) {
                    this.oz = 1;
                }
                if (this.ox < -this.preview.width) {
                    this.ox = -this.preview.width;
                }
                if (this.oz < -this.preview.length) {
                    this.oz = -this.preview.length;
                }
            } else {
                this.ox = 1;
                this.oz = 1;
            }
            PacketDispatcher.wrapper.sendToAllAround((IMessage)new BuilderPacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.ox, this.oz), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.field_76574_g, (double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, 150.0));
        }
    }

    public boolean doesIntersect() {
        return this.ox <= 0 && this.oz <= 0 && this.ox + this.preview.width > 0 && this.oz + this.preview.length > 0;
    }

    public void construct(Schematic schem) {
        int i = schem.value;
        if (this.slots[0] != null && this.slots[0].func_77973_b() == ModItems.wrench && this.slots[0].field_77994_a >= i) {
            this.func_70298_a(0, i);
            this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.buttonYes", 1.0f, 1.0f);
            SchematicPronter.pront(this.field_145850_b, this.field_145851_c + this.ox, this.field_145848_d, this.field_145849_e + this.oz, schem);
            this.preview = null;
            PacketDispatcher.wrapper.sendToAllAround((IMessage)new AuxGaugePacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, 0, 0), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.field_76574_g, (double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, 150.0));
        } else {
            this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.buttonNo", 1.0f, 1.0f);
        }
    }

    public void deconstruct(Schematic schem) {
        SchematicPronter.delet(this.field_145850_b, this.field_145851_c + this.ox, this.field_145848_d, this.field_145849_e + this.oz, schem);
        this.preview = null;
        PacketDispatcher.wrapper.sendToAllAround((IMessage)new AuxGaugePacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, 0, 0), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.field_76574_g, (double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, 150.0));
    }

    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntity.INFINITE_EXTENT_AABB;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }

    public static class SchemOffer {
        public String name;
        public int value;

        public SchemOffer(String name, int value) {
            this.name = name;
            this.value = value;
        }
    }
}

