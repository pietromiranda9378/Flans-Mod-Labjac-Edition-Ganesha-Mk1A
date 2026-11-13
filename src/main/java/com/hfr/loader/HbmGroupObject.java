/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.renderer.Tessellator
 */
package com.hfr.loader;

import com.hfr.loader.HbmFace;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import net.minecraft.client.renderer.Tessellator;

public class HbmGroupObject {
    public String name;
    public ArrayList<HbmFace> faces = new ArrayList();
    public int glDrawingMode;

    public HbmGroupObject() {
        this("");
    }

    public HbmGroupObject(String name) {
        this(name, -1);
    }

    public HbmGroupObject(String name, int glDrawingMode) {
        this.name = name;
        this.glDrawingMode = glDrawingMode;
    }

    @SideOnly(value=Side.CLIENT)
    public void render() {
        if (this.faces.size() > 0) {
            Tessellator tessellator = Tessellator.field_78398_a;
            tessellator.func_78371_b(this.glDrawingMode);
            this.render(tessellator);
            tessellator.func_78381_a();
        }
    }

    @SideOnly(value=Side.CLIENT)
    public void render(Tessellator tessellator) {
        if (this.faces.size() > 0) {
            for (HbmFace face : this.faces) {
                face.addFaceForRender(tessellator);
            }
        }
    }
}

