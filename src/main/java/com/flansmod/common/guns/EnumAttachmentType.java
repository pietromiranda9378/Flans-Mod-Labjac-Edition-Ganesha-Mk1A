/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.guns;

public enum EnumAttachmentType {
    barrel,
    sights,
    stock,
    grip,
    gadget,
    slide,
    pump,
    accessory,
    generic;


    public static EnumAttachmentType get(String s) {
        for (EnumAttachmentType type : EnumAttachmentType.values()) {
            if (!type.toString().equals(s)) continue;
            return type;
        }
        return generic;
    }
}

