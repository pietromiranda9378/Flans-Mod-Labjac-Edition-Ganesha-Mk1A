/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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
import com.hfr.blocks.door.DummyBlockVault;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.tile.TEVaultPacket;
import com.hfr.tileentity.machine.TileEntityDummy;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;

public class TileEntityVaultDoor
extends TileEntity {
    public boolean isOpening = false;
    public int state = 0;
    public long sysTime;
    private int timer = 0;
    public int type;
    public boolean redstoned = false;
    public static final int maxTypes = 8;

    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntity.INFINITE_EXTENT_AABB;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }

    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            int y;
            if (this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 4, this.field_145849_e) != ModBlocks.vault_door_dummy) {
                this.field_145850_b.func_147480_a(this.field_145851_c, this.field_145848_d, this.field_145849_e, false);
                return;
            }
            boolean flagX = false;
            boolean flagZ = false;
            block0: for (int x = this.field_145851_c - 2; x <= this.field_145851_c + 2; ++x) {
                for (y = this.field_145848_d; y <= this.field_145848_d + 5; ++y) {
                    if (!this.field_145850_b.func_72864_z(x, y, this.field_145849_e)) continue;
                    flagX = true;
                    continue block0;
                }
            }
            block2: for (int z = this.field_145849_e - 2; z <= this.field_145849_e + 2; ++z) {
                for (y = this.field_145848_d; y <= this.field_145848_d + 5; ++y) {
                    if (!this.field_145850_b.func_72864_z(this.field_145851_c, y, z)) continue;
                    flagZ = true;
                    continue block2;
                }
            }
            if (this.field_145850_b.func_72805_g(this.field_145851_c, this.field_145848_d, this.field_145849_e) == 2 || this.field_145850_b.func_72805_g(this.field_145851_c, this.field_145848_d, this.field_145849_e) == 3) {
                if (flagX) {
                    if (!this.redstoned) {
                        this.tryToggle();
                    }
                    this.redstoned = true;
                } else {
                    this.redstoned = false;
                }
            }
            if (this.field_145850_b.func_72805_g(this.field_145851_c, this.field_145848_d, this.field_145849_e) == 4 || this.field_145850_b.func_72805_g(this.field_145851_c, this.field_145848_d, this.field_145849_e) == 5) {
                if (flagZ) {
                    if (!this.redstoned) {
                        this.tryToggle();
                    }
                    this.redstoned = true;
                } else {
                    this.redstoned = false;
                }
            }
            if (this.isOpening && this.state == 1) {
                if (this.timer == 0) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultScrapeNew", 1.0f, 1.0f);
                }
                if (this.timer == 45) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 55) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 65) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 75) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 85) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 95) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 105) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 115) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
            }
            if (!this.isOpening && this.state == 1) {
                if (this.timer == 0) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 10) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 20) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 30) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 40) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 50) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 60) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 70) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultThudNew", 1.0f, 1.0f);
                }
                if (this.timer == 80) {
                    this.field_145850_b.func_72908_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, "hfr:block.vaultScrapeNew", 1.0f, 1.0f);
                }
            }
            if (this.state != 1) {
                this.timer = 0;
            } else {
                ++this.timer;
                if (this.timer >= 120) {
                    if (this.isOpening) {
                        this.finishOpen();
                    } else {
                        this.finishClose();
                    }
                }
            }
            PacketDispatcher.wrapper.sendToAll((IMessage)new TEVaultPacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.isOpening, this.state, 0L, this.type));
        }
    }

    public void open() {
        if (this.state == 0) {
            PacketDispatcher.wrapper.sendToAll((IMessage)new TEVaultPacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.isOpening, this.state, 1L, this.type));
            this.isOpening = true;
            this.state = 1;
            this.openHatch();
        }
    }

    public void finishOpen() {
        this.state = 2;
    }

    public void close() {
        if (this.state == 2) {
            PacketDispatcher.wrapper.sendToAll((IMessage)new TEVaultPacket(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.isOpening, this.state, 1L, this.type));
            this.isOpening = false;
            this.state = 1;
            this.closeHatch();
        }
    }

    public void finishClose() {
        this.state = 0;
    }

    public boolean canOpen() {
        return this.state == 0;
    }

    public boolean canClose() {
        return this.state == 2 && this.isHatchFree();
    }

    public void tryToggle() {
        if (this.canOpen()) {
            this.open();
        } else if (this.canClose()) {
            this.close();
        }
    }

    public boolean placeDummy(int x, int y, int z) {
        if (!this.field_145850_b.func_147439_a(x, y, z).isReplaceable((IBlockAccess)this.field_145850_b, x, y, z)) {
            return false;
        }
        this.field_145850_b.func_147449_b(x, y, z, ModBlocks.vault_door_dummy);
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
        if (this.field_145850_b.func_147439_a(x, y, z) == ModBlocks.vault_door_dummy) {
            DummyBlockVault.safeBreak = true;
            this.field_145850_b.func_147449_b(x, y, z, Blocks.field_150350_a);
            DummyBlockVault.safeBreak = false;
        }
    }

    private boolean isHatchFree() {
        if (this.func_145832_p() == 2 || this.func_145832_p() == 3) {
            return this.checkNS();
        }
        if (this.func_145832_p() == 4 || this.func_145832_p() == 5) {
            return this.checkEW();
        }
        return true;
    }

    private void closeHatch() {
        if (this.func_145832_p() == 2 || this.func_145832_p() == 3) {
            this.fillNS();
        } else if (this.func_145832_p() == 4 || this.func_145832_p() == 5) {
            this.fillEW();
        }
    }

    private void openHatch() {
        if (this.func_145832_p() == 2 || this.func_145832_p() == 3) {
            this.removeNS();
        } else if (this.func_145832_p() == 4 || this.func_145832_p() == 5) {
            this.removeEW();
        }
    }

    private boolean checkNS() {
        return this.field_145850_b.func_147439_a(this.field_145851_c - 1, this.field_145848_d + 1, this.field_145849_e).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c - 1, this.field_145848_d + 1, this.field_145849_e) && this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c, this.field_145848_d + 1, this.field_145849_e) && this.field_145850_b.func_147439_a(this.field_145851_c + 1, this.field_145848_d + 1, this.field_145849_e).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c + 1, this.field_145848_d + 1, this.field_145849_e) && this.field_145850_b.func_147439_a(this.field_145851_c - 1, this.field_145848_d + 2, this.field_145849_e).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c - 1, this.field_145848_d + 2, this.field_145849_e) && this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c, this.field_145848_d + 2, this.field_145849_e) && this.field_145850_b.func_147439_a(this.field_145851_c + 1, this.field_145848_d + 2, this.field_145849_e).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c + 1, this.field_145848_d + 2, this.field_145849_e) && this.field_145850_b.func_147439_a(this.field_145851_c - 1, this.field_145848_d + 3, this.field_145849_e).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c - 1, this.field_145848_d + 3, this.field_145849_e) && this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c, this.field_145848_d + 3, this.field_145849_e) && this.field_145850_b.func_147439_a(this.field_145851_c + 1, this.field_145848_d + 3, this.field_145849_e).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c + 1, this.field_145848_d + 3, this.field_145849_e);
    }

    private boolean checkEW() {
        return this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e - 1).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c, this.field_145848_d + 1, this.field_145849_e - 1) && this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c, this.field_145848_d, this.field_145849_e) && this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e + 1).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c, this.field_145848_d + 1, this.field_145849_e + 1) && this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e - 1).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c, this.field_145848_d + 2, this.field_145849_e - 1) && this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c, this.field_145848_d + 2, this.field_145849_e) && this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e + 1).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c, this.field_145848_d + 2, this.field_145849_e + 1) && this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e - 1).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c, this.field_145848_d + 3, this.field_145849_e - 1) && this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c, this.field_145848_d + 3, this.field_145849_e) && this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e + 1).isReplaceable((IBlockAccess)this.field_145850_b, this.field_145851_c, this.field_145848_d + 3, this.field_145849_e + 1);
    }

    private void fillNS() {
        this.placeDummy(this.field_145851_c - 1, this.field_145848_d + 1, this.field_145849_e);
        this.placeDummy(this.field_145851_c - 1, this.field_145848_d + 2, this.field_145849_e);
        this.placeDummy(this.field_145851_c - 1, this.field_145848_d + 3, this.field_145849_e);
        this.placeDummy(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e);
        this.placeDummy(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e);
        this.placeDummy(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e);
        this.placeDummy(this.field_145851_c + 1, this.field_145848_d + 1, this.field_145849_e);
        this.placeDummy(this.field_145851_c + 1, this.field_145848_d + 2, this.field_145849_e);
        this.placeDummy(this.field_145851_c + 1, this.field_145848_d + 3, this.field_145849_e);
    }

    private void fillEW() {
        this.placeDummy(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e - 1);
        this.placeDummy(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e - 1);
        this.placeDummy(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e - 1);
        this.placeDummy(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e);
        this.placeDummy(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e);
        this.placeDummy(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e);
        this.placeDummy(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e + 1);
        this.placeDummy(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e + 1);
        this.placeDummy(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e + 1);
    }

    private void removeNS() {
        this.removeDummy(this.field_145851_c - 1, this.field_145848_d + 1, this.field_145849_e);
        this.removeDummy(this.field_145851_c - 1, this.field_145848_d + 2, this.field_145849_e);
        this.removeDummy(this.field_145851_c - 1, this.field_145848_d + 3, this.field_145849_e);
        this.removeDummy(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e);
        this.removeDummy(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e);
        this.removeDummy(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e);
        this.removeDummy(this.field_145851_c + 1, this.field_145848_d + 1, this.field_145849_e);
        this.removeDummy(this.field_145851_c + 1, this.field_145848_d + 2, this.field_145849_e);
        this.removeDummy(this.field_145851_c + 1, this.field_145848_d + 3, this.field_145849_e);
    }

    private void removeEW() {
        this.removeDummy(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e - 1);
        this.removeDummy(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e - 1);
        this.removeDummy(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e - 1);
        this.removeDummy(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e);
        this.removeDummy(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e);
        this.removeDummy(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e);
        this.removeDummy(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e + 1);
        this.removeDummy(this.field_145851_c, this.field_145848_d + 2, this.field_145849_e + 1);
        this.removeDummy(this.field_145851_c, this.field_145848_d + 3, this.field_145849_e + 1);
    }

    public void func_145839_a(NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.isOpening = nbt.func_74767_n("isOpening");
        this.state = nbt.func_74762_e("state");
        this.sysTime = nbt.func_74763_f("sysTime");
        this.timer = nbt.func_74762_e("timer");
        this.type = nbt.func_74762_e("type");
        this.redstoned = nbt.func_74767_n("redstoned");
    }

    public void func_145841_b(NBTTagCompound nbt) {
        super.func_145841_b(nbt);
        nbt.func_74757_a("isOpening", this.isOpening);
        nbt.func_74768_a("state", this.state);
        nbt.func_74772_a("sysTime", this.sysTime);
        nbt.func_74768_a("timer", this.timer);
        nbt.func_74768_a("type", this.type);
        nbt.func_74757_a("redstoned", this.redstoned);
    }
}

