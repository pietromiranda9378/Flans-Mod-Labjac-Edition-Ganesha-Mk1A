/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.tileentity.machine;

import com.hfr.blocks.ModBlocks;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.ForgeDirection;

public class TileEntityDuct
extends TileEntity {
    public ForgeDirection[] connections = new ForgeDirection[6];

    public void func_145845_h() {
        this.updateConnections();
    }

    public void updateConnections() {
        this.connections[0] = this.isConnectable(this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d + 1, this.field_145849_e)) ? ForgeDirection.UP : null;
        this.connections[1] = this.isConnectable(this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d - 1, this.field_145849_e)) ? ForgeDirection.DOWN : null;
        this.connections[2] = this.isConnectable(this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d, this.field_145849_e - 1)) ? ForgeDirection.NORTH : null;
        this.connections[3] = this.isConnectable(this.field_145850_b.func_147439_a(this.field_145851_c + 1, this.field_145848_d, this.field_145849_e)) ? ForgeDirection.EAST : null;
        this.connections[4] = this.isConnectable(this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d, this.field_145849_e + 1)) ? ForgeDirection.SOUTH : null;
        this.connections[5] = this.isConnectable(this.field_145850_b.func_147439_a(this.field_145851_c - 1, this.field_145848_d, this.field_145849_e)) ? ForgeDirection.WEST : null;
    }

    public boolean isConnectable(Block b) {
        if (this.func_145838_q() == ModBlocks.oil_duct) {
            return b == ModBlocks.oil_duct || b == ModBlocks.machine_tank || b == ModBlocks.machine_derrick || b == ModBlocks.machine_refinery;
        }
        return b == ModBlocks.gas_duct || b == ModBlocks.machine_tank || b == ModBlocks.machine_derrick;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
}

