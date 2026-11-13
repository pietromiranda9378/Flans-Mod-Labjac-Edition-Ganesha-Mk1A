/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.config.DummyConfigElement$DummyCategoryElement
 *  cpw.mods.fml.client.config.GuiConfig
 *  cpw.mods.fml.client.config.GuiConfigEntries
 *  cpw.mods.fml.client.config.GuiConfigEntries$IConfigEntry
 *  cpw.mods.fml.client.config.IConfigElement
 *  net.minecraft.client.gui.GuiScreen
 */
package com.hfr.config;

import com.hfr.config.ConfigCategory;
import cpw.mods.fml.client.config.DummyConfigElement;
import cpw.mods.fml.client.config.GuiConfig;
import cpw.mods.fml.client.config.GuiConfigEntries;
import cpw.mods.fml.client.config.IConfigElement;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;

public class XRConfigGUI
extends GuiConfig {
    public XRConfigGUI(GuiScreen parentScreen) {
        super(parentScreen, XRConfigGUI.getConfigElements(), "hfr", false, false, "Cool Options");
    }

    private static List<IConfigElement> getConfigElements() {
        ArrayList<IConfigElement> list = new ArrayList<IConfigElement>();
        list.add((IConfigElement)XRConfigGUI.categoryElement("CHATFILTER", CategoryChatFilter.class));
        return list;
    }

    private static DummyConfigElement.DummyCategoryElement categoryElement(String categoryName, Class<? extends GuiConfigEntries.IConfigEntry> categoryClass) {
        return new DummyConfigElement.DummyCategoryElement(categoryName, categoryName, categoryClass);
    }

    public static class CategoryChatFilter
    extends ConfigCategory {
        public CategoryChatFilter(GuiConfig owningScreen, GuiConfigEntries owningEntryList, IConfigElement configElement) {
            super(owningScreen, owningEntryList, configElement);
        }

        protected GuiScreen buildChildScreen() {
            return super.buildChildScreen("CHATFILTER", this.owningScreen, this.configElement);
        }
    }
}

