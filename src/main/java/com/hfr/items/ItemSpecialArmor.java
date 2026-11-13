/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemArmor$ArmorMaterial
 *  net.minecraft.item.ItemStack
 */
package com.hfr.items;

import com.hfr.items.ModItems;
import com.hfr.render.model.ModelBoots;
import com.hfr.render.model.ModelGraphene;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class ItemSpecialArmor
extends ItemArmor {
    @SideOnly(value=Side.CLIENT)
    private ModelGraphene model;
    @SideOnly(value=Side.CLIENT)
    private ModelBoots boots;

    public ItemSpecialArmor(ItemArmor.ArmorMaterial armorMaterial, int renderIndex, int armorType) {
        super(armorMaterial, renderIndex, armorType);
        this.func_77656_e(0);
    }

    public boolean isValidArmor(ItemStack stack, int armorType, Entity entity) {
        return armorType == this.field_77881_a;
    }

    @SideOnly(value=Side.CLIENT)
    public ModelBiped getArmorModel(EntityLivingBase entityLiving, ItemStack itemStack, int armorSlot) {
        if (this == ModItems.graphene_vest) {
            if (this.model == null) {
                this.model = new ModelGraphene();
            }
            return this.model;
        }
        if (this == ModItems.lead_boots) {
            if (this.boots == null) {
                this.boots = new ModelBoots();
            }
            return this.boots;
        }
        return null;
    }

    public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
        if (this == ModItems.graphene_vest) {
            return "hfr:textures/armor/graphene_model.png";
        }
        if (this == ModItems.lead_boots) {
            return "hfr:textures/armor/lead_boots.png";
        }
        return null;
    }
}

