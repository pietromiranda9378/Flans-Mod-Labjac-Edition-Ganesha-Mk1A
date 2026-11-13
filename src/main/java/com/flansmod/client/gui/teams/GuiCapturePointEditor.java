/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiTextField
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.gui.teams;

import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketCapturePointEdit;
import java.util.Arrays;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class GuiCapturePointEditor
extends GuiScreen {
    private static final ResourceLocation texture = new ResourceLocation("flansmod", "gui/baseEdit.png");
    private static final char[] SYMBOLS = new char[]{'A', 'B', 'C', 'D', 'E'};
    private static final int MAP_BUTTONS_PER_PAGE = 4;
    private int guiOriginX;
    private int guiOriginY;
    private GuiTextField nameEntryField;
    private GuiTextField radiusEntryField;
    private GuiButton[] symbolButtons;
    private GuiButton[] mapButtons;
    private GuiButton leftButton;
    private GuiButton rightButton;
    private int mapsPage;
    public PacketCapturePointEdit packet;

    public GuiCapturePointEditor(PacketCapturePointEdit packet) {
        this.packet = packet;
    }

    public void func_73866_w_() {
        int i;
        super.func_73866_w_();
        this.field_146292_n.clear();
        Keyboard.enableRepeatEvents((boolean)true);
        this.nameEntryField = new GuiTextField(this.field_146289_q, this.field_146294_l / 2 - 128 + 70, this.field_146295_m / 2 - 94 + 24, 179, this.field_146289_q.field_78288_b);
        this.nameEntryField.func_146203_f(60);
        this.nameEntryField.func_146185_a(true);
        this.nameEntryField.func_146189_e(true);
        this.nameEntryField.func_146195_b(true);
        this.nameEntryField.func_146193_g(0xFFFFFF);
        this.nameEntryField.func_146180_a(this.packet.pointName);
        this.radiusEntryField = new GuiTextField(this.field_146289_q, this.field_146294_l / 2 - 128 + 70, this.field_146295_m / 2 - 94 + 64, 50, this.field_146289_q.field_78288_b);
        this.radiusEntryField.func_146203_f(3);
        this.radiusEntryField.func_146185_a(true);
        this.radiusEntryField.func_146189_e(true);
        this.radiusEntryField.func_146193_g(0xFFFFFF);
        this.radiusEntryField.func_146180_a(String.valueOf(this.packet.captureRadius));
        this.symbolButtons = new GuiButton[SYMBOLS.length];
        for (i = 0; i < SYMBOLS.length; ++i) {
            this.symbolButtons[i] = new GuiButton(i, this.field_146294_l / 2 - 128 + 6 + 50 * i, this.field_146295_m / 2 - 94 + 42, 46, 20, String.valueOf(SYMBOLS[i]));
        }
        this.field_146292_n.addAll(Arrays.asList(this.symbolButtons));
        this.mapButtons = new GuiButton[4];
        for (i = 0; i < 4; ++i) {
            this.mapButtons[i] = new GuiButton(5 + i, this.field_146294_l / 2 - 128 + 28, this.field_146295_m / 2 - 94 + 91 + 22 * i, 200, 20, "Map " + (i + 1));
            this.field_146292_n.add(this.mapButtons[i]);
        }
        this.leftButton = new GuiButton(10, this.field_146294_l / 2 - 128 + 6, this.field_146295_m / 2 - 94 + 135, 20, 20, "<");
        this.rightButton = new GuiButton(11, this.field_146294_l / 2 + 128 - 26, this.field_146295_m / 2 - 94 + 135, 20, 20, ">");
        this.field_146292_n.add(this.leftButton);
        this.field_146292_n.add(this.rightButton);
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        ScaledResolution scaledresolution = new ScaledResolution(this.field_146297_k, this.field_146297_k.field_71443_c, this.field_146297_k.field_71440_d);
        int width = scaledresolution.func_78326_a();
        int height = scaledresolution.func_78328_b();
        FontRenderer fontrenderer = this.field_146297_k.field_71466_p;
        this.func_146276_q_();
        GL11.glEnable((int)3042);
        this.field_146297_k.field_71446_o.func_110577_a(texture);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.guiOriginX = width / 2 - 128;
        this.guiOriginY = height / 2 - 94;
        this.func_73729_b(this.guiOriginX, this.guiOriginY, 0, 0, 256, 189);
        this.func_73731_b(fontrenderer, "Capture Point", this.guiOriginX + 6, this.guiOriginY + 6, 0xFFFFFF);
        this.func_73731_b(fontrenderer, "Name : ", this.guiOriginX + 6, this.guiOriginY + 24, 0xFFFFFF);
        this.func_73731_b(fontrenderer, "Symbol", this.guiOriginX + 6, this.guiOriginY + 34, 0xFFFFFF);
        this.func_73731_b(fontrenderer, "Radius : ", this.guiOriginX + 6, this.guiOriginY + 64, 0xFFFFFF);
        this.func_73731_b(fontrenderer, "Map", this.guiOriginX + 6, this.guiOriginY + 80, 0xFFFFFF);
        this.nameEntryField.func_146194_f();
        this.radiusEntryField.func_146194_f();
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }

    protected void func_146284_a(GuiButton button) {
        if (button.field_146127_k >= 0 && button.field_146127_k < SYMBOLS.length) {
            this.packet.symbol = String.valueOf(SYMBOLS[button.field_146127_k]);
        } else if (button.field_146127_k >= 5 && button.field_146127_k < 9) {
            this.packet.mapID = this.mapsPage * 4 + button.field_146127_k - 5;
        } else if (button.field_146127_k == 10) {
            --this.mapsPage;
        } else if (button.field_146127_k == 11) {
            ++this.mapsPage;
        }
    }

    public void func_73876_c() {
        int i;
        for (i = 0; i < SYMBOLS.length; ++i) {
            this.symbolButtons[i].field_146124_l = this.packet.symbol == null || this.packet.symbol.length() == 0 || this.packet.symbol.charAt(0) != SYMBOLS[i];
        }
        for (i = 0; i < 4; ++i) {
            boolean bl = this.mapButtons[i].field_146125_m = this.packet.maps.length > i + this.mapsPage * 4;
            if (!this.mapButtons[i].field_146125_m) continue;
            this.mapButtons[i].field_146126_j = this.packet.maps[i + this.mapsPage * 4];
            this.mapButtons[i].field_146124_l = i + this.mapsPage * 4 != this.packet.mapID;
        }
        this.rightButton.field_146125_m = this.packet.maps.length > (this.mapsPage + 1) * 4;
        this.leftButton.field_146125_m = this.mapsPage > 0;
        this.nameEntryField.func_146178_a();
        this.radiusEntryField.func_146178_a();
    }

    protected void func_73864_a(int mouseX, int mouseY, int button) {
        super.func_73864_a(mouseX, mouseY, button);
        this.nameEntryField.func_146192_a(mouseX, mouseY, button);
        this.radiusEntryField.func_146192_a(mouseX, mouseY, button);
    }

    protected void func_73869_a(char character, int key) {
        super.func_73869_a(character, key);
        this.nameEntryField.func_146201_a(character, key);
        if (character >= '0' && character <= '9' || key == 14 || key == 211 || key == 203 || key == 205) {
            this.radiusEntryField.func_146201_a(character, key);
        }
    }

    public void func_146281_b() {
        super.func_146281_b();
        this.packet.pointName = this.nameEntryField.func_146179_b();
        try {
            this.packet.captureRadius = Integer.parseInt(this.radiusEntryField.func_146179_b());
        }
        catch (NumberFormatException e) {
            this.packet.captureRadius = 16;
        }
        Keyboard.enableRepeatEvents((boolean)false);
        FlansMod.getPacketHandler().sendToServer(this.packet);
    }

    public boolean func_73868_f() {
        return false;
    }
}

