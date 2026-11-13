/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.common.eventhandler.EventPriority
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$Phase
 *  cpw.mods.fml.common.gameevent.TickEvent$RenderTickEvent
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.ActiveRenderInfo
 *  net.minecraft.client.renderer.EntityRenderer
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$ElementType
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$Pre
 *  net.minecraftforge.common.MinecraftForge
 */
package com.flansmod.client;

import com.flansmod.common.FlansMod;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;

public class JourneyMapPerformanceFix {
    private static Field hfrGuiFpsField;
    private static Field mcObjectXField;
    private static Field mcObjectYField;
    private static Field mcObjectZField;
    private static boolean cameraBindingsComplete;
    private static Field mcLightmapUpdateField;
    private static boolean lightmapBindingComplete;
    private static int lightmapSkipCounter;

    public JourneyMapPerformanceFix() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        FMLCommonHandler.instance().bus().register((Object)this);
        JourneyMapPerformanceFix.initializeVanillaCameraLinks();
        JourneyMapPerformanceFix.initializeVanillaLightmapLinks();
    }

    private static void initializeVanillaCameraLinks() {
        if (cameraBindingsComplete) {
            return;
        }
        try {
            try {
                mcObjectXField = ActiveRenderInfo.class.getDeclaredField("objectX");
                mcObjectYField = ActiveRenderInfo.class.getDeclaredField("objectY");
                mcObjectZField = ActiveRenderInfo.class.getDeclaredField("objectZ");
            }
            catch (NoSuchFieldException e) {
                mcObjectXField = ActiveRenderInfo.class.getDeclaredField("field_74598_c");
                mcObjectYField = ActiveRenderInfo.class.getDeclaredField("field_74596_d");
                mcObjectZField = ActiveRenderInfo.class.getDeclaredField("field_74597_e");
            }
            mcObjectXField.setAccessible(true);
            mcObjectYField.setAccessible(true);
            mcObjectZField.setAccessible(true);
            cameraBindingsComplete = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void initializeVanillaLightmapLinks() {
        if (lightmapBindingComplete) {
            return;
        }
        try {
            try {
                mcLightmapUpdateField = EntityRenderer.class.getDeclaredField("lightmapUpdateNeeded");
            }
            catch (NoSuchFieldException e) {
                mcLightmapUpdateField = EntityRenderer.class.getDeclaredField("field_78536_aa");
            }
            mcLightmapUpdateField.setAccessible(true);
            lightmapBindingComplete = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public void eliminateJourneyMapStalls(RenderGameOverlayEvent.Pre event) {
        if (event.type == RenderGameOverlayEvent.ElementType.BOSSHEALTH) {
            int currentFps = 60;
            try {
                if (hfrGuiFpsField == null) {
                    try {
                        hfrGuiFpsField = Minecraft.class.getDeclaredField("debugFPS");
                    }
                    catch (NoSuchFieldException e) {
                        hfrGuiFpsField = Minecraft.class.getDeclaredField("field_71470_ab");
                    }
                    hfrGuiFpsField.setAccessible(true);
                }
                currentFps = hfrGuiFpsField.getInt(Minecraft.func_71410_x());
            }
            catch (Throwable e) {
                // empty catch block
            }
            int targetFloor = FlansMod.optimizationFpsFloor;
            if (currentFps < targetFloor + 15 && event.isCancelable()) {
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public void earlyTickOptimizationIntercept(TickEvent.RenderTickEvent event) {
        if (event.phase != TickEvent.Phase.START) {
            return;
        }
        Minecraft mc = Minecraft.func_71410_x();
        if (mc == null) {
            return;
        }
        if (cameraBindingsComplete && mc.field_71439_g != null && mc.field_71451_h != null) {
            try {
                EntityLivingBase cameraEntity = mc.field_71451_h;
                double renderX = cameraEntity.field_70169_q + (cameraEntity.field_70165_t - cameraEntity.field_70169_q) * (double)event.renderTickTime;
                double renderY = cameraEntity.field_70167_r + (cameraEntity.field_70163_u - cameraEntity.field_70167_r) * (double)event.renderTickTime + (double)cameraEntity.func_70047_e();
                double renderZ = cameraEntity.field_70166_s + (cameraEntity.field_70161_v - cameraEntity.field_70166_s) * (double)event.renderTickTime;
                mcObjectXField.setFloat(null, (float)renderX);
                mcObjectYField.setFloat(null, (float)renderY);
                mcObjectZField.setFloat(null, (float)renderZ);
            }
            catch (Throwable cameraEntity) {
                // empty catch block
            }
        }
        if (lightmapBindingComplete && mc.field_71460_t != null) {
            try {
                int targetFloor;
                int currentFps = 60;
                if (hfrGuiFpsField == null) {
                    try {
                        hfrGuiFpsField = Minecraft.class.getDeclaredField("debugFPS");
                    }
                    catch (NoSuchFieldException e) {
                        hfrGuiFpsField = Minecraft.class.getDeclaredField("field_71470_ab");
                    }
                    hfrGuiFpsField.setAccessible(true);
                }
                if ((currentFps = hfrGuiFpsField.getInt(Minecraft.func_71410_x())) < (targetFloor = FlansMod.optimizationFpsFloor)) {
                    if (++lightmapSkipCounter % 3 != 0) {
                        mcLightmapUpdateField.setBoolean(mc.field_71460_t, false);
                    }
                } else {
                    lightmapSkipCounter = 0;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    static {
        cameraBindingsComplete = false;
        lightmapBindingComplete = false;
        lightmapSkipCounter = 0;
    }
}

