/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.config.GuiConfig
 *  cpw.mods.fml.client.config.GuiConfigEntries
 *  cpw.mods.fml.client.config.GuiConfigEntries$CategoryEntry
 *  cpw.mods.fml.client.config.IConfigElement
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraftforge.common.config.ConfigElement
 *  net.minecraftforge.common.config.Configuration
 */
package com.hfr.config;

import com.hfr.main.MainRegistry;
import cpw.mods.fml.client.config.GuiConfig;
import cpw.mods.fml.client.config.GuiConfigEntries;
import cpw.mods.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.common.config.Configuration;

public abstract class ConfigCategory
extends GuiConfigEntries.CategoryEntry {
    public ConfigCategory(GuiConfig owningScreen, GuiConfigEntries owningEntryList, IConfigElement configElement) {
        super(owningScreen, owningEntryList, configElement);
    }

    public GuiScreen buildChildScreen(String categoryName, GuiConfig owningScreen, IConfigElement configElement) {
        Configuration config = MainRegistry.config;
        ConfigElement newElement = new ConfigElement(config.getCategory(categoryName));
        List propertiesOnScreen = newElement.getChildElements();
        return new GuiConfig((GuiScreen)owningScreen, propertiesOnScreen, owningScreen.modID, configElement.requiresWorldRestart() || owningScreen.allRequireWorldRestart, configElement.requiresMcRestart() || owningScreen.allRequireMcRestart, "Cool Config");
    }
}

