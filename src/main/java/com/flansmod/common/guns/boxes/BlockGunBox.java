/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.common.registry.GameRegistry
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.IIcon
 *  net.minecraft.world.World
 */
package com.flansmod.common.guns.boxes;

import com.flansmod.common.FlansMod;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.boxes.GunBoxEntry;
import com.flansmod.common.guns.boxes.GunBoxType;
import com.flansmod.common.guns.boxes.GunPage;
import com.flansmod.common.types.InfoType;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

public class BlockGunBox
extends Block {
    public GunBoxType type;

    public BlockGunBox(GunBoxType t) throws Exception {
        super(Material.field_151575_d);
        this.func_149711_c(2.0f);
        this.func_149752_b(4.0f);
        this.type = t;
        this.func_149663_c(this.type.shortName);
        Block block = Block.func_149684_b((String)("flansmod:gunBox." + this.type.shortName));
        if (block != null) {
            throw new Exception("Caught an exception during block registration");
        }
        GameRegistry.registerBlock((Block)this, (String)("gunBox." + this.type.shortName));
        this.func_149647_a(FlansMod.tabFlanGuns);
        this.type.block = this;
        this.type.item = Item.func_150898_a((Block)this);
    }

    public void buyGun(InfoType item, InventoryPlayer inventory, GunBoxType type) {
        GunBoxEntry entry;
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            FlansMod.proxy.buyGun(type, item);
        }
        if ((entry = this.searchFor(item)) != null) {
            ItemStack stack;
            int j;
            boolean canBuy = true;
            for (ItemStack check : entry.requiredParts) {
                int numMatchingStuff = 0;
                for (j = 0; j < inventory.func_70302_i_(); ++j) {
                    stack = inventory.func_70301_a(j);
                    if (stack == null || stack.func_77973_b() != check.func_77973_b() || stack.func_77960_j() != check.func_77960_j()) continue;
                    numMatchingStuff += stack.field_77994_a;
                }
                if (numMatchingStuff >= check.field_77994_a) continue;
                canBuy = false;
            }
            if (canBuy) {
                for (ItemStack remove : entry.requiredParts) {
                    int amountLeft = remove.field_77994_a;
                    for (j = 0; j < inventory.func_70302_i_(); ++j) {
                        stack = inventory.func_70301_a(j);
                        if (amountLeft <= 0 || stack == null || stack.func_77973_b() != remove.func_77973_b() || stack.func_77960_j() != remove.func_77960_j()) continue;
                        amountLeft -= inventory.func_70298_a((int)j, (int)amountLeft).field_77994_a;
                    }
                }
                ItemStack gunStack = new ItemStack(entry.type.getItem());
                if (entry.type instanceof GunType) {
                    GunType gunType = (GunType)entry.type;
                    NBTTagCompound tags = new NBTTagCompound();
                    tags.func_74778_a("Paint", gunType.defaultPaintjob.iconName);
                    NBTTagList ammoTagsList = new NBTTagList();
                    for (int j2 = 0; j2 < gunType.numPrimaryAmmoItems; ++j2) {
                        ammoTagsList.func_74742_a((NBTBase)new NBTTagCompound());
                    }
                    tags.func_74782_a("ammo", (NBTBase)ammoTagsList);
                    gunStack.field_77990_d = tags;
                }
                if (!inventory.func_70441_a(gunStack)) {
                    inventory.field_70458_d.func_71019_a(gunStack, false);
                }
            }
        }
    }

    private GunBoxEntry searchFor(InfoType item) {
        for (GunPage page : this.type.gunPages) {
            for (GunBoxEntry entry : page.gunList) {
                if (entry.type == item) {
                    return entry;
                }
                if (entry.isAmmoNullOrEmpty()) continue;
                for (GunBoxEntry ammoEntry : entry.ammoEntryList) {
                    if (ammoEntry.type != item) continue;
                    return ammoEntry;
                }
            }
        }
        return null;
    }

    @SideOnly(value=Side.CLIENT)
    public IIcon func_149691_a(int side, int metadata) {
        if (this.type == null) {
            return null;
        }
        if (side == 1) {
            return this.type.top;
        }
        if (side == 0) {
            return this.type.bottom;
        }
        return this.type.side;
    }

    public boolean func_149727_a(World world, int i, int j, int k, EntityPlayer entityplayer, int par6, float par7, float par8, float par9) {
        if (entityplayer.func_70093_af()) {
            return false;
        }
        entityplayer.openGui((Object)FlansMod.INSTANCE, 5, world, i, j, k);
        return true;
    }

    public ArrayList<ItemStack> getDrops(World world, int x, int y, int z, int metadata, int fortune) {
        ArrayList<ItemStack> ret = new ArrayList<ItemStack>();
        ret.add(new ItemStack((Block)this, 1, 0));
        return ret;
    }

    public void func_149749_a(World world, int x, int y, int z, Block block, int metadata) {
        super.func_149749_a(world, x, y, z, block, metadata);
    }

    @SideOnly(value=Side.CLIENT)
    public void func_149651_a(IIconRegister register) {
        this.type.top = register.func_94245_a("FlansMod:" + this.type.topTexturePath);
        this.type.side = register.func_94245_a("FlansMod:" + this.type.sideTexturePath);
        this.type.bottom = register.func_94245_a("FlansMod:" + this.type.bottomTexturePath);
    }
}

