/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.Entity
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 */
package com.hfr.entity;

import com.hfr.main.MainRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class EntityNukeCloudSmall
extends Entity {
    public int maxAge = 1000;
    public int age;

    public EntityNukeCloudSmall(World p_i1582_1_) {
        super(p_i1582_1_);
        this.func_70105_a(1.0f, 80.0f);
        this.field_70158_ak = true;
        this.field_70178_ae = true;
        this.age = 0;
    }

    @SideOnly(value=Side.CLIENT)
    public int func_70070_b(float p_70070_1_) {
        return 0xF000F0;
    }

    public float func_70013_c(float p_70013_1_) {
        return 1.0f;
    }

    public EntityNukeCloudSmall(World p_i1582_1_, int maxAge, float scale) {
        super(p_i1582_1_);
        this.func_70105_a(20.0f, 40.0f);
        this.field_70178_ae = true;
        this.maxAge = maxAge;
        this.field_70180_af.func_75692_b(18, (Object)Float.valueOf(scale));
    }

    public void func_70071_h_() {
        ++this.age;
        this.field_70170_p.field_73016_r = 2;
        if (this.age >= this.maxAge) {
            this.age = 0;
            this.func_70106_y();
        }
        this.field_70180_af.func_75692_b(16, (Object)((short)this.maxAge));
        this.field_70180_af.func_75692_b(17, (Object)((short)this.age));
    }

    protected void func_70088_a() {
        this.field_70180_af.func_75682_a(16, (Object)((short)this.maxAge));
        this.field_70180_af.func_75682_a(17, (Object)((short)this.age));
        this.field_70180_af.func_75682_a(18, (Object)Float.valueOf(1.0f));
    }

    protected void func_70037_a(NBTTagCompound p_70037_1_) {
        this.maxAge = p_70037_1_.func_74765_d("maxAge");
        this.age = p_70037_1_.func_74765_d("age");
        this.field_70180_af.func_75692_b(18, (Object)Float.valueOf(p_70037_1_.func_74760_g("scale")));
    }

    protected void func_70014_b(NBTTagCompound p_70014_1_) {
        p_70014_1_.func_74777_a("maxAge", (short)this.maxAge);
        p_70014_1_.func_74777_a("age", (short)this.age);
        p_70014_1_.func_74776_a("scale", this.field_70180_af.func_111145_d(18));
    }

    public static EntityNukeCloudSmall statFac(World world, double x, double y, double z) {
        EntityNukeCloudSmall cloud = new EntityNukeCloudSmall(world, MainRegistry.mushLife, (float)MainRegistry.mushScale * 0.005f);
        cloud.field_70165_t = x;
        cloud.field_70163_u = y;
        cloud.field_70161_v = z;
        return cloud;
    }

    public EntityNukeCloudSmall scaleMulti(float mult) {
        float scale = this.field_70180_af.func_111145_d(18);
        this.field_70180_af.func_75692_b(18, (Object)Float.valueOf(scale *= mult));
        return this;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean func_70112_a(double distance) {
        return distance < 25000.0;
    }
}

