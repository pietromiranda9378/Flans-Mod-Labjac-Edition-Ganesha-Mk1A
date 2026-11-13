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
import com.hfr.util.ParserUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.IItemRenderer;
import org.lwjgl.opengl.GL11;

public class RenderPak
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
                GL11.glTranslatef((float)0.0f, (float)0.4f, (float)-0.3f);
                GL11.glTranslatef((float)0.0f, (float)0.0f, (float)0.4f);
                GL11.glScalef((float)0.5f, (float)0.5f, (float)0.5f);
                break;
            }
            case EQUIPPED: {
                GL11.glTranslatef((float)0.4f, (float)0.4f, (float)-0.1f);
                GL11.glRotatef((float)15.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                GL11.glRotatef((float)15.0f, (float)1.0f, (float)0.0f, (float)1.0f);
                GL11.glScalef((float)0.5f, (float)0.5f, (float)0.5f);
                break;
            }
            case EQUIPPED_FIRST_PERSON: {
                GL11.glTranslatef((float)1.0f, (float)0.4f, (float)0.0f);
                GL11.glRotatef((float)25.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                GL11.glRotatef((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                break;
            }
            case INVENTORY: {
                GL11.glScalef((float)2.5f, (float)2.5f, (float)2.5f);
                GL11.glRotatef((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                GL11.glRotatef((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                GL11.glTranslatef((float)0.0f, (float)-3.25f, (float)-3.0f);
                GL11.glRotatef((float)45.0f, (float)-1.0f, (float)0.0f, (float)0.0f);
                GL11.glScalef((float)-1.0f, (float)1.0f, (float)1.0f);
                break;
            }
        }
        if (type == IItemRenderer.ItemRenderType.INVENTORY) {
            GL11.glEnable((int)2896);
        }
        int color = 0;
        if (item.func_77942_o()) {
            color = ParserUtil.parseColor(item.func_77978_p().func_74779_i("color"));
        }
        GL11.glShadeModel((int)7425);
        GL11.glDisable((int)2884);
        if (color <= 0) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(ResourceManager.pakker_tex);
        } else {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(ResourceManager.pakker_grey_tex);
            int r = ((color & 0xFF0000) >> 16) / 2;
            int g = ((color & 0xFF00) >> 8) / 2;
            int b = (color & 0xFF) / 2;
            GL11.glColor3b((byte)((byte)r), (byte)((byte)g), (byte)((byte)b));
        }
        ResourceManager.pakker.renderAll();
        GL11.glColor3b((byte)127, (byte)127, (byte)127);
        GL11.glEnable((int)2884);
        GL11.glShadeModel((int)7424);
        if (type == IItemRenderer.ItemRenderType.INVENTORY) {
            GL11.glDisable((int)2896);
        }
        GL11.glPopMatrix();
    }
}

