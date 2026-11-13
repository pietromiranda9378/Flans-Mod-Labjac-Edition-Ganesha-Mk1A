/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.gui;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.ContainerDriveableMenu;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EnumPlaneMode;
import com.flansmod.common.network.PacketDriveableGUI;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

public class GuiDriveableMenu
extends GuiContainer {
    private static final ResourceLocation texture = new ResourceLocation("flansmod", "gui/planeMenu.png");
    public World world;
    public InventoryPlayer inventory;
    public EntityDriveable entity;

    public GuiDriveableMenu(InventoryPlayer inventoryplayer, World world1, EntityDriveable entPlane) {
        super((Container)new ContainerDriveableMenu(inventoryplayer, world1));
        this.entity = entPlane;
        this.field_147000_g = 180;
        this.world = world1;
        this.inventory = inventoryplayer;
    }

    public void func_73866_w_() {
        super.func_73866_w_();
        DriveableType type = this.entity.getDriveableType();
        GuiButton cargoButton = new GuiButton(0, this.field_146294_l / 2 - 60, this.field_146295_m / 2 - 71, 58, 20, "Cargo");
        cargoButton.field_146124_l = type.numCargoSlots > 0;
        this.field_146292_n.add(cargoButton);
        GuiButton gunsButton = new GuiButton(1, this.field_146294_l / 2 + 2, this.field_146295_m / 2 - 71, 58, 20, "Guns");
        gunsButton.field_146124_l = type.ammoSlots() > 0;
        this.field_146292_n.add(gunsButton);
        GuiButton fuelButton = new GuiButton(2, this.field_146294_l / 2 - 60, this.field_146295_m / 2 - 49, 58, 20, "Fuel");
        fuelButton.field_146124_l = type.fuelTankSize > 0;
        this.field_146292_n.add(fuelButton);
        GuiButton missileButton = new GuiButton(3, this.field_146294_l / 2 + 2, this.field_146295_m / 2 - 49, 58, 20, this.entity.getMissileInventoryName());
        missileButton.field_146124_l = type.numMissileSlots > 0;
        this.field_146292_n.add(missileButton);
        GuiButton bombButton = new GuiButton(5, this.field_146294_l / 2 + 2, this.field_146295_m / 2 - 27, 58, 20, this.entity.getBombInventoryName());
        bombButton.field_146124_l = type.numBombSlots > 0;
        this.field_146292_n.add(bombButton);
        this.field_146292_n.add(new GuiButton(4, this.field_146294_l / 2 - 60, this.field_146295_m / 2 - 27, 58, 20, "Repair"));
    }

    protected void func_146284_a(GuiButton button) {
        boolean flyingNow;
        boolean planeInventoryNotAllowed = this.entity instanceof EntityPlane && !this.inventory.field_70458_d.field_71075_bZ.field_75098_d && (((EntityPlane)this.entity).mode == EnumPlaneMode.PLANE || ((EntityPlane)this.entity).mode == EnumPlaneMode.VTOL) && (((EntityPlane)this.entity).control.V > 0.2f * ((EntityPlane)this.entity).getPlaneType().takeoffSpeed || this.entity.throttle > 0.1f);
        boolean bl = flyingNow = this.entity instanceof EntityDriveable && this.entity.flying;
        if (button.field_146127_k == 0) {
            FlansMod.getPacketHandler().sendToServer(new PacketDriveableGUI(3, this.entity.func_145782_y()));
        }
        if (button.field_146127_k == 1) {
            if (flyingNow) {
                this.inventory.field_70458_d.func_145747_a((IChatComponent)new ChatComponentText("Your plane is too fast to add more ammunition now"));
            }
            FlansMod.getPacketHandler().sendToServer(new PacketDriveableGUI(0, this.entity.func_145782_y()));
        }
        if (button.field_146127_k == 2) {
            FlansMod.getPacketHandler().sendToServer(new PacketDriveableGUI(2, this.entity.func_145782_y()));
        }
        if (button.field_146127_k == 3) {
            if (flyingNow) {
                this.inventory.field_70458_d.func_145747_a((IChatComponent)new ChatComponentText("Your plane is too fast to add more ammunition now"));
            }
            FlansMod.getPacketHandler().sendToServer(new PacketDriveableGUI(5, this.entity.func_145782_y()));
        }
        if (button.field_146127_k == 4) {
            this.inventory.field_70458_d.openGui((Object)FlansMod.INSTANCE, 1, this.world, this.entity.field_70176_ah, this.entity.field_70162_ai, this.entity.field_70164_aj);
        }
        if (button.field_146127_k == 5) {
            if (flyingNow) {
                this.inventory.field_70458_d.func_145747_a((IChatComponent)new ChatComponentText("Your plane is too fast to add more ammunition now"));
            }
            FlansMod.getPacketHandler().sendToServer(new PacketDriveableGUI(1, this.entity.func_145782_y()));
        }
        if (button.field_146127_k == 6) {
            FlansMod.getPacketHandler().sendToServer(new PacketDriveableGUI(1, this.entity.func_145782_y()));
        }
    }

    protected void func_146979_b(int i, int j) {
        this.field_146289_q.func_78276_b(this.entity.getDriveableType().name, 6, 6, 0x404040);
        this.field_146289_q.func_78276_b("Inventory", 8, this.field_147000_g - 96 + 2, 0x404040);
    }

    protected void func_146976_a(float f, int i1, int j1) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(texture);
        int j = (this.field_146294_l - this.field_146999_f) / 2;
        int k = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(j, k, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}

