/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 */
package com.flansmod.client.model;

import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.guns.EntityAAGun;
import net.minecraft.client.model.ModelBase;

public class ModelAAGun
extends ModelBase {
    public boolean oldModel = false;
    public ModelRendererTurbo[] baseModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] seatModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] gunModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[][] barrelModel = new ModelRendererTurbo[0][0];
    public ModelRendererTurbo[][] ammoModel = new ModelRendererTurbo[0][0];
    public ModelRendererTurbo[] gunsightModel = new ModelRendererTurbo[0];
    public int barrelX;
    public int barrelY;
    public int barrelZ;

    public void renderBase(float f, float f1, float f2, float f3, float f4, float f5, EntityAAGun aa) {
        for (ModelRendererTurbo aBaseModel : this.baseModel) {
            aBaseModel.func_78785_a(f5);
        }
    }

    public void renderGun(float f, float f1, float f2, float f3, float f4, float f5, EntityAAGun aa) {
        int j;
        int i;
        for (ModelRendererTurbo aSeatModel : this.seatModel) {
            aSeatModel.func_78785_a(f5);
        }
        for (ModelRendererTurbo aGunModel : this.gunModel) {
            aGunModel.setPosition(this.barrelX, this.barrelY, this.barrelZ);
            aGunModel.field_78808_h = -aa.gunPitch / 180.0f * (float)Math.PI;
            aGunModel.func_78785_a(f5);
        }
        for (ModelRendererTurbo aGunsightModel : this.gunsightModel) {
            aGunsightModel.field_78808_h = -aa.gunPitch / 180.0f * (float)Math.PI;
            aGunsightModel.func_78785_a(f5);
        }
        for (i = 0; i < this.barrelModel.length; ++i) {
            for (j = 0; j < this.barrelModel[i].length; ++j) {
                this.barrelModel[i][j].setPosition(-aa.barrelRecoil[i] * (float)Math.cos(-aa.gunPitch * (float)Math.PI / 180.0f) + (float)this.barrelX, -aa.barrelRecoil[i] * (float)Math.sin(-aa.gunPitch * (float)Math.PI / 180.0f) + (float)this.barrelY, this.barrelZ);
                this.barrelModel[i][j].field_78808_h = -aa.gunPitch / 180.0f * (float)Math.PI;
                this.barrelModel[i][j].func_78785_a(f5);
            }
        }
        for (i = 0; i < this.ammoModel.length; ++i) {
            if (aa.ammo[i] == null) continue;
            for (j = 0; j < this.ammoModel[i].length; ++j) {
                this.ammoModel[i][j].setPosition(this.barrelX, this.barrelY, this.barrelZ);
                this.ammoModel[i][j].field_78808_h = -aa.gunPitch / 180.0f * (float)Math.PI;
                this.ammoModel[i][j].func_78785_a(f5);
            }
        }
    }

    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5) {
    }

    public void flipAll() {
        int j;
        for (ModelRendererTurbo modelRendererTurbo : this.baseModel) {
            modelRendererTurbo.doMirror(false, true, true);
            modelRendererTurbo.func_78793_a(modelRendererTurbo.field_78800_c, -modelRendererTurbo.field_78797_d, -modelRendererTurbo.field_78798_e);
        }
        for (ModelRendererTurbo modelRendererTurbo : this.seatModel) {
            modelRendererTurbo.doMirror(false, true, true);
            modelRendererTurbo.func_78793_a(modelRendererTurbo.field_78800_c, -modelRendererTurbo.field_78797_d, -modelRendererTurbo.field_78798_e);
        }
        for (ModelRendererTurbo modelRendererTurbo : this.gunModel) {
            modelRendererTurbo.doMirror(false, true, true);
            modelRendererTurbo.func_78793_a(modelRendererTurbo.field_78800_c, -modelRendererTurbo.field_78797_d, -modelRendererTurbo.field_78798_e);
        }
        for (ModelRendererTurbo modelRendererTurbo : this.gunsightModel) {
            modelRendererTurbo.doMirror(false, true, true);
            modelRendererTurbo.func_78793_a(modelRendererTurbo.field_78800_c, -modelRendererTurbo.field_78797_d, -modelRendererTurbo.field_78798_e);
        }
        for (ModelRendererTurbo modelRendererTurbo : this.barrelModel) {
            for (j = 0; j < ((ModelRendererTurbo)modelRendererTurbo).length; ++j) {
                modelRendererTurbo[j].doMirror(false, true, true);
                modelRendererTurbo[j].func_78793_a(modelRendererTurbo[j].field_78800_c, -modelRendererTurbo[j].field_78797_d, -modelRendererTurbo[j].field_78798_e);
            }
        }
        for (ModelRendererTurbo modelRendererTurbo : this.ammoModel) {
            for (j = 0; j < ((ModelRendererTurbo)modelRendererTurbo).length; ++j) {
                modelRendererTurbo[j].doMirror(false, true, true);
                modelRendererTurbo[j].func_78793_a(modelRendererTurbo[j].field_78800_c, -modelRendererTurbo[j].field_78797_d, -modelRendererTurbo[j].field_78798_e);
            }
        }
    }
}

