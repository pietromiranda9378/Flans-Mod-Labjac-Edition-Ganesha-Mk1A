/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.ByteBufUtils
 *  cpw.mods.fml.common.network.NetworkRegistry$TargetPoint
 *  cpw.mods.fml.common.registry.IEntityAdditionalSpawnData
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EntityDamageSourceIndirect
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.MovingObjectPosition$MovingObjectType
 *  net.minecraft.world.World
 */
package com.flansmod.common.guns;

import com.flansmod.client.FlansModClient;
import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityDriveableWreck;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.driveables.VehicleType;
import com.flansmod.common.guns.EntityDamageSourceFlans;
import com.flansmod.common.guns.EntityShootable;
import com.flansmod.common.guns.FlansModExplosion;
import com.flansmod.common.guns.GrenadeType;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.guns.raytracing.BulletHit;
import com.flansmod.common.guns.raytracing.DriveableHit;
import com.flansmod.common.network.PacketFlak;
import com.flansmod.common.network.PacketFlashBang;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.network.PacketVehicleGrenade;
import com.flansmod.common.teams.ItemTeamArmour;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.registry.IEntityAdditionalSpawnData;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityGrenade
extends EntityShootable
implements IEntityAdditionalSpawnData {
    public GrenadeType type;
    public EntityLivingBase thrower;
    public Team teamOfThrower;
    public RotatedAxes axes = new RotatedAxes();
    public Vector3f angularVelocity = new Vector3f(0.0f, 0.0f, 0.0f);
    public float prevRotationRoll = 0.0f;
    public int smokeTime = 0;
    public boolean smoking = false;
    public boolean stuck = false;
    public int stuckToX;
    public int stuckToY;
    public int stuckToZ;
    public boolean detonated = false;
    private boolean heatVehicleImpactApplied = false;
    public int numUsesRemaining = 0;
    public String MasterVehicleClient = null;
    public String MasterVehicle = null;
    public boolean isThisStick = false;
    public Entity stickedEntity;
    public int motionTime = 0;

    public EntityGrenade(World w) {
        super(w);
    }

    public EntityGrenade(World w, GrenadeType g, EntityLivingBase t, EntityDriveable V, float Xoffset, float Yoffset, float Zoffset) {
        this(w, g, t, V, Xoffset, Yoffset, Zoffset, false);
    }

    public EntityGrenade(World w, GrenadeType g, EntityLivingBase t, EntityDriveable V, float Xoffset, float Yoffset, float Zoffset, boolean underhand) {
        this(w);
        if (V != null) {
            this.func_70107_b(V.field_70165_t + (double)Xoffset, V.field_70163_u + 1.0 + (double)Yoffset, V.field_70161_v + (double)Zoffset);
        } else if (t != null) {
            this.func_70107_b(t.field_70165_t, t.field_70163_u + (double)t.func_70047_e(), t.field_70161_v);
        } else {
            this.func_70107_b(1.0, 2.0, 1.0);
        }
        this.type = g;
        this.numUsesRemaining = this.type.numUses;
        this.thrower = t;
        if (this.thrower != null && this.thrower instanceof EntityPlayer && PlayerHandler.getPlayerData((EntityPlayer)this.thrower) != null) {
            this.teamOfThrower = PlayerHandler.getPlayerData((EntityPlayer)((EntityPlayer)this.thrower)).team;
        }
        this.func_70105_a(g.hitBoxSize, g.hitBoxSize);
        float x = 0.0f;
        float z = 0.0f;
        if (t != null) {
            x = t.field_70177_z;
            z = t.field_70125_A;
        }
        int grenadeID = 25843;
        VehicleType selectedType = null;
        PlaneType selectedTypeP = null;
        if (V instanceof EntityVehicle) {
            selectedType = ((EntityVehicle)V).getVehicleType();
            grenadeID = this.func_145782_y();
            this.MasterVehicle = selectedType.shortName;
        } else if (V instanceof EntityPlane) {
            selectedTypeP = ((EntityPlane)V).getPlaneType();
            grenadeID = this.func_145782_y();
            this.MasterVehicle = selectedTypeP.shortName;
        }
        if (g.randomDirection) {
            this.axes.setAngles((float)(360.0 * Math.random()), (float)(-66.0 + -22.0 * Math.random()), 90.0f);
        } else {
            if (V != null) {
                x = V.field_70177_z;
                z = V.field_70125_A;
            }
            this.axes.setAngles(x + 90.0f, g.spinWhenThrown ? z : 0.0f, 0.0f);
        }
        this.field_70126_B = g.spinWhenThrown ? x + 90.0f : 0.0f;
        this.field_70177_z = this.field_70126_B;
        this.field_70125_A = this.field_70127_C = z;
        float speed = 0.5f * this.type.throwSpeed * (underhand ? this.type.underhandThrowSpeedMultiplier : this.type.overhandThrowSpeedMultiplier);
        if (g.randomDirection) {
            speed = (float)((double)speed * (1.5 * Math.random()));
        }
        this.field_70159_w = this.axes.getXAxis().x * speed;
        this.field_70181_x = (double)(this.axes.getXAxis().y * speed) * (underhand ? 0.6 : 1.5);
        if (underhand) {
            this.field_70181_x += 0.08 * (double)this.type.throwSpeed;
        }
        this.field_70179_y = this.axes.getXAxis().z * speed;
        if (this.type.spinWhenThrown) {
            this.angularVelocity = new Vector3f(0.0f, 0.0f, 10.0f);
        } else if (!g.randomDirection) {
            this.axes.setAngles(x, 0.0f, 0.0f);
            this.field_70177_z = this.field_70126_B = x;
            this.field_70127_C = 0.0f;
            this.field_70125_A = 0.0f;
        }
        if (this.type.throwSound != null) {
            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, this.type.throwSound, true);
        }
    }

    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.type == null) {
            FlansMod.log("EntityGrenade.onUpdate() Error: GrenadeType is null (" + (Object)((Object)this) + ")");
            this.func_70106_y();
            return;
        }
        this.field_70155_l = 256.0;
        if (this.MasterVehicleClient == null && this.MasterVehicle != null && this.field_70173_aa < 5) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketVehicleGrenade(this.func_145782_y(), this.MasterVehicle), this.field_70165_t, this.field_70163_u, this.field_70161_v, 128.0f, this.field_71093_bK);
        }
        if (this.motionTime > 0) {
            --this.motionTime;
        }
        if (this.type.despawnTime > 0 && this.field_70173_aa > this.type.despawnTime) {
            this.detonated = true;
            this.func_70106_y();
            return;
        }
        if (this.field_70170_p.field_72995_K && this.type.trailParticles) {
            double dX = (this.field_70165_t - this.field_70169_q) / 10.0;
            double dY = (this.field_70163_u - this.field_70167_r) / 10.0;
            double dZ = (this.field_70161_v - this.field_70166_s) / 10.0;
            for (int i = 0; i < 10; ++i) {
                EntityFX particle = FlansModClient.getParticle(this.type.trailParticleType, this.field_70170_p, this.field_70169_q + dX * (double)i, this.field_70167_r + dY * (double)i, this.field_70166_s + dZ * (double)i);
                if (particle == null || !Minecraft.func_71410_x().field_71474_y.field_74347_j) continue;
                particle.field_70155_l = 256.0;
            }
        }
        if (this.smoking) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50, this.type.smokeParticleType), this.field_70165_t, this.field_70163_u, this.field_70161_v, 30.0f, this.field_71093_bK);
            List list = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)this.type.smokeRadius, (double)this.type.smokeRadius, (double)this.type.smokeRadius));
            for (Object obj : list) {
                EntityLivingBase entity = (EntityLivingBase)obj;
                if (!(entity.func_70032_d((Entity)this) < this.type.smokeRadius)) continue;
                boolean smokeThem = true;
                for (int i = 0; i < 5; ++i) {
                    ItemStack stack = entity.func_71124_b(i);
                    if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour) || !((ItemTeamArmour)stack.func_77973_b()).type.smokeProtection) continue;
                    smokeThem = false;
                }
                if (!smokeThem) continue;
                for (PotionEffect effect : this.type.smokeEffects) {
                    entity.func_70690_d(new PotionEffect(effect));
                }
            }
            --this.smokeTime;
            if (this.smokeTime == 0) {
                this.func_70106_y();
            }
        }
        if (!this.field_70170_p.field_72995_K) {
            if (this.field_70173_aa > this.type.fuse && this.type.fuse > 0) {
                this.detonate();
            }
            if (this.type.livingProximityTrigger > 0.0f || this.type.driveableProximityTrigger > 0.0f) {
                float checkRadius = Math.max(this.type.livingProximityTrigger, this.type.driveableProximityTrigger);
                List list = this.field_70170_p.func_72839_b((Entity)this, this.field_70121_D.func_72314_b((double)checkRadius, (double)checkRadius, (double)checkRadius));
                for (Object obj : list) {
                    if (obj == this.thrower && this.field_70173_aa < 10) continue;
                    if (obj instanceof EntityLivingBase && this.func_70032_d((Entity)obj) < this.type.livingProximityTrigger) {
                        if (TeamsManager.getInstance() != null && TeamsManager.getInstance().currentRound != null && obj instanceof EntityPlayerMP && this.thrower instanceof EntityPlayer && !TeamsManager.getInstance().currentRound.gametype.playerAttacked((EntityPlayerMP)obj, (DamageSource)new EntityDamageSourceFlans(this.type.shortName, this, (EntityPlayer)this.thrower, this.type, false, false))) continue;
                        if (this.type.damageToTriggerer > 0.0f) {
                            ((EntityLivingBase)obj).func_70097_a(this.getGrenadeDamage(), this.type.damageToTriggerer);
                        }
                        this.detonate();
                        break;
                    }
                    if (obj instanceof EntityDriveable && this.func_70032_d((Entity)obj) < this.type.driveableProximityTrigger) {
                        if (this.type.HEAT) {
                            this.applyHeatVehicleImpact((EntityDriveable)obj);
                        } else if (this.type.damageToTriggerer > 0.0f) {
                            ((EntityDriveable)obj).func_70097_a(this.getGrenadeDamage(), this.type.damageToTriggerer);
                        }
                        this.detonate();
                        break;
                    }
                    if (!(obj instanceof EntityDriveableWreck) || !(this.func_70032_d((Entity)obj) < this.type.driveableProximityTrigger)) continue;
                    if (this.type.damageToTriggerer > 0.0f) {
                        ((EntityDriveableWreck)((Object)obj)).func_70097_a(this.getGrenadeDamage(), this.type.damageToTriggerer);
                    }
                    this.detonate();
                    break;
                }
            }
        }
        if (this.stuck && this.field_70170_p.func_147437_c(this.stuckToX, this.stuckToY, this.stuckToZ)) {
            this.stuck = false;
        }
        if (!this.stuck && !this.type.stickToThrower) {
            this.field_70126_B = this.axes.getYaw();
            this.field_70127_C = this.axes.getPitch();
            this.prevRotationRoll = this.axes.getRoll();
            if (this.angularVelocity.lengthSquared() > 1.0E-8f) {
                this.axes.rotateLocal(this.angularVelocity.length(), this.angularVelocity.normalise(null));
            }
            Vector3f posVec = new Vector3f(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            Vector3f motVec = new Vector3f(this.field_70159_w, this.field_70181_x, this.field_70179_y);
            Vector3f nextPosVec = Vector3f.add(posVec, motVec, null);
            MovingObjectPosition hit = this.field_70170_p.func_72933_a(posVec.toVec3(), nextPosVec.toVec3());
            if (hit != null && hit.field_72313_a == MovingObjectPosition.MovingObjectType.BLOCK) {
                Block block = this.field_70170_p.func_147439_a(hit.field_72311_b, hit.field_72312_c, hit.field_72309_d);
                Material mat = block.func_149688_o();
                if (this.type.explodeOnImpact) {
                    this.detonate();
                } else if (this.type.breaksGlass && mat == Material.field_151592_s && TeamsManager.canBreakGlass) {
                    this.field_70170_p.func_147468_f(hit.field_72311_b, hit.field_72312_c, hit.field_72309_d);
                    FlansMod.proxy.playBlockBreakSound(hit.field_72311_b, hit.field_72312_c, hit.field_72309_d, block, this.field_71093_bK);
                } else if (!this.type.penetratesBlocks) {
                    Vector3f hitVec = new Vector3f(hit.field_72307_f);
                    Vector3f preHitMotVec = Vector3f.sub(hitVec, posVec, null);
                    Vector3f postHitMotVec = Vector3f.sub(motVec, preHitMotVec, null);
                    int sideHit = hit.field_72310_e;
                    switch (sideHit) {
                        case 0: 
                        case 1: {
                            postHitMotVec.setY(-postHitMotVec.getY());
                            break;
                        }
                        case 4: 
                        case 5: {
                            postHitMotVec.setX(-postHitMotVec.getX());
                            break;
                        }
                        case 2: 
                        case 3: {
                            postHitMotVec.setZ(-postHitMotVec.getZ());
                        }
                    }
                    float lambda = Math.abs(motVec.lengthSquared()) < 1.0E-8f ? 1.0f : postHitMotVec.length() / motVec.length();
                    postHitMotVec.scale(this.type.bounciness / 2.0f);
                    if (sideHit == 0 || sideHit == 1) {
                        postHitMotVec.x *= this.type.grenadeGroundFriction;
                        postHitMotVec.z *= this.type.grenadeGroundFriction;
                    } else {
                        postHitMotVec.x *= this.type.grenadeAirDrag;
                        postHitMotVec.y *= this.type.grenadeAirDrag;
                        postHitMotVec.z *= this.type.grenadeAirDrag;
                    }
                    this.field_70165_t += (double)(preHitMotVec.x + postHitMotVec.x);
                    this.field_70163_u += (double)(preHitMotVec.y + postHitMotVec.y);
                    this.field_70161_v += (double)(preHitMotVec.z + postHitMotVec.z);
                    this.field_70159_w = postHitMotVec.x / lambda;
                    this.field_70181_x = postHitMotVec.y / lambda;
                    this.field_70179_y = postHitMotVec.z / lambda;
                    motVec = new Vector3f(this.field_70159_w, this.field_70181_x, this.field_70179_y);
                    if (motVec.lengthSquared() < this.type.grenadeStopSpeed * this.type.grenadeStopSpeed) {
                        this.field_70179_y = 0.0;
                        this.field_70181_x = 0.0;
                        this.field_70159_w = 0.0;
                        this.angularVelocity.set(0.0f, 0.0f, 0.0f);
                        motVec.set(0.0f, 0.0f, 0.0f);
                    }
                    float randomSpinner = 90.0f;
                    Vector3f.add(this.angularVelocity, new Vector3f(this.field_70146_Z.nextGaussian() * (double)randomSpinner, this.field_70146_Z.nextGaussian() * (double)randomSpinner, this.field_70146_Z.nextGaussian() * (double)randomSpinner), this.angularVelocity);
                    this.angularVelocity.scale(motVec.lengthSquared());
                    if ((double)motVec.lengthSquared() > 0.005 && this.type.bounceSound != null) {
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.bounceSoundRange, this.field_71093_bK, this.type.bounceSound, false);
                    }
                    if (this.type.sticky) {
                        this.field_70165_t = hitVec.x;
                        this.field_70163_u = hitVec.y;
                        this.field_70161_v = hitVec.z;
                        this.field_70179_y = 0.0;
                        this.field_70181_x = 0.0;
                        this.field_70159_w = 0.0;
                        this.angularVelocity.set(0.0f, 0.0f, 0.0f);
                        float yaw = this.axes.getYaw();
                        switch (hit.field_72310_e) {
                            case 0: {
                                this.axes.setAngles(yaw, 180.0f, 0.0f);
                                break;
                            }
                            case 1: {
                                this.axes.setAngles(yaw, 0.0f, 0.0f);
                                break;
                            }
                            case 2: {
                                this.axes.setAngles(270.0f, 90.0f, 0.0f);
                                this.axes.rotateLocalYaw(yaw);
                                break;
                            }
                            case 3: {
                                this.axes.setAngles(90.0f, 90.0f, 0.0f);
                                this.axes.rotateLocalYaw(yaw);
                                break;
                            }
                            case 4: {
                                this.axes.setAngles(180.0f, 90.0f, 0.0f);
                                this.axes.rotateLocalYaw(yaw);
                                break;
                            }
                            case 5: {
                                this.axes.setAngles(0.0f, 90.0f, 0.0f);
                                this.axes.rotateLocalYaw(yaw);
                            }
                        }
                        this.stuck = true;
                        this.stuckToX = hit.field_72311_b;
                        this.stuckToY = hit.field_72312_c;
                        this.stuckToZ = hit.field_72309_d;
                    }
                }
            } else {
                this.field_70159_w *= (double)this.type.grenadeAirDrag;
                this.field_70181_x *= (double)this.type.grenadeAirDrag;
                this.field_70179_y *= (double)this.type.grenadeAirDrag;
                this.field_70165_t += this.field_70159_w;
                this.field_70163_u += this.field_70181_x;
                this.field_70161_v += this.field_70179_y;
            }
            this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        }
        if (!this.field_70170_p.field_72995_K && this.type.HEAT && !this.stuck && !this.heatVehicleImpactApplied) {
            AxisAlignedBB heatSweep = AxisAlignedBB.func_72330_a((double)(Math.min(this.field_70169_q, this.field_70165_t) - 1.0), (double)(Math.min(this.field_70167_r, this.field_70163_u) - 1.0), (double)(Math.min(this.field_70166_s, this.field_70161_v) - 1.0), (double)(Math.max(this.field_70169_q, this.field_70165_t) + 1.0), (double)(Math.max(this.field_70167_r, this.field_70163_u) + 1.0), (double)(Math.max(this.field_70166_s, this.field_70161_v) + 1.0));
            List heatEntities = this.field_70170_p.func_72872_a(EntityDriveable.class, heatSweep);
            for (Object obj : heatEntities) {
                if (!(obj instanceof EntityDriveable) || obj == this) continue;
                this.applyHeatVehicleImpact((EntityDriveable)obj);
                if (!this.heatVehicleImpactApplied) continue;
                break;
            }
        }
        if (this.type.stickToThrower) {
            if (this.thrower == null || this.thrower.field_70128_L) {
                this.func_70106_y();
            } else {
                this.func_70107_b(this.thrower.field_70165_t, this.thrower.field_70163_u, this.thrower.field_70161_v);
            }
        }
        if (this.type.stickToEntity) {
            List list = this.field_70170_p.func_72839_b((Entity)this, this.field_70121_D);
            float yaw = this.axes.getYaw();
            if (this.stickedEntity == null && !this.stuck) {
                for (Object obj : list) {
                    if (!(obj instanceof Entity) || obj == this.thrower || obj instanceof EntityGrenade) continue;
                    this.stickedEntity = (Entity)obj;
                    break;
                }
            }
            if (this.stickedEntity != null) {
                this.func_70107_b(this.stickedEntity.field_70165_t, this.stickedEntity.field_70163_u, this.stickedEntity.field_70161_v);
                if (this.stickedEntity.field_70128_L) {
                    this.func_70106_y();
                }
            }
        }
        if (this.type.stickToDriveable) {
            List list = this.field_70170_p.func_72839_b((Entity)this, this.field_70121_D);
            float yaw = this.axes.getYaw();
            if (this.stickedEntity == null && !this.stuck) {
                for (Object obj : list) {
                    if (!(obj instanceof Entity) || obj == this.thrower || obj instanceof EntityGrenade || !(obj instanceof EntityDriveable)) continue;
                    this.stickedEntity = (Entity)obj;
                    break;
                }
            }
            if (this.stickedEntity != null) {
                this.func_70107_b(this.stickedEntity.field_70165_t, this.stickedEntity.field_70163_u, this.stickedEntity.field_70161_v);
                if (this.stickedEntity.field_70128_L) {
                    this.func_70106_y();
                }
            }
        }
        if (this.type.stickToEntityAfter) {
            List list = this.field_70170_p.func_72839_b((Entity)this, this.field_70121_D);
            float yaw = this.axes.getYaw();
            if (this.stickedEntity == null) {
                for (Object obj : list) {
                    if (!(obj instanceof Entity) || obj instanceof EntityGrenade || obj == this.thrower) continue;
                    if (this.type.allowStickSound) {
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.stickSoundRange, this.field_71093_bK, this.type.stickSound, true);
                    }
                    this.stickedEntity = (Entity)obj;
                    break;
                }
            }
            if (this.stickedEntity != null) {
                this.func_70107_b(this.stickedEntity.field_70165_t, this.stickedEntity.field_70163_u, this.stickedEntity.field_70161_v);
                if (this.stickedEntity.field_70128_L) {
                    this.func_70106_y();
                }
            }
        }
        if (this.type.explodeOnImpact && !this.stuck && !this.detonated) {
            List impactEntities = this.field_70170_p.func_72839_b((Entity)this, this.field_70121_D);
            for (Object obj : impactEntities) {
                if (obj == this.thrower && this.field_70173_aa < 10 || obj instanceof EntityGrenade || !(obj instanceof EntityLivingBase) && !(obj instanceof EntityDriveable) && !(obj instanceof EntityDriveableWreck) && !(obj instanceof EntitySeat)) continue;
                this.detonate();
                break;
            }
        }
        if ((this.type.damageVsLiving > 0.0f || this.type.damageVsPlayer > 0.0f) && !this.stuck) {
            Vector3f motVec = new Vector3f(this.field_70159_w, this.field_70181_x, this.field_70179_y);
            List list = this.field_70170_p.func_72839_b((Entity)this, this.field_70121_D);
            for (Object obj : list) {
                if (obj == this.thrower && this.field_70173_aa < 10 || (double)motVec.lengthSquared() < 0.01) continue;
                if (obj instanceof EntityPlayer) {
                    ((EntityPlayer)obj).func_70097_a(this.getGrenadeDamage(), this.type.damageVsPlayer * motVec.lengthSquared() * 3.0f);
                    continue;
                }
                if (!(obj instanceof EntityLivingBase)) continue;
                ((EntityLivingBase)obj).func_70097_a(this.getGrenadeDamage(), this.type.damageVsLiving * motVec.lengthSquared() * 3.0f);
            }
        }
        this.field_70181_x -= 0.024525 * (double)this.type.fallSpeed;
        if (this.field_70170_p.field_72995_K) {
            this.func_70066_B();
        }
    }

    private void applyHeatVehicleImpact(EntityDriveable driveable) {
        ArrayList<BulletHit> hits;
        if (this.field_70170_p.field_72995_K || !this.type.HEAT || driveable == null || driveable.field_70128_L || this.heatVehicleImpactApplied) {
            return;
        }
        Vector3f current = new Vector3f((float)this.field_70165_t, (float)this.field_70163_u, (float)this.field_70161_v);
        Vector3f origin = new Vector3f((float)this.field_70169_q, (float)this.field_70167_r, (float)this.field_70166_s);
        Vector3f travel = Vector3f.sub(current, origin, null);
        if (travel.lengthSquared() < 1.0E-6f) {
            travel = new Vector3f((float)this.field_70159_w, (float)this.field_70181_x, (float)this.field_70179_y);
            origin = Vector3f.sub(current, travel, null);
        }
        if ((hits = driveable.attackFromBulletClassic(origin, travel, false)).isEmpty()) {
            Vector3f fallbackTravel = new Vector3f(0.0f, -4.0f, 0.0f);
            Vector3f fallbackOrigin = new Vector3f(current.x, current.y + 2.0f, current.z);
            hits = driveable.attackFromBulletClassic(fallbackOrigin, fallbackTravel, false);
        }
        if (hits.isEmpty()) {
            return;
        }
        Collections.sort(hits);
        float remainingPenetration = Math.max(1.0f, this.type.penetratingPower);
        for (BulletHit bulletHit : hits) {
            if (!(bulletHit instanceof DriveableHit) || bulletHit.intersectTime < 0.0f || bulletHit.intersectTime > 1.0f) continue;
            DriveableHit driveableHit = (DriveableHit)bulletHit;
            remainingPenetration = driveable.grenadeHit(this, driveableHit, remainingPenetration);
            if (this.type.penetratesEntities && !(remainingPenetration <= 0.0f)) continue;
            break;
        }
        this.heatVehicleImpactApplied = true;
    }

    public boolean func_70097_a(DamageSource source, float f) {
        if (this.type.BulletProof) {
            return false;
        }
        if (this.type.detonateWhenShot) {
            this.detonate();
        }
        return this.type.detonateWhenShot;
    }

    public void detonate() {
        if (this.field_70173_aa < this.type.primeDelay) {
            return;
        }
        if (this.detonated) {
            return;
        }
        this.detonated = true;
        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.detonationSoundRange, this.field_71093_bK, this.type.detonateSound, true);
        if (this.type.distantDetonateSound != null) {
            FlansMod.packetHandler.sendToDonut(new PacketPlaySound(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.distantDetonateSound, this.type.distantDetonateSoundRange), this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.detonationSoundRange, this.type.distantDetonateSoundRange, this.field_71093_bK);
        }
        if (!this.field_70170_p.field_72995_K && this.type.explosionRadius > 0.1f && !this.type.pumpkinRaid) {
            if (this.thrower instanceof EntityPlayer) {
                new FlansModExplosion(this.field_70170_p, this, (EntityPlayer)this.thrower, this.type, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.explosionRadius, TeamsManager.explosions && this.type.explosionBreaksBlocks, this.type.explosionDamageVsLiving, this.type.explosionDamageVsPlayer, this.type.explosionDamageVsPlane, this.type.explosionDamageVsVehicle, this.type.smokeParticleCount, this.type.debrisParticleCount);
            } else {
                this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.explosionRadius, TeamsManager.explosions && this.type.explosionBreaksBlocks);
            }
        }
        if (!this.field_70170_p.field_72995_K && this.type.explosionRadius > 0.1f && this.type.pumpkinRaid) {
            this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.explosionRadius, true);
        }
        if (!this.field_70170_p.field_72995_K && this.type.fireRadius > 0.1f) {
            for (float i = -this.type.fireRadius; i < this.type.fireRadius; i += 1.0f) {
                for (float j = -this.type.fireRadius; j < this.type.fireRadius; j += 1.0f) {
                    for (float k = -this.type.fireRadius; k < this.type.fireRadius; k += 1.0f) {
                        int x = MathHelper.func_76128_c((double)((double)i + this.field_70165_t));
                        int y = MathHelper.func_76128_c((double)((double)j + this.field_70163_u));
                        int z = MathHelper.func_76128_c((double)((double)k + this.field_70161_v));
                        if (!(i * i + j * j + k * k <= this.type.fireRadius * this.type.fireRadius) || this.field_70170_p.func_147439_a(x, y, z) != Blocks.field_150350_a || !this.field_70146_Z.nextBoolean()) continue;
                        this.field_70170_p.func_147465_d(x, y, z, (Block)Blocks.field_150480_ab, 0, 3);
                    }
                }
            }
        }
        for (int i = 0; i < this.type.explodeParticles; ++i) {
            this.field_70170_p.func_72869_a(this.type.explodeParticleType, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70146_Z.nextGaussian(), this.field_70146_Z.nextGaussian(), this.field_70146_Z.nextGaussian());
        }
        if (!this.field_70170_p.field_72995_K && this.type.dropItemOnDetonate != null) {
            String itemName = this.type.dropItemOnDetonate;
            int damage = 0;
            if (itemName.contains(".")) {
                damage = Integer.parseInt(itemName.split("\\.")[1]);
                itemName = itemName.split("\\.")[0];
            }
            ItemStack dropStack = InfoType.getRecipeElement(itemName, damage);
            this.func_70099_a(dropStack, 1.0f);
        }
        if (this.type.smokeTime > 0) {
            this.smoking = true;
            this.smokeTime = this.type.smokeTime;
        } else if (!this.field_70170_p.field_72995_K) {
            this.func_70106_y();
        }
        if (this.type.smokerino) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 5, "smokeShell"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
        }
        if (this.type.flashBang && !this.field_70170_p.field_72995_K) {
            List list = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)this.type.smokeRadius, (double)this.type.smokeRadius, (double)this.type.smokeRadius));
            for (Object obj : list) {
                EntityLivingBase entity = (EntityLivingBase)obj;
                if (!(entity.func_70032_d((Entity)this) < (float)this.type.flashRange) || !this.type.flashDamageEnable) continue;
                if (this.type.flashEffects) {
                    entity.func_70690_d(new PotionEffect(this.type.flashEffectsID, this.type.flashEffectsDuration, this.type.flashEffectsLevel));
                }
                entity.func_70097_a(this.getGrenadeDamage(), this.type.flashDamage);
            }
            FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50, this.type.smokeParticleType), this.field_70165_t, this.field_70163_u, this.field_70161_v, 30.0f, this.field_71093_bK);
            if (this.type.flashSoundEnable) {
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.flashSoundRange, this.field_71093_bK, this.type.flashSound, true);
            }
            FlansMod.getPacketHandler().sendToAllAround(new PacketFlashBang(this.type.flashTime), this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.flashRange, this.field_71093_bK);
            this.func_70106_y();
        }
    }

    public void func_70056_a(double x, double y, double z, float yaw, float pitch, int i) {
    }

    public DamageSource getGrenadeDamage() {
        if (this.thrower instanceof EntityPlayer) {
            return new EntityDamageSourceFlans(this.type.shortName, this, (EntityPlayer)this.thrower, this.type, false, false).func_76349_b();
        }
        return new EntityDamageSourceIndirect(this.type.shortName, (Entity)this, (Entity)this.thrower).func_76349_b();
    }

    protected void func_70088_a() {
    }

    protected void func_70037_a(NBTTagCompound tags) {
        this.type = GrenadeType.getGrenade(tags.func_74779_i("Type"));
        if (this.type == null) {
            FlansMod.log("EntityGrenade.readEntityFromNBT() Error: GrenadeType is null (" + (Object)((Object)this) + ")");
            this.func_70106_y();
            return;
        }
        this.thrower = this.field_70170_p.func_72924_a(tags.func_74779_i("Thrower"));
        this.field_70177_z = tags.func_74760_g("RotationYaw");
        this.field_70125_A = tags.func_74760_g("RotationPitch");
        this.axes.setAngles(this.field_70177_z, this.field_70125_A, 0.0f);
    }

    protected void func_70014_b(NBTTagCompound tags) {
        if (this.type == null) {
            FlansMod.log("EntityGrenade.writeEntityToNBT() Error: GrenadeType is null (" + (Object)((Object)this) + ")");
            this.func_70106_y();
            return;
        }
        tags.func_74778_a("Type", this.type.shortName);
        if (this.thrower != null) {
            tags.func_74778_a("Thrower", this.thrower.func_70005_c_());
        }
        tags.func_74776_a("RotationYaw", this.axes.getYaw());
        tags.func_74776_a("RotationPitch", this.axes.getPitch());
    }

    public void writeSpawnData(ByteBuf data) {
        ByteBufUtils.writeUTF8String((ByteBuf)data, (String)this.type.shortName);
        data.writeInt(this.thrower == null ? 0 : this.thrower.func_145782_y());
        data.writeFloat(this.axes.getYaw());
        data.writeFloat(this.axes.getPitch());
    }

    public void readSpawnData(ByteBuf data) {
        this.type = GrenadeType.getGrenade(ByteBufUtils.readUTF8String((ByteBuf)data));
        this.thrower = (EntityLivingBase)this.field_70170_p.func_73045_a(data.readInt());
        this.func_70101_b(data.readFloat(), data.readFloat());
        this.field_70126_B = this.field_70177_z;
        this.field_70127_C = this.field_70125_A;
        this.axes.setAngles(this.field_70177_z, this.field_70125_A, 0.0f);
        if (this.type.spinWhenThrown) {
            this.angularVelocity = new Vector3f(0.0f, 0.0f, 10.0f);
        }
    }

    public boolean func_70027_ad() {
        return false;
    }

    public boolean func_70067_L() {
        return !this.field_70128_L && this.type.isDeployableBag;
    }

    public boolean func_130002_c(EntityPlayer player) {
        if (this.type.isDeployableBag && !this.field_70170_p.field_72995_K) {
            boolean used = false;
            if (this.type.healAmount > 0.0f && player.func_110143_aJ() < player.func_110138_aP()) {
                player.func_70691_i(this.type.healAmount);
                FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(player.field_70165_t, player.field_70163_u, player.field_70161_v, 5, "heart"), new NetworkRegistry.TargetPoint(player.field_71093_bK, player.field_70165_t, player.field_70163_u, player.field_70161_v, 50.0));
                used = true;
            }
            for (PotionEffect effect : this.type.potionEffects) {
                player.func_70690_d(new PotionEffect(effect));
                used = true;
            }
            if (this.type.numClips > 0 && player.func_71045_bC() != null && player.func_71045_bC().func_77973_b() instanceof ItemGun) {
                GunType gun = ((ItemGun)player.func_71045_bC().func_77973_b()).type;
                if (gun.ammo.size() > 0) {
                    ShootableType bulletToGive = gun.ammo.get(0);
                    int numToGive = Math.min(bulletToGive.maxStackSize, this.type.numClips * gun.getNumAmmoItemsInGun(player.func_71045_bC()));
                    if (player.field_71071_by.func_70441_a(new ItemStack(bulletToGive.item, numToGive))) {
                        used = true;
                    }
                }
            }
            if (used) {
                --this.numUsesRemaining;
                if (this.numUsesRemaining <= 0) {
                    this.func_70106_y();
                }
            }
        }
        return true;
    }
}

