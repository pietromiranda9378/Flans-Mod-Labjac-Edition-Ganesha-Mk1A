/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.IIcon
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package com.hfr.blocks.props;

import com.hfr.blocks.BlockDummyable;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class PropHesco
extends BlockDummyable {
    @SideOnly(value=Side.CLIENT)
    private IIcon hescoSide;
    @SideOnly(value=Side.CLIENT)
    private IIcon hescoTop;
    @SideOnly(value=Side.CLIENT)
    private IIcon hescoGreenSide;
    @SideOnly(value=Side.CLIENT)
    private IIcon hescoGreenTop;
    @SideOnly(value=Side.CLIENT)
    private IIcon hescoFloraSide;
    @SideOnly(value=Side.CLIENT)
    private IIcon hescoFloraTop;

    public PropHesco(Material mat) {
        super(mat);
    }

    public TileEntity func_149915_a(World world, int meta) {
        return null;
    }

    @Override
    public int[] getDimensions() {
        return new int[]{0, 0, 0, 0, 0, 0};
    }

    @Override
    public int getOffset() {
        return 0;
    }

    @Override
    public boolean func_149662_c() {
        return true;
    }

    @Override
    public boolean func_149686_d() {
        return true;
    }

    @Override
    public void func_149689_a(World world, int x, int y, int z, EntityLivingBase player, ItemStack itemStack) {
    }

    @Override
    public void func_149695_a(World world, int x, int y, int z, Block block) {
    }

    @Override
    public void func_149674_a(World world, int x, int y, int z, Random random) {
    }

    @SideOnly(value=Side.CLIENT)
    public void func_149651_a(IIconRegister iconRegister) {
        this.hescoSide = iconRegister.func_94245_a("hfr:hesco1");
        this.hescoTop = iconRegister.func_94245_a("hfr:hesco2");
        this.hescoGreenSide = iconRegister.func_94245_a("hfr:hescoGreen1");
        this.hescoGreenTop = iconRegister.func_94245_a("hfr:hescoGreen2");
        this.hescoFloraSide = iconRegister.func_94245_a("hfr:hescoflora1");
        this.hescoFloraTop = iconRegister.func_94245_a("hfr:hescoFlora2");
        this.field_149761_L = this.hescoSide;
    }

    @SideOnly(value=Side.CLIENT)
    public IIcon func_149691_a(int side, int meta) {
        int variant = meta & 0xF;
        if (variant == 1) {
            return side == 1 ? this.hescoGreenTop : this.hescoGreenSide;
        }
        if (variant == 2) {
            return side == 1 ? this.hescoFloraTop : this.hescoFloraSide;
        }
        return side == 1 ? this.hescoTop : this.hescoSide;
    }

    public void func_149666_a(Item item, CreativeTabs tab, List list) {
        list.add(new ItemStack(item, 1, 0));
        list.add(new ItemStack(item, 1, 1));
        list.add(new ItemStack(item, 1, 2));
    }

    public int func_149692_a(int metadata) {
        return metadata & 0xF;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public int func_149645_b() {
        return 10008;
    }

    public AxisAlignedBB func_149668_a(World world, int x, int y, int z) {
        return AxisAlignedBB.func_72330_a((double)x, (double)y, (double)z, (double)(x + 1), (double)(y + 1), (double)(z + 1));
    }

    public void func_149719_a(IBlockAccess world, int x, int y, int z) {
        this.func_149676_a(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }
}

