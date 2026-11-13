/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block$SoundType
 */
package com.hfr.blocks;

import net.minecraft.block.Block;

public class ModSoundType
extends Block.SoundType {
    public ModSoundType(String name, float volume, float pitch) {
        super(name, volume, pitch);
    }

    public String func_150495_a() {
        return "hfr:" + super.func_150495_a();
    }

    public String func_150498_e() {
        return "hfr:" + super.func_150498_e();
    }
}

