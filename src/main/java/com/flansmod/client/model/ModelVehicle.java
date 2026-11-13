/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.model.AdvancedModelLoader
 *  net.minecraftforge.client.model.IModelCustom
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.ClientPerformanceGovernor;
import com.flansmod.client.model.AnimTankTrack;
import com.flansmod.client.model.AnimTrackLink;
import com.flansmod.client.model.ModelDriveable;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityDriveableWreck;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.VehicleType;
import com.flansmod.common.vector.Vector3f;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.IModelCustom;
import org.lwjgl.opengl.GL11;

public class ModelVehicle
extends ModelDriveable {
    public ModelRendererTurbo[] turretModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] barrelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[][] ammoModel = new ModelRendererTurbo[0][0];
    public ModelRendererTurbo[] frontWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] backWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftFrontWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightFrontWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftBackWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightBackWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightTrackModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftTrackModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightTrackWheelModels = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftTrackWheelModels = new ModelRendererTurbo[0];
    public ModelRendererTurbo[][] leftAnimTrackModel = new ModelRendererTurbo[0][0];
    public ModelRendererTurbo[][] rightAnimTrackModel = new ModelRendererTurbo[0][0];
    public ModelRendererTurbo[] fancyTrackModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] fancyTrackModel2 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightAnimTrackModel1 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftAnimTrackModel1 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightAnimTrackModel2 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftAnimTrackModel2 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightAnimTrackModel3 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftAnimTrackModel3 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] rightAnimTrackModel4 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftAnimTrackModel4 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] bodyDoorOpenModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] bodyDoorCloseModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] trailerModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] steeringWheelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] turretDoorOpenModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] turretDoorCloseModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] drillHeadModel = new ModelRendererTurbo[0];
    public Vector3f drillHeadOrigin = new Vector3f();
    public ModelRendererTurbo[] rightSkirtModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leftSkirtModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] turretSkirtModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] barrelSpecModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] animBarrelModel = new ModelRendererTurbo[0];
    public Vector3f barrelAttach = new Vector3f();
    public ModelRendererTurbo[] doorAnimModel = new ModelRendererTurbo[0];
    public Vector3f doorAttach = new Vector3f();
    public ModelRendererTurbo[] door2AnimModel = new ModelRendererTurbo[0];
    public Vector3f door2Attach = new Vector3f();
    public ModelRendererTurbo[] drakonModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] drakonReloadModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] drakonArmModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] drakonRailModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] drakonDoorModel = new ModelRendererTurbo[0];
    public Vector3f drakonArmAttach = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f drakonRailAttach = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f drakonDoorAttach = new Vector3f(0.0f, 0.0f, 0.0f);
    public float animFrameLeft = 0.0f;
    public float animFrameRight = 0.0f;
    public Vector3f turretScale = new Vector3f(1.0f, 1.0f, 1.0f);
    public Vector3f turretTrans = new Vector3f(0.0f, 0.0f, 0.0f);
    public boolean fancyTurret = false;
    public String turretName;
    public boolean flipLeftFancyTrack = false;
    public boolean alternateFancyTrackModels = false;
    private VehicleType fancyTrackMappingType;
    private EnumDriveablePart leftLinkTrackPart = EnumDriveablePart.leftTrack;
    private EnumDriveablePart rightLinkTrackPart = EnumDriveablePart.rightTrack;
    private int turretDisplayList = -1;
    private boolean isTurretCompiled = false;
    private int trackDisplayList = -1;
    private boolean isTrackCompiled = false;
    private ModelRendererTurbo[] combinedStaticTrackModel;
    private int rviStaticDisplayList = -1;
    private boolean isRVIStaticCompiled = false;
    private int[] leftFixedTrackDisplayLists;
    private int[] rightFixedTrackDisplayLists;
    private int[] leftAnimatedTrackDisplayLists;
    private int[] rightAnimatedTrackDisplayLists;
    private int fancyTrackDisplayList = -1;
    private int fancyTrackDisplayList2 = -1;
    private boolean vehicleTextureBindingPrepared = false;
    private final Map<EntityVehicle, FancyTrackBatch> fancyTrackBatchCache = new WeakHashMap<EntityVehicle, FancyTrackBatch>();
    private VehicleType wreckFancyTrackType;
    private int wreckLeftFancyTrackDisplayList = -1;
    private int wreckRightFancyTrackDisplayList = -1;
    private IModelCustom fancyTurretCustomModel;
    private String fancyTurretCustomModelName;

    private void prepareVehicleTextureBinding() {
        if (this.vehicleTextureBindingPrepared) {
            return;
        }
        this.prepareStaticPartsForExternalTextureBinding(this.bodyModel);
        this.prepareStaticPartsForExternalTextureBinding(this.bodyDoorOpenModel);
        this.prepareStaticPartsForExternalTextureBinding(this.bodyDoorCloseModel);
        this.prepareStaticPartsForExternalTextureBinding(this.turretModel);
        this.prepareStaticPartsForExternalTextureBinding(this.turretDoorOpenModel);
        this.prepareStaticPartsForExternalTextureBinding(this.turretDoorCloseModel);
        this.prepareStaticPartsForExternalTextureBinding(this.turretSkirtModel);
        this.prepareStaticPartsForExternalTextureBinding(this.barrelModel);
        this.prepareStaticPartsForExternalTextureBinding(this.barrelSpecModel);
        this.prepareStaticPartsForExternalTextureBinding(this.animBarrelModel);
        this.prepareStaticPartsForExternalTextureBinding(this.trailerModel);
        this.prepareStaticPartsForExternalTextureBinding(this.rightSkirtModel);
        this.prepareStaticPartsForExternalTextureBinding(this.leftSkirtModel);
        this.prepareStaticPartsForExternalTextureBinding(this.steeringWheelModel);
        this.prepareStaticPartsForExternalTextureBinding(this.drillHeadModel);
        this.prepareStaticPartsForExternalTextureBinding(this.frontWheelModel);
        this.prepareStaticPartsForExternalTextureBinding(this.backWheelModel);
        this.prepareStaticPartsForExternalTextureBinding(this.leftFrontWheelModel);
        this.prepareStaticPartsForExternalTextureBinding(this.rightFrontWheelModel);
        this.prepareStaticPartsForExternalTextureBinding(this.leftBackWheelModel);
        this.prepareStaticPartsForExternalTextureBinding(this.rightBackWheelModel);
        this.prepareStaticPartsForExternalTextureBinding(this.leftTrackModel);
        this.prepareStaticPartsForExternalTextureBinding(this.rightTrackModel);
        this.prepareStaticPartsForExternalTextureBinding(this.leftTrackWheelModels);
        this.prepareStaticPartsForExternalTextureBinding(this.rightTrackWheelModels);
        this.prepareStaticPartsForExternalTextureBinding(this.doorAnimModel);
        this.prepareStaticPartsForExternalTextureBinding(this.door2AnimModel);
        this.prepareStaticPartsForExternalTextureBinding(this.drakonModel);
        this.prepareStaticPartsForExternalTextureBinding(this.drakonReloadModel);
        this.prepareStaticPartsForExternalTextureBinding(this.drakonArmModel);
        this.prepareStaticPartsForExternalTextureBinding(this.drakonRailModel);
        this.prepareStaticPartsForExternalTextureBinding(this.drakonDoorModel);
        this.prepareStaticPartsForExternalTextureBinding(this.fancyTrackModel);
        this.prepareStaticPartsForExternalTextureBinding(this.fancyTrackModel2);
        for (ModelRendererTurbo[] frame : this.leftAnimTrackModel) {
            this.prepareStaticPartsForExternalTextureBinding(frame);
        }
        for (ModelRendererTurbo[] frame : this.rightAnimTrackModel) {
            this.prepareStaticPartsForExternalTextureBinding(frame);
        }
        this.prepareStaticPartsForExternalTextureBinding(this.leftAnimTrackModel1);
        this.prepareStaticPartsForExternalTextureBinding(this.leftAnimTrackModel2);
        this.prepareStaticPartsForExternalTextureBinding(this.leftAnimTrackModel3);
        this.prepareStaticPartsForExternalTextureBinding(this.leftAnimTrackModel4);
        this.prepareStaticPartsForExternalTextureBinding(this.rightAnimTrackModel1);
        this.prepareStaticPartsForExternalTextureBinding(this.rightAnimTrackModel2);
        this.prepareStaticPartsForExternalTextureBinding(this.rightAnimTrackModel3);
        this.prepareStaticPartsForExternalTextureBinding(this.rightAnimTrackModel4);
        for (ModelRendererTurbo[] ammoSlot : this.ammoModel) {
            this.prepareStaticPartsForExternalTextureBinding(ammoSlot);
        }
        this.vehicleTextureBindingPrepared = true;
    }

    @Override
    public void render(EntityDriveable driveable, float f1) {
        this.prepareVehicleTextureBinding();
        this.render(0.0625f, (EntityVehicle)driveable, f1);
    }

    @Override
    public void render(DriveableType type) {
        this.prepareVehicleTextureBinding();
        super.render(type);
        this.renderPart(this.leftBackWheelModel);
        this.renderPart(this.rightBackWheelModel);
        this.renderPart(this.leftFrontWheelModel);
        this.renderPart(this.rightFrontWheelModel);
        this.renderCachedTracks(0.0625f);
        this.renderPart(this.rightTrackWheelModels);
        this.renderPart(this.leftTrackWheelModels);
        this.renderPart(this.bodyDoorCloseModel);
        this.renderPart(this.trailerModel);
        this.renderPart(this.rightSkirtModel);
        this.renderPart(this.leftSkirtModel);
        GL11.glPushMatrix();
        GL11.glScalef((float)this.turretScale.x, (float)this.turretScale.y, (float)this.turretScale.z);
        GL11.glTranslatef((float)this.turretTrans.x, (float)this.turretTrans.y, (float)this.turretTrans.z);
        this.renderCachedTurret(0.0625f);
        this.renderPart(this.turretDoorCloseModel);
        this.renderPart(this.turretSkirtModel);
        this.renderPart(this.barrelModel);
        GL11.glPopMatrix();
        this.renderPart(this.drillHeadModel);
        for (ModelRendererTurbo[] mods : this.ammoModel) {
            this.renderPart(mods);
        }
        for (ModelRendererTurbo[] latm : this.leftAnimTrackModel) {
            this.renderPart(latm);
        }
        for (ModelRendererTurbo[] ratm : this.rightAnimTrackModel) {
            this.renderPart(ratm);
        }
        this.renderPart(this.rightAnimTrackModel1);
        this.renderPart(this.leftAnimTrackModel1);
        this.renderPart(this.rightAnimTrackModel2);
        this.renderPart(this.leftAnimTrackModel2);
        this.renderPart(this.rightAnimTrackModel3);
        this.renderPart(this.leftAnimTrackModel3);
        this.renderPart(this.rightAnimTrackModel4);
        this.renderPart(this.leftAnimTrackModel4);
        this.renderPart(this.steeringWheelModel);
        this.renderPart(this.steeringWheelModel);
        this.renderPart(this.barrelSpecModel);
        this.renderTrackInGUI(type);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.barrelAttach.x, (float)this.barrelAttach.y, (float)(-this.barrelAttach.z));
        this.renderPart(this.animBarrelModel);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.doorAttach.x, (float)this.doorAttach.y, (float)(-this.doorAttach.z));
        this.renderPart(this.doorAnimModel);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.door2Attach.x, (float)this.door2Attach.y, (float)(-this.door2Attach.z));
        this.renderPart(this.door2AnimModel);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.drakonArmAttach.x, (float)this.drakonArmAttach.y, (float)this.drakonArmAttach.z);
        this.renderPart(this.drakonArmModel);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.drakonRailAttach.x, (float)this.drakonRailAttach.y, (float)this.drakonRailAttach.z);
        this.renderPart(this.drakonRailModel);
        this.renderPart(this.drakonModel);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.drakonDoorAttach.x, (float)this.drakonDoorAttach.y, (float)this.drakonDoorAttach.z);
        this.renderPart(this.drakonDoorModel);
        GL11.glPopMatrix();
    }

    @Override
    public void renderRVI(DriveableType driveableType, float turretYaw, float turretPitch, float wheelAngle, float leftTrackAngle, float rightTrackAngle, float propellerAngle, float rotorAngle) {
        this.prepareVehicleTextureBinding();
        float scale = 0.0625f;
        this.renderCachedRVIStatic(driveableType, scale);
        this.renderDynamicGunModels();
        VehicleType type = (VehicleType)driveableType;
        float renderedWheelAngle = type.rotateWheels ? wheelAngle : 0.0f;
        float renderedLeftTrackAngle = type.rotateWheels ? leftTrackAngle : 0.0f;
        float renderedRightTrackAngle = type.rotateWheels ? rightTrackAngle : 0.0f;
        for (ModelRendererTurbo part : this.leftBackWheelModel) {
            part.field_78808_h = -renderedWheelAngle;
            part.render(scale, this.oldRotateOrder);
        }
        for (ModelRendererTurbo part : this.rightBackWheelModel) {
            part.field_78808_h = -renderedWheelAngle;
            part.render(scale, this.oldRotateOrder);
        }
        for (ModelRendererTurbo part : this.leftFrontWheelModel) {
            part.field_78808_h = -renderedWheelAngle;
            part.render(scale, this.oldRotateOrder);
        }
        for (ModelRendererTurbo part : this.rightFrontWheelModel) {
            part.field_78808_h = -renderedWheelAngle;
            part.render(scale, this.oldRotateOrder);
        }
        for (ModelRendererTurbo part : this.frontWheelModel) {
            part.field_78808_h = -renderedWheelAngle;
            part.render(scale, this.oldRotateOrder);
        }
        for (ModelRendererTurbo part : this.backWheelModel) {
            part.field_78808_h = -renderedWheelAngle;
            part.render(scale, this.oldRotateOrder);
        }
        for (ModelRendererTurbo part : this.leftTrackWheelModels) {
            part.field_78808_h = -renderedLeftTrackAngle;
            part.render(scale, this.oldRotateOrder);
        }
        for (ModelRendererTurbo part : this.rightTrackWheelModels) {
            part.field_78808_h = -renderedRightTrackAngle;
            part.render(scale, this.oldRotateOrder);
        }
        GL11.glPushMatrix();
        if (type.turretOrigin != null) {
            GL11.glTranslatef((float)type.turretOrigin.x, (float)type.turretOrigin.y, (float)type.turretOrigin.z);
            GL11.glRotatef((float)(-turretYaw), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glTranslatef((float)(-type.turretOrigin.x), (float)(-type.turretOrigin.y), (float)(-type.turretOrigin.z));
        }
        GL11.glPushMatrix();
        GL11.glScalef((float)this.turretScale.x, (float)this.turretScale.y, (float)this.turretScale.z);
        GL11.glTranslatef((float)this.turretTrans.x, (float)this.turretTrans.y, (float)this.turretTrans.z);
        this.renderCachedTurret(scale);
        this.renderPart(this.turretDoorCloseModel);
        this.renderPart(this.turretSkirtModel);
        float barrelPitchRadians = -(turretPitch * (float)Math.PI / 180.0f);
        for (ModelRendererTurbo part : this.barrelModel) {
            part.field_78808_h = barrelPitchRadians;
            part.render(scale, this.oldRotateOrder);
        }
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.barrelAttach.x, (float)this.barrelAttach.y, (float)(-this.barrelAttach.z));
        GL11.glRotatef((float)(-turretPitch), (float)0.0f, (float)0.0f, (float)1.0f);
        this.renderPart(this.animBarrelModel);
        GL11.glPopMatrix();
        GL11.glPopMatrix();
    }

    public void renderWreck(EntityDriveableWreck wreck, VehicleType type, float scale) {
        this.renderWreck(wreck, type, scale, false);
    }

    public void renderWreck(EntityDriveableWreck wreck, VehicleType type, float scale, boolean preservePartAngles) {
        this.prepareVehicleTextureBinding();
        this.renderCachedBody(scale);
        this.renderStaticParts(this.bodyDoorCloseModel, scale);
        this.renderWreckStaticParts(this.steeringWheelModel, scale, preservePartAngles);
        if (wreck.isPartIntact(EnumDriveablePart.backLeftWheel)) {
            this.renderWreckStaticParts(this.leftBackWheelModel, scale, preservePartAngles);
        }
        if (wreck.isPartIntact(EnumDriveablePart.backRightWheel)) {
            this.renderWreckStaticParts(this.rightBackWheelModel, scale, preservePartAngles);
        }
        if (wreck.isPartIntact(EnumDriveablePart.frontLeftWheel)) {
            this.renderWreckStaticParts(this.leftFrontWheelModel, scale, preservePartAngles);
        }
        if (wreck.isPartIntact(EnumDriveablePart.frontRightWheel)) {
            this.renderWreckStaticParts(this.rightFrontWheelModel, scale, preservePartAngles);
        }
        if (wreck.isPartIntact(EnumDriveablePart.frontWheel)) {
            this.renderWreckStaticParts(this.frontWheelModel, scale, preservePartAngles);
        }
        if (wreck.isPartIntact(EnumDriveablePart.backWheel)) {
            this.renderWreckStaticParts(this.backWheelModel, scale, preservePartAngles);
        }
        boolean leftTrackIntact = wreck.isPartIntact(EnumDriveablePart.leftTrack);
        boolean rightTrackIntact = wreck.isPartIntact(EnumDriveablePart.rightTrack);
        if (leftTrackIntact && rightTrackIntact) {
            this.renderCachedTracks(scale);
        }
        if (leftTrackIntact) {
            if (!rightTrackIntact) {
                this.renderStaticParts(this.leftTrackModel, scale);
            }
            this.renderWreckStaticParts(this.leftTrackWheelModels, scale, preservePartAngles);
            this.renderCachedFixedTrackFrame(true, 0, scale);
        }
        if (rightTrackIntact) {
            if (!leftTrackIntact) {
                this.renderStaticParts(this.rightTrackModel, scale);
            }
            this.renderWreckStaticParts(this.rightTrackWheelModels, scale, preservePartAngles);
            this.renderCachedFixedTrackFrame(false, 0, scale);
        }
        if (wreck.wreckRendersFancyTracks && (leftTrackIntact || rightTrackIntact)) {
            if (leftTrackIntact) {
                this.renderWreckFancyTrackSide(type, false);
            }
            if (rightTrackIntact) {
                this.renderWreckFancyTrackSide(type, true);
            }
        }
        if (wreck.isPartIntact(EnumDriveablePart.trailer)) {
            this.renderStaticParts(this.trailerModel, scale);
        }
        if (wreck.isPartIntact(EnumDriveablePart.rightSkirt)) {
            this.renderStaticParts(this.rightSkirtModel, scale);
        }
        if (wreck.isPartIntact(EnumDriveablePart.leftSkirt)) {
            this.renderStaticParts(this.leftSkirtModel, scale);
        }
        if (wreck.isPartIntact(EnumDriveablePart.harvester)) {
            this.renderStaticParts(this.drillHeadModel, scale);
        }
        if (type.turretOrigin != null && wreck.isPartIntact(EnumDriveablePart.turret)) {
            GL11.glPushMatrix();
            GL11.glTranslatef((float)type.turretOrigin.x, (float)type.turretOrigin.y, (float)type.turretOrigin.z);
            GL11.glRotatef((float)(-wreck.turretYaw), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glTranslatef((float)(-type.turretOrigin.x), (float)(-type.turretOrigin.y), (float)(-type.turretOrigin.z));
            GL11.glScalef((float)this.turretScale.x, (float)this.turretScale.y, (float)this.turretScale.z);
            GL11.glTranslatef((float)this.turretTrans.x, (float)this.turretTrans.y, (float)this.turretTrans.z);
            this.renderCachedTurret(scale);
            this.renderStaticParts(this.turretDoorCloseModel, scale);
            if (wreck.isPartIntact(EnumDriveablePart.turretSkirt)) {
                this.renderStaticParts(this.turretSkirtModel, scale);
            }
            for (ModelRendererTurbo barrelPart : this.barrelModel) {
                barrelPart.field_78808_h = -(wreck.turretPitch * (float)Math.PI / 180.0f);
                barrelPart.render(scale, this.oldRotateOrder);
            }
            GL11.glPushMatrix();
            GL11.glTranslatef((float)this.barrelAttach.x, (float)this.barrelAttach.y, (float)(-this.barrelAttach.z));
            GL11.glRotatef((float)(-wreck.turretPitch), (float)0.0f, (float)0.0f, (float)1.0f);
            this.renderStaticParts(this.barrelSpecModel, scale);
            this.renderStaticParts(this.animBarrelModel, scale);
            GL11.glPopMatrix();
            GL11.glPopMatrix();
        }
    }

    private void renderRVIStaticDirect(DriveableType type, float scale) {
        this.renderStaticBase(type);
        this.renderCachedTracks(scale);
        this.renderStaticParts(this.trailerModel, scale);
        this.renderStaticParts(this.rightSkirtModel, scale);
        this.renderStaticParts(this.leftSkirtModel, scale);
        this.renderStaticParts(this.drillHeadModel, scale);
        for (ModelRendererTurbo[] model : this.ammoModel) {
            this.renderStaticParts(model, scale);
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

    @Override
    public void renderTurretMk2(DriveableType type) {
        this.prepareVehicleTextureBinding();
        super.render(type);
        GL11.glPushMatrix();
        GL11.glScalef((float)(100.0f * this.turretScale.x), (float)(100.0f * this.turretScale.y), (float)(100.0f * this.turretScale.z));
        GL11.glTranslatef((float)this.turretTrans.x, (float)this.turretTrans.y, (float)this.turretTrans.z);
        this.renderCachedTurret(0.0625f);
        this.renderPart(this.turretDoorCloseModel);
        this.renderPart(this.turretSkirtModel);
        GL11.glPopMatrix();
    }

    @Override
    public void renderBarrelOnly(DriveableType type, float pitch) {
        this.prepareVehicleTextureBinding();
        super.render(type);
        GL11.glPushMatrix();
        GL11.glScalef((float)(100.0f * this.turretScale.x), (float)(100.0f * this.turretScale.y), (float)(100.0f * this.turretScale.z));
        GL11.glTranslatef((float)this.turretTrans.x, (float)this.turretTrans.y, (float)this.turretTrans.z);
        for (ModelRendererTurbo part : this.barrelModel) {
            part.field_78808_h = -(pitch * (float)Math.PI / 180.0f);
            part.render(0.0625f, this.oldRotateOrder);
        }
        GL11.glPopMatrix();
    }

    @Override
    public void renderHullOnly(DriveableType type) {
        this.prepareVehicleTextureBinding();
        super.render(type);
        GL11.glPushMatrix();
        GL11.glScalef((float)(0.001f * this.turretScale.x), (float)(0.001f * this.turretScale.y), (float)(0.001f * this.turretScale.z));
        GL11.glTranslatef((float)this.turretTrans.x, (float)this.turretTrans.y, (float)this.turretTrans.z);
        this.renderCachedTurret(0.0625f);
        this.renderPart(this.turretDoorCloseModel);
        this.renderPart(this.turretSkirtModel);
        this.renderPart(this.barrelModel);
        GL11.glPopMatrix();
    }

    @Override
    public void renderTurretLoss(DriveableType type) {
        this.prepareVehicleTextureBinding();
        super.render(type);
        GL11.glPushMatrix();
        GL11.glScalef((float)(100.0f * this.turretScale.x), (float)(100.0f * this.turretScale.y), (float)(100.0f * this.turretScale.z));
        GL11.glTranslatef((float)this.turretTrans.x, (float)this.turretTrans.y, (float)this.turretTrans.z);
        this.renderCachedTurret(0.0625f);
        this.renderPart(this.barrelModel);
        GL11.glPopMatrix();
    }

    public void renderTrackInGUI(DriveableType type) {
        int i;
        this.prepareVehicleTextureBinding();
        AnimTankTrack rightTrack = new AnimTankTrack(type.rightTrackPoints, type.trackLinkLength);
        AnimTankTrack leftTrack = new AnimTankTrack(type.leftTrackPoints, type.trackLinkLength);
        AnimTrackLink[] trackLinksLeft = new AnimTrackLink[]{};
        AnimTrackLink[] trackLinksRight = new AnimTrackLink[]{};
        int numLinks = Math.round(rightTrack.getTrackLength() / type.trackLinkLength);
        trackLinksLeft = new AnimTrackLink[numLinks];
        trackLinksRight = new AnimTrackLink[numLinks];
        for (i = 0; i < numLinks; ++i) {
            float progress = 0.01f + type.trackLinkLength * (float)i;
            int trackPart = leftTrack.getTrackPart(progress);
            trackLinksLeft[i] = new AnimTrackLink(progress);
            trackLinksRight[i] = new AnimTrackLink(progress);
            trackLinksLeft[i].position = leftTrack.getPositionOnTrack(progress);
            trackLinksRight[i].position = rightTrack.getPositionOnTrack(progress);
            trackLinksLeft[i].rot = new RotatedAxes(0.0f, 0.0f, this.rotateTowards(leftTrack.points.get(trackPart == 0 ? leftTrack.points.size() - 1 : trackPart - 1), trackLinksLeft[i].position));
            trackLinksRight[i].rot = new RotatedAxes(0.0f, 0.0f, this.rotateTowards(rightTrack.points.get(trackPart == 0 ? rightTrack.points.size() - 1 : trackPart - 1), trackLinksRight[i].position));
            trackLinksLeft[i].zRot = this.rotateTowards(leftTrack.points.get(trackPart == 0 ? leftTrack.points.size() - 1 : trackPart - 1), trackLinksLeft[i].position);
            trackLinksRight[i].zRot = this.rotateTowards(rightTrack.points.get(trackPart == 0 ? rightTrack.points.size() - 1 : trackPart - 1), trackLinksRight[i].position);
        }
        for (i = 0; i < trackLinksLeft.length; ++i) {
            float rotZ;
            AnimTrackLink link = trackLinksLeft[i];
            GL11.glPushMatrix();
            GL11.glTranslatef((float)(link.position.x / 16.0f), (float)(link.position.y / 16.0f), (float)(link.position.z / 16.0f));
            for (rotZ = link.zRot; rotZ > 180.0f; rotZ -= 360.0f) {
            }
            while (rotZ <= -180.0f) {
                rotZ += 360.0f;
            }
            GL11.glRotatef((float)(rotZ * 57.29578f), (float)0.0f, (float)0.0f, (float)1.0f);
            this.renderPart(this.fancyTrackModel);
            GL11.glPopMatrix();
        }
        for (i = 0; i < trackLinksRight.length; ++i) {
            float rotZ;
            AnimTrackLink link = trackLinksRight[i];
            for (rotZ = link.zRot; rotZ > 180.0f; rotZ -= 360.0f) {
            }
            while (rotZ <= -180.0f) {
                rotZ += 360.0f;
            }
            GL11.glPushMatrix();
            GL11.glTranslatef((float)(link.position.x / 16.0f), (float)(link.position.y / 16.0f), (float)(link.position.z / 16.0f));
            GL11.glRotatef((float)(rotZ * 57.29578f), (float)0.0f, (float)0.0f, (float)1.0f);
            this.renderPart(this.fancyTrackModel);
            GL11.glPopMatrix();
        }
    }

    public float rotateTowards(Vector3f point, Vector3f original) {
        float angle = (float)Math.atan2(point.y - original.y, point.x - original.x);
        return angle;
    }

    /*
     * WARNING - void declaration
     */
    public void render(float f5, EntityVehicle vehicle, float f) {
        int n;
        this.prepareVehicleTextureBinding();
        boolean rotateWheels = vehicle.getVehicleType().rotateWheels;
        this.animFrameLeft = vehicle.animFrameLeft;
        this.animFrameRight = vehicle.animFrameRight;
        if (vehicle.isPartIntact(EnumDriveablePart.core)) {
            this.renderCachedBody(f5);
            for (ModelRendererTurbo aBodyDoorOpenModel : this.bodyDoorOpenModel) {
                if (!vehicle.varDoor) continue;
                aBodyDoorOpenModel.render(f5, this.oldRotateOrder);
            }
            for (ModelRendererTurbo aBodyDoorCloseModel : this.bodyDoorCloseModel) {
                if (vehicle.varDoor) continue;
                aBodyDoorCloseModel.render(f5, this.oldRotateOrder);
            }
            for (ModelRendererTurbo aSteeringWheelModel : this.steeringWheelModel) {
                aSteeringWheelModel.field_78795_f = !vehicle.hugeBoat ? vehicle.wheelsYaw * (float)Math.PI / 180.0f * 3.0f : -vehicle.wheelsYaw * (float)Math.PI / 180.0f * 3.0f;
                aSteeringWheelModel.render(f5, this.oldRotateOrder);
            }
        }
        if (vehicle.isPartIntact(EnumDriveablePart.backLeftWheel)) {
            for (ModelRendererTurbo aLeftBackWheelModel : this.leftBackWheelModel) {
                aLeftBackWheelModel.field_78808_h = rotateWheels ? -vehicle.wheelsAngle : 0.0f;
                aLeftBackWheelModel.render(f5, this.oldRotateOrder);
            }
        }
        if (vehicle.isPartIntact(EnumDriveablePart.backRightWheel)) {
            for (ModelRendererTurbo aRightBackWheelModel : this.rightBackWheelModel) {
                aRightBackWheelModel.field_78808_h = rotateWheels ? -vehicle.wheelsAngle : 0.0f;
                aRightBackWheelModel.render(f5, this.oldRotateOrder);
            }
        }
        if (vehicle.isPartIntact(EnumDriveablePart.frontLeftWheel)) {
            for (ModelRendererTurbo aLeftFrontWheelModel : this.leftFrontWheelModel) {
                aLeftFrontWheelModel.field_78808_h = rotateWheels ? -vehicle.wheelsAngle : 0.0f;
                aLeftFrontWheelModel.field_78796_g = -vehicle.wheelsYaw * (float)Math.PI / 180.0f * 3.0f;
                aLeftFrontWheelModel.render(f5, this.oldRotateOrder);
            }
        }
        if (vehicle.isPartIntact(EnumDriveablePart.frontRightWheel)) {
            for (ModelRendererTurbo aRightFrontWheelModel : this.rightFrontWheelModel) {
                aRightFrontWheelModel.field_78808_h = rotateWheels ? -vehicle.wheelsAngle : 0.0f;
                aRightFrontWheelModel.field_78796_g = -vehicle.wheelsYaw * (float)Math.PI / 180.0f * 3.0f;
                aRightFrontWheelModel.render(f5, this.oldRotateOrder);
            }
        }
        if (vehicle.isPartIntact(EnumDriveablePart.frontWheel)) {
            for (ModelRendererTurbo aFrontWheelModel : this.frontWheelModel) {
                aFrontWheelModel.field_78808_h = rotateWheels ? -vehicle.wheelsAngle : 0.0f;
                aFrontWheelModel.field_78796_g = -vehicle.wheelsYaw * (float)Math.PI / 180.0f * 3.0f;
                aFrontWheelModel.render(f5, this.oldRotateOrder);
            }
        }
        if (vehicle.isPartIntact(EnumDriveablePart.backWheel)) {
            for (ModelRendererTurbo aBackWheelModel : this.backWheelModel) {
                aBackWheelModel.field_78808_h = rotateWheels ? -vehicle.wheelsAngle : 0.0f;
                aBackWheelModel.render(f5, this.oldRotateOrder);
            }
        }
        boolean leftTrackIntact = vehicle.isPartIntact(EnumDriveablePart.leftTrack);
        boolean rightTrackIntact = vehicle.isPartIntact(EnumDriveablePart.rightTrack);
        if (leftTrackIntact && rightTrackIntact) {
            this.renderCachedTracks(f5);
        }
        if (leftTrackIntact) {
            if (!rightTrackIntact) {
                this.renderStaticParts(this.leftTrackModel, f5);
            }
            ModelRendererTurbo[] modelRendererTurboArray = this.leftTrackWheelModels;
            int n2 = modelRendererTurboArray.length;
            for (n = 0; n < n2; ++n) {
                ModelRendererTurbo leftTrackWheelModel = modelRendererTurboArray[n];
                leftTrackWheelModel.field_78808_h = rotateWheels ? -vehicle.wheelsAngleLeft : 0.0f;
                leftTrackWheelModel.render(f5, this.oldRotateOrder);
            }
            this.renderCachedFixedTrackFrame(true, vehicle.animFrameLeft, f5);
            this.renderCachedAnimatedTrackFrame(true, this.animFrameLeft, f5);
        }
        if (rightTrackIntact) {
            if (!leftTrackIntact) {
                this.renderStaticParts(this.rightTrackModel, f5);
            }
            ModelRendererTurbo[] modelRendererTurboArray = this.rightTrackWheelModels;
            int n3 = modelRendererTurboArray.length;
            for (n = 0; n < n3; ++n) {
                ModelRendererTurbo rightTrackWheelModel = modelRendererTurboArray[n];
                rightTrackWheelModel.field_78808_h = rotateWheels ? -vehicle.wheelsAngleRight : 0.0f;
                rightTrackWheelModel.render(f5, this.oldRotateOrder);
            }
            this.renderCachedFixedTrackFrame(false, vehicle.animFrameRight, f5);
            this.renderCachedAnimatedTrackFrame(false, this.animFrameRight, f5);
        }
        if (vehicle.isPartIntact(EnumDriveablePart.trailer)) {
            ModelRendererTurbo[] modelRendererTurboArray = this.trailerModel;
            int n4 = modelRendererTurboArray.length;
            for (n = 0; n < n4; ++n) {
                ModelRendererTurbo aTrailerModel = modelRendererTurboArray[n];
                aTrailerModel.render(f5, this.oldRotateOrder);
            }
        }
        if (vehicle.isPartIntact(EnumDriveablePart.rightSkirt)) {
            ModelRendererTurbo[] modelRendererTurboArray = this.rightSkirtModel;
            int n5 = modelRendererTurboArray.length;
            for (n = 0; n < n5; ++n) {
                ModelRendererTurbo aRightSkirtModel = modelRendererTurboArray[n];
                aRightSkirtModel.render(f5, this.oldRotateOrder);
            }
        }
        if (vehicle.isPartIntact(EnumDriveablePart.leftSkirt)) {
            ModelRendererTurbo[] modelRendererTurboArray = this.leftSkirtModel;
            int n6 = modelRendererTurboArray.length;
            for (n = 0; n < n6; ++n) {
                ModelRendererTurbo aLeftSkirtModel = modelRendererTurboArray[n];
                aLeftSkirtModel.render(f5, this.oldRotateOrder);
            }
        }
        for (EntitySeat seat : vehicle.seats) {
            float origZ;
            float origY;
            ModelRendererTurbo gunModelPart;
            int n2;
            if (seat == null || seat.seatInfo == null || seat.seatInfo.gunName == null || this.gunModels.get(seat.seatInfo.gunName) == null || !vehicle.isPartIntact(seat.seatInfo.part) || vehicle.rotateWithTurret(seat.seatInfo)) continue;
            float yaw = seat.prevLooking.getYaw() + (seat.looking.getYaw() - seat.prevLooking.getYaw()) * f;
            float pitch = seat.prevLooking.getPitch() + (seat.looking.getPitch() - seat.prevLooking.getPitch()) * f;
            ModelRendererTurbo[][] gunModel = (ModelRendererTurbo[][])this.gunModels.get(seat.seatInfo.gunName);
            float extraForwardOffset = seat.seatInfo.barrelOffset;
            float basePlacementX = 0.0f;
            float basePlacementY = 0.0f;
            float basePlacementZ = 0.0f;
            boolean foundBasePoints = false;
            for (ModelRendererTurbo[] modelRendererTurboArray : gunModel) {
                if (modelRendererTurboArray == null || modelRendererTurboArray.length <= 0 || modelRendererTurboArray[0] == null) continue;
                basePlacementX = modelRendererTurboArray[0].field_78800_c * f5;
                basePlacementY = modelRendererTurboArray[0].field_78797_d * f5;
                basePlacementZ = modelRendererTurboArray[0].field_78798_e * f5;
                foundBasePoints = true;
                break;
            }
            if (gunModel.length > 0 && gunModel[0] != null) {
                for (ModelRendererTurbo[] modelRendererTurboArray : gunModel[0]) {
                    if (modelRendererTurboArray == null) continue;
                    GL11.glPushMatrix();
                    GL11.glScalef((float)vehicle.getVehicleType().vehicleGunModelScale, (float)vehicle.getVehicleType().vehicleGunModelScale, (float)vehicle.getVehicleType().vehicleGunModelScale);
                    modelRendererTurboArray.field_78796_g = -yaw * (float)Math.PI / 180.0f;
                    modelRendererTurboArray.func_78785_a(f5);
                    GL11.glPopMatrix();
                }
            }
            GL11.glPushMatrix();
            GL11.glScalef((float)vehicle.getVehicleType().vehicleGunModelScale, (float)vehicle.getVehicleType().vehicleGunModelScale, (float)vehicle.getVehicleType().vehicleGunModelScale);
            GL11.glTranslatef((float)basePlacementX, (float)basePlacementY, (float)basePlacementZ);
            GL11.glRotatef((float)(-yaw), (float)0.0f, (float)1.0f, (float)0.0f);
            float localHingeX = extraForwardOffset * f5;
            GL11.glTranslatef((float)localHingeX, (float)0.0f, (float)0.0f);
            GL11.glRotatef((float)(-pitch), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glTranslatef((float)(-localHingeX), (float)0.0f, (float)0.0f);
            GL11.glTranslatef((float)(-basePlacementX), (float)(-basePlacementY), (float)(-basePlacementZ));
            if (gunModel.length > 1 && gunModel[1] != null) {
                void var22_42;
                ModelRendererTurbo[] modelRendererTurboArray = gunModel[1];
                n2 = modelRendererTurboArray.length;
                boolean bl = false;
                while (var22_42 < n2) {
                    gunModelPart = modelRendererTurboArray[var22_42];
                    if (gunModelPart != null) {
                        origY = gunModelPart.field_78796_g;
                        origZ = gunModelPart.field_78808_h;
                        gunModelPart.field_78796_g = 0.0f;
                        gunModelPart.field_78808_h = 0.0f;
                        gunModelPart.func_78785_a(f5);
                        gunModelPart.field_78796_g = origY;
                        gunModelPart.field_78808_h = origZ;
                    }
                    ++var22_42;
                }
            }
            if (gunModel.length > 2 && gunModel[2] != null) {
                void var22_44;
                ModelRendererTurbo[] modelRendererTurboArray = gunModel[2];
                n2 = modelRendererTurboArray.length;
                boolean bl = false;
                while (var22_44 < n2) {
                    gunModelPart = modelRendererTurboArray[var22_44];
                    if (gunModelPart != null) {
                        origY = gunModelPart.field_78796_g;
                        origZ = gunModelPart.field_78808_h;
                        gunModelPart.field_78796_g = 0.0f;
                        gunModelPart.field_78808_h = 0.0f;
                        gunModelPart.func_78785_a(f5);
                        gunModelPart.field_78796_g = origY;
                        gunModelPart.field_78808_h = origZ;
                    }
                    ++var22_44;
                }
            }
            GL11.glPopMatrix();
        }
    }

    public void renderDoor(EntityVehicle vehicle, float f5) {
        if (vehicle.isPartIntact(EnumDriveablePart.core)) {
            for (ModelRendererTurbo aDoorAnimModel : this.doorAnimModel) {
                aDoorAnimModel.func_78785_a(f5);
            }
        }
    }

    public void renderDoor2(EntityVehicle vehicle, float f5) {
        if (vehicle.isPartIntact(EnumDriveablePart.core)) {
            for (ModelRendererTurbo aDoor2AnimModel : this.door2AnimModel) {
                aDoor2AnimModel.func_78785_a(f5);
            }
        }
    }

    public void renderTurret(float f, float f1, float f2, float f3, float f4, float f5, EntityVehicle vehicle, float dt) {
        float dDoorAngle;
        float dRailAngle;
        float dArmAngle;
        this.prepareVehicleTextureBinding();
        VehicleType type = vehicle.getVehicleType();
        GL11.glPushMatrix();
        GL11.glScalef((float)this.turretScale.x, (float)this.turretScale.y, (float)this.turretScale.z);
        GL11.glTranslatef((float)this.turretTrans.x, (float)this.turretTrans.y, (float)this.turretTrans.z);
        if (this.fancyTurret && this.turretName != null) {
            IModelCustom model;
            if (this.fancyTurretCustomModel == null || !this.turretName.equals(this.fancyTurretCustomModelName)) {
                ResourceLocation turretobj = new ResourceLocation("flansmod", "models/" + this.turretName);
                this.fancyTurretCustomModel = AdvancedModelLoader.loadModel((ResourceLocation)turretobj);
                this.fancyTurretCustomModelName = this.turretName;
            }
            if ((model = this.fancyTurretCustomModel) != null) {
                GL11.glPushMatrix();
                model.renderAll();
                GL11.glPopMatrix();
            }
        }
        float yaw = vehicle.seats[0].looking.getYaw();
        float pitch = vehicle.seats[0].looking.getPitch();
        float dPitch = vehicle.seats[0].looking.getPitch() - vehicle.seats[0].prevLooking.getPitch();
        float aPitch = vehicle.seats[0].prevLooking.getPitch() + dPitch * dt;
        if (Minecraft.func_71410_x().field_71474_y.field_74320_O != 0 || vehicle.seats[0].field_70153_n != Minecraft.func_71410_x().field_71439_g || vehicle.alwaysShowTurret) {
            this.renderCachedTurret(f5);
        }
        for (ModelRendererTurbo aBarrelModel : this.barrelModel) {
            aBarrelModel.field_78808_h = -(aPitch * (float)Math.PI / 180.0f);
            aBarrelModel.render(f5, this.oldRotateOrder);
        }
        for (ModelRendererTurbo aTurretDoorOpenModel : this.turretDoorOpenModel) {
            if (!vehicle.varDoor) continue;
            aTurretDoorOpenModel.render(f5, this.oldRotateOrder);
        }
        for (ModelRendererTurbo aTurretDoorCloseModel : this.turretDoorCloseModel) {
            if (vehicle.varDoor) continue;
            aTurretDoorCloseModel.render(f5, this.oldRotateOrder);
        }
        if (vehicle.isPartIntact(EnumDriveablePart.turretSkirt)) {
            for (ModelRendererTurbo aTurretSkirtModel : this.turretSkirtModel) {
                aTurretSkirtModel.render(f5, this.oldRotateOrder);
            }
        }
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.barrelAttach.x, (float)this.barrelAttach.y, (float)(-this.barrelAttach.z));
        GL11.glRotatef((float)(-aPitch), (float)0.0f, (float)0.0f, (float)1.0f);
        for (ModelRendererTurbo aBarrelModel : this.barrelSpecModel) {
            aBarrelModel.render(f5, this.oldRotateOrder);
        }
        GL11.glPopMatrix();
        for (int i = 0; i < this.ammoModel.length; ++i) {
            if (i < type.numMissileSlots && vehicle.getDriveableData().missiles[i] == null) continue;
            for (int j = 0; j < this.ammoModel[i].length; ++j) {
                this.ammoModel[i][j].field_78808_h = -pitch * (float)Math.PI / 180.0f;
                this.ammoModel[i][j].render(f5, this.oldRotateOrder);
            }
        }
        float armAngle = vehicle.drakonArmAngle;
        for (dArmAngle = vehicle.drakonArmAngle - vehicle.prevDrakonArmAngle; dArmAngle > 180.0f; dArmAngle -= 360.0f) {
        }
        while (dArmAngle <= -180.0f) {
            dArmAngle += 360.0f;
        }
        float drakonArmAngle = vehicle.prevDrakonArmAngle + dArmAngle * dt;
        float railAngle = vehicle.drakonRailAngle;
        for (dRailAngle = vehicle.drakonRailAngle - vehicle.prevDrakonRailAngle; dRailAngle > 180.0f; dRailAngle -= 360.0f) {
        }
        while (dRailAngle <= -180.0f) {
            dRailAngle += 360.0f;
        }
        float drakonRailAngle = vehicle.prevDrakonRailAngle + dRailAngle * dt;
        float doorAngle = vehicle.drakonDoorAngle;
        for (dDoorAngle = vehicle.drakonDoorAngle - vehicle.prevDrakonDoorAngle; dDoorAngle > 180.0f; dDoorAngle -= 360.0f) {
        }
        while (dDoorAngle <= -180.0f) {
            dDoorAngle += 360.0f;
        }
        float drakonDoorAngle = vehicle.prevDrakonDoorAngle + dDoorAngle * dt;
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.drakonArmAttach.x, (float)this.drakonArmAttach.y, (float)this.drakonArmAttach.z);
        GL11.glRotatef((float)drakonArmAngle, (float)0.0f, (float)0.0f, (float)1.0f);
        for (ModelRendererTurbo aArmModel : this.drakonArmModel) {
            aArmModel.render(f5, this.oldRotateOrder);
        }
        GL11.glTranslatef((float)(this.drakonRailAttach.x - this.drakonArmAttach.x), (float)(this.drakonRailAttach.y - this.drakonArmAttach.y), (float)(this.drakonRailAttach.z - this.drakonArmAttach.z));
        GL11.glRotatef((float)drakonRailAngle, (float)0.0f, (float)0.0f, (float)1.0f);
        for (ModelRendererTurbo aRailModel : this.drakonRailModel) {
            aRailModel.render(f5, this.oldRotateOrder);
        }
        if (vehicle.canFireIT1) {
            for (ModelRendererTurbo aMissileModel : this.drakonModel) {
                aMissileModel.render(f5, this.oldRotateOrder);
            }
        }
        if (vehicle.reloadingDrakon && !vehicle.canFireIT1) {
            for (ModelRendererTurbo aMissileModel : this.drakonReloadModel) {
                aMissileModel.render(f5, this.oldRotateOrder);
            }
        }
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.drakonDoorAttach.x, (float)this.drakonDoorAttach.y, (float)this.drakonDoorAttach.z);
        GL11.glRotatef((float)drakonDoorAngle, (float)1.0f, (float)0.0f, (float)0.0f);
        for (ModelRendererTurbo aDoorModel : this.drakonDoorModel) {
            aDoorModel.render(f5, this.oldRotateOrder);
        }
        GL11.glPopMatrix();
        for (EntitySeat seat : vehicle.seats) {
            if (seat == null || seat.seatInfo == null || seat.seatInfo.gunName == null || this.gunModels.get(seat.seatInfo.gunName) == null || !vehicle.isPartIntact(seat.seatInfo.part) || !vehicle.rotateWithTurret(seat.seatInfo)) continue;
            EntitySeat driverSeat = vehicle.seats[0];
            float driverYaw = driverSeat.prevLooking.getYaw() + (driverSeat.looking.getYaw() - driverSeat.prevLooking.getYaw()) * dt;
            float yaw2 = seat.prevLooking.getYaw() + (seat.looking.getYaw() - seat.prevLooking.getYaw()) * dt;
            float pitch2 = seat.prevLooking.getPitch() + (seat.looking.getPitch() - seat.prevLooking.getPitch()) * dt;
            float effectiveYaw = yaw2 - driverYaw;
            ModelRendererTurbo[][] gunModel = (ModelRendererTurbo[][])this.gunModels.get(seat.seatInfo.gunName);
            for (ModelRendererTurbo gunModelPart : gunModel[0]) {
                gunModelPart.field_78796_g = -effectiveYaw * (float)Math.PI / 180.0f;
                gunModelPart.render(f5, this.oldRotateOrder);
            }
            for (ModelRendererTurbo gunModelPart : gunModel[1]) {
                gunModelPart.field_78796_g = -effectiveYaw * (float)Math.PI / 180.0f;
                gunModelPart.field_78808_h = -pitch2 * (float)Math.PI / 180.0f;
                gunModelPart.render(f5, this.oldRotateOrder);
            }
            for (ModelRendererTurbo gunModelPart : gunModel[2]) {
                gunModelPart.field_78796_g = -effectiveYaw * (float)Math.PI / 180.0f;
                gunModelPart.field_78808_h = -pitch2 * (float)Math.PI / 180.0f;
                gunModelPart.render(f5, this.oldRotateOrder);
            }
        }
        GL11.glPopMatrix();
    }

    public void renderAnimBarrel(float f, float f1, float f2, float f3, float f4, float f5, EntityVehicle vehicle, float dt) {
        if (vehicle.isPartIntact(EnumDriveablePart.turret)) {
            for (ModelRendererTurbo aAnimBarrelModel : this.animBarrelModel) {
                aAnimBarrelModel.render(f5, this.oldRotateOrder);
            }
        }
    }

    public void renderDrillBit(EntityVehicle vehicle, float f) {
        if (vehicle.isPartIntact(EnumDriveablePart.harvester)) {
            for (ModelRendererTurbo adrillHeadModel : this.drillHeadModel) {
                adrillHeadModel.render(0.0625f, this.oldRotateOrder);
            }
        }
    }

    public boolean isFancyTrackIntact(EntityVehicle vehicle, boolean rightLink) {
        return vehicle.isPartIntact(this.resolveFancyTrackPart(vehicle, rightLink));
    }

    private EnumDriveablePart resolveFancyTrackPart(EntityVehicle vehicle, boolean rightLink) {
        VehicleType type = vehicle.getVehicleType();
        if (this.fancyTrackMappingType != type) {
            this.fancyTrackMappingType = type;
            this.leftLinkTrackPart = this.closestTrackPart(vehicle, type.leftTrackPoints, EnumDriveablePart.leftTrack);
            this.rightLinkTrackPart = this.closestTrackPart(vehicle, type.rightTrackPoints, EnumDriveablePart.rightTrack);
        }
        return rightLink ? this.rightLinkTrackPart : this.leftLinkTrackPart;
    }

    private EnumDriveablePart closestTrackPart(EntityVehicle vehicle, List<Vector3f> linkPoints, EnumDriveablePart fallback) {
        if (linkPoints == null || linkPoints.isEmpty()) {
            return fallback;
        }
        DriveablePart leftPart = vehicle.getDriveableData().parts.get((Object)EnumDriveablePart.leftTrack);
        DriveablePart rightPart = vehicle.getDriveableData().parts.get((Object)EnumDriveablePart.rightTrack);
        if (leftPart == null || leftPart.box == null || rightPart == null || rightPart.box == null) {
            return fallback;
        }
        float linkZ = 0.0f;
        for (Vector3f point : linkPoints) {
            linkZ += point.z;
        }
        float leftZ = (leftPart.box.z + leftPart.box.d / 2.0f) * 16.0f;
        float rightZ = (rightPart.box.z + rightPart.box.d / 2.0f) * 16.0f;
        return Math.abs((linkZ /= (float)linkPoints.size()) - leftZ) <= Math.abs(linkZ - rightZ) ? EnumDriveablePart.leftTrack : EnumDriveablePart.rightTrack;
    }

    public void renderFancyTracks(EntityVehicle vehicle, float f, boolean isRight, int linkIndex) {
        if (!this.isFancyTrackIntact(vehicle, isRight)) {
            return;
        }
        this.renderFancyTrackLink(isRight, linkIndex, true);
    }

    private void renderFancyTrackLink(boolean isRight, int linkIndex, boolean allowConfiguredFlip) {
        boolean flipped;
        ModelRendererTurbo[] modelToRender = this.fancyTrackModel;
        if (this.alternateFancyTrackModels && this.fancyTrackModel2 != null && this.fancyTrackModel2.length > 0 && (linkIndex & 1) == 1) {
            modelToRender = this.fancyTrackModel2;
        }
        boolean bl = flipped = allowConfiguredFlip && this.flipLeftFancyTrack && isRight;
        if (flipped) {
            GL11.glPushMatrix();
            GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        }
        this.renderCachedFancyTrackModel(modelToRender == this.fancyTrackModel2 && this.alternateFancyTrackModels, 0.0625f);
        if (flipped) {
            GL11.glPopMatrix();
        }
    }

    private void renderWreckFancyTrackSide(VehicleType type, boolean isRight) {
        int displayList;
        if (type == null) {
            return;
        }
        if (this.wreckFancyTrackType != type) {
            if (this.wreckLeftFancyTrackDisplayList > 0) {
                GL11.glDeleteLists((int)this.wreckLeftFancyTrackDisplayList, (int)1);
            }
            if (this.wreckRightFancyTrackDisplayList > 0) {
                GL11.glDeleteLists((int)this.wreckRightFancyTrackDisplayList, (int)1);
            }
            this.wreckLeftFancyTrackDisplayList = -1;
            this.wreckRightFancyTrackDisplayList = -1;
            this.wreckFancyTrackType = type;
        }
        int n = displayList = isRight ? this.wreckRightFancyTrackDisplayList : this.wreckLeftFancyTrackDisplayList;
        if (displayList <= 0) {
            displayList = this.compileWreckFancyTrackSide(type, isRight);
            if (isRight) {
                this.wreckRightFancyTrackDisplayList = displayList;
            } else {
                this.wreckLeftFancyTrackDisplayList = displayList;
            }
        }
        if (displayList > 0) {
            GL11.glCallList((int)displayList);
        }
    }

    private int compileWreckFancyTrackSide(VehicleType type, boolean isRight) {
        int displayList;
        if (type.trackLinkLength <= 0.0f) {
            return -1;
        }
        AnimTankTrack track = new AnimTankTrack(isRight ? type.rightTrackPoints : type.leftTrackPoints, type.trackLinkLength);
        if (track.points == null || track.points.size() < 2) {
            return -1;
        }
        int numLinks = Math.round(track.getTrackLength() / type.trackLinkLength);
        if (numLinks <= 0) {
            return -1;
        }
        this.ensureFancyTrackModelDisplayList(false, 0.0625f);
        if (this.alternateFancyTrackModels && this.fancyTrackModel2 != null && this.fancyTrackModel2.length > 0) {
            this.ensureFancyTrackModelDisplayList(true, 0.0625f);
        }
        if ((displayList = GL11.glGenLists((int)1)) <= 0) {
            return -1;
        }
        GL11.glNewList((int)displayList, (int)4864);
        for (int i = 0; i < numLinks; ++i) {
            float progress = 0.01f + type.trackLinkLength * (float)i;
            Vector3f position = track.getPositionOnTrack(progress);
            int trackPart = track.getTrackPart(progress);
            Vector3f previousPoint = track.points.get(trackPart == 0 ? track.points.size() - 1 : trackPart - 1);
            float zRot = this.rotateTowards(previousPoint, position);
            GL11.glPushMatrix();
            GL11.glTranslatef((float)(position.x / 16.0f), (float)(position.y / 16.0f), (float)(position.z / 16.0f));
            GL11.glRotatef((float)(zRot * 57.29578f), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)180.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            this.renderFancyTrackLink(isRight, i, false);
            GL11.glPopMatrix();
        }
        GL11.glEndList();
        return displayList;
    }

    private void renderWreckStaticParts(ModelRendererTurbo[] parts, float scale, boolean preservePartAngles) {
        if (preservePartAngles) {
            this.renderStaticParts(parts, scale);
        } else {
            this.renderStaticPartsResetAngles(parts, scale);
        }
    }

    private void renderStaticPartsResetAngles(ModelRendererTurbo[] parts, float scale) {
        for (ModelRendererTurbo part : parts) {
            part.field_78795_f = 0.0f;
            part.field_78796_g = 0.0f;
            part.field_78808_h = 0.0f;
            part.render(scale, this.oldRotateOrder);
        }
    }

    private void renderCachedTurret(float scale) {
        if (!this.isTurretCompiled) {
            this.turretDisplayList = this.compileStaticDisplayList(this.turretModel, scale);
            this.isTurretCompiled = this.turretDisplayList > 0;
        }
        this.renderCachedPartsWithDynamicFallback(this.turretModel, this.turretDisplayList, scale, this.oldRotateOrder);
    }

    private void renderCachedFixedTrackFrame(boolean left, int frame, float scale) {
        ModelRendererTurbo[] parts;
        if (frame < 0 || frame > 3) {
            return;
        }
        if (this.leftFixedTrackDisplayLists == null) {
            this.leftFixedTrackDisplayLists = new int[]{-1, -1, -1, -1};
        }
        if (this.rightFixedTrackDisplayLists == null) {
            this.rightFixedTrackDisplayLists = new int[]{-1, -1, -1, -1};
        }
        int[] lists = left ? this.leftFixedTrackDisplayLists : this.rightFixedTrackDisplayLists;
        switch (frame) {
            case 0: {
                parts = left ? this.leftAnimTrackModel1 : this.rightAnimTrackModel1;
                break;
            }
            case 1: {
                parts = left ? this.leftAnimTrackModel2 : this.rightAnimTrackModel2;
                break;
            }
            case 2: {
                parts = left ? this.leftAnimTrackModel3 : this.rightAnimTrackModel3;
                break;
            }
            default: {
                parts = left ? this.leftAnimTrackModel4 : this.rightAnimTrackModel4;
            }
        }
        this.renderCachedParts(parts, scale, lists, frame);
    }

    private void renderCachedAnimatedTrackFrame(boolean left, float frame, float scale) {
        int[] lists;
        int frameIndex = (int)frame;
        if (frame < 0.0f || (float)frameIndex != frame) {
            return;
        }
        if (this.leftAnimatedTrackDisplayLists == null || this.leftAnimatedTrackDisplayLists.length != this.leftAnimTrackModel.length) {
            this.deleteDisplayLists(this.leftAnimatedTrackDisplayLists);
            this.leftAnimatedTrackDisplayLists = new int[this.leftAnimTrackModel.length];
            this.fillWithMinusOne(this.leftAnimatedTrackDisplayLists);
        }
        if (this.rightAnimatedTrackDisplayLists == null || this.rightAnimatedTrackDisplayLists.length != this.rightAnimTrackModel.length) {
            this.deleteDisplayLists(this.rightAnimatedTrackDisplayLists);
            this.rightAnimatedTrackDisplayLists = new int[this.rightAnimTrackModel.length];
            this.fillWithMinusOne(this.rightAnimatedTrackDisplayLists);
        }
        ModelRendererTurbo[][] frames = left ? this.leftAnimTrackModel : this.rightAnimTrackModel;
        int[] nArray = lists = left ? this.leftAnimatedTrackDisplayLists : this.rightAnimatedTrackDisplayLists;
        if (frameIndex >= frames.length) {
            return;
        }
        this.renderCachedParts(frames[frameIndex], scale, lists, frameIndex);
    }

    private void renderCachedParts(ModelRendererTurbo[] parts, float scale, int[] lists, int index) {
        if (parts == null || index < 0 || index >= lists.length) {
            return;
        }
        if (lists[index] <= 0) {
            lists[index] = this.compileStaticDisplayList(parts, scale);
        }
        this.renderCachedPartsWithDynamicFallback(parts, lists[index], scale, this.oldRotateOrder);
    }

    private void renderCachedFancyTrackModel(boolean alternate, float scale) {
        int displayList;
        ModelRendererTurbo[] parts;
        ModelRendererTurbo[] modelRendererTurboArray = parts = alternate ? this.fancyTrackModel2 : this.fancyTrackModel;
        if (parts == null || parts.length == 0) {
            return;
        }
        int n = displayList = alternate ? this.fancyTrackDisplayList2 : this.fancyTrackDisplayList;
        if (displayList <= 0) {
            displayList = this.compileStaticDisplayList(parts, scale);
            if (alternate) {
                this.fancyTrackDisplayList2 = displayList;
            } else {
                this.fancyTrackDisplayList = displayList;
            }
        }
        this.renderCachedPartsWithDynamicFallback(parts, displayList, scale, this.oldRotateOrder);
    }

    public void renderFancyTracksBatched(EntityVehicle vehicle, boolean isRight) {
        int displayList;
        AnimTrackLink[] links;
        if (!this.isFancyTrackIntact(vehicle, isRight)) {
            return;
        }
        AnimTrackLink[] animTrackLinkArray = links = isRight ? vehicle.trackLinksRight : vehicle.trackLinksLeft;
        if (links == null || links.length == 0) {
            return;
        }
        this.cleanupFancyTrackBatchCache(vehicle);
        FancyTrackBatch batch = this.fancyTrackBatchCache.get(vehicle);
        if (batch == null) {
            batch = new FancyTrackBatch();
            this.fancyTrackBatchCache.put(vehicle, batch);
        }
        int generation = ClientPerformanceGovernor.getFancyTrackBatchGeneration();
        if (batch.generation != generation) {
            this.deleteFancyTrackBatch(batch);
            batch.generation = generation;
        }
        int n = displayList = isRight ? batch.rightDisplayList : batch.leftDisplayList;
        if (displayList <= 0) {
            displayList = this.compileFancyTrackBatch(vehicle, isRight);
            if (isRight) {
                batch.rightDisplayList = displayList;
            } else {
                batch.leftDisplayList = displayList;
            }
        }
        if (displayList > 0) {
            GL11.glCallList((int)displayList);
        }
    }

    private int compileFancyTrackBatch(EntityVehicle vehicle, boolean isRight) {
        int displayList;
        AnimTrackLink[] links;
        AnimTrackLink[] animTrackLinkArray = links = isRight ? vehicle.trackLinksRight : vehicle.trackLinksLeft;
        if (links == null || links.length == 0) {
            return -1;
        }
        this.ensureFancyTrackModelDisplayList(false, 0.0625f);
        if (this.alternateFancyTrackModels && this.fancyTrackModel2 != null && this.fancyTrackModel2.length > 0) {
            this.ensureFancyTrackModelDisplayList(true, 0.0625f);
        }
        if ((displayList = GL11.glGenLists((int)1)) <= 0) {
            return -1;
        }
        GL11.glNewList((int)displayList, (int)4864);
        for (int i = 0; i < links.length; ++i) {
            AnimTrackLink link = links[i];
            if (link == null) continue;
            GL11.glPushMatrix();
            GL11.glTranslatef((float)(link.position.x / 16.0f), (float)(link.position.y / 16.0f), (float)(link.position.z / 16.0f));
            GL11.glRotatef((float)(this.normalizeDegrees(link.zRot) * 57.29578f), (float)0.0f, (float)0.0f, (float)1.0f);
            this.renderFancyTracks(vehicle, 0.0f, isRight, i);
            GL11.glPopMatrix();
        }
        GL11.glEndList();
        return displayList;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void ensureFancyTrackModelDisplayList(boolean alternate, float scale) {
        int displayList;
        ModelRendererTurbo[] parts;
        ModelRendererTurbo[] modelRendererTurboArray = parts = alternate ? this.fancyTrackModel2 : this.fancyTrackModel;
        if (parts == null || parts.length == 0) {
            return;
        }
        int n = displayList = alternate ? this.fancyTrackDisplayList2 : this.fancyTrackDisplayList;
        if (displayList > 0) {
            return;
        }
        GL11.glPushAttrib((int)16640);
        GL11.glColorMask((boolean)false, (boolean)false, (boolean)false, (boolean)false);
        GL11.glDepthMask((boolean)false);
        try {
            displayList = this.compileStaticDisplayList(parts, scale);
        }
        finally {
            GL11.glPopAttrib();
        }
        if (alternate) {
            this.fancyTrackDisplayList2 = displayList;
        } else {
            this.fancyTrackDisplayList = displayList;
        }
    }

    private float normalizeDegrees(float angle) {
        float degrees = angle * 57.29578f;
        if ((degrees %= 360.0f) > 180.0f) {
            return degrees - 360.0f;
        }
        if (degrees <= -180.0f) {
            return degrees + 360.0f;
        }
        return degrees;
    }

    private void deleteFancyTrackBatch(FancyTrackBatch batch) {
        if (batch == null) {
            return;
        }
        if (batch.leftDisplayList > 0) {
            GL11.glDeleteLists((int)batch.leftDisplayList, (int)1);
        }
        if (batch.rightDisplayList > 0) {
            GL11.glDeleteLists((int)batch.rightDisplayList, (int)1);
        }
        batch.leftDisplayList = -1;
        batch.rightDisplayList = -1;
    }

    private void cleanupFancyTrackBatchCache(EntityVehicle currentVehicle) {
        Iterator<Map.Entry<EntityVehicle, FancyTrackBatch>> iterator = this.fancyTrackBatchCache.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<EntityVehicle, FancyTrackBatch> entry = iterator.next();
            EntityVehicle cachedVehicle = entry.getKey();
            if (cachedVehicle != null && !cachedVehicle.field_70128_L && cachedVehicle.field_70170_p == currentVehicle.field_70170_p) continue;
            this.deleteFancyTrackBatch(entry.getValue());
            iterator.remove();
        }
    }

    private void fillWithMinusOne(int[] lists) {
        for (int i = 0; i < lists.length; ++i) {
            lists[i] = -1;
        }
    }

    private void deleteDisplayLists(int[] lists) {
        if (lists == null) {
            return;
        }
        for (int list : lists) {
            if (list <= 0) continue;
            GL11.glDeleteLists((int)list, (int)1);
        }
    }

    private void renderCachedTracks(float scale) {
        if (!this.isTrackCompiled) {
            if (this.combinedStaticTrackModel == null) {
                int leftLength = this.leftTrackModel == null ? 0 : this.leftTrackModel.length;
                int rightLength = this.rightTrackModel == null ? 0 : this.rightTrackModel.length;
                this.combinedStaticTrackModel = new ModelRendererTurbo[leftLength + rightLength];
                if (leftLength > 0) {
                    System.arraycopy(this.leftTrackModel, 0, this.combinedStaticTrackModel, 0, leftLength);
                }
                if (rightLength > 0) {
                    System.arraycopy(this.rightTrackModel, 0, this.combinedStaticTrackModel, leftLength, rightLength);
                }
            }
            this.trackDisplayList = this.compileStaticDisplayList(this.combinedStaticTrackModel, scale);
            boolean bl = this.isTrackCompiled = this.trackDisplayList > 0;
            if (!this.isTrackCompiled) {
                return;
            }
        }
        this.renderCachedPartsWithDynamicFallback(this.combinedStaticTrackModel, this.trackDisplayList, scale, this.oldRotateOrder);
    }

    @Override
    public void clearModelCache() {
        super.clearModelCache();
        for (FancyTrackBatch batch : this.fancyTrackBatchCache.values()) {
            this.deleteFancyTrackBatch(batch);
        }
        this.fancyTrackBatchCache.clear();
        if (this.turretDisplayList > 0) {
            GL11.glDeleteLists((int)this.turretDisplayList, (int)1);
        }
        if (this.trackDisplayList > 0) {
            GL11.glDeleteLists((int)this.trackDisplayList, (int)1);
        }
        if (this.rviStaticDisplayList > 0) {
            GL11.glDeleteLists((int)this.rviStaticDisplayList, (int)1);
        }
        if (this.fancyTrackDisplayList > 0) {
            GL11.glDeleteLists((int)this.fancyTrackDisplayList, (int)1);
        }
        if (this.fancyTrackDisplayList2 > 0) {
            GL11.glDeleteLists((int)this.fancyTrackDisplayList2, (int)1);
        }
        if (this.wreckLeftFancyTrackDisplayList > 0) {
            GL11.glDeleteLists((int)this.wreckLeftFancyTrackDisplayList, (int)1);
        }
        if (this.wreckRightFancyTrackDisplayList > 0) {
            GL11.glDeleteLists((int)this.wreckRightFancyTrackDisplayList, (int)1);
        }
        this.deleteDisplayLists(this.leftFixedTrackDisplayLists);
        this.deleteDisplayLists(this.rightFixedTrackDisplayLists);
        this.deleteDisplayLists(this.leftAnimatedTrackDisplayLists);
        this.deleteDisplayLists(this.rightAnimatedTrackDisplayLists);
        this.turretDisplayList = -1;
        this.trackDisplayList = -1;
        this.combinedStaticTrackModel = null;
        this.rviStaticDisplayList = -1;
        this.isTurretCompiled = false;
        this.isTrackCompiled = false;
        this.isRVIStaticCompiled = false;
        this.fancyTrackDisplayList = -1;
        this.fancyTrackDisplayList2 = -1;
        this.wreckFancyTrackType = null;
        this.wreckLeftFancyTrackDisplayList = -1;
        this.wreckRightFancyTrackDisplayList = -1;
        this.leftFixedTrackDisplayLists = null;
        this.rightFixedTrackDisplayLists = null;
        this.leftAnimatedTrackDisplayLists = null;
        this.rightAnimatedTrackDisplayLists = null;
        this.vehicleTextureBindingPrepared = false;
        this.fancyTurretCustomModel = null;
        this.fancyTurretCustomModelName = null;
    }

    @Override
    public void flipAll() {
        super.flipAll();
        this.flip(this.bodyDoorOpenModel);
        this.flip(this.bodyDoorCloseModel);
        this.flip(this.turretModel);
        this.flip(this.turretDoorOpenModel);
        this.flip(this.turretDoorCloseModel);
        this.flip(this.turretSkirtModel);
        this.flip(this.barrelModel);
        this.flip(this.barrelSpecModel);
        this.flip(this.animBarrelModel);
        this.flip(this.leftFrontWheelModel);
        this.flip(this.rightFrontWheelModel);
        this.flip(this.leftBackWheelModel);
        this.flip(this.rightBackWheelModel);
        this.flip(this.rightTrackModel);
        this.flip(this.leftTrackModel);
        this.flip(this.rightTrackWheelModels);
        this.flip(this.leftTrackWheelModels);
        this.flip(this.trailerModel);
        this.flip(this.rightSkirtModel);
        this.flip(this.leftSkirtModel);
        this.flip(this.steeringWheelModel);
        this.flip(this.frontWheelModel);
        this.flip(this.backWheelModel);
        this.flip(this.drillHeadModel);
        this.flip(this.rightAnimTrackModel1);
        this.flip(this.leftAnimTrackModel1);
        this.flip(this.rightAnimTrackModel2);
        this.flip(this.leftAnimTrackModel2);
        this.flip(this.rightAnimTrackModel3);
        this.flip(this.leftAnimTrackModel3);
        this.flip(this.rightAnimTrackModel4);
        this.flip(this.leftAnimTrackModel4);
        this.flip(this.drakonArmModel);
        this.flip(this.drakonRailModel);
        this.flip(this.drakonDoorModel);
        this.flip(this.drakonModel);
        this.flip(this.drakonReloadModel);
        for (ModelRendererTurbo[] latm : this.leftAnimTrackModel) {
            this.flip(latm);
        }
        for (ModelRendererTurbo[] ratm : this.rightAnimTrackModel) {
            this.flip(ratm);
        }
        this.flip(this.doorAnimModel);
        this.flip(this.door2AnimModel);
        this.flip(this.fancyTrackModel);
        this.flip(this.fancyTrackModel2);
    }

    @Override
    public void translateAll(float x, float y, float z) {
        super.translateAll(x, y, z);
        this.translate(this.bodyDoorOpenModel, x, y, z);
        this.translate(this.bodyDoorCloseModel, x, y, z);
        this.translate(this.turretModel, x, y, z);
        this.translate(this.turretDoorOpenModel, x, y, z);
        this.translate(this.turretDoorCloseModel, x, y, z);
        this.translate(this.turretSkirtModel, x, y, z);
        this.translate(this.barrelModel, x, y, z);
        this.translate(this.barrelSpecModel, x, y, z);
        this.translate(this.animBarrelModel, x, y, z);
        this.translate(this.leftFrontWheelModel, x, y, z);
        this.translate(this.rightFrontWheelModel, x, y, z);
        this.translate(this.leftBackWheelModel, x, y, z);
        this.translate(this.rightBackWheelModel, x, y, z);
        this.translate(this.rightTrackModel, x, y, z);
        this.translate(this.leftTrackModel, x, y, z);
        this.translate(this.rightTrackWheelModels, x, y, z);
        this.translate(this.leftTrackWheelModels, x, y, z);
        this.translate(this.trailerModel, x, y, z);
        this.translate(this.rightSkirtModel, x, y, z);
        this.translate(this.leftSkirtModel, x, y, z);
        this.translate(this.steeringWheelModel, x, y, z);
        this.translate(this.frontWheelModel, x, y, z);
        this.translate(this.backWheelModel, x, y, z);
        this.translate(this.drillHeadModel, x, y, z);
        this.translate(this.rightAnimTrackModel1, x, y, z);
        this.translate(this.leftAnimTrackModel1, x, y, z);
        this.translate(this.rightAnimTrackModel2, x, y, z);
        this.translate(this.leftAnimTrackModel2, x, y, z);
        this.translate(this.rightAnimTrackModel3, x, y, z);
        this.translate(this.leftAnimTrackModel3, x, y, z);
        this.translate(this.rightAnimTrackModel4, x, y, z);
        this.translate(this.leftAnimTrackModel4, x, y, z);
        for (ModelRendererTurbo[] latm : this.leftAnimTrackModel) {
            this.translate(latm, x, y, z);
        }
        for (ModelRendererTurbo[] ratm : this.rightAnimTrackModel) {
            this.translate(ratm, x, y, z);
        }
        this.translate(this.doorAnimModel, x, y, z);
        this.translate(this.door2AnimModel, x, y, z);
        this.translate(this.drakonArmModel, x, y, z);
        this.translate(this.drakonRailModel, x, y, z);
        this.translate(this.drakonDoorModel, x, y, z);
        this.translate(this.drakonReloadModel, x, y, z);
        this.translate(this.drakonModel, x, y, z);
        this.translate(this.fancyTrackModel, x, y, z);
        this.translate(this.fancyTrackModel2, x, y, z);
    }

    private static class FancyTrackBatch {
        private int leftDisplayList = -1;
        private int rightDisplayList = -1;
        private int generation = -1;

        private FancyTrackBatch() {
        }
    }
}

