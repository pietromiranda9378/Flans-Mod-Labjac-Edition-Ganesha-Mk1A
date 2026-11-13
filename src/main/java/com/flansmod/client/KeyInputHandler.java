/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.FMLClientHandler
 *  cpw.mods.fml.client.registry.ClientRegistry
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.gameevent.InputEvent$KeyInputEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$ClientTickEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$Phase
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.client.gui.GuiChat
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.world.World
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
package com.flansmod.client;

import com.flansmod.api.IControllable;
import com.flansmod.client.FlansModClient;
import com.flansmod.client.RemoteDroneClientControl;
import com.flansmod.client.TickHandlerClient;
import com.flansmod.client.gui.GuiDriveableFuel;
import com.flansmod.client.gui.GuiDriveableInventory;
import com.flansmod.client.gui.GuiDriveableMenu;
import com.flansmod.client.gui.GuiModOptions;
import com.flansmod.client.gui.GuiSelectAmmo;
import com.flansmod.client.gui.teams.GuiTeamScores;
import com.flansmod.client.gui.teams.GuiTeamSelect;
import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.network.PacketBolterino;
import com.flansmod.common.network.PacketChangeZoom;
import com.flansmod.common.network.PacketGunMode;
import com.flansmod.common.network.PacketOpenGunModTable;
import com.flansmod.common.network.PacketReload;
import com.flansmod.common.network.PacketRemoteDroneControl;
import com.flansmod.common.network.PacketRequestDebug;
import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.InputEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

