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
 */
package com.hfr.packet.tile;

import com.hfr.tileentity.machine.TileEntityHydro;
import com.hfr.tileentity.machine.TileEntityMachineDerrick;
import com.hfr.tileentity.machine.TileEntityMachineEMP;
import com.hfr.tileentity.machine.TileEntityMachineRadar;
import com.hfr.tileentity.machine.TileEntityMachineRefinery;
import com.hfr.tileentity.weapon.TileEntityLaunchPad;
import com.hfr.tileentity.weapon.TileEntityRailgun;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;

public class AuxElectricityPacket
implements IMessage {
    int x;
    int y;
    int z;
    int charge;

    public AuxElectricityPacket() {
    }

    public AuxElectricityPacket(int x, int y, int z, int charge) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.charge = charge;
    }

    public void fromBytes(ByteBuf buf) {
        this.x = buf.readInt();
        this.y = buf.readInt();
        this.z = buf.readInt();
        this.charge = buf.readInt();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.x);
        buf.writeInt(this.y);
        buf.writeInt(this.z);
        buf.writeInt(this.charge);
    }

    public static class Handler
    implements IMessageHandler<AuxElectricityPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(AuxElectricityPacket m, MessageContext ctx) {
            try {
                TileEntity gen;
                TileEntity te = Minecraft.func_71410_x().field_71441_e.func_147438_o(m.x, m.y, m.z);
                if (te != null && te instanceof TileEntityMachineRadar) {
                    gen = (TileEntityMachineRadar)te;
                    gen.storage.setEnergyStored(m.charge);
                }
                if (te != null && te instanceof TileEntityLaunchPad) {
                    gen = (TileEntityLaunchPad)te;
                    gen.storage.setEnergyStored(m.charge);
                }
                if (te != null && te instanceof TileEntityMachineDerrick) {
                    gen = (TileEntityMachineDerrick)te;
                    gen.storage.setEnergyStored(m.charge);
                }
                if (te != null && te instanceof TileEntityMachineRefinery) {
                    gen = (TileEntityMachineRefinery)te;
                    gen.storage.setEnergyStored(m.charge);
                }
                if (te != null && te instanceof TileEntityRailgun) {
                    gen = (TileEntityRailgun)te;
                    gen.storage.setEnergyStored(m.charge);
                }
                if (te != null && te instanceof TileEntityHydro) {
                    gen = (TileEntityHydro)te;
                    gen.power = m.charge;
                }
                if (te != null && te instanceof TileEntityMachineEMP) {
                    gen = (TileEntityMachineEMP)te;
                    gen.storage.setEnergyStored(m.charge);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            return null;
        }
    }
}

