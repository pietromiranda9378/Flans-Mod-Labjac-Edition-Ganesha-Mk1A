/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraftforge.client.event.RenderHandEvent
 */
package com.flansmod.client.virtualreality;

import com.flansmod.client.virtualreality.LibidoListener;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraftforge.client.event.RenderHandEvent;

public class HardnessMultiplier {
    @SubscribeEvent
    public void a(RenderHandEvent event) {
        EntityClientPlayerMP player = Minecraft.func_71410_x().field_71439_g;
        if (player != null && player.func_70089_S() && LibidoListener.yenielgoster) {
            event.setCanceled(true);
        }
    }
}

