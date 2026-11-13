/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.NetworkRegistry$TargetPoint
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.block.Block
 *  net.minecraft.entity.Entity
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.entity.logic;

import cofh.api.energy.IEnergyConnection;
import cofh.api.energy.IEnergyHandler;
import cofh.api.energy.IEnergyProvider;
import cofh.api.energy.IEnergyReceiver;
import cofh.api.energy.IEnergyStorage;
import com.hfr.main.MainRegistry;
import com.hfr.main.ReflectionEngine;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.effect.ParticleBurstPacket;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class EntityEMP
extends Entity {
    List<int[]> machines;
    int life = MainRegistry.empDuration;

    public EntityEMP(World p_i1582_1_) {
        super(p_i1582_1_);
    }

    public void func_70071_h_() {
        if (!this.field_70170_p.field_72995_K) {
            if (this.machines == null) {
                this.allocate();
            } else {
                this.shock();
            }
            if (this.field_70173_aa > this.life) {
                this.func_70106_y();
            }
        }
    }

    private void allocate() {
        this.machines = new ArrayList<int[]>();
        int radius = MainRegistry.empRadius;
        for (int x = -radius; x <= radius; ++x) {
            int x2 = (int)Math.pow(x, 2.0);
            for (int y = -radius; y <= radius; ++y) {
                int y2 = (int)Math.pow(y, 2.0);
                for (int z = -radius; z <= radius; ++z) {
                    int z2 = (int)Math.pow(z, 2.0);
                    if (!(Math.sqrt(x2 + y2 + z2) <= (double)radius)) continue;
                    this.add((int)this.field_70165_t + x, (int)this.field_70163_u + y, (int)this.field_70161_v + z);
                }
            }
        }
    }

    private void shock() {
        for (int i = 0; i < this.machines.size(); ++i) {
            this.emp(this.machines.get(i)[0], this.machines.get(i)[1], this.machines.get(i)[2]);
        }
    }

    private void add(int x, int y, int z) {
        TileEntity te = this.field_70170_p.func_147438_o(x, y, z);
        if (!MainRegistry.empSpecial && te != null && te instanceof IEnergyProvider) {
            this.machines.add(new int[]{x, y, z});
        }
        if (MainRegistry.empSpecial && te instanceof IEnergyProvider || te instanceof IEnergyReceiver || te instanceof IEnergyHandler || te instanceof IEnergyStorage || te instanceof IEnergyConnection) {
            this.machines.add(new int[]{x, y, z});
        }
    }

    private void emp(int x, int y, int z) {
        Block b = this.field_70170_p.func_147439_a(x, y, z);
        TileEntity te = this.field_70170_p.func_147438_o(x, y, z);
        boolean flag = false;
        if (te != null && te instanceof IEnergyHandler) {
            for (int i = 0; i < 10; ++i) {
                ((IEnergyHandler)te).extractEnergy(ForgeDirection.UP, ((IEnergyHandler)te).getEnergyStored(ForgeDirection.UP), false);
                ((IEnergyHandler)te).extractEnergy(ForgeDirection.DOWN, ((IEnergyHandler)te).getEnergyStored(ForgeDirection.DOWN), false);
                ((IEnergyHandler)te).extractEnergy(ForgeDirection.NORTH, ((IEnergyHandler)te).getEnergyStored(ForgeDirection.NORTH), false);
                ((IEnergyHandler)te).extractEnergy(ForgeDirection.SOUTH, ((IEnergyHandler)te).getEnergyStored(ForgeDirection.SOUTH), false);
                ((IEnergyHandler)te).extractEnergy(ForgeDirection.EAST, ((IEnergyHandler)te).getEnergyStored(ForgeDirection.EAST), false);
                ((IEnergyHandler)te).extractEnergy(ForgeDirection.WEST, ((IEnergyHandler)te).getEnergyStored(ForgeDirection.WEST), false);
            }
            flag = true;
        }
        if (MainRegistry.empSpecial && te != null) {
            ReflectionEngine.setDoubleToZero(te, "electricityStored");
            flag = true;
        }
        if (flag && this.field_70146_Z.nextInt(MainRegistry.empParticle) == 0) {
            PacketDispatcher.wrapper.sendToAllAround((IMessage)new ParticleBurstPacket(x, y, z, Block.func_149682_b((Block)Blocks.field_150399_cn), 3), new NetworkRegistry.TargetPoint(this.field_71093_bK, (double)x, (double)y, (double)z, 10.0));
        }
    }

    protected void func_70088_a() {
    }

    protected void func_70037_a(NBTTagCompound nbt) {
        this.field_70173_aa = nbt.func_74762_e("age");
    }

    protected void func_70014_b(NBTTagCompound nbt) {
        nbt.func_74768_a("age", this.field_70173_aa);
    }
}

