/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.entity.RenderCow
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.ResourceLocation
 */
package com.hfr.render.living;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderCow;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderPig
extends RenderCow {
    private static final ResourceLocation pigTextures = new ResourceLocation("hfr:textures/entity/pig.png");

    public RenderPig(ModelBase p_i1253_1_, float p_i1253_2_) {
        super(p_i1253_1_, p_i1253_2_);
    }

    protected ResourceLocation func_110775_a(Entity p_110775_1_) {
        return pigTextures;
    }
}

