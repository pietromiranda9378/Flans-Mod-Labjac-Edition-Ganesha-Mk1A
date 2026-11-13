/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  javax.vecmath.Vector3f
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.client.settings.GameSettings
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.flansmod.common.guns;

import com.flansmod.common.FlansMod;
import com.flansmod.common.guns.BulletType;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.guns.EntityShootable;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemShootable;
import com.flansmod.common.types.IFlanItem;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ItemBullet
extends ItemShootable
implements IFlanItem {
    public BulletType type;

    public ItemBullet(BulletType infoType) {
        super(infoType);
        this.type = infoType;
        this.func_77625_d(this.type.maxStackSize);
        this.func_77627_a(true);
        this.type.item = this;
        switch (this.type.weaponType) {
            case SHELL: 
            case BOMB: 
            case MINE: 
            case MISSILE: {
                this.func_77637_a(FlansMod.tabFlanDriveables);
                break;
            }
            default: {
                this.func_77637_a(FlansMod.tabFlanGuns);
            }
        }
    }

    public boolean isRepairable() {
        return this.canRepair;
    }

    @SideOnly(value=Side.CLIENT)
    public int func_82790_a(ItemStack par1ItemStack, int par2) {
        return this.type.colour;
    }

    @SideOnly(value=Side.CLIENT)
    public void func_94581_a(IIconRegister icon) {
        this.field_77791_bV = icon.func_94245_a("FlansMod:" + this.type.iconPath);
    }

    public void func_77624_a(ItemStack stack, EntityPlayer player, List lines, boolean b) {
        KeyBinding shift = Minecraft.func_71410_x().field_71474_y.field_74311_E;
        if (!this.type.packName.isEmpty()) {
            lines.add(this.type.packName);
        }
        if (this.type.description != null) {
            Collections.addAll(lines, this.type.description.split("_"));
        }
        if (this.type.tier < -8.0f) {
            lines.add("Reserve Tier");
        } else {
            lines.add("\u00a79Tier\u00a77: " + this.type.tier);
        }
        if (this.type.roundsPerItem > 1) {
            lines.add("\u00a76Rounds\u00a77: " + (float)this.type.roundsPerItem);
        }
        if (this.type.missileWeight != 50) {
            lines.add("\u00a76Weight: \u00a77" + (float)this.type.missileWeight + " kg");
        }
        if (this.type.damageVsLiving > 1.0f) {
            lines.add("\u00a76Soft Target Damage: \u00a77" + this.type.damageVsLiving);
        }
        if (this.type.damageVsVehicles > 1.0f) {
            lines.add("\u00a76Hard Target Damage: \u00a77" + this.type.damageVsVehicles);
        }
        if (this.type.damageVsPlanes > 1.0f) {
            lines.add("\u00a76Air Target Damage: \u00a77" + this.type.damageVsPlanes);
        }
        if (this.type.bodyarmorPen != 500.0f) {
            lines.add("\u00a72Body Armor Penetration: \u00a77" + this.type.bodyarmorPen);
        }
        if ((float)this.type.armorPen > 2.0f) {
            lines.add("\u00a72Tank Armor Penetration: \u00a77" + (float)this.type.armorPen + " mm");
        }
        if (this.type.HEAT) {
            lines.add("Has Shaped-Charge (Weak Against Composite armor)");
        }
        if (!GameSettings.func_100015_a((KeyBinding)shift) && this.type.dynamicBulletDelay < 8999) {
            lines.add("Hold \u00a7b\u00a7o" + GameSettings.func_74298_c((int)shift.func_151463_i()) + "\u00a7r\u00a77 for long range details");
        } else if (this.type.dynamicBulletDelay < 8999) {
            lines.add("");
            lines.add("\u00a7oLong-Range Performance: ");
            lines.add("\u00a76Soft-Target Damage\u00a77: " + this.type.dynamicDamage);
            lines.add("\u00a72Body Armor Penetration\u00a77: " + this.type.dynamicBodyarmorPen);
        }
    }

    @Override
    public EntityShootable getEntity(World worldObj, Vec3 origin, float yaw, float pitch, double motionX, double motionY, double motionZ, EntityLivingBase shooter, float gunDamage, int itemDamage, InfoType shotFrom) {
        return new EntityBullet(worldObj, origin, yaw, pitch, motionX, motionY, motionZ, shooter, gunDamage, this.type, shotFrom);
    }

    @Override
    public EntityShootable getEntity(World worldObj, Vector3f origin, Vector3f direction, EntityLivingBase shooter, float spread, float damage, float speed, int itemDamage, InfoType shotFrom) {
        return new EntityBullet(worldObj, origin, direction, shooter, spread, damage, this.type, speed, shotFrom);
    }

    @Override
    public EntityShootable getEntity(World worldObj, Vector3f origin, Vector3f direction, EntityLivingBase shooter, float spread, float damage, float speed, int itemDamage, InfoType shotFrom, Boolean ai) {
        if (!ai.booleanValue()) {
            return new EntityBullet(worldObj, origin, direction, shooter, spread, damage, this.type, speed, shotFrom, ai);
        }
        return new EntityBullet(worldObj, origin, direction, shooter, spread, damage, this.type, speed, shotFrom, ai);
    }

    @Override
    public EntityShootable getEntity(World worldObj, Vec3 origin, float yaw, float pitch, EntityLivingBase shooter, float spread, float damage, int itemDamage, InfoType shotFrom) {
        return new EntityBullet(worldObj, origin, yaw, pitch, shooter, spread, damage, this.type, shotFrom);
    }

    @Override
    public EntityShootable getEntity(World worldObj, EntityLivingBase player, float bulletSpread, float damage, float bulletSpeed, boolean b, int itemDamage, InfoType shotFrom, float Xoffset, float Yoffset, float Zoffset) {
        return new EntityBullet(worldObj, player, bulletSpread, damage, this.type, bulletSpeed, b, shotFrom, Xoffset, Yoffset, Zoffset);
    }

    @Override
    public InfoType getInfoType() {
        return this.type;
    }

    public Entity getEntity(World worldObj, EntityLivingBase player, float bulletSpread, float damage, float bulletSpeed, boolean b, int itemDamage, GunType type2, javax.vecmath.Vector3f vector3f) {
        return null;
    }
}

