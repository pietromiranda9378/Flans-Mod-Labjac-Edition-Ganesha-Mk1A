/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.Loader
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.client.event.RenderWorldLastEvent
 */
package com.flansmod.client.virtualreality;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.virtualreality.SexDoll;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;

public final class AngelicaFirstPersonBodyCompat {
    private final SexDoll renderer;

    public AngelicaFirstPersonBodyCompat(SexDoll renderer) {
        this.renderer = renderer;
    }

    @SubscribeEvent
    public void renderFirstPersonBody(RenderWorldLastEvent event) {
        if (Loader.isModLoaded((String)"angelica")) {
            this.renderer.renderAngelicaCompatibilityPass(event.partialTicks);
        }
        if (FlansModClient.isThermalVisionActive()) {
            this.renderer.renderThermalCompatibilityPass(event.partialTicks);
        }
    }
}

