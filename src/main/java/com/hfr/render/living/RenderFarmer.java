/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.renderer.entity.RenderBiped
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.monster.EntityZombie
 *  net.minecraft.util.ResourceLocation
 */
package com.hfr.render.living;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.util.ResourceLocation;

public class RenderFarmer
extends RenderBiped {
    private static final ResourceLocation loc0 = new ResourceLocation("hfr", "textures/entity/european.png");
    private static final ResourceLocation loc1 = new ResourceLocation("hfr", "textures/entity/vietnamese.png");
    private static final ResourceLocation loc2 = new ResourceLocation("hfr", "textures/entity/african.png");

    public RenderFarmer() {
        super(new ModelBiped(0.0f), 0.0f);
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        int i = entity.func_70096_w().func_75679_c(16);
        if (i == 0) {
            return loc0;
        }
        if (i == 1) {
            return loc1;
        }
        return loc2;
    }

    protected void renderEquippedItems(EntityZombie p_77029_1_, float p_77029_2_) {
        super.func_77029_c((EntityLiving)p_77029_1_, p_77029_2_);
    }
}

