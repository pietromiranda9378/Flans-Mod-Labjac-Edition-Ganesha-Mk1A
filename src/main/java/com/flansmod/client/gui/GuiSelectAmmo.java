/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.entity.RenderItem
 *  net.minecraft.item.ItemStack
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.gui;

import com.flansmod.client.FlansModClient;
import com.flansmod.common.FlansMod;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.ItemShootable;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.network.PacketSetPreferredAmmo;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.item.ItemStack;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

@SideOnly(value=Side.CLIENT)
public class GuiSelectAmmo
extends GuiScreen {
    protected int xSize = 256;
    protected int ySize = 256;
    protected int guiLeft;
    protected int guiTop;
    protected int guiTop2;
    ArrayList<ShootableType> ammoForThisGun = new ArrayList();
    private static final RenderItem itemRenderer = new RenderItem();

    public void func_73866_w_() {
        ItemGun itemGun;
        this.guiLeft = 2;
        this.guiTop = (this.field_146295_m - this.ySize) / 2;
        this.guiTop2 = 10;
        this.field_146292_n.clear();
        if (this.field_146297_k.field_71439_g.func_70694_bm() != null && this.field_146297_k.field_71439_g.func_70694_bm().func_77973_b() instanceof ItemGun) {
            itemGun = (ItemGun)this.field_146297_k.field_71439_g.func_70694_bm().func_77973_b();
            for (ShootableType shootableType : itemGun.type.ammo) {
                this.ammoForThisGun.add(shootableType);
            }
            for (int i = 0; i < this.ammoForThisGun.size(); ++i) {
                int x = i > 5 ? 70 : 20;
                int y = i > 5 ? i - 6 : i;
                this.field_146292_n.add(new GuiButton(i + 1, this.guiLeft + x, this.guiTop2 + 10 + (y + 1) * 30, 20, 20, String.valueOf(i + 1)));
            }
        }
        if (this.field_146297_k.field_71439_g.func_70694_bm() != null && this.field_146297_k.field_71439_g.func_70694_bm().func_77973_b() instanceof ItemGun) {
            itemGun = (ItemGun)this.field_146297_k.field_71439_g.func_70694_bm().func_77973_b();
            for (ShootableType shootableType : this.ammoForThisGun) {
                if (!shootableType.shortName.equals(itemGun.getPreferredAmmoStack(this.field_146297_k.field_71439_g.func_70694_bm()))) continue;
                GuiButton button = (GuiButton)this.field_146292_n.get(this.ammoForThisGun.indexOf(shootableType));
                button.field_146124_l = false;
            }
        }
        Keyboard.enableRepeatEvents((boolean)true);
    }

    public void func_146281_b() {
        Keyboard.enableRepeatEvents((boolean)false);
    }

    public void func_73876_c() {
    }

    public void func_146284_a(GuiButton btn) {
        if (btn.field_146124_l) {
            FlansMod.getPacketHandler().sendToServer(new PacketSetPreferredAmmo(this.ammoForThisGun.get((int)(btn.field_146127_k - 1)).shortName));
            for (Object obj : this.field_146292_n) {
                GuiButton button = (GuiButton)obj;
                button.field_146124_l = true;
            }
            btn.field_146124_l = false;
        }
    }

    public boolean func_73868_f() {
        return false;
    }

    public void func_73863_a(int mouseX, int mouseY, float parTick) {
        ArrayList<ammoForRender> ammoList = new ArrayList<ammoForRender>();
        int bullets_counter = 0;
        for (ShootableType shootableType : this.ammoForThisGun) {
            for (ItemStack itemStack : this.field_146297_k.field_71439_g.field_71071_by.field_70462_a) {
                if (itemStack == null || !(itemStack.func_77973_b() instanceof ItemShootable)) continue;
                ItemShootable itemShootable = (ItemShootable)itemStack.func_77973_b();
                bullets_counter += itemStack.func_77960_j();
            }
            ammoList.add(new ammoForRender(shootableType, bullets_counter));
            bullets_counter = 0;
        }
        super.func_73863_a(mouseX, mouseY, parTick);
        RenderHelper.func_74520_c();
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glEnable((int)2977);
        for (int i = 0; i < this.ammoForThisGun.size(); ++i) {
            int x = i > 5 ? 95 : 45;
            int y = i > 5 ? i - 6 : i;
            this.drawSlotInventory(Minecraft.func_71410_x().field_71466_p, new ItemStack(this.ammoForThisGun.get((int)i).item), this.guiLeft + x, this.guiTop2 + 10 + (y + 1) * 30);
        }
        GL11.glDisable((int)3042);
        RenderHelper.func_74518_a();
    }

    private void drawSlotInventory(FontRenderer fontRenderer, ItemStack itemstack, int i, int j) {
        if (itemstack == null || itemstack.func_77973_b() == null) {
            return;
        }
        itemRenderer.func_77015_a(fontRenderer, FlansModClient.minecraft.field_71446_o, itemstack, i, j);
        itemRenderer.func_77021_b(fontRenderer, FlansModClient.minecraft.field_71446_o, itemstack, i, j);
    }

    private static class ammoForRender {
        public ShootableType shootableType;
        public int numOfBullets;

        public ammoForRender(ShootableType st, int bc) {
            this.shootableType = st;
            this.numOfBullets = bc;
        }
    }
}

