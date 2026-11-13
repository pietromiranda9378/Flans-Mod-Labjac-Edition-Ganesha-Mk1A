/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound$AttenuationType
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ResourceLocation
 */
package com.hfr.sound;

import com.hfr.blocks.ModBlocks;
import com.hfr.items.ItemCassette;
import com.hfr.sound.SoundLoopMachine;
import com.hfr.tileentity.machine.TileEntityMachineSiren;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;

public class SoundLoopSiren
extends SoundLoopMachine {
    public static List<SoundLoopSiren> list = new ArrayList<SoundLoopSiren>();
    public float intendedVolume;
    public ItemCassette.SoundType type;

    public SoundLoopSiren(ResourceLocation path, TileEntity te, ItemCassette.SoundType type) {
        super(path, te);
        list.add(this);
        this.intendedVolume = 10.0f;
        this.field_147666_i = ISound.AttenuationType.NONE;
        this.type = type;
    }

    @Override
    public void func_73660_a() {
        super.func_73660_a();
        EntityClientPlayerMP player = Minecraft.func_71410_x().field_71439_g;
        float f = 0.0f;
        if (player != null) {
            f = (float)Math.sqrt(Math.pow((double)this.field_147660_d - player.field_70165_t, 2.0) + Math.pow((double)this.field_147661_e - player.field_70163_u, 2.0) + Math.pow((double)this.field_147658_f - player.field_70161_v, 2.0));
            this.field_147662_b = this.func(f, this.intendedVolume);
        } else {
            this.field_147662_b = this.intendedVolume;
        }
        if (this.te instanceof TileEntityMachineSiren && !this.te.func_145837_r() && this.te.func_145831_w().func_147439_a(this.te.field_145851_c, this.te.field_145848_d, this.te.field_145849_e) == ModBlocks.machine_siren && this.te.func_145831_w().func_72864_z(this.te.field_145851_c, this.te.field_145848_d, this.te.field_145849_e)) {
            this.setRepeat(this.type.name().equals(ItemCassette.SoundType.LOOP.name()));
        } else {
            this.donePlaying = true;
            this.field_147662_b = 0.0f;
            list.remove((Object)this);
        }
    }

    public TileEntity getTE() {
        return this.te;
    }

    public void endSound() {
        this.donePlaying = true;
        list.remove((Object)this);
    }

    public String getPath() {
        return this.field_147664_a.func_110624_b() + ":" + this.field_147664_a.func_110623_a();
    }

    public void setRepeat(boolean b) {
        this.field_147659_g = b;
    }

    public void setRepeatDelay(int i) {
        this.field_147665_h = i;
    }

    public float func(float f, float v) {
        return f / v * -2.0f + 2.0f;
    }
}

