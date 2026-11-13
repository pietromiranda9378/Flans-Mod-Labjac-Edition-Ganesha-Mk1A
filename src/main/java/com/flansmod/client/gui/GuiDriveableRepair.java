/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.entity.RenderItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.gui;

import com.flansmod.client.gui.GuiDriveableMenu;
import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.mechas.EntityMecha;
import com.flansmod.common.network.PacketDriveableGUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GuiDriveableRepair
extends GuiScreen {
    private static final ResourceLocation texture = new ResourceLocation("flansmod", "gui/repair.png");
    private EntityPlayer driver;
    private EntityDriveable driving;
    private ArrayList<DriveablePart> partsToDraw = new ArrayList();
    private static RenderItem itemRenderer = new RenderItem();
    private int guiOriginX;
    private int guiOriginY;
    private int scroll = 0;
    private boolean canScroll = false;

    public GuiDriveableRepair(EntityPlayer player) {
        this(player, null);
    }

    public GuiDriveableRepair(EntityPlayer player, EntityDriveable remoteDriveable) {
        this.driver = player;
        if (remoteDriveable != null) {
            this.driving = remoteDriveable;
        } else if (player.field_70154_o instanceof EntitySeat && ((EntitySeat)player.field_70154_o).foundDriveable) {
            this.driving = ((EntitySeat)player.field_70154_o).driveable;
        }
        if (this.driving == null) {
            Minecraft.func_71410_x().field_71439_g.func_71053_j();
        } else {
            for (DriveablePart part : this.driving.getDriveableData().parts.values()) {
                if (part.maxHealth <= 0 || part == this.driving.getDriveableData().parts.get((Object)EnumDriveablePart.leftSkirt) || part == this.driving.getDriveableData().parts.get((Object)EnumDriveablePart.rightSkirt) || part == this.driving.getDriveableData().parts.get((Object)EnumDriveablePart.turretSkirt)) continue;
                this.partsToDraw.add(part);
            }
        }
        Collections.sort(this.partsToDraw, new Comparator<DriveablePart>(){

            @Override
            public int compare(DriveablePart s1, DriveablePart s2) {
                return s1.type.getName().compareTo(s2.type.getName());
            }
        });
    }

    public void func_73866_w_() {
        super.func_73866_w_();
        for (int i = 0; i < this.partsToDraw.size(); ++i) {
            this.field_146292_n.add(new GuiButton(i, 0, 0, 45, 20, "Repair"));
        }
    }

    protected void func_146284_a(GuiButton button) {
        if (this.driving == null || this.driving.field_70128_L || button.field_146127_k < 0 || button.field_146127_k >= this.partsToDraw.size()) {
            this.field_146297_k.func_147108_a(null);
            return;
        }
        FlansMod.proxy.repairDriveable(this.driver, this.driving, this.partsToDraw.get(button.field_146127_k));
        if (this.scroll > 0) {
            --this.scroll;
        }
    }

    private void updateButtons(int maxAllowableY) {
        int y = 43;
        for (int i = 0; i < this.partsToDraw.size(); ++i) {
            DriveablePart part = this.partsToDraw.get(i);
            GuiButton button = (GuiButton)this.field_146292_n.get(i);
            button.field_146128_h = this.guiOriginX + 9;
            button.field_146129_i = this.guiOriginY + y;
            if (i >= this.scroll) {
                y += part.health <= 0 ? 40 : 20;
            }
            button.field_146125_m = part.health <= 0 && button.field_146129_i - this.guiOriginY + 8 < maxAllowableY && i >= this.scroll;
        }
    }

    public void func_73863_a(int i, int j, float f) {
        if (this.driving == null || this.driving.field_70128_L || this.driving.getDriveableType() == null) {
            this.field_146297_k.func_147108_a(null);
            return;
        }
        ScaledResolution scaledresolution = new ScaledResolution(this.field_146297_k, this.field_146297_k.field_71443_c, this.field_146297_k.field_71440_d);
        int w = scaledresolution.func_78326_a();
        int h = scaledresolution.func_78328_b();
        int guiWidth = 202;
        int guiAllowedHeight = 31;
        int guiNeededHeight = 31;
        for (DriveablePart part : this.partsToDraw) {
            if (guiAllowedHeight + (part.health <= 0 ? 40 : 20) < h) {
                guiAllowedHeight += part.health <= 0 ? 40 : 20;
            }
            guiNeededHeight += part.health <= 0 ? 40 : 20;
        }
        this.updateButtons(guiAllowedHeight);
        this.func_146276_q_();
        GL11.glEnable((int)3042);
        this.field_146297_k.field_71446_o.func_110577_a(texture);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.guiOriginX = w / 2 - guiWidth / 2;
        this.guiOriginY = h / 2 - guiAllowedHeight / 2;
        this.func_73729_b(this.guiOriginX, this.guiOriginY, 0, 0, 202, 23);
        this.func_73731_b(this.field_146289_q, this.driving.getDriveableType().name + " - Repair", this.guiOriginX + 7, this.guiOriginY + 7, 0xFFFFFF);
        boolean buttonIndex = false;
        int y = 23;
        int partIndex = 0;
        this.canScroll = false;
        for (DriveablePart part : this.partsToDraw) {
            boolean broken = part.health <= 0;
            if (y + (broken ? 40 : 20) + 8 <= guiAllowedHeight && partIndex >= this.scroll) {
                this.field_146297_k.field_71446_o.func_110577_a(texture);
                this.func_73729_b(this.guiOriginX, this.guiOriginY + y, 0, 24, 202, broken ? 40 : 20);
                float percentHealth = (float)part.health / (float)part.maxHealth;
                GL11.glColor3f((float)(1.0f - percentHealth), (float)percentHealth, (float)0.0f);
                this.func_73729_b(this.guiOriginX + 111, this.guiOriginY + y + 2, 0, 73, (int)(70.0f * percentHealth), 16);
                this.func_73731_b(this.field_146289_q, this.substringName(part.type.getName()), this.guiOriginX + 10, this.guiOriginY + y + 6, 0xFFFFFF);
                if (part.armor > 1) {
                    this.func_73731_b(this.field_146289_q, this.substringName(part.type.getName()) + ": " + part.armor + "mm", this.guiOriginX + 10, this.guiOriginY + y + 6, 0xFFFFFF);
                } else if (part.armor == 1) {
                    this.func_73731_b(this.field_146289_q, part.type.getName(), this.guiOriginX + 10, this.guiOriginY + y + 6, 0xFFFFFF);
                }
                this.func_73732_a(this.field_146289_q, (int)(percentHealth * 100.0f) + "%", this.guiOriginX + 148, this.guiOriginY + y + 6, 0xFFFFFF);
                if (broken && part.type != EnumDriveablePart.frontalArmor) {
                    InventoryPlayer temporaryInventory = new InventoryPlayer(null);
                    temporaryInventory.func_70455_b(this.driver.field_71071_by);
                    ArrayList<ItemStack> stacksNeeded = this.driving.getDriveableType().getItemsRequired(part, this.driving.getDriveableData().engine);
                    for (int n = 0; n < 7; ++n) {
                        int stackNum = n + FlansMod.ticker / 60 % Math.max(1, stacksNeeded.size() - 6);
                        if (stackNum >= stacksNeeded.size()) continue;
                        ItemStack stackNeeded = stacksNeeded.get(stackNum);
                        int totalAmountFound = 0;
                        for (int m = 0; m < temporaryInventory.func_70302_i_(); ++m) {
                            ItemStack stackInSlot = temporaryInventory.func_70301_a(m);
                            if (stackInSlot == null || stackInSlot.func_77973_b() != stackNeeded.func_77973_b() || stackInSlot.func_77960_j() != stackNeeded.func_77960_j()) continue;
                            int amountFound = Math.min(stackInSlot.field_77994_a, stackNeeded.field_77994_a - totalAmountFound);
                            stackInSlot.field_77994_a -= amountFound;
                            if (stackInSlot.field_77994_a <= 0) {
                                stackInSlot = null;
                            }
                            temporaryInventory.func_70299_a(m, stackInSlot);
                            if ((totalAmountFound += amountFound) == stackNeeded.field_77994_a) break;
                        }
                        if (totalAmountFound < stackNeeded.field_77994_a) {
                            this.field_146297_k.field_71446_o.func_110577_a(texture);
                            this.func_73729_b(this.guiOriginX + 57 + 18 * n, this.guiOriginY + y + 22, 202, 0, 16, 16);
                        }
                        this.drawSlotInventory(stacksNeeded.get(stackNum), this.guiOriginX + 57 + 18 * n, this.guiOriginY + y + 22);
                    }
                }
                y += broken ? 40 : 20;
            } else if (partIndex >= this.scroll) {
                this.canScroll = true;
            }
            ++partIndex;
        }
        if (guiNeededHeight > guiAllowedHeight) {
            this.field_146297_k.field_71446_o.func_110577_a(texture);
            this.func_73729_b(this.guiOriginX + 184, this.guiOriginY + 23, 206, 24, 18, 40);
            int spacing = 12;
            this.func_73732_a(this.field_146289_q, Integer.toString(this.scroll + 1), this.guiOriginX + 192, this.guiOriginY + 73, 0xFFFFFF);
            this.func_73732_a(this.field_146289_q, "/", this.guiOriginX + 192, this.guiOriginY + 73 + spacing, 0xFFFFFF);
            this.func_73732_a(this.field_146289_q, Integer.toString(this.getMaxScroll(guiAllowedHeight)), this.guiOriginX + 192, this.guiOriginY + 73 + spacing * 2, 0xFFFFFF);
        }
        this.field_146297_k.field_71446_o.func_110577_a(texture);
        this.func_73729_b(this.guiOriginX, this.guiOriginY + y, 0, 65, 202, 8);
        super.func_73863_a(i, j, f);
    }

    protected void func_73864_a(int i, int j, int k) {
        super.func_73864_a(i, j, k);
        int m = i - this.guiOriginX;
        int n = j - this.guiOriginY;
        if (m > 185 && m < 195 && n > 5 && n < 15) {
            if (this.driving instanceof EntityMecha) {
                FlansMod.getPacketHandler().sendToServer(new PacketDriveableGUI(4));
                this.driver.openGui((Object)FlansMod.INSTANCE, 10, this.driver.field_70170_p, this.driving.field_70176_ah, this.driving.field_70162_ai, this.driving.field_70164_aj);
            } else {
                this.field_146297_k.func_147108_a((GuiScreen)new GuiDriveableMenu(this.driver.field_71071_by, this.driver.field_70170_p, this.driving));
            }
        } else if (m > 189 && m < 199 && n > 32 && n < 42 && this.scroll > 0) {
            --this.scroll;
        } else if (m > 189 && m < 199 && n > 44 && n < 54 && this.canScroll) {
            ++this.scroll;
        }
    }

    private void drawSlotInventory(ItemStack itemstack, int i, int j) {
        if (itemstack == null || itemstack.func_77973_b() == null) {
            return;
        }
        itemRenderer.func_77015_a(this.field_146289_q, this.field_146297_k.field_71446_o, itemstack, i, j);
        itemRenderer.func_77021_b(this.field_146289_q, this.field_146297_k.field_71446_o, itemstack, i, j);
        GL11.glDisable((int)2896);
        GL11.glDisable((int)2929);
    }

    public boolean func_73868_f() {
        return false;
    }

    private int getMaxScroll(float h) {
        int lScroll = 0;
        int counter = 0;
        while (counter < this.partsToDraw.size()) {
            int y = 0;
            counter = 0;
            for (DriveablePart part : this.partsToDraw) {
                int n = part.health <= 0 ? 40 : 20;
                if ((float)(y + n) <= h - 31.0f && counter >= lScroll) {
                    y += part.health <= 0 ? 40 : 20;
                    ++counter;
                    continue;
                }
                if (counter >= lScroll) continue;
                ++counter;
            }
            ++lScroll;
        }
        return lScroll;
    }

    public String substringName(String name) {
        if (name.length() > 15) {
            name = name.substring(0, 13) + "...";
        }
        return name;
    }
}

