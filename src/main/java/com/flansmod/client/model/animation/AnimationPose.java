/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.client.model.animation;

import com.flansmod.client.model.animation.PoseComponent;
import java.util.ArrayList;

public class AnimationPose {
    ArrayList<PoseComponent> parts = new ArrayList();

    public PoseComponent getComponentWithName(String name) {
        PoseComponent part = new PoseComponent("nope", null, null, 0, 0, false);
        for (PoseComponent p : this.parts) {
            if (!p.name.equals(name)) continue;
            part = p;
        }
        return part;
    }
}

