/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.ObfuscationReflectionHelper
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.client.renderer.EntityRenderer
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.item.ItemStack
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
package com.flansmod.client;

import com.flansmod.client.KeyInputHandler;
import com.flansmod.client.gui.GuiDriveableController;
import com.flansmod.common.FlansMod;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.EnumRemoteDroneFlightMode;
import com.flansmod.common.driveables.ItemRemoteDroneController;
import com.flansmod.common.driveables.Seat;
import com.flansmod.common.network.PacketRemoteDroneAction;
import com.flansmod.common.network.PacketRemoteDroneControl;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.common.ObfuscationReflectionHelper;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class RemoteDroneClientControl {
    private static int lastInputTick = Integer.MIN_VALUE;
    private static float queuedMouseX;
    private static float queuedMouseY;
    private static boolean remoteActive;
    private static EntityPlane activePlane;
    private static boolean movementKeysSuppressed;
    private static boolean cameraRollApplied;
    private static boolean cameraDistanceApplied;
    private static float savedThirdPersonDistance;
    private static boolean freeLook;
    private static boolean remoteThermalActive;
    private static boolean freeLookKeyHeld;
    private static float freeLookYaw;
    private static float freeLookPitch;
    private static int missingPlaneTicks;
    private static int actionSequence;
    private static boolean cameraPoseInitialized;
    private static double smoothedCameraX;
    private static double smoothedCameraY;
    private static double smoothedCameraZ;
    private static long lastCameraFrameNanos;
    private static int lastCameraPerspective;
    private static boolean quadViewPoseInitialized;
    private static float smoothedQuadYaw;
    private static float smoothedQuadPitch;
    private static float smoothedQuadRoll;
    private static long lastQuadViewFrameNanos;
    private static int lastQuadViewPlaneId;
    private static long droneStaticUntilNanos;
    private static boolean savedForwardKey;
    private static boolean savedBackKey;
    private static boolean savedLeftKey;
    private static boolean savedRightKey;
    private static boolean savedJumpKey;
    private static boolean savedSneakKey;

    private RemoteDroneClientControl() {
    }

    public static EntityPlane getActivePlane() {
        return remoteActive && activePlane != null ? activePlane : null;
    }

    public static EntitySeat getActivePilotSeat() {
        EntityPlane plane = RemoteDroneClientControl.getActivePlane();
        if (plane == null || plane.field_70128_L || plane.seats == null || plane.seats.length == 0) {
            return null;
        }
        EntitySeat seat = plane.seats[0];
        return seat != null && seat.driveable == plane ? seat : null;
    }

    public static boolean isThermalActive() {
        return remoteActive && activePlane != null && remoteThermalActive;
    }

    public static boolean isFirstPersonQuadcopterView() {
        EntityPlane plane = RemoteDroneClientControl.getActivePlane();
        Minecraft mc = Minecraft.func_71410_x();
        return plane != null && mc != null && mc.field_71474_y.field_74320_O == 0 && plane.getPlaneType() != null && plane.getPlaneType().remoteDroneFlightMode == EnumRemoteDroneFlightMode.QUADCOPTER;
    }

    public static boolean isDroneStaticActive() {
        return System.nanoTime() < droneStaticUntilNanos;
    }

    public static void beginDroneStatic() {
        Minecraft mc;
        long now = System.nanoTime();
        if (now >= droneStaticUntilNanos && activePlane != null && activePlane.getPlaneType() != null && RemoteDroneClientControl.activePlane.getPlaneType().remoteDroneStaticSound != null && !RemoteDroneClientControl.activePlane.getPlaneType().remoteDroneStaticSound.isEmpty() && (mc = Minecraft.func_71410_x()) != null && mc.field_71439_g != null) {
            mc.field_71439_g.func_85030_a(RemoteDroneClientControl.activePlane.getPlaneType().remoteDroneStaticSound, 1.0f, 1.0f);
        }
        droneStaticUntilNanos = Math.max(droneStaticUntilNanos, now + 1250000000L);
    }

    public static boolean controls(Entity plane) {
        return remoteActive && activePlane != null && activePlane == plane;
    }

    public static boolean sendAircraftAction(int key) {
        EntityPlane plane = RemoteDroneClientControl.getActivePlane();
        if (plane == null) {
            return false;
        }
        if (key == 32) {
            EntitySeat pilotSeat = RemoteDroneClientControl.getActivePilotSeat();
            boolean configuredChannel = false;
            if (pilotSeat != null && pilotSeat.seatInfo != null) {
                boolean bl = configuredChannel = pilotSeat.seatInfo.getGunsightCount() > 0 && pilotSeat.applyRemoteOpticsKey(key);
                if (configuredChannel) {
                    remoteThermalActive = pilotSeat.seatInfo.isThermalGunsight(pilotSeat.currentGunsight);
                }
            }
            if (!configuredChannel) {
                remoteThermalActive = !remoteThermalActive;
            }
        }
        FlansMod.getPacketHandler().sendToServer(new PacketRemoteDroneAction(plane.func_145782_y(), plane.getPersistentID(), key, ++actionSequence));
        return true;
    }

    public static void captureControllerMouse(int deltaX, int deltaY) {
        if (!remoteActive || activePlane == null) {
            return;
        }
        if (freeLook) {
            freeLookYaw += (float)deltaX * 0.15f;
            freeLookPitch = Math.max(-89.0f, Math.min(89.0f, freeLookPitch - (float)deltaY * 0.15f));
            return;
        }
        queuedMouseX += (float)deltaX;
        queuedMouseY += (float)deltaY;
    }

    private static boolean isQuadcopterDrone() {
        return activePlane != null && activePlane.getPlaneType() != null && RemoteDroneClientControl.activePlane.getPlaneType().remoteDroneFlightMode == EnumRemoteDroneFlightMode.QUADCOPTER;
    }

    public static void update(Minecraft mc, float partialTicks) {
        int tick;
        EntityPlane plane;
        if (mc == null || mc.field_71439_g == null || mc.field_71441_e == null) {
            RemoteDroneClientControl.reset(mc);
            return;
        }
        ItemStack held = mc.field_71439_g.func_71045_bC();
        if (!(ItemRemoteDroneController.isController(held) && ItemRemoteDroneController.isLinked(held) && held.field_77990_d.func_74767_n("RemoteDroneActive"))) {
            RemoteDroneClientControl.reset(mc);
            return;
        }
        UUID id = ItemRemoteDroneController.getLinkedId(held);
        int entityId = ItemRemoteDroneController.getLinkedEntityId(held);
        Entity entity = mc.field_71441_e.func_73045_a(entityId);
        EntityPlane entityPlane = plane = entity instanceof EntityPlane ? (EntityPlane)entity : null;
        if (plane != null && plane.field_70128_L && remoteActive && activePlane == plane) {
            RemoteDroneClientControl.beginDroneStatic();
        }
        if (plane == null || !plane.isRemoteDrone()) {
            if (remoteActive && activePlane != null && RemoteDroneClientControl.activePlane.field_70128_L) {
                RemoteDroneClientControl.beginDroneStatic();
            }
            if (remoteActive && activePlane != null && activePlane.func_145782_y() == entityId && missingPlaneTicks++ < 100) {
                RemoteDroneClientControl.applyCameraPose(mc, activePlane, partialTicks);
                return;
            }
            RemoteDroneClientControl.reset(mc);
            return;
        }
        missingPlaneTicks = 0;
        if (!remoteActive) {
            remoteActive = true;
            actionSequence = 0;
        }
        activePlane = plane;
        plane.setRemoteDroneClientSessionActive(true);
        boolean freeLookKeyDown = Keyboard.isKeyDown((int)KeyInputHandler.controlSwitchKey.func_151463_i());
        if (freeLookKeyDown && !freeLookKeyHeld) {
            freeLook = !freeLook;
            freeLookYaw = 0.0f;
            freeLookPitch = 0.0f;
        }
        freeLookKeyHeld = freeLookKeyDown;
        boolean driveableControllerOpen = mc.field_71462_r instanceof GuiDriveableController;
        if (mc.field_71462_r != null && !driveableControllerOpen) {
            int guiTick = (int)mc.field_71441_e.func_82737_E();
            if (guiTick != lastInputTick) {
                lastInputTick = guiTick;
                FlansMod.getPacketHandler().sendToServer(new PacketRemoteDroneControl(entityId, id, false, false, false, false, false, false, 0.0f, 0.0f));
            }
            RemoteDroneClientControl.applyCameraPose(mc, plane, partialTicks);
            return;
        }
        if (!driveableControllerOpen) {
            RemoteDroneClientControl.captureControllerMouse(mc.field_71417_B.field_74377_a, mc.field_71417_B.field_74375_b);
        }
        if ((tick = (int)mc.field_71441_e.func_82737_E()) != lastInputTick) {
            lastInputTick = tick;
            boolean forward = Keyboard.isKeyDown((int)mc.field_71474_y.field_74351_w.func_151463_i());
            boolean backward = Keyboard.isKeyDown((int)mc.field_71474_y.field_74368_y.func_151463_i());
            boolean left = Keyboard.isKeyDown((int)mc.field_71474_y.field_74370_x.func_151463_i());
            boolean right = Keyboard.isKeyDown((int)mc.field_71474_y.field_74366_z.func_151463_i());
            boolean ascend = Keyboard.isKeyDown((int)mc.field_71474_y.field_74314_A.func_151463_i());
            boolean descend = Keyboard.isKeyDown((int)mc.field_71474_y.field_74311_E.func_151463_i());
            boolean primaryHeld = Mouse.isButtonDown((int)0);
            boolean secondaryHeld = Mouse.isButtonDown((int)1);
            plane.updateRemoteDroneClientControl(forward, backward, left, right, ascend, descend, queuedMouseX, queuedMouseY, mc.field_71439_g.field_71075_bZ.field_75098_d);
            FlansMod.getPacketHandler().sendToServer(new PacketRemoteDroneControl(entityId, id, forward, backward, left, right, ascend, descend, primaryHeld, secondaryHeld, queuedMouseX, queuedMouseY));
            queuedMouseX = 0.0f;
            queuedMouseY = 0.0f;
        }
        RemoteDroneClientControl.applyCameraPose(mc, plane, partialTicks);
    }

    private static void applyCameraPose(Minecraft mc, EntityPlane plane, float partialTicks) {
        double cameraZ;
        double cameraY;
        double cameraX;
        Seat info;
        EntitySeat pilotSeat;
        EntityClientPlayerMP player = mc.field_71439_g;
        EntityLivingBase camera = plane.getCamera();
        if (camera == null) {
            return;
        }
        RemoteDroneClientControl.applyCameraDistance(mc, plane.getCameraDistance());
        float frame = Math.max(0.0f, Math.min(1.0f, partialTicks));
        float yaw = RemoteDroneClientControl.interpolateAngle(plane.field_70126_B, plane.axes.getYaw(), frame);
        float pitch = RemoteDroneClientControl.interpolateAngle(plane.field_70127_C, plane.axes.getPitch(), frame);
        float roll = RemoteDroneClientControl.interpolateAngle(plane.prevRotationRoll, plane.axes.getRoll(), frame);
        RotatedAxes renderAxes = new RotatedAxes(yaw, pitch, roll);
        boolean firstPersonQuadcopter = mc.field_71474_y.field_74320_O == 0 && plane.getPlaneType() != null && plane.getPlaneType().remoteDroneFlightMode == EnumRemoteDroneFlightMode.QUADCOPTER;
        boolean firstPersonRemoteDrone = mc.field_71474_y.field_74320_O == 0;
        RotatedAxes cameraMountAxes = firstPersonRemoteDrone ? RemoteDroneClientControl.smoothRemoteDroneViewAxes(mc, plane, yaw, pitch, roll, firstPersonQuadcopter) : renderAxes;
        double renderX = plane.field_70142_S + (plane.field_70165_t - plane.field_70142_S) * (double)frame;
        double renderY = plane.field_70137_T + (plane.field_70163_u - plane.field_70137_T) * (double)frame;
        double renderZ = plane.field_70136_U + (plane.field_70161_v - plane.field_70136_U) * (double)frame;
        EntitySeat entitySeat = pilotSeat = plane.seats != null && plane.seats.length > 0 ? plane.seats[0] : null;
        Seat seat = pilotSeat != null && pilotSeat.seatInfo != null ? pilotSeat.seatInfo : (info = plane.getPlaneType() != null && plane.getPlaneType().seats != null && plane.getPlaneType().seats.length > 0 ? plane.getPlaneType().seats[0] : null);
        if (mc.field_71474_y.field_74320_O == 0 && info != null) {
            Vector3f localPosition = new Vector3f((float)info.x / 16.0f, (float)info.y / 16.0f, (float)info.z / 16.0f);
            if (pilotSeat != null && pilotSeat.looking != null) {
                boolean barrelSeat = info.part == EnumDriveablePart.barrel;
                RotatedAxes offsetAxes = new RotatedAxes(pilotSeat.looking.getYaw(), barrelSeat ? pilotSeat.looking.getPitch() : 0.0f, 0.0f);
                Vector3f rotatedOffset = offsetAxes.findLocalVectorGlobally(info.rotatedOffset);
                localPosition.x += rotatedOffset.x;
                localPosition.z += rotatedOffset.z;
                if (barrelSeat) {
                    localPosition.y += rotatedOffset.y;
                }
            }
            Vector3f seatOffset = cameraMountAxes.findLocalVectorGlobally(localPosition);
            cameraX = renderX + (double)seatOffset.x;
            cameraY = renderY + (double)seatOffset.y;
            cameraZ = renderZ + (double)seatOffset.z;
            Vector3f riderOffset = cameraMountAxes.findLocalVectorGlobally(new Vector3f(0.0f, (float)player.func_70033_W(), 0.0f));
            cameraX += (double)riderOffset.x;
            cameraY += (double)(riderOffset.y - (1.62f - camera.field_70129_M));
            cameraZ += (double)riderOffset.z;
        } else {
            cameraX = renderX;
            cameraY = renderY;
            cameraZ = renderZ;
        }
        if (firstPersonRemoteDrone) {
            smoothedCameraX = cameraX;
            smoothedCameraY = cameraY;
            smoothedCameraZ = cameraZ;
            cameraPoseInitialized = true;
            lastCameraFrameNanos = System.nanoTime();
            lastCameraPerspective = mc.field_71474_y.field_74320_O;
        } else {
            RemoteDroneClientControl.smoothCameraMount(cameraX, cameraY, cameraZ, mc.field_71474_y.field_74320_O);
        }
        cameraX = smoothedCameraX;
        cameraY = smoothedCameraY;
        cameraZ = smoothedCameraZ;
        camera.func_70107_b(cameraX, cameraY, cameraZ);
        camera.field_70169_q = camera.field_70142_S = cameraX;
        camera.field_70167_r = camera.field_70137_T = cameraY;
        camera.field_70166_s = camera.field_70136_U = cameraZ;
        RotatedAxes renderViewAxes = cameraMountAxes;
        float localYaw = freeLook ? freeLookYaw : 0.0f;
        float localPitch = freeLook ? freeLookPitch : 0.0f;
        camera.field_70177_z = camera.field_70126_B = -90.0f + renderViewAxes.getYaw() + localYaw;
        float cameraPitch = renderViewAxes.getPitch();
        camera.field_70125_A = camera.field_70127_C = Math.max(-89.0f, Math.min(89.0f, cameraPitch + localPitch));
        mc.field_71451_h = camera;
        RemoteDroneClientControl.setCameraRoll(mc, freeLook ? 0.0f : -renderViewAxes.getRoll());
    }

    private static RotatedAxes smoothRemoteDroneViewAxes(Minecraft mc, EntityPlane plane, float targetYaw, float targetPitch, float targetRoll, boolean quadcopter) {
        boolean snap;
        if (quadcopter) {
            return new RotatedAxes(targetYaw, targetPitch, 0.0f);
        }
        long now = System.nanoTime();
        int planeId = plane.func_145782_y();
        float strafeCommand = (Keyboard.isKeyDown((int)mc.field_71474_y.field_74370_x.func_151463_i()) ? 1.0f : 0.0f) - (Keyboard.isKeyDown((int)mc.field_71474_y.field_74366_z.func_151463_i()) ? 1.0f : 0.0f);
        float commandedRoll = plane.field_70122_E ? 0.0f : plane.getPlaneType().quadcopterMaxTiltDegrees * strafeCommand;
        boolean bl = snap = !quadViewPoseInitialized || lastQuadViewFrameNanos == 0L || lastQuadViewPlaneId != planeId;
        if (snap) {
            smoothedQuadYaw = targetYaw;
            smoothedQuadPitch = targetPitch;
            smoothedQuadRoll = targetRoll;
            quadViewPoseInitialized = true;
        } else {
            double seconds = Math.max(0.001, Math.min(0.05, (double)(now - lastQuadViewFrameNanos) / 1.0E9));
            float poseAlpha = (float)(1.0 - Math.exp(-30.0 * seconds));
            float authoritativeYaw = targetYaw;
            float authoritativePitch = targetPitch;
            float authoritativeRoll = targetRoll;
            if (plane.serverPositionTransitionTicker > 0) {
                authoritativeYaw = (float)plane.serverYaw;
                authoritativePitch = (float)plane.serverPitch;
                authoritativeRoll = (float)plane.serverRoll;
            }
            smoothedQuadYaw += RemoteDroneClientControl.wrappedAngleDelta(smoothedQuadYaw, authoritativeYaw) * poseAlpha;
            smoothedQuadPitch += RemoteDroneClientControl.wrappedAngleDelta(smoothedQuadPitch, authoritativePitch) * poseAlpha;
            float rollTarget = quadcopter ? commandedRoll : authoritativeRoll;
            float response = quadcopter ? Math.max(0.02f, Math.min(1.0f, plane.getPlaneType().quadcopterAttitudeResponse)) : 0.18f;
            float rollAlpha = 1.0f - (float)Math.pow(1.0f - response, seconds * 20.0);
            smoothedQuadRoll += RemoteDroneClientControl.wrappedAngleDelta(smoothedQuadRoll, rollTarget) * rollAlpha;
        }
        lastQuadViewFrameNanos = now;
        lastQuadViewPlaneId = planeId;
        return new RotatedAxes(smoothedQuadYaw, smoothedQuadPitch, smoothedQuadRoll);
    }

    private static float wrappedAngleDelta(float current, float target) {
        float delta;
        for (delta = target - current; delta > 180.0f; delta -= 360.0f) {
        }
        while (delta <= -180.0f) {
            delta += 360.0f;
        }
        return delta;
    }

    private static void smoothCameraMount(double targetX, double targetY, double targetZ, int perspective) {
        boolean snap;
        long now = System.nanoTime();
        double dx = targetX - smoothedCameraX;
        double dy = targetY - smoothedCameraY;
        double dz = targetZ - smoothedCameraZ;
        boolean bl = snap = !cameraPoseInitialized || perspective != lastCameraPerspective || dx * dx + dy * dy + dz * dz > 64.0 || lastCameraFrameNanos == 0L;
        if (snap) {
            smoothedCameraX = targetX;
            smoothedCameraY = targetY;
            smoothedCameraZ = targetZ;
            cameraPoseInitialized = true;
        } else {
            double seconds = Math.max(0.001, Math.min(0.05, (double)(now - lastCameraFrameNanos) / 1.0E9));
            double alpha = 1.0 - Math.exp(-60.0 * seconds);
            smoothedCameraX += dx * alpha;
            smoothedCameraY += dy * alpha;
            smoothedCameraZ += dz * alpha;
        }
        lastCameraFrameNanos = now;
        lastCameraPerspective = perspective;
    }

    private static void applyCameraDistance(Minecraft mc, float distance) {
        if (mc == null || mc.field_71460_t == null) {
            return;
        }
        try {
            if (!cameraDistanceApplied) {
                Float current = (Float)ObfuscationReflectionHelper.getPrivateValue(EntityRenderer.class, (Object)mc.field_71460_t, (String[])new String[]{"thirdPersonDistance", "E", "field_78490_B"});
                if (current != null) {
                    savedThirdPersonDistance = current.floatValue();
                }
                cameraDistanceApplied = true;
            }
            ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)mc.field_71460_t, (Object)Float.valueOf(Math.max(1.0f, distance)), (String[])new String[]{"thirdPersonDistance", "E", "field_78490_B"});
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static void restoreCameraDistance(Minecraft mc) {
        if (!cameraDistanceApplied || mc == null || mc.field_71460_t == null) {
            return;
        }
        try {
            ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)mc.field_71460_t, (Object)Float.valueOf(savedThirdPersonDistance), (String[])new String[]{"thirdPersonDistance", "E", "field_78490_B"});
        }
        catch (Exception exception) {
            // empty catch block
        }
        cameraDistanceApplied = false;
    }

    private static void setCameraRoll(Minecraft mc, float roll) {
        if (mc == null || mc.field_71460_t == null) {
            return;
        }
        boolean applied = false;
        try {
            ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)mc.field_71460_t, (Object)Float.valueOf(roll), (String[])new String[]{"camRoll", "R", "field_78495_O"});
            applied = true;
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)mc.field_71460_t, (Object)Float.valueOf(roll), (String[])new String[]{"prevCamRoll", "S", "field_78505_P"});
        }
        catch (Exception exception) {
            // empty catch block
        }
        cameraRollApplied = applied && roll != 0.0f;
    }

    public static void restoreAfterRender(Minecraft mc) {
    }

    public static void suppressPlayerMovement(Minecraft mc) {
        if (!remoteActive || mc == null || mc.field_71439_g == null || movementKeysSuppressed) {
            return;
        }
        savedForwardKey = mc.field_71474_y.field_74351_w.func_151470_d();
        savedBackKey = mc.field_71474_y.field_74368_y.func_151470_d();
        savedLeftKey = mc.field_71474_y.field_74370_x.func_151470_d();
        savedRightKey = mc.field_71474_y.field_74366_z.func_151470_d();
        savedJumpKey = mc.field_71474_y.field_74314_A.func_151470_d();
        savedSneakKey = mc.field_71474_y.field_74311_E.func_151470_d();
        KeyBinding.func_74510_a((int)mc.field_71474_y.field_74351_w.func_151463_i(), (boolean)false);
        KeyBinding.func_74510_a((int)mc.field_71474_y.field_74368_y.func_151463_i(), (boolean)false);
        KeyBinding.func_74510_a((int)mc.field_71474_y.field_74370_x.func_151463_i(), (boolean)false);
        KeyBinding.func_74510_a((int)mc.field_71474_y.field_74366_z.func_151463_i(), (boolean)false);
        KeyBinding.func_74510_a((int)mc.field_71474_y.field_74314_A.func_151463_i(), (boolean)false);
        KeyBinding.func_74510_a((int)mc.field_71474_y.field_74311_E.func_151463_i(), (boolean)false);
        mc.field_71439_g.field_71158_b.field_78900_b = 0.0f;
        mc.field_71439_g.field_71158_b.field_78902_a = 0.0f;
        mc.field_71439_g.field_71158_b.field_78901_c = false;
        mc.field_71439_g.field_71158_b.field_78899_d = false;
        movementKeysSuppressed = true;
    }

    public static void restorePlayerMovementKeys(Minecraft mc) {
        if (!movementKeysSuppressed || mc == null) {
            return;
        }
        KeyBinding.func_74510_a((int)mc.field_71474_y.field_74351_w.func_151463_i(), (boolean)savedForwardKey);
        KeyBinding.func_74510_a((int)mc.field_71474_y.field_74368_y.func_151463_i(), (boolean)savedBackKey);
        KeyBinding.func_74510_a((int)mc.field_71474_y.field_74370_x.func_151463_i(), (boolean)savedLeftKey);
        KeyBinding.func_74510_a((int)mc.field_71474_y.field_74366_z.func_151463_i(), (boolean)savedRightKey);
        KeyBinding.func_74510_a((int)mc.field_71474_y.field_74314_A.func_151463_i(), (boolean)savedJumpKey);
        KeyBinding.func_74510_a((int)mc.field_71474_y.field_74311_E.func_151463_i(), (boolean)savedSneakKey);
        movementKeysSuppressed = false;
    }

    private static float interpolateAngle(float previous, float current, float partialTicks) {
        float delta;
        for (delta = current - previous; delta > 180.0f; delta -= 360.0f) {
        }
        while (delta <= -180.0f) {
            delta += 360.0f;
        }
        return previous + delta * partialTicks;
    }

    private static void reset(Minecraft mc) {
        if (remoteActive && mc != null && mc.field_71439_g != null && activePlane != null) {
            UUID id = activePlane.getPersistentID();
            FlansMod.getPacketHandler().sendToServer(new PacketRemoteDroneControl(activePlane.func_145782_y(), id, false));
            for (ItemStack stack : mc.field_71439_g.field_71071_by.field_70462_a) {
                if (!ItemRemoteDroneController.isController(stack) || !ItemRemoteDroneController.isLinkedTo(stack, id)) continue;
                stack.field_77990_d.func_74757_a("RemoteDroneActive", false);
            }
        }
        RemoteDroneClientControl.restorePlayerMovementKeys(mc);
        if (activePlane != null) {
            activePlane.setRemoteDroneClientSessionActive(false);
        }
        activePlane = null;
        if (remoteActive && mc != null && mc.field_71439_g != null) {
            mc.field_71451_h = mc.field_71439_g;
        }
        if (cameraRollApplied) {
            RemoteDroneClientControl.setCameraRoll(mc, 0.0f);
        }
        RemoteDroneClientControl.restoreCameraDistance(mc);
        remoteActive = false;
        remoteThermalActive = false;
        queuedMouseY = 0.0f;
        queuedMouseX = 0.0f;
        lastInputTick = Integer.MIN_VALUE;
        freeLook = false;
        freeLookKeyHeld = false;
        freeLookPitch = 0.0f;
        freeLookYaw = 0.0f;
        missingPlaneTicks = 0;
        cameraPoseInitialized = false;
        lastCameraFrameNanos = 0L;
        lastCameraPerspective = -1;
        quadViewPoseInitialized = false;
        lastQuadViewFrameNanos = 0L;
        lastQuadViewPlaneId = Integer.MIN_VALUE;
    }

    static {
        savedThirdPersonDistance = 4.0f;
        lastCameraPerspective = -1;
        lastQuadViewPlaneId = Integer.MIN_VALUE;
    }
}

