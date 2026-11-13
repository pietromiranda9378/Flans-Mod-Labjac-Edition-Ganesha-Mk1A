/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.MathHelper
 */
package com.flansmod.client.model;

import com.flansmod.client.model.ModelCasing;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;
import net.minecraft.util.MathHelper;

public class GunCase {
    public boolean alive = false;
    public ModelCasing casingModel;
    public String casingTexture;
    public ModelRendererTurbo[] enBlocModel = null;
    public boolean isEnBloc = false;
    public Vector3f pos = new Vector3f();
    public Vector3f lastPos = new Vector3f();
    public Vector3f velocity = new Vector3f();
    public Vector3f rot = new Vector3f();
    public Vector3f angularVelocity = new Vector3f();
    public float scale = 1.0f;
    public int time = 0;
    public int life = 80;
    public float gravity;
    public float drag;
    public float spawnYaw;
    public float spawnPitch;

    public void set(ModelCasing model, String texture, Vector3f spawn, Vector3f velocity, Vector3f angularVelocity, float scale, int life, float yaw, float pitch, float gravity, float drag) {
        this.alive = true;
        this.casingModel = model;
        this.casingTexture = texture;
        this.pos.set(spawn);
        this.lastPos.set(spawn);
        this.velocity.set(velocity);
        this.angularVelocity.set(angularVelocity);
        this.rot.set(0.0f, 0.0f, 0.0f);
        this.scale = scale;
        this.life = life;
        this.time = 0;
        this.gravity = gravity;
        this.drag = drag;
        this.spawnYaw = yaw;
        this.spawnPitch = pitch;
        this.isEnBloc = false;
        this.enBlocModel = null;
    }

    public void update(float xOffset, float yOffset, float zOffset) {
        if (!this.alive) {
            return;
        }
        this.lastPos.set(this.pos);
        this.pos.translate(xOffset, yOffset, zOffset);
        this.pos.translate(this.velocity.x, this.velocity.y, this.velocity.z);
        float yawRad = (float)Math.toRadians(this.spawnYaw);
        float pitchRad = (float)Math.toRadians(this.spawnPitch);
        float sinYaw = MathHelper.func_76126_a((float)yawRad);
        float cosYaw = MathHelper.func_76134_b((float)yawRad);
        float sinPitch = MathHelper.func_76126_a((float)pitchRad);
        float cosPitch = MathHelper.func_76134_b((float)pitchRad);
        float dx = 0.0f;
        float dy = -this.gravity;
        float dz = 0.0f;
        float yawLocalX = dx * cosYaw + dz * sinYaw;
        float yawLocalZ = dz * cosYaw - dx * sinYaw;
        float pitchLocalForward = yawLocalZ * cosPitch - dy * sinPitch;
        float pitchLocalY = dy * cosPitch + yawLocalZ * sinPitch;
        this.velocity.x += pitchLocalForward;
        this.velocity.y += pitchLocalY;
        this.velocity.z += -yawLocalX;
        this.velocity.x *= this.drag;
        this.velocity.y *= this.drag;
        this.velocity.z *= this.drag;
        this.rot.x += this.angularVelocity.x;
        this.rot.y += this.angularVelocity.y;
        this.rot.z += this.angularVelocity.z;
        if (++this.time > this.life) {
            this.alive = false;
            this.casingModel = null;
            this.casingTexture = null;
        }
    }

    public void setEnBloc(ModelRendererTurbo[] model, String texture, Vector3f spawn, Vector3f velocity, Vector3f angularVelocity, float scale, int life, float yaw, float pitch, float gravity, float drag) {
        this.set(null, texture, spawn, velocity, angularVelocity, scale, life, yaw, pitch, gravity, drag);
        this.enBlocModel = model;
        this.isEnBloc = true;
    }
}

