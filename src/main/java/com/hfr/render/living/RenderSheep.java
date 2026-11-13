/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.entity.RenderSheep
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.passive.EntitySheep
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.living;

import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderSheep
extends net.minecraft.client.renderer.entity.RenderSheep {
    private static final ResourceLocation furTextures = new ResourceLocation("hfr:textures/entity/fleece.png");
    private static final ResourceLocation sheepTextures = new ResourceLocation("hfr:textures/entity/sheep.png");

    public RenderSheep(ModelBase p_i1253_1_, ModelBase p_i1253_2_, float p_i1253_3_) {
        super(p_i1253_1_, p_i1253_2_, p_i1253_3_);
    }

    protected int func_77032_a(EntitySheep p_77032_1_, int p_77032_2_, float p_77032_3_) {
        if (p_77032_2_ == 0 && !p_77032_1_.func_70892_o()) {
            int j = p_77032_1_.func_70896_n();
            GL11.glColor3f((float)EntitySheep.field_70898_d[j][0], (float)EntitySheep.field_70898_d[j][1], (float)EntitySheep.field_70898_d[j][2]);
            this.func_110776_a(furTextures);
            return 1;
        }
        this.func_110776_a(sheepTextures);
        return -1;
    }

    protected ResourceLocation func_110775_a(Entity p_110775_1_) {
        return this.func_110775_a((EntitySheep)p_110775_1_);
    }

    protected ResourceLocation func_110775_a(EntitySheep p_110775_1_) {
        return sheepTextures;
    }
}

