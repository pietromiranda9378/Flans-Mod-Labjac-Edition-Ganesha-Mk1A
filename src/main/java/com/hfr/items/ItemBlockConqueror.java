/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.MovingObjectPosition$MovingObjectType
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.BlockSnapshot
 *  net.minecraftforge.common.util.ForgeDirection
 *  net.minecraftforge.event.ForgeEventFactory
 */
package com.hfr.items;

import com.hfr.blocks.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraftforge.event.ForgeEventFactory;

public class ItemBlockConqueror
extends ItemBlock {
    public ItemBlockConqueror(Block p_i45328_1_) {
        super(p_i45328_1_);
    }

    public ItemStack func_77659_a(ItemStack p_77659_1_, World p_77659_2_, EntityPlayer p_77659_3_) {
        MovingObjectPosition movingobjectposition = this.func_77621_a(p_77659_2_, p_77659_3_, true);
        if (movingobjectposition == null) {
            return p_77659_1_;
        }
        if (movingobjectposition.field_72313_a == MovingObjectPosition.MovingObjectType.BLOCK) {
            int i = movingobjectposition.field_72311_b;
            int j = movingobjectposition.field_72312_c;
            int k = movingobjectposition.field_72309_d;
            if (!p_77659_2_.func_72962_a(p_77659_3_, i, j, k)) {
                return p_77659_1_;
            }
            if (!p_77659_3_.func_82247_a(i, j, k, movingobjectposition.field_72310_e, p_77659_1_)) {
                return p_77659_1_;
            }
            if (p_77659_2_.func_147439_a(i, j, k).func_149688_o() == Material.field_151586_h && p_77659_2_.func_72805_g(i, j, k) == 0 && p_77659_2_.func_147437_c(i, j + 1, k)) {
                BlockSnapshot blocksnapshot = BlockSnapshot.getBlockSnapshot((World)p_77659_2_, (int)i, (int)(j + 1), (int)k);
                p_77659_2_.func_147449_b(i, j + 1, k, ModBlocks.clowder_conquerer);
                if (ForgeEventFactory.onPlayerBlockPlace((EntityPlayer)p_77659_3_, (BlockSnapshot)blocksnapshot, (ForgeDirection)ForgeDirection.UP).isCanceled()) {
                    blocksnapshot.restore(true, false);
                    return p_77659_1_;
                }
                if (!p_77659_3_.field_71075_bZ.field_75098_d) {
                    --p_77659_1_.field_77994_a;
                }
            }
        }
        return p_77659_1_;
    }
}

