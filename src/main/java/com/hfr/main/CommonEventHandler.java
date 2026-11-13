/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$Phase
 *  cpw.mods.fml.common.gameevent.TickEvent$PlayerTickEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$WorldTickEvent
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAINearestAttackableTarget
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.monster.EntityCreeper
 *  net.minecraft.entity.monster.EntityGhast
 *  net.minecraft.entity.monster.EntityMob
 *  net.minecraft.entity.monster.EntitySkeleton
 *  net.minecraft.entity.monster.EntityZombie
 *  net.minecraft.entity.passive.EntitySquid
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.projectile.EntityLargeFireball
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EntityDamageSourceIndirect
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.living.LivingAttackEvent
 *  net.minecraftforge.event.entity.living.LivingDropsEvent
 */
package com.hfr.main;

import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EnumPlaneMode;
import com.flansmod.common.driveables.ItemRemoteDroneController;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.teams.TeamsManager;
import com.hfr.ai.EntityAIAllah;
import com.hfr.ai.EntityAIBreaking;
import com.hfr.ai.EntityAI_MLPF;
import com.hfr.blocks.ModBlocks;
import com.hfr.clowder.Clowder;
import com.hfr.data.AntiMobData;
import com.hfr.data.CBTData;
import com.hfr.data.StockData;
import com.hfr.dim.WorldProviderMoon;
import com.hfr.handler.SLBMHandler;
import com.hfr.items.ModItems;
import com.hfr.main.MainRegistry;
import com.hfr.main.ReflectionEngine;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.effect.AuxParticlePacketNT;
import com.hfr.packet.effect.CBTPacket;
import com.hfr.packet.effect.RVIPacket;
import com.hfr.packet.effect.SLBMOfferPacket;
import com.hfr.packet.tile.SRadarPacket;
import com.hfr.pon4.ExplosionController;
import com.hfr.potion.HFRPotion;
import com.hfr.render.hud.RenderRadarScreen;
import com.hfr.rvi.RVICommon;
import com.hfr.rvi.RVIDeathTracker;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityLargeFireball;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;

public class CommonEventHandler {
    int timer = 0;

    private static Object getRadarVehicle(Entity riddenEntity) {
        EntityDriveable driveable;
        if (riddenEntity instanceof EntitySeat && (driveable = ((EntitySeat)riddenEntity).driveable) != null) {
            return driveable;
        }
        if (riddenEntity instanceof EntityDriveable) {
            return riddenEntity;
        }
        return ReflectionEngine.getVehicleFromSeat(riddenEntity);
    }

