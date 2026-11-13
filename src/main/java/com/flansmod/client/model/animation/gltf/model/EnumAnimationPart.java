/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.client.model.animation.gltf.model;

public enum EnumAnimationPart {
    GUN("gun"),
    AMMO("ammo"),
    EXTRA_AMMO("extra_ammo"),
    PARTIAL_AMMO("partial_ammo"),
    REVOLVER_BARREL("revolver_barrel"),
    ATTACHMENT_SCOPE("attachment_scope"),
    ATTACHMENT_GRIP("attachment_grip"),
    ATTACHMENT_AMMO("attachment_ammo"),
    BREAK_ACTION("break_action"),
    HAMMER("hammer"),
    SLIDE("slide"),
    PUMP("pump"),
    BOLT("bolt"),
    LEFT_ARM("left_arm"),
    RIGHT_ARM("right_arm");

    public final String shortname;

    private EnumAnimationPart(String shortname) {
        this.shortname = shortname;
    }
}

