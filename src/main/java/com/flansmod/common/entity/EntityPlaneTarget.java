/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.ByteBufUtils
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 */
package com.flansmod.common.entity;

import com.flansmod.common.driveables.DriveableData;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.entity.EntityFlyByPlane;
import com.flansmod.common.entity.PlaneTargetType;
import cpw.mods.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class EntityPlaneTarget
extends EntityFlyByPlane {
    public static final byte MANEUVER_STRAIGHT = 0;
    public static final byte MANEUVER_CIRCLE = 1;
    public static final byte MANEUVER_FIGURE_EIGHT = 2;
    public static final byte MANEUVER_LOOP = 3;
    public static final byte MANEUVER_WEAVE = 4;
    private byte maneuver = 0;
    private float targetThrottle = 1.0f;
    private float controlStrength = 4.0f;
    private int maneuverPeriod = 240;
    private int maneuverTick;
    private String targetProfile = "";

    public EntityPlaneTarget(World world) {
        super(world);
        this.field_98038_p = true;
    }

    public EntityPlaneTarget(World world, double x, double y, double z, PlaneType type, DriveableData data) {
        super(world, x, y, z, type, data);
        this.field_98038_p = true;
    }

    public EntityPlaneTarget(World world, double x, double y, double z, float yaw, float pitch, float roll, PlaneType type, DriveableData data) {
        super(world, x, y, z, yaw, pitch, roll, type, data);
        this.field_98038_p = true;
    }

    public void configure(PlaneTargetType profile, String maneuverOverride) {
        if (profile == null) {
            return;
        }
        this.targetProfile = profile.shortName == null ? "" : profile.shortName;
        this.targetThrottle = EntityPlaneTarget.clamp(profile.throttle, 0.0f, 1.0f);
        this.controlStrength = EntityPlaneTarget.clamp(profile.controlStrength, 0.1f, 20.0f);
        this.maneuverPeriod = EntityPlaneTarget.clamp(profile.maneuverPeriod, 20, 2400);
        this.setManeuver(maneuverOverride == null ? profile.maneuver : maneuverOverride);
    }

    public void setManeuver(String name) {
        this.maneuver = EntityPlaneTarget.parseManeuver(name);
        this.maneuverTick = 0;
    }

    @Override
    protected float getFlyByThrottle() {
        return this.targetThrottle;
    }

    @Override
    public void func_70071_h_() {
        if (this.driveableData != null && this.getPlaneType() != null) {
            this.applyManeuverControls();
            this.varGear = false;
            this.varFlap = false;
        }
        super.func_70071_h_();
    }

    private void applyManeuverControls() {
        int period = Math.max(20, this.maneuverPeriod);
        float phase = (float)(Math.PI * 2 * (double)(this.maneuverTick % period) / (double)period);
        float yaw = 0.0f;
        float pitch = 0.0f;
        float roll = 0.0f;
        switch (this.maneuver) {
            case 1: {
                yaw = this.controlStrength;
                roll = this.controlStrength;
                break;
            }
            case 2: {
                float figureEightTurn = (float)Math.sin(phase);
                yaw = figureEightTurn * this.controlStrength;
                roll = figureEightTurn * this.controlStrength;
                break;
            }
            case 3: {
                pitch = (float)Math.sin(phase) * this.controlStrength;
                break;
            }
            case 4: {
                yaw = (float)Math.sin(phase) * this.controlStrength;
                break;
            }
        }
        this.flapsYaw = EntityPlaneTarget.clamp(yaw, -20.0f, 20.0f);
        this.flapsPitchLeft = EntityPlaneTarget.clamp(pitch - roll, -20.0f, 20.0f);
        this.flapsPitchRight = EntityPlaneTarget.clamp(pitch + roll, -20.0f, 20.0f);
        ++this.maneuverTick;
    }

    @Override
    public boolean func_70112_a(double distanceSquared) {
        return distanceSquared < 1.0E12;
    }

    @Override
    protected void func_70014_b(NBTTagCompound tag) {
        super.func_70014_b(tag);
        tag.func_74774_a("TargetManeuver", this.maneuver);
        tag.func_74776_a("TargetThrottle", this.targetThrottle);
        tag.func_74776_a("TargetControlStrength", this.controlStrength);
        tag.func_74768_a("TargetManeuverPeriod", this.maneuverPeriod);
        tag.func_74768_a("TargetManeuverTick", this.maneuverTick);
        tag.func_74778_a("TargetProfile", this.targetProfile);
    }

    @Override
    protected void func_70037_a(NBTTagCompound tag) {
        super.func_70037_a(tag);
        if (tag.func_74764_b("TargetManeuver")) {
            this.maneuver = EntityPlaneTarget.clampManeuver(tag.func_74771_c("TargetManeuver"));
        }
        if (tag.func_74764_b("TargetThrottle")) {
            this.targetThrottle = EntityPlaneTarget.clamp(tag.func_74760_g("TargetThrottle"), 0.0f, 1.0f);
        }
        if (tag.func_74764_b("TargetControlStrength")) {
            this.controlStrength = EntityPlaneTarget.clamp(tag.func_74760_g("TargetControlStrength"), 0.1f, 20.0f);
        }
        if (tag.func_74764_b("TargetManeuverPeriod")) {
            this.maneuverPeriod = EntityPlaneTarget.clamp(tag.func_74762_e("TargetManeuverPeriod"), 20, 2400);
        }
        if (tag.func_74764_b("TargetManeuverTick")) {
            this.maneuverTick = Math.max(0, tag.func_74762_e("TargetManeuverTick"));
        }
        if (tag.func_74764_b("TargetProfile")) {
            this.targetProfile = tag.func_74779_i("TargetProfile");
        }
    }

    @Override
    public void writeSpawnData(ByteBuf data) {
        super.writeSpawnData(data);
        data.writeByte((int)this.maneuver);
        data.writeFloat(this.targetThrottle);
        data.writeFloat(this.controlStrength);
        data.writeInt(this.maneuverPeriod);
        data.writeInt(this.maneuverTick);
        ByteBufUtils.writeUTF8String((ByteBuf)data, (String)(this.targetProfile == null ? "" : this.targetProfile));
    }

    @Override
    public void readSpawnData(ByteBuf data) {
        super.readSpawnData(data);
        this.maneuver = EntityPlaneTarget.clampManeuver(data.readByte());
        this.targetThrottle = EntityPlaneTarget.clamp(data.readFloat(), 0.0f, 1.0f);
        this.controlStrength = EntityPlaneTarget.clamp(data.readFloat(), 0.1f, 20.0f);
        this.maneuverPeriod = EntityPlaneTarget.clamp(data.readInt(), 20, 2400);
        this.maneuverTick = Math.max(0, data.readInt());
        this.targetProfile = ByteBufUtils.readUTF8String((ByteBuf)data);
    }

    public static boolean isManeuverName(String name) {
        if (name == null) {
            return false;
        }
        return name.equalsIgnoreCase("straight") || name.equalsIgnoreCase("circle") || name.equalsIgnoreCase("orbit") || name.equalsIgnoreCase("figure8") || name.equalsIgnoreCase("figure-eight") || name.equalsIgnoreCase("figureeight") || name.equalsIgnoreCase("loop") || name.equalsIgnoreCase("verticalloop") || name.equalsIgnoreCase("weave") || name.equalsIgnoreCase("snake");
    }

    public static byte parseManeuver(String name) {
        if (name == null) {
            return 0;
        }
        if (name.equalsIgnoreCase("circle") || name.equalsIgnoreCase("orbit")) {
            return 1;
        }
        if (name.equalsIgnoreCase("figure8") || name.equalsIgnoreCase("figure-eight") || name.equalsIgnoreCase("figureeight")) {
            return 2;
        }
        if (name.equalsIgnoreCase("loop") || name.equalsIgnoreCase("verticalloop")) {
            return 3;
        }
        if (name.equalsIgnoreCase("weave") || name.equalsIgnoreCase("snake")) {
            return 4;
        }
        return 0;
    }

    public static String maneuverName(byte value) {
        switch (EntityPlaneTarget.clampManeuver(value)) {
            case 1: {
                return "circle";
            }
            case 2: {
                return "figure8";
            }
            case 3: {
                return "loop";
            }
            case 4: {
                return "weave";
            }
        }
        return "straight";
    }

    private static byte clampManeuver(byte value) {
        return value < 0 || value > 4 ? (byte)0 : value;
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}

