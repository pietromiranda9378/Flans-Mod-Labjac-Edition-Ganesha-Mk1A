/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.enchantment.EnchantmentProtection
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityTNTPrimed
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.ChunkPosition
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.World
 *  net.minecraftforge.event.ForgeEventFactory
 */
package com.flansmod.common.guns;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityDriveableWreck;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EntityWheel;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.guns.EntityDamageSourceFlans;
import com.flansmod.common.guns.EntityGrenade;
import com.flansmod.common.guns.ItemGrenade;
import com.flansmod.common.network.PacketExplosion;
import com.flansmod.common.network.PacketHitMarker;
import com.flansmod.common.network.PacketParticle;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.teams.ItemTeamArmour;
import com.flansmod.common.types.InfoType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.ChunkPosition;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;

public class FlansModExplosion
extends Explosion {
    private static final int boomRadius = 16;
    private static final Random explosionRNG = new Random();
    private HashMap<EntityPlayer, Vec3> playerLocations = new HashMap();
    private World worldObj;
    public InfoType type;
    public EntityPlayer player;
    private float radius;
    private final float damageVsLiving;
    private final float damageVsPlayer;
    private final float damageVsPlane;
    private final float damageVsVehicle;
    public boolean breakBlocks;

    public FlansModExplosion(World w, Entity e, EntityPlayer p, InfoType t, double x, double y, double z, float r, boolean breakBlocks, float damageLiving, float damagePlayer, float damagePlane, float damageVehicle, int smokeCount, int debrisCount) {
        super(w, e, x, y, z, r);
        this.radius = r;
        this.worldObj = w;
        this.type = t;
        this.player = p;
        this.field_77286_a = false;
        this.field_82755_b = breakBlocks;
        this.breakBlocks = breakBlocks;
        this.damageVsPlayer = damagePlayer;
        this.damageVsLiving = damageLiving;
        this.damageVsPlane = damagePlane;
        this.damageVsVehicle = damageVehicle;
        this.func_77278_a();
        this.func_77279_a(true);
        this.spawnParticle(smokeCount, debrisCount);
        if (!this.worldObj.field_72995_K) {
            for (Object playerEntity : this.worldObj.field_73010_i) {
                EntityPlayerMP entityplayer;
                if (!(playerEntity instanceof EntityPlayerMP) || !((entityplayer = (EntityPlayerMP)playerEntity).func_70092_e(x, y, z) < 4096.0)) continue;
                FlansMod.getPacketHandler().sendTo(new PacketExplosion(x, y, z, r), entityplayer);
            }
        }
    }

    public void func_77278_a() {
        double d2;
        double d1;
        double d0;
        int k;
        int j;
        int i;
        float f = this.field_77280_f;
        HashSet<ChunkPosition> hashset = new HashSet<ChunkPosition>();
        for (i = 0; i < 16; ++i) {
            for (j = 0; j < 16; ++j) {
                for (k = 0; k < 16; ++k) {
                    if (i != 0 && i != 15 && j != 0 && j != 15 && k != 0 && k != 15) continue;
                    double d3 = (float)i / 15.0f * 2.0f - 1.0f;
                    double d4 = (float)j / 15.0f * 2.0f - 1.0f;
                    double d5 = (float)k / 15.0f * 2.0f - 1.0f;
                    double d6 = Math.sqrt(d3 * d3 + d4 * d4 + d5 * d5);
                    d3 /= d6;
                    d4 /= d6;
                    d5 /= d6;
                    d0 = this.field_77284_b;
                    d1 = this.field_77285_c;
                    d2 = this.field_77282_d;
                    float f2 = 0.3f;
                    for (float f1 = this.field_77280_f * (0.7f + this.worldObj.field_73012_v.nextFloat() * 0.6f); f1 > 0.0f; f1 -= f2 * 0.75f) {
                        int l = MathHelper.func_76128_c((double)d0);
                        int i1 = MathHelper.func_76128_c((double)d1);
                        int j1 = MathHelper.func_76128_c((double)d2);
                        Block block = this.worldObj.func_147439_a(l, i1, j1);
                        float f3 = this.field_77283_e != null ? this.field_77283_e.func_145772_a((Explosion)this, this.worldObj, l, i1, j1, block) : block.getExplosionResistance(this.field_77283_e, this.worldObj, l, i1, j1, this.field_77284_b, this.field_77285_c, this.field_77282_d);
                        if (f1 > 0.0f && (this.field_77283_e == null || this.field_77283_e.func_145774_a((Explosion)this, this.worldObj, l, i1, j1, block, f1 -= (f3 + 0.3f) * f2))) {
                            hashset.add(new ChunkPosition(l, i1, j1));
                        }
                        d0 += d3 * (double)f2;
                        d1 += d4 * (double)f2;
                        d2 += d5 * (double)f2;
                    }
                }
            }
        }
        this.field_77281_g.addAll(hashset);
        this.field_77280_f *= 2.0f;
        i = MathHelper.func_76128_c((double)(this.field_77284_b - (double)this.field_77280_f - 1.0));
        j = MathHelper.func_76128_c((double)(this.field_77284_b + (double)this.field_77280_f + 1.0));
        k = MathHelper.func_76128_c((double)(this.field_77285_c - (double)this.field_77280_f - 1.0));
        int l1 = MathHelper.func_76128_c((double)(this.field_77285_c + (double)this.field_77280_f + 1.0));
        int i2 = MathHelper.func_76128_c((double)(this.field_77282_d - (double)this.field_77280_f - 1.0));
        int j2 = MathHelper.func_76128_c((double)(this.field_77282_d + (double)this.field_77280_f + 1.0));
        List list = this.worldObj.func_72839_b(this.field_77283_e, AxisAlignedBB.func_72330_a((double)i, (double)k, (double)i2, (double)j, (double)l1, (double)j2));
        Vec3 vec3 = Vec3.func_72443_a((double)this.field_77284_b, (double)this.field_77285_c, (double)this.field_77282_d);
        for (Object aList : list) {
            EntityDriveable vehicle;
            Entity entity = (Entity)aList;
            double d7 = entity.func_70011_f(this.field_77284_b, this.field_77285_c, this.field_77282_d) / (double)this.field_77280_f;
            if (!(d7 <= 1.0)) continue;
            d0 = entity.field_70165_t - this.field_77284_b;
            d1 = entity.field_70163_u + (double)entity.func_70047_e() - this.field_77285_c;
            double d8 = MathHelper.func_76133_a((double)(d0 * d0 + d1 * d1 + (d2 = entity.field_70161_v - this.field_77282_d) * d2));
            if (d8 == 0.0) {
                d8 = 1.0;
            }
            d0 /= d8;
            d1 /= d8;
            d2 /= d8;
            double d9 = this.getBlockDensity(vec3, entity.field_70121_D);
            double d10 = (1.0 - d7) * d9;
            EntityDriveable entityDriveable = null;
            float damage = (float)((d10 * d10 + d10) / 2.0 * 8.0 * (double)this.field_77280_f + 1.0);
            if (entity instanceof EntityPlayer) {
                EntityPlayer Victim = (EntityPlayer)entity;
                for (int n = 0; n < 5; ++n) {
                    ItemStack stackerino = ((EntityPlayer)entity).func_71124_b(n);
                    if (stackerino != null && stackerino.func_77973_b() instanceof ItemTeamArmour) {
                        float helmet = ((ItemTeamArmour)stackerino.func_77973_b()).type.headArmor;
                        float body = ((ItemTeamArmour)stackerino.func_77973_b()).type.bodyArmor;
                        float headRatio = 0.0f;
                        float bodyRatio = 0.0f;
                        if (helmet > 1.0f && helmet <= 50.0f) {
                            headRatio = helmet / 50.0f;
                        } else if (helmet > 50.0f) {
                            headRatio = 1.0f;
                        }
                        if (body > 1.0f && body <= 50.0f) {
                            bodyRatio = body / 50.0f;
                        } else if (body > 50.0f) {
                            bodyRatio = 1.0f;
                        }
                        damage *= this.damageVsPlayer * (float)((double)(1.0f - 0.5f * bodyRatio) - 0.4 * (double)headRatio);
                        continue;
                    }
                    damage *= this.damageVsPlayer;
                }
                if (damage > 88.0f) {
                    FlansMod.proxy.spawnParticle("flansmod.overkill", Victim.field_70165_t, Victim.field_70163_u - 4.0, Victim.field_70161_v, 0.0, 0.1f, 0.0);
                    PacketPlaySound.sendSoundPacket(Victim.field_70165_t, Victim.field_70163_u, Victim.field_70161_v, 15.0, Victim.field_71093_bK, "goreDeath", true);
                    ItemStack armStack = InfoType.getRecipeElement("goreArm", 1);
                    Item arm = armStack.func_77973_b();
                    ItemStack legStack = InfoType.getRecipeElement("goreLeg", 1);
                    Item leg = legStack.func_77973_b();
                    ItemStack headStack = InfoType.getRecipeElement("goreHead", 1);
                    Item head = headStack.func_77973_b();
                    if (leg != null && leg instanceof ItemGrenade && head != null && head instanceof ItemGrenade && arm != null && arm instanceof ItemGrenade && !Victim.field_71075_bZ.field_75098_d) {
                        EntityGrenade Arm = new EntityGrenade(Victim.field_70170_p, ((ItemGrenade)arm).type, (EntityLivingBase)Victim, null, 0.0f, 0.5f, 0.3f);
                        EntityGrenade Arm2 = new EntityGrenade(Victim.field_70170_p, ((ItemGrenade)arm).type, (EntityLivingBase)Victim, null, 0.0f, 0.5f, -0.3f);
                        EntityGrenade Leg = new EntityGrenade(Victim.field_70170_p, ((ItemGrenade)leg).type, (EntityLivingBase)Victim, null, 0.0f, -0.5f, 0.3f);
                        EntityGrenade Leg2 = new EntityGrenade(Victim.field_70170_p, ((ItemGrenade)leg).type, (EntityLivingBase)Victim, null, 0.0f, -0.5f, -0.3f);
                        EntityGrenade Head = new EntityGrenade(Victim.field_70170_p, ((ItemGrenade)head).type, (EntityLivingBase)Victim, null, 0.0f, 1.5f, 0.0f);
                        if (!Victim.field_70170_p.field_72995_K) {
                            Victim.field_70170_p.func_72838_d((Entity)Arm);
                            Victim.field_70170_p.func_72838_d((Entity)Arm2);
                            Victim.field_70170_p.func_72838_d((Entity)Leg);
                            Victim.field_70170_p.func_72838_d((Entity)Leg2);
                            Victim.field_70170_p.func_72838_d((Entity)Head);
                        }
                    }
                }
            } else if (entity instanceof EntityLivingBase) {
                damage *= this.damageVsLiving;
            } else if (entity instanceof EntityPlane) {
                EntityDriveable vehicle2 = (EntityDriveable)entity;
                damage *= this.damageVsPlane * vehicle2.getDriveableType().explosionResistance;
            } else if (entity instanceof EntityVehicle) {
                EntityDriveable vehicle3 = (EntityDriveable)entity;
                damage *= this.damageVsVehicle * vehicle3.getDriveableType().explosionResistance;
            } else if (entity instanceof EntityDriveableWreck) {
                damage *= this.damageVsVehicle;
            } else if (entity instanceof EntityWheel) {
                entityDriveable = ((EntityWheel)entity).vehicle;
            } else if (entity instanceof EntitySeat) {
                entityDriveable = ((EntitySeat)entity).driveable;
            }
            if (entityDriveable instanceof EntityPlane) {
                vehicle = entityDriveable;
                damage *= this.damageVsPlane * vehicle.getDriveableType().explosionResistance;
            }
            if (entityDriveable instanceof EntityVehicle) {
                vehicle = entityDriveable;
                damage *= this.damageVsVehicle * vehicle.getDriveableType().explosionResistance;
            }
            if (damage > 0.5f) {
                boolean b;
                boolean droneDriveableBlast;
                boolean bl = droneDriveableBlast = this.field_77283_e instanceof EntityPlane && ((EntityPlane)this.field_77283_e).isRemoteDrone() && entity instanceof EntityDriveable;
                if (this.player instanceof EntityPlayerMP && this.type != null) {
                    if (entity instanceof EntityDriveable) {
                        ((EntityDriveable)entity).recordVehicleKillAttribution((Entity)this.player, this.type, 0);
                    } else if (entityDriveable != null) {
                        entityDriveable.recordVehicleKillAttribution((Entity)this.player, this.type, 0);
                    }
                }
                DamageSource damageSource = this.player == null || this.type == null ? DamageSource.func_94539_a((Explosion)this) : new EntityDamageSourceFlans(this.type.shortName, entity, this.player, this.type, false, false);
                boolean bl2 = b = droneDriveableBlast ? ((EntityDriveable)entity).attackAllPartsFromExplosion(damageSource, damage) : entity.func_70097_a(damageSource, damage);
                if (b && !this.worldObj.field_72995_K && this.player instanceof EntityPlayerMP) {
                    FlansMod.getPacketHandler().sendTo(new PacketHitMarker(false, 0, true), (EntityPlayerMP)this.player);
                }
                float multiplier = 0.0f;
                if (entityDriveable != null && entityDriveable.getDriveableType() != null) {
                    multiplier = entityDriveable.getDriveableType().explosionPush;
                }
                if (entity instanceof EntityBullet) {
                    multiplier = 0.0f;
                }
                double d11 = EnchantmentProtection.func_92092_a((Entity)entity, (double)d10);
                entity.field_70159_w += (double)multiplier * d0 * d11;
                entity.field_70181_x += (double)multiplier * d1 * d11;
                entity.field_70179_y += (double)multiplier * d2 * d11;
            }
            if (!(entity instanceof EntityPlayer)) continue;
            this.playerLocations.put((EntityPlayer)entity, Vec3.func_72443_a((double)(d0 * d10), (double)(d1 * d10), (double)(d2 * d10)));
        }
        this.field_77280_f = f;
    }

    public void spawnParticle(int numSmoke, int numDebris) {
        float smokeRand;
        float mod = this.radius * 0.1f;
        for (int smoke = 0; smoke < numSmoke; ++smoke) {
            smokeRand = (float)Math.random();
            if ((double)smokeRand < 0.25) {
                FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.flare", this.field_77284_b, this.field_77285_c, this.field_77282_d, (float)Math.random() * mod, (float)Math.random() * mod, (float)Math.random() * mod), this.field_77284_b, this.field_77285_c, this.field_77282_d, 150.0f, this.worldObj.field_73011_w.field_76574_g);
                continue;
            }
            if ((double)smokeRand > 0.25 && (double)smokeRand < 0.5) {
                FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.flare", this.field_77284_b, this.field_77285_c, this.field_77282_d, (float)Math.random() * mod, (float)Math.random() * mod, -((float)Math.random()) * mod), this.field_77284_b, this.field_77285_c, this.field_77282_d, 150.0f, this.worldObj.field_73011_w.field_76574_g);
                continue;
            }
            if ((double)smokeRand > 0.5 && (double)smokeRand < 0.75) {
                FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.flare", this.field_77284_b, this.field_77285_c, this.field_77282_d, -((float)Math.random()) * mod, (float)Math.random() * mod, -((float)Math.random()) * mod), this.field_77284_b, this.field_77285_c, this.field_77282_d, 150.0f, this.worldObj.field_73011_w.field_76574_g);
                continue;
            }
            if (!((double)smokeRand > 0.75)) continue;
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.flare", this.field_77284_b, this.field_77285_c, this.field_77282_d, -((float)Math.random()) * mod, (float)Math.random() * mod, (float)Math.random() * mod), this.field_77284_b, this.field_77285_c, this.field_77282_d, 150.0f, this.worldObj.field_73011_w.field_76574_g);
        }
        for (int debris = 0; debris < numDebris; ++debris) {
            smokeRand = (float)Math.random();
            if ((double)smokeRand < 0.25) {
                FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.debris1", this.field_77284_b, this.field_77285_c, this.field_77282_d, (float)Math.random() * mod, (float)Math.random() * mod, (float)Math.random() * mod), this.field_77284_b, this.field_77285_c, this.field_77282_d, 150.0f, this.worldObj.field_73011_w.field_76574_g);
                continue;
            }
            if ((double)smokeRand > 0.25 && (double)smokeRand < 0.5) {
                FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.debris1", this.field_77284_b, this.field_77285_c, this.field_77282_d, (float)Math.random() * mod, (float)Math.random() * mod, -((float)Math.random()) * mod), this.field_77284_b, this.field_77285_c, this.field_77282_d, 150.0f, this.worldObj.field_73011_w.field_76574_g);
                continue;
            }
            if ((double)smokeRand > 0.5 && (double)smokeRand < 0.75) {
                FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.debris1", this.field_77284_b, this.field_77285_c, this.field_77282_d, -((float)Math.random()) * mod, (float)Math.random() * mod, (float)Math.random() * mod), this.field_77284_b, this.field_77285_c, this.field_77282_d, 150.0f, this.worldObj.field_73011_w.field_76574_g);
                continue;
            }
            if (!((double)smokeRand > 0.75)) continue;
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.debris1", this.field_77284_b, this.field_77285_c, this.field_77282_d, -((float)Math.random()) * mod, (float)Math.random() * mod, -((float)Math.random()) * mod), this.field_77284_b, this.field_77285_c, this.field_77282_d, 150.0f, this.worldObj.field_73011_w.field_76574_g);
        }
    }

    public float getBlockDensity(Vec3 p_72842_1_, AxisAlignedBB p_72842_2_) {
        double d0 = 1.0 / ((p_72842_2_.field_72336_d - p_72842_2_.field_72340_a) * 2.0 + 1.0);
        double d1 = 1.0 / ((p_72842_2_.field_72337_e - p_72842_2_.field_72338_b) * 2.0 + 1.0);
        double d2 = 1.0 / ((p_72842_2_.field_72334_f - p_72842_2_.field_72339_c) * 2.0 + 1.0);
        if (d0 >= 0.0 && d1 >= 0.0 && d2 >= 0.0) {
            int i = 0;
            int j = 0;
            float f = 0.0f;
            while (f <= 1.0f) {
                float f1 = 0.0f;
                while (f1 <= 1.0f) {
                    float f2 = 0.0f;
                    while (f2 <= 1.0f) {
                        double d3 = p_72842_2_.field_72340_a + (p_72842_2_.field_72336_d - p_72842_2_.field_72340_a) * (double)f;
                        double d4 = p_72842_2_.field_72338_b + (p_72842_2_.field_72337_e - p_72842_2_.field_72338_b) * (double)f1;
                        double d5 = p_72842_2_.field_72339_c + (p_72842_2_.field_72334_f - p_72842_2_.field_72339_c) * (double)f2;
                        if (this.worldObj.func_147447_a(Vec3.func_72443_a((double)d3, (double)d4, (double)d5), p_72842_1_, false, true, false) == null) {
                            ++i;
                        }
                        ++j;
                        f2 = (float)((double)f2 + d2);
                    }
                    f1 = (float)((double)f1 + d1);
                }
                f = (float)((double)f + d0);
            }
            return (float)i / (float)j;
        }
        return 0.0f;
    }

    public void func_77279_a(boolean par1) {
        this.worldObj.func_72908_a(this.field_77284_b, this.field_77285_c, this.field_77282_d, "random.explode", 4.0f, (1.0f + (this.worldObj.field_73012_v.nextFloat() - this.worldObj.field_73012_v.nextFloat()) * 0.2f) * 0.7f);
        if (!this.worldObj.field_72995_K && this.breakBlocks) {
            this.worldObj.func_72876_a((Entity)null, this.field_77284_b, this.field_77285_c, this.field_77282_d, this.radius, true);
        } else {
            ForgeEventFactory.onExplosionDetonate((World)this.worldObj, (Explosion)this, new ArrayList(), (double)this.radius);
        }
        if (!this.worldObj.field_72995_K && this.field_77286_a) {
            for (ChunkPosition chunkposition : this.field_77281_g) {
                int i = chunkposition.field_151329_a;
                int j = chunkposition.field_151327_b;
                int k = chunkposition.field_151328_c;
                Block block = this.worldObj.func_147439_a(i, j, k);
                Block blockBelow = this.worldObj.func_147439_a(i, j - 1, k);
                if (block != null || !blockBelow.func_149662_c() || explosionRNG.nextInt(3) != 0) continue;
                this.worldObj.func_147449_b(i, j, k, (Block)Blocks.field_150480_ab);
            }
        }
    }

    public Map func_77277_b() {
        return this.playerLocations;
    }

    public EntityLivingBase func_94613_c() {
        return this.field_77283_e == null ? null : (this.field_77283_e instanceof EntityTNTPrimed ? ((EntityTNTPrimed)this.field_77283_e).func_94083_c() : (this.field_77283_e instanceof EntityLivingBase ? (EntityLivingBase)this.field_77283_e : null));
    }

    public static void clientExplosion(World worldObj, float explosionSize, double explosionX, double explosionY, double explosionZ) {
        double d7;
        double d6;
        double d5;
        int k;
        int j;
        int i;
        ArrayList affectedBlockPositions = new ArrayList();
        Entity exploder = null;
        Explosion explosion = new Explosion(worldObj, exploder, explosionX, explosionY, explosionZ, explosionSize);
        if (explosionSize < 2.0f) {
            explosionX += (double)(explosionRNG.nextFloat() - 0.5f);
            explosionZ += (double)(explosionRNG.nextFloat() - 0.5f);
        }
        boolean isSmoking = true;
        float f = explosionSize;
        HashSet<ChunkPosition> hashset = new HashSet<ChunkPosition>();
        for (i = 0; i < 16; ++i) {
            for (j = 0; j < 16; ++j) {
                for (k = 0; k < 16; ++k) {
                    if (i != 0 && i != 15 && j != 0 && j != 15 && k != 0 && k != 15) continue;
                    double d0 = (float)i / 15.0f * 2.0f - 1.0f;
                    double d1 = (float)j / 15.0f * 2.0f - 1.0f;
                    double d2 = (float)k / 15.0f * 2.0f - 1.0f;
                    double d3 = Math.sqrt(d0 * d0 + d1 * d1 + d2 * d2);
                    d0 /= d3;
                    d1 /= d3;
                    d2 /= d3;
                    d5 = explosionX;
                    d6 = explosionY;
                    d7 = explosionZ;
                    float f2 = 0.3f;
                    for (float f1 = explosionSize * (0.7f + worldObj.field_73012_v.nextFloat() * 0.6f); f1 > 0.0f; f1 -= f2 * 0.75f) {
                        int j1 = MathHelper.func_76128_c((double)d5);
                        int k1 = MathHelper.func_76128_c((double)d6);
                        int l1 = MathHelper.func_76128_c((double)d7);
                        Block block = worldObj.func_147439_a(j1, k1, l1);
                        float f3 = 0.0f;
                        if ((f1 -= (f3 + 0.3f) * f2) > 0.0f) {
                            hashset.add(new ChunkPosition(j1, k1, l1));
                        }
                        d5 += d0 * (double)f2;
                        d6 += d1 * (double)f2;
                        d7 += d2 * (double)f2;
                    }
                }
            }
        }
        affectedBlockPositions.addAll(hashset);
        i = MathHelper.func_76128_c((double)(explosionX - (double)(explosionSize *= 2.0f) - 1.0));
        j = MathHelper.func_76128_c((double)(explosionX + (double)explosionSize + 1.0));
        k = MathHelper.func_76128_c((double)(explosionY - (double)explosionSize - 1.0));
        int i2 = MathHelper.func_76128_c((double)(explosionY + (double)explosionSize + 1.0));
        int l = MathHelper.func_76128_c((double)(explosionZ - (double)explosionSize - 1.0));
        int j2 = MathHelper.func_76128_c((double)(explosionZ + (double)explosionSize + 1.0));
        List list = worldObj.func_72839_b(exploder, AxisAlignedBB.func_72330_a((double)i, (double)k, (double)l, (double)j, (double)i2, (double)j2));
        Vec3 vec3 = Vec3.func_72443_a((double)explosionX, (double)explosionY, (double)explosionZ);
        for (int i1 = 0; i1 < list.size(); ++i1) {
            double d9;
            Entity entity = (Entity)list.get(i1);
            double d4 = entity.func_70011_f(explosionX, explosionY, explosionZ) / (double)explosionSize;
            if (!(d4 <= 1.0) || (d9 = (double)MathHelper.func_76133_a((double)((d5 = entity.field_70165_t - explosionX) * d5 + (d6 = entity.field_70163_u + (double)entity.func_70047_e() - explosionY) * d6 + (d7 = entity.field_70161_v - explosionZ) * d7))) == 0.0) continue;
            d5 /= d9;
            d6 /= d9;
            d7 /= d9;
            double d10 = worldObj.func_72842_a(vec3, entity.field_70121_D);
            double d11 = (1.0 - d4) * d10;
            entity.func_70097_a(DamageSource.func_94539_a((Explosion)explosion), (float)((int)((d11 * d11 + d11) / 2.0 * 8.0 * (double)explosionSize + 1.0)));
            double d8 = EnchantmentProtection.func_92092_a((Entity)entity, (double)d11);
            entity.field_70159_w += d5 * d8;
            entity.field_70181_x += d6 * d8;
            entity.field_70179_y += d7 * d8;
        }
        explosionSize = f;
        if (explosionSize >= 2.0f && isSmoking) {
            worldObj.func_72869_a("hugeexplosion", explosionX, explosionY, explosionZ, 1.0, 0.0, 0.0);
        } else {
            worldObj.func_72869_a("largeexplode", explosionX, explosionY, explosionZ, 1.0, 0.0, 0.0);
        }
        Iterator iterator = affectedBlockPositions.iterator();
        int cnt = 0;
        while (iterator.hasNext()) {
            ++cnt;
            ChunkPosition chunkposition = (ChunkPosition)iterator.next();
            int i3 = chunkposition.field_151329_a;
            int j3 = chunkposition.field_151327_b;
            int k2 = chunkposition.field_151328_c;
            Block block = worldObj.func_147439_a(i3, j3, k2);
            double d0 = (float)i3 + worldObj.field_73012_v.nextFloat();
            double d1 = (float)j3 + worldObj.field_73012_v.nextFloat();
            double d2 = (float)k2 + worldObj.field_73012_v.nextFloat();
            double d3 = d0 - explosionX;
            double d4 = d1 - explosionY;
            double d52 = d2 - explosionZ;
            double d62 = MathHelper.func_76133_a((double)(d3 * d3 + d4 * d4 + d52 * d52));
            d3 /= d62;
            d4 /= d62;
            d52 /= d62;
            double d72 = 0.5 / (d62 / (double)explosionSize + 0.1);
            d3 *= (d72 *= (double)(worldObj.field_73012_v.nextFloat() * worldObj.field_73012_v.nextFloat() + 0.3f));
            d4 *= d72;
            d52 *= d72;
            if (explosionSize <= 1.0f && cnt % 4 == 0 || explosionSize > 1.0f) {
                FlansMod.proxy.spawnParticle("explode", (d0 + explosionX * 1.0) / 2.0, (d1 + explosionY * 1.0) / 2.0, (d2 + explosionZ * 1.0) / 2.0, d3, d4, d52);
            }
            block = Blocks.field_150350_a;
            if (explosionSize <= 2.0f) {
                if (cnt % 8 == 0) {
                    block = FlansModExplosion.getNearBlock(worldObj, i3, j3, k2);
                }
            } else {
                block = FlansModExplosion.getNearBlock(worldObj, i3, j3, k2);
            }
            if (block == Blocks.field_150350_a) continue;
            float m = explosionSize;
            m = m <= 1.0f ? (m *= 2.0f) : (m *= 0.5f);
            String pname = "blockdust_" + Block.func_149682_b((Block)block) + "_" + worldObj.func_72805_g(i3, j3, k2);
            FlansMod.proxy.spawnParticle(pname, (d0 + explosionX * 1.0) / 2.0, (d1 + explosionY * 1.0) / 2.0, (d2 + explosionZ * 1.0) / 2.0, d3 * (double)m, d4 * (double)m, d52 * (double)m);
        }
    }

    public static Block getNearBlock(World w, int x, int y, int z) {
        int[][] offset = new int[][]{{0, -1, 0}, {1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}};
        for (int i = 0; i < offset.length; ++i) {
            Block block;
            if (y <= 1 && offset[i][1] != 0 || (block = w.func_147439_a(x + offset[i][0], y + offset[i][1], z + offset[i][2])) == Blocks.field_150350_a) continue;
            return block;
        }
        return Blocks.field_150350_a;
    }
}

