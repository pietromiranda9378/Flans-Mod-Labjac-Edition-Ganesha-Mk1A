/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 */
package com.flansmod.client.gui;

import com.flansmod.client.AimType;
import com.flansmod.client.FlanMouseButton;
import com.flansmod.client.FlansModClient;
import com.flansmod.common.FlansMod;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class GuiModOptions
extends GuiScreen {
    public void func_73866_w_() {
        this.addButtons();
    }

    public void func_73863_a(int var1, int var2, float var3) {
        this.func_146270_b(0);
        FontRenderer fontRenderer = this.field_146297_k.field_71466_p;
        fontRenderer.func_78261_a("Flan's Options", this.field_146294_l / 2 - fontRenderer.func_78256_a("Flan's Options") / 2, 10, 0xFFFFFF);
        String thresholdLabel = "Tactical ugliness below " + FlansMod.optimizationFpsFloor + " FPS";
        fontRenderer.func_78261_a(thresholdLabel, this.field_146294_l / 2 - fontRenderer.func_78256_a(thresholdLabel) / 2, 193, 0xFFFFFF);
        super.func_73863_a(var1, var2, var3);
    }

    private void addButtons() {
        int buttonWidth = 150;
        int firstRow = 28;
        int rowSpacing = 23;
        this.field_146292_n.add(new GuiButton(1, this.field_146294_l / 2 - buttonWidth / 2, firstRow + rowSpacing, buttonWidth, 20, "Fire Button: " + FlansModClient.fireButton.getName()));
        this.field_146292_n.add(new GuiButton(2, this.field_146294_l / 2 - buttonWidth / 2, firstRow + rowSpacing * 2, buttonWidth, 20, "Aim Button: " + FlansModClient.aimButton.getName()));
        this.field_146292_n.add(new GuiButton(0, this.field_146294_l / 2 - buttonWidth / 2, firstRow, buttonWidth, 20, "Aim Type: " + FlansModClient.aimType.getName()));
        this.field_146292_n.add(new GuiButton(3, this.field_146294_l / 2 - buttonWidth / 2, firstRow + rowSpacing * 3, buttonWidth, 20, "Reload Combines Ammo: " + (FlansModClient.combineAmmoOnReload ? "ON" : "OFF")));
        this.field_146292_n.add(new GuiButton(4, this.field_146294_l / 2 - buttonWidth / 2, firstRow + rowSpacing * 4, buttonWidth, 20, "Ammo To Top Inventory: " + (FlansModClient.ammoToUpperInventoryOnReload ? "ON" : "OFF")));
        this.field_146292_n.add(new GuiButton(5, this.field_146294_l / 2 - buttonWidth / 2, firstRow + rowSpacing * 5, buttonWidth, 20, "Show Blood Particles: " + (FlansModClient.renderBloodParticles ? "ON" : "OFF")));
        this.field_146292_n.add(new GuiButton(6, this.field_146294_l / 2 - buttonWidth / 2, firstRow + rowSpacing * 6, buttonWidth, 20, "Transparent Textures: " + (FlansModClient.allowTransparentTextures ? "ON" : "OFF")));
        int thresholdRow = 207;
        this.field_146292_n.add(new GuiButton(7, this.field_146294_l / 2 - 58, thresholdRow, 48, 20, "-5 FPS"));
        this.field_146292_n.add(new GuiButton(8, this.field_146294_l / 2 + 10, thresholdRow, 48, 20, "+5 FPS"));
    }

    protected void func_146284_a(GuiButton button) {
        if (button.field_146127_k == 0) {
            if (FlansModClient.aimType == AimType.HOLD) {
                FlansModClient.setAimType(AimType.TOGGLE);
            } else {
                FlansModClient.setAimType(AimType.HOLD);
            }
            this.field_146292_n.clear();
            this.addButtons();
        }
        if (button.field_146127_k == 1) {
            if (FlansModClient.fireButton == FlanMouseButton.LEFT) {
                FlansModClient.setFireButton(FlanMouseButton.RIGHT);
            } else {
                FlansModClient.setFireButton(FlanMouseButton.LEFT);
            }
            this.field_146292_n.clear();
            this.addButtons();
        }
        if (button.field_146127_k == 2) {
            if (FlansModClient.aimButton == FlanMouseButton.LEFT) {
                FlansModClient.setAimButton(FlanMouseButton.RIGHT);
            } else {
                FlansModClient.setAimButton(FlanMouseButton.LEFT);
            }
            this.field_146292_n.clear();
            this.addButtons();
        }
        if (button.field_146127_k == 3) {
            FlansModClient.setCombineAmmoOnReload(!FlansModClient.combineAmmoOnReload);
            this.field_146292_n.clear();
            this.addButtons();
        }
        if (button.field_146127_k == 4) {
            FlansModClient.setAmmoToUpperInventoryOnReload(!FlansModClient.ammoToUpperInventoryOnReload);
            this.field_146292_n.clear();
            this.addButtons();
        }
        if (button.field_146127_k == 5) {
            FlansModClient.setBloodParticles(!FlansModClient.renderBloodParticles);
            this.field_146292_n.clear();
            this.addButtons();
        }
        if (button.field_146127_k == 6) {
            FlansModClient.setTransparentTextures(!FlansModClient.allowTransparentTextures);
            this.field_146292_n.clear();
            this.addButtons();
        }
        if (button.field_146127_k == 7) {
            FlansMod.setOptimizationFpsFloor(FlansMod.optimizationFpsFloor - 5);
        }
        if (button.field_146127_k == 8) {
            FlansMod.setOptimizationFpsFloor(FlansMod.optimizationFpsFloor + 5);
        }
        if (button.field_146127_k == 7 || button.field_146127_k == 8) {
            this.field_146292_n.clear();
            this.addButtons();
        }
    }

    public boolean func_73868_f() {
        return false;
    }
}

