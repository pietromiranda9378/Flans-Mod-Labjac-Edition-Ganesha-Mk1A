/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.internal.FMLNetworkHandler
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.World
 */
package com.hfr.blocks.clowder;

import com.hfr.clowder.Clowder;
import com.hfr.clowder.ClowderTerritory;
import com.hfr.main.MainRegistry;
import com.hfr.tileentity.clowder.TileEntityFlag;
import cpw.mods.fml.common.network.internal.FMLNetworkHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class Flag
extends BlockContainer {
    public Flag(Material p_i45386_1_) {
        super(p_i45386_1_);
    }

    public TileEntity func_149915_a(World p_149915_1_, int p_149915_2_) {
        return new TileEntityFlag();
    }

    public int func_149645_b() {
        return -1;
    }

    public boolean func_149662_c() {
        return false;
    }

    public boolean func_149686_d() {
        return false;
    }

    public boolean func_149727_a(World world, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        if (!player.func_70093_af()) {
            FMLNetworkHandler.openGui((EntityPlayer)player, (Object)MainRegistry.instance, (int)17, (World)world, (int)x, (int)y, (int)z);
            return true;
        }
        return true;
    }

    public void func_149689_a(World world, int x, int y, int z, EntityLivingBase player, ItemStack itemStack) {
        int i = MathHelper.func_76128_c((double)((double)(player.field_70177_z * 4.0f / 360.0f) + 0.5)) & 3;
        if (i == 0) {
            world.func_72921_c(x, y, z, 2, 2);
        }
        if (i == 1) {
            world.func_72921_c(x, y, z, 5, 2);
        }
        if (i == 2) {
            world.func_72921_c(x, y, z, 3, 2);
        }
        if (i == 3) {
            world.func_72921_c(x, y, z, 4, 2);
        }
        if (player instanceof EntityPlayer && !world.field_72995_K) {
            TileEntityFlag flag = (TileEntityFlag)world.func_147438_o(x, y, z);
            Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
            if (clowder != null && flag.canSeeSky()) {
                flag.setOwner(clowder);
                flag.setMode(3);
                flag.isClaimed = true;
                flag.generateClaim();
            } else {
                flag.height = 0.0f;
                ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "You won't be able to raise this flag. This may be due to:"));
                ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "-The flag lacking a solid 5x5 block foundation"));
                ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "-The flag's foundation not having sky access"));
                ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "-You not being in any faction"));
                ((EntityPlayer)player).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "-The flag being below Y:45 or above Y:100"));
            }
            flag.func_70296_d();
        }
        super.func_149689_a(world, x, y, z, player, itemStack);
    }

    public void func_149749_a(World world, int x, int y, int z, Block b, int i) {
        ClowderTerritory.Ownership owner = ClowderTerritory.getOwnerFromInts(x, z);
        if (owner != null && owner.zone == ClowderTerritory.Zone.FACTION) {
            TileEntityFlag flag = (TileEntityFlag)world.func_147438_o(x, y, z);
            if (flag.owner != null) {
                flag.setOwner(null);
            }
        }
        super.func_149749_a(world, x, y, z, b, i);
    }
}

