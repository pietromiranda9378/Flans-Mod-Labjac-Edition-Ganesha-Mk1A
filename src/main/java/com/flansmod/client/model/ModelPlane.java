/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.WorldClient
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.model.ModelDriveable;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityDriveableWreck;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.EnumPlaneMode;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.driveables.Propeller;
import com.flansmod.common.vector.Vector3f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import org.lwjgl.opengl.GL11;

public class ModelPlane
extends ModelDriveable {
    private static final int CACHE_NOSE = 0;
    private static final int CACHE_BAY = 1;
    private static final int CACHE_TAIL = 2;
    private static final int CACHE_LEFT_WING = 3;
    private static final int CACHE_RIGHT_WING = 4;
    private static final int CACHE_TOP_WING = 5;
    private final int[] planeDisplayLists = new int[]{-1, -1, -1, -1, -1, -1};
    private final boolean[] isPlaneSectionCompiled = new boolean[6];
    private int rviStaticDisplayList = -1;
    private boolean isRVIStaticCompiled = false;
    public ModelRendererTurbo[] noseModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftWingModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightWingModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] topWingModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] bayModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] tailModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[][] propellerModels = new ModelRendererTurbo[0][0];
    public ModelRendererTurbo[] yawFlapModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] pitchFlapLeftModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] pitchFlapRightModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] pitchFlapLeftWingModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] pitchFlapRightWingModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] controlStickModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftAnimWingModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightAnimWingModel = new ModelRendererTurbo[0];
    public Vector3f leftWingAttach = new Vector3f();
    public Vector3f rightWingAttach = new Vector3f();
    public ModelRendererTurbo[] bodyAnimWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] tailAnimWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftAnimWingWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightAnimWingWheelModel = new ModelRendererTurbo[0];
    public Vector3f bodyWheelAttach = new Vector3f();
    public Vector3f tailWheelAttach = new Vector3f();
    public Vector3f leftWingWheelAttach = new Vector3f();
    public Vector3f rightWingWheelAttach = new Vector3f();
    public ModelRendererTurbo[] bodyAnimCoverModel1 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] bodyAnimCoverModel2 = new ModelRendererTurbo[0];
    public Vector3f bodyCover1Attach = new Vector3f();
    public Vector3f bodyCover2Attach = new Vector3f();
    public ModelRendererTurbo[] doorAnimModel = new ModelRendererTurbo[0];
    public Vector3f doorAttach = new Vector3f();
    public ModelRendererTurbo[] leftAnimWingFlapModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightAnimWingFlapModel = new ModelRendererTurbo[0];
    public Vector3f leftWingFlapAttach = new Vector3f();
    public Vector3f rightWingFlapAttach = new Vector3f();
    public ModelRendererTurbo[][] heliMainRotorModels = new ModelRendererTurbo[0][0];
    public Vector3f[] heliMainRotorOrigins = new Vector3f[0];
    public float[] heliRotorSpeeds = new float[0];
    public ModelRendererTurbo[][] heliTailRotorModels = new ModelRendererTurbo[0][0];
    public Vector3f[] heliTailRotorOrigins = new Vector3f[0];
    public ModelRendererTurbo[] skidsModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] helicopterModeParts = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] planeModeParts = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] bodyWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] tailWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftWingWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightWingWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] tailDoorOpenModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] tailDoorCloseModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightWingPos1Model = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightWingPos2Model = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftWingPos1Model = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftWingPos2Model = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] hudModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] throttleModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] fuelIndicatorModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] altimeterIndicatorModel1 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] altimeterIndicatorModel2 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] compassIndicatorModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] airspeedIndicatorModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] turnCoordinatorModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] VSIndicatorModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] oilIndicatorModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] RPMIndicatorModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] waterIndicatorModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] timeIndicatorModel = new ModelRendererTurbo[0];
    public float throttleModelMaxRot = 0.0f;
    public float fuelIndicatorModelMaxRot = 0.0f;
    public float speedTypeMutliplier = 1.0f;
    public float VSILimitMultiplier = 1.0f;
    public float oilIndicatorModelMaxRot = 1.0f;
    public float RPMIndicatorModelMaxRot = 1.0f;
    public float waterIndicatorModelMaxRot = 1.0f;
    public ModelRendererTurbo[][] valkyrie = new ModelRendererTurbo[0][0];

    @Override
    public void render(EntityDriveable driveable, float f1) {
        this.render(0.0625f, (EntityPlane)driveable, f1);
    }

    @Override
    public void render(DriveableType type) {
        super.render(type);
        this.renderPart(this.noseModel);
        this.renderPart(this.leftWingModel);
        this.renderPart(this.rightWingModel);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.leftWingAttach.x, (float)this.leftWingAttach.y, (float)(-this.leftWingAttach.z));
        this.renderPart(this.leftAnimWingModel);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.rightWingAttach.x, (float)this.rightWingAttach.y, (float)(-this.rightWingAttach.z));
        this.renderPart(this.rightAnimWingModel);
        GL11.glPopMatrix();
        this.renderPart(this.topWingModel);
        this.renderPart(this.bayModel);
        this.renderPart(this.tailModel);
        for (ModelRendererTurbo[] prop : this.propellerModels) {
            for (int j = 0; j < prop.length; ++j) {
                prop[j].field_78795_f = (float)j * 2.0f * (float)Math.PI / (float)prop.length;
                prop[j].func_78785_a(0.0625f);
            }
        }
        for (ModelRendererTurbo[] heliMainRotorModel : this.heliMainRotorModels) {
            this.renderPart(heliMainRotorModel);
        }
        for (ModelRendererTurbo[] heliTailRotorModel : this.heliTailRotorModels) {
            this.renderPart(heliTailRotorModel);
        }
        for (ModelRendererTurbo[] partModel : this.valkyrie) {
            this.renderPart(partModel);
        }
        this.renderPart(this.helicopterModeParts);
        this.renderPart(this.skidsModel);
        this.renderPart(this.yawFlapModel);
        this.renderPart(this.pitchFlapLeftModel);
        this.renderPart(this.pitchFlapRightModel);
        this.renderPart(this.pitchFlapLeftWingModel);
        this.renderPart(this.pitchFlapRightWingModel);
        this.renderPart(this.controlStickModel);
        this.renderPart(this.bodyWheelModel);
        this.renderPart(this.tailWheelModel);
        this.renderPart(this.leftWingWheelModel);
        this.renderPart(this.rightWingWheelModel);
        this.renderPart(this.tailDoorCloseModel);
        this.renderPart(this.rightWingPos1Model);
        this.renderPart(this.leftWingPos1Model);
        this.renderPart(this.hudModel);
        this.renderPart(this.throttleModel);
        this.renderPart(this.fuelIndicatorModel);
        this.renderPart(this.altimeterIndicatorModel1);
        this.renderPart(this.altimeterIndicatorModel2);
        this.renderPart(this.compassIndicatorModel);
        this.renderPart(this.airspeedIndicatorModel);
        this.renderPart(this.turnCoordinatorModel);
        this.renderPart(this.VSIndicatorModel);
        this.renderPart(this.oilIndicatorModel);
        this.renderPart(this.RPMIndicatorModel);
        this.renderPart(this.waterIndicatorModel);
        this.renderPart(this.timeIndicatorModel);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.bodyWheelAttach.x, (float)this.bodyWheelAttach.y, (float)(-this.bodyWheelAttach.z));
        this.renderPart(this.bodyAnimWheelModel);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.tailWheelAttach.x, (float)this.tailWheelAttach.y, (float)(-this.tailWheelAttach.z));
        this.renderPart(this.tailAnimWheelModel);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.bodyCover1Attach.x, (float)this.bodyCover1Attach.y, (float)(-this.bodyCover1Attach.z));
        this.renderPart(this.bodyAnimCoverModel1);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.bodyCover2Attach.x, (float)this.bodyCover2Attach.y, (float)(-this.bodyCover2Attach.z));
        this.renderPart(this.bodyAnimCoverModel2);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.leftWingWheelAttach.x, (float)this.leftWingWheelAttach.y, (float)(-this.leftWingWheelAttach.z));
        this.renderPart(this.leftAnimWingWheelModel);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.rightWingWheelAttach.x, (float)this.rightWingWheelAttach.y, (float)(-this.rightWingWheelAttach.z));
        this.renderPart(this.rightAnimWingWheelModel);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.doorAttach.x, (float)this.doorAttach.y, (float)(-this.doorAttach.z));
        this.renderPart(this.doorAnimModel);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.leftWingFlapAttach.x, (float)this.leftWingFlapAttach.y, (float)(-this.leftWingFlapAttach.z));
        this.renderPart(this.leftAnimWingFlapModel);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.rightWingFlapAttach.x, (float)this.rightWingFlapAttach.y, (float)(-this.rightWingFlapAttach.z));
        this.renderPart(this.rightAnimWingFlapModel);
        GL11.glPopMatrix();
    }

    @Override
    public void renderRVI(DriveableType driveableType, float turretYaw, float turretPitch, float wheelAngle, float leftTrackAngle, float rightTrackAngle, float propellerAngle, float rotorAngle) {
        this.renderRVI(driveableType, turretYaw, turretPitch, wheelAngle, leftTrackAngle, rightTrackAngle, propellerAngle, rotorAngle, true);
    }

    @Override
    public void renderRVI(DriveableType driveableType, float turretYaw, float turretPitch, float wheelAngle, float leftTrackAngle, float rightTrackAngle, float propellerAngle, float rotorAngle, boolean landingGearDown) {
        int i;
        float scale = 0.0625f;
        this.renderCachedRVIStatic(driveableType, scale);
        if (landingGearDown) {
            this.renderPart(this.bodyWheelModel);
            this.renderPart(this.tailWheelModel);
            this.renderPart(this.leftWingWheelModel);
            this.renderPart(this.rightWingWheelModel);
        }
        this.renderDynamicGunModels();
        for (ModelRendererTurbo[] propeller : this.propellerModels) {
            for (int j = 0; j < propeller.length; ++j) {
                propeller[j].field_78795_f = propellerAngle + (float)j * 2.0f * (float)Math.PI / (float)propeller.length;
                propeller[j].func_78785_a(scale);
            }
        }
        for (i = 0; i < this.heliMainRotorModels.length; ++i) {
            GL11.glPushMatrix();
            GL11.glTranslatef((float)this.heliMainRotorOrigins[i].x, (float)this.heliMainRotorOrigins[i].y, (float)this.heliMainRotorOrigins[i].z);
            float speed = i < this.heliRotorSpeeds.length ? this.heliRotorSpeeds[i] : 1.0f;
            GL11.glRotatef((float)(rotorAngle * speed * 1440.0f / (float)Math.PI), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glTranslatef((float)(-this.heliMainRotorOrigins[i].x), (float)(-this.heliMainRotorOrigins[i].y), (float)(-this.heliMainRotorOrigins[i].z));
            this.renderPart(this.heliMainRotorModels[i]);
            GL11.glPopMatrix();
        }
        for (i = 0; i < this.heliTailRotorModels.length; ++i) {
            GL11.glPushMatrix();
            GL11.glTranslatef((float)this.heliTailRotorOrigins[i].x, (float)this.heliTailRotorOrigins[i].y, (float)this.heliTailRotorOrigins[i].z);
            GL11.glRotatef((float)(rotorAngle * 1440.0f / (float)Math.PI), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glTranslatef((float)(-this.heliTailRotorOrigins[i].x), (float)(-this.heliTailRotorOrigins[i].y), (float)(-this.heliTailRotorOrigins[i].z));
            this.renderPart(this.heliTailRotorModels[i]);
            GL11.glPopMatrix();
        }
    }

    private void renderRVIStaticDirect(DriveableType driveableType, float scale) {
        this.renderStaticBase(driveableType);
        this.renderCachedPlaneSection(0, this.noseModel, scale);
        this.renderCachedPlaneSection(3, this.leftWingModel, scale);
        this.renderCachedPlaneSection(4, this.rightWingModel, scale);
        this.renderCachedPlaneSection(5, this.topWingModel, scale);
        this.renderCachedPlaneSection(1, this.bayModel, scale);
        this.renderCachedPlaneSection(2, this.tailModel, scale);
        this.renderPart(this.helicopterModeParts);
        this.renderPart(this.planeModeParts);
        this.renderPart(this.skidsModel);
        this.renderPart(this.yawFlapModel);
        this.renderPart(this.pitchFlapLeftModel);
        this.renderPart(this.pitchFlapRightModel);
        this.renderPart(this.pitchFlapLeftWingModel);
        this.renderPart(this.pitchFlapRightWingModel);
        this.renderPart(this.tailDoorCloseModel);
        this.renderPart(this.rightWingPos1Model);
        this.renderPart(this.leftWingPos1Model);
        for (ModelRendererTurbo[] model : this.valkyrie) {
            this.renderPart(model);
        }
    }

    private void renderCachedRVIStatic(DriveableType type, float scale) {
        if (!this.isRVIStaticCompiled) {
            this.renderRVIStaticDirect(type, scale);
            this.rviStaticDisplayList = GL11.glGenLists((int)1);
            if (this.rviStaticDisplayList <= 0) {
                return;
            }
            GL11.glNewList((int)this.rviStaticDisplayList, (int)4864);
            this.renderRVIStaticDirect(type, scale);
            GL11.glEndList();
            this.isRVIStaticCompiled = true;
            return;
        }
        GL11.glCallList((int)this.rviStaticDisplayList);
    }

    public void renderWreck(EntityDriveableWreck wreck, PlaneType type, float scale) {
        int i;
        if (wreck.isPartIntact(EnumDriveablePart.core)) {
            this.renderCachedBody(scale, false);
            this.renderWreckStaticParts(this.bodyDoorCloseModel, scale);
            this.renderWreckStaticParts(this.hudModel, scale);
            this.renderWreckStaticParts(this.throttleModel, scale);
            this.renderWreckStaticParts(this.fuelIndicatorModel, scale);
            this.renderWreckStaticParts(this.altimeterIndicatorModel1, scale);
            this.renderWreckStaticParts(this.altimeterIndicatorModel2, scale);
            this.renderWreckStaticParts(this.compassIndicatorModel, scale);
            this.renderWreckStaticParts(this.airspeedIndicatorModel, scale);
            this.renderWreckStaticParts(this.turnCoordinatorModel, scale);
            this.renderWreckStaticParts(this.VSIndicatorModel, scale);
            this.renderWreckStaticParts(this.oilIndicatorModel, scale);
            this.renderWreckStaticParts(this.RPMIndicatorModel, scale);
            this.renderWreckStaticParts(this.waterIndicatorModel, scale);
            this.renderWreckStaticParts(this.timeIndicatorModel, scale);
            if (wreck.shouldRenderLandingGear()) {
                this.renderWreckStaticParts(this.bodyWheelModel, scale);
                this.renderWreckStaticParts(this.bodyAnimWheelModel, scale);
            }
            this.renderWreckStaticParts(this.bodyAnimCoverModel1, scale);
            this.renderWreckStaticParts(this.bodyAnimCoverModel2, scale);
            this.renderWreckStaticParts(this.doorAnimModel, scale);
            this.renderWreckStaticParts(this.controlStickModel, scale);
            for (ModelRendererTurbo[] partModel : this.valkyrie) {
                this.renderWreckStaticParts(partModel, scale);
            }
            this.renderWreckStaticParts(this.helicopterModeParts, scale);
            this.renderWreckStaticParts(this.planeModeParts, scale);
        }
        if (wreck.isPartIntact(EnumDriveablePart.nose)) {
            this.renderCachedPlaneSection(0, this.noseModel, scale);
        }
        if (wreck.isPartIntact(EnumDriveablePart.bay)) {
            this.renderCachedPlaneSection(1, this.bayModel, scale);
        }
        if (wreck.isPartIntact(EnumDriveablePart.tail)) {
            this.renderCachedPlaneSection(2, this.tailModel, scale);
            this.renderWreckStaticParts(this.tailDoorCloseModel, scale);
            this.renderWreckStaticParts(this.yawFlapModel, scale);
            this.renderWreckStaticParts(this.pitchFlapLeftModel, scale);
            this.renderWreckStaticParts(this.pitchFlapRightModel, scale);
        }
        if (wreck.isPartIntact(EnumDriveablePart.topWing)) {
            this.renderCachedPlaneSection(5, this.topWingModel, scale);
        }
        if (wreck.isPartIntact(EnumDriveablePart.leftWing)) {
            this.renderCachedPlaneSection(3, this.leftWingModel, scale);
            this.renderWreckStaticParts(this.leftWingPos1Model, scale);
            this.renderWreckStaticParts(this.pitchFlapLeftWingModel, scale);
            GL11.glPushMatrix();
            GL11.glTranslatef((float)this.leftWingAttach.x, (float)this.leftWingAttach.y, (float)(-this.leftWingAttach.z));
            this.renderWreckStaticParts(this.leftAnimWingModel, scale);
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glTranslatef((float)this.leftWingFlapAttach.x, (float)this.leftWingFlapAttach.y, (float)(-this.leftWingFlapAttach.z));
            this.renderWreckStaticParts(this.leftAnimWingFlapModel, scale);
            GL11.glPopMatrix();
        }
        if (wreck.isPartIntact(EnumDriveablePart.rightWing)) {
            this.renderCachedPlaneSection(4, this.rightWingModel, scale);
            this.renderWreckStaticParts(this.rightWingPos1Model, scale);
            this.renderWreckStaticParts(this.pitchFlapRightWingModel, scale);
            GL11.glPushMatrix();
            GL11.glTranslatef((float)this.rightWingAttach.x, (float)this.rightWingAttach.y, (float)(-this.rightWingAttach.z));
            this.renderWreckStaticParts(this.rightAnimWingModel, scale);
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glTranslatef((float)this.rightWingFlapAttach.x, (float)this.rightWingFlapAttach.y, (float)(-this.rightWingFlapAttach.z));
            this.renderWreckStaticParts(this.rightAnimWingFlapModel, scale);
            GL11.glPopMatrix();
        }
        if (wreck.shouldRenderLandingGear() && wreck.isPartIntact(EnumDriveablePart.skids)) {
            this.renderWreckStaticParts(this.skidsModel, scale);
        }
        if (wreck.shouldRenderLandingGear() && wreck.isPartIntact(EnumDriveablePart.coreWheel)) {
            this.renderWreckStaticParts(this.bodyWheelModel, scale);
        }
        if (wreck.shouldRenderLandingGear() && wreck.isPartIntact(EnumDriveablePart.tailWheel)) {
            this.renderWreckStaticParts(this.tailWheelModel, scale);
            this.renderWreckStaticParts(this.tailAnimWheelModel, scale);
        }
        if (wreck.shouldRenderLandingGear() && wreck.isPartIntact(EnumDriveablePart.leftWingWheel)) {
            this.renderWreckStaticParts(this.leftWingWheelModel, scale);
            this.renderWreckStaticParts(this.leftAnimWingWheelModel, scale);
        }
        if (wreck.shouldRenderLandingGear() && wreck.isPartIntact(EnumDriveablePart.rightWingWheel)) {
            this.renderWreckStaticParts(this.rightWingWheelModel, scale);
            this.renderWreckStaticParts(this.rightAnimWingWheelModel, scale);
        }
        for (Propeller propeller : type.propellers) {
            if (!wreck.isPartIntact(propeller.planePart) || this.propellerModels.length <= propeller.ID) continue;
            this.renderWreckPropellerParts(this.propellerModels[propeller.ID], scale);
        }
        for (i = 0; i < this.heliMainRotorModels.length; ++i) {
            if (i < type.heliPropellers.size() && !wreck.isPartIntact(type.heliPropellers.get((int)i).planePart)) continue;
            this.renderWreckAuthoredParts(this.heliMainRotorModels[i], scale);
        }
        for (i = 0; i < this.heliTailRotorModels.length; ++i) {
            if (!wreck.isPartIntact(EnumDriveablePart.tail) || i < type.heliTailPropellers.size() && !wreck.isPartIntact(type.heliTailPropellers.get((int)i).planePart)) continue;
            this.renderWreckAuthoredParts(this.heliTailRotorModels[i], scale);
        }
    }

    private void renderWreckStaticParts(ModelRendererTurbo[] parts, float scale) {
        for (ModelRendererTurbo part : parts) {
            float oldX = part.field_78795_f;
            float oldY = part.field_78796_g;
            float oldZ = part.field_78808_h;
            part.field_78795_f = 0.0f;
            part.field_78796_g = 0.0f;
            part.field_78808_h = 0.0f;
            part.render(scale, this.oldRotateOrder);
            part.field_78795_f = oldX;
            part.field_78796_g = oldY;
            part.field_78808_h = oldZ;
        }
    }

    private void renderWreckPropellerParts(ModelRendererTurbo[] parts, float scale) {
        for (int i = 0; i < parts.length; ++i) {
            ModelRendererTurbo part = parts[i];
            float oldX = part.field_78795_f;
            float oldY = part.field_78796_g;
            float oldZ = part.field_78808_h;
            part.field_78795_f = (float)i * 2.0f * (float)Math.PI / (float)Math.max(1, parts.length);
            part.field_78796_g = 0.0f;
            part.field_78808_h = 0.0f;
            part.render(scale, this.oldRotateOrder);
            part.field_78795_f = oldX;
            part.field_78796_g = oldY;
            part.field_78808_h = oldZ;
        }
    }

    private void renderWreckAuthoredParts(ModelRendererTurbo[] parts, float scale) {
        for (ModelRendererTurbo part : parts) {
            float oldX = part.field_78795_f;
            float oldY = part.field_78796_g;
            float oldZ = part.field_78808_h;
            part.render(scale, this.oldRotateOrder);
            part.field_78795_f = oldX;
            part.field_78796_g = oldY;
            part.field_78808_h = oldZ;
        }
    }

    @Override
    public void renderWingLoss(DriveableType type) {
        super.render(type);
        GL11.glScalef((float)100.0f, (float)100.0f, (float)100.0f);
        this.renderPart(this.leftWingModel);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.leftWingAttach.x, (float)this.leftWingAttach.y, (float)(-this.leftWingAttach.z));
        this.renderPart(this.leftAnimWingModel);
        GL11.glPopMatrix();
        this.renderPart(this.pitchFlapLeftWingModel);
    }

    public void render(float f5, EntityPlane plane, float f) {
        int n;
        float dAngle;
        PlaneType type = plane.getPlaneType();
        for (dAngle = plane.propAngle - plane.prevPropAngle; dAngle > 180.0f; dAngle -= 360.0f) {
        }
        while (dAngle <= -180.0f) {
            dAngle += 360.0f;
        }
        float angle = plane.prevPropAngle + dAngle * f;
        for (Propeller propeller : plane.getPlaneType().propellers) {
            if (!plane.isPartIntact(propeller.planePart) || this.propellerModels.length <= propeller.ID) continue;
            int numParts = this.propellerModels[propeller.ID].length;
            for (int i = 0; i < numParts; ++i) {
                this.propellerModels[propeller.ID][i].field_78795_f = angle + (float)i * 2.0f * (float)Math.PI / (float)numParts;
                this.propellerModels[propeller.ID][i].func_78785_a(f5);
            }
        }
        if (plane.isPartIntact(EnumDriveablePart.nose)) {
            this.renderCachedPlaneSection(0, this.noseModel, f5);
        }
        if (plane.isPartIntact(EnumDriveablePart.bay)) {
            this.renderCachedPlaneSection(1, this.bayModel, f5);
        }
        if (plane.isPartIntact(EnumDriveablePart.tail)) {
            this.renderCachedPlaneSection(2, this.tailModel, f5);
            for (ModelRendererTurbo modelRendererTurbo : this.tailDoorOpenModel) {
                if (!plane.varDoor) continue;
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.tailDoorCloseModel) {
                if (plane.varDoor) continue;
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.yawFlapModel) {
                modelRendererTurbo.field_78796_g = plane.flapsYaw * (float)Math.PI / 180.0f;
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.pitchFlapLeftModel) {
                modelRendererTurbo.field_78808_h = plane.flapsPitchLeft * (float)Math.PI / 180.0f;
                modelRendererTurbo.func_78785_a(f5);
            }
            ModelRendererTurbo[] modelRendererTurboArray = this.pitchFlapRightModel;
            int n2 = modelRendererTurboArray.length;
            for (n = 0; n < n2; ++n) {
                ModelRendererTurbo modelRendererTurbo = modelRendererTurboArray[n];
                modelRendererTurbo.field_78808_h = plane.flapsPitchRight * (float)Math.PI / 180.0f;
                modelRendererTurbo.func_78785_a(f5);
            }
        }
        if (plane.isPartIntact(EnumDriveablePart.skids)) {
            ModelRendererTurbo[] modelRendererTurboArray = this.skidsModel;
            int n3 = modelRendererTurboArray.length;
            for (n = 0; n < n3; ++n) {
                ModelRendererTurbo modelRendererTurbo = modelRendererTurboArray[n];
                if (!plane.varGear) continue;
                modelRendererTurbo.func_78785_a(f5);
            }
        }
        if (plane.isPartIntact(EnumDriveablePart.tailWheel)) {
            ModelRendererTurbo[] modelRendererTurboArray = this.tailWheelModel;
            int n4 = modelRendererTurboArray.length;
            for (n = 0; n < n4; ++n) {
                ModelRendererTurbo modelRendererTurbo = modelRendererTurboArray[n];
                if (!plane.varGear) continue;
                modelRendererTurbo.func_78785_a(f5);
            }
        }
        if (plane.isPartIntact(EnumDriveablePart.leftWing)) {
            this.renderCachedPlaneSection(3, this.leftWingModel, f5);
            for (ModelRendererTurbo modelRendererTurbo : this.leftWingPos1Model) {
                if (!plane.varWing) continue;
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.leftWingPos2Model) {
                if (plane.varWing) continue;
                modelRendererTurbo.func_78785_a(f5);
            }
            ModelRendererTurbo[] modelRendererTurboArray = this.pitchFlapLeftWingModel;
            int n5 = modelRendererTurboArray.length;
            for (n = 0; n < n5; ++n) {
                ModelRendererTurbo modelRendererTurbo = modelRendererTurboArray[n];
                modelRendererTurbo.field_78808_h = plane.flapsPitchLeft * (float)Math.PI / 180.0f;
                modelRendererTurbo.func_78785_a(f5);
            }
        }
        if (plane.isPartIntact(EnumDriveablePart.rightWing)) {
            this.renderCachedPlaneSection(4, this.rightWingModel, f5);
            for (ModelRendererTurbo modelRendererTurbo : this.rightWingPos1Model) {
                if (!plane.varWing) continue;
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.rightWingPos2Model) {
                if (plane.varWing) continue;
                modelRendererTurbo.func_78785_a(f5);
            }
            ModelRendererTurbo[] modelRendererTurboArray = this.pitchFlapRightWingModel;
            int n6 = modelRendererTurboArray.length;
            for (n = 0; n < n6; ++n) {
                ModelRendererTurbo modelRendererTurbo = modelRendererTurboArray[n];
                modelRendererTurbo.field_78808_h = plane.flapsPitchRight * (float)Math.PI / 180.0f;
                modelRendererTurbo.func_78785_a(f5);
            }
        }
        if (plane.isPartIntact(EnumDriveablePart.leftWingWheel)) {
            ModelRendererTurbo[] modelRendererTurboArray = this.leftWingWheelModel;
            int n7 = modelRendererTurboArray.length;
            for (n = 0; n < n7; ++n) {
                ModelRendererTurbo modelRendererTurbo = modelRendererTurboArray[n];
                if (!plane.varGear) continue;
                modelRendererTurbo.func_78785_a(f5);
            }
        }
        if (plane.isPartIntact(EnumDriveablePart.rightWingWheel)) {
            ModelRendererTurbo[] modelRendererTurboArray = this.rightWingWheelModel;
            int n8 = modelRendererTurboArray.length;
            for (n = 0; n < n8; ++n) {
                ModelRendererTurbo modelRendererTurbo = modelRendererTurboArray[n];
                if (!plane.varGear) continue;
                modelRendererTurbo.func_78785_a(f5);
            }
        }
        if (plane.isPartIntact(EnumDriveablePart.core)) {
            float time;
            int afterburnTicks;
            boolean afterburning;
            float throttle;
            float maxRot;
            float height;
            this.renderCachedBody(f5, false);
            for (ModelRendererTurbo modelRendererTurbo : this.bodyDoorOpenModel) {
                if (!plane.varDoor) continue;
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.bodyDoorCloseModel) {
                if (plane.varDoor) continue;
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.hudModel) {
                modelRendererTurbo.field_78795_f = -(plane.axes.getRoll() * (float)Math.PI / 180.0f);
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.throttleModel) {
                modelRendererTurbo.field_78808_h = plane.throttle * ((float)Math.PI * this.throttleModelMaxRot / 180.0f);
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.fuelIndicatorModel) {
                modelRendererTurbo.field_78795_f = -(plane.driveableData.fuelInTank / (float)plane.getPlaneType().fuelTankSize) * ((float)Math.PI * this.fuelIndicatorModelMaxRot / 180.0f);
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.altimeterIndicatorModel1) {
                height = (float)plane.field_70163_u;
                modelRendererTurbo.field_78795_f = -(height / 160.0f);
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.altimeterIndicatorModel2) {
                height = (float)plane.field_70163_u;
                modelRendererTurbo.field_78795_f = -(height / 1600.0f);
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.compassIndicatorModel) {
                modelRendererTurbo.field_78795_f = -(plane.axes.getYaw() * (float)Math.PI / 180.0f);
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.airspeedIndicatorModel) {
                modelRendererTurbo.field_78795_f = -(plane.control.V * this.speedTypeMutliplier * (float)Math.PI / 180.0f);
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.turnCoordinatorModel) {
                modelRendererTurbo.field_78795_f = -(plane.flapsYaw * (float)Math.PI / 180.0f);
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.VSIndicatorModel) {
                modelRendererTurbo.field_78795_f = (float)((double)((float)((double)plane.control.V * 0.86898)) * Math.sin(plane.field_70127_C * (float)Math.PI / 180.0f) * 0.5144) * ((float)Math.PI * this.VSILimitMultiplier) / 180.0f;
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.oilIndicatorModel) {
                maxRot = this.oilIndicatorModelMaxRot;
                throttle = plane.throttle;
                afterburning = plane.afterBurning;
                afterburnTicks = plane.afterburnTicks;
                time = (float)plane.field_70173_aa + f5;
                float idleLockAngle = 30.0f;
                boolean isIdleRange = plane.throttle >= 0.005f && plane.throttle <= 0.2f;
                float targetAngleDeg = 0.0f;
                if (isIdleRange && plane.oilNeedleAngle < 30.0f) {
                    plane.oilNeedleAngle += (idleLockAngle - plane.oilNeedleAngle) * 0.005f;
                } else if (throttle > 0.01f) {
                    if (afterburning && throttle >= 1.0f) {
                        plane.oilAfterburnInfluence += 5.0E-5f;
                        if (plane.oilAfterburnInfluence > 1.0f) {
                            plane.oilAfterburnInfluence = 1.0f;
                        }
                    } else {
                        plane.oilAfterburnInfluence -= 5.0E-5f;
                        if (plane.oilAfterburnInfluence < 0.0f) {
                            plane.oilAfterburnInfluence = 0.0f;
                        }
                    }
                    float heatPercent = throttle * (0.7f + 0.3f * plane.oilAfterburnInfluence);
                    targetAngleDeg = maxRot * heatPercent;
                }
                float delta = targetAngleDeg - plane.oilNeedleAngle;
                float afterburnProgress = Math.min((float)plane.afterburnTicks / (float)type.oilCookTime, 1.0f);
                float afterburnMultiplier = 1.0f;
                float tempFactor = plane.oilNeedleAngle / maxRot;
                float riseInertia = (5.0E-4f * (1.0f - tempFactor) + 1.0E-4f) * afterburnMultiplier;
                float fallInertia = 2.0E-5f * (1.0f - tempFactor * tempFactor) + 2.5E-5f;
                float inertia = delta > 0.0f ? riseInertia : fallInertia;
                plane.oilNeedleAngle += delta * inertia;
                float wiggle = afterburnProgress != 0.0f ? (float)Math.sin(time * 2.0f) * 0.1f * throttle : (float)Math.sin(time * 0.95f) * 0.01f * throttle;
                plane.oilNeedleAngle += wiggle;
                plane.oilNeedleAngle = Math.max(0.0f, Math.min(plane.oilNeedleAngle, maxRot));
                if (throttle < 0.01f && !afterburning) {
                    plane.oilNeedleAngle -= 0.5f;
                    if (plane.oilNeedleAngle < 0.0f) {
                        plane.oilNeedleAngle = 0.0f;
                    }
                }
                modelRendererTurbo.field_78795_f = -plane.oilNeedleAngle * (float)Math.PI / 180.0f;
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.RPMIndicatorModel) {
                plane.RPMBoostMultiplier = plane.afterBurning ? (plane.RPMBoostMultiplier += 5.0E-5f) : (plane.RPMBoostMultiplier -= 5.0E-5f);
                if (plane.RPMBoostMultiplier > 1.0f) {
                    plane.RPMBoostMultiplier = 1.0f;
                } else if (plane.RPMBoostMultiplier < 0.9f) {
                    plane.RPMBoostMultiplier = 0.9f;
                }
                modelRendererTurbo.field_78795_f = -plane.throttle * ((float)Math.PI * (this.RPMIndicatorModelMaxRot * plane.RPMBoostMultiplier) / 180.0f);
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.waterIndicatorModel) {
                maxRot = this.waterIndicatorModelMaxRot;
                throttle = plane.throttle;
                afterburning = plane.afterBurning;
                afterburnTicks = plane.afterburnTicks;
                time = (float)plane.field_70173_aa + f5;
                float targetAngleDeg = 0.0f;
                if (throttle > 0.01f) {
                    if (afterburning && throttle >= 1.0f) {
                        plane.waterAfterburnInfluence += 5.0E-5f;
                        if (plane.waterAfterburnInfluence > 1.0f) {
                            plane.waterAfterburnInfluence = 1.0f;
                        }
                    } else {
                        plane.waterAfterburnInfluence -= 5.0E-5f;
                        if (plane.waterAfterburnInfluence < 0.0f) {
                            plane.waterAfterburnInfluence = 0.0f;
                        }
                    }
                    float heatPercent = throttle * (0.7f + 0.3f * plane.waterAfterburnInfluence);
                    targetAngleDeg = maxRot * heatPercent;
                }
                float delta = targetAngleDeg - plane.waterNeedleAngle;
                float afterburnProgress = Math.min((float)plane.afterburnTicks / (float)type.oilCookTime, 1.0f);
                float afterburnMultiplier = 1.0f - afterburnProgress * 0.25f;
                float tempFactor = plane.waterNeedleAngle / maxRot;
                float riseInertia = (5.0E-4f * (1.0f - tempFactor) + 1.0E-4f) * afterburnMultiplier;
                float fallInertia = 2.0E-5f * (1.0f - tempFactor * tempFactor) + 2.5E-5f;
                float inertia = delta > 0.0f ? riseInertia : fallInertia;
                plane.waterNeedleAngle += delta * inertia;
                float wiggle = (float)Math.sin(time * 0.25f) * 0.01f * throttle;
                plane.waterNeedleAngle += wiggle;
                plane.waterNeedleAngle = Math.max(0.0f, Math.min(plane.waterNeedleAngle, maxRot));
                if (throttle < 0.01f && !afterburning) {
                    plane.waterNeedleAngle -= 0.5f;
                    if (plane.waterNeedleAngle < 0.0f) {
                        plane.waterNeedleAngle = 0.0f;
                    }
                }
                modelRendererTurbo.field_78795_f = -plane.waterNeedleAngle * (float)Math.PI / 180.0f;
                modelRendererTurbo.func_78785_a(f5);
            }
            for (ModelRendererTurbo modelRendererTurbo : this.timeIndicatorModel) {
                Minecraft mc = Minecraft.func_71410_x();
                WorldClient world = mc.field_71441_e;
                long ticks = world.func_72820_D();
                double realMinutes = (double)ticks / 1200.0;
                modelRendererTurbo.field_78795_f = (float)(-(realMinutes / 3.1415927410125732));
                modelRendererTurbo.func_78785_a(f5);
            }
            ModelRendererTurbo[] modelRendererTurboArray = this.controlStickModel;
            int n9 = modelRendererTurboArray.length;
            for (n = 0; n < n9; ++n) {
                ModelRendererTurbo modelRendererTurbo = modelRendererTurboArray[n];
                modelRendererTurbo.field_78808_h = -(plane.flapsPitchRight + plane.flapsPitchLeft) / 2.0f * (float)Math.PI / 180.0f;
                modelRendererTurbo.field_78795_f = -plane.flapsYaw * (float)Math.PI / 180.0f - plane.flapsPitchRight * (float)Math.PI / 180.0f + plane.flapsPitchLeft * (float)Math.PI / 180.0f;
                modelRendererTurbo.func_78785_a(f5);
            }
            if (plane.mode == EnumPlaneMode.HELI) {
                this.renderPart(this.helicopterModeParts);
            } else {
                this.renderPart(this.planeModeParts);
            }
        }
        if (plane.isPartIntact(EnumDriveablePart.coreWheel)) {
            ModelRendererTurbo[] modelRendererTurboArray = this.bodyWheelModel;
            int n10 = modelRendererTurboArray.length;
            for (n = 0; n < n10; ++n) {
                ModelRendererTurbo modelRendererTurbo = modelRendererTurboArray[n];
                if (!plane.varGear) continue;
                modelRendererTurbo.func_78785_a(f5);
            }
        }
        if (plane.isPartIntact(EnumDriveablePart.topWing)) {
            this.renderCachedPlaneSection(5, this.topWingModel, f5);
        }
        for (EntitySeat entitySeat : plane.seats) {
            if (entitySeat == null || entitySeat.seatInfo == null || entitySeat.seatInfo.gunName == null || this.gunModels.get(entitySeat.seatInfo.gunName) == null || !plane.isPartIntact(entitySeat.seatInfo.part)) continue;
            float yaw = entitySeat.prevLooking.getYaw() + (entitySeat.looking.getYaw() - entitySeat.prevLooking.getYaw()) * f;
            float pitch = entitySeat.prevLooking.getPitch() + (entitySeat.looking.getPitch() - entitySeat.prevLooking.getPitch()) * f;
            ModelRendererTurbo[][] gunModel = (ModelRendererTurbo[][])this.gunModels.get(entitySeat.seatInfo.gunName);
            for (ModelRendererTurbo gunModelPart : gunModel[0]) {
                gunModelPart.field_78796_g = (180.0f - yaw) * (float)Math.PI / 180.0f;
                gunModelPart.func_78785_a(f5);
            }
            for (ModelRendererTurbo gunModelPart : gunModel[1]) {
                gunModelPart.field_78796_g = (180.0f - yaw) * (float)Math.PI / 180.0f;
                gunModelPart.field_78808_h = -pitch * (float)Math.PI / 180.0f;
                gunModelPart.func_78785_a(f5);
            }
            for (ModelRendererTurbo gunModelPart : gunModel[2]) {
                gunModelPart.field_78796_g = (180.0f - yaw) * (float)Math.PI / 180.0f;
                gunModelPart.field_78808_h = -pitch * (float)Math.PI / 180.0f;
                gunModelPart.func_78785_a(f5);
            }
            if (gunModel.length <= 3) continue;
            float minigunSpeed = entitySeat.getMinigunSpeed();
            for (ModelRendererTurbo gunModelPart : gunModel[3]) {
                gunModelPart.field_78796_g = (180.0f - yaw) * (float)Math.PI / 180.0f;
                gunModelPart.field_78808_h = -pitch * (float)Math.PI / 180.0f;
                gunModelPart.field_78795_f = entitySeat.minigunAngle * 0.5f;
                gunModelPart.func_78785_a(f5);
            }
        }
    }

    public void renderValk(EntityPlane plane, float f5, int id) {
        for (ModelRendererTurbo aModel : this.valkyrie[id]) {
            aModel.func_78785_a(f5);
        }
    }

    public void renderLeftWing(EntityPlane plane, float f5) {
        if (plane.isPartIntact(EnumDriveablePart.leftWing)) {
            for (ModelRendererTurbo aAnimLeftWingModel : this.leftAnimWingModel) {
                aAnimLeftWingModel.func_78785_a(f5);
            }
        }
    }

    public void renderRightWing(EntityPlane plane, float f5) {
        if (plane.isPartIntact(EnumDriveablePart.rightWing)) {
            for (ModelRendererTurbo aAnimRightWingModel : this.rightAnimWingModel) {
                aAnimRightWingModel.func_78785_a(f5);
            }
        }
    }

    public void renderBodyCoverWheel1(EntityPlane plane, float f5) {
        if (plane.isPartIntact(EnumDriveablePart.core)) {
            for (ModelRendererTurbo aAnimLeftWingWheelModel : this.bodyAnimCoverModel1) {
                aAnimLeftWingWheelModel.func_78785_a(f5);
            }
        }
    }

    public void renderBodyCoverWheel2(EntityPlane plane, float f5) {
        if (plane.isPartIntact(EnumDriveablePart.core)) {
            for (ModelRendererTurbo aAnimLeftWingWheelModel : this.bodyAnimCoverModel2) {
                aAnimLeftWingWheelModel.func_78785_a(f5);
            }
        }
    }

    public void renderLeftWingWheel(EntityPlane plane, float f5) {
        if (plane.isPartIntact(EnumDriveablePart.leftWingWheel)) {
            for (ModelRendererTurbo aAnimLeftWingWheelModel : this.leftAnimWingWheelModel) {
                aAnimLeftWingWheelModel.func_78785_a(f5);
            }
        }
    }

    public void renderRightWingWheel(EntityPlane plane, float f5) {
        if (plane.isPartIntact(EnumDriveablePart.rightWingWheel)) {
            for (ModelRendererTurbo aAnimRightWingWheelModel : this.rightAnimWingWheelModel) {
                aAnimRightWingWheelModel.func_78785_a(f5);
            }
        }
    }

    public void renderCoreWheel(EntityPlane plane, float f5) {
        if (plane.isPartIntact(EnumDriveablePart.coreWheel)) {
            for (ModelRendererTurbo aAnimBodyWheelModel : this.bodyAnimWheelModel) {
                aAnimBodyWheelModel.func_78785_a(f5);
            }
        }
    }

    public void renderTailWheel(EntityPlane plane, float f5) {
        if (plane.isPartIntact(EnumDriveablePart.tailWheel)) {
            for (ModelRendererTurbo aAnimTailWheelModel : this.tailAnimWheelModel) {
                aAnimTailWheelModel.func_78785_a(f5);
            }
        }
    }

    public void renderDoor(EntityPlane plane, float f5) {
        if (plane.isPartIntact(EnumDriveablePart.core)) {
            for (ModelRendererTurbo aDoorAnimModel : this.doorAnimModel) {
                aDoorAnimModel.func_78785_a(f5);
            }
        }
    }

    public void renderLeftWingFlap(EntityPlane plane, float f5) {
        if (plane.isPartIntact(EnumDriveablePart.leftWing)) {
            for (ModelRendererTurbo aAnimLeftWingFlapModel : this.leftAnimWingFlapModel) {
                aAnimLeftWingFlapModel.func_78785_a(f5);
            }
        }
    }

    public void renderRightWingFlap(EntityPlane plane, float f5) {
        if (plane.isPartIntact(EnumDriveablePart.rightWing)) {
            for (ModelRendererTurbo aAnimRightWingFlapModel : this.rightAnimWingFlapModel) {
                aAnimRightWingFlapModel.func_78785_a(f5);
            }
        }
    }

    public void renderRotor(EntityPlane plane, float f5, int i) {
        PlaneType type = plane.getPlaneType();
        if (i >= type.heliPropellers.size() || plane.isPartIntact(type.heliPropellers.get((int)i).planePart)) {
            for (int j = 0; j < this.heliMainRotorModels[i].length; ++j) {
                this.heliMainRotorModels[i][j].func_78785_a(f5);
            }
        }
    }

    private void renderCachedPlaneSection(int section, ModelRendererTurbo[] parts, float scale) {
        if (!this.isPlaneSectionCompiled[section]) {
            this.planeDisplayLists[section] = this.compileStaticDisplayList(parts, scale, false);
            this.isPlaneSectionCompiled[section] = this.planeDisplayLists[section] > 0;
            return;
        }
        GL11.glCallList((int)this.planeDisplayLists[section]);
    }

    @Override
    public void clearModelCache() {
        super.clearModelCache();
        for (int i = 0; i < this.planeDisplayLists.length; ++i) {
            if (this.planeDisplayLists[i] > 0) {
                GL11.glDeleteLists((int)this.planeDisplayLists[i], (int)1);
            }
            this.planeDisplayLists[i] = -1;
            this.isPlaneSectionCompiled[i] = false;
        }
        if (this.rviStaticDisplayList > 0) {
            GL11.glDeleteLists((int)this.rviStaticDisplayList, (int)1);
        }
        this.rviStaticDisplayList = -1;
        this.isRVIStaticCompiled = false;
    }

    public void renderTailRotor(EntityPlane plane, float f5, int i) {
        PlaneType type = plane.getPlaneType();
        if (i >= type.heliTailPropellers.size() || plane.isPartIntact(type.heliTailPropellers.get((int)i).planePart)) {
            for (int j = 0; j < this.heliTailRotorModels[i].length; ++j) {
                this.heliTailRotorModels[i][j].func_78785_a(f5);
            }
        }
    }

    @Override
    public void flipAll() {
        super.flipAll();
        this.flip(this.noseModel);
        this.flip(this.leftWingModel);
        this.flip(this.rightWingModel);
        this.flip(this.topWingModel);
        this.flip(this.bayModel);
        this.flip(this.tailModel);
        this.flip(this.yawFlapModel);
        this.flip(this.skidsModel);
        this.flip(this.helicopterModeParts);
        this.flip(this.planeModeParts);
        this.flip(this.pitchFlapLeftModel);
        this.flip(this.pitchFlapRightModel);
        this.flip(this.pitchFlapLeftWingModel);
        this.flip(this.pitchFlapRightWingModel);
        this.flip(this.controlStickModel);
        this.flip(this.bodyWheelModel);
        this.flip(this.tailWheelModel);
        this.flip(this.leftWingWheelModel);
        this.flip(this.rightWingWheelModel);
        this.flip(this.tailDoorOpenModel);
        this.flip(this.tailDoorCloseModel);
        this.flip(this.rightWingPos1Model);
        this.flip(this.rightWingPos2Model);
        this.flip(this.leftWingPos1Model);
        this.flip(this.leftWingPos2Model);
        this.flip(this.hudModel);
        this.flip(this.throttleModel);
        this.flip(this.fuelIndicatorModel);
        this.flip(this.altimeterIndicatorModel1);
        this.flip(this.altimeterIndicatorModel2);
        this.flip(this.compassIndicatorModel);
        this.flip(this.airspeedIndicatorModel);
        this.flip(this.turnCoordinatorModel);
        this.flip(this.VSIndicatorModel);
        this.flip(this.oilIndicatorModel);
        this.flip(this.RPMIndicatorModel);
        this.flip(this.waterIndicatorModel);
        this.flip(this.timeIndicatorModel);
        this.flip(this.leftAnimWingModel);
        this.flip(this.rightAnimWingModel);
        this.flip(this.bodyAnimWheelModel);
        this.flip(this.tailAnimWheelModel);
        this.flip(this.bodyAnimCoverModel1);
        this.flip(this.bodyAnimCoverModel2);
        this.flip(this.leftAnimWingWheelModel);
        this.flip(this.rightAnimWingWheelModel);
        this.flip(this.doorAnimModel);
        this.flip(this.leftAnimWingFlapModel);
        this.flip(this.rightAnimWingFlapModel);
        for (ModelRendererTurbo[] valkModel : this.valkyrie) {
            this.flip(valkModel);
        }
        for (ModelRendererTurbo[] propellerModel : this.propellerModels) {
            this.flip(propellerModel);
        }
        for (ModelRendererTurbo[] propellerModel : this.heliMainRotorModels) {
            this.flip(propellerModel);
        }
        for (ModelRendererTurbo[] propellerModel : this.heliTailRotorModels) {
            this.flip(propellerModel);
        }
    }

    @Override
    public void translateAll(float x, float y, float z) {
        super.translateAll(x, y, z);
        this.translate(this.noseModel, x, y, z);
        this.translate(this.leftWingModel, x, y, z);
        this.translate(this.rightWingModel, x, y, z);
        this.translate(this.topWingModel, x, y, z);
        this.translate(this.bayModel, x, y, z);
        this.translate(this.tailModel, x, y, z);
        this.translate(this.yawFlapModel, x, y, z);
        this.translate(this.skidsModel, x, y, z);
        this.translate(this.helicopterModeParts, x, y, z);
        this.translate(this.planeModeParts, x, y, z);
        this.translate(this.pitchFlapLeftModel, x, y, z);
        this.translate(this.pitchFlapRightModel, x, y, z);
        this.translate(this.pitchFlapLeftWingModel, x, y, z);
        this.translate(this.pitchFlapRightWingModel, x, y, z);
        this.translate(this.controlStickModel, x, y, z);
        this.translate(this.bodyWheelModel, x, y, z);
        this.translate(this.tailWheelModel, x, y, z);
        this.translate(this.leftWingWheelModel, x, y, z);
        this.translate(this.rightWingWheelModel, x, y, z);
        this.translate(this.tailDoorOpenModel, x, y, z);
        this.translate(this.tailDoorCloseModel, x, y, z);
        this.translate(this.rightWingPos1Model, x, y, z);
        this.translate(this.rightWingPos2Model, x, y, z);
        this.translate(this.leftWingPos1Model, x, y, z);
        this.translate(this.leftWingPos2Model, x, y, z);
        this.translate(this.hudModel, x, y, z);
        this.translate(this.throttleModel, x, y, z);
        this.translate(this.fuelIndicatorModel, x, y, z);
        this.translate(this.altimeterIndicatorModel1, x, y, z);
        this.translate(this.altimeterIndicatorModel2, x, y, z);
        this.translate(this.compassIndicatorModel, x, y, z);
        this.translate(this.airspeedIndicatorModel, x, y, z);
        this.translate(this.turnCoordinatorModel, x, y, z);
        this.translate(this.VSIndicatorModel, x, y, z);
        this.translate(this.oilIndicatorModel, x, y, z);
        this.translate(this.RPMIndicatorModel, x, y, z);
        this.translate(this.waterIndicatorModel, x, y, z);
        this.translate(this.timeIndicatorModel, x, y, z);
        this.translate(this.leftAnimWingModel, x, y, z);
        this.translate(this.rightAnimWingModel, x, y, z);
        this.translate(this.bodyAnimWheelModel, x, y, z);
        this.translate(this.tailAnimWheelModel, x, y, z);
        this.translate(this.bodyAnimCoverModel1, x, y, z);
        this.translate(this.bodyAnimCoverModel2, x, y, z);
        this.translate(this.leftAnimWingWheelModel, x, y, z);
        this.translate(this.rightAnimWingWheelModel, x, y, z);
        this.translate(this.doorAnimModel, x, y, z);
        this.translate(this.leftAnimWingFlapModel, x, y, z);
        this.translate(this.rightAnimWingFlapModel, x, y, z);
        for (ModelRendererTurbo[] modelRendererTurboArray : this.valkyrie) {
            this.translate(modelRendererTurboArray, x, y, z);
        }
        for (ModelRendererTurbo[] modelRendererTurboArray : this.propellerModels) {
            this.translate(modelRendererTurboArray, x, y, z);
        }
        for (ModelRendererTurbo[] modelRendererTurboArray : this.heliMainRotorModels) {
            this.translate(modelRendererTurboArray, x, y, z);
        }
        for (ModelRendererTurbo[] modelRendererTurboArray : this.heliTailRotorModels) {
            this.translate(modelRendererTurboArray, x, y, z);
        }
        for (ModelRendererTurbo[] modelRendererTurboArray : this.heliMainRotorOrigins) {
            Vector3f.add((Vector3f)modelRendererTurboArray, new Vector3f(x / 16.0f, y / 16.0f, z / 16.0f), (Vector3f)modelRendererTurboArray);
        }
        for (ModelRendererTurbo[] modelRendererTurboArray : this.heliTailRotorOrigins) {
            Vector3f.add((Vector3f)modelRendererTurboArray, new Vector3f(x / 16.0f, y / 16.0f, z / 16.0f), (Vector3f)modelRendererTurboArray);
        }
    }
}

