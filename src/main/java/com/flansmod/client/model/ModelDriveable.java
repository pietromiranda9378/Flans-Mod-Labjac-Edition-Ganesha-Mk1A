/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.client.model.ModelBase;
import org.lwjgl.opengl.GL11;

public class ModelDriveable
extends ModelBase {
    public static final float pi = (float)Math.PI;
    public static final float tau = (float)Math.PI * 2;
    private static final Set<ModelDriveable> LOADED_MODELS = Collections.newSetFromMap(new WeakHashMap());
    public HashMap<String, ModelRendererTurbo[][]> gunModels = new HashMap();
    public ModelRendererTurbo[] bodyModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] bodyDoorOpenModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] bodyDoorCloseModel = new ModelRendererTurbo[0];
    protected int bodyDisplayList = -1;
    protected boolean isBodyCompiled = false;
    private boolean bodyCompiledRotateOrder = false;
    private int miniDisplayList = -1;
    private boolean isMiniCompiled = false;
    public boolean oldRotateOrder = false;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public ModelDriveable() {
        Set<ModelDriveable> set = LOADED_MODELS;
        synchronized (set) {
            LOADED_MODELS.add(this);
        }
    }

    public void render(EntityDriveable driveable, float f1) {
    }

    public void render(DriveableType type) {
        this.renderStaticBase(type);
        this.renderDynamicGunModels();
    }

    protected void renderStaticBase(DriveableType type) {
        this.renderCachedBody(0.0625f);
        this.renderPart(this.bodyDoorCloseModel);
    }

    protected void renderDynamicGunModels() {
        for (ModelRendererTurbo[][] gun : this.gunModels.values()) {
            for (ModelRendererTurbo[] gunPart : gun) {
                this.renderPart(gunPart);
            }
        }
    }

    public void renderTurretLoss(DriveableType type) {
        GL11.glPushMatrix();
        GL11.glScalef((float)1.0E-4f, (float)1.0E-4f, (float)1.0E-4f);
        this.renderCachedBody(0.0625f);
        this.renderPart(this.bodyDoorCloseModel);
        for (ModelRendererTurbo[][] gun : this.gunModels.values()) {
            for (ModelRendererTurbo[] gunPart : gun) {
                this.renderPart(gunPart);
            }
        }
        GL11.glPopMatrix();
    }

    public void renderTurretMk2(DriveableType type) {
        GL11.glPushMatrix();
        GL11.glScalef((float)1.0E-4f, (float)1.0E-4f, (float)1.0E-4f);
        GL11.glPopMatrix();
    }

    public void renderBarrelOnly(DriveableType type, float pitch) {
        GL11.glPushMatrix();
        GL11.glScalef((float)1.0E-4f, (float)1.0E-4f, (float)1.0E-4f);
        GL11.glPopMatrix();
    }

    public void renderHullOnly(DriveableType type) {
    }

    public void renderWingLoss(DriveableType type) {
        GL11.glPushMatrix();
        GL11.glScalef((float)1.0f, (float)1.0f, (float)1.0f);
        this.renderCachedBody(0.0625f);
        this.renderPart(this.bodyDoorCloseModel);
        for (ModelRendererTurbo[][] gun : this.gunModels.values()) {
            for (ModelRendererTurbo[] gunPart : gun) {
                this.renderPart(gunPart);
            }
        }
        GL11.glPopMatrix();
    }

    public void renderPart(ModelRendererTurbo[] part) {
        for (ModelRendererTurbo bit : part) {
            bit.render(0.0625f, this.oldRotateOrder);
        }
    }

    public void renderRVI(DriveableType type, float turretYaw, float turretPitch, float wheelAngle, float leftTrackAngle, float rightTrackAngle, float propellerAngle, float rotorAngle) {
        this.render(type);
    }

    public void renderRVI(DriveableType type, float turretYaw, float turretPitch, float wheelAngle, float leftTrackAngle, float rightTrackAngle, float propellerAngle, float rotorAngle, boolean landingGearDown) {
        this.renderRVI(type, turretYaw, turretPitch, wheelAngle, leftTrackAngle, rightTrackAngle, propellerAngle, rotorAngle);
    }

    public void renderMini(DriveableType type) {
        if (!this.isMiniCompiled) {
            this.render(type);
            this.miniDisplayList = GL11.glGenLists((int)1);
            if (this.miniDisplayList <= 0) {
                return;
            }
            GL11.glNewList((int)this.miniDisplayList, (int)4864);
            this.render(type);
            GL11.glEndList();
            this.isMiniCompiled = true;
            return;
        }
        GL11.glCallList((int)this.miniDisplayList);
    }

    protected void renderStaticParts(ModelRendererTurbo[] parts, float scale) {
        this.renderStaticParts(parts, scale, this.oldRotateOrder);
    }

    protected void renderStaticParts(ModelRendererTurbo[] parts, float scale, boolean rotateOrder) {
        if (parts == null) {
            return;
        }
        for (ModelRendererTurbo part : parts) {
            if (part == null) continue;
            part.render(scale, rotateOrder);
        }
    }

    protected int compileStaticDisplayList(ModelRendererTurbo[] parts, float scale) {
        return this.compileStaticDisplayList(parts, scale, this.oldRotateOrder);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected int compileStaticDisplayList(ModelRendererTurbo[] parts, float scale, boolean rotateOrder) {
        if (parts == null || parts.length == 0) {
            return -1;
        }
        this.prepareStaticPartsForExternalTextureBinding(parts);
        GL11.glPushAttrib((int)16640);
        GL11.glColorMask((boolean)false, (boolean)false, (boolean)false, (boolean)false);
        GL11.glDepthMask((boolean)false);
        try {
            this.renderStaticParts(parts, scale, rotateOrder);
        }
        finally {
            GL11.glPopAttrib();
        }
        int displayList = GL11.glGenLists((int)1);
        if (displayList <= 0) {
            return -1;
        }
        GL11.glNewList((int)displayList, (int)4864);
        this.renderStaticParts(parts, scale, rotateOrder);
        GL11.glEndList();
        return displayList;
    }

    protected void renderCachedPartsWithDynamicFallback(ModelRendererTurbo[] parts, int cachedListID, float scale, boolean rotateOrder) {
        if (parts == null) {
            return;
        }
        if (cachedListID > 0) {
            GL11.glCallList((int)cachedListID);
        } else {
            this.renderStaticParts(parts, scale, rotateOrder);
        }
    }

    protected void prepareStaticPartsForExternalTextureBinding(ModelRendererTurbo[] parts) {
        if (parts == null) {
            return;
        }
        for (ModelRendererTurbo part : parts) {
            if (part == null) continue;
            part.setExternalTextureBinding(true);
        }
    }

    protected void renderCachedBody(float scale) {
        this.renderCachedBody(scale, this.oldRotateOrder);
    }

    protected void renderCachedBody(float scale, boolean rotateOrder) {
        if (this.isBodyCompiled && this.bodyCompiledRotateOrder != rotateOrder) {
            GL11.glDeleteLists((int)this.bodyDisplayList, (int)1);
            this.bodyDisplayList = -1;
            this.isBodyCompiled = false;
        }
        if (!this.isBodyCompiled) {
            this.bodyDisplayList = this.compileStaticDisplayList(this.bodyModel, scale, rotateOrder);
            this.isBodyCompiled = this.bodyDisplayList > 0;
            this.bodyCompiledRotateOrder = rotateOrder;
        }
        this.renderCachedPartsWithDynamicFallback(this.bodyModel, this.bodyDisplayList, scale, rotateOrder);
    }

    public void clearModelCache() {
        if (this.bodyDisplayList > 0) {
            GL11.glDeleteLists((int)this.bodyDisplayList, (int)1);
        }
        if (this.miniDisplayList > 0) {
            GL11.glDeleteLists((int)this.miniDisplayList, (int)1);
        }
        this.bodyDisplayList = -1;
        this.miniDisplayList = -1;
        this.isBodyCompiled = false;
        this.isMiniCompiled = false;
        this.bodyCompiledRotateOrder = false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void clearAllModelCaches() {
        Set<ModelDriveable> set = LOADED_MODELS;
        synchronized (set) {
            for (ModelDriveable model : LOADED_MODELS) {
                model.clearModelCache();
            }
        }
    }

    public void registerGunModel(String name, ModelRendererTurbo[][] gunModel) {
        this.gunModels.put(name, gunModel);
    }

    protected void flip(ModelRendererTurbo[] model) {
        for (ModelRendererTurbo part : model) {
            part.doMirror(false, true, true);
            part.func_78793_a(part.field_78800_c, -part.field_78797_d, -part.field_78798_e);
        }
    }

    public void flipAll() {
        this.clearModelCache();
        this.flip(this.bodyModel);
        this.flip(this.bodyDoorOpenModel);
        this.flip(this.bodyDoorCloseModel);
        for (ModelRendererTurbo[][] modsOfMods : this.gunModels.values()) {
            for (ModelRendererTurbo[] mods : modsOfMods) {
                this.flip(mods);
            }
        }
    }

    protected void translate(ModelRendererTurbo[] model, float x, float y, float z) {
        for (ModelRendererTurbo mod : model) {
            mod.field_78800_c += x;
            mod.field_78797_d += y;
            mod.field_78798_e += z;
        }
    }

    public void translateAll(float x, float y, float z) {
        this.clearModelCache();
        this.translate(this.bodyModel, x, y, z);
        this.translate(this.bodyDoorOpenModel, x, y, z);
        this.translate(this.bodyDoorCloseModel, x, y, z);
        for (ModelRendererTurbo[][] modsOfMods : this.gunModels.values()) {
            for (ModelRendererTurbo[] mods : modsOfMods) {
                this.translate(mods, x, y, z);
            }
        }
    }

    public void translateAll(int x, int y, int z) {
        this.translateAll((float)x, (float)y, (float)z);
    }
}

