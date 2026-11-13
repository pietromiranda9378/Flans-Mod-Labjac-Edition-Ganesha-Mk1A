/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.item.ItemStack
 *  net.minecraftforge.client.IItemRenderer
 *  net.minecraftforge.client.IItemRenderer$ItemRenderType
 *  net.minecraftforge.client.IItemRenderer$ItemRendererHelper
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.item;

import com.hfr.items.ItemFlaregun;
import com.hfr.main.ResourceManager;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.IItemRenderer;
import org.lwjgl.opengl.GL11;

public class RenderFlaregun
implements IItemRenderer {
    public boolean handleRenderType(ItemStack item, IItemRenderer.ItemRenderType type) {
        return type != IItemRenderer.ItemRenderType.FIRST_PERSON_MAP;
    }

    public boolean shouldUseRenderHelper(IItemRenderer.ItemRenderType type, ItemStack item, IItemRenderer.ItemRendererHelper helper) {
        return helper == IItemRenderer.ItemRendererHelper.ENTITY_BOBBING || helper == IItemRenderer.ItemRendererHelper.ENTITY_ROTATION;
    }

    public void renderItem(IItemRenderer.ItemRenderType type, ItemStack item, Object ... data) {
        GL11.glPushMatrix();
        boolean open = ItemFlaregun.getState(item) == 1;
        switch (type) {
            case ENTITY: {
                GL11.glTranslatef((float)0.0f, (float)0.2f, (float)0.0f);
                GL11.glTranslatef((float)0.0f, (float)0.0f, (float)0.4f);
                GL11.glScalef((float)0.25f, (float)0.25f, (float)0.25f);
                break;
            }
            case EQUIPPED: {
                GL11.glTranslatef((float)0.5f, (float)0.2f, (float)0.45f);
                GL11.glRotatef((float)15.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                GL11.glRotatef((float)15.0f, (float)1.0f, (float)0.0f, (float)1.0f);
                GL11.glScalef((float)0.25f, (float)0.25f, (float)0.25f);
                break;
            }
            case EQUIPPED_FIRST_PERSON: {
                GL11.glTranslatef((float)1.0f, (float)0.6f, (float)0.0f);
                GL11.glRotatef((float)25.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                GL11.glRotatef((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                GL11.glScalef((float)0.25f, (float)0.25f, (float)0.25f);
                break;
            }
            case INVENTORY: {
                GL11.glScalef((float)3.0f, (float)3.0f, (float)3.0f);
                GL11.glRotatef((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                GL11.glRotatef((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                GL11.glTranslatef((float)0.0f, (float)-1.5f, (float)-2.0f);
                GL11.glRotatef((float)45.0f, (float)-1.0f, (float)0.0f, (float)0.0f);
                GL11.glScalef((float)-1.0f, (float)1.0f, (float)1.0f);
                break;
            }
        }
        if (type == IItemRenderer.ItemRenderType.INVENTORY) {
            GL11.glEnable((int)2896);
        }
        GL11.glShadeModel((int)7425);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ResourceManager.flaregun_tex);
        ResourceManager.flaregun.renderPart("Body");
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ResourceManager.flaregun_barrel_tex);
        if (open) {
            GL11.glRotatef((float)45.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        }
        ResourceManager.flaregun.renderPart("Barrel");
        GL11.glShadeModel((int)7424);
        if (type == IItemRenderer.ItemRenderType.INVENTORY) {
            GL11.glDisable((int)2896);
        }
        GL11.glPopMatrix();
    }
}

