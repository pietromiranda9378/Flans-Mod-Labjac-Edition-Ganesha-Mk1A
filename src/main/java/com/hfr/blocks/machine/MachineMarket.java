/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.internal.FMLNetworkHandler
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Items
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.IIcon
 *  net.minecraft.world.World
 */
package com.hfr.blocks.machine;

import com.hfr.data.MarketData;
import com.hfr.main.MainRegistry;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.tile.OfferPacket;
import cpw.mods.fml.common.network.internal.FMLNetworkHandler;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

public class MachineMarket
extends BlockContainer {
    @SideOnly(value=Side.CLIENT)
    private IIcon iconTop;
    @SideOnly(value=Side.CLIENT)
    private IIcon iconBottom;
    public static String name = "";

    @SideOnly(value=Side.CLIENT)
    public void func_149651_a(IIconRegister iconRegister) {
        this.iconTop = iconRegister.func_94245_a("hfr:market_top");
        this.iconBottom = iconRegister.func_94245_a("hfr:market_bottom");
        this.field_149761_L = iconRegister.func_94245_a("hfr:market_side");
    }

    @SideOnly(value=Side.CLIENT)
    public IIcon func_149691_a(int side, int metadata) {
        return side == 1 ? this.iconTop : (side == 0 ? this.iconBottom : this.field_149761_L);
    }

    public MachineMarket(Material p_i45386_1_) {
        super(p_i45386_1_);
    }

    public boolean func_149727_a(World world, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        if (!world.field_72995_K) {
            TileEntityMarket market = (TileEntityMarket)world.func_147438_o(x, y, z);
            if (market == null) {
                return false;
            }
            NBTTagCompound nbt = new NBTTagCompound();
            MarketData data = MarketData.getData(world);
            data.writeMarketFromName(nbt, market.name);
            PacketDispatcher.wrapper.sendTo((IMessage)new OfferPacket(market.name, nbt), (EntityPlayerMP)player);
            if (player.func_70694_bm() != null && player.func_70694_bm().func_77973_b() == Items.field_151057_cb && player.func_70694_bm().func_82837_s()) {
                market.name = player.func_70694_bm().func_82833_r();
                market.func_70296_d();
                return true;
            }
            return true;
        }
        if (!player.func_70093_af()) {
            FMLNetworkHandler.openGui((EntityPlayer)player, (Object)MainRegistry.instance, (int)11, (World)world, (int)x, (int)y, (int)z);
            return true;
        }
        return false;
    }

    public TileEntity func_149915_a(World p_149915_1_, int p_149915_2_) {
        return new TileEntityMarket();
    }

    public static class TileEntityMarket
    extends TileEntity {
        public String name = "";

        public void func_145839_a(NBTTagCompound nbt) {
            super.func_145839_a(nbt);
            this.name = nbt.func_74779_i("name");
        }

        public void func_145841_b(NBTTagCompound nbt) {
            super.func_145841_b(nbt);
            nbt.func_74778_a("name", this.name);
        }
    }
}

