/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;
import net.minecraft.client.model.ModelBase;
import org.lwjgl.opengl.GL11;

public class ModelAttachment
extends ModelBase {
    public ModelRendererTurbo[] attachmentModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] ammoModel = new ModelRendererTurbo[0];
    public EnumAnimationType secondaryAnimType = EnumAnimationType.NONE;
    public float tiltGunTime = 0.15f;
    public float unloadClipTime = 0.35f;
    public float loadClipTime = 0.35f;
    public float untiltGunTime = 0.15f;
    public float numBulletsInReloadAnimation = 1.0f;
    public float endLoadedAmmoDistance = 1.0f;
    public float renderOffset = 0.0f;
    public float recoilDistance = 0.125f;
    public float recoilAngle = -8.0f;
    public Vector3f attachmentFlashOffset = new Vector3f(0.0f, 0.0f, 0.0f);

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void renderAttachment(float f) {
        GL11.glPushAttrib((int)24576);
        try {
            GL11.glEnable((int)3008);
            GL11.glAlphaFunc((int)516, (float)0.001f);
            GL11.glEnable((int)3042);
            GL11.glBlendFunc((int)770, (int)771);
            for (ModelRendererTurbo model : this.attachmentModel) {
                if (model == null) continue;
                model.func_78785_a(f);
            }
        }
        finally {
            GL11.glPopAttrib();
        }
    }

    public void renderAttachmentAmmo(float f) {
        for (ModelRendererTurbo model : this.ammoModel) {
            if (model == null) continue;
            model.func_78785_a(f);
        }
    }

    public void flipAll() {
        for (ModelRendererTurbo anAttachmentModel : this.attachmentModel) {
            anAttachmentModel.doMirror(false, true, true);
            anAttachmentModel.func_78793_a(anAttachmentModel.field_78800_c, -anAttachmentModel.field_78797_d, -anAttachmentModel.field_78798_e);
        }
        for (ModelRendererTurbo anAmmoModel : this.ammoModel) {
            anAmmoModel.doMirror(false, true, true);
            anAmmoModel.func_78793_a(anAmmoModel.field_78800_c, -anAmmoModel.field_78797_d, -anAmmoModel.field_78798_e);
        }
    }
}

