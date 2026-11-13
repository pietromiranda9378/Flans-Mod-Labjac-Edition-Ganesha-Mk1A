/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.renderer.entity.RenderBiped
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 */
package com.flansmod.client.model;

import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.common.entity.EntityFlansBot;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class RenderFlansBot
extends RenderBiped {
    private static final ResourceLocation SURVIVOR_SKIN = new ResourceLocation("flansmod", "skins/Survivor.png");

    public RenderFlansBot(ModelBiped model, float shadowSize) {
        super(model, shadowSize);
    }

    protected void func_82420_a(EntityLiving entity, ItemStack heldItem) {
        ModelBiped model = this.field_77071_a;
        ItemStack itemstack = ((EntityFlansBot)entity).func_71124_b(0);
        model.field_78120_m = itemstack != null ? 1 : 0;
        model.field_78118_o = false;
        if (itemstack != null) {
            EnumAction enumaction = itemstack.func_77975_n();
            if (enumaction == EnumAction.block) {
                model.field_78120_m = 3;
            } else if (enumaction == EnumAction.bow) {
                model.field_78118_o = true;
            }
        }
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        if (FlansModResourceHandler.getTexture(((EntityFlansBot)entity).type) != null) {
            return FlansModResourceHandler.getTexture(((EntityFlansBot)entity).type);
        }
        return SURVIVOR_SKIN;
    }
}

