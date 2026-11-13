/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiChat
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.inventory.GuiInventory
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.world.World
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
package com.flansmod.client.gui;

import com.flansmod.api.IControllable;
import com.flansmod.client.EntityCamera;
import com.flansmod.client.FlansModClient;
import com.flansmod.client.KeyInputHandler;
import com.flansmod.client.RemoteDroneClientControl;
import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.network.PacketRemoteDroneWeaponState;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class GuiDriveableController
extends GuiScreen {
    private IControllable plane;
    private boolean leftMouseHeld;
    private boolean rightMouseHeld;
    private boolean getOut;
    private boolean getIn;
    private static boolean angelicaZoomLookupTried;
    private static Class<?> angelicaZoomClass;
    private static Method angelicaGetZoomKey;
    private static Method angelicaModifyZoom;
    private static Method angelicaResetZoom;
    private static Method angelicaUpdateZoomLerp;
    private static Field angelicaZoomEnabled;
    private static boolean journeyMapLookupTried;
    private static Field journeyMapFullscreenKey;
    private static Method journeyMapGetUiManager;
    private static Method journeyMapOpenFullscreen;

    public GuiDriveableController(IControllable thePlane) {
        this.plane = thePlane;
    }

    public void func_73866_w_() {
        this.updateDriveableCamera();
    }

    private void updateDriveableCamera() {
        if (this.plane == null || this.field_146297_k.field_71451_h == null || this.field_146297_k.field_71439_g == null) {
            return;
        }
        if (RemoteDroneClientControl.controls((Entity)this.plane)) {
            this.field_146297_k.field_71451_h = this.plane.getCamera();
            return;
        }
        EntityLivingBase scopeCam = this.plane.getScopeCamera();
        EntityLivingBase driveableCam = this.plane.getCamera();
        if (driveableCam instanceof EntityCamera && ((EntityCamera)driveableCam).isGuidedCameraActive()) {
            this.field_146297_k.field_71451_h = driveableCam;
            return;
        }
        this.field_146297_k.field_71451_h = scopeCam != null && this.field_146297_k.field_71474_y.field_74320_O == 0 ? scopeCam : (driveableCam != null && this.field_146297_k.field_71474_y.field_74320_O == 1 ? driveableCam : this.field_146297_k.field_71439_g);
    }

    public void func_146281_b() {
        EntityPlane remotePlane;
        if (this.plane instanceof Entity && RemoteDroneClientControl.controls((Entity)this.plane) && (remotePlane = RemoteDroneClientControl.getActivePlane()) != null) {
            FlansMod.getPacketHandler().sendToServer(new PacketRemoteDroneWeaponState(remotePlane.func_145782_y(), remotePlane.getPersistentID(), false, false, false, false));
        }
        this.field_146297_k.field_71417_B.func_74373_b();
        if (!RemoteDroneClientControl.controls((Entity)this.plane)) {
            this.field_146297_k.field_71451_h = this.field_146297_k.field_71439_g;
        }
    }

    private EntityPlayer getControllerPlayer() {
        if (this.plane instanceof Entity && RemoteDroneClientControl.controls((Entity)this.plane)) {
            return this.field_146297_k.field_71439_g;
        }
        return this.plane != null && this.plane.getControllingEntity() instanceof EntityPlayer ? (EntityPlayer)this.plane.getControllingEntity() : null;
    }

    public void func_146274_d() {
        EntityPlayer player = this.getControllerPlayer();
        if (player != this.field_146297_k.field_71439_g) {
            this.field_146297_k.func_147108_a(null);
            return;
        }
        int dWheel = Mouse.getDWheel();
        if (dWheel != 0 && !this.handleAngelicaZoomWheel(dWheel)) {
            player.field_71071_by.func_70453_c(dWheel);
        }
        boolean primaryDown = Mouse.isButtonDown((int)0);
        boolean secondaryDown = Mouse.isButtonDown((int)1);
        if (this.plane instanceof Entity && RemoteDroneClientControl.controls((Entity)this.plane)) {
            EntityPlane remotePlane = RemoteDroneClientControl.getActivePlane();
            if (remotePlane == null) {
                return;
            }
            boolean primaryPressed = !this.leftMouseHeld && primaryDown;
            boolean secondaryChanged = this.rightMouseHeld != secondaryDown;
            boolean primaryChanged = this.leftMouseHeld != primaryDown;
            this.leftMouseHeld = primaryDown;
            this.rightMouseHeld = secondaryDown;
            if (primaryPressed && remotePlane.getPlaneType() != null && remotePlane.getPlaneType().kamikaze && remotePlane.getPlaneType().kamikazeManualDetonation) {
                RemoteDroneClientControl.beginDroneStatic();
            }
            if (primaryChanged || secondaryChanged || secondaryDown) {
                FlansMod.getPacketHandler().sendToServer(new PacketRemoteDroneWeaponState(remotePlane.func_145782_y(), remotePlane.getPersistentID(), primaryDown, secondaryDown, primaryPressed, secondaryDown));
            }
            return;
        }
        if (secondaryDown) {
            this.plane.pressKey(8, player);
        }
        if (!this.leftMouseHeld && primaryDown) {
            this.leftMouseHeld = true;
            this.plane.updateKeyHeldState(9, true);
        }
        if (this.leftMouseHeld && !primaryDown) {
            this.leftMouseHeld = false;
            this.plane.updateKeyHeldState(9, false);
        }
        if (!this.rightMouseHeld && secondaryDown) {
            this.rightMouseHeld = true;
            this.plane.updateKeyHeldState(8, true);
        }
        if (this.rightMouseHeld && !secondaryDown) {
            this.rightMouseHeld = false;
            this.plane.updateKeyHeldState(8, false);
        }
    }

    protected void func_73869_a(char c, int i) {
        int action;
        if (this.openJourneyMapIfRequested(i)) {
            return;
        }
        if (this.plane instanceof Entity && RemoteDroneClientControl.controls((Entity)this.plane) && (action = this.getRemoteAircraftAction(i)) >= 0) {
            RemoteDroneClientControl.sendAircraftAction(action);
            return;
        }
        if (this.plane instanceof Entity && RemoteDroneClientControl.controls((Entity)this.plane) && i == KeyInputHandler.inventoryKey.func_151463_i()) {
            EntityPlane remotePlane = RemoteDroneClientControl.getActivePlane();
            if (remotePlane != null) {
                FlansMod.proxy.openDriveableMenu((EntityPlayer)this.field_146297_k.field_71439_g, (World)this.field_146297_k.field_71441_e, remotePlane);
            }
            return;
        }
        if (i == 1) {
            this.field_146297_k.func_147108_a(null);
            this.field_146297_k.func_71385_j();
        }
        if (i == 59) {
            boolean bl = this.field_146297_k.field_71474_y.field_74319_N = !this.field_146297_k.field_71474_y.field_74319_N;
        }
        if (i == 61) {
            boolean bl = this.field_146297_k.field_71474_y.field_74330_P = !this.field_146297_k.field_71474_y.field_74330_P;
        }
        if (i == this.field_146297_k.field_71474_y.field_151457_aa.func_151463_i()) {
            this.field_146297_k.field_71474_y.field_74320_O = (this.field_146297_k.field_71474_y.field_74320_O + 1) % 3;
            this.updateDriveableCamera();
        }
        if (i == 66) {
            boolean bl = this.field_146297_k.field_71474_y.field_74326_T = !this.field_146297_k.field_71474_y.field_74326_T;
        }
        if (i == this.field_146297_k.field_71474_y.field_151445_Q.func_151463_i()) {
            this.field_146297_k.func_147108_a((GuiScreen)new GuiInventory((EntityPlayer)this.field_146297_k.field_71439_g));
        }
        if (i == this.field_146297_k.field_71474_y.field_74316_C.func_151463_i()) {
            // empty if block
        }
        if (i == this.field_146297_k.field_71474_y.field_74310_D.func_151463_i()) {
            this.field_146297_k.func_147108_a((GuiScreen)new GuiChat());
        }
        if (i == this.field_146297_k.field_71474_y.field_74323_J.func_151463_i()) {
            this.field_146297_k.func_147108_a((GuiScreen)new GuiChat("/"));
        }
        if (i == KeyInputHandler.reloadModelsKey.func_151463_i()) {
            FlansModClient.reloadModels(false);
        }
        if (i == KeyInputHandler.stabilizerKey.func_151463_i() && this.plane instanceof EntitySeat) {
            EntitySeat seat = (EntitySeat)this.plane;
            if (seat.driveable != null && seat.seatInfo != null && seat.seatInfo.hasHeliStabilizer) {
                seat.pressKey(42, (EntityPlayer)this.field_146297_k.field_71439_g);
            }
        }
        if (i == KeyInputHandler.thermal.func_151463_i() && this.plane instanceof EntitySeat) {
            ((EntitySeat)this.plane).pressKey(32, (EntityPlayer)this.field_146297_k.field_71439_g);
        }
    }

    private boolean openJourneyMapIfRequested(int keyCode) {
        if (keyCode == 0 || Keyboard.isKeyDown((int)29) || Keyboard.isKeyDown((int)157) || !GuiDriveableController.findJourneyMapFullscreen()) {
            return false;
        }
        try {
            KeyBinding mapKey = (KeyBinding)journeyMapFullscreenKey.get(null);
            if (mapKey == null || mapKey.func_151463_i() != keyCode) {
                return false;
            }
            Object uiManager = journeyMapGetUiManager.invoke(null, new Object[0]);
            journeyMapOpenFullscreen.invoke(uiManager, new Object[0]);
            return true;
        }
        catch (Throwable ignored) {
            journeyMapFullscreenKey = null;
            journeyMapGetUiManager = null;
            journeyMapOpenFullscreen = null;
            return false;
        }
    }

    private static boolean findJourneyMapFullscreen() {
        if (journeyMapLookupTried) {
            return journeyMapFullscreenKey != null;
        }
        journeyMapLookupTried = true;
        try {
            Class<?> constants = Class.forName("journeymap.client.Constants");
            Class<?> uiManager = Class.forName("journeymap.client.ui.UIManager");
            journeyMapFullscreenKey = constants.getField("KB_MAP");
            journeyMapGetUiManager = uiManager.getMethod("getInstance", new Class[0]);
            journeyMapOpenFullscreen = uiManager.getMethod("openFullscreenMap", new Class[0]);
            return true;
        }
        catch (Throwable ignored) {
            journeyMapFullscreenKey = null;
            journeyMapGetUiManager = null;
            journeyMapOpenFullscreen = null;
            return false;
        }
    }

    private int getRemoteAircraftAction(int keyCode) {
        if (keyCode == KeyInputHandler.gearKey.func_151463_i()) {
            return 13;
        }
        if (keyCode == KeyInputHandler.doorKey.func_151463_i()) {
            return 14;
        }
        if (keyCode == KeyInputHandler.modeKey.func_151463_i()) {
            return 15;
        }
        if (keyCode == KeyInputHandler.trimKey.func_151463_i()) {
            return 16;
        }
        if (keyCode == KeyInputHandler.flareKey.func_151463_i()) {
            return 18;
        }
        if (keyCode == KeyInputHandler.thermal.func_151463_i()) {
            return 32;
        }
        if (keyCode == KeyInputHandler.artilleryMode.func_151463_i()) {
            return 33;
        }
        if (keyCode == KeyInputHandler.repairKey.func_151463_i()) {
            return 34;
        }
        if (keyCode == KeyInputHandler.activeRadar.func_151463_i()) {
            return 35;
        }
        if (keyCode == KeyInputHandler.switchWeapon.func_151463_i()) {
            return 36;
        }
        if (keyCode == KeyInputHandler.missileUp.func_151463_i()) {
            return 37;
        }
        if (keyCode == KeyInputHandler.missileDown.func_151463_i()) {
            return 38;
        }
        if (keyCode == KeyInputHandler.missileLeft.func_151463_i()) {
            return 39;
        }
        if (keyCode == KeyInputHandler.missileRight.func_151463_i()) {
            return 40;
        }
        if (keyCode == KeyInputHandler.targetSwitch.func_151463_i()) {
            return 41;
        }
        if (keyCode == KeyInputHandler.stabilizerKey.func_151463_i()) {
            return 42;
        }
        return -1;
    }

    public void func_73876_c() {
        this.updateDriveableCamera();
    }

    public void func_146269_k() {
        boolean remoteDrone;
        EntityPlayer player = null;
        player = this.getControllerPlayer();
        if (player != this.field_146297_k.field_71439_g) {
            this.field_146297_k.func_147108_a(null);
            return;
        }
        if (!Mouse.isGrabbed()) {
            this.field_146297_k.field_71417_B.func_74372_a();
        }
        this.syncExternalZoomKeybinds();
        this.func_146274_d();
        while (Keyboard.next()) {
            this.func_146282_l();
        }
        int l = Mouse.getDX();
        int m = Mouse.getDY();
        boolean bl = remoteDrone = this.plane instanceof Entity && RemoteDroneClientControl.controls((Entity)this.plane);
        if (remoteDrone) {
            RemoteDroneClientControl.captureControllerMouse(l, m);
        } else if (!EntityBullet.captureLocalRotorcraftDroneMouse(player, l, m)) {
            if (this.plane instanceof EntitySeat && ((EntitySeat)this.plane).isDecoupledStabilizedCameraActive()) {
                EntitySeat seat = (EntitySeat)this.plane;
                seat.captureStabilizedRenderMouse(l, m);
                seat.flushStabilizedMouseToSimulation();
            } else {
                this.plane.onMouseMoved(l, m);
            }
        }
        if (this.plane != null && !this.plane.isDead() && player != null) {
            if (remoteDrone) {
                return;
            }
            if (FlansMod.proxy.keyDown(this.field_146297_k.field_71474_y.field_74351_w.func_151463_i())) {
                this.plane.pressKey(0, player);
            }
            if (FlansMod.proxy.keyDown(this.field_146297_k.field_71474_y.field_74368_y.func_151463_i())) {
                this.plane.pressKey(1, player);
            }
            if (FlansMod.proxy.keyDown(this.field_146297_k.field_71474_y.field_74370_x.func_151463_i())) {
                this.plane.pressKey(2, player);
            }
            if (FlansMod.proxy.keyDown(this.field_146297_k.field_71474_y.field_74366_z.func_151463_i())) {
                this.plane.pressKey(3, player);
            }
            if (FlansMod.proxy.keyDown(this.field_146297_k.field_71474_y.field_74314_A.func_151463_i())) {
                this.plane.pressKey(4, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.downKey.func_151463_i())) {
                this.plane.pressKey(5, player);
                this.updateDriveableCamera();
            }
            if (FlansMod.proxy.keyDown(this.field_146297_k.field_71474_y.field_74311_E.func_151463_i())) {
                this.plane.pressKey(6, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.inventoryKey.func_151463_i())) {
                this.plane.pressKey(7, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.bombKey.func_151463_i())) {
                this.plane.pressKey(8, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.gunKey.func_151463_i())) {
                this.plane.pressKey(9, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.controlSwitchKey.func_151463_i())) {
                this.plane.pressKey(10, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.leftRollKey.func_151463_i())) {
                this.plane.pressKey(11, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.rightRollKey.func_151463_i())) {
                this.plane.pressKey(12, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.gearKey.func_151463_i())) {
                this.plane.pressKey(13, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.doorKey.func_151463_i())) {
                this.plane.pressKey(14, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.modeKey.func_151463_i())) {
                this.plane.pressKey(15, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.trimKey.func_151463_i())) {
                this.plane.pressKey(16, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.flareKey.func_151463_i())) {
                this.plane.pressKey(18, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.nintendoSwitch.func_151463_i())) {
                this.plane.pressKey(19, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.s0.func_151463_i())) {
                this.plane.pressKey(20, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.s1.func_151463_i())) {
                this.plane.pressKey(21, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.s2.func_151463_i())) {
                this.plane.pressKey(22, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.s3.func_151463_i())) {
                this.plane.pressKey(23, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.s4.func_151463_i())) {
                this.plane.pressKey(24, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.s5.func_151463_i())) {
                this.plane.pressKey(25, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.s6.func_151463_i())) {
                this.plane.pressKey(26, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.s7.func_151463_i())) {
                this.plane.pressKey(27, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.s8.func_151463_i())) {
                this.plane.pressKey(28, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.s9.func_151463_i())) {
                this.plane.pressKey(29, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.artilleryMode.func_151463_i())) {
                this.plane.pressKey(33, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.repairKey.func_151463_i())) {
                this.plane.pressKey(34, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.activeRadar.func_151463_i())) {
                this.plane.pressKey(35, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.switchWeapon.func_151463_i())) {
                this.plane.pressKey(36, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.missileUp.func_151463_i())) {
                this.plane.pressKey(37, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.missileDown.func_151463_i())) {
                this.plane.pressKey(38, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.missileLeft.func_151463_i())) {
                this.plane.pressKey(39, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.missileRight.func_151463_i())) {
                this.plane.pressKey(40, player);
            }
            if (FlansMod.proxy.keyDown(KeyInputHandler.targetSwitch.func_151463_i())) {
                this.plane.pressKey(41, player);
            }
            if (!this.getOut && FlansMod.proxy.keyDown(KeyInputHandler.eject.func_151463_i())) {
                this.getOut = true;
                this.plane.updateKeyHeldState(30, true);
            }
            if (this.getOut && FlansMod.proxy.keyDown(KeyInputHandler.eject.func_151463_i())) {
                this.getOut = false;
                this.plane.updateKeyHeldState(30, false);
            }
            if (!this.getOut && FlansMod.proxy.keyDown(KeyInputHandler.openBorders.func_151463_i())) {
                this.getIn = true;
                this.plane.updateKeyHeldState(31, true);
            }
            if (this.getOut && FlansMod.proxy.keyDown(KeyInputHandler.openBorders.func_151463_i())) {
                this.getIn = false;
                this.plane.updateKeyHeldState(31, false);
            }
        } else {
            this.field_146297_k.func_147108_a(null);
        }
    }

    private void syncExternalZoomKeybinds() {
        if (this.field_146297_k == null || this.field_146297_k.field_71474_y == null || this.field_146297_k.field_71474_y.field_74324_K == null) {
            return;
        }
        for (KeyBinding keyBinding : this.field_146297_k.field_71474_y.field_74324_K) {
            String description;
            if (keyBinding == null || (description = keyBinding.func_151464_g()) == null || description.toLowerCase().indexOf("zoom") < 0) continue;
            int keyCode = keyBinding.func_151463_i();
            boolean down = keyCode < 0 ? Mouse.isButtonDown((int)(keyCode + 100)) : Keyboard.isKeyDown((int)keyCode);
            KeyBinding.func_74510_a((int)keyCode, (boolean)down);
        }
        this.syncAngelicaZoom();
    }

    private static boolean findAngelicaZoom() {
        if (angelicaZoomLookupTried) {
            return angelicaZoomClass != null;
        }
        angelicaZoomLookupTried = true;
        try {
            angelicaZoomClass = Class.forName("com.gtnewhorizons.angelica.zoom.Zoom");
            angelicaGetZoomKey = angelicaZoomClass.getMethod("getZoomKey", new Class[0]);
            angelicaModifyZoom = angelicaZoomClass.getMethod("modifyZoom", Integer.TYPE);
            angelicaResetZoom = angelicaZoomClass.getMethod("resetZoom", new Class[0]);
            angelicaUpdateZoomLerp = angelicaZoomClass.getMethod("updateZoomLerp", new Class[0]);
            angelicaZoomEnabled = angelicaZoomClass.getDeclaredField("zoomEnabled");
            angelicaZoomEnabled.setAccessible(true);
        }
        catch (Throwable ignored) {
            angelicaZoomClass = null;
        }
        return angelicaZoomClass != null;
    }

    private boolean isAngelicaZoomKeyDown() {
        if (!GuiDriveableController.findAngelicaZoom()) {
            return false;
        }
        try {
            KeyBinding zoomKey = (KeyBinding)angelicaGetZoomKey.invoke(null, new Object[0]);
            if (zoomKey == null || zoomKey.func_151463_i() == 0) {
                return false;
            }
            int keyCode = zoomKey.func_151463_i();
            boolean down = keyCode < 0 ? Mouse.isButtonDown((int)(keyCode + 100)) : Keyboard.isKeyDown((int)keyCode);
            KeyBinding.func_74510_a((int)keyCode, (boolean)down);
            return down;
        }
        catch (Throwable ignored) {
            return false;
        }
    }

    private void syncAngelicaZoom() {
        if (!GuiDriveableController.findAngelicaZoom()) {
            return;
        }
        try {
            if (this.isAngelicaZoomKeyDown()) {
                angelicaZoomEnabled.setBoolean(null, true);
                angelicaUpdateZoomLerp.invoke(null, new Object[0]);
            } else if (angelicaZoomEnabled.getBoolean(null)) {
                angelicaResetZoom.invoke(null, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private boolean handleAngelicaZoomWheel(int dWheel) {
        if (!this.isAngelicaZoomKeyDown()) {
            return false;
        }
        try {
            angelicaModifyZoom.invoke(null, dWheel);
            angelicaZoomEnabled.setBoolean(null, true);
            angelicaUpdateZoomLerp.invoke(null, new Object[0]);
            return true;
        }
        catch (Throwable ignored) {
            return false;
        }
    }

    public boolean func_73868_f() {
        return false;
    }
}