@SideOnly(value=Side.CLIENT)
public class KeyInputHandler {
    private boolean remoteInventoryKeyHeld;
    private int remoteGuiHeartbeatTick;
    private int manualMissileControlEntityId = Integer.MIN_VALUE;
    private boolean manualMissileUpHeld;
    private boolean manualMissileDownHeld;
    private boolean manualMissileLeftHeld;
    private boolean manualMissileRightHeld;
    private boolean increaseZoomHeld;
    private boolean decreaseZoomHeld;
    public static KeyBinding downKey = new KeyBinding("Down key / Gunsight", 29, "Flan's Mod");
    public static KeyBinding inventoryKey = new KeyBinding("Inventory key", 19, "Flan's Mod");
    public static KeyBinding gunKey = new KeyBinding("Docking Key", 34, "Flan's Mod");
    public static KeyBinding controlSwitchKey = new KeyBinding("Surface key / Control Switch key", 46, "Flan's Mod");
    public static KeyBinding bombKey = new KeyBinding("Undocking Key", 36, "Flan's Mod");
    public static KeyBinding reloadKey = new KeyBinding("Reload key", 19, "Flan's Mod");
    public static KeyBinding gunModeKey = new KeyBinding("Gun Mode", 33, "Flan's Mod");
    public static KeyBinding teamsMenuKey = new KeyBinding("Teams Menu Key", 34, "Flan's Mod");
    public static KeyBinding teamsScoresKey = new KeyBinding("Teams Scores Key", 35, "Flan's Mod");
    public static KeyBinding leftRollKey = new KeyBinding("Roll Left / Turret Lock", 44, "Flan's Mod");
    public static KeyBinding rightRollKey = new KeyBinding("Roll Right / Turret Unlock", 45, "Flan's Mod");
    public static KeyBinding gearKey = new KeyBinding("Gear Up / Down Key / Manual Pitch Down", 38, "Flan's Mod");
    public static KeyBinding doorKey = new KeyBinding("Radar Range / Door Toggle Key", 37, "Flan's Mod");
    public static KeyBinding modeKey = new KeyBinding("Dive Key / VTOL / Manual Pitch Up", 47, "Flan's Mod");
    public static KeyBinding flareKey = new KeyBinding("Flare Key / Ship Repair", 49, "Flan's Mod");
    public static KeyBinding trimKey = new KeyBinding("Afterburner / WEP Key", 33, "Flan's Mod");
    public static KeyBinding debugKey = new KeyBinding("Debug Key", 68, "Flan's Mod");
    public static KeyBinding reloadModelsKey = new KeyBinding("Reload Models Key", 67, "Flan's Mod");
    public static KeyBinding secondaryKey = new KeyBinding("Select Gun Underbarrel", 37, "Flan's Mod");
    public static KeyBinding optionsKey = new KeyBinding("Mod Options", 39, "Flan's Mod");
    public static KeyBinding nintendoSwitch = new KeyBinding("Bombsight Toggle", 33, "Flan's Mod");
    public static KeyBinding selectPreferredAmmo = new KeyBinding("Select Preferred Ammo key", 51, "Flan's Mod");
    public static KeyBinding editGunAttachmentsKey = new KeyBinding("Edit Gun Attachments", 40, "Flan's Mod");
    public static KeyBinding s0 = new KeyBinding("Driver Seat", 11, "Flan's Mod");
    public static KeyBinding s1 = new KeyBinding("Passenger Gun 1", 2, "Flan's Mod");
    public static KeyBinding s2 = new KeyBinding("Passenger Gun 2", 3, "Flan's Mod");
    public static KeyBinding s3 = new KeyBinding("Passenger Gun 3", 4, "Flan's Mod");
    public static KeyBinding s4 = new KeyBinding("Passenger Gun 4", 5, "Flan's Mod");
    public static KeyBinding s5 = new KeyBinding("Passenger Gun 5", 6, "Flan's Mod");
    public static KeyBinding s6 = new KeyBinding("Passenger Gun 6", 7, "Flan's Mod");
    public static KeyBinding s7 = new KeyBinding("Passenger Gun 7", 8, "Flan's Mod");
    public static KeyBinding s8 = new KeyBinding("Passenger Gun 8", 9, "Flan's Mod");
    public static KeyBinding s9 = new KeyBinding("Passenger Gun 9", 10, "Flan's Mod");
    public static KeyBinding eject = new KeyBinding("Fire Passenger Guns", 24, "Flan's Mod");
    public static KeyBinding openBorders = new KeyBinding("Evict/Allow Passengers", 25, "Flan's Mod");
    public static KeyBinding bolterino = new KeyBinding("Manual Gun Loading", 46, "Flan's Mod");
    public static KeyBinding thermal = new KeyBinding("Thermal / Night Sight", 21, "Flan's Mod");
    public static KeyBinding artilleryMode = new KeyBinding("Magic Camera", 22, "Flan's Mod");
    public static KeyBinding fcsRangefinder = new KeyBinding("FCS Rangefinder", 82, "Flan's Mod");
    public static KeyBinding fcsResetRange = new KeyBinding("FCS Reset Range", 79, "Flan's Mod");
    public static KeyBinding stabilizerKey = new KeyBinding("Toggle Sight Stabilizer", 35, "Flan's Mod");
    public static KeyBinding repairKey = new KeyBinding("Repair Key", 23, "Flan's Mod");
    public static KeyBinding activeRadar = new KeyBinding("Active Radar Toggle", 66, "Flan's Mod");
    public static KeyBinding switchWeapon = new KeyBinding("Ammo Switch", 48, "Flan's Mod");
    public static KeyBinding missileUp = new KeyBinding("Missile Up", 200, "Flan's Mod");
    public static KeyBinding missileDown = new KeyBinding("Missile Down", 208, "Flan's Mod");
    public static KeyBinding missileLeft = new KeyBinding("Missile Left", 203, "Flan's Mod");
    public static KeyBinding missileRight = new KeyBinding("Missile Right", 205, "Flan's Mod");
    public static KeyBinding targetSwitch = new KeyBinding("Switch Missile Target Lock", 50, "Flan's Mod");
    public static KeyBinding increaseZoom = new KeyBinding("Increase Scope Zoom", 200, "Flan's Mod");
    public static KeyBinding decreaseZoom = new KeyBinding("Decrease Scope Zoom", 208, "Flan's Mod");
    Minecraft mc;

