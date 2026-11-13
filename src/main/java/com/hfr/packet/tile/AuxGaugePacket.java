/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.common.network.simpleimpl.IMessageHandler
 *  cpw.mods.fml.common.network.simpleimpl.MessageContext
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.client.Minecraft
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.Vec3
 */
package com.hfr.packet.tile;

import com.hfr.main.MainRegistry;
import com.hfr.tileentity.machine.TileEntityMachineBase;
import com.hfr.tileentity.machine.TileEntityMachineBuilder;
import com.hfr.tileentity.machine.TileEntityMachineDerrick;
import com.hfr.tileentity.machine.TileEntityMachineNet;
import com.hfr.tileentity.machine.TileEntityMachineRefinery;
import com.hfr.tileentity.machine.TileEntityTank;
import com.hfr.tileentity.weapon.TileEntityNaval;
import com.hfr.tileentity.weapon.TileEntityRailgun;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Vec3;

public class AuxGaugePacket
implements IMessage {
    int x;
    int y;
    int z;
    int value;
    int meta;

    public AuxGaugePacket() {
    }

    public AuxGaugePacket(int x, int y, int z, int value, int meta) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.value = value;
        this.meta = meta;
    }

    public void fromBytes(ByteBuf buf) {
        this.x = buf.readInt();
        this.y = buf.readInt();
        this.z = buf.readInt();
        this.value = buf.readInt();
        this.meta = buf.readInt();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.x);
        buf.writeInt(this.y);
        buf.writeInt(this.z);
        buf.writeInt(this.value);
        buf.writeInt(this.meta);
    }

    public static class Handler
    implements IMessageHandler<AuxGaugePacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(AuxGaugePacket m, MessageContext ctx) {
            try {
                TileEntity gen;
                TileEntity te = Minecraft.func_71410_x().field_71441_e.func_147438_o(m.x, m.y, m.z);
                if (te != null && te instanceof TileEntityMachineDerrick) {
                    gen = (TileEntityMachineDerrick)te;
                    if (m.meta == 0) {
                        gen.oil = m.value;
                    }
                    if (m.meta == 1) {
                        gen.gas = m.value;
                    }
                }
                if (te != null && te instanceof TileEntityMachineRefinery) {
                    gen = (TileEntityMachineRefinery)te;
                    if (m.meta == 0) {
                        ((TileEntityMachineRefinery)gen).oil = m.value;
                    }
                    if (m.meta == 1) {
                        ((TileEntityMachineRefinery)gen).heavy = m.value;
                    }
                    if (m.meta == 2) {
                        ((TileEntityMachineRefinery)gen).naph = m.value;
                    }
                    if (m.meta == 3) {
                        ((TileEntityMachineRefinery)gen).light = m.value;
                    }
                    if (m.meta == 4) {
                        ((TileEntityMachineRefinery)gen).petro = m.value;
                    }
                }
                if (te != null && te instanceof TileEntityTank) {
                    gen = (TileEntityTank)te;
                    if (m.meta == 0) {
                        ((TileEntityTank)gen).fill = m.value;
                    }
                    if (m.meta == 1) {
                        ((TileEntityTank)gen).type = m.value;
                    }
                }
                if (te != null && te instanceof TileEntityRailgun) {
                    gen = (TileEntityRailgun)te;
                    if (m.meta == 0) {
                        Vec3 vec = Vec3.func_72443_a((double)5.5, (double)0.0, (double)0.0);
                        vec.func_72446_c((float)((double)((TileEntityRailgun)gen).pitch * Math.PI / 180.0));
                        vec.func_72442_b((float)((double)((TileEntityRailgun)gen).yaw * Math.PI / 180.0));
                        double fX = (double)((TileEntityRailgun)gen).field_145851_c + 0.5 + vec.field_72450_a;
                        double fY = (double)(((TileEntityRailgun)gen).field_145848_d + 1) + vec.field_72448_b;
                        double fZ = (double)((TileEntityRailgun)gen).field_145849_e + 0.5 + vec.field_72449_c;
                        MainRegistry.proxy.spawnSFX(gen.func_145831_w(), fX, fY, fZ, 0, vec.func_72432_b());
                    }
                }
                if (te != null && te instanceof TileEntityNaval) {
                    gen = (TileEntityNaval)te;
                    if (m.meta == 0) {
                        ((TileEntityNaval)gen).powder = m.value;
                    }
                }
                if (te != null && te instanceof TileEntityMachineNet) {
                    gen = (TileEntityMachineNet)te;
                    boolean bl = ((TileEntityMachineNet)gen).isJammed = m.value == 1;
                }
                if (te != null && te instanceof TileEntityMachineBuilder) {
                    gen = (TileEntityMachineBuilder)te;
                    ((TileEntityMachineBuilder)gen).preview = null;
                }
                if (te instanceof TileEntityMachineBase) {
                    ((TileEntityMachineBase)te).processGauge(m.value, m.meta);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            return null;
        }
    }
}

