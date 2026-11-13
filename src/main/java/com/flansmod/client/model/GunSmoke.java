/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.client.model;

import com.flansmod.client.model.ModelMuzzleSmoke;
import com.flansmod.common.vector.Vector3f;

public class GunSmoke {
    public ModelMuzzleSmoke smokeModel = null;
    public String smokeTexture;
    public float smokeScale;
    public float smokeScaleToChange;
    public float smokeVanishConst = 0.0f;
    public float rotZ = 0.0f;
    public float rotY = 0.0f;
    public float rotX = 0.0f;
    public Vector3f pos = new Vector3f();
    public Vector3f lastPos = new Vector3f();
    public float spawnYaw = 0.0f;
    public float spawnPitch = 0.0f;
    public Vector3f velocity = new Vector3f();
    public boolean hasVelocity = false;
    public float alpha = 1.0f;

    public void set(ModelMuzzleSmoke model, String texture, float scale, float scaleToChange, Vector3f spawnPos, float rx, float ry, float rz, float vanishConst) {
        this.alpha = 1.0f;
        this.smokeModel = model;
        this.smokeTexture = texture;
        this.smokeScale = scale;
        this.smokeScaleToChange = scaleToChange;
        this.pos.set(spawnPos);
        this.lastPos.set(spawnPos);
        this.rotX = rx;
        this.rotY = ry;
        this.rotZ = rz;
        this.smokeVanishConst = vanishConst;
    }

    public void set(ModelMuzzleSmoke model, String texture, float scale, float scaleToChange, Vector3f spawnPos, Vector3f velocity, float rx, float ry, float rz, float vanishConst, float yaw, float pitch) {
        this.alpha = 1.0f;
        this.smokeModel = model;
        this.smokeTexture = texture;
        this.smokeScale = scale;
        this.smokeScaleToChange = scaleToChange;
        this.pos.set(spawnPos);
        this.lastPos.set(spawnPos);
        this.velocity.set(velocity);
        this.hasVelocity = true;
        this.rotX = rx;
        this.rotY = ry;
        this.rotZ = rz;
        this.smokeVanishConst = vanishConst;
        this.spawnYaw = yaw;
        this.spawnPitch = pitch;
    }

    public void update(float xOffset, float yOffset, float zOffset) {
        if (this.smokeModel == null) {
            return;
        }
        this.alpha *= this.smokeVanishConst;
        this.lastPos.set(this.pos);
        this.pos.translate(xOffset, yOffset, zOffset);
        if (this.hasVelocity) {
            this.pos.translate(this.velocity.x, this.velocity.y, this.velocity.z);
            this.velocity.y += 2.0E-4f;
            this.velocity.x *= 0.96f;
            this.velocity.y *= 0.96f;
            this.velocity.z *= 0.96f;
        }
        if (this.alpha < 0.02f) {
            this.smokeModel = null;
            this.hasVelocity = false;
        }
    }

    public float getScale() {
        return this.smokeScale + this.smokeScaleToChange * (1.0f - this.alpha);
    }
}

