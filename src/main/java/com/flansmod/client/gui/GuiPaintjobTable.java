/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.Container
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraftforge.client.IItemRenderer$ItemRenderType
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.gui;

import com.flansmod.client.ClientProxy;
import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.client.model.GunAnimations;
import com.flansmod.client.model.ModelAttachment;
import com.flansmod.client.model.ModelDriveable;
import com.flansmod.client.model.RenderGun;
import com.flansmod.common.FlansMod;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.network.PacketGunPaint;
import com.flansmod.common.paintjob.ContainerPaintjobTable;
import com.flansmod.common.paintjob.IPaintableItem;
import com.flansmod.common.paintjob.PaintableType;
import com.flansmod.common.paintjob.Paintjob;
import com.flansmod.common.paintjob.TileEntityPaintjobTable;
import com.flansmod.common.types.EnumType;
import com.flansmod.common.vector.Vector3f;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.IItemRenderer;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class GuiPaintjobTable
extends GuiContainer {
    private static final ResourceLocation texture = new ResourceLocation("flansmod", "gui/paintjobTable.png");
    private static final Random rand = new Random();
    private static final int paletteSizeX = 18;
    private static final int paletteSizeY = 4;
    private static final float componentBarLength = 68.0f;
    private Paintjob hoveringOver = null;
    private int mouseX;
    private int mouseY;
    private InventoryPlayer inventory;
    private boolean inCustomMode;
    private float customModeTransitionTimer = 0.0f;
    private float transitionSpeed = 0.9f;
    private int prevMainPageX;
    private RotatedAxes modelAxes = new RotatedAxes();
    private RotatedAxes prevModelAxes = new RotatedAxes();
    private static int[][] paletteColours = new int[18][4];
    private static int[] baseColours = new int[]{0, 0xFFFFFF, 0xFF0000, 0xFF5500, 0xFFAA00, 0xFFFF00, 0xAAFF00, 0x55FF00, 65280, 65365, 65450, 65535, 43775, 22015, 255, 0x5500FF, 0xAA00FF, 0xFF00FF};
    private static int currentColour;

    private static void ResetPalette() {
        for (int x = 0; x < 18; ++x) {
            for (int y = 0; y < 4; ++y) {
                int red = baseColours[x] >> 16 & 0xFF;
                int green = baseColours[x] >> 8 & 0xFF;
                int blue = baseColours[x] >> 0 & 0xFF;
                if (x == 0) {
                    green = blue = 255 * y / 7;
                    red = blue;
                } else if (x == 1) {
                    green = blue = 255 * (y + 4) / 7;
                    red = blue;
                } else {
                    if (y == 3) {
                        red /= 2;
                        green /= 2;
                        blue /= 2;
                    }
                    if (y == 1) {
                        red = 255 - (255 - red) / 2;
                        green = 255 - (255 - green) / 2;
                        blue = 255 - (255 - blue) / 2;
                    }
                    if (y == 0) {
                        red = 255 - (255 - red) / 4;
                        green = 255 - (255 - green) / 4;
                        blue = 255 - (255 - blue) / 4;
                    }
                }
                GuiPaintjobTable.paletteColours[x][y] = (red << 16) + (green << 8) + blue;
            }
        }
    }

    public GuiPaintjobTable(InventoryPlayer inv, World w, TileEntityPaintjobTable te) {
        super((Container)new ContainerPaintjobTable(inv, w, te));
        this.inventory = inv;
        this.field_146999_f = 224;
        this.field_147000_g = 264;
    }

    public void func_73876_c() {
        super.func_73876_c();
        this.prevModelAxes = this.modelAxes.clone();
        if (this.inCustomMode) {
            this.customModeTransitionTimer = 1.0f - (1.0f - this.customModeTransitionTimer) * this.transitionSpeed;
        } else {
            this.customModeTransitionTimer *= this.transitionSpeed;
            this.modelAxes.rotateLocalYaw(2.5f);
        }
        int xPos = this.GetMainPageX();
        int dPos = xPos - this.prevMainPageX;
        for (int i = 0; i < 38; ++i) {
            this.field_147002_h.func_75139_a((int)i).field_75223_e += dPos;
        }
        this.prevMainPageX = xPos;
    }

    private int GetMainPageX() {
        return (int)(-500.0f * this.customModeTransitionTimer);
    }

    private int GetMainPageY() {
        return 0;
    }

    private int GetCustomPageX() {
        return (int)(500.0f * (1.0f - this.customModeTransitionTimer));
    }

    private int GetCustomPageY() {
        return 0;
    }

    private Vector3f GetRenderOrigin() {
        Vector3f mainPagePosition = new Vector3f(100.0f, 64.0f, 100.0f);
        return mainPagePosition;
    }

    protected void func_146979_b(int x, int y) {
        if (this.customModeTransitionTimer <= 0.999f) {
            int xOrigin = (this.field_146294_l - this.field_146999_f) / 2 + this.GetMainPageX();
            int yOrigin = (this.field_146295_m - this.field_147000_g) / 2 + this.GetMainPageY();
            this.field_146289_q.func_78276_b("Inventory", this.GetMainPageX() + 8, this.GetMainPageY() + (this.field_147000_g - 94) + 2, 0x404040);
            this.field_146289_q.func_78276_b("Paintjob Table", this.GetMainPageX() + 8, this.GetMainPageY() + 6, 0x404040);
        }
        Vector3f renderOrigin = this.GetRenderOrigin();
        ItemStack paintableStack = this.field_147002_h.func_75139_a(0).func_75211_c();
        if (paintableStack != null && paintableStack.func_77973_b() instanceof IPaintableItem) {
            ItemStack tempStack = paintableStack.func_77946_l();
            if (this.hoveringOver != null) {
                tempStack.func_77964_b(this.hoveringOver.ID);
            }
            PaintableType paintableType = ((IPaintableItem)paintableStack.func_77973_b()).GetPaintableType();
            EnumType eType = EnumType.getFromObject(paintableType);
            if (paintableType.GetModel() != null) {
                float dYaw;
                GL11.glPushMatrix();
                GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                GL11.glDisable((int)2896);
                GL11.glPushMatrix();
                GL11.glRotatef((float)180.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                RenderHelper.func_74519_b();
                GL11.glPopMatrix();
                GL11.glEnable((int)2977);
                GL11.glTranslatef((float)renderOrigin.x, (float)renderOrigin.y, (float)renderOrigin.z);
                GL11.glRotatef((float)160.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                GL11.glRotatef((float)20.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                float scale = paintableType.GetRecommendedScale();
                GL11.glScalef((float)(-scale), (float)scale, (float)scale);
                for (dYaw = this.modelAxes.getYaw() - this.prevModelAxes.getYaw(); dYaw > 180.0f; dYaw -= 360.0f) {
                }
                while (dYaw < -180.0f) {
                    dYaw += 360.0f;
                }
                GL11.glRotatef((float)(this.prevModelAxes.getYaw() + dYaw * RenderGun.smoothing), (float)0.0f, (float)1.0f, (float)0.0f);
                Paintjob paintjob = paintableType.paintjobs.get(tempStack.func_77960_j());
                switch (eType) {
                    case gun: {
                        GunType gunType = (GunType)paintableType;
                        ClientProxy.gunRenderer.renderGunModel(tempStack, gunType, 0.0625f, gunType.model, GunAnimations.defaults, IItemRenderer.ItemRenderType.ENTITY);
                        break;
                    }
                    case attachment: {
                        this.field_146297_k.field_71446_o.func_110577_a(FlansModResourceHandler.getPaintjobTexture(paintjob));
                        AttachmentType model = (AttachmentType)paintableType;
                        GL11.glScalef((float)model.modelScale, (float)model.modelScale, (float)model.modelScale);
                        ((ModelAttachment)paintableType.GetModel()).renderAttachment(0.0625f);
                        break;
                    }
                    case plane: 
                    case vehicle: 
                    case mecha: {
                        this.field_146297_k.field_71446_o.func_110577_a(FlansModResourceHandler.getPaintjobTexture(paintjob));
                        ((ModelDriveable)paintableType.GetModel()).render((DriveableType)paintableType);
                        break;
                    }
                }
                GL11.glPopMatrix();
            }
        }
    }

    private void drawModalRectWithCustomSizedTexture(int a, int b, int c, int d, int e, int f, int g, int h) {
        GuiPaintjobTable.func_146110_a((int)a, (int)b, (float)c, (float)d, (int)e, (int)f, (float)g, (float)h);
    }

    protected void func_146976_a(float f, int i, int j) {
        int yOrigin;
        int xOrigin;
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glDisable((int)2929);
        this.field_146297_k.field_71446_o.func_110577_a(texture);
        int textureX = 512;
        int textureY = 256;
        if (this.customModeTransitionTimer <= 0.999f) {
            int numDyes;
            xOrigin = (this.field_146294_l - this.field_146999_f) / 2 + this.GetMainPageX();
            yOrigin = (this.field_146295_m - this.field_147000_g) / 2 + this.GetMainPageY();
            this.drawModalRectWithCustomSizedTexture(xOrigin, yOrigin, 0, 0, this.field_146999_f, 114, textureX, textureY);
            this.drawModalRectWithCustomSizedTexture(xOrigin, yOrigin + 122, 0, 114, this.field_146999_f, 142, textureX, textureY);
            ItemStack gunStack = this.field_147002_h.func_75139_a(0).func_75211_c();
            if (gunStack != null && gunStack.func_77973_b() instanceof IPaintableItem) {
                PaintableType gunType = ((IPaintableItem)gunStack.func_77973_b()).GetPaintableType();
                ArrayList<Paintjob> availablePaintjobs = new ArrayList<Paintjob>();
                if (gunType.addAnyPaintjobToTables.booleanValue()) {
                    for (Paintjob paintjob : gunType.paintjobs) {
                        if (!paintjob.addToTables.booleanValue()) continue;
                        availablePaintjobs.add(paintjob);
                    }
                }
                int numPaintjobs = availablePaintjobs.size();
                int numRows = numPaintjobs / 9 + 1;
                for (int y = 0; y < numRows; ++y) {
                    for (int x = 0; x < 9; ++x) {
                        if (9 * y + x >= numPaintjobs) continue;
                        Paintjob paintjob = (Paintjob)availablePaintjobs.get(9 * y + x);
                        ItemStack stack = gunStack.func_77946_l();
                        stack.func_77964_b(paintjob.ID);
                        field_146296_j.func_77015_a(this.field_146297_k.field_71466_p, this.field_146297_k.func_110434_K(), stack, xOrigin + 8 + x * 18, yOrigin + 130 + y * 18);
                    }
                }
            }
            if (this.hoveringOver != null && (numDyes = this.hoveringOver.dyesNeeded.length) != 0 && !this.inventory.field_70458_d.field_71075_bZ.field_75098_d) {
                int s;
                boolean[] haveDyes = new boolean[numDyes];
                for (int n = 0; n < numDyes; ++n) {
                    int amountNeeded = this.hoveringOver.dyesNeeded[n].field_77994_a;
                    for (s = 0; s < this.inventory.func_70302_i_(); ++s) {
                        ItemStack stack = this.inventory.func_70301_a(s);
                        if (stack == null || stack.func_77973_b() != Items.field_151100_aR || stack.func_77960_j() != this.hoveringOver.dyesNeeded[n].func_77960_j()) continue;
                        amountNeeded -= stack.field_77994_a;
                    }
                    if (amountNeeded > 0) continue;
                    haveDyes[n] = true;
                }
                GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                GL11.glDisable((int)2896);
                this.field_146297_k.field_71446_o.func_110577_a(texture);
                int originX = this.mouseX + 6;
                int originY = this.mouseY - 20;
                if (numDyes == 1) {
                    this.drawModalRectWithCustomSizedTexture(originX, originY, haveDyes[0] ? 379 : 356, 0, 22, 22, textureX, textureY);
                } else {
                    this.drawModalRectWithCustomSizedTexture(originX, originY, 256, haveDyes[0] ? 23 : 0, 20, 22, textureX, textureY);
                    for (s = 1; s < numDyes - 1; ++s) {
                        this.drawModalRectWithCustomSizedTexture(originX + 2 + 18 * s, originY, 277, haveDyes[s] ? 23 : 0, 18, 22, textureX, textureY);
                    }
                    this.drawModalRectWithCustomSizedTexture(originX + 2 + 18 * (numDyes - 1), originY, 296, haveDyes[numDyes - 1] ? 23 : 0, 20, 22, textureX, textureY);
                }
                for (s = 0; s < numDyes; ++s) {
                    field_146296_j.func_77015_a(this.field_146297_k.field_71466_p, this.field_146297_k.func_110434_K(), this.hoveringOver.dyesNeeded[s], originX + 3 + s * 18, originY + 3);
                    field_146296_j.func_94148_a(this.field_146297_k.field_71466_p, this.field_146297_k.func_110434_K(), this.hoveringOver.dyesNeeded[s], originX + 3 + s * 18, originY + 3, null);
                }
            }
        }
        if (this.customModeTransitionTimer >= 0.001f) {
            this.field_146297_k.field_71446_o.func_110577_a(texture);
            xOrigin = (this.field_146294_l - this.field_146999_f) / 2 + this.GetCustomPageX() - 32;
            yOrigin = (this.field_146295_m - this.field_147000_g) / 2 + this.GetCustomPageY();
            this.drawModalRectWithCustomSizedTexture(xOrigin, yOrigin + 200, 224, 206, 288, 50, textureX, textureY);
            GL11.glDisable((int)3553);
            for (int x = 0; x < 18; ++x) {
                for (int y = 0; y < 4; ++y) {
                    int colour = paletteColours[x][y];
                    float scale = 0.00390625f;
                    GL11.glColor3f((float)(scale * (float)(colour >> 16 & 0xFF)), (float)(scale * (float)(colour >> 8 & 0xFF)), (float)(scale * (float)(colour >> 0 & 0xFF)));
                    this.drawModalRectWithCustomSizedTexture(xOrigin + 8 + 9 * x, yOrigin + 200 + 8 + 9 * y, 0, 0, 7, 7, textureX, textureY);
                }
            }
            float scale = 0.00390625f;
            float red = scale * (float)(currentColour >> 16 & 0xFF);
            float green = scale * (float)(currentColour >> 8 & 0xFF);
            float blue = scale * (float)(currentColour >> 0 & 0xFF);
            GL11.glColor3f((float)red, (float)green, (float)blue);
            this.drawModalRectWithCustomSizedTexture(xOrigin + 172, yOrigin + 208, 0, 0, 34, 34, textureX, textureY);
            int n = 0;
            while ((float)n < 68.0f) {
                GL11.glColor3f((float)((float)n / 68.0f), (float)green, (float)blue);
                this.drawModalRectWithCustomSizedTexture(xOrigin + 212 + n, yOrigin + 208, 0, 0, 1, 10, textureX, textureY);
                ++n;
            }
            n = 0;
            while ((float)n < 68.0f) {
                GL11.glColor3f((float)red, (float)((float)n / 68.0f), (float)blue);
                this.drawModalRectWithCustomSizedTexture(xOrigin + 212 + n, yOrigin + 220, 0, 0, 1, 10, textureX, textureY);
                ++n;
            }
            n = 0;
            while ((float)n < 68.0f) {
                GL11.glColor3f((float)red, (float)green, (float)((float)n / 68.0f));
                this.drawModalRectWithCustomSizedTexture(xOrigin + 212 + n, yOrigin + 232, 0, 0, 1, 10, textureX, textureY);
                ++n;
            }
            GL11.glEnable((int)3553);
            GL11.glColor3f((float)1.0f, (float)1.0f, (float)1.0f);
            this.drawModalRectWithCustomSizedTexture(xOrigin + 212 + (int)(red * 68.0f), yOrigin + 207, 317, 21, 3, 12, textureX, textureY);
            this.drawModalRectWithCustomSizedTexture(xOrigin + 212 + (int)(green * 68.0f), yOrigin + 219, 317, 21, 3, 12, textureX, textureY);
            this.drawModalRectWithCustomSizedTexture(xOrigin + 212 + (int)(blue * 68.0f), yOrigin + 231, 317, 21, 3, 12, textureX, textureY);
        }
        GL11.glEnable((int)2929);
    }

    public void func_146274_d() {
        block16: {
            int mouseYInGUI;
            int mouseXInGUI;
            block15: {
                super.func_146274_d();
                this.mouseX = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
                this.mouseY = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
                mouseXInGUI = this.mouseX - this.field_147003_i;
                mouseYInGUI = this.mouseY - this.field_147009_r;
                this.hoveringOver = null;
                if (!this.inCustomMode) break block15;
                int xOrigin = this.GetCustomPageX() - 32;
                int yOrigin = this.GetCustomPageY();
                for (int x = 0; x < 18; ++x) {
                    block7: for (int y = 0; y < 4; ++y) {
                        if (mouseXInGUI < xOrigin + 8 + 9 * x || mouseXInGUI >= xOrigin + 15 + 9 * x || mouseYInGUI < yOrigin + 208 + 9 * y || mouseYInGUI >= yOrigin + 215 + 9 * y) continue;
                        switch (Mouse.getEventButton()) {
                            case 0: {
                                currentColour = paletteColours[x][y];
                                continue block7;
                            }
                            case 1: {
                                GuiPaintjobTable.paletteColours[x][y] = currentColour;
                            }
                        }
                    }
                }
                if (Mouse.getEventButton() != 0 || !Mouse.getEventButtonState()) break block16;
                if (mouseXInGUI >= xOrigin + 212 && (float)mouseXInGUI < (float)(xOrigin + 212) + 68.0f && mouseYInGUI >= yOrigin + 208 && mouseYInGUI < yOrigin + 218) {
                    int red = (int)((float)((mouseXInGUI - (xOrigin + 212)) * 255) / 68.0f);
                    currentColour &= 0xFFFF;
                    currentColour |= red << 16;
                }
                if (mouseXInGUI >= xOrigin + 212 && (float)mouseXInGUI < (float)(xOrigin + 212) + 68.0f && mouseYInGUI >= yOrigin + 220 && mouseYInGUI < yOrigin + 230) {
                    int green = (int)((float)((mouseXInGUI - (xOrigin + 212)) * 255) / 68.0f);
                    currentColour &= 0xFF00FF;
                    currentColour |= green << 8;
                }
                if (mouseXInGUI < xOrigin + 212 || !((float)mouseXInGUI < (float)(xOrigin + 212) + 68.0f) || mouseYInGUI < yOrigin + 232 || mouseYInGUI >= yOrigin + 242) break block16;
                int blue = (int)((float)((mouseXInGUI - (xOrigin + 212)) * 255) / 68.0f);
                currentColour &= 0xFFFF00;
                currentColour |= blue << 0;
                break block16;
            }
            ItemStack gunStack = this.field_147002_h.func_75139_a(0).func_75211_c();
            if (gunStack != null && gunStack.func_77973_b() instanceof IPaintableItem) {
                PaintableType paintableType = ((IPaintableItem)gunStack.func_77973_b()).GetPaintableType();
                ArrayList<Paintjob> availablePaintjobs = new ArrayList<Paintjob>();
                if (paintableType.addAnyPaintjobToTables.booleanValue()) {
                    for (Paintjob paintjob : paintableType.paintjobs) {
                        if (!paintjob.addToTables.booleanValue()) continue;
                        availablePaintjobs.add(paintjob);
                    }
                }
                int numPaintjobs = availablePaintjobs.size();
                int numRows = numPaintjobs / 9 + 1;
                for (int j = 0; j < numRows; ++j) {
                    for (int i = 0; i < 9; ++i) {
                        if (9 * j + i >= numPaintjobs) continue;
                        Paintjob paintjob = (Paintjob)availablePaintjobs.get(9 * j + i);
                        ItemStack stack = gunStack.func_77946_l();
                        try {
                            stack.func_77978_p().func_74778_a("Paint", paintjob.iconName);
                        }
                        catch (NullPointerException nullPointerException) {
                            // empty catch block
                        }
                        int slotX = 7 + i * 18;
                        int slotY = 129 + j * 18;
                        if (mouseXInGUI < slotX || mouseXInGUI >= slotX + 18 || mouseYInGUI < slotY || mouseYInGUI >= slotY + 18) continue;
                        this.hoveringOver = paintjob;
                    }
                }
            }
        }
    }

    protected void func_73864_a(int x, int y, int button) {
        super.func_73864_a(x, y, button);
        if (button != 0) {
            return;
        }
        if (this.hoveringOver == null) {
            return;
        }
        FlansMod.getPacketHandler().sendToServer(new PacketGunPaint(this.hoveringOver.ID));
        ((ContainerPaintjobTable)this.field_147002_h).clickPaintjob(this.hoveringOver.ID);
    }

    static {
        GuiPaintjobTable.ResetPalette();
    }
}

