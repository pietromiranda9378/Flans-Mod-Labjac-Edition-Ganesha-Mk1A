/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 */
package com.flansmod.api;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public interface IControllable {
    public void onMouseMoved(int var1, int var2);

    public boolean pressKey(int var1, EntityPlayer var2);

    public void updateKeyHeldState(int var1, boolean var2);

    public Entity getControllingEntity();

    public boolean isDead();

    public float getPlayerRoll();

    public float getCameraDistance();

    @SideOnly(value=Side.CLIENT)
    public EntityLivingBase getCamera();

    @SideOnly(value=Side.CLIENT)
    public EntityLivingBase getScopeCamera();
}

