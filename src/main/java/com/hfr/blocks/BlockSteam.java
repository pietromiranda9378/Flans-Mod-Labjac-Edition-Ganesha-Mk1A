/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 */
package com.hfr.blocks;

import com.hfr.blocks.ModBlocks;
import com.hfr.handler.FluidHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;

public class BlockSteam
extends Block {
    protected BlockSteam(Material p_i45394_1_) {
        super(p_i45394_1_);
    }

    @SideOnly(value=Side.CLIENT)
    public void func_149651_a(IIconRegister reg) {
        if (this == ModBlocks.steam) {
            this.field_149761_L = reg.func_94245_a("hfr:steam_still");
            FluidHandler.STEAM.setStillIcon(reg.func_94245_a("hfr:steam_still"));
            FluidHandler.STEAM.setFlowingIcon(reg.func_94245_a("hfr:steam_flow"));
        }
        if (this == ModBlocks.oil) {
            this.field_149761_L = reg.func_94245_a("hfr:oil_still");
            FluidHandler.OIL.setStillIcon(reg.func_94245_a("hfr:oil_still"));
            FluidHandler.OIL.setFlowingIcon(reg.func_94245_a("hfr:oil_flow"));
        }
        if (this == ModBlocks.gas) {
            this.field_149761_L = reg.func_94245_a("hfr:gas_still");
            FluidHandler.GAS.setStillIcon(reg.func_94245_a("hfr:gas_still"));
            FluidHandler.GAS.setFlowingIcon(reg.func_94245_a("hfr:gas_flow"));
        }
        if (this == ModBlocks.petroil) {
            this.field_149761_L = reg.func_94245_a("hfr:petroil_still");
            FluidHandler.PETROIL.setStillIcon(reg.func_94245_a("hfr:petroil_still"));
            FluidHandler.PETROIL.setFlowingIcon(reg.func_94245_a("hfr:petroil_flow"));
        }
        if (this == ModBlocks.diesel) {
            this.field_149761_L = reg.func_94245_a("hfr:diesel_still");
            FluidHandler.DIESEL.setStillIcon(reg.func_94245_a("hfr:diesel_still"));
            FluidHandler.DIESEL.setFlowingIcon(reg.func_94245_a("hfr:diesel_flow"));
        }
        if (this == ModBlocks.kerosene) {
            this.field_149761_L = reg.func_94245_a("hfr:kerosene_still");
            FluidHandler.KEROSENE.setStillIcon(reg.func_94245_a("hfr:kerosene_still"));
            FluidHandler.KEROSENE.setFlowingIcon(reg.func_94245_a("hfr:kerosene_flow"));
        }
        if (this == ModBlocks.petroleum) {
            this.field_149761_L = reg.func_94245_a("hfr:petroleum_still");
            FluidHandler.PETROLEUM.setStillIcon(reg.func_94245_a("hfr:petroleum_still"));
            FluidHandler.PETROLEUM.setFlowingIcon(reg.func_94245_a("hfr:petroleum_flow"));
        }
    }
}

