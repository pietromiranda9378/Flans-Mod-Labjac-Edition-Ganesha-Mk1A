/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.model.IModelCustom
 *  net.minecraftforge.client.model.IModelCustomLoader
 *  net.minecraftforge.client.model.ModelFormatException
 */
package com.hfr.loader;

import com.hfr.loader.HbmModelObject;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.IModelCustom;
import net.minecraftforge.client.model.IModelCustomLoader;
import net.minecraftforge.client.model.ModelFormatException;

public class HmfModelLoader
implements IModelCustomLoader {
    private static final String[] types = new String[]{"hmf"};

    public String getType() {
        return "HMF model";
    }

    public String[] getSuffixes() {
        return types;
    }

    public IModelCustom loadInstance(ResourceLocation resource) throws ModelFormatException {
        return new HbmModelObject(resource);
    }
}

