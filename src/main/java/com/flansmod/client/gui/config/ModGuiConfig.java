/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.config.GuiConfig
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraftforge.common.config.ConfigElement
 */
package com.flansmod.client.gui.config;

import com.flansmod.common.FlansMod;
import cpw.mods.fml.client.config.GuiConfig;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.config.ConfigElement;

public class ModGuiConfig
extends GuiConfig {
    public ModGuiConfig(GuiScreen parent) {
        super(parent, new ConfigElement(FlansMod.configFile.getCategory("general")).getChildElements(), "flansmod", false, false, GuiConfig.getAbridgedConfigPath((String)FlansMod.configFile.toString()));
    }
}