    public KeyInputHandler() {
        ClientRegistry.registerKeyBinding((KeyBinding)downKey);
        ClientRegistry.registerKeyBinding((KeyBinding)inventoryKey);
        ClientRegistry.registerKeyBinding((KeyBinding)gunKey);
        ClientRegistry.registerKeyBinding((KeyBinding)controlSwitchKey);
        ClientRegistry.registerKeyBinding((KeyBinding)bombKey);
        ClientRegistry.registerKeyBinding((KeyBinding)reloadKey);
        ClientRegistry.registerKeyBinding((KeyBinding)gunModeKey);
        ClientRegistry.registerKeyBinding((KeyBinding)teamsMenuKey);
        ClientRegistry.registerKeyBinding((KeyBinding)teamsScoresKey);
        ClientRegistry.registerKeyBinding((KeyBinding)leftRollKey);
        ClientRegistry.registerKeyBinding((KeyBinding)rightRollKey);
        ClientRegistry.registerKeyBinding((KeyBinding)gearKey);
        ClientRegistry.registerKeyBinding((KeyBinding)doorKey);
        ClientRegistry.registerKeyBinding((KeyBinding)trimKey);
        ClientRegistry.registerKeyBinding((KeyBinding)modeKey);
        ClientRegistry.registerKeyBinding((KeyBinding)flareKey);
        ClientRegistry.registerKeyBinding((KeyBinding)debugKey);
        ClientRegistry.registerKeyBinding((KeyBinding)reloadModelsKey);
        ClientRegistry.registerKeyBinding((KeyBinding)secondaryKey);
        ClientRegistry.registerKeyBinding((KeyBinding)optionsKey);
        ClientRegistry.registerKeyBinding((KeyBinding)selectPreferredAmmo);
        ClientRegistry.registerKeyBinding((KeyBinding)editGunAttachmentsKey);
        ClientRegistry.registerKeyBinding((KeyBinding)nintendoSwitch);
        ClientRegistry.registerKeyBinding((KeyBinding)s0);
        ClientRegistry.registerKeyBinding((KeyBinding)s1);
        ClientRegistry.registerKeyBinding((KeyBinding)s2);
        ClientRegistry.registerKeyBinding((KeyBinding)s3);
        ClientRegistry.registerKeyBinding((KeyBinding)s4);
        ClientRegistry.registerKeyBinding((KeyBinding)s5);
        ClientRegistry.registerKeyBinding((KeyBinding)s6);
        ClientRegistry.registerKeyBinding((KeyBinding)s7);
        ClientRegistry.registerKeyBinding((KeyBinding)s8);
        ClientRegistry.registerKeyBinding((KeyBinding)s9);
        ClientRegistry.registerKeyBinding((KeyBinding)eject);
        ClientRegistry.registerKeyBinding((KeyBinding)openBorders);
        ClientRegistry.registerKeyBinding((KeyBinding)thermal);
        ClientRegistry.registerKeyBinding((KeyBinding)artilleryMode);
        ClientRegistry.registerKeyBinding((KeyBinding)fcsRangefinder);
        ClientRegistry.registerKeyBinding((KeyBinding)fcsResetRange);
        ClientRegistry.registerKeyBinding((KeyBinding)stabilizerKey);
        ClientRegistry.registerKeyBinding((KeyBinding)bolterino);
        ClientRegistry.registerKeyBinding((KeyBinding)repairKey);
        ClientRegistry.registerKeyBinding((KeyBinding)activeRadar);
        ClientRegistry.registerKeyBinding((KeyBinding)switchWeapon);
        ClientRegistry.registerKeyBinding((KeyBinding)missileUp);
        ClientRegistry.registerKeyBinding((KeyBinding)missileDown);
        ClientRegistry.registerKeyBinding((KeyBinding)missileLeft);
        ClientRegistry.registerKeyBinding((KeyBinding)missileRight);
        ClientRegistry.registerKeyBinding((KeyBinding)targetSwitch);
        ClientRegistry.registerKeyBinding((KeyBinding)increaseZoom);
        ClientRegistry.registerKeyBinding((KeyBinding)decreaseZoom);
        this.mc = Minecraft.func_71410_x();
    }

    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        if (FMLClientHandler.instance().isGUIOpen(GuiChat.class) || this.mc.field_71462_r != null) {
            return;
        }
        EntityClientPlayerMP player = this.mc.field_71439_g;
        Entity ridingEntity = player.field_70154_o;
        if (fcsRangefinder.func_151468_f()) {
            TickHandlerClient.requestFcsRange();
        }
        if (fcsResetRange.func_151468_f()) {
            TickHandlerClient.requestFcsReset();
        }
        if (teamsMenuKey.func_151468_f()) {
            this.mc.func_147108_a((GuiScreen)new GuiTeamSelect());
            return;
        }
        if (teamsScoresKey.func_151468_f()) {
            this.mc.func_147108_a((GuiScreen)new GuiTeamScores());
            return;
        }
        if (reloadKey.func_151468_f() && FlansModClient.shootTime(false) <= 0.0f && FlansModClient.switchTime <= 0.0f) {
            FlansMod.getPacketHandler().sendToServer(new PacketReload(false, FlansModClient.combineAmmoOnReload, FlansModClient.ammoToUpperInventoryOnReload));
            return;
        }
        if (selectPreferredAmmo.func_151468_f() && FlansModClient.shootTime(false) <= 0.0f) {
            this.mc.func_147108_a((GuiScreen)new GuiSelectAmmo());
            return;
        }
        if (editGunAttachmentsKey.func_151468_f()) {
            ItemStack heldItem = player.func_70694_bm();
            if (heldItem != null && heldItem.func_77973_b() instanceof ItemGun) {
                ItemGun gun = (ItemGun)heldItem.func_77973_b();
                if (!gun.type.deployable) {
                    FlansMod.getPacketHandler().sendToServer(new PacketOpenGunModTable());
                }
            }
            return;
        }
        if (gunModeKey.func_151468_f()) {
            FlansMod.getPacketHandler().sendToServer(new PacketGunMode(1));
            return;
        }
        if (bolterino.func_151468_f()) {
            FlansMod.getPacketHandler().sendToServer(new PacketBolterino(true));
            return;
        }
        if (secondaryKey.func_151468_f() && FlansModClient.switchTime <= 0.0f) {
            FlansMod.getPacketHandler().sendToServer(new PacketGunMode(2));
            return;
        }
        if (debugKey.func_151468_f()) {
            if (FlansMod.DEBUG) {
                FlansMod.packetHandler.sendToServer(new PacketRequestDebug(false));
                FlansMod.DEBUG = false;
            } else {
                FlansMod.packetHandler.sendToServer(new PacketRequestDebug(true));
            }
        }
        if (reloadModelsKey.func_151468_f()) {
            FlansModClient.reloadModels(Keyboard.isKeyDown((int)42));
        }
        if (optionsKey.func_151468_f()) {
            this.mc.func_147108_a((GuiScreen)new GuiModOptions());
        }
        if (ridingEntity instanceof IControllable) {
            IControllable riding = (IControllable)ridingEntity;
            if (this.mc.field_71474_y.field_74351_w.func_151468_f()) {
                riding.pressKey(0, (EntityPlayer)player);
            }
            if (this.mc.field_71474_y.field_74368_y.func_151468_f()) {
                riding.pressKey(1, (EntityPlayer)player);
            }
            if (this.mc.field_71474_y.field_74370_x.func_151468_f()) {
                riding.pressKey(2, (EntityPlayer)player);
            }
            if (this.mc.field_71474_y.field_74366_z.func_151468_f()) {
                riding.pressKey(3, (EntityPlayer)player);
            }
            if (this.mc.field_71474_y.field_74314_A.func_151468_f()) {
                riding.pressKey(4, (EntityPlayer)player);
            }
            if (downKey.func_151468_f()) {
                riding.pressKey(5, (EntityPlayer)player);
            }
            if (this.mc.field_71474_y.field_74311_E.func_151468_f()) {
                riding.pressKey(6, (EntityPlayer)player);
            }
            if (this.mc.field_71474_y.field_151445_Q.func_151468_f() || inventoryKey.func_151468_f()) {
                riding.pressKey(7, (EntityPlayer)player);
            }
            if (bombKey.func_151468_f()) {
                riding.pressKey(8, (EntityPlayer)player);
            }
            if (gunKey.func_151468_f()) {
                riding.pressKey(9, (EntityPlayer)player);
            }
            if (controlSwitchKey.func_151468_f()) {
                riding.pressKey(10, (EntityPlayer)player);
            }
            if (leftRollKey.func_151468_f()) {
                riding.pressKey(11, (EntityPlayer)player);
            }
            if (rightRollKey.func_151468_f()) {
                riding.pressKey(12, (EntityPlayer)player);
            }
            if (gearKey.func_151468_f()) {
                riding.pressKey(13, (EntityPlayer)player);
            }
            if (doorKey.func_151468_f()) {
                riding.pressKey(14, (EntityPlayer)player);
            }
            if (modeKey.func_151468_f()) {
                riding.pressKey(15, (EntityPlayer)player);
            }
            if (trimKey.func_151468_f()) {
                riding.pressKey(16, (EntityPlayer)player);
            }
            if (flareKey.func_151468_f()) {
                riding.pressKey(18, (EntityPlayer)player);
            }
            if (nintendoSwitch.func_151468_f()) {
                riding.pressKey(19, (EntityPlayer)player);
            }
            if (s0.func_151468_f()) {
                riding.pressKey(20, (EntityPlayer)player);
            }
            if (s1.func_151468_f()) {
                riding.pressKey(21, (EntityPlayer)player);
            }
            if (s2.func_151468_f()) {
                riding.pressKey(22, (EntityPlayer)player);
            }
            if (s3.func_151468_f()) {
                riding.pressKey(23, (EntityPlayer)player);
            }
            if (s4.func_151468_f()) {
                riding.pressKey(24, (EntityPlayer)player);
            }
            if (s5.func_151468_f()) {
                riding.pressKey(25, (EntityPlayer)player);
            }
            if (s6.func_151468_f()) {
                riding.pressKey(26, (EntityPlayer)player);
            }
            if (s7.func_151468_f()) {
                riding.pressKey(27, (EntityPlayer)player);
            }
            if (s8.func_151468_f()) {
                riding.pressKey(28, (EntityPlayer)player);
            }
            if (s9.func_151468_f()) {
                riding.pressKey(29, (EntityPlayer)player);
            }
            if (eject.func_151468_f()) {
                riding.pressKey(30, (EntityPlayer)player);
            }
            if (openBorders.func_151468_f()) {
                riding.pressKey(31, (EntityPlayer)player);
            }
            if (thermal.func_151468_f()) {
                riding.pressKey(32, (EntityPlayer)player);
            }
            if (artilleryMode.func_151468_f()) {
                riding.pressKey(33, (EntityPlayer)player);
            }
            if (repairKey.func_151468_f()) {
                riding.pressKey(34, (EntityPlayer)player);
            }
            if (activeRadar.func_151468_f()) {
                riding.pressKey(35, (EntityPlayer)player);
            }
            if (switchWeapon.func_151468_f()) {
                riding.pressKey(36, (EntityPlayer)player);
            }
            if (missileUp.func_151468_f()) {
                riding.pressKey(37, (EntityPlayer)player);
            }
            if (missileDown.func_151468_f()) {
                riding.pressKey(38, (EntityPlayer)player);
            }
            if (missileLeft.func_151468_f()) {
                riding.pressKey(39, (EntityPlayer)player);
            }
            if (missileRight.func_151468_f()) {
                riding.pressKey(40, (EntityPlayer)player);
            }
            if (targetSwitch.func_151468_f()) {
                riding.pressKey(41, (EntityPlayer)player);
            }
            if (stabilizerKey.func_151468_f()) {
                riding.pressKey(42, (EntityPlayer)player);
            }
        }
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || this.mc == null || this.mc.field_71439_g == null) {
            return;
        }
        this.pollVariableZoomControls();
        this.pollManualMissileControls();
        EntityPlane remotePlane = RemoteDroneClientControl.getActivePlane();
        if (remotePlane == null) {
            this.remoteInventoryKeyHeld = false;
            this.remoteGuiHeartbeatTick = 0;
            return;
        }
        boolean inventoryDown = KeyInputHandler.isKeyDown(inventoryKey.func_151463_i());
        if (inventoryDown && !this.remoteInventoryKeyHeld && this.mc.field_71462_r == null) {
            FlansMod.proxy.openDriveableMenu((EntityPlayer)this.mc.field_71439_g, (World)this.mc.field_71441_e, remotePlane);
        }
        this.remoteInventoryKeyHeld = inventoryDown;
        if (KeyInputHandler.isRemoteDriveableGui(this.mc.field_71462_r) && ++this.remoteGuiHeartbeatTick >= 10) {
            this.remoteGuiHeartbeatTick = 0;
            FlansMod.getPacketHandler().sendToServer(new PacketRemoteDroneControl(remotePlane.func_145782_y(), remotePlane.getPersistentID(), false, false, false, false, false, false, 0.0f, 0.0f));
        }
    }

    private void pollVariableZoomControls() {
        boolean decreaseDown;
        boolean acceptInput = this.mc.field_71462_r == null && !FlansModClient.ironSightCalibration;
        boolean increaseDown = acceptInput && KeyInputHandler.isBindingDown(increaseZoom);
        boolean bl = decreaseDown = acceptInput && KeyInputHandler.isBindingDown(decreaseZoom);
        if (increaseDown && !this.increaseZoomHeld) {
            this.changeVariableZoom(true);
        }
        if (decreaseDown && !this.decreaseZoomHeld) {
            this.changeVariableZoom(false);
        }
        this.increaseZoomHeld = increaseDown;
        this.decreaseZoomHeld = decreaseDown;
    }

    private void changeVariableZoom(boolean increase) {
        boolean changed;
        ItemStack heldItem = this.mc.field_71439_g.func_70694_bm();
        if (heldItem == null || !(heldItem.func_77973_b() instanceof ItemGun)) {
            return;
        }
        ItemGun gun = (ItemGun)heldItem.func_77973_b();
        if (!gun.type.getCurrentScope(heldItem).hasVariableZoom()) {
            return;
        }
        boolean bl = changed = increase ? gun.increaseZoom(heldItem) : gun.decreaseZoom(heldItem);
        if (changed) {
            FlansModClient.lastZoomLevel = gun.getCurrentVariableZoom(heldItem);
        }
        FlansMod.getPacketHandler().sendToServer(new PacketChangeZoom(increase));
    }

    private void pollManualMissileControls() {
        Entity ridingEntity = this.mc.field_71439_g.field_70154_o;
        if (!(ridingEntity instanceof IControllable)) {
            this.manualMissileControlEntityId = Integer.MIN_VALUE;
            this.manualMissileDownHeld = false;
            this.manualMissileUpHeld = false;
            this.manualMissileRightHeld = false;
            this.manualMissileLeftHeld = false;
            return;
        }
        boolean acceptInput = this.mc.field_71462_r == null;
        boolean up = acceptInput && KeyInputHandler.isKeyDown(missileUp.func_151463_i());
        boolean down = acceptInput && KeyInputHandler.isKeyDown(missileDown.func_151463_i());
        boolean left = acceptInput && KeyInputHandler.isKeyDown(missileLeft.func_151463_i());
        boolean right = acceptInput && KeyInputHandler.isKeyDown(missileRight.func_151463_i());
        boolean newController = ridingEntity.func_145782_y() != this.manualMissileControlEntityId;
        IControllable controllable = (IControllable)ridingEntity;
        if (newController || up != this.manualMissileUpHeld) {
            controllable.updateKeyHeldState(37, up);
        }
        if (newController || down != this.manualMissileDownHeld) {
            controllable.updateKeyHeldState(38, down);
        }
        if (newController || left != this.manualMissileLeftHeld) {
            controllable.updateKeyHeldState(39, left);
        }
        if (newController || right != this.manualMissileRightHeld) {
            controllable.updateKeyHeldState(40, right);
        }
        this.manualMissileControlEntityId = ridingEntity.func_145782_y();
        this.manualMissileUpHeld = up;
        this.manualMissileDownHeld = down;
        this.manualMissileLeftHeld = left;
        this.manualMissileRightHeld = right;
    }

    private static boolean isKeyDown(int keyCode) {
        return keyCode >= 0 && Keyboard.isKeyDown((int)keyCode);
    }

    private static boolean isBindingDown(KeyBinding binding) {
        int keyCode = binding.func_151463_i();
        return keyCode < 0 ? Mouse.isButtonDown((int)(keyCode + 100)) : Keyboard.isKeyDown((int)keyCode);
    }

    private static boolean isRemoteDriveableGui(Object screen) {
        return screen instanceof GuiDriveableMenu || screen instanceof GuiDriveableInventory || screen instanceof GuiDriveableFuel;
    }
}