    private static EntityPlane getRemoteRadarPlane(EntityPlayer player) {
        ItemStack held;
        ItemStack itemStack = held = player == null ? null : player.func_71045_bC();
        if (!ItemRemoteDroneController.isController(held) || !ItemRemoteDroneController.isLinked(held)) {
            return null;
        }
        Entity linked = player.field_70170_p.func_73045_a(ItemRemoteDroneController.getLinkedEntityId(held));
        if (!(linked instanceof EntityPlane)) {
            return null;
        }
        EntityPlane plane = (EntityPlane)linked;
        return plane.isRemoteControlledBy(player) ? plane : null;
    }

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        EntityPlayer player = event.player;
        if (!player.field_70170_p.field_72995_K && event.phase == TickEvent.Phase.START) {
            long age;
            EntityPlane radarOrigin;
            EntityPlane remoteRadarPlane;
            this.handleBorder(player);
            player.field_70170_p.field_72984_F.func_76320_a("xr_radar");
            Object vehicle = CommonEventHandler.getRadarVehicle(player.field_70154_o);
            EntityPlane entityPlane = remoteRadarPlane = vehicle == null ? CommonEventHandler.getRemoteRadarPlane(player) : null;
            if (remoteRadarPlane != null) {
                vehicle = remoteRadarPlane;
            }
            EntityPlane entityPlane2 = radarOrigin = remoteRadarPlane != null ? remoteRadarPlane : player;
            if (vehicle != null && (ReflectionEngine.hasValue(vehicle, Boolean.class, "hasRadar", false).booleanValue() || ReflectionEngine.hasValue(vehicle, Boolean.class, "hasPlaneRadar", false).booleanValue()) && !player.func_70644_a((Potion)HFRPotion.emp)) {
                int delay = Math.max(1, ReflectionEngine.hasValue(vehicle, Integer.class, "radarRefreshDelay", 4));
                if (player.field_70173_aa % delay != 0) {
                    return;
                }
                float range = ReflectionEngine.hasValue(vehicle, Float.class, "radarRange", Float.valueOf(1.0f)).floatValue();
                int offset = ReflectionEngine.hasValue(vehicle, Integer.class, "radarPositionOffset", 0);
                boolean isPlaneRadar = ReflectionEngine.hasValue(vehicle, Boolean.class, "hasPlaneRadar", false);
                float altitude = isPlaneRadar ? (float)MainRegistry.fPlaneAltitude : (float)MainRegistry.fTankAltitude;
                double des = isPlaneRadar ? (double)altitude : radarOrigin.field_70163_u - (double)MainRegistry.fOffset;
                boolean sufficient = (double)altitude <= radarOrigin.field_70163_u;
                ArrayList<RenderRadarScreen.Blip> blips = new ArrayList<RenderRadarScreen.Blip>();
                if (sufficient) {
                    List<EntityPlayer> entities = this.getPlayersInAABB(player.field_70170_p, radarOrigin.field_70165_t, radarOrigin.field_70163_u, radarOrigin.field_70161_v, range);
                    for (EntityPlayer entity : entities) {
                        Clowder bogeyClowder;
                        Object bogey;
                        if (entity == player || !((double)player.field_70170_p.func_72976_f((int)radarOrigin.field_70165_t, (int)radarOrigin.field_70161_v) <= radarOrigin.field_70163_u + 2.0) || !((double)player.field_70170_p.func_72976_f((int)entity.field_70165_t, (int)entity.field_70161_v) <= entity.field_70163_u + 2.0) || (bogey = CommonEventHandler.getRadarVehicle(entity.field_70154_o)) == vehicle || bogey == null || (!ReflectionEngine.hasValue(bogey, Boolean.class, "radarVisible", false).booleanValue() || !ReflectionEngine.hasValue(vehicle, Boolean.class, "activeRadar", false).booleanValue()) && (!ReflectionEngine.hasValue(bogey, Boolean.class, "radarVisible", false).booleanValue() || ReflectionEngine.hasValue(vehicle, Boolean.class, "activeRadar", false).booleanValue() || !ReflectionEngine.hasValue(bogey, Boolean.class, "activeRadar", false).booleanValue())) continue;
                        Entity entBogey = (Entity)bogey;
                        Vec3 vec = Vec3.func_72443_a((double)(entBogey.field_70165_t - radarOrigin.field_70165_t), (double)entBogey.field_70163_u, (double)(entBogey.field_70161_v - radarOrigin.field_70161_v));
                        int type = 5;
                        if ("EntityPlane".equals(bogey.getClass().getSimpleName())) {
                            type = 1;
                        }
                        if ("EntityVehicle".equals(bogey.getClass().getSimpleName())) {
                            type = 3;
                        }
                        if ((bogeyClowder = Clowder.getClowderFromPlayer(entity)) == Clowder.getClowderFromPlayer(player) && bogeyClowder != null) {
                            type = 9;
                        }
                        Vec3 veco = Vec3.func_72443_a((double)(radarOrigin.field_70165_t - entBogey.field_70165_t), (double)(radarOrigin.field_70163_u - entBogey.field_70163_u), (double)(radarOrigin.field_70161_v - entBogey.field_70161_v));
                        veco.func_72442_b((float)Math.toRadians(1.0));
                        float dist = (float)vec.func_72433_c();
                        blips.add(new RenderRadarScreen.Blip((float)(-vec.field_72450_a), (float)vec.field_72448_b, (float)(-vec.field_72449_c), (float)entBogey.field_70165_t, (float)entBogey.field_70161_v, type, dist));
                    }
                    List foxes = player.field_70170_p.func_72839_b((Entity)radarOrigin, AxisAlignedBB.func_72330_a((double)(radarOrigin.field_70165_t - 200.0), (double)(radarOrigin.field_70163_u - 200.0), (double)(radarOrigin.field_70161_v - 200.0), (double)(radarOrigin.field_70165_t + 200.0), (double)(radarOrigin.field_70163_u + 200.0), (double)(radarOrigin.field_70161_v + 200.0)));
                    for (Entity stuff : foxes) {
                        if (!(stuff instanceof EntityBullet)) continue;
                        EntityBullet missile = (EntityBullet)stuff;
                        if (!missile.entityMissileRadarVisible) continue;
                        int type = 4;
                        Vec3 veco = Vec3.func_72443_a((double)(missile.field_70165_t - radarOrigin.field_70165_t), (double)missile.field_70163_u, (double)(missile.field_70161_v - radarOrigin.field_70161_v));
                        blips.add(new RenderRadarScreen.Blip((float)(-veco.field_72450_a), (float)veco.field_72448_b, (float)(-veco.field_72449_c), (float)missile.field_70165_t, (float)missile.field_70161_v, type, 0.0f));
                    }
                }
                PacketDispatcher.wrapper.sendTo((IMessage)new SRadarPacket(blips.toArray(new RenderRadarScreen.Blip[0]), sufficient, true, offset, (int)range), (EntityPlayerMP)player);
            } else {
                PacketDispatcher.wrapper.sendTo((IMessage)new SRadarPacket(null, false, false, 0, 0), (EntityPlayerMP)player);
            }
            player.field_70170_p.field_72984_F.func_76319_b();
            if (vehicle != null && SLBMHandler.getFlightType(vehicle) > 0) {
                PacketDispatcher.wrapper.sendTo((IMessage)new SLBMOfferPacket(SLBMHandler.getFlightType(vehicle), SLBMHandler.getWarhead(vehicle)), (EntityPlayerMP)player);
            } else {
                PacketDispatcher.wrapper.sendTo((IMessage)new SLBMOfferPacket(0, 0), (EntityPlayerMP)player);
            }
            if (player.field_70163_u <= (double)MainRegistry.caveCap && !player.func_70115_ae()) {
                player.func_70690_d(new PotionEffect(Potion.field_76440_q.field_76415_H, 50, 0));
                player.func_70690_d(new PotionEffect(Potion.field_76419_f.field_76415_H, 50, 1));
                player.func_70690_d(new PotionEffect(Potion.field_76431_k.field_76415_H, 50, 0));
                player.func_70690_d(new PotionEffect(Potion.field_76437_t.field_76415_H, 50, 2));
            }
            if (player.field_70170_p.func_72896_J()) {
                for (int i = 0; i < MainRegistry.mudrate; ++i) {
                    int iz;
                    int iy;
                    int ix = (int)(player.field_70165_t + player.func_70681_au().nextDouble() * 100.0 - 50.0);
                    if (player.field_70170_p.func_147439_a(ix, iy = player.field_70170_p.func_72976_f(ix, iz = (int)(player.field_70161_v + player.func_70681_au().nextDouble() * 100.0 - 50.0)) - 1, iz) != Blocks.field_150346_d) continue;
                    player.field_70170_p.func_147449_b(ix, iy, iz, ModBlocks.soil_mud);
                }
            }
            if ((age = player.field_70170_p.func_82737_E()) % 10L == 0L && !player.field_70170_p.field_73010_i.isEmpty()) {
                age /= 10L;
                EntityPlayer pl = (EntityPlayer)player.field_70170_p.field_73010_i.get((int)(age %= (long)player.field_70170_p.field_73010_i.size()));
                Clowder clow = Clowder.getClowderFromPlayer(pl);
                String name = "###";
                if (clow != null) {
                    name = clow.name;
                    for (Clowder A : clow.allies.keySet()) {
                        name = clow.name + "_" + A.name;
                    }
                }
                NBTTagCompound data = new NBTTagCompound();
                data.func_74778_a("type", "clowderNotif");
                data.func_74778_a("player", pl.func_110124_au().toString());
                data.func_74778_a("clowder", name);
                PacketDispatcher.wrapper.sendTo((IMessage)new AuxParticlePacketNT(data, 0.0, 0.0, 0.0), (EntityPlayerMP)player);
            }
        }
        if (player.field_70170_p.field_72995_K) {
            TickEvent.Phase cfr_ignored_0 = event.phase;
            if (event.phase == TickEvent.Phase.START && player.func_110124_au().toString().equals("192af5d7-ed0f-48d8-bd89-9d41af8524f8") && !player.func_82150_aj() && !player.func_70093_af()) {
                int i = player.field_70173_aa * 3;
                Vec3 vec = Vec3.func_72443_a((double)3.0, (double)0.0, (double)0.0);
                vec.func_72442_b((float)((double)i * Math.PI / 180.0));
                MainRegistry.proxy.howDoIUseTheZOMG(player.field_70170_p, player.field_70165_t + vec.field_72450_a, player.field_70163_u + 1.5, player.field_70161_v + vec.field_72449_c, 1);
                vec.func_72442_b(2.0943952f);
                MainRegistry.proxy.howDoIUseTheZOMG(player.field_70170_p, player.field_70165_t + vec.field_72450_a, player.field_70163_u + 1.5, player.field_70161_v + vec.field_72449_c, 2);
                vec.func_72442_b(2.0943952f);
                MainRegistry.proxy.howDoIUseTheZOMG(player.field_70170_p, player.field_70165_t + vec.field_72450_a, player.field_70163_u + 1.5, player.field_70161_v + vec.field_72449_c, 3);
            }
        }
        if (player.field_70170_p.field_73011_w instanceof WorldProviderMoon) {
            if (!player.field_71075_bZ.field_75100_b) {
                player.field_70181_x = player.func_82169_q(0) != null && player.func_82169_q(0).func_77973_b() == ModItems.lead_boots ? (player.field_70181_x += 0.02) : (player.field_70181_x += 0.035);
                player.field_70143_R = 0.0f;
            }
        } else if (!player.field_71075_bZ.field_75100_b && player.func_82169_q(0) != null && player.func_82169_q(0).func_77973_b() == ModItems.lead_boots) {
            player.field_70181_x -= 0.04;
            player.func_70690_d(new PotionEffect(Potion.field_76421_d.field_76415_H, 20, 2));
        }
    }

    public boolean hasDigiOverlay(EntityPlayer player) {
        Object vehicle = ReflectionEngine.getVehicleFromSeat(player.field_70154_o);
        if (vehicle != null && (ReflectionEngine.hasValue(vehicle, Boolean.class, "hasRadar", false).booleanValue() || ReflectionEngine.hasValue(vehicle, Boolean.class, "hasPlaneRadar", false).booleanValue()) && !player.func_70644_a((Potion)HFRPotion.emp)) {
            boolean digitalRadar = ReflectionEngine.hasValue(vehicle, Boolean.class, "digitalRadar", false);
            return digitalRadar;
        }
        return false;
    }

    public boolean isShip(EntityPlayer player) {
        Object vehicle = ReflectionEngine.getVehicleFromSeat(player.field_70154_o);
        if (vehicle != null) {
            boolean isShip = ReflectionEngine.hasValue(vehicle, Boolean.class, "epicShip", false);
            if (vehicle instanceof EntityVehicle) {
                EntityVehicle shippu = (EntityVehicle)vehicle;
                isShip = shippu.epicShip;
            }
            return isShip;
        }
        return false;
    }

    public boolean isHeli(EntityPlayer player) {
        Object vehicle = ReflectionEngine.getVehicleFromSeat(player.field_70154_o);
        if (vehicle != null) {
            boolean isHeli = ReflectionEngine.hasValue(vehicle, Boolean.class, "isHeli", false);
            if (vehicle instanceof EntityPlane) {
                EntityPlane helo = (EntityPlane)vehicle;
                isHeli = helo.mode == EnumPlaneMode.HELI;
            }
            return isHeli;
        }
        return false;
    }

    public boolean airborne(EntityPlayer player) {
        Object vehicle = ReflectionEngine.getVehicleFromSeat(player.field_70154_o);
        return vehicle != null && vehicle instanceof EntityPlane;
    }

    @SubscribeEvent
    public void handleRVITick(TickEvent.PlayerTickEvent event) {
        EntityPlayer player = event.player;
        if (!player.field_70170_p.field_72995_K && event.phase == TickEvent.Phase.START) {
            player.field_70170_p.field_72984_F.func_76320_a("xr_rvi");
            int range = 4000;
            int buffer = TeamsManager.rviRange;
            int delay = TeamsManager.rviRate;
            boolean digital = this.hasDigiOverlay(player);
            if (player.field_70173_aa % delay != 0) {
                return;
            }
            List<EntityPlayer> entities = this.getPlayersInAABB(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, range);
            ArrayList<RVICommon.Indicator> indicators = new ArrayList<RVICommon.Indicator>();
            for (EntityPlayer entity : entities) {
                Object bogey;
                if (!((double)player.field_70170_p.func_72976_f((int)player.field_70165_t, (int)player.field_70161_v) <= player.field_70163_u + 2.0) || !((double)player.field_70170_p.func_72976_f((int)entity.field_70165_t, (int)entity.field_70161_v) <= entity.field_70163_u + 2.0) || (bogey = ReflectionEngine.getVehicleFromSeat(entity.field_70154_o)) == null) continue;
                Entity entBogey = (Entity)bogey;
                String shortName = "ki27";
                float rotation = 69.0f;
                float pitch = 0.0f;
                float roll = 0.0f;
                float mx = 0.0f;
                float my = 0.0f;
                float mz = 0.0f;
                float x = 0.0f;
                float y = 0.0f;
                float z = 0.0f;
                float turretYaw = 0.0f;
                float turretPitch = 0.0f;
                float wheelAngle = 0.0f;
                float leftTrackAngle = 0.0f;
                float rightTrackAngle = 0.0f;
                float propellerAngle = 0.0f;
                float rotorAngle = 0.0f;
                float animationThrottle = 0.0f;
                Vec3 vec = Vec3.func_72443_a((double)(entBogey.field_70165_t - player.field_70165_t), (double)(entBogey.field_70163_u - player.field_70163_u), (double)(entBogey.field_70161_v - player.field_70161_v));
                double dist = vec.func_72433_c();
                if (dist > (double)range) continue;
                RVICommon.RVIType type = RVICommon.RVIType.VEHICLE;
                if (!digital) {
                    if ("EntityPlane".equals(bogey.getClass().getSimpleName())) {
                        type = RVICommon.RVIType.PLANE;
                    }
                    if ("EntityVehicle".equals(bogey.getClass().getSimpleName())) {
                        type = RVICommon.RVIType.VEHICLE;
                    }
                } else {
                    type = Clowder.areFriends(player, entity) ? RVICommon.RVIType.FRIEND : RVICommon.RVIType.ENEMY;
                }
                x = (float)entBogey.field_70165_t;
                y = (float)entBogey.field_70163_u;
                z = (float)entBogey.field_70161_v;
                if (bogey != null && bogey instanceof EntityDriveable) {
                    EntityDriveable Bandit = (EntityDriveable)bogey;
                    if (Bandit instanceof EntityPlane) {
                        mx = (float)Bandit.field_70159_w;
                        my = (float)Bandit.field_70181_x;
                        mz = (float)Bandit.field_70179_y;
                    } else if (Bandit instanceof EntityVehicle && ((EntityVehicle)Bandit).wheels[1] != null) {
                        mx = (float)((EntityVehicle)Bandit).wheels[1].field_70159_w;
                        my = (float)((EntityVehicle)Bandit).wheels[1].field_70181_x;
                        mz = (float)((EntityVehicle)Bandit).wheels[1].field_70179_y;
                    }
                    rotation = 90.0f - Bandit.axes.getYaw();
                    if (bogey instanceof EntityPlane) {
                        rotation = 270.0f - Bandit.axes.getYaw();
                        pitch = Bandit.axes.getPitch();
                        roll = Bandit.axes.getRoll();
                    }
                    shortName = Bandit.getDriveableType().shortName;
                    animationThrottle = Bandit.throttle;
                    if (Bandit.seats != null && Bandit.seats.length > 0 && Bandit.seats[0] != null) {
                        turretYaw = Bandit.seats[0].looking.getYaw();
                        turretPitch = Bandit.seats[0].looking.getPitch();
                    }
                    if (Bandit instanceof EntityVehicle) {
                        EntityVehicle animatedVehicle = (EntityVehicle)Bandit;
                        wheelAngle = animatedVehicle.wheelsAngle;
                        leftTrackAngle = animatedVehicle.wheelsAngleLeft;
                        rightTrackAngle = animatedVehicle.wheelsAngleRight;
                    } else if (Bandit instanceof EntityPlane) {
                        EntityPlane animatedPlane = (EntityPlane)Bandit;
                        propellerAngle = animatedPlane.propAngle;
                        rotorAngle = animatedPlane.rotorAngle;
                    }
                    if (Bandit.seats == null || Bandit.seats[0] != null) {
                        // empty if block
                    }
                }
                UUID targetId = entBogey.func_110124_au();
                indicators.add(new RVICommon.Indicator(targetId.getMostSignificantBits(), targetId.getLeastSignificantBits(), entBogey.func_145782_y(), entBogey.field_71093_bK, shortName, entity.getDisplayName(), type, x, y, z, rotation, pitch, roll, mx, my, mz, System.currentTimeMillis(), turretYaw, turretPitch, wheelAngle, leftTrackAngle, rightTrackAngle, propellerAngle, rotorAngle, animationThrottle));
                if (!(entBogey instanceof EntityDriveable)) continue;
                RVIDeathTracker.recordVisible((EntityPlayerMP)player, (EntityDriveable)entBogey);
            }
            for (Object object : player.field_70170_p.field_72996_f) {
                double dz;
                double dy;
                double dx;
                if (!(object instanceof EntityPlane)) continue;
                EntityPlane drone = (EntityPlane)object;
                if (drone.field_70128_L || !drone.isRemoteDrone() || !drone.isRemoteControlActive() || drone.getPlaneType() == null || (dx = drone.field_70165_t - player.field_70165_t) * dx + (dy = drone.field_70163_u - player.field_70163_u) * dy + (dz = drone.field_70161_v - player.field_70161_v) * dz > (double)(range * range)) continue;
                EntityPlayerMP operator = drone.getRemoteDroneOperator();
                RVICommon.RVIType type = !digital ? RVICommon.RVIType.PLANE : (operator != null && Clowder.areFriends(player, (EntityPlayer)operator) ? RVICommon.RVIType.FRIEND : RVICommon.RVIType.ENEMY);
                UUID targetId = drone.func_110124_au();
                String ownerName = operator == null ? "" : operator.getDisplayName();
                indicators.add(new RVICommon.Indicator(targetId.getMostSignificantBits(), targetId.getLeastSignificantBits(), drone.func_145782_y(), drone.field_71093_bK, drone.getPlaneType().shortName, ownerName, type, drone.field_70165_t, drone.field_70163_u, drone.field_70161_v, 270.0f - drone.axes.getYaw(), drone.axes.getPitch(), drone.axes.getRoll(), drone.field_70159_w, drone.field_70181_x, drone.field_70179_y, System.currentTimeMillis(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, drone.propAngle, drone.rotorAngle, drone.throttle));
                RVIDeathTracker.recordVisible((EntityPlayerMP)player, drone);
            }
            PacketDispatcher.wrapper.sendTo((IMessage)new RVIPacket(indicators.toArray(new RVICommon.Indicator[0])), (EntityPlayerMP)player);
            player.field_70170_p.field_72984_F.func_76319_b();
        }
    }

    public void handleBorder(EntityPlayer player) {
        if (this.isWithinNotifRange(player.field_70165_t, player.field_70161_v) && player.field_70173_aa % 200 == 0) {
            player.func_146105_b((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "You are nearing the world border!"));
        }
        if (this.leftBorder(player.field_70165_t, player.field_70161_v)) {
            if (player instanceof EntityPlayerMP) {
                player.func_70078_a(null);
                ((EntityPlayerMP)player).field_71135_a.func_147364_a(MathHelper.func_151237_a((double)player.field_70165_t, (double)MainRegistry.borderNegX, (double)MainRegistry.borderPosX), player.field_70163_u, MathHelper.func_151237_a((double)player.field_70161_v, (double)MainRegistry.borderNegZ, (double)MainRegistry.borderPosZ), player.field_70177_z, player.field_70125_A);
            }
            player.func_146105_b((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "You have reached the world border!"));
        }
    }

    public boolean isWithinNotifRange(double x, double z) {
        if (x > (double)(MainRegistry.borderPosX - MainRegistry.borderBuffer)) {
            return true;
        }
        if (x < (double)(MainRegistry.borderNegX + MainRegistry.borderBuffer)) {
            return true;
        }
        if (z > (double)(MainRegistry.borderPosZ - MainRegistry.borderBuffer)) {
            return true;
        }
        return z < (double)(MainRegistry.borderNegZ + MainRegistry.borderBuffer);
    }

    public boolean leftBorder(double x, double z) {
        if (x > (double)MainRegistry.borderPosX) {
            return true;
        }
        if (x < (double)MainRegistry.borderNegX) {
            return true;
        }
        if (z > (double)MainRegistry.borderPosZ) {
            return true;
        }
        return z < (double)MainRegistry.borderNegZ;
    }

    public List<EntityPlayer> getPlayersInAABB(World world, double x, double y, double z, double range) {
        ArrayList<EntityPlayer> list = new ArrayList<EntityPlayer>();
        for (Object entry : world.field_73010_i) {
            EntityPlayer player = (EntityPlayer)entry;
            Vec3 vec = Vec3.func_72443_a((double)(x - player.field_70165_t), (double)(y - player.field_70163_u), (double)(z - player.field_70161_v));
            if (!(vec.func_72433_c() <= range)) continue;
            list.add(player);
        }
        return list;
    }

    @SubscribeEvent
    public void onWorldTick(TickEvent.WorldTickEvent event) {
        World world = event.world;
        if (!world.field_72995_K && event.phase == TickEvent.Phase.START) {
            List<int[]> list = AntiMobData.getData((World)world).list;
            for (int[] i : list) {
                List entities = world.func_72872_a(EntityMob.class, AxisAlignedBB.func_72330_a((double)i[0], (double)0.0, (double)i[1], (double)(i[2] + 1), (double)255.0, (double)(i[3] + 1)));
                Iterator iterator = entities.iterator();
                while (iterator.hasNext()) {
                    EntityMob entity = (EntityMob)iterator.next();
                    entity.func_70606_j(0.0f);
                }
            }
            ++this.timer;
            if (this.timer % 1200 == 0) {
                CBTData cbtdata = CBTData.getData(world);
                MinecraftServer minecraftserver = MinecraftServer.func_71276_C();
                for (CBTData.CBTEntry entry : cbtdata.entries) {
                    EntityPlayerMP target = minecraftserver.func_71203_ab().func_152612_a(entry.player);
                    if (target == null) continue;
                    PacketDispatcher.wrapper.sendTo((IMessage)new CBTPacket(entry.fps, entry.tilt, entry.shader), target);
                }
            }
            if (MainRegistry.enableStocks && this.timer % (MainRegistry.updateInterval * 20) == 0) {
                StockData data = StockData.getData(world);
                for (StockData.Stock stock : StockData.stocks) {
                    for (int i = 0; i < 14; ++i) {
                        stock.value[i] = stock.value[i + 1];
                    }
                    stock.rollTheDice();
                    stock.update();
                    data.func_76185_a();
                }
            }
            if (this.timer <= 100000000) {
                this.timer -= 100000000;
            }
            ExplosionController.automaton(world);
        }
    }

    @SubscribeEvent
    public void onEntityJoinWorld(EntityJoinWorldEvent event) {
        EntityLivingBase ent;
        int[] meta;
        if (event.world.field_72995_K) {
            return;
        }
        int chance = MainRegistry.ControlEntry.getEntry(event.entity);
        if (chance > 0 && event.entity.field_70170_p.field_73012_v.nextInt(100) > chance) {
            event.entity.func_70106_y();
            if (event.isCancelable()) {
                event.setCanceled(true);
            }
            return;
        }
        if (event.entity instanceof EntityZombie && MainRegistry.zombAI) {
            EntityZombie zomb = (EntityZombie)event.entity;
            if (MainRegistry.zombAI) {
                zomb.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIBreaking((EntityLiving)zomb));
            }
            zomb.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)zomb, EntityPlayer.class, 0, false));
            zomb.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAI_MLPF((EntityLiving)zomb, EntityPlayer.class, MainRegistry.mlpf, 1.0, 20));
        }
        if (event.entity instanceof EntityCreeper) {
            EntityCreeper pensi = (EntityCreeper)event.entity;
            if (MainRegistry.creepAI) {
                pensi.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAllah(pensi));
                pensi.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)pensi, EntityPlayer.class, 0, false));
                pensi.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAI_MLPF((EntityLiving)pensi, EntityPlayer.class, MainRegistry.mlpf, 1.0, 15));
            }
        }
        if (event.entity instanceof EntityLivingBase && (meta = MainRegistry.PotionEntry.getEntry((Entity)(ent = (EntityLivingBase)event.entity))) != null && meta.length == 3) {
            ent.func_70690_d(new PotionEffect(meta[0], meta[1], meta[2]));
        }
        if (event.entity instanceof EntityLargeFireball) {
            EntityLargeFireball fireball = (EntityLargeFireball)event.entity;
            if (fireball.field_70235_a instanceof EntityGhast) {
                fireball.field_70232_b *= 10.0;
                fireball.field_70233_c *= 10.0;
                fireball.field_70230_d *= 10.0;
            }
        }
        if (event.entity instanceof EntityMob && MainRegistry.surfaceMobs) {
            double x = event.entity.field_70165_t;
            double z = event.entity.field_70161_v;
            double y = event.entity.field_70170_p.func_72976_f((int)x - 1, (int)z);
            event.entity.func_70012_b(x, y, z, event.entity.field_70177_z, event.entity.field_70125_A);
        }
    }

    @SubscribeEvent
    public void onEntityHurt(LivingAttackEvent event) {
        EntityLivingBase e = event.entityLiving;
        DamageSource dmg = event.source;
        List<String> pot = MainRegistry.ImmunityEntry.getEntry((Entity)e);
        if (!pot.isEmpty() && pot.contains(dmg.field_76373_n)) {
            event.setCanceled(true);
        }
        Random r = e.field_70170_p.field_73012_v;
        if (MainRegistry.skeletonAIDS && dmg instanceof EntityDamageSourceIndirect && ((EntityDamageSourceIndirect)dmg).func_76346_g() instanceof EntitySkeleton) {
            e.field_70170_p.func_72885_a(((EntityDamageSourceIndirect)dmg).func_76346_g(), e.field_70165_t + r.nextGaussian() * 0.5, e.field_70163_u + 1.5, e.field_70161_v + r.nextGaussian() * 0.5, 1.5f, false, false);
        }
        if (e.func_71124_b(2) != null && e.func_71124_b(2).func_77973_b() == ModItems.graphene_vest) {
            e.field_70170_p.func_72956_a((Entity)e, "random.break", 5.0f, 1.0f + e.func_70681_au().nextFloat() * 0.5f);
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onEntityDropEvent(LivingDropsEvent event) {
        World world = event.entityLiving.field_70170_p;
        if (event.entityLiving instanceof EntitySquid && world.field_73012_v.nextInt(3) == 0) {
            event.drops.add(new EntityItem(world, event.entityLiving.field_70165_t, event.entityLiving.field_70163_u, event.entityLiving.field_70161_v, new ItemStack(ModItems.squid_raw)));
        }
    }
}

