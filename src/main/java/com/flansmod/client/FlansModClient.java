/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 *  cpw.mods.fml.client.FMLClientHandler
 *  cpw.mods.fml.common.ObfuscationReflectionHelper
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.relauncher.ReflectionHelper
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.entity.AbstractClientPlayer
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.client.entity.EntityOtherPlayerMP
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.particle.EntityAuraFX
 *  net.minecraft.client.particle.EntityBlockDustFX
 *  net.minecraft.client.particle.EntityBreakingFX
 *  net.minecraft.client.particle.EntityBubbleFX
 *  net.minecraft.client.particle.EntityCloudFX
 *  net.minecraft.client.particle.EntityCritFX
 *  net.minecraft.client.particle.EntityDiggingFX
 *  net.minecraft.client.particle.EntityDropParticleFX
 *  net.minecraft.client.particle.EntityEnchantmentTableParticleFX
 *  net.minecraft.client.particle.EntityExplodeFX
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.client.particle.EntityFireworkSparkFX
 *  net.minecraft.client.particle.EntityFishWakeFX
 *  net.minecraft.client.particle.EntityFlameFX
 *  net.minecraft.client.particle.EntityFootStepFX
 *  net.minecraft.client.particle.EntityHeartFX
 *  net.minecraft.client.particle.EntityHugeExplodeFX
 *  net.minecraft.client.particle.EntityLargeExplodeFX
 *  net.minecraft.client.particle.EntityLavaFX
 *  net.minecraft.client.particle.EntityNoteFX
 *  net.minecraft.client.particle.EntityPortalFX
 *  net.minecraft.client.particle.EntityReddustFX
 *  net.minecraft.client.particle.EntitySmokeFX
 *  net.minecraft.client.particle.EntitySnowShovelFX
 *  net.minecraft.client.particle.EntitySpellParticleFX
 *  net.minecraft.client.particle.EntitySplashFX
 *  net.minecraft.client.particle.EntitySuspendFX
 *  net.minecraft.client.renderer.EntityRenderer
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.RenderPlayer
 *  net.minecraft.client.renderer.entity.RendererLivingEntity
 *  net.minecraft.client.shader.Shader
 *  net.minecraft.client.shader.ShaderGroup
 *  net.minecraft.client.shader.ShaderUniform
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraftforge.client.event.ClientChatReceivedEvent
 *  net.minecraftforge.client.event.RenderLivingEvent$Post
 *  net.minecraftforge.client.event.RenderLivingEvent$Pre
 *  net.minecraftforge.client.event.RenderPlayerEvent$Pre
 *  net.minecraftforge.client.event.RenderPlayerEvent$Specials$Post
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.common.config.Property
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client;

