/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.DamageSource
 *  net.minecraft.world.World
 */
package com.flansmod.common.guns.raytracing;

import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.entity.DamageSourceFlansBot;
import com.flansmod.common.entity.EntityFlansBot;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.guns.EntityGrenade;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemGrenade;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.raytracing.EnumHitboxType;
import com.flansmod.common.guns.raytracing.ExperimentalHitDetection;
import com.flansmod.common.guns.raytracing.PlayerBulletHit;
import com.flansmod.common.network.PacketFlak;
import com.flansmod.common.network.PacketParticle;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.network.PacketSuppression;
import com.flansmod.common.teams.ItemTeamArmour;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class PlayerHitbox {
    public EntityPlayer player;
    public RotatedAxes axes;
    public Vector3f rP;
    public Vector3f o;
    public Vector3f d;
    public EnumHitboxType type;
    public static int lefty = 0;
    public static int righty = 0;
    public static int topy = 0;
    public static int bottomy = 0;
    public static int shieldHit = 0;

    public PlayerHitbox(EntityPlayer player, RotatedAxes axes, Vector3f rotationPoint, Vector3f origin, Vector3f dimensions, EnumHitboxType type) {
        this.player = player;
        this.axes = axes;
        this.o = origin;
        this.d = dimensions;
        this.type = type;
        this.rP = rotationPoint;
    }

    @SideOnly(value=Side.CLIENT)
    public void renderHitbox(World world, Vector3f pos) {
    }

    public PlayerBulletHit raytrace(Vector3f origin, Vector3f motion) {
        float intersectX;
        float intersectZ;
        float intersectTime;
        origin = Vector3f.sub(origin, this.rP, null);
        origin = this.axes.findGlobalVectorLocally(origin);
        motion = this.axes.findGlobalVectorLocally(motion);
        if (motion.x != 0.0f) {
            float intersectY;
            if (origin.x < this.o.x) {
                intersectTime = (this.o.x - origin.x) / motion.x;
                intersectY = origin.y + motion.y * intersectTime;
                intersectZ = origin.z + motion.z * intersectTime;
                if (intersectY >= this.o.y && intersectY <= this.o.y + this.d.y && intersectZ >= this.o.z && intersectZ <= this.o.z + this.d.z) {
                    return new PlayerBulletHit(this, intersectTime);
                }
            } else if (origin.x > this.o.x + this.d.x) {
                intersectTime = (this.o.x + this.d.x - origin.x) / motion.x;
                intersectY = origin.y + motion.y * intersectTime;
                intersectZ = origin.z + motion.z * intersectTime;
                if (intersectY >= this.o.y && intersectY <= this.o.y + this.d.y && intersectZ >= this.o.z && intersectZ <= this.o.z + this.d.z) {
                    return new PlayerBulletHit(this, intersectTime);
                }
            }
        }
        if (motion.z != 0.0f) {
            float intersectY;
            if (origin.z < this.o.z) {
                intersectTime = (this.o.z - origin.z) / motion.z;
                intersectX = origin.x + motion.x * intersectTime;
                intersectY = origin.y + motion.y * intersectTime;
                if (intersectX >= this.o.x && intersectX <= this.o.x + this.d.x && intersectY >= this.o.y && intersectY <= this.o.y + this.d.y) {
                    return new PlayerBulletHit(this, intersectTime);
                }
            } else if (origin.z > this.o.z + this.d.z) {
                intersectTime = (this.o.z + this.d.z - origin.z) / motion.z;
                intersectX = origin.x + motion.x * intersectTime;
                intersectY = origin.y + motion.y * intersectTime;
                if (intersectX >= this.o.x && intersectX <= this.o.x + this.d.x && intersectY >= this.o.y && intersectY <= this.o.y + this.d.y) {
                    return new PlayerBulletHit(this, intersectTime);
                }
            }
        }
        if (motion.y != 0.0f) {
            if (origin.y < this.o.y) {
                intersectTime = (this.o.y - origin.y) / motion.y;
                intersectX = origin.x + motion.x * intersectTime;
                intersectZ = origin.z + motion.z * intersectTime;
                if (intersectX >= this.o.x && intersectX <= this.o.x + this.d.x && intersectZ >= this.o.z && intersectZ <= this.o.z + this.d.z) {
                    return new PlayerBulletHit(this, intersectTime);
                }
            } else if (origin.y > this.o.y + this.d.y) {
                intersectTime = (this.o.y + this.d.y - origin.y) / motion.y;
                intersectX = origin.x + motion.x * intersectTime;
                intersectZ = origin.z + motion.z * intersectTime;
                if (intersectX >= this.o.x && intersectX <= this.o.x + this.d.x && intersectZ >= this.o.z && intersectZ <= this.o.z + this.d.z) {
                    return new PlayerBulletHit(this, intersectTime);
                }
            }
        }
        return null;
    }

    public float hitByBullet(EntityBullet bullet, float penetratingPower) {
        if (bullet.type.setEntitiesOnFire && ExperimentalHitDetection.isBody(this.type)) {
            this.player.func_70015_d(20);
        }
        float damageModifier = bullet.type.penetratingPower < 0.1f ? penetratingPower / bullet.type.penetratingPower : 1.0f;
        float trueBodyArmorPen = bullet.type.bodyarmorPen;
        boolean disarmed = false;
        boolean myLeg = false;
        boolean decapitated = false;
        if (bullet.field_70173_aa > bullet.type.dynamicBulletDelay) {
            trueBodyArmorPen = bullet.type.dynamicBodyarmorPen;
        }
        switch (this.type) {
            case BODY: {
                ItemStack stack;
                for (int i = 0; i < 5; ++i) {
                    stack = this.player.func_71124_b(i);
                    if (stack != null && stack.func_77973_b() instanceof ItemTeamArmour) {
                        PlayerHandler.getPlayerData((EntityPlayer)this.player).pouchMultiplier = ((ItemTeamArmour)stack.func_77973_b()).type.pouchMultiplier;
                        if (!((ItemTeamArmour)stack.func_77973_b()).type.smokeProtection && bullet.type.smokeProtectable || !bullet.type.smokeProtectable) {
                            for (PotionEffect effect : bullet.type.hitEffects) {
                                this.player.func_70690_d(new PotionEffect(effect));
                            }
                        }
                        if (trueBodyArmorPen >= ((ItemTeamArmour)stack.func_77973_b()).secretBody * 0.85f && trueBodyArmorPen <= ((ItemTeamArmour)stack.func_77973_b()).secretBody) {
                            if ((damageModifier *= bullet.type.barelypenPenalty) <= 0.1f) {
                                stack.func_77964_b(stack.func_77960_j() + 1);
                            }
                            PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                            FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                            continue;
                        }
                        if (!(trueBodyArmorPen < ((ItemTeamArmour)stack.func_77973_b()).secretBody * 0.85f)) continue;
                        stack.func_77964_b(stack.func_77960_j() + 1);
                        damageModifier *= bullet.type.nonpenPenalty;
                        PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                        continue;
                    }
                    PlayerHandler.getPlayerData((EntityPlayer)this.player).pouchMultiplier = 1.0f;
                }
                break;
            }
            case BACK: {
                ItemStack stack;
                damageModifier *= 1.0f;
                for (int i = 0; i < 5; ++i) {
                    stack = this.player.func_71124_b(i);
                    if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour)) continue;
                    if (!((ItemTeamArmour)stack.func_77973_b()).type.smokeProtection && bullet.type.smokeProtectable || !bullet.type.smokeProtectable) {
                        for (PotionEffect effect : bullet.type.hitEffects) {
                            this.player.func_70690_d(new PotionEffect(effect));
                        }
                    }
                    if (((ItemTeamArmour)stack.func_77973_b()).secretBack * (double)0.85f > (double)trueBodyArmorPen) {
                        damageModifier *= bullet.type.nonpenPenalty;
                        PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                        continue;
                    }
                    if (!(((ItemTeamArmour)stack.func_77973_b()).secretBack > (double)trueBodyArmorPen)) continue;
                    damageModifier *= bullet.type.barelypenPenalty;
                    PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                    FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                }
                break;
            }
            case NAPE: {
                ItemStack stack;
                damageModifier *= 3.5f;
                decapitated = true;
                bullet.lastHitHeadshot = true;
                for (int i = 0; i < 5; ++i) {
                    stack = this.player.func_71124_b(i);
                    if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour)) continue;
                    if (!((ItemTeamArmour)stack.func_77973_b()).type.smokeProtection && bullet.type.smokeProtectable || !bullet.type.smokeProtectable) {
                        for (PotionEffect effect : bullet.type.hitEffects) {
                            this.player.func_70690_d(new PotionEffect(effect));
                        }
                    }
                    if ((double)((ItemTeamArmour)stack.func_77973_b()).secretNape * 0.85 > (double)trueBodyArmorPen) {
                        damageModifier *= bullet.type.nonpenPenalty;
                        PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                        continue;
                    }
                    if (!(((ItemTeamArmour)stack.func_77973_b()).secretNape > trueBodyArmorPen)) continue;
                    damageModifier *= bullet.type.barelypenPenalty;
                    PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                    FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                }
                break;
            }
            case CRANIUM: {
                ItemStack stack;
                damageModifier *= 2.0f;
                decapitated = true;
                bullet.lastHitHeadshot = true;
                for (int i = 0; i < 5; ++i) {
                    stack = this.player.func_71124_b(i);
                    if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour)) continue;
                    if (!((ItemTeamArmour)stack.func_77973_b()).type.smokeProtection && bullet.type.smokeProtectable || !bullet.type.smokeProtectable) {
                        for (PotionEffect effect : bullet.type.hitEffects) {
                            this.player.func_70690_d(new PotionEffect(effect));
                        }
                    }
                    if ((double)((ItemTeamArmour)stack.func_77973_b()).secretHead * 0.85 > (double)trueBodyArmorPen) {
                        damageModifier *= bullet.type.nonpenPenalty;
                        PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                        continue;
                    }
                    if (!(((ItemTeamArmour)stack.func_77973_b()).secretHead > trueBodyArmorPen)) continue;
                    damageModifier *= bullet.type.barelypenPenalty;
                    PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                    FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                }
                break;
            }
            case FACE: {
                ItemStack stack;
                damageModifier *= 1.5f;
                decapitated = true;
                bullet.lastHitHeadshot = true;
                for (int i = 0; i < 5; ++i) {
                    stack = this.player.func_71124_b(i);
                    if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour)) continue;
                    if (!((ItemTeamArmour)stack.func_77973_b()).type.smokeProtection && bullet.type.smokeProtectable || !bullet.type.smokeProtectable) {
                        for (PotionEffect effect : bullet.type.hitEffects) {
                            this.player.func_70690_d(new PotionEffect(effect));
                        }
                    }
                    if ((double)((ItemTeamArmour)stack.func_77973_b()).secretFace * 0.85 > (double)trueBodyArmorPen) {
                        damageModifier *= bullet.type.nonpenPenalty;
                        PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                        continue;
                    }
                    if (!(((ItemTeamArmour)stack.func_77973_b()).secretFace > trueBodyArmorPen)) continue;
                    damageModifier *= bullet.type.barelypenPenalty;
                    PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                    FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                }
                break;
            }
            case LEFTARM: {
                ItemStack stack;
                damageModifier *= 0.6f;
                disarmed = true;
                for (int i = 0; i < 5; ++i) {
                    stack = this.player.func_71124_b(i);
                    if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour)) continue;
                    if (!((ItemTeamArmour)stack.func_77973_b()).type.smokeProtection && bullet.type.smokeProtectable || !bullet.type.smokeProtectable) {
                        for (PotionEffect effect : bullet.type.hitEffects) {
                            this.player.func_70690_d(new PotionEffect(effect));
                        }
                    }
                    if ((double)((ItemTeamArmour)stack.func_77973_b()).secretArm * 0.85 > (double)trueBodyArmorPen) {
                        damageModifier *= bullet.type.nonpenPenalty;
                        PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                        continue;
                    }
                    if (!(((ItemTeamArmour)stack.func_77973_b()).secretArm > trueBodyArmorPen)) continue;
                    damageModifier *= bullet.type.barelypenPenalty;
                    PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                    FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                }
                break;
            }
            case RIGHTARM: {
                ItemStack stack;
                damageModifier *= 0.6f;
                disarmed = true;
                for (int i = 0; i < 5; ++i) {
                    stack = this.player.func_71124_b(i);
                    if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour)) continue;
                    if (!((ItemTeamArmour)stack.func_77973_b()).type.smokeProtection && bullet.type.smokeProtectable || !bullet.type.smokeProtectable) {
                        for (PotionEffect effect : bullet.type.hitEffects) {
                            this.player.func_70690_d(new PotionEffect(effect));
                        }
                    }
                    if ((double)((ItemTeamArmour)stack.func_77973_b()).secretArm * 0.85 > (double)trueBodyArmorPen) {
                        damageModifier *= bullet.type.nonpenPenalty;
                        PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                        continue;
                    }
                    if (!(((ItemTeamArmour)stack.func_77973_b()).secretArm > trueBodyArmorPen)) continue;
                    damageModifier *= bullet.type.barelypenPenalty;
                    PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                    FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                }
                break;
            }
            case LEGS: {
                ItemStack stack;
                damageModifier *= 0.6f;
                myLeg = true;
                for (int i = 0; i < 5; ++i) {
                    stack = this.player.func_71124_b(i);
                    if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour)) continue;
                    if (!((ItemTeamArmour)stack.func_77973_b()).type.smokeProtection && bullet.type.smokeProtectable || !bullet.type.smokeProtectable) {
                        for (PotionEffect effect : bullet.type.hitEffects) {
                            this.player.func_70690_d(new PotionEffect(effect));
                        }
                    }
                    if ((double)((ItemTeamArmour)stack.func_77973_b()).secretLeg * 0.85 > (double)trueBodyArmorPen) {
                        damageModifier *= bullet.type.nonpenPenalty;
                        PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                        continue;
                    }
                    if (!(((ItemTeamArmour)stack.func_77973_b()).secretLeg > trueBodyArmorPen)) continue;
                    damageModifier *= bullet.type.barelypenPenalty;
                    PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "armorDeflect", true);
                    FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 25, "crit"), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0f, this.player.field_71093_bK);
                }
                break;
            }
            case NEARBY: {
                damageModifier *= 0.0f;
                bullet.lastHitPenAmount = -1;
                if (this.player.field_70170_p.field_72995_K || this.player.func_70115_ae() || bullet.type.swordEnergy || !(this.player instanceof EntityPlayerMP) || !bullet.markPlayerSuppressed(this.player.func_145782_y())) break;
                double eyeX = this.player.field_70165_t;
                double eyeY = this.player.field_70163_u + (double)this.player.func_70047_e() * 0.65;
                double eyeZ = this.player.field_70161_v;
                double motionLengthSq = bullet.field_70159_w * bullet.field_70159_w + bullet.field_70181_x * bullet.field_70181_x + bullet.field_70179_y * bullet.field_70179_y;
                double closestTime = motionLengthSq <= 1.0E-6 ? 0.0 : ((eyeX - bullet.field_70165_t) * bullet.field_70159_w + (eyeY - bullet.field_70163_u) * bullet.field_70181_x + (eyeZ - bullet.field_70161_v) * bullet.field_70179_y) / motionLengthSq;
                closestTime = Math.max(0.0, Math.min(1.0, closestTime));
                float dx = (float)(bullet.field_70165_t + bullet.field_70159_w * closestTime - eyeX);
                float dy = (float)(bullet.field_70163_u + bullet.field_70181_x * closestTime - eyeY);
                float dz = (float)(bullet.field_70161_v + bullet.field_70179_y * closestTime - eyeZ);
                float direction = (float)Math.atan2(dz, dx);
                float effectiveDamage = Math.max(0.0f, bullet.damage * bullet.type.damageVsPlayer);
                float damageStrength = Math.min(1.0f, (float)Math.sqrt(effectiveDamage / 40.0f));
                float distance = (float)Math.sqrt(dx * dx + dy * dy + dz * dz);
                float proximityStrength = Math.max(0.2f, 1.0f - Math.min(distance, 3.0f) / 3.0f);
                float intensity = Math.min(1.0f, 0.08f + damageStrength * proximityStrength * 0.7f);
                FlansMod.getPacketHandler().sendTo(new PacketSuppression(intensity, direction), (EntityPlayerMP)this.player);
                if (!FlansMod.modernSuppressionBulletCrack) break;
                PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 8.0, this.player.field_71093_bK, bullet.missNoise, true);
                break;
            }
            case LEFTITEM: {
                PlayerData data = PlayerHandler.getPlayerData(this.player);
                if (data.offHandGunSlot == 0) break;
                ItemStack leftHandStack = null;
                leftHandStack = this.player.field_70170_p.field_72995_K && !FlansMod.proxy.isThePlayer(this.player) ? data.offHandGunStack : this.player.field_71071_by.func_70301_a(data.offHandGunSlot - 1);
                if (leftHandStack == null || !(leftHandStack.func_77973_b() instanceof ItemGun)) break;
                GunType leftGunType = ((ItemGun)leftHandStack.func_77973_b()).type;
                if (!(trueBodyArmorPen < leftGunType.shieldDamageAbsorption)) break;
                damageModifier *= 0.001f;
                bullet.func_70106_y();
                PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "shield_metal", true);
                break;
            }
            case RIGHTITEM: {
                ItemStack currentStack = this.player.func_71045_bC();
                if (currentStack == null || !(currentStack.func_77973_b() instanceof ItemGun)) break;
                GunType gunType = ((ItemGun)currentStack.func_77973_b()).type;
                if (!(trueBodyArmorPen < gunType.shieldDamageAbsorption)) break;
                damageModifier *= 0.001f;
                bullet.func_70106_y();
                PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 5.0, this.player.field_71093_bK, "shield_metal", true);
                break;
            }
        }
        switch (this.type) {
            case BODY: 
            case BACK: 
            case NAPE: 
            case CRANIUM: 
            case FACE: 
            case LEFTARM: 
            case RIGHTARM: 
            case LEGS: 
            case LEFTITEM: 
            case RIGHTITEM: {
                DamageSource damagesource;
                bullet.lastHitPenAmount = 0;
                float hitDamage = bullet.damage * bullet.type.dynamicDamage * damageModifier;
                if (bullet.field_70173_aa < bullet.type.dynamicBulletDelay) {
                    hitDamage = bullet.damage * bullet.type.damageVsPlayer * damageModifier;
                }
                PlayerData data = PlayerHandler.getPlayerData(this.player);
                if (hitDamage < this.player.func_110143_aJ() && !this.player.getEntityData().func_74779_i("lastClowder").equals("SAFEZONE") && TeamsManager.bleeding) {
                    data.minorBleed = (int)((float)data.minorBleed + hitDamage * bullet.type.bleedMultiplier);
                }
                if (bullet.type.entityHitSoundEnable) {
                    PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, bullet.type.hitSoundRange, this.player.field_71093_bK, bullet.type.hitSound, true);
                }
                if (hitDamage > 40.0f && !this.player.getEntityData().func_74779_i("lastClowder").equals("SAFEZONE") && !this.player.func_70115_ae()) {
                    EntityGrenade grenade;
                    ItemStack grenadeStack;
                    int i;
                    for (i = 0; i < 7; ++i) {
                        FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.groundBlood", this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 250.0f, this.player.field_71093_bK);
                    }
                    FlansMod.proxy.spawnParticle("flansmod.overkill", this.player.field_70165_t, this.player.field_70163_u - 4.0, this.player.field_70161_v, 0.0, 0.1f, 0.0);
                    PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 15.0, this.player.field_71093_bK, "goreDeath", true);
                    FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.overkill", this.player.field_70165_t, this.player.field_70163_u - 4.0, this.player.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 150.0f, this.player.field_71093_bK);
                    if (hitDamage > 123.0f) {
                        PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 15.0, this.player.field_71093_bK, "deathOverkillLong", false);
                        for (i = 0; i < 7; ++i) {
                            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.groundBlood", this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 250.0f, this.player.field_71093_bK);
                        }
                        ItemStack armStack = InfoType.getRecipeElement("goreArm", 1);
                        Item arm = armStack.func_77973_b();
                        ItemStack legStack = InfoType.getRecipeElement("goreLeg", 1);
                        Item leg = legStack.func_77973_b();
                        ItemStack headStack = InfoType.getRecipeElement("goreHead", 1);
                        Item head = headStack.func_77973_b();
                        if (leg != null && leg instanceof ItemGrenade && head != null && head instanceof ItemGrenade && arm != null && arm instanceof ItemGrenade && !this.player.field_71075_bZ.field_75098_d) {
                            EntityGrenade Arm = new EntityGrenade(this.player.field_70170_p, ((ItemGrenade)arm).type, (EntityLivingBase)this.player, null, 0.0f, 0.5f, 0.3f);
                            EntityGrenade Arm2 = new EntityGrenade(this.player.field_70170_p, ((ItemGrenade)arm).type, (EntityLivingBase)this.player, null, 0.0f, 0.5f, -0.3f);
                            EntityGrenade Leg = new EntityGrenade(this.player.field_70170_p, ((ItemGrenade)leg).type, (EntityLivingBase)this.player, null, 0.0f, -0.5f, 0.3f);
                            EntityGrenade Leg2 = new EntityGrenade(this.player.field_70170_p, ((ItemGrenade)leg).type, (EntityLivingBase)this.player, null, 0.0f, -0.5f, -0.3f);
                            EntityGrenade Head = new EntityGrenade(this.player.field_70170_p, ((ItemGrenade)head).type, (EntityLivingBase)this.player, null, 0.0f, 1.0f, 0.0f);
                            if (!this.player.field_70170_p.field_72995_K) {
                                this.player.field_70170_p.func_72838_d((Entity)Arm);
                                this.player.field_70170_p.func_72838_d((Entity)Arm2);
                                this.player.field_70170_p.func_72838_d((Entity)Leg);
                                this.player.field_70170_p.func_72838_d((Entity)Leg2);
                                this.player.field_70170_p.func_72838_d((Entity)Head);
                            }
                        }
                    } else if (hitDamage > 69.0f) {
                        Item corpse;
                        PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 15.0, this.player.field_71093_bK, "deathOverkill", false);
                        String goreType = "gore";
                        if (decapitated) {
                            goreType = "goreHead";
                        }
                        if (myLeg) {
                            goreType = "goreLeg";
                        }
                        if (disarmed) {
                            goreType = "goreArm";
                        }
                        if ((corpse = (grenadeStack = InfoType.getRecipeElement(goreType, 1)).func_77973_b()) != null && corpse instanceof ItemGrenade && !this.player.field_71075_bZ.field_75098_d) {
                            grenade = new EntityGrenade(this.player.field_70170_p, ((ItemGrenade)corpse).type, (EntityLivingBase)this.player, null, 0.0f, 0.0f, 0.0f);
                            if (!this.player.field_70170_p.field_72995_K) {
                                this.player.field_70170_p.func_72838_d((Entity)grenade);
                            }
                        }
                    } else {
                        Item corpse;
                        PacketPlaySound.sendSoundPacket(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 15.0, this.player.field_71093_bK, "deathOverkillTom", false);
                        String goreType = "gore";
                        if (decapitated) {
                            goreType = "goreHead";
                        }
                        if (myLeg) {
                            goreType = "goreLeg";
                        }
                        if (disarmed) {
                            goreType = "goreArm";
                        }
                        if ((corpse = (grenadeStack = InfoType.getRecipeElement(goreType, 1)).func_77973_b()) != null && corpse instanceof ItemGrenade && !this.player.field_71075_bZ.field_75098_d) {
                            grenade = new EntityGrenade(this.player.field_70170_p, ((ItemGrenade)corpse).type, (EntityLivingBase)this.player, null, 0.0f, 0.0f, 0.0f);
                            if (!this.player.field_70170_p.field_72995_K) {
                                this.player.field_70170_p.func_72838_d((Entity)grenade);
                            }
                        }
                    }
                }
                if (hitDamage > 10.0f && !this.player.getEntityData().func_74779_i("lastClowder").equals("SAFEZONE")) {
                    FlansMod.proxy.spawnParticle("flansmod.blood", this.player.field_70165_t, this.player.field_70163_u - 4.0, this.player.field_70161_v, 0.0, 0.1f, 0.0);
                    FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.blood", this.player.field_70165_t, this.player.field_70163_u - 4.0, this.player.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 150.0f, this.player.field_71093_bK);
                }
                if (bullet.owner instanceof EntityFlansBot) {
                    EntityFlansBot bot = (EntityFlansBot)bullet.owner;
                    EntityPlayer owner = null;
                    if (bot.ownerName != null) {
                        owner = this.player.field_70170_p.func_72924_a(bot.ownerName);
                    }
                    damagesource = new DamageSourceFlansBot("flansbot", bot, (Entity)owner, bot.ownerName).func_76349_b();
                } else {
                    DamageSource damageSource = bullet.owner == null ? DamageSource.field_76377_j : (damagesource = bullet.getBulletDamage(this.type == EnumHitboxType.NAPE || this.type == EnumHitboxType.CRANIUM));
                }
                if (!this.player.field_70170_p.field_72995_K && hitDamage == 0.0f && TeamsManager.getInstance().currentRound != null) {
                    TeamsManager.getInstance().currentRound.gametype.playerAttacked((EntityPlayerMP)this.player, damagesource);
                }
                float healthBefore = this.player.func_110143_aJ();
                float absorptionBefore = this.player.func_110139_bj();
                boolean accepted = this.player.func_70097_a(damagesource, hitDamage);
                if (accepted && hitDamage > 0.0f && !this.player.field_70170_p.field_72995_K && (this.player.func_110143_aJ() < healthBefore || this.player.func_110139_bj() < absorptionBefore)) {
                    bullet.lastPlayerDamageConfirmed = true;
                }
                bullet.traceShot("player_" + (Object)((Object)this.type) + "_accepted=" + accepted + "_damage=" + bullet.lastPlayerDamageConfirmed);
                if (accepted) {
                    ++this.player.field_70720_be;
                    this.player.field_70172_ad = this.player.field_70771_an / 2;
                }
                return penetratingPower - 1.0f;
            }
        }
        return penetratingPower;
    }
}

