/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.WorldProvider
 *  net.minecraft.world.biome.BiomeGenBase
 *  net.minecraft.world.biome.WorldChunkManagerHell
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.IChunkProvider
 *  net.minecraftforge.client.IRenderHandler
 */
package com.hfr.dim;

import com.hfr.dim.BiomeGenMoon;
import com.hfr.dim.ChunkProviderMoon;
import com.hfr.dim.SkyProviderMoon;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManagerHell;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraftforge.client.IRenderHandler;

public class WorldProviderMoon
extends WorldProvider {
    public void func_76572_b() {
        this.field_76578_c = new WorldChunkManagerHell((BiomeGenBase)new BiomeGenMoon(111), (float)this.field_76574_g);
        this.field_76574_g = 15;
        this.field_76576_e = false;
    }

    public String func_80007_l() {
        return "Moon";
    }

    public IChunkProvider func_76555_c() {
        return new ChunkProviderMoon(this.field_76579_a, this.getSeed(), false);
    }

    public void renderClouds() {
    }

    @SideOnly(value=Side.CLIENT)
    public Vec3 func_76562_b(float x, float y) {
        return Vec3.func_72443_a((double)0.0, (double)0.0, (double)0.0);
    }

    public Vec3 getSkyColor(Entity camera, float partialTicks) {
        return Vec3.func_72443_a((double)0.0, (double)0.0, (double)0.0);
    }

    @SideOnly(value=Side.CLIENT)
    public float[] func_76560_a(float p_76560_1_, float p_76560_2_) {
        return null;
    }

    public boolean canDoLightning(Chunk chunk) {
        return false;
    }

    public boolean canDoRainSnowIce(Chunk chunk) {
        return false;
    }

    public boolean func_76567_e() {
        return false;
    }

    @SideOnly(value=Side.CLIENT)
    public float func_76571_f() {
        return -100.0f;
    }

    @SideOnly(value=Side.CLIENT)
    public IRenderHandler getSkyRenderer() {
        return new SkyProviderMoon();
    }
}