import com.flansmod.api.IControllable;
import com.flansmod.client.AimType;
import com.flansmod.client.ClientProxy;
import com.flansmod.client.EntityTurretTest;
import com.flansmod.client.FlanMouseButton;
import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.client.PictureInPictureEffect;
import com.flansmod.client.RemoteDroneClientControl;
import com.flansmod.client.ThermalTeamStrobe;
import com.flansmod.client.gui.GuiDriveableController;
import com.flansmod.client.gui.teams.GuiRankUpPopup;
import com.flansmod.client.gui.teams.GuiTeamScores;
import com.flansmod.client.model.GunAnimations;
import com.flansmod.client.model.GunCase;
import com.flansmod.client.model.GunSmoke;
import com.flansmod.client.particle.EntityAfterburn;
import com.flansmod.client.particle.EntityFMFlame;
import com.flansmod.client.particle.EntityFMNuke;
import com.flansmod.client.particle.EntityLocked;
import com.flansmod.client.particle.EntityNuFlash;
import com.flansmod.client.particle.EntityNuMuzzle;
import com.flansmod.client.particle.EntityNuSpark;
import com.flansmod.client.particle.EntityOverKill;
import com.flansmod.client.particle.EntityShellCasing;
import com.flansmod.client.particle.EntityShipSmoke;
import com.flansmod.client.particle.EntitySmallSmoke;
import com.flansmod.client.particle.EntitySmokeBurst;
import com.flansmod.client.particle.EntitySmokeShell;
import com.flansmod.client.particle.EntitySmokeShellChlorine;
import com.flansmod.client.particle.EntitySmokeShellMustard;
import com.flansmod.client.particle.EntityWaterSmoke;
import com.flansmod.client.particle.EntityWaterSmokeMini;
import com.flansmod.client.particle.Entityblood;
import com.flansmod.client.particle.EntityshipDeath;
import com.flansmod.client.particle.EntitytankDeath;
import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.IScope;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.network.PacketBlood;
import com.flansmod.common.network.PacketGunState;
import com.flansmod.common.network.PacketTeamInfo;
import com.flansmod.common.teams.ItemTeamArmour;
import com.flansmod.common.teams.Team;
import com.flansmod.common.types.InfoType;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.common.ObfuscationReflectionHelper;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.ReflectionHelper;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.io.File;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.particle.EntityAuraFX;
import net.minecraft.client.particle.EntityBlockDustFX;
import net.minecraft.client.particle.EntityBreakingFX;
import net.minecraft.client.particle.EntityBubbleFX;
import net.minecraft.client.particle.EntityCloudFX;
import net.minecraft.client.particle.EntityCritFX;
import net.minecraft.client.particle.EntityDiggingFX;
import net.minecraft.client.particle.EntityDropParticleFX;
import net.minecraft.client.particle.EntityEnchantmentTableParticleFX;
import net.minecraft.client.particle.EntityExplodeFX;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.EntityFireworkSparkFX;
import net.minecraft.client.particle.EntityFishWakeFX;
import net.minecraft.client.particle.EntityFlameFX;
import net.minecraft.client.particle.EntityFootStepFX;
import net.minecraft.client.particle.EntityHeartFX;
import net.minecraft.client.particle.EntityHugeExplodeFX;
import net.minecraft.client.particle.EntityLargeExplodeFX;
import net.minecraft.client.particle.EntityLavaFX;
import net.minecraft.client.particle.EntityNoteFX;
import net.minecraft.client.particle.EntityPortalFX;
import net.minecraft.client.particle.EntityReddustFX;
import net.minecraft.client.particle.EntitySmokeFX;
import net.minecraft.client.particle.EntitySnowShovelFX;
import net.minecraft.client.particle.EntitySpellParticleFX;
import net.minecraft.client.particle.EntitySplashFX;
import net.minecraft.client.particle.EntitySuspendFX;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.Property;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class FlansModClient
extends FlansMod {
    public static boolean doneTutorial = false;
    public static boolean controlModeMouse = true;
    public static int controlModeSwitchTimer = 20;
    public static float shootTimeLeft;
    public static float shootTimeRight;
    public static int stabTimeLeft;
    public static int stabTimeRight;
    public static float playerRecoilPitch;
    public static float playerRecoilYaw;
    public static float antiRecoilPitch;
    public static float antiRecoilYaw;
    public static int shotState;
    public static int lastBulletReload;
    public static int lastLoopReloadSoundIndex;
    public static int lingerSecondaryAmmoTicks;
    public static boolean playedReloadEndSound;
    public static int vehicleEngineRevs;
    public static int scopeTime;
    public static IScope currentScope;
    public static boolean ironSightCalibration;
    public static boolean ironSightCalibrationAdsLock;
    public static float ironSightCalibrationViewZoom;
    private static boolean ironSightCalibrationCameraZoomApplied;
    private static double lastAppliedInfantryCameraZoom;
    private static Field entityRendererCameraZoomField;
    public static float zoomProgress;
    public static float lastZoomProgress;
    public static float stanceProgress;
    private static float thermalLightmapLastX;
    private static float thermalLightmapLastY;
    private static boolean thermalRenderGlowActive;
    private static boolean thermalRenderPassActive;
    private static final FloatBuffer THERMAL_MASK_COLOR;
    private static final FloatBuffer THERMAL_COLD_MASK_COLOR;
    private static final ResourceLocation THERMAL_SHADER_WHITE;
    private static final ResourceLocation THERMAL_SHADER_GREEN;
    private static final ResourceLocation THERMAL_SHADER_RED;
    private static final ResourceLocation THERMAL_SHADER_WHITE_GEN1;
    private static final ResourceLocation THERMAL_SHADER_GREEN_GEN1;
    private static final ResourceLocation THERMAL_SHADER_RED_GEN1;
    private static final ResourceLocation THERMAL_SHADER_WHITE_GEN3;
    private static final ResourceLocation THERMAL_SHADER_GREEN_GEN3;
    private static final ResourceLocation THERMAL_SHADER_RED_GEN3;
    private static final ResourceLocation DRONE_CRT_SHADER;
    private static final ResourceLocation DRONE_STATIC_SHADER;
    private static ResourceLocation activeThermalShader;
    private static ShaderGroup activeThermalShaderGroup;
    public static float lastStanceProgress;
    public static float lastZoomLevel;
    public static float lastFOVZoomLevel;
    public static float cringe;
    public static float pupperino;
    public ShaderGroup trueFacts;
    public static boolean fovInitialized;
    public static float originalMouseSensitivity;
    public static float originalFOV;
    public static float previousFOV;
    public static int originalThirdPerson;
    public static boolean inPlane;
    public static PacketTeamInfo teamInfo;
    public static PacketBlood blood;
    public static int teamsScoreGUILock;
    public static Random rand;
    public static float switchTime;
    public static AimType aimType;
    public static FlanMouseButton fireButton;
    public static FlanMouseButton aimButton;
    public static boolean combineAmmoOnReload;
    public static boolean ammoToUpperInventoryOnReload;
    public static boolean renderBloodParticles;
    public static boolean allowTransparentTextures;
    public static Minecraft minecraft;
    public static float peepee;
    public static float previousPeepee;
    public static float originalPitch;
    public static float originalYaw;
    public static float sustainedRecoilPitch;
    public static float unsustainedRecoil;
    public static float sustainedRecoilYaw;
    public static float netRecoil;
    public static boolean hitMarker;
    public static boolean hitMarkerHeadshot;
    public static int hitMarkerPenAmount;
    public static boolean hitMarkerExplosion;
    public static boolean reloadStart;
    public static HashMap<String, ISound> reloadSound;
    public static float mouseOffsetX;
    public static float mouseOffsetY;
    public static float lastMouseOffsetX;
    public static float lastMouseOffsetY;
    private static float mouseSwayVelX;
    private static float mouseSwayVelY;
    private static float lastPlayerYaw;
    private static float lastPlayerPitch;
    private static boolean hasLastPlayerRot;
    public static float gunBob;
    public static float lastGunBob;
    public static float gunBobSpeed;
    public static float lastGunBobSpeed;
    public static float crouchProgress;
    public static float lastCrouchProgress;
    public static float jumpProgress;
    public static float lastJumpProgress;
    public static float mouseSensitivityModifier;
    public static float realMouseSensitivity;
    public static GunSmoke[] detachedGunSmokeList;
    public static int currentDetachedSmokeIndex;
    public static GunCase[] gunCaseList;
    public static int currentCaseIndex;
    public static int shieldHit;
    public static float recoilElevator;
    public static float sustainedElevator;
    public static float firstShotRecoil;
    public static int lamperino;
    private static int clientMaintenanceTicker;
    public static boolean starStruck;
    public static int screenShake;
    public static float screenShakeFOVOffset;
    public static boolean screenShakeUsesSustainedRecoil;
    public static boolean fovWasModifiedByFlans;
    public static GunType.GunRecoil playerRecoil;
    private static float smoothShakePitch;
    private static float smoothShakeYaw;
    private static float smoothShakePitchVelocity;
    private static float smoothShakeYawVelocity;
    private static final Random smoothShakeRandom;
    private static long fancyVehicleShakeStartedAt;
    private static long fancyVehicleShakeDurationMs;
    private static float fancyVehicleShakeIntensity;
    private static float fancyVehicleShakePitchApplied;
    private static float fancyVehicleShakeYawApplied;
    private static float suppressionLevel;
    private static float suppressionShakeLevel;
    private static float suppressionSide;
    private static float suppressionKickPitch;
    private static float suppressionKickYaw;
    private static float suppressionRenderPitch;
    private static float suppressionRenderYaw;
    private static boolean suppressionCameraReflectionFailed;
    private static long suppressionLastUpdate;
    private static long suppressionLastImpulse;
    public static GuiRankUpPopup rankPopup;

    private static FloatBuffer createThermalMaskColor() {
        FloatBuffer color = BufferUtils.createFloatBuffer((int)4);
        color.put(new float[]{1.0f, 0.0f, 1.0f, 0.9f});
        ((Buffer)color).flip();
        return color;
    }

    private static FloatBuffer createThermalColdMaskColor() {
        FloatBuffer color = BufferUtils.createFloatBuffer((int)4);
        color.put(new float[]{0.0f, 0.0f, 0.0f, 1.0f});
        ((Buffer)color).flip();
        return color;
    }

    public static void applyThermalMaskTexture() {
        FlansModClient.applyThermalMaskTexture(THERMAL_MASK_COLOR);
    }

    public static void applyThermalColdMaskTexture() {
        FlansModClient.applyThermalMaskTexture(THERMAL_COLD_MASK_COLOR);
    }

    private static void applyThermalMaskTexture(FloatBuffer maskColor) {
        GL11.glEnable((int)3553);
        ((Buffer)maskColor).rewind();
        GL11.glTexEnv((int)8960, (int)8705, (FloatBuffer)maskColor);
        GL11.glTexEnvi((int)8960, (int)8704, (int)34160);
        GL11.glTexEnvi((int)8960, (int)34161, (int)7681);
        GL11.glTexEnvi((int)8960, (int)34176, (int)34166);
        GL11.glTexEnvi((int)8960, (int)34192, (int)768);
        GL11.glTexEnvi((int)8960, (int)34162, (int)7681);
        GL11.glTexEnvi((int)8960, (int)34184, (int)5890);
        GL11.glTexEnvi((int)8960, (int)34200, (int)770);
    }

    public void load() {
        int i;
        FlansModClient.log("Loading Flan's mod client side.");
        MinecraftForge.EVENT_BUS.register((Object)this);
        detachedGunSmokeList = new GunSmoke[64];
        for (i = 0; i < detachedGunSmokeList.length; ++i) {
            FlansModClient.detachedGunSmokeList[i] = new GunSmoke();
        }
        for (i = 0; i < gunCaseList.length; ++i) {
            FlansModClient.gunCaseList[i] = new GunCase();
        }
        if (!fovInitialized && minecraft != null && FlansModClient.minecraft.field_71474_y != null) {
            originalFOV = FlansModClient.minecraft.field_71474_y.field_74334_X;
            fovInitialized = true;
        }
    }

    @SubscribeEvent
    public void renderOffHandGun(RenderPlayerEvent.Specials.Post event) {
        RenderPlayer renderer = event.renderer;
        EntityPlayer player = event.entityPlayer;
        float dt = event.partialRenderTick;
        PlayerData data = PlayerHandler.getPlayerData(player, Side.CLIENT);
        ItemStack gunStack = null;
        if (player instanceof EntityOtherPlayerMP) {
            gunStack = data.offHandGunStack;
        } else {
            ItemStack currentStack = player.func_71045_bC();
            if (currentStack == null || !(currentStack.func_77973_b() instanceof ItemGun) || !((ItemGun)currentStack.func_77973_b()).type.oneHanded || data.offHandGunSlot == 0) {
                return;
            }
            gunStack = player.field_71071_by.func_70301_a(data.offHandGunSlot - 1);
        }
        if (gunStack == null || !(gunStack.func_77973_b() instanceof ItemGun)) {
            return;
        }
        GunType gunType = ((ItemGun)gunStack.func_77973_b()).type;
        GL11.glPushMatrix();
        renderer.field_77109_a.field_78113_g.func_78794_c(0.0625f);
        GL11.glTranslatef((float)-0.0625f, (float)0.4375f, (float)0.0625f);
        float f2 = 1.0f;
        GL11.glTranslatef((float)0.0f, (float)0.1875f, (float)-0.3125f);
        GL11.glRotatef((float)20.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        GL11.glRotatef((float)45.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glScalef((float)-1.0f, (float)-1.0f, (float)1.0f);
        int k = gunStack.func_77973_b().func_82790_a(gunStack, 0);
        float f3 = (float)(k >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(k >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(k & 0xFF) / 255.0f;
        GL11.glColor4f((float)f3, (float)f4, (float)f5, (float)1.0f);
        ClientProxy.gunRenderer.renderOffHandGun(player, gunStack);
        GL11.glPopMatrix();
    }

    private static float interpolateRotation(float x, float y, float dT) {
        float f3;
        for (f3 = y - x; f3 < -180.0f; f3 += 360.0f) {
        }
        while (f3 >= 180.0f) {
            f3 -= 360.0f;
        }
        return x + dT * f3;
    }

    public static void clientShootSound(String shootSound, boolean silenced, boolean distort) {
        FMLClientHandler.instance().getClient().func_147118_V().func_147682_a((ISound)new PositionedSoundRecord(FlansModResourceHandler.getSound(shootSound), silenced ? 5.0f : 10.0f, (distort ? 1.0f / (rand.nextFloat() * 0.4f + 0.8f) : 1.0f) * (silenced ? 2.0f : 1.0f), (float)FlansModClient.minecraft.field_71439_g.field_70165_t, (float)FlansModClient.minecraft.field_71439_g.field_70163_u, (float)FlansModClient.minecraft.field_71439_g.field_70161_v));
    }

    @SubscribeEvent
    public void renderLiving(RenderPlayerEvent.Pre event) {
        if (FlansModClient.shouldHideSeatRider(event.entityPlayer)) {
            event.setCanceled(true);
            return;
        }
        PlayerData data = PlayerHandler.getPlayerData(event.entityPlayer, Side.CLIENT);
        if (data != null && data.snapshots[0] != null) {
            data.snapshots[0].renderSnapshot();
        }
        RendererLivingEntity.NAME_TAG_RANGE = 64.0f;
        RendererLivingEntity.NAME_TAG_RANGE_SNEAK = 32.0f;
        if (event.entity instanceof EntityPlayer && teamInfo != null) {
            PacketTeamInfo teamInfo = FlansModClient.teamInfo;
            if (PacketTeamInfo.gametype != null) {
                String s = "No Gametype";
                if (!"No Gametype".equals(PacketTeamInfo.gametype)) {
                    Team thePlayerTeam;
                    PacketTeamInfo.PlayerScoreData rendering = PacketTeamInfo.getPlayerScoreData(event.entity.func_70005_c_());
                    PacketTeamInfo.PlayerScoreData thePlayer = PacketTeamInfo.getPlayerScoreData(FlansModClient.minecraft.field_71439_g.func_70005_c_());
                    Team renderingTeam = rendering == null ? Team.spectators : rendering.team.team;
                    Team team = thePlayerTeam = thePlayer == null ? Team.spectators : thePlayer.team.team;
                    if (data.skin == null) {
                        data.skin = ((AbstractClientPlayer)event.entityPlayer).func_110306_p();
                    }
                    if (data.skin != null) {
                        ResourceLocation skin = rendering == null || rendering.playerClass == null ? null : FlansModResourceHandler.getTexture(rendering.playerClass);
                        ((AbstractClientPlayer)event.entityPlayer).func_152121_a(MinecraftProfileTexture.Type.SKIN, skin == null ? data.skin : skin);
                    }
                    if (thePlayerTeam == Team.spectators) {
                        return;
                    }
                    if (renderingTeam == Team.spectators) {
                        event.setCanceled(true);
                        return;
                    }
                    if (renderingTeam != thePlayerTeam) {
                        RendererLivingEntity.NAME_TAG_RANGE = 0.0f;
                        RendererLivingEntity.NAME_TAG_RANGE_SNEAK = 0.0f;
                        return;
                    }
                    if (!PacketTeamInfo.sortedByTeam) {
                        RendererLivingEntity.NAME_TAG_RANGE = 0.0f;
                        RendererLivingEntity.NAME_TAG_RANGE_SNEAK = 0.0f;
                    }
                }
            }
        }
    }

    private static boolean shouldHideSeatRider(EntityPlayer player) {
        if (player == null || !(player.field_70154_o instanceof EntitySeat)) {
            return false;
        }
        EntitySeat seat = (EntitySeat)player.field_70154_o;
        if (seat.seatInfo == null) {
            return false;
        }
        return seat.seatInfo.invisiblePassenger;
    }

    @SubscribeEvent
    @SideOnly(value=Side.CLIENT)
    public void renderLivingThermalGlow(RenderLivingEvent.Pre event) {
        thermalRenderGlowActive = false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    @SideOnly(value=Side.CLIENT)
    public void renderLivingThermalGlowPost(RenderLivingEvent.Post event) {
        if (!thermalRenderPassActive && FlansModClient.isThermalVisionActive() && event.entity != FlansModClient.minecraft.field_71439_g) {
            int i;
            EntityPlayer player;
            boolean friendlyColdPhase = ThermalTeamStrobe.isFriendlyEntity((Entity)event.entity) && !ThermalTeamStrobe.isFlashOn(0.0f);
            thermalRenderPassActive = true;
            GL11.glPushAttrib((int)1048575);
            GL11.glPushMatrix();
            ItemStack[] playerArmor = null;
            try {
                if (friendlyColdPhase) {
                    FlansModClient.applyThermalColdMaskTexture();
                } else {
                    FlansModClient.applyThermalMaskTexture();
                }
                GL11.glDisable((int)2896);
                GL11.glEnable((int)2929);
                GL11.glEnable((int)3042);
                GL11.glBlendFunc((int)770, (int)(friendlyColdPhase ? 771 : 1));
                GL11.glDepthMask((boolean)false);
                GL11.glEnable((int)32823);
                GL11.glPolygonOffset((float)-1.0f, (float)-1.0f);
                OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
                GL11.glColor4f((float)1.0f, (float)0.0f, (float)1.0f, (float)0.9f);
                if (!friendlyColdPhase && event.entity instanceof EntityPlayer) {
                    player = (EntityPlayer)event.entity;
                    playerArmor = (ItemStack[])player.field_71071_by.field_70460_b.clone();
                    for (i = 0; i < player.field_71071_by.field_70460_b.length; ++i) {
                        player.field_71071_by.field_70460_b[i] = null;
                    }
                }
                event.renderer.func_76986_a(event.entity, event.x, event.y, event.z, event.entity.field_70177_z, 0.0f);
            }
            catch (Throwable throwable) {
                if (playerArmor != null && event.entity instanceof EntityPlayer) {
                    EntityPlayer player2 = (EntityPlayer)event.entity;
                    for (int i2 = 0; i2 < playerArmor.length; ++i2) {
                        player2.field_71071_by.field_70460_b[i2] = playerArmor[i2];
                    }
                }
                GL11.glPopMatrix();
                GL11.glPopAttrib();
                thermalRenderPassActive = false;
                throw throwable;
            }
            if (playerArmor != null && event.entity instanceof EntityPlayer) {
                player = (EntityPlayer)event.entity;
                for (i = 0; i < playerArmor.length; ++i) {
                    player.field_71071_by.field_70460_b[i] = playerArmor[i];
                }
            }
            GL11.glPopMatrix();
            GL11.glPopAttrib();
            thermalRenderPassActive = false;
        }
        if (!thermalRenderGlowActive) {
            return;
        }
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)thermalLightmapLastX, (float)thermalLightmapLastY);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        thermalRenderGlowActive = false;
    }

    public static boolean isThermalVisionActive() {
        if (minecraft == null || FlansModClient.minecraft.field_71439_g == null) {
            return false;
        }
        if (FlansModClient.isThermalScopeActive()) {
            return true;
        }
        if (FlansModClient.minecraft.field_71439_g.field_70154_o instanceof EntitySeat) {
            EntitySeat seat = (EntitySeat)FlansModClient.minecraft.field_71439_g.field_70154_o;
            EntityDriveable driveable = seat.driveable;
            return seat.isThermalOpticsActive() || seat.driver && driveable != null && driveable.thermalScoping;
        }
        EntitySeat remoteSeat = RemoteDroneClientControl.getActivePilotSeat();
        if (remoteSeat != null) {
            return RemoteDroneClientControl.isThermalActive();
        }
        return false;
    }

    private static boolean isRidingPlaneSeat() {
        if (minecraft == null || FlansModClient.minecraft.field_71439_g == null || !(FlansModClient.minecraft.field_71439_g.field_70154_o instanceof EntitySeat)) {
            return false;
        }
        EntityDriveable driveable = ((EntitySeat)FlansModClient.minecraft.field_71439_g.field_70154_o).driveable;
        return driveable instanceof EntityPlane;
    }

    private static boolean isThermalScopeActive() {
        if (currentScope instanceof AttachmentType) {
            return ((AttachmentType)FlansModClient.currentScope).hasThermalVision;
        }
        if (currentScope instanceof GunType) {
            return ((GunType)FlansModClient.currentScope).hasThermalVision;
        }
        return false;
    }

    private static ResourceLocation getThermalShaderForCurrentView() {
        EntityDriveable driveable;
        String color = "white";
        int generation = 3;
        if (!FlansModClient.isThermalScopeActive() && minecraft != null && FlansModClient.minecraft.field_71439_g != null && FlansModClient.minecraft.field_71439_g.field_70154_o instanceof EntitySeat && (driveable = ((EntitySeat)FlansModClient.minecraft.field_71439_g.field_70154_o).driveable) instanceof EntityVehicle && ((EntityVehicle)driveable).getVehicleType() != null) {
            color = ((EntityVehicle)driveable).getVehicleType().thermalVisionColor;
            generation = ((EntityVehicle)driveable).getVehicleType().thermalVisionGeneration;
        }
        if ("green".equals(color)) {
            if (generation <= 1) {
                return THERMAL_SHADER_GREEN_GEN1;
            }
            if (generation >= 3) {
                return THERMAL_SHADER_GREEN_GEN3;
            }
            return THERMAL_SHADER_GREEN;
        }
        if ("red".equals(color)) {
            if (generation <= 1) {
                return THERMAL_SHADER_RED_GEN1;
            }
            if (generation >= 3) {
                return THERMAL_SHADER_RED_GEN3;
            }
            return THERMAL_SHADER_RED;
        }
        if (generation <= 1) {
            return THERMAL_SHADER_WHITE_GEN1;
        }
        if (generation >= 3) {
            return THERMAL_SHADER_WHITE_GEN3;
        }
        return THERMAL_SHADER_WHITE;
    }

    private static void deactivateThermalShader() {
        Minecraft.func_71410_x().field_71460_t.func_147703_b();
        activeThermalShader = null;
        activeThermalShaderGroup = null;
    }

    private static void updateThermalShaderTime() {
        if (activeThermalShaderGroup == null) {
            return;
        }
        try {
            List shaders = (List)ObfuscationReflectionHelper.getPrivateValue(ShaderGroup.class, (Object)activeThermalShaderGroup, (String[])new String[]{"listShaders", "field_148031_d"});
            float thermalTime = (float)(System.currentTimeMillis() % 1000000L) / 1000.0f;
            for (Shader shader : shaders) {
                ShaderUniform thermalTimeUniform = shader.func_148043_c().func_147991_a("ThermalTime");
                if (thermalTimeUniform == null) continue;
                thermalTimeUniform.func_148090_a(thermalTime);
            }
        }
        catch (Exception e) {
            activeThermalShaderGroup = null;
        }
    }

    private static void activateThermalShader() {
        FlansModClient.activatePostShader(FlansModClient.getThermalShaderForCurrentView());
    }

    private static void activateDroneCrtShader() {
        FlansModClient.activatePostShader(DRONE_CRT_SHADER);
    }

    private static void activateDroneStaticShader() {
        FlansModClient.activatePostShader(DRONE_STATIC_SHADER);
    }

    private static void activatePostShader(ResourceLocation shaderLocation) {
        if (!Minecraft.func_71410_x().field_71460_t.func_147702_a() || activeThermalShader == null || !activeThermalShader.equals((Object)shaderLocation)) {
            try {
                ShaderGroup thermalShader = new ShaderGroup(Minecraft.func_71410_x().func_110434_K(), Minecraft.func_71410_x().func_110442_L(), Minecraft.func_71410_x().func_147110_a(), shaderLocation);
                thermalShader.func_148026_a(Minecraft.func_71410_x().field_71443_c, Minecraft.func_71410_x().field_71440_d);
                ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)Minecraft.func_71410_x().field_71460_t, (Object)thermalShader, (String[])new String[]{"theShaderGroup", "field_147707_d"});
                activeThermalShader = shaderLocation;
                activeThermalShaderGroup = thermalShader;
            }
            catch (Exception e) {
                Minecraft.func_71410_x().field_71460_t.func_147705_c();
                Minecraft.func_71410_x().field_71460_t.func_147705_c();
                Minecraft.func_71410_x().field_71460_t.func_147705_c();
                Minecraft.func_71410_x().field_71460_t.func_147705_c();
                Minecraft.func_71410_x().field_71460_t.func_147705_c();
                Minecraft.func_71410_x().field_71460_t.func_147705_c();
                activeThermalShader = null;
                activeThermalShaderGroup = null;
            }
        }
        FlansModClient.updateThermalShaderTime();
    }

    public static float shootTime(boolean left) {
        return left ? shootTimeLeft : shootTimeRight;
    }

    public static int stabTime(boolean left) {
        return left ? stabTimeLeft : stabTimeRight;
    }

    public static void screenShaker(int strength) {
        if (strength <= 0) {
            return;
        }
        if (screenShake > -100) {
            screenShake -= strength;
        }
        if (screenShake < -100) {
            screenShake = -100;
        }
        lamperino = strength;
    }

    public static void addGunScreenShake(boolean useSustainedRecoil, float intensity) {
        screenShakeUsesSustainedRecoil = useSustainedRecoil;
        if (intensity <= 0.0f) {
            return;
        }
        if (screenShake > -100) {
            screenShake -= Math.round(5.0f * intensity);
        }
        if (screenShake < -100) {
            screenShake = -100;
        }
    }

    public static void addGunCameraKick(float cameraRecoil) {
        if (minecraft == null || FlansModClient.minecraft.field_71439_g == null || cameraRecoil <= 0.0f) {
            return;
        }
        FlansModClient.minecraft.field_71439_g.field_70726_aT -= 5.5f * cameraRecoil * 0.7f;
        FlansModClient.minecraft.field_71439_g.field_70726_aT += 1.5f * cameraRecoil * 0.7f;
        float yawKick = 0.0069f * smoothShakeRandom.nextFloat();
        if (smoothShakeRandom.nextBoolean()) {
            yawKick = -yawKick;
        }
        FlansModClient.minecraft.field_71439_g.field_71109_bG += yawKick;
    }

    public static void addSmoothScreenShake(float strength) {
        if (strength <= 0.0f) {
            return;
        }
        if (strength > 600.0f) {
            strength = 600.0f;
        }
        float scaledStrength = strength / 85.0f;
        smoothShakePitchVelocity -= scaledStrength * (0.75f + smoothShakeRandom.nextFloat() * 0.35f);
        smoothShakeYawVelocity += (smoothShakeRandom.nextFloat() - 0.5f) * scaledStrength * 0.55f;
        lamperino = (int)strength;
        screenShake = 0;
        screenShakeFOVOffset = 0.0f;
    }

    public static void addFancyVehicleScreenShake(float intensity, float durationSeconds) {
        if (minecraft == null || FlansModClient.minecraft.field_71439_g == null || intensity <= 0.0f || durationSeconds <= 0.0f) {
            return;
        }
        long now = Minecraft.func_71386_F();
        long duration = Math.max(1L, Math.min(2000L, (long)Math.round(durationSeconds * 1000.0f)));
        if (fancyVehicleShakeStartedAt < 0L || intensity >= fancyVehicleShakeIntensity) {
            fancyVehicleShakeStartedAt = now;
            fancyVehicleShakeDurationMs = duration;
            fancyVehicleShakeIntensity = intensity;
        }
    }

    public static void addSuppression(float intensity, float direction) {
        if (minecraft == null || FlansModClient.minecraft.field_71439_g == null || intensity <= 0.0f) {
            return;
        }
        float relative = direction - FlansModClient.minecraft.field_71439_g.field_70177_z * (float)Math.PI / 180.0f;
        float incomingSide = Math.max(-1.0f, Math.min(1.0f, (float)Math.sin(relative)));
        float normalizedIntensity = Math.min(1.0f, intensity);
        suppressionSide += (incomingSide - suppressionSide) * 0.45f;
        suppressionLevel = Math.min(1.0f, suppressionLevel + normalizedIntensity);
        suppressionShakeLevel = Math.min(1.0f, suppressionShakeLevel + normalizedIntensity);
        float kick = 0.35f + normalizedIntensity * 1.35f;
        suppressionKickPitch -= kick * (0.65f + smoothShakeRandom.nextFloat() * 0.35f);
        suppressionKickYaw += incomingSide * kick * 0.8f + (smoothShakeRandom.nextFloat() - 0.5f) * kick * 0.45f;
        suppressionKickPitch = Math.max(-4.0f, Math.min(4.0f, suppressionKickPitch));
        suppressionKickYaw = Math.max(-4.0f, Math.min(4.0f, suppressionKickYaw));
        suppressionLastImpulse = Minecraft.func_71386_F();
        if (suppressionLastUpdate < 0L) {
            suppressionLastUpdate = suppressionLastImpulse;
        }
    }

    public static float getSuppressionLevel() {
        return suppressionLevel;
    }

    public static void applySuppressionCameraRoll() {
        FlansModClient.applySuppressionCameraRoll(1.0f);
    }

    public static void applySuppressionCameraRoll(float partialTicks) {
        if (minecraft == null || FlansModClient.minecraft.field_71460_t == null || FlansModClient.minecraft.field_71439_g == null || suppressionCameraReflectionFailed) {
            return;
        }
        float baseRoll = FlansModClient.getInterpolatedCameraRoll(partialTicks);
        float suppressionRoll = MathHelper.func_76131_a((float)(suppressionRenderYaw * 1.35f + suppressionRenderPitch * 0.35f), (float)-3.5f, (float)3.5f);
        float visualRoll = baseRoll + suppressionRoll;
        try {
            ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)FlansModClient.minecraft.field_71460_t, (Object)Float.valueOf(visualRoll), (String[])new String[]{"camRoll", "R", "field_78495_O"});
            ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)FlansModClient.minecraft.field_71460_t, (Object)Float.valueOf(visualRoll), (String[])new String[]{"prevCamRoll", "S", "field_78505_P"});
        }
        catch (Exception e) {
            suppressionCameraReflectionFailed = true;
            FlansModClient.log("Unable to apply visual-only suppression camera roll");
        }
    }

    private static void updateModernSuppression() {
        if (minecraft == null || FlansModClient.minecraft.field_71439_g == null) {
            suppressionLevel = 0.0f;
            suppressionShakeLevel = 0.0f;
            suppressionSide = 0.0f;
            suppressionKickPitch = 0.0f;
            suppressionKickYaw = 0.0f;
            suppressionRenderPitch = 0.0f;
            suppressionRenderYaw = 0.0f;
            suppressionLastUpdate = -1L;
            suppressionLastImpulse = -1L;
            return;
        }
        long now = Minecraft.func_71386_F();
        if (suppressionLastUpdate < 0L) {
            suppressionLastUpdate = now;
        }
        float dt = Math.min(0.1f, Math.max(0.0f, (float)(now - suppressionLastUpdate) / 1000.0f));
        suppressionLastUpdate = now;
        if (suppressionLastImpulse < 0L || now - suppressionLastImpulse > 100L) {
            suppressionLevel = Math.max(0.0f, suppressionLevel - dt * 0.48f);
            suppressionShakeLevel = Math.max(0.0f, suppressionShakeLevel - dt * 2.8f);
            suppressionSide *= Math.max(0.0f, 1.0f - dt * 3.2f);
        }
        float kickDamping = Math.max(0.0f, 1.0f - dt * 13.0f);
        suppressionKickPitch *= kickDamping;
        suppressionKickYaw *= kickDamping;
        suppressionRenderPitch = 0.0f;
        suppressionRenderYaw = 0.0f;
        if (suppressionShakeLevel > 0.001f) {
            float time = (float)now * 0.001f;
            float strength = (float)Math.sqrt(suppressionShakeLevel);
            suppressionRenderPitch = suppressionKickPitch + ((float)Math.sin(time * 17.3f) + (float)Math.sin(time * 29.1f) * 0.35f) * strength * 0.78f;
            suppressionRenderYaw = suppressionKickYaw + ((float)Math.sin(time * 13.7f) * 0.35f + suppressionSide * 0.25f) * strength * 0.95f;
        }
    }

    private static void updateFancyVehicleScreenShake() {
        if (minecraft == null || FlansModClient.minecraft.field_71439_g == null) {
            return;
        }
        long now = Minecraft.func_71386_F();
        float targetPitch = 0.0f;
        float targetYaw = 0.0f;
        if (fancyVehicleShakeStartedAt >= 0L && fancyVehicleShakeDurationMs > 0L) {
            float progress = (float)(now - fancyVehicleShakeStartedAt) / (float)fancyVehicleShakeDurationMs;
            if (progress < 1.0f) {
                float fade = 1.0f - progress;
                float pulse = (float)Math.sin((double)progress * Math.PI);
                float time = (float)(now - fancyVehicleShakeStartedAt) * 0.001f;
                targetPitch = -fancyVehicleShakeIntensity * (0.08f + 0.32f * pulse) * fade;
                targetYaw = (float)Math.sin(time * 71.0f) * fancyVehicleShakeIntensity * 0.06f * fade;
            } else {
                fancyVehicleShakeStartedAt = -1L;
                fancyVehicleShakeDurationMs = 0L;
                fancyVehicleShakeIntensity = 0.0f;
            }
        }
        FlansModClient.minecraft.field_71439_g.field_70726_aT += targetPitch - fancyVehicleShakePitchApplied;
        FlansModClient.minecraft.field_71439_g.field_71109_bG += targetYaw - fancyVehicleShakeYawApplied;
        fancyVehicleShakePitchApplied = targetPitch;
        fancyVehicleShakeYawApplied = targetYaw;
    }

    private static void updateSmoothScreenShake() {
        if (FlansModClient.minecraft.field_71439_g == null) {
            return;
        }
        float prevPitch = smoothShakePitch;
        float prevYaw = smoothShakeYaw;
        smoothShakePitchVelocity += -smoothShakePitch * 0.28f;
        smoothShakeYawVelocity += -smoothShakeYaw * 0.28f;
        smoothShakePitch += (smoothShakePitchVelocity *= 0.58f);
        smoothShakeYaw += (smoothShakeYawVelocity *= 0.58f);
        if (Math.abs(smoothShakePitch) < 0.001f && Math.abs(smoothShakePitchVelocity) < 0.001f) {
            smoothShakePitch = 0.0f;
            smoothShakePitchVelocity = 0.0f;
        }
        if (Math.abs(smoothShakeYaw) < 0.001f && Math.abs(smoothShakeYawVelocity) < 0.001f) {
            smoothShakeYaw = 0.0f;
            smoothShakeYawVelocity = 0.0f;
        }
        float pitchDelta = smoothShakePitch - prevPitch;
        float yawDelta = smoothShakeYaw - prevYaw;
        if (Math.abs(pitchDelta) < 1.0E-4f && Math.abs(yawDelta) < 1.0E-4f) {
            return;
        }
        if (FlansModClient.minecraft.field_71439_g.field_70154_o instanceof EntitySeat) {
            EntitySeat seat = (EntitySeat)FlansModClient.minecraft.field_71439_g.field_70154_o;
            if (seat.seatInfo != null && seat.playerLooking != null) {
                float pitch = seat.playerLooking.getPitch() + pitchDelta;
                if (pitch > -seat.seatInfo.minPitch) {
                    pitch = -seat.seatInfo.minPitch;
                }
                if (pitch < -seat.seatInfo.maxPitch) {
                    pitch = -seat.seatInfo.maxPitch;
                }
                seat.playerLooking.setAngles(seat.playerLooking.getYaw() + yawDelta, pitch, 0.0f);
            }
        } else {
            FlansModClient.minecraft.field_71439_g.field_70125_A += pitchDelta;
            if (FlansModClient.minecraft.field_71439_g.field_70125_A < -90.0f) {
                FlansModClient.minecraft.field_71439_g.field_70125_A = -90.0f;
            } else if (FlansModClient.minecraft.field_71439_g.field_70125_A > 90.0f) {
                FlansModClient.minecraft.field_71439_g.field_70125_A = 90.0f;
            } else {
                FlansModClient.minecraft.field_71439_g.field_70177_z += yawDelta;
            }
        }
    }

    private static float getInterpolatedCameraRoll(float partialTicks) {
        Entity riding = FlansModClient.minecraft.field_71439_g.field_70154_o;
        if (riding instanceof EntitySeat) {
            EntitySeat seat = (EntitySeat)riding;
            float frame = MathHelper.func_76131_a((float)partialTicks, (float)0.0f, (float)1.0f);
            float delta = MathHelper.func_76142_g((float)(seat.playerRoll - seat.prevPlayerRoll));
            return seat.prevPlayerRoll + delta * frame;
        }
        if (riding instanceof IControllable) {
            return ((IControllable)riding).getPlayerRoll();
        }
        return 0.0f;
    }

    private static void pruneGunAnimations() {
        Iterator right = gunAnimationsRight.keySet().iterator();
        while (right.hasNext()) {
            EntityLivingBase entity = (EntityLivingBase)right.next();
            if (entity != null && !entity.field_70128_L && entity.field_70170_p == FlansModClient.minecraft.field_71441_e) continue;
            right.remove();
        }
        Iterator left = gunAnimationsLeft.keySet().iterator();
        while (left.hasNext()) {
            EntityLivingBase entity = (EntityLivingBase)left.next();
            if (entity != null && !entity.field_70128_L && entity.field_70170_p == FlansModClient.minecraft.field_71441_e) continue;
            left.remove();
        }
    }

    public static void tick() {
        boolean droneCrtActive;
        boolean holdingFancyRecoilGun;
        EntityPlane activeController;
        float yawRad;
        if (FlansModClient.minecraft.field_71439_g == null || FlansModClient.minecraft.field_71441_e == null) {
            gunAnimationsRight.clear();
            gunAnimationsLeft.clear();
            PlayerHandler.clientSideData.clear();
            PlayerHandler.clientSidePlayerStats.clear();
            return;
        }
        ++clientMaintenanceTicker;
        shieldHit = PlayerHandler.getPlayerData((EntityPlayer)FlansModClient.minecraft.field_71439_g) != null && PlayerHandler.getPlayerData((EntityPlayer)FlansModClient.minecraft.field_71439_g).shieldHit > 0 ? PlayerHandler.getPlayerData((EntityPlayer)FlansModClient.minecraft.field_71439_g).shieldHit : 0;
        if (lamperino > 0) {
            --lamperino;
        }
        if (lamperino > 50) {
            lamperino = 50;
        }
        if (lamperino <= 0) {
            starStruck = false;
        }
        if (lamperino > 1) {
            starStruck = true;
        }
        float dx = (float)(FlansModClient.minecraft.field_71439_g.field_70169_q - FlansModClient.minecraft.field_71439_g.field_70165_t);
        float dy = (float)(FlansModClient.minecraft.field_71439_g.field_70167_r - FlansModClient.minecraft.field_71439_g.field_70163_u);
        float dz = (float)(FlansModClient.minecraft.field_71439_g.field_70166_s - FlansModClient.minecraft.field_71439_g.field_70161_v);
        for (GunSmoke smoke : detachedGunSmokeList) {
            if (smoke == null || smoke.smokeModel == null) continue;
            yawRad = (float)Math.toRadians(smoke.spawnYaw);
            float sin = MathHelper.func_76126_a((float)yawRad);
            float cos = MathHelper.func_76134_b((float)yawRad);
            float localX = dx * cos + dz * sin;
            float localZ = dz * cos - dx * sin;
            smoke.update(localZ, dy, -localX);
        }
        for (GunCase casing : gunCaseList) {
            if (casing == null || !casing.alive) continue;
            yawRad = (float)Math.toRadians(casing.spawnYaw);
            float pitchRad = (float)Math.toRadians(casing.spawnPitch);
            float sinYaw = MathHelper.func_76126_a((float)yawRad);
            float cosYaw = MathHelper.func_76134_b((float)yawRad);
            float sinPitch = MathHelper.func_76126_a((float)pitchRad);
            float cosPitch = MathHelper.func_76134_b((float)pitchRad);
            float yawLocalX = dx * cosYaw + dz * sinYaw;
            float yawLocalZ = dz * cosYaw - dx * sinYaw;
            float pitchLocalForward = yawLocalZ * cosPitch - dy * sinPitch;
            float pitchLocalY = dy * cosPitch + yawLocalZ * sinPitch;
            casing.update(pitchLocalForward * 0.25f, pitchLocalY * 0.25f, -yawLocalX * 0.25f);
        }
        if (clientMaintenanceTicker % 5 == 0) {
            for (Object object : FlansModClient.minecraft.field_71441_e.field_72996_f) {
                if (!(object instanceof EntityBullet)) continue;
                EntityBullet missile = (EntityBullet)object;
                if (missile.type == null || !missile.type.starShell || Math.abs(missile.field_70165_t - FlansModClient.minecraft.field_71439_g.field_70165_t) > 200.0 || Math.abs(missile.field_70163_u - FlansModClient.minecraft.field_71439_g.field_70163_u) > 500.0 || Math.abs(missile.field_70161_v - FlansModClient.minecraft.field_71439_g.field_70161_v) > 200.0 || lamperino >= 100) continue;
                lamperino += 10;
            }
        }
        IControllable iControllable = activeController = FlansModClient.minecraft.field_71439_g.field_70154_o instanceof IControllable ? (IControllable)FlansModClient.minecraft.field_71439_g.field_70154_o : RemoteDroneClientControl.getActivePlane();
        if (activeController != null && FlansModClient.minecraft.field_71462_r == null) {
            minecraft.func_147108_a((GuiScreen)new GuiDriveableController(activeController));
        }
        if (teamInfo != null) {
            PacketTeamInfo teamInfo = FlansModClient.teamInfo;
            if (PacketTeamInfo.timeLeft > 0) {
                PacketTeamInfo teamInfo2 = FlansModClient.teamInfo;
                --PacketTeamInfo.timeLeft;
            }
        }
        if (teamsScoreGUILock > 0) {
            --teamsScoreGUILock;
            if (FlansModClient.minecraft.field_71462_r == null) {
                minecraft.func_147108_a((GuiScreen)new GuiTeamScores());
            }
        }
        if (rankPopup == null) {
            rankPopup = new GuiRankUpPopup(Minecraft.func_71410_x());
        }
        if (shootTimeLeft > 0.0f) {
            shootTimeLeft -= 1.0f;
        }
        if (shootTimeRight > 0.0f) {
            shootTimeRight -= 1.0f;
        }
        if (switchTime > 0.0f) {
            switchTime -= 1.0f;
        }
        if (stabTimeLeft > 0) {
            --stabTimeLeft;
        }
        if (stabTimeRight > 0) {
            --stabTimeRight;
        }
        if (scopeTime > 0) {
            --scopeTime;
        }
        if (playerRecoilPitch > 0.0f || playerRecoilPitch < 0.0f) {
            playerRecoilPitch *= 0.95f;
            if (peepee >= 20.0f) {
                playerRecoilPitch *= 0.65f + 0.35f * ((peepee - 20.0f) / 80.0f);
                peepee -= 3.0f;
            } else {
                playerRecoilPitch *= 0.65f;
                peepee = (float)((double)peepee * 0.88);
            }
        }
        if (playerRecoilYaw > 0.0f || playerRecoilYaw < 0.0f) {
            playerRecoilYaw *= 0.95f;
        }
        if (peepee > 105.0f) {
            peepee = 100.0f;
        }
        if (screenShake < 0) {
            screenShakeFOVOffset = 0.1f * (float)screenShake * (screenShakeUsesSustainedRecoil ? 1.0f + peepee / 70.0f : 1.0f);
            screenShake = screenShake < -100 ? (screenShake += 5) : (screenShake < -90 ? (int)((float)screenShake + 4.5f) : (screenShake < -80 ? (screenShake += 4) : (screenShake < -70 ? (int)((float)screenShake + 3.5f) : (screenShake < -60 ? (screenShake += 3) : (screenShake < -50 ? (int)((float)screenShake + 2.5f) : (screenShake < -40 ? (screenShake += 2) : (screenShake < -30 ? (int)((float)screenShake + 1.5f) : (screenShake < -15 ? ++screenShake : (int)((float)screenShake + 0.5f)))))))));
        } else if (screenShake > 0) {
            screenShake = 0;
            screenShakeFOVOffset = 0.0f;
        } else {
            screenShakeFOVOffset = 0.0f;
        }
        FlansModClient.updateSmoothScreenShake();
        boolean bl = holdingFancyRecoilGun = FlansModClient.minecraft.field_71439_g.func_71045_bC() != null && FlansModClient.minecraft.field_71439_g.func_71045_bC().func_77973_b() instanceof ItemGun && ((ItemGun)FlansModClient.minecraft.field_71439_g.func_71045_bC().func_77973_b()).type.useFancyRecoil;
        if (holdingFancyRecoilGun) {
            EntityClientPlayerMP p = FlansModClient.minecraft.field_71439_g;
            float playerSpeed = Math.min(0.3f, 3.0f * (float)(p.field_70159_w * p.field_70159_w + p.field_70181_x * p.field_70181_x + p.field_70179_y * p.field_70179_y));
            float recoilToAdd = playerRecoil.update(p.func_70093_af(), currentScope != null, playerSpeed);
            if (p.field_70154_o instanceof EntitySeat && ((EntitySeat)p.field_70154_o).seatInfo != null) {
                EntitySeat seat = (EntitySeat)p.field_70154_o;
                float newPlayerPitch = seat.playerLooking.getPitch() + recoilToAdd;
                float newPlayerYaw = seat.playerLooking.getYaw() + FlansModClient.playerRecoil.horizontal;
                if (newPlayerPitch > -seat.seatInfo.minPitch) {
                    newPlayerPitch = -seat.seatInfo.minPitch;
                }
                if (newPlayerPitch < -seat.seatInfo.maxPitch) {
                    newPlayerPitch = -seat.seatInfo.maxPitch;
                }
                seat.playerLooking.setAngles(newPlayerYaw, newPlayerPitch, 0.0f);
            } else {
                p.field_70125_A += recoilToAdd;
                if (p.field_70125_A < -90.0f) {
                    p.field_70125_A = -90.0f;
                } else if (p.field_70125_A > 90.0f) {
                    p.field_70125_A = 90.0f;
                } else {
                    p.field_70177_z += FlansModClient.playerRecoil.horizontal;
                }
            }
            playerRecoilPitch = 0.0f;
            playerRecoilYaw = 0.0f;
            antiRecoilPitch = 0.0f;
            antiRecoilYaw = 0.0f;
            netRecoil = 0.0f;
        }
        if (lingerSecondaryAmmoTicks > 0) {
            --lingerSecondaryAmmoTicks;
        }
        if (!holdingFancyRecoilGun && peepee > 0.1f) {
            if (antiRecoilPitch < 69.0f) {
                antiRecoilPitch += playerRecoilPitch;
            }
            if (antiRecoilYaw < 69.0f) {
                antiRecoilYaw += playerRecoilYaw;
            }
        }
        if (!holdingFancyRecoilGun && playerRecoilPitch > 0.0f) {
            FlansModClient.minecraft.field_71439_g.field_70125_A -= playerRecoilPitch;
            netRecoil -= playerRecoilPitch;
            FlansModClient.minecraft.field_71439_g.field_70177_z -= playerRecoilYaw;
        }
        if (!holdingFancyRecoilGun && (double)antiRecoilPitch > 0.01 && peepee < 20.0f) {
            FlansModClient.minecraft.field_71439_g.field_70125_A += (peepee + 10.0f) / 30.0f * (antiRecoilPitch * 0.3f);
            netRecoil += antiRecoilPitch * 0.2f;
            antiRecoilPitch *= 0.8f;
        } else if (!holdingFancyRecoilGun && peepee >= 20.0f) {
            float peepeeRatio = (peepee - 20.0f) / 80.0f;
            float recoilRatio = 0.9f * playerRecoilPitch / sustainedRecoilPitch;
            if (recoilRatio > 1.0f) {
                recoilRatio = 0.95f;
            }
            antiRecoilPitch -= 0.3f * antiRecoilPitch - peepeeRatio * (0.3f * antiRecoilPitch) + playerRecoilPitch * recoilRatio * peepeeRatio;
            FlansModClient.minecraft.field_71439_g.field_70125_A = (float)((double)FlansModClient.minecraft.field_71439_g.field_70125_A + ((double)(playerRecoilPitch * recoilRatio * peepeeRatio) + 0.3 * (double)antiRecoilPitch - (double)peepeeRatio * (0.3 * (double)antiRecoilPitch)));
            netRecoil = (float)((double)netRecoil + ((double)(playerRecoilPitch * recoilRatio * peepeeRatio) + 0.3 * (double)antiRecoilPitch - (double)peepeeRatio * (0.3 * (double)antiRecoilPitch)));
        }
        if ((double)peepee < 0.01) {
            netRecoil = (float)((double)netRecoil * 0.8);
        }
        if (!holdingFancyRecoilGun && antiRecoilYaw > 0.0f) {
            if (peepee < 7.0f) {
                FlansModClient.minecraft.field_71439_g.field_70177_z += antiRecoilYaw * 0.1f;
                antiRecoilYaw *= 0.9f;
                if (antiRecoilPitch < 2.0f) {
                    antiRecoilPitch = 0.0f;
                }
            } else if (peepee < 20.0f && peepee >= 7.0f) {
                FlansModClient.minecraft.field_71439_g.field_70177_z += antiRecoilYaw * 0.05f;
                antiRecoilYaw *= 0.95f;
            } else if (peepee < 40.0f && peepee >= 20.0f) {
                FlansModClient.minecraft.field_71439_g.field_70177_z += antiRecoilYaw * 0.03f;
                antiRecoilYaw *= 0.97f;
            } else if (peepee < 60.0f && peepee >= 40.0f) {
                FlansModClient.minecraft.field_71439_g.field_70177_z += antiRecoilYaw * 0.01f;
                antiRecoilYaw *= 0.99f;
            } else if (peepee < 80.0f && peepee >= 60.0f) {
                FlansModClient.minecraft.field_71439_g.field_70177_z += antiRecoilYaw * 0.005f;
                antiRecoilYaw *= 0.995f;
            } else {
                FlansModClient.minecraft.field_71439_g.field_70177_z += playerRecoilYaw * 0.1f;
                antiRecoilYaw -= playerRecoilYaw * 0.1f;
            }
        }
        RenderManager.field_85095_o = false;
        boolean thermalScopeActive = FlansModClient.isThermalScopeActive();
        boolean thermalVisionActive = FlansModClient.isThermalVisionActive();
        boolean droneStaticActive = !thermalVisionActive && RemoteDroneClientControl.isDroneStaticActive();
        boolean bl2 = droneCrtActive = !thermalVisionActive && !droneStaticActive && RemoteDroneClientControl.isFirstPersonQuadcopterView();
        if (thermalVisionActive) {
            FlansModClient.activateThermalShader();
            if (thermalScopeActive && !FlansModClient.isRidingPlaneSeat() && RemoteDroneClientControl.getActivePlane() == null) {
                FlansModClient.minecraft.field_71474_y.field_74320_O = 0;
            }
        } else if (droneStaticActive) {
            FlansModClient.activateDroneStaticShader();
        } else if (droneCrtActive) {
            FlansModClient.activateDroneCrtShader();
        } else {
            FlansModClient.deactivateThermalShader();
        }
        if (FlansModClient.minecraft.field_71439_g != null && FlansModClient.minecraft.field_71439_g.func_70115_ae()) {
            ShaderGroup test = Minecraft.func_71410_x().field_71460_t.func_147706_e();
            if (FlansModClient.minecraft.field_71439_g.field_70154_o != null && FlansModClient.minecraft.field_71439_g.field_70154_o instanceof EntitySeat) {
                EntityDriveable entityCringe = ((EntitySeat)FlansModClient.minecraft.field_71439_g.field_70154_o).driveable;
                if (FlansModClient.minecraft.field_71439_g.field_70154_o instanceof EntitySeat && entityCringe != null && entityCringe.artilleryMode) {
                    FlansModClient.minecraft.field_71474_y.field_74320_O = 1;
                }
                if (thermalVisionActive && !(entityCringe instanceof EntityPlane)) {
                    FlansModClient.minecraft.field_71474_y.field_74320_O = 0;
                }
                if (!(entityCringe instanceof EntityPlane) && (((EntitySeat)FlansModClient.minecraft.field_71439_g.field_70154_o).seatInfo.passengerZoom != 1.0f || entityCringe != null && entityCringe.aiming)) {
                    FlansModClient.minecraft.field_71474_y.field_74320_O = 0;
                }
            }
        }
        if (clientMaintenanceTicker % 20 == 0) {
            FlansModClient.pruneGunAnimations();
        }
        for (GunAnimations g : gunAnimationsRight.values()) {
            g.update();
        }
        for (GunAnimations g : gunAnimationsLeft.values()) {
            g.update();
        }
        for (Object obj : FlansModClient.minecraft.field_71441_e.field_73010_i) {
            EntityPlayer player = (EntityPlayer)obj;
            ItemStack currentItem = player.func_71045_bC();
            if (currentItem == null || !(currentItem.func_77973_b() instanceof ItemGun)) continue;
            if (player == FlansModClient.minecraft.field_71439_g && FlansModClient.minecraft.field_71474_y.field_74320_O == 0) {
                player.func_71041_bz();
                continue;
            }
            if (currentItem.func_77975_n() != EnumAction.bow && currentItem.func_77975_n() != EnumAction.block) continue;
            player.func_71008_a(currentItem, 100);
        }
        Item itemInHand = null;
        ItemStack itemstackInHand = FlansModClient.minecraft.field_71439_g.field_71071_by.func_70448_g();
        if (itemstackInHand != null) {
            itemInHand = itemstackInHand.func_77973_b();
        }
        if (!(currentScope == null || itemInHand != null && itemInHand instanceof ItemGun && ((ItemGun)itemInHand).type.getCurrentScope(itemstackInHand) == currentScope)) {
            currentScope = null;
            FlansMod.getPacketHandler().sendToServer(new PacketGunState(false));
            FlansModClient.minecraft.field_71474_y.field_74341_c = originalMouseSensitivity;
            FlansModClient.minecraft.field_71474_y.field_74320_O = originalThirdPerson;
            if (FlansModClient.minecraft.field_71439_g.field_71071_by.field_70460_b[3] == null) {
                FlansModClient.restoreOriginalFOVIfClean();
            }
        }
        FlansModClient.captureOriginalFOVIfClean();
        Minecraft mc = Minecraft.func_71410_x();
        lastZoomProgress = zoomProgress;
        if (currentScope == null) {
            zoomProgress = mc.field_71439_g != null && mc.field_71439_g.func_70694_bm() != null && mc.field_71439_g.func_70694_bm().func_77973_b() instanceof ItemGun ? (zoomProgress *= ((ItemGun)itemInHand).type.getAimTimeConstant(itemstackInHand)) : (zoomProgress *= 0.66f);
        } else if (mc.field_71439_g != null && mc.field_71439_g.func_70694_bm() != null && mc.field_71439_g.func_70694_bm().func_77973_b() instanceof ItemGun) {
            float constant = ((ItemGun)itemInHand).type.getAimTimeConstant(itemstackInHand);
            zoomProgress = Math.min(zoomProgress + (1.0f - constant) / 2.0f, 1.0f);
        } else {
            zoomProgress = 1.0f - (1.0f - zoomProgress) * 0.66f;
        }
        if (currentScope != null) {
            lastFOVZoomLevel = currentScope.hasVariableZoom() ? 1.0f : currentScope.getFOVFactor();
            float scopeZoom = currentScope.hasVariableZoom() ? lastZoomLevel : currentScope.getZoomFactor();
            float fovZoom = currentScope.hasVariableZoom() ? 1.0f : currentScope.getFOVFactor();
            scopeZoom = Math.max(1.0f, scopeZoom);
            fovZoom = Math.max(1.0f, fovZoom);
            mouseSensitivityModifier = realMouseSensitivity - realMouseSensitivity / fovZoom / scopeZoom;
            mc.field_71474_y.field_74341_c = realMouseSensitivity - mouseSensitivityModifier * zoomProgress;
        } else if (zoomProgress > 1.0E-4f) {
            mc.field_71474_y.field_74341_c = realMouseSensitivity - mouseSensitivityModifier * zoomProgress;
        } else {
            originalMouseSensitivity = realMouseSensitivity = mc.field_71474_y.field_74341_c;
            mouseSensitivityModifier = 0.0f;
        }
        PlayerData playerData = PlayerHandler.getPlayerData(minecraft.func_110432_I().func_111285_a());
        if (itemInHand instanceof ItemGun) {
            float posTime;
            float mult;
            EntityClientPlayerMP player;
            ItemGun itemGun = (ItemGun)itemInHand;
            GunType gunType = itemGun.type;
            GunAnimations gunAnimations = (GunAnimations)gunAnimationsRight.get(FlansModClient.minecraft.field_71439_g);
            if (GunAnimations.reloadTimeLeft == 0) {
                playerData.lastSprintProgress = playerData.sprintProgress;
                if (ItemGun.sprinting) {
                    if (playerData.sprintProgress < 1.0f && gunType.getRunPosTime(itemstackInHand) != 0.0f) {
                        playerData.sprintProgress += 1.0f / gunType.getRunPosTime(itemstackInHand);
                        if (playerData.sprintProgress > 1.0f) {
                            playerData.sprintProgress = 1.0f;
                        }
                    }
                } else if (playerData.sprintProgress > 0.0f) {
                    playerData.sprintProgress -= 1.0f / gunType.getRunPosTime(itemstackInHand);
                    if (playerData.sprintProgress < 0.0f) {
                        playerData.sprintProgress = 0.0f;
                    }
                }
            }
            lastCrouchProgress = crouchProgress;
            if (ItemGun.crouching) {
                if (crouchProgress < 1.0f && gunType.getRunCrouchTime(itemstackInHand) != 0.0f && (crouchProgress += 1.0f / gunType.getRunCrouchTime(itemstackInHand)) > 1.0f) {
                    crouchProgress = 1.0f;
                }
            } else if (crouchProgress > 0.0f && (crouchProgress -= 1.0f / gunType.getRunCrouchTime(itemstackInHand)) < 0.0f) {
                crouchProgress = 0.0f;
            }
            lastJumpProgress = jumpProgress;
            if (Minecraft.func_71410_x().field_71439_g != null && !Minecraft.func_71410_x().field_71439_g.field_70122_E) {
                if (jumpProgress < 1.0f && (jumpProgress = 1.0f - (1.0f - jumpProgress) * 0.5f) > 1.0f) {
                    jumpProgress = 1.0f;
                }
            } else if (jumpProgress > 0.0f && (jumpProgress *= 0.5f) < 1.0E-4f) {
                jumpProgress = 0.0f;
            }
            if ((player = Minecraft.func_71410_x().field_71439_g) != null) {
                lastMouseOffsetX = mouseOffsetX;
                lastMouseOffsetY = mouseOffsetY;
                if (!hasLastPlayerRot) {
                    lastPlayerYaw = player.field_70177_z;
                    lastPlayerPitch = player.field_70125_A;
                    hasLastPlayerRot = true;
                }
                float deltaYaw = MathHelper.func_76142_g((float)(player.field_70177_z - lastPlayerYaw));
                float deltaPitch = player.field_70125_A - lastPlayerPitch;
                lastPlayerYaw = player.field_70177_z;
                lastPlayerPitch = player.field_70125_A;
                float inputStrength = 0.04f;
                float damping = 0.68f;
                float returnStrength = 0.78f;
                float maxOffset = 1.5f;
                mouseSwayVelX += deltaYaw * inputStrength;
                mouseSwayVelY += deltaPitch * inputStrength;
                mouseOffsetX += (mouseSwayVelX *= damping);
                mouseOffsetY += (mouseSwayVelY *= damping);
                mouseOffsetX = MathHelper.func_76131_a((float)mouseOffsetX, (float)(-maxOffset), (float)maxOffset);
                mouseOffsetY = MathHelper.func_76131_a((float)mouseOffsetY, (float)(-maxOffset), (float)maxOffset);
                mouseOffsetX *= returnStrength;
                mouseOffsetY *= returnStrength;
                lastGunBob = gunBob;
                lastGunBobSpeed = gunBobSpeed;
                float speed = (float)Math.sqrt(player.field_70159_w * player.field_70159_w + player.field_70179_y * player.field_70179_y);
                float targetBob = player.field_70122_E && speed > 0.05f ? 1.0f : 0.0f;
                gunBob += (targetBob - gunBob) * 0.58f;
                float targetSpeed = Math.min(speed * 4.0f, 1.0f);
                gunBobSpeed += (targetSpeed - gunBobSpeed) * 0.25f;
            }
            lastStanceProgress = stanceProgress;
            if (ItemGun.sprinting && !ItemGun.crouching && gunAnimations != null && !gunAnimations.reloading && currentScope == null && gunAnimations.stanceTimer == 0) {
                if (stanceProgress < 1.0f && gunType.getRunPosTime(itemstackInHand) != 0.0f && (stanceProgress += 1.0f / gunType.getRunPosTime(itemstackInHand)) > 1.0f) {
                    stanceProgress = 1.0f;
                }
            } else if (stanceProgress > 0.0f && (stanceProgress = (float)((double)stanceProgress * ((double)(mult = ((posTime = gunType.getRunPosTime(itemstackInHand)) - 1.0f) / (posTime + 1.0f) * 0.8f) < 0.5 ? 0.5 : (double)mult))) < 1.0E-4f) {
                stanceProgress = 0.0f;
            }
        }
        if (FlansModClient.minecraft.field_71439_g.field_70154_o instanceof IControllable) {
            inPlane = true;
            if (FlansModClient.minecraft.field_71439_g.field_70154_o instanceof IControllable) {
                try {
                    ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)FlansModClient.minecraft.field_71460_t, (Object)Float.valueOf(((IControllable)FlansModClient.minecraft.field_71439_g.field_70154_o).getCameraDistance()), (String[])new String[]{"thirdPersonDistance", "E", "field_78490_B"});
                }
                catch (Exception e) {
                    FlansModClient.log("I forgot to update obfuscated reflection D:");
                    throw new RuntimeException(e);
                }
            }
        } else if (inPlane) {
            try {
                ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)FlansModClient.minecraft.field_71460_t, (Object)Float.valueOf(4.0f), (String[])new String[]{"thirdPersonDistance", "E", "field_78490_B"});
            }
            catch (Exception e) {
                FlansModClient.log("I forgot to update obfuscated reflection D:");
                throw new RuntimeException(e);
            }
            inPlane = false;
        }
        if (controlModeSwitchTimer > 0) {
            --controlModeSwitchTimer;
        }
    }

    private static void setEntityRendererCameraZoom(double cameraZoom) throws IllegalAccessException {
        if (entityRendererCameraZoomField == null) {
            String[] mappedFieldNames = ObfuscationReflectionHelper.remapFieldNames((String)EntityRenderer.class.getName(), (String[])new String[]{"cameraZoom", "af", "field_78503_V"});
            entityRendererCameraZoomField = ReflectionHelper.findField(EntityRenderer.class, (String[])mappedFieldNames);
        }
        if (entityRendererCameraZoomField.getType() == Double.TYPE) {
            entityRendererCameraZoomField.setDouble(FlansModClient.minecraft.field_71460_t, cameraZoom);
        } else if (entityRendererCameraZoomField.getType() == Float.TYPE) {
            entityRendererCameraZoomField.setFloat(FlansModClient.minecraft.field_71460_t, (float)cameraZoom);
        } else {
            entityRendererCameraZoomField.set(FlansModClient.minecraft.field_71460_t, cameraZoom);
        }
    }

    /*
     * Unable to fully structure code
     */
    public static void renderTick(float smoothing) {
        FlansModClient.updateFancyVehicleScreenShake();
        zoomChanging = Math.abs(FlansModClient.zoomProgress - FlansModClient.lastZoomProgress) > 1.0E-4f;
        calibrationZoomActive = FlansModClient.ironSightCalibration != false && FlansModClient.ironSightCalibrationViewZoom > 1.0001f;
        shaking = Math.abs(FlansModClient.screenShakeFOVOffset) > 1.0E-4f;
        fovZoomActive = FlansModClient.currentScope != null || FlansModClient.zoomProgress > 1.0E-4f || FlansModClient.lastZoomProgress > 1.0E-4f || shaking != false;
        v0 = cameraZoomActive = fovZoomActive != false || calibrationZoomActive != false || FlansModClient.ironSightCalibrationCameraZoomApplied != false;
        if (zoomChanging || cameraZoomActive) {
            actualZoomProgress = FlansModClient.lastZoomProgress + (FlansModClient.zoomProgress - FlansModClient.lastZoomProgress) * smoothing;
            botchedZoomProgress = FlansModClient.zoomProgress > 0.8f ? 1.0f : 0.0f;
            pictureInPictureScope = PictureInPictureEffect.usesModelLens(FlansModClient.currentScope);
            targetCameraZoom = pictureInPictureScope != false ? 1.0 : (double)FlansModClient.lastZoomLevel;
            targetFOVZoom = pictureInPictureScope != false ? 1.0f : FlansModClient.lastFOVZoomLevel;
            zoomLevel = (double)botchedZoomProgress * targetCameraZoom + (double)(1.0f - botchedZoomProgress);
            FOVZoomLevel = actualZoomProgress * targetFOVZoom + (1.0f - actualZoomProgress);
            if (Math.abs(zoomLevel - 1.0) < 0.009999999776482582) {
                zoomLevel = 1.0;
            }
            scopeZoomChanged = FlansModClient.currentScope != null && (Double.isNaN(FlansModClient.lastAppliedInfantryCameraZoom) != false || Math.abs(zoomLevel - FlansModClient.lastAppliedInfantryCameraZoom) > 1.0E-4);
            try {
                if (zoomChanging || scopeZoomChanged || calibrationZoomActive || FlansModClient.ironSightCalibrationCameraZoomApplied) {
                    cameraZoom = calibrationZoomActive != false ? (double)FlansModClient.ironSightCalibrationViewZoom : zoomLevel;
                    FlansModClient.setEntityRendererCameraZoom(cameraZoom);
                    FlansModClient.ironSightCalibrationCameraZoomApplied = calibrationZoomActive;
                    v1 = FlansModClient.lastAppliedInfantryCameraZoom = FlansModClient.currentScope == null ? NaN : zoomLevel;
                }
                if (fovZoomActive) {
                    baseFOV = ((FlansModClient.originalFOV * 40.0f + 70.0f) / FOVZoomLevel - 70.0f) / 40.0f;
                    FlansModClient.minecraft.field_71474_y.field_74334_X = baseFOV + (shaking != false ? FlansModClient.screenShakeFOVOffset : 0.0f);
                    FlansModClient.fovWasModifiedByFlans = true;
                }
                if (!FlansModClient.fovWasModifiedByFlans) ** GOTO lbl39
                FlansModClient.minecraft.field_71474_y.field_74334_X = FlansModClient.originalFOV;
                FlansModClient.fovWasModifiedByFlans = false;
            }
            catch (Exception e) {
                FlansModClient.log("I forgot to update obfuscated reflection D:");
                throw new RuntimeException(e);
            }
        } else if (FlansModClient.fovWasModifiedByFlans) {
            FlansModClient.minecraft.field_71474_y.field_74334_X = FlansModClient.originalFOV;
            FlansModClient.fovWasModifiedByFlans = false;
        }
lbl39:
        // 6 sources

        if (FlansModClient.minecraft.field_71439_g != null && FlansModClient.minecraft.field_71439_g.func_70694_bm() != null && FlansModClient.minecraft.field_71439_g.func_70694_bm().func_77973_b() instanceof ItemGun) {
            FlansModClient.minecraft.field_71439_g.field_71109_bG = 0.0f;
            FlansModClient.minecraft.field_71439_g.field_70726_aT = 0.0f;
        }
        FlansModClient.updateModernSuppression();
        if (FlansModClient.minecraft.field_71439_g != null && (double)FlansModClient.cringe < 1.01 && (stack = FlansModClient.minecraft.field_71439_g.field_71071_by.field_70460_b[3]) != null && stack.func_77973_b() instanceof ItemTeamArmour) {
            cringe = ((ItemTeamArmour)stack.func_77973_b()).type;
            if ((double)(cringe.faceArmor / cringe.headArmor) <= 0.1 || cringe.faceArmor == 1.0f || cringe.faceArmor == 0.0f) {
                if (FlansModClient.minecraft.field_71474_y.field_74334_X > 100.0f) {
                    FlansModClient.minecraft.field_71474_y.field_74334_X = 110.0f;
                    FlansModClient.pupperino = 110.0f;
                }
            } else if ((double)(cringe.faceArmor / cringe.headArmor) > 0.1 && (double)(cringe.faceArmor / cringe.headArmor) <= 0.3) {
                if (FlansModClient.minecraft.field_71474_y.field_74334_X > 95.0f) {
                    FlansModClient.minecraft.field_71474_y.field_74334_X = 95.0f;
                    FlansModClient.pupperino = 95.0f;
                }
            } else if ((double)(cringe.faceArmor / cringe.headArmor) > 0.3 && (double)(cringe.faceArmor / cringe.headArmor) <= 0.6) {
                if (FlansModClient.minecraft.field_71474_y.field_74334_X > 80.0f) {
                    FlansModClient.minecraft.field_71474_y.field_74334_X = 80.0f;
                    FlansModClient.pupperino = 80.0f;
                }
            } else if ((double)(cringe.faceArmor / cringe.headArmor) > 0.6 && (double)(cringe.faceArmor / cringe.headArmor) <= 0.8) {
                FlansModClient.minecraft.field_71474_y.field_74334_X = 65.0f;
                FlansModClient.pupperino = 65.0f;
            } else if ((double)(cringe.faceArmor / cringe.headArmor) > 0.8 && cringe.faceArmor / cringe.headArmor <= 100.0f) {
                FlansModClient.minecraft.field_71474_y.field_74334_X = 55.0f;
                FlansModClient.pupperino = 55.0f;
            } else {
                FlansModClient.pupperino = 70.0f;
            }
        }
    }

    public static void captureMouseSensitivity() {
        if (minecraft == null || FlansModClient.minecraft.field_71474_y == null) {
            return;
        }
        if (zoomProgress <= 1.0E-4f) {
            realMouseSensitivity = FlansModClient.minecraft.field_71474_y.field_74341_c;
        }
        originalMouseSensitivity = realMouseSensitivity;
    }

    @SubscribeEvent
    public void chatMessage(ClientChatReceivedEvent event) {
        if (event.message.func_150260_c().equals("#flansmod")) {
            event.setCanceled(true);
        }
    }

    private static boolean checkFileExists(File file) {
        if (!file.exists()) {
            try {
                file.createNewFile();
            }
            catch (Exception e) {
                FlansMod.log("Failed to create file");
                FlansMod.log(file.getAbsolutePath());
            }
            return false;
        }
        return true;
    }

    public static boolean flipControlMode() {
        if (controlModeSwitchTimer > 0) {
            return false;
        }
        controlModeMouse = !controlModeMouse;
        FMLClientHandler.instance().getClient().func_147108_a((GuiScreen)(controlModeMouse ? new GuiDriveableController((IControllable)FMLClientHandler.instance().getClient().field_71439_g.field_70154_o) : null));
        controlModeSwitchTimer = 40;
        return true;
    }

    public static void setControlModeMouse(boolean enabled) {
        controlModeMouse = enabled;
        Minecraft mc = FMLClientHandler.instance().getClient();
        if (mc.field_71439_g != null && mc.field_71439_g.field_70154_o instanceof IControllable) {
            mc.func_147108_a((GuiScreen)(enabled ? new GuiDriveableController((IControllable)mc.field_71439_g.field_70154_o) : null));
        }
    }

    public static void reloadModels(boolean reloadSkins) {
        for (InfoType type : InfoType.infoTypes) {
            type.reloadModel();
        }
        if (reloadSkins) {
            proxy.forceReload();
        }
    }

    public static Team getTeam(int spawnerTeamID) {
        if (teamInfo == null) {
            return null;
        }
        return teamInfo.getTeam(spawnerTeamID);
    }

    public static boolean isCurrentMap(String map) {
        if (teamInfo != null) {
            PacketTeamInfo teamInfo = FlansModClient.teamInfo;
            if (PacketTeamInfo.mapShortName != null) {
                PacketTeamInfo teamInfo2 = FlansModClient.teamInfo;
                if (PacketTeamInfo.mapShortName.equals(map)) {
                    return true;
                }
            }
        }
        return false;
    }

    @SideOnly(value=Side.CLIENT)
    public static EntityFX getParticle(String s, World w, double x, double y, double z) {
        Minecraft mc = Minecraft.func_71410_x();
        Object fx = null;
        if (s.equals("hugeexplosion")) {
            fx = new EntityHugeExplodeFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("largeexplode")) {
            fx = new EntityLargeExplodeFX(mc.field_71446_o, w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("fireworksSpark")) {
            fx = new EntityFireworkSparkFX(w, x, y, z, 0.0, 0.0, 0.0, mc.field_71452_i);
        } else if (s.equals("bubble")) {
            fx = new EntityBubbleFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("suspended")) {
            fx = new EntitySuspendFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("faggot")) {
            fx = new EntityAfterburn(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("arabe")) {
            fx = new EntitySmokeBurst(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("protoFlame")) {
            fx = new EntityFMFlame(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("nuclear")) {
            fx = new EntityFMNuke(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("NuFlash")) {
            fx = new EntityNuFlash(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("NuMuzzle")) {
            fx = new EntityNuMuzzle(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("NuSpark")) {
            fx = new EntityNuSpark(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("TurretTest")) {
            fx = new EntityTurretTest(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("shippuDeath")) {
            fx = new EntityshipDeath(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("tankkuDeath")) {
            fx = new EntitytankDeath(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("lockederino")) {
            fx = new EntityLocked(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("waterSmoke")) {
            fx = new EntityWaterSmoke(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("waterSmokeMini")) {
            fx = new EntityWaterSmokeMini(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("smokeShell")) {
            fx = new EntitySmokeShell(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("smokeShellMustard")) {
            fx = new EntitySmokeShellMustard(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("smokeShellChlorine")) {
            fx = new EntitySmokeShellChlorine(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("smallSmoke")) {
            fx = new EntitySmallSmoke(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("shipSmoke")) {
            fx = new EntityShipSmoke(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("casing")) {
            fx = new EntityShellCasing(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("blood")) {
            fx = new Entityblood(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("overkill")) {
            fx = new EntityOverKill(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("depthsuspend")) {
            fx = new EntityAuraFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("townaura")) {
            fx = new EntityAuraFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("crit")) {
            fx = new EntityCritFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("magicCrit")) {
            fx = new EntityCritFX(w, x, y, z, 0.0, 0.0, 0.0);
            fx.func_70538_b(fx.func_70534_d() * 0.3f, fx.func_70542_f() * 0.8f, fx.func_70535_g());
            fx.func_94053_h();
        } else if (s.equals("smoke")) {
            fx = new EntitySmokeFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("mobSpell")) {
            fx = new EntitySpellParticleFX(w, x, y, z, 0.0, 0.0, 0.0);
            fx.func_70538_b(0.0f, 0.0f, 0.0f);
        } else if (s.equals("mobSpellAmbient")) {
            fx = new EntitySpellParticleFX(w, x, y, z, 0.0, 0.0, 0.0);
            fx.func_82338_g(0.15f);
            fx.func_70538_b(0.0f, 0.0f, 0.0f);
        } else if (s.equals("spell")) {
            fx = new EntitySpellParticleFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("instantSpell")) {
            fx = new EntitySpellParticleFX(w, x, y, z, 0.0, 0.0, 0.0);
            ((EntitySpellParticleFX)fx).func_70589_b(144);
        } else if (s.equals("witchMagic")) {
            fx = new EntitySmokeFX(w, x, y, z, 0.0, 0.0, 0.0);
            ((EntitySpellParticleFX)fx).func_70589_b(144);
            float f = w.field_73012_v.nextFloat() * 0.5f + 0.35f;
            fx.func_70538_b(1.0f * f, 0.0f * f, 1.0f * f);
        } else if (s.equals("note")) {
            fx = new EntityNoteFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("portal")) {
            fx = new EntityPortalFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("enchantmenttable")) {
            fx = new EntityEnchantmentTableParticleFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("explode")) {
            fx = new EntityExplodeFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("flame")) {
            fx = new EntityFlameFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("lava")) {
            fx = new EntityLavaFX(w, x, y, z);
        } else if (s.equals("footstep")) {
            fx = new EntityFootStepFX(mc.field_71446_o, w, x, y, z);
        } else if (s.equals("splash")) {
            fx = new EntitySplashFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("wake")) {
            fx = new EntityFishWakeFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("largesmoke")) {
            fx = new EntitySmokeFX(w, x, y, z, 0.0, 0.0, 0.0, 2.5f);
        } else if (s.equals("cloud")) {
            fx = new EntityCloudFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("reddust")) {
            fx = new EntityReddustFX(w, x, y, z, 0.0f, 0.0f, 0.0f);
        } else if (s.equals("snowballpoof")) {
            fx = new EntityBreakingFX(w, x, y, z, Items.field_151126_ay);
        } else if (s.equals("dripWater")) {
            fx = new EntityDropParticleFX(w, x, y, z, Material.field_151586_h);
        } else if (s.equals("dripLava")) {
            fx = new EntityDropParticleFX(w, x, y, z, Material.field_151587_i);
        } else if (s.equals("snowshovel")) {
            fx = new EntitySnowShovelFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("slime")) {
            fx = new EntityBreakingFX(w, x, y, z, Items.field_151123_aH);
        } else if (s.equals("heart")) {
            fx = new EntityHeartFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("angryVillager")) {
            fx = new EntityHeartFX(w, x, y, z, 0.0, 0.0, 0.0);
            fx.func_70536_a(81);
            fx.func_70538_b(1.0f, 1.0f, 1.0f);
        } else if (s.equals("happyVillager")) {
            fx = new EntityAuraFX(w, x, y, z, 0.0, 0.0, 0.0);
            fx.func_70536_a(82);
            fx.func_70538_b(1.0f, 1.0f, 1.0f);
        } else if (s.equals("snowshovel")) {
            fx = new EntitySnowShovelFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("snowshovel")) {
            fx = new EntitySnowShovelFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.equals("snowshovel")) {
            fx = new EntitySnowShovelFX(w, x, y, z, 0.0, 0.0, 0.0);
        } else if (s.startsWith("iconcrack_")) {
            String[] astring = s.split("_", 3);
            int j = Integer.parseInt(astring[1]);
            if (astring.length > 2) {
                int k = Integer.parseInt(astring[2]);
                fx = new EntityBreakingFX(w, x, y, z, 0.0, 0.0, 0.0, Item.func_150899_d((int)j), k);
            } else {
                fx = new EntityBreakingFX(w, x, y, z, 0.0, 0.0, 0.0, Item.func_150899_d((int)j), 0);
            }
        } else if (s.startsWith("blockcrack_")) {
            String[] astring = s.split("_", 3);
            Block block = Block.func_149729_e((int)Integer.parseInt(astring[1]));
            int k = Integer.parseInt(astring[2]);
            fx = new EntityDiggingFX(w, x, y, z, 0.0, 0.0, 0.0, block, k).func_90019_g(k);
        } else if (s.startsWith("blockdust_")) {
            String[] astring = s.split("_", 3);
            Block block = Block.func_149729_e((int)Integer.parseInt(astring[1]));
            int k = Integer.parseInt(astring[2]);
            fx = new EntityBlockDustFX(w, x, y, z, 0.0, 0.0, 0.0, block, k).func_90019_g(k);
        }
        if (mc.field_71474_y.field_74347_j) {
            fx.field_70155_l = 200.0;
        }
        if (fx != null) {
            mc.field_71452_i.func_78873_a((EntityFX)fx);
        }
        return fx;
    }

    public static GunAnimations getGunAnimations(EntityLivingBase living, boolean offHand) {
        GunAnimations animations = null;
        if (offHand) {
            if (gunAnimationsLeft.containsKey(living)) {
                animations = (GunAnimations)gunAnimationsLeft.get(living);
            } else {
                animations = new GunAnimations();
                gunAnimationsLeft.put(living, animations);
            }
        } else if (gunAnimationsRight.containsKey(living)) {
            animations = (GunAnimations)gunAnimationsRight.get(living);
        } else {
            animations = new GunAnimations();
            gunAnimationsRight.put(living, animations);
        }
        return animations;
    }

    public static boolean isFOVClean() {
        return currentScope == null && Math.abs(zoomProgress) < 1.0E-4f && Math.abs(lastZoomProgress) < 1.0E-4f && Math.abs(screenShakeFOVOffset) < 1.0E-4f;
    }

    public static void captureOriginalFOVIfClean() {
        if (minecraft != null && FlansModClient.minecraft.field_71474_y != null && FlansModClient.isFOVClean()) {
            if (fovWasModifiedByFlans) {
                FlansModClient.minecraft.field_71474_y.field_74334_X = originalFOV;
                fovWasModifiedByFlans = false;
                return;
            }
            originalFOV = FlansModClient.minecraft.field_71474_y.field_74334_X;
        }
    }

    public static void restoreOriginalFOVIfClean() {
        if (minecraft != null && FlansModClient.minecraft.field_71474_y != null && FlansModClient.isFOVClean()) {
            FlansModClient.minecraft.field_71474_y.field_74334_X = originalFOV;
            fovWasModifiedByFlans = false;
        }
    }

    public static void setAimType(AimType aimInputType) {
        Property cw = FlansMod.configFile.get("Input Settings", "Aim Type", "toggle", "The type of aiming that you want to use 'toggle' or 'hold'");
        cw.set(aimInputType.toString());
        FlansMod.configFile.save();
        aimType = aimInputType;
    }

    public static void setAimButton(FlanMouseButton buttonInput) {
        Property cw = FlansMod.configFile.get("Input Settings", "Aim Button", "right", "The mouse button used to aim a gun 'left' or 'right'");
        cw.set(buttonInput.toString());
        FlansMod.configFile.save();
        aimButton = buttonInput;
    }

    public static void setFireButton(FlanMouseButton buttonInput) {
        Property cw = FlansMod.configFile.get("Input Settings", "Fire Button", "left", "The mouse button used to fire a gun 'left' or 'right'");
        cw.set(buttonInput.toString());
        FlansMod.configFile.save();
        fireButton = buttonInput;
    }

    public static void setCombineAmmoOnReload(boolean combineAmmoOnReload) {
        Property cw = FlansMod.configFile.get("Input Settings", "Combine Ammo On Reload", true, "Whether or not to combine unloaded magazines with damaged magazines in the inventory");
        cw.set(combineAmmoOnReload);
        FlansMod.configFile.save();
        FlansModClient.combineAmmoOnReload = combineAmmoOnReload;
    }

    public static void setAmmoToUpperInventoryOnReload(boolean ammoToUpperInventoryOnReload) {
        Property cw = FlansMod.configFile.get("Input Settings", "Ammo To Upper Inventory On Reload", true, "Whether or not to first try to put unloaded ammo in the upper inventory instead of the hotbar");
        cw.set(ammoToUpperInventoryOnReload);
        FlansMod.configFile.save();
        FlansModClient.ammoToUpperInventoryOnReload = ammoToUpperInventoryOnReload;
    }

    public static void setBloodParticles(boolean bloodParticles) {
        Property cw = FlansMod.configFile.get("Input Settings", "Render Blood Particles", true, "Whether or not to render blood particles");
        cw.set(bloodParticles);
        FlansMod.configFile.save();
        renderBloodParticles = bloodParticles;
    }

    public static void setTransparentTextures(boolean textures) {
        Property cw = FlansMod.configFile.get("Input Settings", "Render Transparent Textures", false, "Render transparent textures (performance-heavy)");
        cw.set(textures);
        FlansMod.configFile.save();
        allowTransparentTextures = textures;
    }

    static {
        shotState = -1;
        lastBulletReload = 0;
        lastLoopReloadSoundIndex = -1;
        lingerSecondaryAmmoTicks = 0;
        playedReloadEndSound = false;
        vehicleEngineRevs = 14539;
        currentScope = null;
        ironSightCalibration = false;
        ironSightCalibrationAdsLock = false;
        ironSightCalibrationViewZoom = 1.0f;
        ironSightCalibrationCameraZoomApplied = false;
        lastAppliedInfantryCameraZoom = Double.NaN;
        zoomProgress = 0.0f;
        lastZoomProgress = 0.0f;
        stanceProgress = 0.0f;
        thermalRenderGlowActive = false;
        thermalRenderPassActive = false;
        THERMAL_MASK_COLOR = FlansModClient.createThermalMaskColor();
        THERMAL_COLD_MASK_COLOR = FlansModClient.createThermalColdMaskColor();
        THERMAL_SHADER_WHITE = new ResourceLocation("shaders/post/thermal.json");
        THERMAL_SHADER_GREEN = new ResourceLocation("shaders/post/thermal_green.json");
        THERMAL_SHADER_RED = new ResourceLocation("shaders/post/thermal_red.json");
        THERMAL_SHADER_WHITE_GEN1 = new ResourceLocation("shaders/post/thermal_gen1.json");
        THERMAL_SHADER_GREEN_GEN1 = new ResourceLocation("shaders/post/thermal_green_gen1.json");
        THERMAL_SHADER_RED_GEN1 = new ResourceLocation("shaders/post/thermal_red_gen1.json");
        THERMAL_SHADER_WHITE_GEN3 = new ResourceLocation("shaders/post/thermal_gen3.json");
        THERMAL_SHADER_GREEN_GEN3 = new ResourceLocation("shaders/post/thermal_green_gen3.json");
        THERMAL_SHADER_RED_GEN3 = new ResourceLocation("shaders/post/thermal_red_gen3.json");
        DRONE_CRT_SHADER = new ResourceLocation("shaders/post/drone_crt.json");
        DRONE_STATIC_SHADER = new ResourceLocation("shaders/post/drone_static.json");
        activeThermalShader = null;
        activeThermalShaderGroup = null;
        lastStanceProgress = 0.0f;
        lastZoomLevel = 1.0f;
        lastFOVZoomLevel = 1.0f;
        cringe = 1.0f;
        pupperino = 69.0f;
        fovInitialized = false;
        originalMouseSensitivity = 0.5f;
        originalFOV = 90.0f;
        previousFOV = 90.0f;
        originalThirdPerson = 0;
        inPlane = false;
        teamsScoreGUILock = 0;
        rand = new Random();
        combineAmmoOnReload = true;
        ammoToUpperInventoryOnReload = true;
        renderBloodParticles = true;
        allowTransparentTextures = false;
        minecraft = FMLClientHandler.instance().getClient();
        originalPitch = 0.0f;
        netRecoil = 0.0f;
        hitMarker = false;
        hitMarkerHeadshot = false;
        hitMarkerPenAmount = 0;
        hitMarkerExplosion = false;
        reloadStart = false;
        reloadSound = new HashMap();
        mouseOffsetX = 0.0f;
        mouseOffsetY = 0.0f;
        lastMouseOffsetX = 0.0f;
        lastMouseOffsetY = 0.0f;
        mouseSwayVelX = 0.0f;
        mouseSwayVelY = 0.0f;
        lastPlayerYaw = 0.0f;
        lastPlayerPitch = 0.0f;
        hasLastPlayerRot = false;
        gunBob = 0.0f;
        lastGunBob = 0.0f;
        gunBobSpeed = 0.0f;
        lastGunBobSpeed = 0.0f;
        crouchProgress = 0.0f;
        lastCrouchProgress = 0.0f;
        jumpProgress = 0.0f;
        lastJumpProgress = 0.0f;
        mouseSensitivityModifier = 0.0f;
        realMouseSensitivity = 0.5f;
        detachedGunSmokeList = new GunSmoke[64];
        currentDetachedSmokeIndex = 0;
        gunCaseList = new GunCase[64];
        currentCaseIndex = 0;
        recoilElevator = 0.0f;
        sustainedElevator = 0.0f;
        firstShotRecoil = 0.0f;
        lamperino = 0;
        clientMaintenanceTicker = 0;
        starStruck = false;
        screenShakeFOVOffset = 0.0f;
        screenShakeUsesSustainedRecoil = true;
        fovWasModifiedByFlans = false;
        playerRecoil = new GunType.GunRecoil();
        smoothShakePitch = 0.0f;
        smoothShakeYaw = 0.0f;
        smoothShakePitchVelocity = 0.0f;
        smoothShakeYawVelocity = 0.0f;
        smoothShakeRandom = new Random();
        fancyVehicleShakeStartedAt = -1L;
        fancyVehicleShakeDurationMs = 0L;
        fancyVehicleShakeIntensity = 0.0f;
        fancyVehicleShakePitchApplied = 0.0f;
        fancyVehicleShakeYawApplied = 0.0f;
        suppressionLevel = 0.0f;
        suppressionShakeLevel = 0.0f;
        suppressionSide = 0.0f;
        suppressionKickPitch = 0.0f;
        suppressionKickYaw = 0.0f;
        suppressionRenderPitch = 0.0f;
        suppressionRenderYaw = 0.0f;
        suppressionCameraReflectionFailed = false;
        suppressionLastUpdate = -1L;
        suppressionLastImpulse = -1L;
    }
}

