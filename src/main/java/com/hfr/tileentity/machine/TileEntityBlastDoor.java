/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.NetworkRegistry$TargetPoint
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.IBlockAccess
 */
package com.hfr.tileentity.machine;

import com.hfr.blocks.ModBlocks;
import com.hfr.blocks.door.DummyBlockBlast;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.tile.TEVaultPacket;
import com.hfr.tileentity.machine.TileEntityDummy;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;

public class TileEntityBlastDoor
extends TileEntity {
    public boolean isOpening = false;
    public int state = 0;
    public long sysTime;
    private int timer = 0;
    public boolean redstoned = false;

    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntity.INFINITE_EXTENT_AABB;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }

    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.field_145850_b.func_72864_z(this.field_145851_c, this.field_145848_d, this.field_145849_e) || this.field_145850_b.func_72864_z(this.field_145851_c, this.field_145848_d + 6, this.field_145849_e)) {
                if (!this.redstoned) {
                    this.tryToggle();
                }
                this.redstoned = true;
            } else {
                this.redstoned = false;
            }
            if (this.state != 1) {
                this.timer = 0;
            } else {
                ++this.timer;
                if (this.isOpening) {
                    if (this.timer >= 0) {
                        this.removeDummy(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e);
                    }
                    if (this.timer >= 20) {
                        this.removeDummy(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e);
                    }
                    if (this.timer >= 40) {
                        this.removeDummy(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e);
                    }
                    if (this.timer >= 60) {
                        this.removeDummy(this.field_145851_c, this.field_145848_d + 4, this.field_145849_e);
                    }
                    if (this.timer >= 80) {
                        this.removeDummy(this.field_145851_c, this.field_145848_d + 5, this.field_145849_e);
                    }
                } else {
                    if (this.timer >= 20) {
                        this.placeDummy(this.field_145851_c, this.field_145848_d + 5, this.field_145849_e);
                    }
                    if (this.timer >= 40) {
                        this.placeDummy(this.field_145851_c, this.field_145848_d + 4, this.field_145849_e);
                    }
                    if (this.timer >= 60) {
                        this.placeDummy(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e);
                    }
                    if (this.timer >= 80) {
                        this.placeDummy(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e);
                    }
                    if (this.timer >= 100) {
                        this.placeDummy(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e);
                    }
                }
                if (this.timer >= 100) {
                    if (this.isOpening) {
                        this.finishOpen();
                    } else {
                        this.finishClose();
                    }
                }
            }
            PacketDispatcher.wrapper.sendToAllAround((IMessage)new TEVaultPacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.isOpening, this.state, 0L, 0), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.field_76574_g, (double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, 250.0));
        }
    }

    public void open() {
        if (this.state == 0) {
            PacketDispatcher.wrapper.sendToAllAround((IMessage)new TEVaultPacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.isOpening, this.state, 1L, 0), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.field_76574_g, (double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, 250.0));
            this.isOpening = true;
            this.state = 1;
            this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.reactorStart", 0.5f, 0.75f);
        }
    }

    public void finishOpen() {
        this.state = 2;
        this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.reactorStop", 0.5f, 1.0f);
    }

    public void close() {
        if (this.state == 2) {
            PacketDispatcher.wrapper.sendToAll((IMessage)new TEVaultPacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.isOpening, this.state, 1L, 0));
            this.isOpening = false;
            this.state = 1;
            this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.reactorStart", 0.5f, 0.75f);
        }
    }

    public void finishClose() {
        this.state = 0;
        this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.reactorStop", 0.5f, 1.0f);
    }

    public void openNeigh() {
        TileEntity te0 = this.field_145850_b.func_147438_o(this.field_145851_c + 1, this.field_145848_d, this.field_145849_e);
        TileEntity te1 = this.field_145850_b.func_147438_o(this.field_145851_c - 1, this.field_145848_d, this.field_145849_e);
        TileEntity te2 = this.field_145850_b.func_147438_o(this.field_145851_c, this.field_145848_d, this.field_145849_e + 1);
        TileEntity te3 = this.field_145850_b.func_147438_o(this.field_145851_c, this.field_145848_d, this.field_145849_e - 1);
        if (te0 instanceof TileEntityBlastDoor && ((TileEntityBlastDoor)te0).canOpen()) {
            ((TileEntityBlastDoor)te0).open();
            ((TileEntityBlastDoor)te0).openNeigh();
        }
        if (te1 instanceof TileEntityBlastDoor && ((TileEntityBlastDoor)te1).canOpen()) {
            ((TileEntityBlastDoor)te1).open();
            ((TileEntityBlastDoor)te1).openNeigh();
        }
        if (te2 instanceof TileEntityBlastDoor && ((TileEntityBlastDoor)te2).canOpen()) {
            ((TileEntityBlastDoor)te2).open();
            ((TileEntityBlastDoor)te2).openNeigh();
        }
        if (te3 instanceof TileEntityBlastDoor && ((TileEntityBlastDoor)te3).canOpen()) {
            ((TileEntityBlastDoor)te3).open();
            ((TileEntityBlastDoor)te3).openNeigh();
        }
    }

    public void closeNeigh() {
        TileEntity te0 = this.field_145850_b.func_147438_o(this.field_145851_c + 1, this.field_145848_d, this.field_145849_e);
        TileEntity te1 = this.field_145850_b.func_147438_o(this.field_145851_c - 1, this.field_145848_d, this.field_145849_e);
        TileEntity te2 = this.field_145850_b.func_147438_o(this.field_145851_c, this.field_145848_d, this.field_145849_e + 1);
        TileEntity te3 = this.field_145850_b.func_147438_o(this.field_145851_c, this.field_145848_d, this.field_145849_e - 1);
        if (te0 instanceof TileEntityBlastDoor && ((TileEntityBlastDoor)te0).canClose()) {
            ((TileEntityBlastDoor)te0).close();
            ((TileEntityBlastDoor)te0).closeNeigh();
        }
        if (te1 instanceof TileEntityBlastDoor && ((TileEntityBlastDoor)te1).canClose()) {
            ((TileEntityBlastDoor)te1).close();
            ((TileEntityBlastDoor)te1).closeNeigh();
        }
        if (te2 instanceof TileEntityBlastDoor && ((TileEntityBlastDoor)te2).canClose()) {
            ((TileEntityBlastDoor)te2).close();
            ((TileEntityBlastDoor)te2).closeNeigh();
        }
        if (te3 instanceof TileEntityBlastDoor && ((TileEntityBlastDoor)te3).canClose()) {
            ((TileEntityBlastDoor)te3).close();
            ((TileEntityBlastDoor)te3).closeNeigh();
        }
    }

    public boolean canOpen() {
        return this.state == 0;
    }

    public boolean canClose() {
        return this.state == 2;
    }

    public void tryToggle() {
        if (this.canOpen()) {
            this.open();
            this.openNeigh();
        } else if (this.canClose()) {
            this.close();
            this.closeNeigh();
        }
    }

    public boolean placeDummy(int x, int y, int z) {
        if (!this.field_145850_b.func_147439_a(x, y, z).isReplaceable((IBlockAccess)this.field_145850_b, x, y, z)) {
            return false;
        }
        this.field_145850_b.func_147449_b(x, y, z, ModBlocks.blast_door_dummy);
        TileEntity te = this.field_145850_b.func_147438_o(x, y, z);
        if (te instanceof TileEntityDummy) {
            TileEntityDummy dummy = (TileEntityDummy)te;
            dummy.targetX = this.field_145851_c;
            dummy.targetY = this.field_145848_d;
            dummy.targetZ = this.field_145849_e;
        }
        return true;
    }

    public void removeDummy(int x, int y, int z) {
        if (this.field_145850_b.func_147439_a(x, y, z) == ModBlocks.blast_door_dummy) {
            DummyBlockBlast.safeBreak = true;
            this.field_145850_b.func_147449_b(x, y, z, Blocks.field_150350_a);
            DummyBlockBlast.safeBreak = false;
        }
    }

    public void func_145839_a(NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.isOpening = nbt.func_74767_n("isOpening");
        this.state = nbt.func_74762_e("state");
        this.sysTime = nbt.func_74763_f("sysTime");
        this.timer = nbt.func_74762_e("timer");
        this.redstoned = nbt.func_74767_n("redstoned");
    }

    public void func_145841_b(NBTTagCompound nbt) {
        super.func_145841_b(nbt);
        nbt.func_74757_a("isOpening", this.isOpening);
        nbt.func_74768_a("state", this.state);
        nbt.func_74772_a("sysTime", this.sysTime);
        nbt.func_74768_a("timer", this.timer);
        nbt.func_74757_a("redstoned", this.redstoned);
    }
}

