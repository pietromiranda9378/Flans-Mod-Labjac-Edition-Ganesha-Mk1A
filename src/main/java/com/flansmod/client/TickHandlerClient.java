/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.FMLClientHandler
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.common.ObfuscationReflectionHelper
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$ClientTickEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$RenderTickEvent
 *  cpw.mods.fml.common.network.FMLNetworkEvent$ClientConnectedToServerEvent
 *  cpw.mods.fml.relauncher.Side
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelDuplexHandler
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiGameOver
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.ActiveRenderInfo
 *  net.minecraft.client.renderer.EntityRenderer
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.entity.RenderItem
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.play.server.S13PacketDestroyEntities
 *  net.minecraft.network.play.server.S1BPacketEntityAttach
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.MouseHelper
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.EnumSkyBlock
 *  net.minecraftforge.client.event.GuiOpenEvent
 *  net.minecraftforge.client.event.MouseEvent
 *  net.minecraftforge.client.event.RenderGameOverlayEvent
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$ElementType
 *  net.minecraftforge.common.MinecraftForge
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client;

import com.flansmod.client.ClientProxy;
import com.flansmod.client.EntityCamera;
import com.flansmod.client.FlansModClient;
import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.client.KeyInputHandler;
import com.flansmod.client.PictureInPictureEffect;
import com.flansmod.client.RemoteDroneClientControl;
import com.flansmod.client.gui.GuiDriveableController;
import com.flansmod.client.gui.teams.GuiConquestDeploy;
import com.flansmod.client.gui.teams.GuiDominationHud;
import com.flansmod.client.gui.teams.GuiRankUpPopup;
import com.flansmod.client.gui.teams.GuiTeamScores;
import com.flansmod.client.model.ModelVehicle;
import com.flansmod.client.model.RenderFlag;
import com.flansmod.client.model.RenderGun;
import com.flansmod.client.teams.ClientTeamsData;
import com.flansmod.client.teams.JourneyMapCapturePointHook;
import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.driveables.DriveableData;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.EnumPlaneMode;
import com.flansmod.common.driveables.EnumWeaponType;
import com.flansmod.common.driveables.PilotGun;
import com.flansmod.common.driveables.Seat;
import com.flansmod.common.driveables.ShootPoint;
import com.flansmod.common.driveables.VehicleType;
import com.flansmod.common.driveables.mechas.EntityMecha;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.BulletType;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemBullet;
import com.flansmod.common.guns.ItemGrenade;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.raytracing.BulletHit;
import com.flansmod.common.network.PacketGrenadeThrow;
import com.flansmod.common.network.PacketSeatKickDetected;
import com.flansmod.common.network.PacketSeatMountConfirm;
import com.flansmod.common.network.PacketSeatUpdates;
import com.flansmod.common.network.PacketTeamInfo;
import com.flansmod.common.teams.EntityGunItem;
import com.flansmod.common.teams.GameType;
import com.flansmod.common.teams.ItemTeamArmour;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.vector.Vector3f;
import com.flansmod.common.vector.Vector3i;
import com.hfr.render.hud.RenderRVIOverlay;
import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.ObfuscationReflectionHelper;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.common.network.FMLNetworkEvent;
import cpw.mods.fml.relauncher.Side;
import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import java.io.File;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGameOver;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MouseHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.EnumSkyBlock;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import org.lwjgl.BufferUtils;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class TickHandlerClient {
    private static final float FCS_REFERENCE_WIDTH = 960.0f;
    private static final float FCS_REFERENCE_HEIGHT = 540.0f;
    public static final ResourceLocation offHand = new ResourceLocation("flansmod", "gui/offHand.png");
    private static final ResourceLocation vehicleKillPlane = new ResourceLocation("flansmod", "gui/vehicleKillPlane.png");
    private static final ResourceLocation vehicleKillHelicopter = new ResourceLocation("flansmod", "gui/vehicleKillHelicopter.png");
    private static final ResourceLocation vehicleKillTank = new ResourceLocation("flansmod", "gui/vehicleKillTank.png");
    private static final ResourceLocation vehicleKillShip = new ResourceLocation("flansmod", "gui/vehicleKillShip.png");
    public static ArrayList<Vector3i> blockLightOverrides = new ArrayList();
    public static ArrayList<Vector3i> vehicleLightOverrides = new ArrayList();
    public static int lightOverrideRefreshRate = 5;
    public static int vehicleLightOverrideRefreshRate = 1;
    int tickcount = 0;
    int tickcountflash = 0;
    int tickcountWounded = 0;
    boolean isInFlash;
    int flashTime;
    EntityPlayer entityPlayerFlash;
    private static GuiScreen guiDriveableController = null;
    public static float cringeBlood = 100.0f;
    public static float cringeHemorrhaging = 0.0f;
    public static int cringeAddedWeight = 0;
    public static int killsTotal = 0;
    private int lastLocalSeatId = -1;
    private int lastLocalDriveableId = -1;
    private boolean wasRidingFlanSeat = false;
    private long lastSeatKickReportTime = 0L;
    private long seatKickProtectionUntil = 0L;
    private int seatKickProtectionDimension = Integer.MIN_VALUE;
    private static final long SEAT_KICK_DESTROY_GRACE_MS = 30000L;
    public static int pendingForceSeatId = -1;
    public static int pendingForceDriveableId = -1;
    public static long pendingForceMountTime = 0L;
    private static boolean fcsRangeRequested = false;
    private static boolean fcsResetRequested = false;
    private boolean fcsResetKeyHeld = false;
    private int fcsLasedEntityId = -1;
    private int fcsLasedSeatId = -1;
    private boolean fcsHasLasedRange = false;
    private boolean fcsHasLiveRange = false;
    private static boolean fcsRangeCleared = false;
    private float fcsLiveRange = 0.0f;
    private float fcsLiveHorizontalRange = 0.0f;
    private float fcsLiveVerticalRange = 0.0f;
    private double fcsLiveTargetX = 0.0;
    private double fcsLiveTargetY = 0.0;
    private double fcsLiveTargetZ = 0.0;
    private float fcsLasedRange = 0.0f;
    private float fcsLasedHorizontalRange = 0.0f;
    private float fcsLasedVerticalRange = 0.0f;
    private float fcsLasedMarkerOffset = 0.0f;
    private float fcsLasedBulletSpeed = 0.0f;
    private float fcsLasedShellMultiplier = 1.0f;
    private float fcsLasedFallSpeed = 1.0f;
    private float fcsLasedDrag = 1.0f;
    private float fcsLasedVerticalDrag = 1.0f;
    private float fcsLasedSpread = 0.0f;
    private float fcsCoaxMarkerOffset = 0.0f;
    private float fcsCoaxBulletSpeed = 0.0f;
    private float fcsCoaxShellMultiplier = 1.0f;
    private float fcsCoaxFallSpeed = 1.0f;
    private float fcsCoaxDrag = 1.0f;
    private float fcsCoaxVerticalDrag = 1.0f;
    private float fcsCoaxSpread = 0.0f;
    private float fcsBarrelPitchOffset = 0.0f;
    private float fcsBarrelRawPitchOffset = 0.0f;
    private float fcsBarrelLinePitch = 0.0f;
    private float fcsBarrelSolutionPitch = 0.0f;
    private float fcsBarrelTargetPitch = 0.0f;
    private float fcsBarrelCurrentPitch = 0.0f;
    private float fcsBarrelPitchError = 0.0f;
    private float fcsBarrelAppliedStep = 0.0f;
    private boolean fcsBarrelCorrectionClamped = false;
    private boolean fcsBarrelTrajectoryReachable = false;
    private float fcsBarrelTrajectoryError = 0.0f;
    private boolean fcsLastSolveReachable = false;
    private float fcsLastSolveError = 0.0f;
    private int fcsEditTarget = 0;
    private int fcsEditCooldown = 0;
    private int opticsHudEditTarget = 0;
    private int opticsHudEditCooldown = 0;
    private boolean grenadeLeftHeld = false;
    private boolean grenadeRightHeld = false;
    private int grenadeHoldButton = -1;
    private int ironSightCalibrationCooldown = 0;
    private static final float IRON_SIGHT_FINE_STEP = 0.0025f;
    private static final float IRON_SIGHT_FAST_STEP = 0.01f;
    private static final float IRON_SIGHT_PITCH_FINE_STEP = 0.05f;
    private static final float IRON_SIGHT_PITCH_FAST_STEP = 0.25f;
    public static final FloatBuffer cachedModelviewMatrix = BufferUtils.createFloatBuffer((int)16);
    public static final FloatBuffer cachedProjectionMatrix = BufferUtils.createFloatBuffer((int)16);
    public static boolean isMatrixCacheReadyThisFrame = false;
    private int fpsOptimizationTimer = 0;
    private int fpsRecoveryTimer = 0;
    private static Field fpsField;
    private int particleThrottleTimer = 0;
    private int originalParticleSetting = -1;
    private boolean customParticleThrottlingActive = false;
    private static final RenderItem itemRenderer;
    private static final List<KillMessage> killMessages;

    public TickHandlerClient() {
        FMLCommonHandler.instance().bus().register((Object)this);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }

    public static void requestFcsRange() {
        fcsRangeRequested = true;
        fcsRangeCleared = false;
    }

    public static void requestFcsReset() {
        fcsRangeRequested = false;
        fcsResetRequested = true;
    }

    @SubscribeEvent
    public void eventHandler(GuiOpenEvent event) {
        if (event.gui instanceof GuiGameOver && (ClientTeamsData.gametypeType == GameType.GametypeType.CONQUEST || ClientTeamsData.gametypeType == GameType.GametypeType.ASSAULT) && ClientTeamsData.hudSnapshot != null && ClientTeamsData.hudSnapshot.hasObjectives()) {
            event.gui = GuiConquestDeploy.shouldSuppressDeploy() ? null : new GuiConquestDeploy();
        }
    }

    @SubscribeEvent
    public void eventHandler(MouseEvent event) {
        Minecraft mc = Minecraft.func_71410_x();
        if (event.button == 0 && event.buttonstate && mc.field_71476_x != null && mc.field_71476_x.field_72308_g instanceof EntityGunItem) {
            event.setCanceled(true);
            return;
        }
        EntityClientPlayerMP player = Minecraft.func_71410_x().field_71439_g;
        if ((event.button == 0 || event.button == 1) && player != null && player.func_71045_bC() != null && player.func_71045_bC().func_77973_b() instanceof ItemGrenade) {
            ItemStack stack = player.func_71045_bC();
            ItemGrenade grenade = (ItemGrenade)stack.func_77973_b();
            if (grenade.type.holdToThrow) {
                event.setCanceled(true);
                return;
            }
        }
        if (player.func_71045_bC() != null && player.func_71045_bC().func_77973_b() instanceof ItemGun && ((ItemGun)player.func_71045_bC().func_77973_b()).type.oneHanded && Keyboard.isKeyDown((int)Minecraft.func_71410_x().field_71474_y.field_74311_E.func_151463_i()) && Math.abs(event.dwheel) > 0) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void eventHandler(RenderGameOverlayEvent event) {
        Minecraft mc = Minecraft.func_71410_x();
        String playerUsername = FlansModClient.minecraft.field_71439_g.func_70005_c_();
        EntityPlane remoteDrone = RemoteDroneClientControl.getActivePlane();
        if (event.type == RenderGameOverlayEvent.ElementType.CROSSHAIRS && event.isCancelable() && TickHandlerClient.shouldDrawIronSightCalibration(mc)) {
            TickHandlerClient.drawIronSightCalibrationMarker(mc);
            event.setCanceled(true);
            return;
        }
        if (event.type == RenderGameOverlayEvent.ElementType.CROSSHAIRS && remoteDrone != null) {
            event.setCanceled(true);
            return;
        }
        if (mc.field_71439_g.field_70154_o instanceof EntitySeat) {
            EntitySeat seat = (EntitySeat)mc.field_71439_g.field_70154_o;
            EntityDriveable enterino = seat.driveable;
            if (event.type == RenderGameOverlayEvent.ElementType.CROSSHAIRS && enterino instanceof EntityPlane && seat.seatInfo != null && (seat.seatInfo.hasHUD || seat.isOpticsModeActive())) {
                event.setCanceled(true);
                return;
            }
            if (enterino instanceof EntityVehicle) {
                EntityVehicle enterinoTank = (EntityVehicle)enterino;
                if (event.type == RenderGameOverlayEvent.ElementType.CROSSHAIRS && mc.field_71439_g != null && (enterino.getDriveableType().hasScope && !enterinoTank.hasRadar && !enterino.getDriveableType().showCrosshair || enterino.getDriveableType().hasScope && mc.field_71474_y.field_74320_O != 0 || enterino.getDriveableType().hasScope && enterino.aiming && enterino.getDriveableType().showCrosshair)) {
                    event.setCanceled(true);
                    return;
                }
            }
        }
        if (event.type == RenderGameOverlayEvent.ElementType.CROSSHAIRS && mc.field_71439_g != null && mc.field_71439_g.func_70694_bm() != null && mc.field_71439_g.func_70694_bm().func_77973_b() instanceof ItemGun && !mc.field_71439_g.func_70115_ae() && (!((ItemGun)mc.field_71439_g.func_70694_bm().func_77973_b()).type.showCrosshair || FlansModClient.currentScope != null || (double)FlansModClient.lastZoomProgress < -0.8)) {
            event.setCanceled(true);
            return;
        }
        ScaledResolution scaledresolution = new ScaledResolution(FlansModClient.minecraft, FlansModClient.minecraft.field_71443_c, FlansModClient.minecraft.field_71440_d);
        int scaledResWidth = scaledresolution.func_78326_a();
        int scaledResHeight = scaledresolution.func_78328_b();
        if (!event.isCancelable() && event.type == RenderGameOverlayEvent.ElementType.HOTBAR && remoteDrone != null) {
            this.drawRemoteDroneHud(remoteDrone, scaledResWidth, scaledResHeight, event.partialTicks);
        }
        Tessellator tessellator = Tessellator.field_78398_a;
        if (!event.isCancelable() && event.type == RenderGameOverlayEvent.ElementType.HELMET) {
            String overlayTexture = null;
            if (FlansModClient.currentScope != null && FlansModClient.currentScope.hasZoomOverlay() && !PictureInPictureEffect.usesModelLens(FlansModClient.currentScope) && FMLClientHandler.instance().getClient().field_71462_r == null && FlansModClient.zoomProgress > 0.8f) {
                overlayTexture = FlansModClient.currentScope.getZoomOverlay();
            } else if (mc.field_71439_g != null) {
                ItemStack stack = mc.field_71439_g.field_71071_by.field_70460_b[3];
                if (stack != null && stack.func_77973_b() instanceof ItemTeamArmour) {
                    overlayTexture = ((ItemTeamArmour)stack.func_77973_b()).type.faceArmor / (((ItemTeamArmour)stack.func_77973_b()).type.headArmor + 1.0f) > 0.7f && ((ItemTeamArmour)stack.func_77973_b()).type.faceArmor != 1.0f ? "faceHelmet" : (((ItemTeamArmour)stack.func_77973_b()).type.faceArmor / (((ItemTeamArmour)stack.func_77973_b()).type.headArmor + 1.0f) > 0.2f && ((ItemTeamArmour)stack.func_77973_b()).type.faceArmor / (((ItemTeamArmour)stack.func_77973_b()).type.headArmor + 1.0f) <= 0.7f && ((ItemTeamArmour)stack.func_77973_b()).type.faceArmor != 1.0f ? "cheekHelmet" : ((ItemTeamArmour)stack.func_77973_b()).type.overlay);
                }
                PacketTeamInfo teamInfo = FlansModClient.teamInfo;
                if (cringeHemorrhaging > 1.0f) {
                    mc.field_71466_p.func_78276_b("ORGAN FAILURE IMMINENT", 2, 72, 14329120);
                    mc.field_71466_p.func_78276_b("SURGERY NEEDED", 2, 82, 0xFF0000);
                }
                if (cringeBlood <= 95.0f && cringeBlood > 80.0f) {
                    overlayTexture = "blood1";
                }
                if (cringeBlood <= 80.0f && cringeBlood > 70.0f) {
                    overlayTexture = "blood2";
                }
                if (cringeBlood <= 70.0f && cringeBlood > 60.0f) {
                    overlayTexture = "blood3";
                }
                if (cringeBlood <= 60.0f && cringeBlood > 50.0f) {
                    overlayTexture = "blood4";
                }
                if (cringeBlood <= 50.0f && cringeBlood > 40.0f) {
                    overlayTexture = "blood5";
                }
                if (cringeBlood <= 40.0f && cringeBlood > 30.0f) {
                    overlayTexture = "blood6";
                }
                if (cringeBlood <= 30.0f && cringeBlood > 20.0f) {
                    overlayTexture = "blood7";
                }
                if (cringeBlood <= 20.0f && cringeBlood > 10.0f) {
                    overlayTexture = "blood8";
                }
                if (cringeBlood <= 10.0f) {
                    overlayTexture = "blood9";
                }
            }
            if (overlayTexture != null) {
                FlansModClient.minecraft.field_71460_t.func_78478_c();
                GL11.glEnable((int)3042);
                GL11.glDisable((int)2929);
                GL11.glDepthMask((boolean)false);
                GL11.glBlendFunc((int)770, (int)771);
                GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                GL11.glDisable((int)3008);
                mc.field_71446_o.func_110577_a(FlansModResourceHandler.getScope(overlayTexture));
                tessellator.func_78382_b();
                tessellator.func_78374_a((double)(scaledResWidth / 2 - 2 * scaledResHeight), (double)scaledResHeight, -90.0, 0.0, 1.0);
                tessellator.func_78374_a((double)(scaledResWidth / 2 + 2 * scaledResHeight), (double)scaledResHeight, -90.0, 1.0, 1.0);
                tessellator.func_78374_a((double)(scaledResWidth / 2 + 2 * scaledResHeight), 0.0, -90.0, 1.0, 0.0);
                tessellator.func_78374_a((double)(scaledResWidth / 2 - 2 * scaledResHeight), 0.0, -90.0, 0.0, 0.0);
                tessellator.func_78381_a();
                GL11.glDepthMask((boolean)true);
                GL11.glEnable((int)2929);
                GL11.glEnable((int)3008);
                GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            }
            TickHandlerClient.drawModernSuppressionVignette(scaledResWidth, scaledResHeight, tessellator);
        }
        if (!event.isCancelable() && event.type == RenderGameOverlayEvent.ElementType.HOTBAR && FlansMod.bulletGuiEnable) {
            EntitySeat hudSeat;
            PacketTeamInfo teamInfo;
            if (mc.field_71439_g != null) {
                if (cringeBlood < 100.0f) {
                    mc.field_71466_p.func_78276_b("Blood: " + cringeBlood, 142, 30, 14329120);
                }
                if (cringeHemorrhaging > 0.0f) {
                    mc.field_71466_p.func_78276_b("FATAL BEEDING", 142, 42, 0xFF0000);
                }
                if (FlansMod.fancyBulletGui) {
                    this.renderAmmoHudPrimary(FlansMod.fancyBulletGui, mc, scaledResWidth, scaledResHeight, 92, 8, 91, 25);
                    this.renderAmmoHudSecondary(FlansMod.fancyBulletGui, mc, scaledResWidth, scaledResHeight, 75, 8, 107, 25);
                } else {
                    this.renderAmmoHudPrimary(FlansMod.fancyBulletGui, mc, scaledResWidth, scaledResHeight, 32, 59, 16, 65);
                    this.renderAmmoHudSecondary(FlansMod.fancyBulletGui, mc, scaledResWidth, scaledResHeight, 16, 59, 32, 65);
                }
            }
            if (!((teamInfo = FlansModClient.teamInfo) == null || FlansModClient.minecraft.field_71439_g == null || PacketTeamInfo.numTeams <= 0 && PacketTeamInfo.sortedByTeam || PacketTeamInfo.getPlayerScoreData(FlansModClient.minecraft.field_71439_g.func_70005_c_()) == null)) {
                TickHandlerClient.injectTeamsExpBar(event, mc, teamInfo, playerUsername);
                if ((ClientTeamsData.gametypeType == GameType.GametypeType.DOMINATION || ClientTeamsData.gametypeType == GameType.GametypeType.CONQUEST || ClientTeamsData.gametypeType == GameType.GametypeType.ASSAULT) && ClientTeamsData.hudSnapshot != null && ClientTeamsData.hudSnapshot.hasObjectives()) {
                    GuiDominationHud.render(mc, scaledResWidth);
                } else {
                    TickHandlerClient.renderTeamsHUD(mc, teamInfo, tessellator, scaledResWidth, scaledResHeight, playerUsername);
                }
            }
            for (KillMessage killMessage : killMessages) {
                String message = "\u00a7" + killMessage.killerName + (killMessage.headshot ? "         " : "     ") + "\u00a7" + killMessage.killedName;
                mc.field_71466_p.func_78276_b(message, scaledResWidth - mc.field_71466_p.func_78256_a(message) - 6, this.wasRidingFlanSeat ? scaledResHeight - 90 - killMessage.line * 16 : scaledResHeight - 32 - killMessage.line * 16, 0xFFFFFF);
            }
            RenderHelper.func_74520_c();
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            GL11.glEnable((int)32826);
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
            for (KillMessage killMessage : killMessages) {
                int iconY;
                int iconX = scaledResWidth - mc.field_71466_p.func_78256_a((killMessage.headshot ? "         " : "     ") + killMessage.killedName);
                int n = iconY = this.wasRidingFlanSeat ? scaledResHeight - 94 - killMessage.line * 16 : scaledResHeight - 36 - killMessage.line * 16;
                if (killMessage.weapon != null && killMessage.weapon.item != null) {
                    ItemStack itemStack = new ItemStack(killMessage.weapon.item);
                    if (killMessage.weapon.item instanceof ItemGun || killMessage.weapon.item instanceof ItemBullet || killMessage.weapon.item instanceof ItemGrenade) {
                        itemStack.func_77964_b(killMessage.itemDamage);
                    }
                    TickHandlerClient.drawSlotInventory(mc.field_71466_p, itemStack, iconX, iconY);
                } else {
                    TickHandlerClient.drawVehicleKillIcon(mc, TickHandlerClient.getVehicleKillIcon(killMessage.vehicleIcon), iconX, iconY);
                }
                if (!killMessage.headshot) continue;
                TickHandlerClient.drawSlotInventory(mc.field_71466_p, new ItemStack(FlansMod.crosshairsymbol), scaledResWidth - mc.field_71466_p.func_78256_a("     " + killMessage.killedName), this.wasRidingFlanSeat ? scaledResHeight - 94 - killMessage.line * 16 : scaledResHeight - 36 - killMessage.line * 16);
            }
            GL11.glDisable((int)3042);
            RenderHelper.func_74518_a();
            mc.field_71446_o.func_110577_a(offHand);
            ItemStack currentStack = mc.field_71439_g.field_71071_by.func_70448_g();
            PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)mc.field_71439_g, Side.CLIENT);
            if (currentStack != null && currentStack.func_77973_b() instanceof ItemGun && ((ItemGun)currentStack.func_77973_b()).type.oneHanded) {
                for (int n = 0; n < 9; ++n) {
                    if (data.offHandGunSlot == n + 1) {
                        tessellator.func_78382_b();
                        tessellator.func_78374_a((double)(scaledResWidth / 2 - 88 + 20 * n), (double)(scaledResHeight - 3), -90.0, 0.25, 0.5);
                        tessellator.func_78374_a((double)(scaledResWidth / 2 - 72 + 20 * n), (double)(scaledResHeight - 3), -90.0, 0.5, 0.5);
                        tessellator.func_78374_a((double)(scaledResWidth / 2 - 72 + 20 * n), (double)(scaledResHeight - 19), -90.0, 0.5, 0.0);
                        tessellator.func_78374_a((double)(scaledResWidth / 2 - 88 + 20 * n), (double)(scaledResHeight - 19), -90.0, 0.25, 0.0);
                        tessellator.func_78381_a();
                        continue;
                    }
                    if (!data.isValidOffHandWeapon((EntityPlayer)mc.field_71439_g, n + 1)) continue;
                    tessellator.func_78382_b();
                    tessellator.func_78374_a((double)(scaledResWidth / 2 - 88 + 20 * n), (double)(scaledResHeight - 3), -90.0, 0.0, 0.5);
                    tessellator.func_78374_a((double)(scaledResWidth / 2 - 72 + 20 * n), (double)(scaledResHeight - 3), -90.0, 0.25, 0.5);
                    tessellator.func_78374_a((double)(scaledResWidth / 2 - 72 + 20 * n), (double)(scaledResHeight - 19), -90.0, 0.25, 0.0);
                    tessellator.func_78374_a((double)(scaledResWidth / 2 - 88 + 20 * n), (double)(scaledResHeight - 19), -90.0, 0.0, 0.0);
                    tessellator.func_78381_a();
                }
            }
            if (FlansModClient.hitMarker) {
                this.tickcount = 20;
                FlansModClient.hitMarker = false;
            }
            EntityClientPlayerMP player = Minecraft.func_71410_x().field_71439_g;
            ItemStack currentHeldItem = player.func_71045_bC();
            if (this.tickcount > 0 && FlansMod.hitCrossHairEnable && this.tickcount > 0 && FlansMod.showHitMarker) {
                FlansModClient.minecraft.field_71460_t.func_78478_c();
                GL11.glEnable((int)3042);
                GL11.glDisable((int)2929);
                GL11.glDepthMask((boolean)false);
                GL11.glBlendFunc((int)770, (int)771);
                if (FlansMod.hdHitCrosshair) {
                    if (FlansModClient.hitMarkerExplosion) {
                        GL11.glColor4f((float)0.95f, (float)0.85f, (float)0.3f, (float)(FlansMod.hitCrossHairColor[0] * (float)this.tickcount / 20.0f));
                    } else if (FlansModClient.hitMarkerHeadshot) {
                        GL11.glColor4f((float)0.0f, (float)0.5f, (float)1.0f, (float)(FlansMod.hitCrossHairColor[0] * (float)this.tickcount / 20.0f));
                    } else if (FlansModClient.hitMarkerPenAmount > 0) {
                        if (FlansModClient.hitMarkerPenAmount == 1) {
                            GL11.glColor4f((float)0.5f, (float)1.0f, (float)0.0f, (float)(FlansMod.hitCrossHairColor[0] * (float)this.tickcount / 20.0f));
                        }
                        if (FlansModClient.hitMarkerPenAmount == 2) {
                            GL11.glColor4f((float)0.4f, (float)1.0f, (float)0.75f, (float)(FlansMod.hitCrossHairColor[0] * (float)this.tickcount / 20.0f));
                        }
                        if (FlansModClient.hitMarkerPenAmount == 3) {
                            GL11.glColor4f((float)1.0f, (float)0.5f, (float)0.0f, (float)(FlansMod.hitCrossHairColor[0] * (float)this.tickcount / 20.0f));
                        }
                    } else {
                        GL11.glColor4f((float)FlansMod.hitCrossHairColor[1], (float)FlansMod.hitCrossHairColor[2], (float)FlansMod.hitCrossHairColor[3], (float)(FlansMod.hitCrossHairColor[0] * (float)this.tickcount / 20.0f));
                    }
                } else {
                    GL11.glColor4f((float)FlansMod.hitCrossHairColor[1], (float)FlansMod.hitCrossHairColor[2], (float)FlansMod.hitCrossHairColor[3], (float)(FlansMod.hitCrossHairColor[0] * (float)this.tickcount / 20.0f));
                }
                GL11.glDisable((int)3008);
                ResourceLocation crosshair = null;
                if (currentHeldItem != null && currentHeldItem.func_77973_b() instanceof ItemGun) {
                    ItemStack stack = mc.field_71439_g.field_71071_by.func_70448_g();
                    ItemGun gunItem = (ItemGun)stack.func_77973_b();
                    GunType gunType = gunItem.type;
                    if (gunType.hitTexture != null) {
                        crosshair = FlansModResourceHandler.getAuxiliaryTexture(gunType.hitTexture);
                    }
                }
                if (crosshair == null) {
                    crosshair = new ResourceLocation("flansmod", FlansMod.hdHitCrosshair ? "gui/HDCrossHair.png" : "gui/CrossHair.png");
                }
                mc.field_71446_o.func_110577_a(crosshair);
                tessellator.func_78382_b();
                tessellator.func_78374_a((double)(scaledResWidth / 2 - 2 * scaledResHeight), (double)scaledResHeight, -90.0, 0.0, 1.0);
                tessellator.func_78374_a((double)(scaledResWidth / 2 + 2 * scaledResHeight), (double)scaledResHeight, -90.0, 1.0, 1.0);
                tessellator.func_78374_a((double)(scaledResWidth / 2 + 2 * scaledResHeight), 0.0, -90.0, 1.0, 0.0);
                tessellator.func_78374_a((double)(scaledResWidth / 2 - 2 * scaledResHeight), 0.0, -90.0, 0.0, 0.0);
                tessellator.func_78381_a();
                GL11.glDepthMask((boolean)true);
                GL11.glEnable((int)2929);
                GL11.glEnable((int)3008);
                GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            }
            if (mc.field_71439_g.field_70154_o instanceof EntitySeat || remoteDrone != null) {
                EntitySeat passengerSeat;
                boolean remotePilotView;
                boolean bl = remotePilotView = !(mc.field_71439_g.field_70154_o instanceof EntitySeat);
                EntitySeat entitySeat = remotePilotView ? (remoteDrone.seats != null && remoteDrone.seats.length > 0 ? remoteDrone.seats[0] : null) : (passengerSeat = (EntitySeat)mc.field_71439_g.field_70154_o);
                if (passengerSeat != null && passengerSeat.seatInfo != null) {
                    Seat passengerHudConfig;
                    int stabColor;
                    String stabText;
                    EntityDriveable passengerDriveable = passengerSeat.driveable;
                    DriveableType passengerType = passengerDriveable == null ? null : passengerDriveable.getDriveableType();
                    String gunnerOverlay = null;
                    float gunnerZoom = 1.0f;
                    String gunnerChannel = null;
                    boolean activePassengerOptic = false;
                    if (passengerType != null) {
                        boolean bl2 = activePassengerOptic = remotePilotView || passengerSeat.isOpticsModeActive() || passengerSeat.seatInfo.heliGuiSeat || passengerSeat.seatInfo.autoScope;
                        if (activePassengerOptic && passengerSeat.seatInfo.hasScope && passengerSeat.seatInfo.getGunsightCount() > 0) {
                            gunnerOverlay = passengerSeat.seatInfo.getGunsightOverlay(passengerSeat.currentGunsight);
                            gunnerZoom = passengerSeat.seatInfo.getGunsightZoom(passengerSeat.currentGunsight);
                            gunnerChannel = passengerSeat.seatInfo.isThermalGunsight(passengerSeat.currentGunsight) ? "FLIR" : "TV";
                        } else if (passengerSeat.seatInfo.heliGuiSeat) {
                            gunnerOverlay = passengerType.heliGUI;
                            gunnerZoom = passengerSeat.seatInfo.passengerZoom;
                            String string = gunnerChannel = passengerDriveable.thermalScoping ? "FLIR" : "TV";
                        }
                    }
                    if (gunnerOverlay != null) {
                        FlansModClient.minecraft.field_71460_t.func_78478_c();
                        GL11.glEnable((int)3042);
                        GL11.glDisable((int)2929);
                        GL11.glDepthMask((boolean)false);
                        GL11.glBlendFunc((int)770, (int)771);
                        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                        GL11.glDisable((int)3008);
                        mc.field_71446_o.func_110577_a(FlansModResourceHandler.getScope(gunnerOverlay));
                        tessellator.func_78382_b();
                        tessellator.func_78374_a((double)(scaledResWidth / 2 - 2 * scaledResHeight), (double)scaledResHeight, -90.0, 0.0, 1.0);
                        tessellator.func_78374_a((double)(scaledResWidth / 2 + 2 * scaledResHeight), (double)scaledResHeight, -90.0, 1.0, 1.0);
                        tessellator.func_78374_a((double)(scaledResWidth / 2 + 2 * scaledResHeight), 0.0, -90.0, 1.0, 0.0);
                        tessellator.func_78374_a((double)(scaledResWidth / 2 - 2 * scaledResHeight), 0.0, -90.0, 0.0, 0.0);
                        tessellator.func_78381_a();
                        GL11.glDepthMask((boolean)true);
                        GL11.glEnable((int)2929);
                        GL11.glEnable((int)3008);
                        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                        ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)FMLClientHandler.instance().getClient().field_71460_t, (Object)Float.valueOf(gunnerZoom), (String[])new String[]{"cameraZoom", "af", "field_78503_V"});
                        if (gunnerChannel != null) {
                            String opticText = gunnerChannel + "  " + String.format("%.1fx", Float.valueOf(gunnerZoom));
                            int textColor = "FLIR".equals(gunnerChannel) ? 0x55FF55 : 0xFFFFFF;
                            mc.field_71466_p.func_78276_b(opticText, scaledResWidth - mc.field_71466_p.func_78256_a(opticText) - 8, 8, textColor);
                        }
                        if (passengerSeat.seatInfo.hasHeliStabilizer) {
                            stabText = passengerSeat.isHeliStabilizerEnabled ? "STAB ON" : Keyboard.getKeyName((int)KeyInputHandler.stabilizerKey.func_151463_i()) + " TO STABILIZE";
                            stabColor = passengerSeat.isHeliStabilizerEnabled ? 0x55FF55 : 0xFF5555;
                            mc.field_71466_p.func_78276_b(stabText, scaledResWidth - mc.field_71466_p.func_78256_a(stabText) - 8, 20, stabColor);
                        }
                    } else if (passengerDriveable != null) {
                        ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)FMLClientHandler.instance().getClient().field_71460_t, (Object)1, (String[])new String[]{"cameraZoom", "af", "field_78503_V"});
                    }
                    if (passengerSeat.supportsTurretStabilization()) {
                        stabText = "STA";
                        stabColor = passengerSeat.isTurretStabilizerEnabled() ? 0x55FF55 : 0xFF5555;
                        int stabSight = passengerSeat.driver ? passengerDriveable.currentGunsight : passengerSeat.currentGunsight;
                        float fcsHudScale = this.getFcsHudScale(scaledResWidth, scaledResHeight);
                        this.drawCenteredFcsText(mc, stabText, scaledResWidth / 2 + this.scaleFcsOffset(passengerType.getFcsStabilizerX(stabSight), fcsHudScale), scaledResHeight / 2 + this.scaleFcsOffset(passengerType.getFcsStabilizerY(stabSight), fcsHudScale), stabColor, passengerType.getFcsStabilizerScale(stabSight) * fcsHudScale);
                        if (FlansMod.DEBUG) {
                            mc.field_71466_p.func_78276_b(String.format("STAB target/actual/render %.3f %.3f %.3f", Float.valueOf(passengerSeat.getTurretTargetYaw()), Float.valueOf(passengerSeat.looking.getYaw()), Float.valueOf(passengerSeat.getRenderTurretYaw(1.0f))), 8, 28, 0xFFFF55);
                            mc.field_71466_p.func_78276_b(String.format("STAB error/steps %.4f %.4f %.4f", Float.valueOf(passengerSeat.getTurretYawError()), Float.valueOf(passengerSeat.getTurretActualYawStep()), Float.valueOf(passengerSeat.getTurretRenderYawStep())), 8, 38, 0xFFFF55);
                        }
                    }
                    boolean activeHudOptic = remotePilotView || (passengerSeat.seatInfo != null && passengerSeat.seatInfo.opticsModeSeat ? passengerSeat.isOpticsModeActive() : activePassengerOptic);
                    Seat seat = passengerHudConfig = passengerType == null ? null : this.getOpticsHudConfig(passengerType, passengerSeat);
                    if (passengerHudConfig != null && passengerHudConfig.opticsHud && activeHudOptic) {
                        this.drawHelicopterOpticsHud(passengerDriveable, passengerSeat, scaledResWidth, scaledResHeight, event.partialTicks);
                    }
                }
            }
            if (mc.field_71439_g.field_70154_o instanceof EntitySeat || remoteDrone != null) {
                EntityPlane pilotPlane;
                EntitySeat pilotSeat;
                EntitySeat entitySeat = mc.field_71439_g.field_70154_o instanceof EntitySeat ? (EntitySeat)mc.field_71439_g.field_70154_o : (pilotSeat = remoteDrone.seats != null && remoteDrone.seats.length > 0 ? remoteDrone.seats[0] : null);
                if (pilotSeat != null && pilotSeat.driver && pilotSeat.driveable instanceof EntityPlane && !(pilotPlane = (EntityPlane)pilotSeat.driveable).isRemoteDrone() && pilotPlane.getPlaneType() != null && pilotPlane.getPlaneType().mode == EnumPlaneMode.HELI) {
                    String hoverText = pilotPlane.heliHoverMode ? "HOVER ON" : Keyboard.getKeyName((int)KeyInputHandler.modeKey.func_151463_i()) + " TO HOVER";
                    int hoverColor = pilotPlane.heliHoverMode ? 0x55FF55 : 0xFFFFFF;
                    int hoverY = pilotSeat.isOpticsModeActive() ? 32 : 8;
                    mc.field_71466_p.func_78276_b(hoverText, scaledResWidth - mc.field_71466_p.func_78256_a(hoverText) - 8, hoverY, hoverColor);
                }
            }
            EntitySeat mountedHudSeat = mc.field_71439_g.field_70154_o instanceof EntitySeat ? (EntitySeat)mc.field_71439_g.field_70154_o : null;
            EntitySeat remoteHudSeat = remoteDrone != null && remoteDrone.getPlaneType() != null && remoteDrone.getPlaneType().remoteDronePilotHUD ? RemoteDroneClientControl.getActivePilotSeat() : null;
            EntitySeat entitySeat = hudSeat = mountedHudSeat != null ? mountedHudSeat : remoteHudSeat;
            if (hudSeat != null && (hudSeat.driveable == null || hudSeat.driveable.field_70128_L)) {
                hudSeat = null;
            }
            if (hudSeat != null && hudSeat.driver && hudSeat.isOpticsModeActive()) {
                return;
            }
            if (hudSeat != null) {
                DriveableData datavehicle;
                EntityDriveable ent = hudSeat.driveable;
                Vector3f forwards = (Vector3f)ent.axes.getXAxis().normalise();
                float speed = forwards.x * (float)ent.field_70159_w * (forwards.x * (float)ent.field_70159_w) + forwards.y * (float)ent.field_70181_x * (forwards.y * (float)ent.field_70181_x) + forwards.z * (float)ent.field_70179_y * (forwards.z * (float)ent.field_70179_y);
                float advancedSpeed = (float)Math.sqrt(speed);
                float cringedUniversalBuff = 1.0f;
                float Mach = 0.0f;
                int MaxSpeed = 0;
                Mach = (double)(advancedSpeed * cringedUniversalBuff) >= 1.05 && (Math.abs(ent.field_70159_w) > 0.2 || Math.abs(ent.field_70179_y) > 0.2) ? 1572.6646f * (float)Math.log(advancedSpeed * cringedUniversalBuff) : (Math.abs(ent.field_70159_w) > 0.2 || Math.abs(ent.field_70179_y) > 0.2 ? (float)(0.0 + Math.sqrt(speed) * (double)cringedUniversalBuff * 74.0) : 0.0f);
                if (ent instanceof EntityPlane) {
                    EntityPlane Planerino = (EntityPlane)ent;
                    if (Planerino.control != null) {
                        Mach = (float)((double)Planerino.control.V * 2.23694);
                        MaxSpeed = (int)Planerino.getPlaneType().maxSpeed;
                        if (Planerino.control.Gfactor > Planerino.getPlaneType().maxG && Planerino.control.Gfactor < 1.25f * Planerino.getPlaneType().maxG) {
                            mc.field_71466_p.func_78276_b(String.format("OVERLOAD %.0f", Float.valueOf(Planerino.control.Gfactor)) + "G", 198, 72, 0xB53333);
                        } else if ((double)Planerino.control.Gfactor >= (double)Planerino.getPlaneType().maxG * 1.25) {
                            mc.field_71466_p.func_78276_b(String.format("EXTREME OVERLOAD %.0f", Float.valueOf(Planerino.control.Gfactor)) + "G", 182, 72, 0xFF0000);
                        }
                    } else {
                        MaxSpeed = 0;
                    }
                }
                int healthP = (int)((float)ent.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).health / (float)ent.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).maxHealth * 100.0f);
                int colour = 0;
                colour = healthP > 75 ? 0xFFFFFF : (healthP < 75 && healthP > 50 ? 65280 : (healthP < 50 && healthP > 25 ? 14329120 : 0xFF0000));
                float fakeThrottle = ent.throttle;
                int colourThrottle = 0;
                colourThrottle = (double)ent.throttle < 0.5 && ent.afterBurning ? 0xFFFFFF : ((double)ent.throttle < 0.7 && (double)ent.throttle > 0.5 && ent.afterBurning ? 65280 : ((double)ent.throttle < 0.9 && (double)ent.throttle > 0.7 && ent.afterBurning ? 14329120 : ((double)ent.throttle > 0.9 && ent.afterBurning ? 0xFF0000 : 0xFFFFFF)));
                if ((double)Math.abs(ent.throttle) > 0.5) {
                    fakeThrottle = ent.throttle * 1.075f;
                }
                if (fakeThrottle > 1.0f) {
                    fakeThrottle = 1.0f;
                }
                if (fakeThrottle < -1.0f) {
                    fakeThrottle = -1.0f;
                }
                if (!(ent instanceof EntityMecha) && !ent.aiming) {
                    if (!(ent instanceof EntityPlane)) {
                        mc.field_71466_p.func_78276_b(String.format("Throttle : %.0f%%", Float.valueOf(fakeThrottle * 100.0f)), 2, 2, colourThrottle);
                    } else if (ent instanceof EntityPlane) {
                        EntityPlane Plane = (EntityPlane)ent;
                        if (Plane.driveableData.landBrake > 5 && !Plane.varFlap) {
                            mc.field_71466_p.func_78276_b("Throttle : BRK", 2, 2, colourThrottle);
                        }
                        if (((double)Mach > 0.1 || (double)Mach < -0.1) && MaxSpeed < 1) {
                            mc.field_71466_p.func_78276_b(String.format("Speed : %.0f", Float.valueOf(Mach)) + "mph", 102, 2, 0xFFFFFF);
                        } else if (((double)Mach > 0.1 || (double)Mach < -0.1) && MaxSpeed >= 1 && Mach <= (float)MaxSpeed) {
                            mc.field_71466_p.func_78276_b(String.format("Speed : %.0f", Float.valueOf(Mach)) + "mph / " + MaxSpeed + "mph", 102, 2, 0xFFFFFF);
                        } else if (((double)Mach > 0.1 || (double)Mach < -0.1) && MaxSpeed >= 1 && Mach > (float)MaxSpeed) {
                            mc.field_71466_p.func_78276_b(String.format("Speed : %.0f", Float.valueOf(Mach)) + "mph / " + MaxSpeed + "mph", 102, 2, 0xFF0000);
                        }
                        if (Mach / 767.0f > 1.0f) {
                            mc.field_71466_p.func_78276_b(String.format("Mach %.1f", Float.valueOf(Mach / 767.0f)), 22, 32, 0xFFFFFF);
                        } else if (Plane.driveableData.landBrake > 5 && Plane.varFlap) {
                            mc.field_71466_p.func_78276_b("Throttle : BRK - flaps", 2, 2, colourThrottle);
                        } else if (Plane.varFlap) {
                            mc.field_71466_p.func_78276_b(String.format("Throttle : %.0f%% - flaps", Float.valueOf(fakeThrottle * 100.0f)), 2, 2, colourThrottle);
                        } else if (Plane.driveableData.landBrake <= 5 || Plane.varFlap) {
                            mc.field_71466_p.func_78276_b(String.format("Throttle : %.0f%%", Float.valueOf(fakeThrottle * 100.0f)), 2, 2, colourThrottle);
                        }
                        if (Plane.driveableData.carrierTip > 0 && !ent.mounted) {
                            mc.field_71466_p.func_78276_b("Press " + Keyboard.getKeyName((int)KeyInputHandler.bombKey.func_151463_i()) + " to dock", 142, 62, 65280);
                        }
                    }
                }
                if (ent instanceof EntityMecha && ent.getDriveableData().panicTimer <= 0 && ent.getDriveableData().morale > 1) {
                    mc.field_71466_p.func_78276_b("Morale : " + ent.getDriveableData().morale, 2, 2, 0xFFFFFF);
                }
                if (ent instanceof EntityMecha && ent.getDriveableData().panicTimer > 0) {
                    mc.field_71466_p.func_78276_b(String.format("CONTROL LOST", new Object[0]), 2, 2, 0xFF0000);
                }
                if (!ent.epicShip && !ent.aiming) {
                    mc.field_71466_p.func_78276_b("Health : " + healthP + "%", 2, 12, colour);
                }
                if (Keyboard.isKeyDown((int)Minecraft.func_71410_x().field_71474_y.field_74311_E.func_151463_i())) {
                    mc.field_71466_p.func_78276_b(String.format("EXITING VEHICLE", new Object[0]), 2, 56, 0xFFFFFF);
                }
                if (ent.epicShip) {
                    int healthB = (int)((float)ent.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.buoyancy)).health / (float)ent.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.buoyancy)).maxHealth * 100.0f);
                    float notFlooding = (float)(100 * ((EntityVehicle)ent).getDriveableData().notFlooding) / ((float)((EntityVehicle)ent).getDriveableData().notFloodingMax + 0.1f);
                    int color = 0;
                    color = notFlooding > 75.0f ? 0xFFFFFF : (notFlooding < 75.0f && notFlooding > 50.0f ? 65280 : (notFlooding < 50.0f && notFlooding > 25.0f ? 14329120 : 0xFF0000));
                    int kostaColor = 0;
                    kostaColor = notFlooding > 75.0f ? 0xFFFFFF : (healthB < 75 && healthB > 50 ? 65280 : (healthB < 50 && healthB > 25 ? 14329120 : 0xFF0000));
                    mc.field_71466_p.func_78276_b("Crew : " + ((EntityVehicle)ent).getDriveableData().totalCrew + "/" + ((EntityVehicle)ent).getDriveableData().maximumCrew, 2, 12, 0xFFFFFF);
                    if (notFlooding == 100.0f) {
                        mc.field_71466_p.func_78276_b(String.format("Flooding : None", new Object[0]), 2, 22, 0xFFFFFF);
                    }
                    if (notFlooding <= 99.0f && notFlooding > 75.0f) {
                        mc.field_71466_p.func_78276_b(String.format("Flooding : Minor", new Object[0]), 2, 22, 65280);
                    }
                    if (notFlooding <= 75.0f && notFlooding > 40.0f) {
                        mc.field_71466_p.func_78276_b(String.format("Flooding : Heavy", new Object[0]), 2, 22, 65280);
                    }
                    if (notFlooding <= 40.0f && notFlooding > 10.0f) {
                        mc.field_71466_p.func_78276_b(String.format("Flooding : Severe", new Object[0]), 2, 22, 0xFF0000);
                    }
                    if (notFlooding <= 10.0f) {
                        mc.field_71466_p.func_78276_b(String.format("Abandon Ship", new Object[0]), 2, 22, 0xFF0000);
                    }
                    mc.field_71466_p.func_78276_b(String.format("Buoyancy : " + ent.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.buoyancy)).health, new Object[0]), 2, 32, kostaColor);
                }
                if (ent.getDriveableType().mobileInfantry) {
                    mc.field_71466_p.func_78276_b("Troops : " + ((EntityVehicle)ent).getDriveableData().totalCrew + "/" + ((EntityVehicle)ent).getDriveableData().maximumCrew, 2, 22, 0xFFFFFF);
                }
                if (!(ent instanceof EntityPlane)) {
                    if (!ent.aiming) {
                        if (ent.getDriveableType().walterGunRange || ent.getDriveableType().walterMortar || ent.getDriveableType().gunRange) {
                            mc.field_71466_p.func_78276_b(String.format("Gun Pitch (MIL): %.0f", (double)(((EntitySeat)mc.field_71439_g.field_70154_o).looking.getPitch() * -1.0f) * 3141.5926535897934 / 180.0), 142, 12, 0xFFFFFF);
                            mc.field_71466_p.func_78276_b(String.format("(DEG): %.2f", Float.valueOf(((EntitySeat)mc.field_71439_g.field_70154_o).looking.getPitch() * -1.0f)) + "\u00b0", 300, 12, 0xFFFFFF);
                            mc.field_71466_p.func_78276_b(String.format("Gun Yaw (MIL): %.0f", (double)((EntitySeat)mc.field_71439_g.field_70154_o).looking.getYaw() * 3141.5926535897934 / 180.0), 142, 2, 0xFFFFFF);
                            mc.field_71466_p.func_78276_b(String.format("(DEG): %.2f", Float.valueOf(((EntitySeat)mc.field_71439_g.field_70154_o).looking.getYaw())) + "\u00b0", 300, 2, 0xFFFFFF);
                        } else {
                            ScaledResolution res = new ScaledResolution(mc, mc.field_71443_c, mc.field_71440_d);
                            TickHandlerClient.drawTextScaled("Pitch : ", res.func_78326_a() - 94, res.func_78328_b() - 14, 0.6, 0xFFFFFF);
                            TickHandlerClient.drawTextScaled("Yaw : ", res.func_78326_a() - 52, res.func_78328_b() - 14, 0.6, 0xFFFFFF);
                            TickHandlerClient.drawTextScaled(String.format("%.0f%%", Float.valueOf(((EntitySeat)mc.field_71439_g.field_70154_o).looking.getYaw())), res.func_78326_a() - 36, res.func_78328_b() - 15, 0.9, 0xFFFFFF);
                            TickHandlerClient.drawTextScaled(String.format("%.0f%%", Float.valueOf(((EntitySeat)mc.field_71439_g.field_70154_o).looking.getPitch() * -1.0f)), res.func_78326_a() - 74, res.func_78328_b() - 15, 0.9, 0xFFFFFF);
                        }
                    }
                    float tankYaw = ((EntitySeat)mc.field_71439_g.field_70154_o).looking.getYaw();
                    String tankBarrelerino = "gui/tankerino.png";
                    this.renderMiniIndicator((EntitySeat)mc.field_71439_g.field_70154_o, event.partialTicks, mc, true);
                    tankBarrelerino = tankYaw < 23.0f && tankYaw >= -22.0f ? "gui/0.png" : (tankYaw < 68.0f && tankYaw >= 23.0f ? "gui/45.png" : (tankYaw < 113.0f && tankYaw >= 68.0f ? "gui/90.png" : (tankYaw < 158.0f && tankYaw >= 113.0f ? "gui/135.png" : (tankYaw < 203.0f && tankYaw >= 158.0f || tankYaw > -180.0f && tankYaw < -158.0f ? "gui/180.png" : (tankYaw < -113.0f && tankYaw >= -158.0f ? "gui/225.png" : (tankYaw < -68.0f && tankYaw >= -113.0f ? "gui/270.png" : (tankYaw < -23.0f && tankYaw >= -68.0f ? "gui/315.png" : "gui/0.png")))))));
                    if (!ent.getDriveableType().showTurretIndicator) {
                        // empty if block
                    }
                    if (ent.getDriveableType().gunRange || ((EntitySeat)mc.field_71439_g.field_70154_o).calculator || ent.getDriveableType().walterMortar || ent.getDriveableType().walterGunRange || ((EntitySeat)mc.field_71439_g.field_70154_o).walterCalculator) {
                        float pitch = -1.0f * ((EntitySeat)mc.field_71439_g.field_70154_o).looking.getPitch();
                        float bulletSpeed = ent.getDriveableType().bulletSpeed;
                        if (mc.field_71439_g.field_70154_o instanceof EntitySeat && ((EntitySeat)mc.field_71439_g.field_70154_o).seatInfo.gunType != null) {
                            bulletSpeed = ((EntitySeat)mc.field_71439_g.field_70154_o).seatInfo.gunType.bulletSpeed;
                        }
                        float A = -0.0200431f * (bulletSpeed * bulletSpeed) + -0.0190021f * bulletSpeed + 0.0121473f;
                        float B = 1.80951f * (bulletSpeed * bulletSpeed) + 1.28548f * bulletSpeed - 0.717027f;
                        float C = -1.71186f * (bulletSpeed * bulletSpeed) + 28.3149f * bulletSpeed - 17.7582f;
                        float Af = -0.0154103f * (bulletSpeed * bulletSpeed) + -0.0536423f * bulletSpeed + 0.0672506f;
                        float Bf = 1.62975f * (bulletSpeed * bulletSpeed) + 2.87832f * bulletSpeed - 3.14029f;
                        float Cf = 0.155543f * (bulletSpeed * bulletSpeed) + 10.6558f * bulletSpeed - 3.87799f;
                        float Am = -0.025129f * (bulletSpeed * bulletSpeed) + 0.0681265f * bulletSpeed - 0.105299f;
                        float Bm = 2.58971f * (bulletSpeed * bulletSpeed) + -11.2084f * bulletSpeed + 16.2033f;
                        float Cm = -609.734f * (bulletSpeed * bulletSpeed) + 460.235f * bulletSpeed - 609.734f;
                        float WalterRange = -0.3228f * (pitch * pitch) + 29.3893f * pitch - 76.1646f;
                        if (ent.getDriveableType().walterMortar) {
                            WalterRange = -0.1035f * (pitch * pitch) + 8.6336f * pitch + 53.001f;
                        }
                        float estimatedRange = A * (pitch * pitch) + B * pitch + C;
                        float mortarRange = Am * (pitch * pitch) + Bm * pitch + Cm;
                        float fieldgunRange = Af * (pitch * pitch) + Bf * pitch + Cf;
                        float displayRange = 69.0f;
                        if (pitch >= 0.0f && pitch < 20.0f) {
                            displayRange = fieldgunRange * ((20.0f - pitch) / 20.0f) + estimatedRange * (pitch / 20.0f);
                        }
                        if (pitch >= 20.0f && pitch < 90.0f) {
                            displayRange = estimatedRange;
                        }
                        displayRange = WalterRange;
                        if (pitch > 0.0f) {
                            mc.field_71466_p.func_78276_b(String.format("Estimated Gun Range : %.0f", Float.valueOf(displayRange)), 142, 62, 0xFFFFFF);
                        }
                        if (displayRange > 350.0f) {
                            mc.field_71466_p.func_78276_b(String.format("Warning: Bullet May Freeze Outside of Render Range", new Object[0]), 142, 72, 0xFF0000);
                        }
                        if (pitch < 15.0f) {
                            mc.field_71466_p.func_78276_b(String.format("Warning: Predicion Less Accurate at Low Angles", new Object[0]), 142, 82, 14329120);
                        }
                    }
                }
                if (ent instanceof EntityPlane && hudSeat.driver) {
                    EntityDriveable entP = ent;
                    if (entP.getDriveableType().hasFlare) {
                        if (entP.ticksFlareUsing <= 0 && entP.flareDelay <= 0) {
                            mc.field_71466_p.func_78276_b("Flare : READY", 2, 42, 65280);
                        }
                        if (entP.ticksFlareUsing > 0) {
                            mc.field_71466_p.func_78276_b("Flare : Deploying", 2, 52, 0xFF0000);
                        }
                        if (entP.flareDelay > 0) {
                            mc.field_71466_p.func_78276_b("Flare : Reloading", 2, 62, 14329120);
                        }
                    }
                    Vector3f up2 = (Vector3f)entP.axes.getYAxis().normalise();
                    this.renderMiniIndicator(hudSeat, event.partialTicks, mc, false);
                    ScaledResolution res = new ScaledResolution(mc, mc.field_71443_c, mc.field_71440_d);
                    TickHandlerClient.drawTextScaled("Pitch : ", res.func_78326_a() - 120, res.func_78328_b() - 11, 0.6, 0xFFFFFF);
                    TickHandlerClient.drawTextScaled("Roll : ", res.func_78326_a() - 58, res.func_78328_b() - 11, 0.6, 0xFFFFFF);
                    TickHandlerClient.drawTextScaled(String.format("%.1f", Float.valueOf(-1.0f * entP.axes.getRoll())) + "\u00b0", res.func_78326_a() - 42, res.func_78328_b() - 12, 0.9, 0xFFFFFF);
                    TickHandlerClient.drawTextScaled(String.format("%.1f", Float.valueOf(-1.0f * entP.axes.getPitch())) + "\u00b0", res.func_78326_a() - 100, res.func_78328_b() - 12, 0.9, 0xFFFFFF);
                    if ((double)entP.axes.getYaw() < 22.5 && (double)entP.axes.getYaw() >= -22.5) {
                        TickHandlerClient.drawTextScaled("Compass : East", res.func_78326_a() - 120, res.func_78328_b() - 32, 0.8f, 0xFFFFFF);
                    }
                    if ((double)entP.axes.getYaw() < 67.5 && (double)entP.axes.getYaw() >= 22.5) {
                        TickHandlerClient.drawTextScaled("Compass: South-East", res.func_78326_a() - 120, res.func_78328_b() - 32, 0.8f, 0xFFFFFF);
                    }
                    if ((double)entP.axes.getYaw() >= 67.5 && (double)entP.axes.getYaw() < 112.5) {
                        TickHandlerClient.drawTextScaled("Compass : South", res.func_78326_a() - 120, res.func_78328_b() - 32, 0.8f, 0xFFFFFF);
                    }
                    if ((double)entP.axes.getYaw() >= 112.5 && (double)entP.axes.getYaw() < 157.5) {
                        TickHandlerClient.drawTextScaled("Compass : South-West", res.func_78326_a() - 120, res.func_78328_b() - 32, 0.8f, 0xFFFFFF);
                    }
                    if ((double)entP.axes.getYaw() < -157.5 || (double)entP.axes.getYaw() >= 157.5) {
                        TickHandlerClient.drawTextScaled("Compass : West", res.func_78326_a() - 120, res.func_78328_b() - 32, 0.8f, 0xFFFFFF);
                    }
                    if ((double)entP.axes.getYaw() < -112.5 && (double)entP.axes.getYaw() >= -157.5) {
                        TickHandlerClient.drawTextScaled("Compass: North-West", res.func_78326_a() - 120, res.func_78328_b() - 32, 0.8f, 0xFFFFFF);
                    }
                    if ((double)entP.axes.getYaw() > -112.5 && (double)entP.axes.getYaw() <= -67.5) {
                        TickHandlerClient.drawTextScaled("Compass : North", res.func_78326_a() - 120, res.func_78328_b() - 32, 0.8f, 0xFFFFFF);
                    }
                    if ((double)entP.axes.getYaw() > -67.5 && (double)entP.axes.getYaw() <= -22.5) {
                        TickHandlerClient.drawTextScaled("Compass : North-East", res.func_78326_a() - 120, res.func_78328_b() - 32, 0.8f, 0xFFFFFF);
                    }
                    boolean ceiling = false;
                    EntityPlane entPl = (EntityPlane)entP;
                    TickHandlerClient.drawTextScaled("Altitude : ", res.func_78326_a() - 120, res.func_78328_b() - 21, 0.6, 0xFFFFFF);
                    TickHandlerClient.drawTextScaled(String.format("%.0f", hudSeat.field_70163_u) + "m / " + entPl.getPlaneType().ceiling + "m", res.func_78326_a() - 88, res.func_78328_b() - 22, 0.9, 0xFFFFFF);
                    if (entP.getDriveableType().rocketThrottle) {
                        mc.field_71466_p.func_78276_b("Fuel : " + entP.fuelTimer, 142, 42, 0xFFFFFF);
                    }
                    if (entP.getDriveableType().labjacFuel > 10.0f) {
                        mc.field_71466_p.func_78276_b(String.format("Fuel : %.2f", Float.valueOf(entP.labjacFuel / 12000.0f)) + " Minutes", 288, 2, 0xFFFFFF);
                    }
                    if (entP.mounted) {
                        mc.field_71466_p.func_78276_b("Press " + Keyboard.getKeyName((int)KeyInputHandler.gunKey.func_151463_i()) + " to undock", 142, 62, 0xFF0000);
                    }
                    if (!entP.getDriveableType().epicShip) {
                        if (entP.ticksRepairing <= 0 && entP.flareDelay <= 0 && (double)ent.throttle < 0.01 && (double)ent.throttle > -0.01 && !entP.field_70170_p.func_147437_c((int)entP.field_70165_t, (int)(entP.field_70163_u - 5.0), (int)entP.field_70161_v)) {
                            mc.field_71466_p.func_78276_b("Repair Ready - Press " + Keyboard.getKeyName((int)KeyInputHandler.repairKey.func_151463_i()), 288, 12, 65280);
                        }
                        if (entP.ticksRepairing <= 0 && entP.flareDelay <= 0 && (double)ent.throttle > 0.01 || entP.ticksRepairing <= 0 && (double)ent.throttle < -0.01) {
                            mc.field_71466_p.func_78276_b("You must land to repair", 288, 12, 14329120);
                        }
                    }
                    if (entP.ticksRepairing > 0) {
                        mc.field_71466_p.func_78276_b("Repairing ticks: " + entP.ticksRepairing, 288, 12, 65280);
                    }
                    if (entP.currentAmmo != null && !entP.currentAmmo.isEmpty()) {
                        mc.field_71466_p.func_78276_b("Current Ammo ", 288, 52, 0xFFFFFF);
                        mc.field_71466_p.func_78276_b(entP.currentAmmo, 288, 62, 2424674);
                    }
                    if (((EntityPlane)entP).getPlaneType().mode != EnumPlaneMode.HELI && ((EntityPlane)entP).getPlaneType().maxSpeed > 600.0f) {
                        mc.field_71466_p.func_78276_b("Press " + Keyboard.getKeyName((int)KeyInputHandler.modeKey.func_151463_i()) + " to toggle", 288, 32, 16748580);
                        if (!((EntityPlane)entP).varFlap) {
                            mc.field_71466_p.func_78276_b("Combat Flaps: RETRACTED", 288, 22, 14363648);
                        } else {
                            mc.field_71466_p.func_78276_b("Combat Flaps: DEPLOYED", 288, 22, 2424674);
                        }
                    }
                    if (entP.getDriveableData().addedWeight > 0.0f) {
                        mc.field_71466_p.func_78276_b("Munitions Weight: ", 142, 52, 0xFFFFFF);
                        int color = 2424674;
                        if (entP.getDriveableData().addedWeight > 0.3f * ((EntityPlane)entP).getPlaneType().mass) {
                            color = 14329120;
                        }
                        if (entP.getDriveableData().addedWeight > 0.7f * ((EntityPlane)entP).getPlaneType().mass) {
                            color = 0xFF0000;
                        }
                        if (entP.getDriveableData().addedWeight > 1.5f * ((EntityPlane)entP).getPlaneType().mass) {
                            color = 0x350000;
                        }
                        mc.field_71466_p.func_78276_b(entP.getDriveableData().addedWeight + " kg", 142, 62, color);
                    }
                }
                if (ent instanceof EntityMecha) {
                    datavehicle = ((EntityMecha)ent).getDriveableData();
                    EntityDriveable entP = ent;
                    if (entP.getDriveableType().hasFlare) {
                        if (entP.ticksFlareUsing <= 0 && entP.flareDelay <= 0 && ent.getDriveableData().panicTimer <= 0) {
                            mc.field_71466_p.func_78276_b("Trample : READY", 2, 32, 65280);
                        }
                        if (entP.ticksFlareUsing > 0 && ent.getDriveableData().panicTimer <= 0) {
                            mc.field_71466_p.func_78276_b("Trampling", 2, 32, 0xFF0000);
                        }
                        if (entP.flareDelay > 0 && entP.ticksFlareUsing <= 0 && ent.getDriveableData().panicTimer <= 0) {
                            mc.field_71466_p.func_78276_b("Trample : Exhausted", 2, 32, 14329120);
                        }
                    }
                    EntityMecha res = (EntityMecha)ent;
                }
                if (ent instanceof EntityVehicle) {
                    datavehicle = ((EntityVehicle)ent).getDriveableData();
                    EntityDriveable entP = ent;
                    if (entP.getDriveableType().hasFlare && !entP.getDriveableType().epicShip) {
                        if (entP.ticksFlareUsing <= 0 && entP.flareDelay <= 0) {
                            mc.field_71466_p.func_78276_b("Smoke : READY", 2, 62, 65280);
                        }
                        if (entP.ticksFlareUsing > 0) {
                            mc.field_71466_p.func_78276_b("Smoke : Deploying", 2, 62, 0xFF0000);
                        }
                        if (entP.flareDelay > 0) {
                            mc.field_71466_p.func_78276_b("Smoke : Reloading", 2, 72, 14329120);
                        }
                    }
                    if (((EntityVehicle)entP).getVehicleType().canRepair && !entP.getDriveableType().epicShip) {
                        if (entP.ticksRepairing <= 0 && entP.flareDelay <= 0 && (double)ent.throttle < 0.01 && (double)ent.throttle > -0.01) {
                            mc.field_71466_p.func_78276_b("Repair Ready - Press " + Keyboard.getKeyName((int)KeyInputHandler.repairKey.func_151463_i()), 2, 42, 65280);
                        }
                        if (entP.ticksRepairing <= 0 && entP.flareDelay <= 0 && (double)ent.throttle > 0.01 || entP.ticksRepairing <= 0 && (double)ent.throttle < -0.01) {
                            mc.field_71466_p.func_78276_b("You must be at", 2, 36, 14329120);
                            mc.field_71466_p.func_78276_b("0 throttle to repair!", 2, 46, 14329120);
                        }
                    }
                    if (entP.getDriveableType().hasRadar && entP.activeRadar) {
                        mc.field_71466_p.func_78276_b("Radar Mode: ACTIVE", 292, 2, 2424674);
                    }
                    if (entP.getDriveableType().hasRadar && !entP.activeRadar) {
                        mc.field_71466_p.func_78276_b("Radar Mode: PASSIVE", 292, 2, 14363648);
                    }
                    if (entP.getDriveableType().hasRadar) {
                        mc.field_71466_p.func_78276_b("Press " + Keyboard.getKeyName((int)KeyInputHandler.activeRadar.func_151463_i()) + " to toggle", 292, 12, 16748580);
                    }
                    if (entP.getDriveableType().shootDelayPrimary > 30.0f) {
                        if (entP.ticksRepairing > 0) {
                            mc.field_71466_p.func_78276_b("Repairing ticks: " + entP.ticksRepairing, 2, 42, 65280);
                        }
                        if (entP.recoilTimer > 1.0f) {
                            mc.field_71466_p.func_78276_b(String.format("Reload Time: %.1f", Float.valueOf(entP.recoilTimer / 20.0f)) + " seconds", 142, 22, 0xFF0000);
                        } else if (entP.recoilTimer <= 0.0f) {
                            mc.field_71466_p.func_78276_b("Shell : Ready", 142, 22, 65280);
                        }
                    }
                    if (entP.currentAmmo != null && !entP.currentAmmo.equals("")) {
                        mc.field_71466_p.func_78276_b("Current Ammo ", 142, 32, 0xFFFFFF);
                        mc.field_71466_p.func_78276_b(entP.currentAmmo, 142, 42, 2424674);
                    }
                    if (entP.getDriveableType().hasFlare && entP.getDriveableType().epicShip) {
                        if (entP.ticksFlareUsing <= 0 && entP.flareDelay <= 0 && (double)ent.throttle < 0.01 && (double)ent.throttle > -0.01) {
                            mc.field_71466_p.func_78276_b("Damage Control : READY", 2, 42, 65280);
                        }
                        if (entP.ticksFlareUsing <= 0 && entP.flareDelay <= 0 && (double)ent.throttle > 0.01 || entP.ticksFlareUsing <= 0 && entP.flareDelay <= 0 && (double)ent.throttle < -0.01) {
                            mc.field_71466_p.func_78276_b("You must be at 0 throttle to Repair!", 2, 42, 14329120);
                        }
                        if (entP.ticksFlareUsing > 0) {
                            mc.field_71466_p.func_78276_b("Damage Control : Repairing", 2, 42, 0xFF0000);
                        }
                        if (entP.flareDelay > 0 && entP.ticksFlareUsing <= 0) {
                            mc.field_71466_p.func_78276_b("Damage Control : Resting", 2, 42, 14329120);
                        }
                    }
                    if (entP.getDriveableType().hasAPS) {
                        if (entP.APSdelay <= 5) {
                            mc.field_71466_p.func_78276_b("APS : READY", 2, 52, 65280);
                        }
                        if (entP.APSdelay > 5) {
                            mc.field_71466_p.func_78276_b("APS : Reloading", 2, 52, 14329120);
                        }
                    }
                    VehicleType allah = ((EntityVehicle)ent).getVehicleType();
                    if (mc.field_71439_g != null && hudSeat.driver) {
                        ItemStack stack = mc.field_71439_g.field_71071_by.field_70460_b[3];
                        String overlayTexture = null;
                        if (allah.hasScope && ent.aiming) {
                            overlayTexture = allah.getGunsightOverlay(ent.currentGunsight);
                            ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)FMLClientHandler.instance().getClient().field_71460_t, (Object)Float.valueOf(allah.getGunsightZoom(ent.currentGunsight)), (String[])new String[]{"cameraZoom", "af", "field_78503_V"});
                        }
                        if (allah.hasScope && !ent.aiming) {
                            overlayTexture = null;
                            ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)FMLClientHandler.instance().getClient().field_71460_t, (Object)1, (String[])new String[]{"cameraZoom", "af", "field_78503_V"});
                        }
                        if (overlayTexture != null) {
                            FlansModClient.minecraft.field_71460_t.func_78478_c();
                            GL11.glEnable((int)3042);
                            GL11.glDisable((int)2929);
                            GL11.glDepthMask((boolean)false);
                            GL11.glBlendFunc((int)770, (int)771);
                            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                            GL11.glDisable((int)3008);
                            mc.field_71446_o.func_110577_a(FlansModResourceHandler.getScope(overlayTexture));
                            tessellator.func_78382_b();
                            tessellator.func_78374_a((double)(scaledResWidth / 2 - 2 * scaledResHeight), (double)scaledResHeight, -90.0, 0.0, 1.0);
                            tessellator.func_78374_a((double)(scaledResWidth / 2 + 2 * scaledResHeight), (double)scaledResHeight, -90.0, 1.0, 1.0);
                            tessellator.func_78374_a((double)(scaledResWidth / 2 + 2 * scaledResHeight), 0.0, -90.0, 1.0, 0.0);
                            tessellator.func_78374_a((double)(scaledResWidth / 2 - 2 * scaledResHeight), 0.0, -90.0, 0.0, 0.0);
                            tessellator.func_78381_a();
                            GL11.glDepthMask((boolean)true);
                            GL11.glEnable((int)2929);
                            GL11.glEnable((int)3008);
                            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                        }
                        if (allah.hasFCS() && ent.aiming && mc.field_71439_g.field_70154_o instanceof EntitySeat) {
                            this.drawVehicleFCS((EntityVehicle)ent, (EntitySeat)mc.field_71439_g.field_70154_o, allah, scaledResWidth, scaledResHeight, event.partialTicks);
                        }
                    }
                    if (((EntityVehicle)ent).getVehicleType().airship) {
                        mc.field_71466_p.func_78276_b(String.format("Diving Throttle : %.0f%%", Float.valueOf(ent.divingFactor * 100.0f)), 142, 32, 0xFFFFFF);
                    }
                    if (((EntityVehicle)ent).getVehicleType().canDive) {
                        int poopooDepth;
                        mc.field_71466_p.func_78276_b(String.format("Diving Throttle : %.0f%%", Float.valueOf(ent.divingFactor * 100.0f)), 142, 52, 0xFFFFFF);
                        if (!((EntityVehicle)entP).getVehicleType().unlimitedOxygen) {
                            mc.field_71466_p.func_78276_b("Oxygen (Seconds) : " + ent.oxygenMeter / 160.0f, 142, 62, colour);
                        }
                        if (((EntityVehicle)entP).getVehicleType().unlimitedOxygen) {
                            mc.field_71466_p.func_78276_b("Unlimited Oxygen", 142, 62, colour);
                        }
                        if ((poopooDepth = (int)((double)TeamsManager.seaLevel - entP.field_70163_u)) > 0) {
                            mc.field_71466_p.func_78276_b("Depth : " + poopooDepth, 2, 72, colour);
                            if ((double)((float)poopooDepth / allah.maxDepth) > 0.7) {
                                mc.field_71466_p.func_78276_b("WARNING : Aproaching Max Depth", 142, 82, 14329120);
                            }
                            if ((double)((float)poopooDepth / allah.maxDepth) > 0.9) {
                                mc.field_71466_p.func_78276_b("DANGER : COLLAPSE IMMINENT", 142, 92, 0xFF0000);
                            }
                        }
                    }
                    if (((EntityVehicle)ent).getDriveableType().showReload) {
                        if (datavehicle.fakeReloadShell > 40.0f) {
                            mc.field_71466_p.func_78276_b("First Shot Delay (Seconds) : " + (datavehicle.fakeReloadShell - 20.0f) / 20.0f, 2, 62, 14329120);
                        }
                        if (datavehicle.fakeReloadMissile > 40.0f) {
                            mc.field_71466_p.func_78276_b("First Shot Delay (Seconds) : " + (datavehicle.fakeReloadMissile - 20.0f) / 20.0f, 2, 72, 14329120);
                        }
                    }
                    if (((EntityVehicle)ent).getVehicleType().shootWithOpenDoor) {
                        if (((EntityVehicle)ent).varDoor) {
                            mc.field_71466_p.func_78276_b("Weapon : READY", 2, 62, 65280);
                            mc.field_71466_p.func_78276_b("[" + Keyboard.getKeyName((int)KeyInputHandler.doorKey.func_151463_i()) + " to disable]", 100, 62, 65280);
                        }
                        if (!((EntityVehicle)ent).varDoor) {
                            mc.field_71466_p.func_78276_b("Weapon : DISABLED", 2, 62, 0xFF0000);
                            mc.field_71466_p.func_78276_b("[" + Keyboard.getKeyName((int)KeyInputHandler.doorKey.func_151463_i()) + " to activate]", 100, 62, 0xFF0000);
                        }
                    }
                }
                if (FlansMod.DEBUG && !ent.epicShip) {
                    mc.field_71466_p.func_78276_b("MotionX : " + ent.field_70159_w, 2, 32, 0xFFFFFF);
                    mc.field_71466_p.func_78276_b("MotionY : " + ent.field_70181_x, 2, 42, 0xFFFFFF);
                    mc.field_71466_p.func_78276_b("MotionZ : " + ent.field_70179_y, 2, 52, 0xFFFFFF);
                    mc.field_71466_p.func_78276_b("Break Blocks : " + TeamsManager.driveablesBreakBlocks, 2, 62, 0xFFFFFF);
                }
            }
        }
    }

    private static boolean shouldDrawIronSightCalibration(Minecraft mc) {
        return FlansModClient.ironSightCalibration && mc.field_71462_r == null && mc.field_71439_g != null && !mc.field_71439_g.func_70115_ae() && mc.field_71474_y.field_74320_O == 0 && mc.field_71439_g.func_70694_bm() != null && mc.field_71439_g.func_70694_bm().func_77973_b() instanceof ItemGun;
    }

    private static void drawIronSightCalibrationMarker(Minecraft mc) {
        ScaledResolution resolution = new ScaledResolution(mc, mc.field_71443_c, mc.field_71440_d);
        int centerX = resolution.func_78326_a() / 2;
        int centerY = resolution.func_78328_b() / 2;
        int shadow = -16777216;
        int marker = -11141291;
        Gui.func_73734_a((int)(centerX - 2), (int)(centerY - 2), (int)(centerX + 3), (int)(centerY + 3), (int)shadow);
        Gui.func_73734_a((int)(centerX - 1), (int)(centerY - 1), (int)(centerX + 2), (int)(centerY + 2), (int)marker);
        ItemStack held = mc.field_71439_g.func_70694_bm();
        if (held != null && held.func_77973_b() instanceof ItemGun) {
            GunType.ScopeAlignment scopeAlignment;
            GunType type = ((ItemGun)held.func_77973_b()).type;
            AttachmentType scopeAttachment = type == null ? null : type.getScope(held);
            GunType.ScopeAlignment scopeAlignment2 = scopeAlignment = scopeAttachment == null ? null : type.getScopeAlignment(scopeAttachment);
            if (scopeAttachment != null && scopeAlignment == null) {
                float legacyY;
                float f = legacyY = type.model == null ? 0.0f : type.model.gunOffset / 16.0f;
                if (scopeAttachment.model != null) {
                    legacyY -= scopeAttachment.model.renderOffset;
                }
                scopeAlignment = new GunType.ScopeAlignment(0.0f, legacyY, 0.0f, 0.0f);
            }
            mc.field_71466_p.func_78276_b("IRON SIGHT CALIBRATION", 6, 6, marker);
            mc.field_71466_p.func_78276_b("Left/Right: translate X  Up/Down: translate Y  +/-: depth  [ ]: pitch", 6, 17, 0xFFFFFF);
            mc.field_71466_p.func_78276_b("Num0: ADS snap  PgUp/PgDn: camera zoom  Num5: reset  P: export", 6, 28, 0xFFFFFF);
            if (scopeAttachment != null) {
                mc.field_71466_p.func_78276_b(String.format("%s  SCOPE %s  Offset %.4f %.4f %.4f  Pitch %.2f", type.shortName, scopeAttachment.shortName, Float.valueOf(scopeAlignment.x), Float.valueOf(scopeAlignment.y), Float.valueOf(scopeAlignment.z), Float.valueOf(scopeAlignment.pitch)), 6, 39, marker);
            } else {
                mc.field_71466_p.func_78276_b(String.format("%s  GUN  Offset %.4f %.4f %.4f  Pitch %.2f", type.shortName, Float.valueOf(type.ironSightOffsetX), Float.valueOf(type.ironSightOffsetY), Float.valueOf(type.ironSightOffsetZ), Float.valueOf(type.ironSightPitch)), 6, 39, marker);
            }
            mc.field_71466_p.func_78276_b(String.format("ADS SNAP %s  CAMERA ZOOM %.1fx", FlansModClient.ironSightCalibrationAdsLock ? "ON" : "OFF", Float.valueOf(FlansModClient.ironSightCalibrationViewZoom)), 6, 50, marker);
        }
    }

    private void updateIronSightCalibrationTool(Minecraft mc) {
        float pitchStep;
        GunType.ScopeAlignment scopeAlignment;
        if (!FlansModClient.ironSightCalibration || mc == null || mc.field_71462_r != null || mc.field_71439_g == null || mc.field_71439_g.func_70115_ae() || mc.field_71474_y.field_74320_O != 0) {
            this.ironSightCalibrationCooldown = 0;
            return;
        }
        ItemStack held = mc.field_71439_g.func_70694_bm();
        if (held == null || !(held.func_77973_b() instanceof ItemGun)) {
            this.ironSightCalibrationCooldown = 0;
            return;
        }
        GunType type = ((ItemGun)held.func_77973_b()).type;
        if (type == null) {
            return;
        }
        AttachmentType scopeAttachment = type.getScope(held);
        GunType.ScopeAlignment scopeAlignment2 = scopeAlignment = scopeAttachment == null ? null : type.getOrCreateScopeAlignment(scopeAttachment);
        if (this.ironSightCalibrationCooldown > 0) {
            --this.ironSightCalibrationCooldown;
            return;
        }
        if (Keyboard.isKeyDown((int)76)) {
            if (scopeAlignment != null) {
                scopeAlignment.x = 0.0f;
                scopeAlignment.y = 0.0f;
                scopeAlignment.z = 0.0f;
                scopeAlignment.pitch = 0.0f;
            } else {
                type.ironSightOffsetX = 0.0f;
                type.ironSightOffsetY = 0.0f;
                type.ironSightOffsetZ = 0.0f;
                type.ironSightPitch = 0.0f;
            }
            FlansModClient.ironSightCalibrationAdsLock = false;
            FlansModClient.ironSightCalibrationViewZoom = 1.0f;
            this.ironSightCalibrationCooldown = 8;
            return;
        }
        if (Keyboard.isKeyDown((int)82)) {
            FlansModClient.ironSightCalibrationAdsLock = !FlansModClient.ironSightCalibrationAdsLock;
            this.ironSightCalibrationCooldown = 8;
            return;
        }
        if (Keyboard.isKeyDown((int)201)) {
            FlansModClient.ironSightCalibrationViewZoom = Math.min(8.0f, FlansModClient.ironSightCalibrationViewZoom + 0.5f);
            this.ironSightCalibrationCooldown = 4;
            return;
        }
        if (Keyboard.isKeyDown((int)209)) {
            FlansModClient.ironSightCalibrationViewZoom = Math.max(1.0f, FlansModClient.ironSightCalibrationViewZoom - 0.5f);
            this.ironSightCalibrationCooldown = 4;
            return;
        }
        if (Keyboard.isKeyDown((int)25)) {
            this.exportIronSightSettings(type, scopeAttachment);
            this.ironSightCalibrationCooldown = 12;
            return;
        }
        float step = Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54) ? 0.01f : 0.0025f;
        float x = 0.0f;
        float y = 0.0f;
        float z = 0.0f;
        float pitch = 0.0f;
        if (Keyboard.isKeyDown((int)203)) {
            x -= step;
        }
        if (Keyboard.isKeyDown((int)205)) {
            x += step;
        }
        if (Keyboard.isKeyDown((int)200)) {
            y += step;
        }
        if (Keyboard.isKeyDown((int)208)) {
            y -= step;
        }
        if (Keyboard.isKeyDown((int)78) || Keyboard.isKeyDown((int)13)) {
            z += step;
        }
        if (Keyboard.isKeyDown((int)74) || Keyboard.isKeyDown((int)12)) {
            z -= step;
        }
        float f = pitchStep = Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54) ? 0.25f : 0.05f;
        if (Keyboard.isKeyDown((int)26)) {
            pitch -= pitchStep;
        }
        if (Keyboard.isKeyDown((int)27)) {
            pitch += pitchStep;
        }
        if (x != 0.0f || y != 0.0f || z != 0.0f || pitch != 0.0f) {
            if (scopeAlignment != null) {
                scopeAlignment.x += x;
                scopeAlignment.y += y;
                scopeAlignment.z += z;
                scopeAlignment.pitch = Math.max(-15.0f, Math.min(15.0f, scopeAlignment.pitch + pitch));
            } else {
                type.ironSightOffsetX += x;
                type.ironSightOffsetY += y;
                type.ironSightOffsetZ += z;
                type.ironSightPitch = Math.max(-15.0f, Math.min(15.0f, type.ironSightPitch + pitch));
            }
            this.ironSightCalibrationCooldown = 2;
        }
    }

    @SubscribeEvent
    public void renderTick(TickEvent.RenderTickEvent event) {
        switch (event.phase) {
            case START: {
                RenderGun.smoothing = event.renderTickTime;
                FlansModClient.applySuppressionCameraRoll(event.renderTickTime);
                this.renderTickStart(Minecraft.func_71410_x(), event.renderTickTime);
                break;
            }
            case END: {
                this.renderTickEnd(Minecraft.func_71410_x());
            }
        }
    }

    @SubscribeEvent
    public void clientTick(TickEvent.ClientTickEvent event) {
        switch (event.phase) {
            case START: {
                ClientTeamsData.Tick();
                JourneyMapCapturePointHook.clientTick(Minecraft.func_71410_x());
                this.clientTickStart(Minecraft.func_71410_x());
                break;
            }
            case END: {
                this.clientTickEnd(Minecraft.func_71410_x());
            }
        }
    }

    public void clientTickStart(Minecraft mc) {
        RemoteDroneClientControl.suppressPlayerMovement(mc);
        GuiConquestDeploy.tickRespawnWait(mc);
        this.updateGrenadeHoldInput(mc);
        this.updateIronSightCalibrationTool(mc);
        this.tryApplyForceSeatMount(mc);
        if (mc != null && mc.field_71439_g != null && mc.field_71441_e != null) {
            Entity riding = mc.field_71439_g.field_70154_o;
            boolean ridingSeatNow = riding instanceof EntitySeat;
            if (ridingSeatNow) {
                EntitySeat seat = (EntitySeat)riding;
                this.lastLocalSeatId = seat.func_145782_y();
                if (seat.driveable != null) {
                    this.lastLocalDriveableId = seat.driveable.func_145782_y();
                }
                this.wasRidingFlanSeat = true;
            } else {
                if (this.wasRidingFlanSeat && riding == null) {
                    this.resetVehicleCameraZoom();
                    long now = System.currentTimeMillis();
                    if (now - this.lastSeatKickReportTime > 1000L && pendingForceSeatId == -1) {
                        this.lastSeatKickReportTime = now;
                        this.seatKickProtectionUntil = now + 30000L;
                        this.seatKickProtectionDimension = mc.field_71441_e.field_73011_w.field_76574_g;
                        FlansMod.log("CLIENT suspected seat kick. lastSeat=" + this.lastLocalSeatId + " lastDriveable=" + this.lastLocalDriveableId);
                        FlansMod.getPacketHandler().sendToServer(new PacketSeatKickDetected(this.lastLocalSeatId, this.lastLocalDriveableId));
                    }
                }
                this.wasRidingFlanSeat = false;
            }
        }
        if (this.tickcount > 0) {
            --this.tickcount;
        }
        if (this.tickcountWounded > 0) {
            --this.tickcountWounded;
        }
        if (FlansMod.ticker % lightOverrideRefreshRate == 0 && mc.field_71441_e != null) {
            int i;
            lightOverrideRefreshRate = mc.field_71474_y.field_74347_j ? 10 : 20;
            for (Vector3i v : blockLightOverrides) {
                mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, v.x, v.y, v.z);
            }
            blockLightOverrides.clear();
            for (Vector3i obj : mc.field_71441_e.field_73010_i) {
                int side;
                int z;
                int y;
                int x;
                MovingObjectPosition ray;
                EntityPlayer player = (EntityPlayer)obj;
                ItemStack currentHeldItem = player.func_71045_bC();
                if (currentHeldItem == null || !(currentHeldItem.func_77973_b() instanceof ItemGun)) continue;
                GunType type = ((ItemGun)currentHeldItem.func_77973_b()).type;
                AttachmentType grip = type.getGrip(currentHeldItem);
                if (grip != null && grip.flashlight) {
                    for (i = 0; i < 2; ++i) {
                        ray = player.func_70614_a((double)(grip.flashlightRange / 2.0f * (float)(i + 1)), 1.0f);
                        if (ray == null) continue;
                        x = ray.field_72311_b;
                        y = ray.field_72312_c;
                        z = ray.field_72309_d;
                        side = ray.field_72310_e;
                        switch (side) {
                            case 0: {
                                --y;
                                break;
                            }
                            case 1: {
                                ++y;
                                break;
                            }
                            case 2: {
                                --z;
                                break;
                            }
                            case 3: {
                                ++z;
                                break;
                            }
                            case 4: {
                                --x;
                                break;
                            }
                            case 5: {
                                ++x;
                            }
                        }
                        blockLightOverrides.add(new Vector3i(x, y, z));
                        mc.field_71441_e.func_72915_b(EnumSkyBlock.Block, x, y, z, 12);
                        mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y + 1, z);
                        mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y - 1, z);
                        mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x + 1, y, z);
                        mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x - 1, y, z);
                        mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y, z + 1);
                        mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y, z - 1);
                    }
                }
                if (!type.matchlock) continue;
                for (i = 0; i < 2; ++i) {
                    ray = player.func_70614_a((double)(2.0f * (float)(i + 1)), 1.0f);
                    if (ray == null) continue;
                    x = ray.field_72311_b;
                    y = ray.field_72312_c;
                    z = ray.field_72309_d;
                    side = ray.field_72310_e;
                    switch (side) {
                        case 0: {
                            --y;
                            break;
                        }
                        case 1: {
                            ++y;
                            break;
                        }
                        case 2: {
                            --z;
                            break;
                        }
                        case 3: {
                            ++z;
                            break;
                        }
                        case 4: {
                            --x;
                            break;
                        }
                        case 5: {
                            ++x;
                        }
                    }
                    blockLightOverrides.add(new Vector3i(x, y, z));
                    mc.field_71441_e.func_72915_b(EnumSkyBlock.Block, x, y, z, 15);
                    mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y + 1, z);
                    mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y - 1, z);
                    mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x + 1, y, z);
                    mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x - 1, y, z);
                    mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y, z + 1);
                    mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y, z - 1);
                }
            }
            for (Vector3i obj : mc.field_71441_e.field_72996_f) {
                EntityBullet bullet;
                if (obj instanceof EntityLiving && Minecraft.func_71410_x().field_71460_t.func_147702_a()) {
                    bullet = (EntityLiving)obj;
                    bullet.func_70070_b(1.572888E7f);
                    if (obj instanceof EntityPlayer) {
                        EntityPlayer human = (EntityPlayer)obj;
                        human.func_70070_b(1.572888E7f);
                        int x = MathHelper.func_76128_c((double)human.field_70165_t);
                        int y = MathHelper.func_76128_c((double)human.field_70163_u);
                        int z = MathHelper.func_76128_c((double)human.field_70161_v);
                        blockLightOverrides.add(new Vector3i(x, y, z));
                        mc.field_71441_e.func_72915_b(EnumSkyBlock.Block, x, y, z, 10);
                        mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y + 1, z);
                        mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y - 1, z);
                        mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x + 1, y, z);
                        mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x - 1, y, z);
                        mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y, z + 1);
                        mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y, z - 1);
                    }
                }
                if (obj instanceof EntityBullet) {
                    bullet = (EntityBullet)((Object)obj);
                    if ((bullet.field_70128_L || !bullet.type.hasLight) && bullet.field_70128_L && !bullet.type.hasLight) continue;
                }
                if (!(obj instanceof EntityMecha)) continue;
                EntityMecha mecha = (EntityMecha)((Object)obj);
                int x = MathHelper.func_76128_c((double)mecha.field_70165_t);
                int y = MathHelper.func_76128_c((double)mecha.field_70163_u);
                int z = MathHelper.func_76128_c((double)mecha.field_70161_v);
                if (mecha.lightLevel() > 0) {
                    blockLightOverrides.add(new Vector3i(x, y, z));
                    mc.field_71441_e.func_72915_b(EnumSkyBlock.Block, x, y, z, Math.max(mc.field_71441_e.func_72957_l(x, y, z), mecha.lightLevel()));
                    mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x + 1, y, z);
                    mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x - 1, y + 1, z);
                    mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y + 1, z);
                    mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y - 1, z);
                    mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y, z + 1);
                    mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, x, y, z - 1);
                }
                if (!mecha.forceDark()) continue;
                for (i = -3; i <= 3; ++i) {
                    for (int j = -3; j <= 3; ++j) {
                        for (int k = -3; k <= 3; ++k) {
                            int xd = i + x;
                            int yd = j + y;
                            int zd = k + z;
                            blockLightOverrides.add(new Vector3i(xd, yd, zd));
                            mc.field_71441_e.func_72915_b(EnumSkyBlock.Sky, xd, yd, zd, Math.abs(i) + Math.abs(j) + Math.abs(k));
                        }
                    }
                }
            }
        }
        if (FlansMod.ticker % vehicleLightOverrideRefreshRate == 0 && mc.field_71441_e != null) {
            vehicleLightOverrideRefreshRate = mc.field_71474_y.field_74347_j ? 1 : 2;
            for (Vector3i v : vehicleLightOverrides) {
                mc.field_71441_e.func_147463_c(EnumSkyBlock.Block, v.x, v.y, v.z);
            }
            vehicleLightOverrides.clear();
        }
    }

    private void updateGrenadeHoldInput(Minecraft mc) {
        boolean rightDown;
        if (mc == null || mc.field_71439_g == null) {
            return;
        }
        EntityClientPlayerMP player = mc.field_71439_g;
        ItemStack stack = player.func_71045_bC();
        boolean holdingGrenade = stack != null && stack.func_77973_b() instanceof ItemGrenade && ((ItemGrenade)stack.func_77973_b()).type.holdToThrow;
        boolean leftDown = holdingGrenade && mc.field_71462_r == null && Mouse.isButtonDown((int)0);
        boolean bl = rightDown = holdingGrenade && mc.field_71462_r == null && Mouse.isButtonDown((int)1);
        if (holdingGrenade) {
            KeyBinding.func_74510_a((int)mc.field_71474_y.field_74312_F.func_151463_i(), (boolean)false);
            KeyBinding.func_74510_a((int)mc.field_71474_y.field_74313_G.func_151463_i(), (boolean)false);
            if (this.grenadeHoldButton == -1) {
                if (leftDown) {
                    this.grenadeHoldButton = 0;
                } else if (rightDown) {
                    this.grenadeHoldButton = 1;
                }
            }
            if (this.grenadeHoldButton != -1) {
                ItemGrenade grenade = (ItemGrenade)stack.func_77973_b();
                ItemGrenade.setPrimed(stack, true);
                player.func_71008_a(stack, grenade.func_77626_a(stack));
            }
        }
        if (this.grenadeHoldButton == 0 && !leftDown) {
            this.releaseHeldGrenade(mc, false);
        } else if (this.grenadeHoldButton == 1 && !rightDown) {
            this.releaseHeldGrenade(mc, true);
        }
        if (!holdingGrenade && this.grenadeHoldButton != -1) {
            if (stack != null && stack.func_77973_b() instanceof ItemGrenade) {
                ItemGrenade.setPrimed(stack, false);
            }
            player.func_71041_bz();
            this.grenadeHoldButton = -1;
        }
        this.grenadeLeftHeld = leftDown;
        this.grenadeRightHeld = rightDown;
    }

    private void releaseHeldGrenade(Minecraft mc, boolean underhand) {
        ItemStack stack;
        EntityClientPlayerMP player = mc.field_71439_g;
        ItemStack itemStack = stack = player == null ? null : player.func_71045_bC();
        if (stack != null && stack.func_77973_b() instanceof ItemGrenade && ((ItemGrenade)stack.func_77973_b()).type.holdToThrow) {
            FlansMod.getPacketHandler().sendToServer(new PacketGrenadeThrow(underhand));
            ItemGrenade.setPrimed(stack, false);
        }
        if (player != null) {
            player.func_71041_bz();
        }
        this.grenadeLeftHeld = false;
        this.grenadeRightHeld = false;
        this.grenadeHoldButton = -1;
    }

    private void resetVehicleCameraZoom() {
        ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)FMLClientHandler.instance().getClient().field_71460_t, (Object)1, (String[])new String[]{"cameraZoom", "af", "field_78503_V"});
    }

    public void clientTickEnd(Minecraft minecraft) {
        int targetFloor;
        RemoteDroneClientControl.restorePlayerMovementKeys(minecraft);
        for (int i = 0; i < killMessages.size(); ++i) {
            --TickHandlerClient.killMessages.get((int)i).timer;
            if (TickHandlerClient.killMessages.get((int)i).timer != 0) continue;
            killMessages.remove(i);
        }
        RenderFlag.angle += 2.0f;
        FlansModClient.tick();
        if (minecraft.field_71441_e != null && minecraft.field_71439_g != null && fpsField != null) {
            try {
                EntityClientPlayerMP player;
                int currentFps = fpsField.getInt(minecraft);
                targetFloor = FlansMod.optimizationFpsFloor;
                if (currentFps < targetFloor) {
                    this.fpsRecoveryTimer = 0;
                    ++this.fpsOptimizationTimer;
                    if (this.fpsOptimizationTimer >= 10) {
                        this.fpsOptimizationTimer = 0;
                        player = minecraft.field_71439_g;
                        List loadedEntities = minecraft.field_71441_e.field_72996_f;
                        EntityDriveable furthestDriveable = null;
                        double maxDistanceSq = -1.0;
                        for (Object obj : loadedEntities) {
                            double distanceSq;
                            Entity entity;
                            if (!(obj instanceof Entity) || !((entity = (Entity)obj) instanceof EntityDriveable)) continue;
                            EntityDriveable driveable = (EntityDriveable)entity;
                            if (driveable.ugly || !((distanceSq = player.func_70068_e(entity)) > maxDistanceSq)) continue;
                            maxDistanceSq = distanceSq;
                            furthestDriveable = driveable;
                        }
                        if (furthestDriveable != null) {
                            furthestDriveable.ugly = true;
                        }
                    }
                } else {
                    this.fpsOptimizationTimer = 0;
                    ++this.fpsRecoveryTimer;
                    if (this.fpsRecoveryTimer >= 5) {
                        this.fpsRecoveryTimer = 0;
                        player = minecraft.field_71439_g;
                        List loadedEntities = minecraft.field_71441_e.field_72996_f;
                        EntityDriveable closestUglyDriveable = null;
                        double minDistanceSq = Double.MAX_VALUE;
                        for (Object obj : loadedEntities) {
                            double distanceSq;
                            Entity entity;
                            if (!(obj instanceof Entity) || !((entity = (Entity)obj) instanceof EntityDriveable)) continue;
                            EntityDriveable driveable = (EntityDriveable)entity;
                            if (!driveable.ugly || !((distanceSq = player.func_70068_e(entity)) < minDistanceSq)) continue;
                            minDistanceSq = distanceSq;
                            closestUglyDriveable = driveable;
                        }
                        if (closestUglyDriveable != null) {
                            closestUglyDriveable.ugly = false;
                        }
                    }
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (minecraft.field_71441_e != null && minecraft.field_71439_g != null && minecraft.field_71474_y != null) {
            ++this.particleThrottleTimer;
            if (this.particleThrottleTimer >= 10) {
                this.particleThrottleTimer = 0;
                int currentSetting = minecraft.field_71474_y.field_74362_aa;
                targetFloor = FlansMod.optimizationFpsFloor;
                int currentFps = 60;
                try {
                    currentFps = fpsField.getInt(minecraft);
                }
                catch (Exception exception) {
                    // empty catch block
                }
                if (currentFps < targetFloor + 10) {
                    if (!this.customParticleThrottlingActive) {
                        this.originalParticleSetting = currentSetting;
                        this.customParticleThrottlingActive = true;
                    }
                    if (currentFps < targetFloor) {
                        minecraft.field_71474_y.field_74362_aa = 2;
                    } else if (currentFps < targetFloor + 5 && minecraft.field_71474_y.field_74362_aa == 0) {
                        minecraft.field_71474_y.field_74362_aa = 1;
                    }
                } else if (this.customParticleThrottlingActive && currentFps >= targetFloor + 15) {
                    if (this.originalParticleSetting != -1) {
                        minecraft.field_71474_y.field_74362_aa = this.originalParticleSetting;
                    }
                    this.originalParticleSetting = -1;
                    this.customParticleThrottlingActive = false;
                }
            }
        }
    }

    public void renderTickStart(Minecraft mc, float smoothing) {
        EntitySeat seat;
        Field modelField;
        Field projField;
        try {
            EntityRenderer renderer = mc.field_71460_t;
            if (renderer != null) {
                projField = ActiveRenderInfo.class.getDeclaredField("projection");
                modelField = ActiveRenderInfo.class.getDeclaredField("modelview");
                projField.setAccessible(true);
                modelField.setAccessible(true);
                FloatBuffer mcProj = (FloatBuffer)projField.get(null);
                FloatBuffer mcModel = (FloatBuffer)modelField.get(null);
                if (mcProj != null && mcModel != null) {
                    ((Buffer)cachedProjectionMatrix).clear();
                    cachedProjectionMatrix.put(mcProj);
                    ((Buffer)cachedProjectionMatrix).flip();
                    ((Buffer)mcProj).flip();
                    ((Buffer)cachedModelviewMatrix).clear();
                    cachedModelviewMatrix.put(mcModel);
                    ((Buffer)cachedModelviewMatrix).flip();
                    ((Buffer)mcModel).flip();
                    isMatrixCacheReadyThisFrame = true;
                }
            }
        }
        catch (Throwable e) {
            try {
                projField = ActiveRenderInfo.class.getDeclaredField("field_74594_b");
                modelField = ActiveRenderInfo.class.getDeclaredField("field_74595_a");
                projField.setAccessible(true);
                modelField.setAccessible(true);
                FloatBuffer mcProj = (FloatBuffer)projField.get(null);
                FloatBuffer mcModel = (FloatBuffer)modelField.get(null);
                if (mcProj != null && mcModel != null) {
                    ((Buffer)cachedProjectionMatrix).clear();
                    cachedProjectionMatrix.put(mcProj);
                    ((Buffer)cachedProjectionMatrix).flip();
                    ((Buffer)mcProj).flip();
                    ((Buffer)cachedModelviewMatrix).clear();
                    cachedModelviewMatrix.put(mcModel);
                    ((Buffer)cachedModelviewMatrix).flip();
                    ((Buffer)mcModel).flip();
                    isMatrixCacheReadyThisFrame = true;
                }
            }
            catch (Throwable ignored) {
                isMatrixCacheReadyThisFrame = false;
            }
        }
        ClientProxy.refreshThermalHotParticles();
        if (mc.field_71439_g != null && mc.field_71439_g.field_70154_o instanceof EntitySeat) {
            seat = (EntitySeat)mc.field_71439_g.field_70154_o;
            if (!(seat.driveable instanceof EntityVehicle && ((EntityVehicle)seat.driveable).aiming && ((EntityVehicle)seat.driveable).getVehicleType().hasAdjustingBarrelFCS())) {
                seat.clearFcsBarrelPitchOffset();
            }
        }
        if (mc.field_71462_r instanceof GuiDriveableController && FlansModClient.controlModeMouse && mc.field_71439_g != null && mc.field_71439_g.field_70154_o instanceof EntitySeat) {
            seat = (EntitySeat)mc.field_71439_g.field_70154_o;
            if (!(!seat.isOpticsCameraActive() || seat.driveable.camera instanceof EntityCamera && ((EntityCamera)seat.driveable.camera).isGuidedCameraActive())) {
                seat.captureOpticsRenderMouse(Mouse.getDX(), Mouse.getDY(), smoothing);
            } else if (seat.isDecoupledStabilizedCameraActive()) {
                seat.captureStabilizedRenderMouse(Mouse.getDX(), Mouse.getDY());
            }
        }
        if (mc.field_71462_r == null && FlansModClient.controlModeMouse) {
            MouseHelper mouse = mc.field_71417_B;
            Entity ridden = mc.field_71439_g.field_70154_o;
            if (ridden instanceof EntityDriveable) {
                EntityDriveable entity = (EntityDriveable)ridden;
                entity.onMouseMoved(mouse.field_74377_a, mouse.field_74375_b);
            }
        }
        FlansModClient.renderTick(smoothing);
        if (mc.field_71439_g != null && mc.field_71439_g.field_70154_o instanceof EntitySeat && (seat = (EntitySeat)mc.field_71439_g.field_70154_o).isDecoupledStabilizedCameraActive()) {
            seat.applyStabilizedRenderViewToPlayer();
        }
        if (mc.field_71451_h instanceof EntityCamera) {
            ((EntityCamera)mc.field_71451_h).updateRenderPose(smoothing);
        }
        RemoteDroneClientControl.update(mc, smoothing);
        if (mc.field_71462_r instanceof GuiDriveableController) {
            guiDriveableController = mc.field_71462_r;
            mc.field_71462_r = null;
        } else {
            guiDriveableController = null;
        }
        FlansModClient.applySuppressionCameraRoll(smoothing);
    }

    public void renderTickEnd(Minecraft mc) {
        RemoteDroneClientControl.restoreAfterRender(mc);
        if (mc.field_71462_r == null && guiDriveableController != null) {
            mc.field_71462_r = guiDriveableController;
            guiDriveableController = null;
        }
        Tessellator tessellator = Tessellator.field_78398_a;
        ScaledResolution scaledresolution = new ScaledResolution(FlansModClient.minecraft, FlansModClient.minecraft.field_71443_c, FlansModClient.minecraft.field_71440_d);
        int i = scaledresolution.func_78326_a();
        int j = scaledresolution.func_78328_b();
        if (FlansModClient.isInFlash) {
            this.isInFlash = true;
            this.flashTime = FlansModClient.flashTime;
            this.tickcountflash = 0;
            FlansModClient.isInFlash = false;
            FlansModClient.flashTime = 0;
        }
        if (this.isInFlash && this.tickcountflash < this.flashTime) {
            FlansModClient.minecraft.field_71460_t.func_78478_c();
            GL11.glEnable((int)3042);
            GL11.glDisable((int)2929);
            GL11.glDepthMask((boolean)false);
            GL11.glBlendFunc((int)770, (int)771);
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            GL11.glDisable((int)3008);
            mc.field_71446_o.func_110577_a(new ResourceLocation("flansmod", "gui/flash.png"));
            tessellator.func_78382_b();
            tessellator.func_78374_a((double)(i / 2 - 2 * j), (double)j, -90.0, 0.0, 1.0);
            tessellator.func_78374_a((double)(i / 2 + 2 * j), (double)j, -90.0, 1.0, 1.0);
            tessellator.func_78374_a((double)(i / 2 + 2 * j), 0.0, -90.0, 1.0, 0.0);
            tessellator.func_78374_a((double)(i / 2 - 2 * j), 0.0, -90.0, 0.0, 0.0);
            tessellator.func_78381_a();
            GL11.glDepthMask((boolean)true);
            GL11.glEnable((int)2929);
            GL11.glEnable((int)3008);
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            ++this.tickcountflash;
        } else {
            this.isInFlash = false;
            this.flashTime = 0;
            this.tickcountflash = 0;
        }
        if (FlansModClient.rankPopup == null) {
            FlansModClient.rankPopup = new GuiRankUpPopup(mc);
        }
        FlansModClient.rankPopup.render(i, j);
        isMatrixCacheReadyThisFrame = false;
    }

    @SubscribeEvent
    public void onClientConnect(FMLNetworkEvent.ClientConnectedToServerEvent event) {
        try {
            NetworkManager manager = event.manager;
            Channel channel = this.getChannel(manager);
            if (channel == null) {
                FlansMod.log("Failed to install Flan's client Icarus V2 guard: NetworkManager channel was null! Sad!");
                return;
            }
            if (channel.pipeline().get("flans_client_seatkick_guard") == null) {
                channel.pipeline().addBefore("packet_handler", "flans_client_seatkick_guard", (ChannelHandler)new ChannelDuplexHandler(){

                    public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
                        S1BPacketEntityAttach packet;
                        if (msg instanceof S1BPacketEntityAttach) {
                            packet = (S1BPacketEntityAttach)msg;
                            int attachedEntityId = this.getAttachEntityId(packet);
                            int vehicleEntityId = this.getAttachVehicleId(packet);
                            int attachType = this.getAttachType(packet);
                            Minecraft mc = Minecraft.func_71410_x();
                            if (mc != null && mc.field_71439_g != null && attachedEntityId == mc.field_71439_g.func_145782_y()) {
                                FlansMod.log("CLIENT ATTACH PACKET FOR LOCAL PLAYER: type=" + attachType + " player=" + attachedEntityId + " vehicle=" + vehicleEntityId + " currentRiding=" + mc.field_71439_g.field_70154_o);
                            }
                        }
                        if (msg instanceof S13PacketDestroyEntities) {
                            packet = (S13PacketDestroyEntities)msg;
                            int[] ids = this.getDestroyEntityIds((S13PacketDestroyEntities)packet);
                            Minecraft mc = Minecraft.func_71410_x();
                            if (mc != null && mc.field_71439_g != null && mc.field_71441_e != null) {
                                boolean rememberedProtection;
                                EntitySeat seat = mc.field_71439_g.field_70154_o instanceof EntitySeat ? (EntitySeat)mc.field_71439_g.field_70154_o : null;
                                long now = System.currentTimeMillis();
                                boolean bl = rememberedProtection = now < TickHandlerClient.this.seatKickProtectionUntil && mc.field_71441_e.field_73011_w.field_76574_g == TickHandlerClient.this.seatKickProtectionDimension;
                                if (seat != null || rememberedProtection) {
                                    int protectedSeatId;
                                    int n = protectedSeatId = seat != null ? seat.func_145782_y() : TickHandlerClient.this.lastLocalSeatId;
                                    int protectedDriveableId = seat != null && seat.driveable != null ? seat.driveable.func_145782_y() : (rememberedProtection ? TickHandlerClient.this.lastLocalDriveableId : -1);
                                    boolean containsProtected = false;
                                    for (int id : ids) {
                                        if ((protectedSeatId < 0 || id != protectedSeatId) && (protectedDriveableId < 0 || id != protectedDriveableId)) continue;
                                        containsProtected = true;
                                        break;
                                    }
                                    if (containsProtected) {
                                        ArrayList<Integer> filtered = new ArrayList<Integer>();
                                        boolean blockedSeat = false;
                                        boolean blockedDriveable = false;
                                        for (int id : ids) {
                                            if (protectedSeatId >= 0 && id == protectedSeatId) {
                                                blockedSeat = true;
                                                continue;
                                            }
                                            if (protectedDriveableId >= 0 && id == protectedDriveableId) {
                                                blockedDriveable = true;
                                                continue;
                                            }
                                            filtered.add(id);
                                        }
                                        FlansMod.log("CLIENT blocked destroy packet for protected seat/driveable. seat=" + protectedSeatId + " driveable=" + protectedDriveableId + " remembered=" + rememberedProtection + " blockedSeat=" + blockedSeat + " blockedDriveable=" + blockedDriveable + " originalCount=" + ids.length + " remainingCount=" + filtered.size());
                                        if (filtered.isEmpty()) {
                                            return;
                                        }
                                        int[] newIds = new int[filtered.size()];
                                        for (int i = 0; i < filtered.size(); ++i) {
                                            newIds[i] = (Integer)filtered.get(i);
                                        }
                                        msg = new S13PacketDestroyEntities(newIds);
                                    }
                                }
                            }
                        }
                        super.channelRead(ctx, msg);
                    }

                    private int getAttachEntityId(S1BPacketEntityAttach packet) {
                        return this.getIntField(packet, "field_149406_b", 1);
                    }

                    private int getAttachVehicleId(S1BPacketEntityAttach packet) {
                        return this.getIntField(packet, "field_149407_c", 2);
                    }

                    private int getAttachType(S1BPacketEntityAttach packet) {
                        return this.getIntField(packet, "field_149408_a", 0);
                    }

                    private int getIntField(Object obj, String preferredName, int fallbackIndex) {
                        try {
                            Field field = obj.getClass().getDeclaredField(preferredName);
                            field.setAccessible(true);
                            return field.getInt(obj);
                        }
                        catch (Throwable field) {
                            try {
                                Field[] fields = obj.getClass().getDeclaredFields();
                                int seen = 0;
                                for (Field field2 : fields) {
                                    if (field2.getType() != Integer.TYPE) continue;
                                    if (seen == fallbackIndex) {
                                        field2.setAccessible(true);
                                        return field2.getInt(obj);
                                    }
                                    ++seen;
                                }
                            }
                            catch (Throwable t) {
                                FlansMod.log("Failed to read int field from " + obj.getClass().getName());
                                t.printStackTrace();
                            }
                            return -999999;
                        }
                    }

                    private int[] getDestroyEntityIds(S13PacketDestroyEntities packet) {
                        try {
                            Field field = S13PacketDestroyEntities.class.getDeclaredField("field_149100_a");
                            field.setAccessible(true);
                            return (int[])field.get(packet);
                        }
                        catch (Throwable t) {
                            FlansMod.log("Failed to read S13PacketDestroyEntities.field_149100_a clientside");
                            t.printStackTrace();
                            return new int[0];
                        }
                    }
                });
            }
            FlansMod.log("Installed Flan's client Icarus V2 guard");
        }
        catch (Exception e) {
            FlansMod.log("Failed to install Flan's client Icarus V2 guard. Sad!");
            e.printStackTrace();
        }
    }

    private void tryApplyForceSeatMount(Minecraft mc) {
        if (pendingForceSeatId == -1) {
            return;
        }
        if (mc == null || mc.field_71441_e == null || mc.field_71439_g == null) {
            return;
        }
        if (System.currentTimeMillis() - pendingForceMountTime > 3000L) {
            FlansMod.log("CLIENT force seat mount expired. seat=" + pendingForceSeatId + " driveable=" + pendingForceDriveableId);
            pendingForceSeatId = -1;
            pendingForceDriveableId = -1;
            return;
        }
        if (mc.field_71439_g.field_70154_o instanceof EntitySeat) {
            EntitySeat currentSeat = (EntitySeat)mc.field_71439_g.field_70154_o;
            if (currentSeat.func_145782_y() == pendingForceSeatId && currentSeat.driveable != null && currentSeat.driveable.func_145782_y() == pendingForceDriveableId) {
                this.restoreRecoveredPlaneFlight(currentSeat, currentSeat.driveable);
                this.seatKickProtectionUntil = 0L;
                this.seatKickProtectionDimension = Integer.MIN_VALUE;
                FlansMod.getPacketHandler().sendToServer(new PacketSeatMountConfirm(pendingForceSeatId, pendingForceDriveableId));
                pendingForceSeatId = -1;
                pendingForceDriveableId = -1;
            }
            return;
        }
        Entity seatEntity = mc.field_71441_e.func_73045_a(pendingForceSeatId);
        Entity driveableEntity = mc.field_71441_e.func_73045_a(pendingForceDriveableId);
        if (!(seatEntity instanceof EntitySeat)) {
            return;
        }
        if (!(driveableEntity instanceof EntityDriveable)) {
            return;
        }
        EntitySeat seat = (EntitySeat)seatEntity;
        EntityDriveable driveable = (EntityDriveable)driveableEntity;
        if (seat.field_70128_L || driveable.field_70128_L) {
            return;
        }
        seat.driveable = driveable;
        seat.field_70153_n = mc.field_71439_g;
        mc.field_71439_g.func_70078_a((Entity)seat);
        if (mc.field_71439_g.field_70154_o == seat) {
            this.restoreRecoveredPlaneFlight(seat, driveable);
            FlansMod.log("CLIENT applied force seat mount. seat=" + pendingForceSeatId + " driveable=" + pendingForceDriveableId);
            this.seatKickProtectionUntil = 0L;
            this.seatKickProtectionDimension = Integer.MIN_VALUE;
            FlansMod.getPacketHandler().sendToServer(new PacketSeatMountConfirm(pendingForceSeatId, pendingForceDriveableId));
            pendingForceSeatId = -1;
            pendingForceDriveableId = -1;
        }
    }

    private void restoreRecoveredPlaneFlight(EntitySeat seat, EntityDriveable driveable) {
        if (seat != null && seat.driver && driveable instanceof EntityPlane) {
            ((EntityPlane)driveable).restoreFlightAfterSeatRecovery();
        }
    }

    private Channel getChannel(NetworkManager manager) {
        try {
            Field field = NetworkManager.class.getDeclaredField("channel");
            field.setAccessible(true);
            return (Channel)field.get(manager);
        }
        catch (Throwable field) {
            try {
                Field[] fields;
                for (Field field2 : fields = NetworkManager.class.getDeclaredFields()) {
                    if (!Channel.class.isAssignableFrom(field2.getType())) continue;
                    field2.setAccessible(true);
                    return (Channel)field2.get(manager);
                }
            }
            catch (Throwable t) {
                FlansMod.log("Failed to reflect NetworkManager Channel field");
                t.printStackTrace();
            }
            return null;
        }
    }

    private void renderAmmoHudPrimary(boolean fancyGui, Minecraft mc, int scaledResWidth, int scaledResHeight, int textX, int textY, int iconX, int iconY) {
        ItemStack stack = mc.field_71439_g.field_71071_by.func_70448_g();
        if (stack != null && stack.func_77973_b() instanceof ItemGun) {
            ItemGun gunItem = (ItemGun)stack.func_77973_b();
            GunType gunType = gunItem.type;
            int x = 0;
            if (!GunType.isBayonetMode(gunType, stack)) {
                for (int n = 0; n < gunType.getNumAmmoItemsInGun(stack); ++n) {
                    ItemStack bulletStack = ((ItemGun)stack.func_77973_b()).getBulletItemStack(stack, n);
                    if (bulletStack == null || bulletStack.func_77973_b() == null || bulletStack.func_77960_j() >= bulletStack.func_77958_k()) continue;
                    RenderHelper.func_74520_c();
                    GL11.glEnable((int)32826);
                    OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
                    TickHandlerClient.drawSlotInventory(mc.field_71466_p, bulletStack, scaledResWidth / 2 + iconX + x, scaledResHeight - iconY);
                    GL11.glDisable((int)32826);
                    RenderHelper.func_74518_a();
                    String s = bulletStack.func_77958_k() - bulletStack.func_77960_j() + "/" + bulletStack.func_77958_k();
                    if (gunType.submode.length >= 2) {
                        s = fancyGui ? s + " [" + gunType.getFireMode(stack).toString().replace("AUTO", "") + "]" : s + "[" + (Object)((Object)gunType.getFireMode(stack)) + "]";
                    }
                    if (bulletStack.func_77958_k() == 1) {
                        s = "";
                    }
                    mc.field_71466_p.func_78276_b(s, scaledResWidth / 2 + textX + x, scaledResHeight - textY, 0);
                    mc.field_71466_p.func_78276_b(s, scaledResWidth / 2 + (textX + 1) + x, scaledResHeight - (textY + 1), 0xFFFFFF);
                    x += 16 + mc.field_71466_p.func_78256_a(s);
                }
            }
        }
    }

    private void renderAmmoHudSecondary(boolean fancyGui, Minecraft mc, int scaledResWidth, int scaledResHeight, int textX, int textY, int iconX, int iconY) {
        ItemStack stack = mc.field_71439_g.field_71071_by.func_70448_g();
        if (stack != null && stack.func_77973_b() instanceof ItemGun) {
            ItemStack offHandStack;
            ItemGun gunItem = (ItemGun)stack.func_77973_b();
            GunType gunType = gunItem.type;
            int x = 0;
            PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)mc.field_71439_g, Side.CLIENT);
            if (gunType.getOneHanded() && data.offHandGunSlot != 0 && (offHandStack = mc.field_71439_g.field_71071_by.func_70301_a(data.offHandGunSlot - 1)) != null && offHandStack.func_77973_b() instanceof ItemGun) {
                GunType offHandGunType = ((ItemGun)offHandStack.func_77973_b()).type;
                for (int n = 0; n < offHandGunType.getNumAmmoItemsInGun(offHandStack); ++n) {
                    ItemStack bulletStack = ((ItemGun)offHandStack.func_77973_b()).getBulletItemStack(offHandStack, n);
                    if (bulletStack == null || bulletStack.func_77973_b() == null || bulletStack.func_77960_j() >= bulletStack.func_77958_k()) continue;
                    String s = bulletStack.func_77958_k() - bulletStack.func_77960_j() + "/" + bulletStack.func_77958_k();
                    if (gunType.submode.length >= 2) {
                        s = fancyGui ? s + " [" + gunType.getFireMode(stack).toString().replace("AUTO", "") + "]" : s + "[" + (Object)((Object)gunType.getFireMode(stack)) + "]";
                    }
                    if (bulletStack.func_77958_k() == 1) {
                        s = "";
                    }
                    RenderHelper.func_74520_c();
                    GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                    GL11.glEnable((int)32826);
                    OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
                    TickHandlerClient.drawSlotInventory(mc.field_71466_p, bulletStack, scaledResWidth / 2 - iconX - x, scaledResHeight - iconY);
                    GL11.glDisable((int)32826);
                    RenderHelper.func_74518_a();
                    mc.field_71466_p.func_78276_b(s, scaledResWidth / 2 - textX - (x += 16 + mc.field_71466_p.func_78256_a(s)), scaledResHeight - textY, 0);
                    mc.field_71466_p.func_78276_b(s, scaledResWidth / 2 - (textX + 1) - x, scaledResHeight - (textY + 1), 0xFFFFFF);
                }
            }
        }
    }

    private static void renderTeamsHUD(Minecraft mc, PacketTeamInfo teamInfo, Tessellator tessellator, int scaledResWidth, int scaledResHeight, String playerUsername) {
        boolean twoTeamMode;
        GL11.glEnable((int)3042);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glDisable((int)3008);
        mc.field_71446_o.func_110577_a(GuiTeamScores.texture);
        tessellator.func_78382_b();
        tessellator.func_78374_a((double)scaledResWidth / 2.0 - 43.0, 27.0, -90.0, 0.33203125, 0.10546875);
        tessellator.func_78374_a((double)scaledResWidth / 2.0 + 43.0, 27.0, -90.0, 0.66796875, 0.10546875);
        tessellator.func_78374_a((double)scaledResWidth / 2.0 + 43.0, 0.0, -90.0, 0.66796875, 0.0);
        tessellator.func_78374_a((double)scaledResWidth / 2.0 - 43.0, 0.0, -90.0, 0.33203125, 0.0);
        tessellator.func_78381_a();
        boolean bl = twoTeamMode = PacketTeamInfo.numTeams == 2 && PacketTeamInfo.sortedByTeam && PacketTeamInfo.teamData.length == 2 && PacketTeamInfo.teamData[0] != null && PacketTeamInfo.teamData[1] != null && PacketTeamInfo.teamData[0].team != null && PacketTeamInfo.teamData[1].team != null;
        if (twoTeamMode) {
            int colour = PacketTeamInfo.teamData[0].team.teamColour;
            GL11.glColor4f((float)((float)(colour >> 16 & 0xFF) / 256.0f), (float)((float)(colour >> 8 & 0xFF) / 256.0f), (float)((float)(colour & 0xFF) / 256.0f), (float)1.0f);
            tessellator.func_78382_b();
            tessellator.func_78374_a((double)scaledResWidth / 2.0 - 43.0, 27.0, -90.0, 0.0, 0.48828125);
            tessellator.func_78374_a((double)scaledResWidth / 2.0 - 19.0, 27.0, -90.0, 0.09375, 0.48828125);
            tessellator.func_78374_a((double)scaledResWidth / 2.0 - 19.0, 0.0, -90.0, 0.09375, 0.3828125);
            tessellator.func_78374_a((double)scaledResWidth / 2.0 - 43.0, 0.0, -90.0, 0.0, 0.3828125);
            tessellator.func_78381_a();
            colour = PacketTeamInfo.teamData[1].team.teamColour;
            GL11.glColor4f((float)((float)(colour >> 16 & 0xFF) / 256.0f), (float)((float)(colour >> 8 & 0xFF) / 256.0f), (float)((float)(colour & 0xFF) / 256.0f), (float)1.0f);
            tessellator.func_78382_b();
            tessellator.func_78374_a((double)scaledResWidth / 2.0 + 19.0, 27.0, -90.0, 0.2421875, 0.48828125);
            tessellator.func_78374_a((double)scaledResWidth / 2.0 + 43.0, 27.0, -90.0, 0.3359375, 0.48828125);
            tessellator.func_78374_a((double)scaledResWidth / 2.0 + 43.0, 0.0, -90.0, 0.3359375, 0.3828125);
            tessellator.func_78374_a((double)scaledResWidth / 2.0 + 19.0, 0.0, -90.0, 0.2421875, 0.3828125);
            tessellator.func_78381_a();
            GL11.glDepthMask((boolean)true);
            GL11.glEnable((int)2929);
            GL11.glEnable((int)3008);
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            mc.field_71466_p.func_78276_b(PacketTeamInfo.teamData[0].score + "", scaledResWidth / 2 - 35, 9, 0);
            mc.field_71466_p.func_78276_b(PacketTeamInfo.teamData[0].score + "", scaledResWidth / 2 - 36, 8, 0xFFFFFF);
            mc.field_71466_p.func_78276_b(PacketTeamInfo.teamData[1].score + "", scaledResWidth / 2 + 35 - mc.field_71466_p.func_78256_a(PacketTeamInfo.teamData[1].score + ""), 9, 0);
            mc.field_71466_p.func_78276_b(PacketTeamInfo.teamData[1].score + "", scaledResWidth / 2 + 34 - mc.field_71466_p.func_78256_a(PacketTeamInfo.teamData[1].score + ""), 8, 0xFFFFFF);
        }
        mc.field_71466_p.func_78276_b(PacketTeamInfo.gametype + "", scaledResWidth / 2 + 48, 9, 0);
        mc.field_71466_p.func_78276_b(PacketTeamInfo.gametype + "", scaledResWidth / 2 + 47, 8, 0xFFFFFF);
        mc.field_71466_p.func_78276_b(PacketTeamInfo.map + "", scaledResWidth / 2 - 47 - mc.field_71466_p.func_78256_a(PacketTeamInfo.map + ""), 9, 0);
        mc.field_71466_p.func_78276_b(PacketTeamInfo.map + "", scaledResWidth / 2 - 48 - mc.field_71466_p.func_78256_a(PacketTeamInfo.map + ""), 8, 0xFFFFFF);
        int secondsLeft = PacketTeamInfo.timeLeft / 20;
        int minutesLeft = secondsLeft / 60;
        String timeLeft = minutesLeft + ":" + ((secondsLeft %= 60) < 10 ? "0" + secondsLeft : Integer.valueOf(secondsLeft));
        mc.field_71466_p.func_78276_b(timeLeft, scaledResWidth / 2 - mc.field_71466_p.func_78256_a(timeLeft) / 2 - 1, 29, 0);
        mc.field_71466_p.func_78276_b(timeLeft, scaledResWidth / 2 - mc.field_71466_p.func_78256_a(timeLeft) / 2, 30, 0xFFFFFF);
        GL11.glDepthMask((boolean)true);
        GL11.glEnable((int)2929);
        GL11.glEnable((int)3008);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        PacketTeamInfo.PlayerScoreData pScoreData = PacketTeamInfo.getPlayerScoreData(playerUsername);
        if (pScoreData != null) {
            mc.field_71466_p.func_78276_b(pScoreData.score + "", scaledResWidth / 2 - 7, 1, 0);
            mc.field_71466_p.func_78276_b(pScoreData.kills + "", scaledResWidth / 2 - 7, 9, 0);
            mc.field_71466_p.func_78276_b(pScoreData.deaths + "", scaledResWidth / 2 - 7, 17, 0);
        }
    }

    private static void injectTeamsExpBar(RenderGameOverlayEvent event, Minecraft mc, PacketTeamInfo teamInfo, String playerUsername) {
        if (mc == null || mc.field_71439_g == null || teamInfo == null) {
            return;
        }
        PacketTeamInfo.PlayerScoreData pScoreData = PacketTeamInfo.getPlayerScoreData(playerUsername);
        if (pScoreData == null) {
            return;
        }
        float progress = (float)pScoreData.exp / 1000.0f;
        if (progress < 0.0f) {
            progress = 0.0f;
        }
        if (progress > 1.0f) {
            progress = 1.0f;
        }
        mc.field_71439_g.field_71106_cc = progress;
        mc.field_71439_g.field_71068_ca = pScoreData.rank;
        mc.field_71439_g.field_71067_cb = pScoreData.rank * 1000 + pScoreData.exp;
    }

    private void renderMiniIndicator(EntitySeat seat, float partialTicks, Minecraft mc, boolean tank) {
        ScaledResolution res = new ScaledResolution(mc, mc.field_71443_c, mc.field_71440_d);
        int width = res.func_78326_a();
        int height = res.func_78328_b();
        int centerX = width - 80;
        int centerY = height - 75;
        DriveableType hullType = DriveableType.getDriveable(tank ? "panzerClassic" : "biplaneClassic");
        DriveableType turretType = DriveableType.getDriveable(tank ? "panzerClassic" : "biplaneClassic");
        if (hullType == null || hullType.model == null) {
            return;
        }
        EntityDriveable ent = seat.driveable;
        GL11.glPushAttrib((int)1048575);
        GL11.glPushMatrix();
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glEnable((int)2929);
        GL11.glEnable((int)3008);
        RenderHelper.func_74520_c();
        GL11.glEnable((int)32826);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        if (tank) {
            GL11.glTranslatef((float)(centerX + 25), (float)((float)(centerY + 38) + (float)((double)ent.throttle * Math.sin(2 * ent.field_70173_aa))), (float)100.0f);
        } else {
            GL11.glTranslatef((float)(centerX + 25), (float)((float)(centerY + 25) + (float)((double)ent.throttle * Math.sin(2 * ent.field_70173_aa))), (float)100.0f);
        }
        float scale = 95.0f * hullType.modelScale / Math.max(hullType.cameraDistance, 1.0f);
        if (!tank) {
            scale = 170.0f * hullType.modelScale / Math.max(hullType.cameraDistance, 1.0f);
        }
        GL11.glScalef((float)(-scale), (float)scale, (float)scale);
        GL11.glRotatef((float)-90.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glRotatef((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        Float wheels = Float.valueOf(0.0f);
        if (ent instanceof EntityVehicle) {
            wheels = Float.valueOf(((EntityVehicle)ent).wheelsYaw);
        }
        float turretYaw = seat.prevLooking.getYaw() + (seat.looking.getYaw() - seat.prevLooking.getYaw()) * partialTicks;
        float turretPitch = seat.prevLooking.getPitch() + (seat.looking.getPitch() - seat.prevLooking.getPitch()) * partialTicks;
        if (tank) {
            GL11.glRotatef((float)70.0f, (float)0.0f, (float)(-0.02f * wheels.floatValue()), (float)-1.0f);
            GL11.glRotatef((float)(ent.throttle * 10.0f), (float)0.0f, (float)0.0f, (float)-1.0f);
        } else {
            GL11.glRotatef((float)180.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            if (ent.axes != null) {
                GL11.glRotatef((float)(ent.axes.getPitch() - 90.0f), (float)0.0f, (float)0.0f, (float)1.0f);
                GL11.glRotatef((float)ent.axes.getRoll(), (float)1.0f, (float)0.0f, (float)0.0f);
            }
        }
        mc.field_71446_o.func_110577_a(FlansModResourceHandler.getTexture(hullType));
        if (tank) {
            hullType.model.renderHullOnly(hullType);
        } else {
            hullType.model.render(hullType);
        }
        if (turretType != null && turretType.model != null && tank) {
            GL11.glPushMatrix();
            GL11.glRotatef((float)(-turretYaw), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glScalef((float)0.01f, (float)0.01f, (float)0.01f);
            mc.field_71446_o.func_110577_a(FlansModResourceHandler.getTexture(turretType));
            turretType.model.renderTurretMk2(turretType);
            if (turretType.model instanceof ModelVehicle) {
                ((ModelVehicle)turretType.model).renderBarrelOnly(turretType, turretPitch);
            }
            mc.field_71446_o.func_110577_a(FlansModResourceHandler.getTexture(turretType));
            GL11.glPopMatrix();
        } else if (!tank) {
            float Roll = seat.driveable.axes.getRoll();
            float Pitch = seat.driveable.axes.getPitch();
            GL11.glRotatef((float)(-Roll), (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glRotatef((float)(-Pitch), (float)0.0f, (float)0.0f, (float)1.0f);
        }
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        RenderHelper.func_74518_a();
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }

    private static void drawSlotInventory(FontRenderer fontRenderer, ItemStack itemstack, int i, int j) {
        if (itemstack == null || itemstack.func_77973_b() == null) {
            return;
        }
        itemRenderer.func_77015_a(fontRenderer, FlansModClient.minecraft.field_71446_o, itemstack, i, j);
        itemRenderer.func_77021_b(fontRenderer, FlansModClient.minecraft.field_71446_o, itemstack, i, j);
    }

    public static void drawTextScaled(String text, int posX, int posY, double par4, int color) {
        Minecraft mc = Minecraft.func_71410_x();
        GL11.glPushMatrix();
        GL11.glTranslated((double)posX, (double)posY, (double)0.0);
        GL11.glScaled((double)par4, (double)par4, (double)par4);
        mc.field_71466_p.func_78276_b(text, 0, 0, color);
        GL11.glPopMatrix();
    }

    private void drawVehicleFCS(EntityVehicle vehicle, EntitySeat seat, DriveableType type, int scaledResWidth, int scaledResHeight, float partialTicks) {
        int markerY;
        int markerX;
        int fcsKeyCode;
        boolean resetKeyDown;
        EntityLivingBase view;
        Minecraft mc = Minecraft.func_71410_x();
        float hudScale = this.getFcsHudScale(scaledResWidth, scaledResHeight);
        Object object = view = mc.field_71451_h instanceof EntityLivingBase ? mc.field_71451_h : mc.field_71439_g;
        if (view == null || type.fcsMaxRange <= 0.0f) {
            return;
        }
        if (this.fcsLasedEntityId != vehicle.func_145782_y()) {
            this.fcsLasedEntityId = vehicle.func_145782_y();
            this.clearFcsSolution(seat);
        }
        this.updateFcsLiveRange(type, (Entity)view, vehicle, seat, partialTicks, type.fcsMaxRange);
        int resetKeyCode = KeyInputHandler.fcsResetRange.func_151463_i();
        boolean bl = resetKeyDown = resetKeyCode >= 0 ? Keyboard.isKeyDown((int)resetKeyCode) : Mouse.isButtonDown((int)(resetKeyCode + 100));
        if (resetKeyDown && !this.fcsResetKeyHeld) {
            TickHandlerClient.requestFcsReset();
        }
        this.fcsResetKeyHeld = resetKeyDown;
        if (fcsResetRequested) {
            fcsResetRequested = false;
            this.clearFcsSolution(seat);
            fcsRangeCleared = true;
        }
        if ((fcsKeyCode = KeyInputHandler.fcsRangefinder.func_151463_i()) >= 0 && Keyboard.isKeyDown((int)fcsKeyCode)) {
            fcsRangeRequested = true;
        }
        if (fcsRangeRequested) {
            fcsRangeRequested = false;
            fcsRangeCleared = false;
            this.updateFcsLasedRange(vehicle, seat, type, scaledResHeight);
        } else if (!type.fcsRequireRangeKey && !fcsRangeCleared) {
            this.updateFcsLasedRange(vehicle, seat, type, scaledResHeight);
        }
        this.updateFcsEditTool(type, vehicle.currentGunsight);
        this.updateFcsBarrelSolution(vehicle, seat, type);
        if (fcsRangeCleared) {
            int sight = vehicle.currentGunsight;
            int color = type.getFcsColor(sight);
            this.drawFcsLabel(mc, type, sight, scaledResWidth, scaledResHeight);
            this.drawCenteredFcsText(mc, "0", scaledResWidth / 2 + this.scaleFcsOffset(type.getFcsRangeX(sight), hudScale), scaledResHeight / 2 + this.scaleFcsOffset(type.getFcsRangeY(sight), hudScale), color, type.getFcsRangeScale(sight) * hudScale);
            if (type.fcsDebug) {
                this.drawFcsDebug(mc, vehicle, type, sight, 0.0f, 0.0f, this.getFcsBulletSpeed(vehicle, seat), this.getFcsShellMultiplier(vehicle), this.getFcsShellFallSpeed(vehicle));
            }
            if (type.fcsEditMode) {
                this.drawFcsEditTool(mc, type, sight, scaledResWidth, scaledResHeight);
            }
            return;
        }
        if (!this.fcsHasLiveRange) {
            int sight = vehicle.currentGunsight;
            int color = type.getFcsColor(sight);
            this.drawFcsLabel(mc, type, sight, scaledResWidth, scaledResHeight);
            this.drawCenteredFcsText(mc, "----", scaledResWidth / 2 + this.scaleFcsOffset(type.getFcsRangeX(sight), hudScale), scaledResHeight / 2 + this.scaleFcsOffset(type.getFcsRangeY(sight), hudScale), color, type.getFcsRangeScale(sight) * hudScale);
            if (type.fcsDebug) {
                this.fcsLasedDrag = this.getFcsHorizontalDrag(vehicle, type);
                this.fcsLasedVerticalDrag = this.getFcsVerticalDrag(vehicle, type);
                this.drawFcsDebug(mc, vehicle, type, sight, 0.0f, 0.0f, this.getFcsBulletSpeed(vehicle, seat), this.getFcsShellMultiplier(vehicle), this.getFcsShellFallSpeed(vehicle));
            }
            if (type.fcsEditMode) {
                this.drawFcsEditTool(mc, type, sight, scaledResWidth, scaledResHeight);
            }
            return;
        }
        int sight = vehicle.currentGunsight;
        int color = type.getFcsColor(sight);
        this.drawFcsLabel(mc, type, sight, scaledResWidth, scaledResHeight);
        this.drawCenteredFcsText(mc, String.format("%.0f", Float.valueOf(this.fcsLiveRange)), scaledResWidth / 2 + this.scaleFcsOffset(type.getFcsRangeX(sight), hudScale), scaledResHeight / 2 + this.scaleFcsOffset(type.getFcsRangeY(sight), hudScale), color, type.getFcsRangeScale(sight) * hudScale);
        if (type.hasAdjustingSightFCS() && this.fcsHasLasedRange) {
            markerX = scaledResWidth / 2 + this.scaleFcsOffset(type.getFcsMarkerX(sight), hudScale);
            markerY = scaledResHeight / 2 + this.scaleFcsOffset(type.getFcsMarkerY(sight), hudScale) + Math.round(this.fcsLasedMarkerOffset);
            this.drawFcsMarker(type, sight, markerX, markerY, hudScale);
            this.drawFcsSpreadIndicator(type, sight, markerX, markerY, this.getFcsSpreadPixels(vehicle, type, scaledResHeight, this.fcsLasedSpread));
        }
        if (type.isFcsBothWeapon() && this.fcsHasLasedRange && this.fcsCoaxBulletSpeed > 0.01f) {
            markerX = scaledResWidth / 2 + this.scaleFcsOffset(type.getFcsMarkerX(sight), hudScale);
            markerY = scaledResHeight / 2 + this.scaleFcsOffset(type.getFcsMarkerY(sight), hudScale) + Math.round(this.fcsCoaxMarkerOffset);
            this.drawFcsCoaxMarker(type, sight, markerX, markerY, hudScale);
            this.drawFcsSpreadIndicator(type, sight, markerX, markerY, this.getFcsSpreadPixels(vehicle, type, scaledResHeight, this.fcsCoaxSpread));
        }
        if (type.fcsDebug) {
            this.drawFcsDebug(mc, vehicle, type, sight, this.fcsLasedRange, this.fcsLasedMarkerOffset, this.fcsLasedBulletSpeed, this.fcsLasedShellMultiplier, this.fcsLasedFallSpeed);
        }
        if (type.fcsEditMode) {
            this.drawFcsEditTool(mc, type, sight, scaledResWidth, scaledResHeight);
        }
    }

    private void updateFcsLiveRange(DriveableType type, Entity view, EntityDriveable ownVehicle, EntitySeat seat, float partialTicks, float maxRange) {
        Vector3f seatLook;
        Vec3 start = Vec3.func_72443_a((double)(view.field_70169_q + (view.field_70165_t - view.field_70169_q) * (double)partialTicks), (double)(view.field_70167_r + (view.field_70163_u - view.field_70167_r) * (double)partialTicks), (double)(view.field_70166_s + (view.field_70161_v - view.field_70166_s) * (double)partialTicks));
        Vector3f vector3f = seatLook = seat == null ? null : seat.getRangefinderLookVector();
        Vec3 look = seatLook == null ? (view instanceof EntityLivingBase ? ((EntityLivingBase)view).func_70676_i(partialTicks) : Minecraft.func_71410_x().field_71439_g.func_70676_i(partialTicks)) : Vec3.func_72443_a((double)seatLook.x, (double)seatLook.y, (double)seatLook.z).func_72432_b();
        Vec3 end = start.func_72441_c(look.field_72450_a * (double)maxRange, look.field_72448_b * (double)maxRange, look.field_72449_c * (double)maxRange);
        MovingObjectPosition blockHit = this.rayTraceFcsBlocks(view, start, end);
        Vec3 hitVec = blockHit == null ? null : blockHit.field_72307_f;
        double nearestDistance = hitVec == null ? (double)maxRange : start.func_72438_d(hitVec);
        AxisAlignedBB searchBox = AxisAlignedBB.func_72330_a((double)Math.min(start.field_72450_a, end.field_72450_a), (double)Math.min(start.field_72448_b, end.field_72448_b), (double)Math.min(start.field_72449_c, end.field_72449_c), (double)Math.max(start.field_72450_a, end.field_72450_a), (double)Math.max(start.field_72448_b, end.field_72448_b), (double)Math.max(start.field_72449_c, end.field_72449_c)).func_72314_b(2.0, 2.0, 2.0);
        List entities = view.field_70170_p.func_72839_b(view, searchBox);
        for (Object obj : entities) {
            double distance;
            Entity entity;
            if (!(obj instanceof Entity) || (entity = (Entity)obj) instanceof EntityDriveable || entity instanceof EntitySeat || !entity.func_70067_L() || entity == ownVehicle) continue;
            float border = entity.func_70111_Y();
            AxisAlignedBB box = entity.field_70121_D.func_72314_b((double)border, (double)border, (double)border);
            MovingObjectPosition intercept = box.func_72327_a(start, end);
            Object entityHit = box.func_72318_a(start) ? start : (intercept == null ? null : intercept.field_72307_f);
            if (entityHit == null || !((distance = start.func_72438_d(entityHit)) < nearestDistance)) continue;
            nearestDistance = distance;
            hitVec = entityHit;
        }
        for (Object obj : view.field_70170_p.field_72996_f) {
            double distance;
            Vec3 driveableHit;
            EntityDriveable driveable;
            if (!(obj instanceof EntityDriveable) || (driveable = (EntityDriveable)obj) == ownVehicle || driveable.field_70128_L || !this.isDriveableNearFcsRay(driveable, start, end) || (driveableHit = this.rayTraceFcsDriveable(driveable, start, end)) == null || !((distance = start.func_72438_d(driveableHit)) < nearestDistance)) continue;
            nearestDistance = distance;
            hitVec = driveableHit;
        }
        Vec3 indicatorHit = RenderRVIOverlay.rayTraceIndicators(start, end, nearestDistance);
        if (indicatorHit != null) {
            hitVec = indicatorHit;
        }
        if (hitVec == null) {
            this.fcsHasLiveRange = false;
            return;
        }
        double diffX = hitVec.field_72450_a - start.field_72450_a;
        double diffY = hitVec.field_72448_b - start.field_72448_b;
        double diffZ = hitVec.field_72449_c - start.field_72449_c;
        this.fcsLiveRange = MathHelper.func_76133_a((double)(diffX * diffX + diffY * diffY + diffZ * diffZ));
        this.fcsLiveHorizontalRange = MathHelper.func_76133_a((double)(diffX * diffX + diffZ * diffZ));
        this.fcsLiveVerticalRange = (float)diffY;
        this.fcsLiveTargetX = hitVec.field_72450_a;
        this.fcsLiveTargetY = hitVec.field_72448_b;
        this.fcsLiveTargetZ = hitVec.field_72449_c;
        this.fcsHasLiveRange = true;
    }

    private void drawHelicopterOpticsHud(EntityDriveable driveable, EntitySeat seat, int width, int height, float partialTicks) {
        boolean hasRange;
        boolean resetKeyDown;
        EntityClientPlayerMP view;
        Minecraft mc = Minecraft.func_71410_x();
        DriveableType type = driveable.getDriveableType();
        Seat config = this.getOpticsHudConfig(type, seat);
        Object object = view = mc.field_71451_h == null ? mc.field_71439_g : mc.field_71451_h;
        if (view == null || config == null) {
            return;
        }
        if (this.fcsLasedEntityId != driveable.func_145782_y() || this.fcsLasedSeatId != seat.func_145782_y()) {
            this.fcsLasedEntityId = driveable.func_145782_y();
            this.fcsLasedSeatId = seat.func_145782_y();
            this.clearFcsSolution(null);
        }
        this.updateFcsLiveRange(type, (Entity)view, driveable, seat, partialTicks, config.opticsHudMaxRange);
        int resetKeyCode = KeyInputHandler.fcsResetRange.func_151463_i();
        boolean bl = resetKeyDown = resetKeyCode >= 0 ? Keyboard.isKeyDown((int)resetKeyCode) : Mouse.isButtonDown((int)(resetKeyCode + 100));
        if (resetKeyDown && !this.fcsResetKeyHeld) {
            TickHandlerClient.requestFcsReset();
        }
        this.fcsResetKeyHeld = resetKeyDown;
        int fcsKeyCode = KeyInputHandler.fcsRangefinder.func_151463_i();
        if (fcsKeyCode >= 0 && Keyboard.isKeyDown((int)fcsKeyCode)) {
            fcsRangeRequested = true;
        }
        if (fcsResetRequested) {
            fcsResetRequested = false;
            this.clearFcsSolution(null);
            fcsRangeCleared = true;
        }
        if (fcsRangeRequested) {
            fcsRangeRequested = false;
            fcsRangeCleared = false;
            this.copyLiveRangeToLaser();
        } else if (!config.opticsHudRequireRangeKey && !fcsRangeCleared) {
            this.copyLiveRangeToLaser();
        }
        int sight = Math.max(0, seat.currentGunsight);
        int centerX = width / 2;
        int centerY = height / 2;
        int color = config.getOpticsHudColor(sight);
        for (int element = 0; element < 5; ++element) {
            if (element == 4 && !config.opticsHudElevationIndicator) continue;
            this.drawOpticsHudTexture(config, element, sight, centerX, centerY);
        }
        float displayedRange = config.opticsHudRequireRangeKey ? this.fcsLasedRange : this.fcsLiveRange;
        boolean bl2 = hasRange = config.opticsHudRequireRangeKey ? this.fcsHasLasedRange : this.fcsHasLiveRange;
        String rangeText = fcsRangeCleared ? "0" : (hasRange ? String.format("%.0f", Float.valueOf(displayedRange)) : "----");
        float uniformScale = config.getOpticsHudUniformScale(sight);
        this.drawCenteredFcsText(mc, rangeText, centerX + Math.round((float)config.getOpticsHudX(0, sight) * uniformScale), centerY + Math.round((float)config.getOpticsHudY(0, sight) * uniformScale), color, config.getOpticsHudScale(0, sight) * uniformScale);
        float horizontalSpeed = this.getLegacyHudSpeed(driveable);
        int speedX = centerX + Math.round((float)config.getOpticsHudX(1, sight) * uniformScale);
        int speedY = centerY + Math.round((float)config.getOpticsHudY(1, sight) * uniformScale);
        float speedScale = config.getOpticsHudScale(1, sight) * uniformScale;
        this.drawCenteredFcsText(mc, String.format("%.0f", Float.valueOf(horizontalSpeed)), speedX, speedY, color, speedScale);
        this.drawHelicopterTraverseIndicator(mc, seat, config, sight, centerX, centerY, color);
        if (config.opticsHudElevationIndicator) {
            this.drawHelicopterElevationIndicator(mc, seat, config, sight, centerX, centerY, color);
        }
        this.drawHelicopterCompass(mc, seat, config, sight, centerX, centerY, color);
        this.updateOpticsHudEditTool(type, config, config.id, sight);
        if (config.opticsHudEdit) {
            this.drawOpticsHudEditTool(mc, config, config.id, sight, width, height);
        }
    }

    private float getLegacyHudSpeed(EntityDriveable driveable) {
        Vector3f forwards = driveable.axes.getXAxis().normalise(null);
        float forwardSpeedSquared = forwards.x * (float)driveable.field_70159_w * forwards.x * (float)driveable.field_70159_w + forwards.y * (float)driveable.field_70181_x * forwards.y * (float)driveable.field_70181_x + forwards.z * (float)driveable.field_70179_y * forwards.z * (float)driveable.field_70179_y;
        float forwardSpeed = MathHelper.func_76129_c((float)forwardSpeedSquared);
        float speed = 0.0f;
        if (forwardSpeed >= 1.05f && (Math.abs(driveable.field_70159_w) > 0.2 || Math.abs(driveable.field_70179_y) > 0.2)) {
            speed = 1572.6646f * (float)Math.log(forwardSpeed);
        } else if (Math.abs(driveable.field_70159_w) > 0.2 || Math.abs(driveable.field_70179_y) > 0.2) {
            speed = forwardSpeed * 74.0f;
        }
        if (driveable instanceof EntityPlane && ((EntityPlane)driveable).control != null) {
            speed = (float)((double)((EntityPlane)driveable).control.V * 2.23694);
        }
        return speed;
    }

    private Seat getOpticsHudConfig(DriveableType type, EntitySeat seat) {
        if (type == null || seat == null || seat.seatInfo == null) {
            return null;
        }
        Seat own = seat.seatInfo;
        if (own.opticsHudInheritSeat >= 0 && type.seats != null && own.opticsHudInheritSeat < type.seats.length && type.seats[own.opticsHudInheritSeat] != null) {
            return type.seats[own.opticsHudInheritSeat];
        }
        if (own.opticsHudInheritSeat == -2 && seat.driver && !own.opticsHudOverridePilotDefaults && type.seats != null && type.seats.length > 1 && type.seats[1] != null) {
            return type.seats[1];
        }
        return own;
    }

    private void copyLiveRangeToLaser() {
        if (!this.fcsHasLiveRange) {
            this.fcsHasLasedRange = false;
            return;
        }
        this.fcsHasLasedRange = true;
        this.fcsLasedRange = this.fcsLiveRange;
        this.fcsLasedHorizontalRange = this.fcsLiveHorizontalRange;
        this.fcsLasedVerticalRange = this.fcsLiveVerticalRange;
    }

    private void drawOpticsHudTexture(Seat config, int element, int sight, int centerX, int centerY) {
        String texture = config.getOpticsHudTexture(element, sight);
        if (texture == null || texture.length() == 0) {
            return;
        }
        float uniformScale = config.getOpticsHudUniformScale(sight);
        float scale = Math.max(0.1f, config.getOpticsHudScale(element, sight) * uniformScale);
        int textureWidth = Math.max(1, Math.round((float)config.opticsHudTextureWidth[element] * scale));
        int textureHeight = Math.max(1, Math.round((float)config.opticsHudTextureHeight[element] * scale));
        int x = centerX + Math.round((float)config.getOpticsHudX(element, sight) * uniformScale);
        int y = centerY + Math.round((float)config.getOpticsHudY(element, sight) * uniformScale);
        GL11.glPushAttrib((int)8193);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(FlansModResourceHandler.getScope(texture));
        Tessellator tessellator = Tessellator.field_78398_a;
        tessellator.func_78382_b();
        tessellator.func_78374_a((double)(x - textureWidth / 2), (double)(y + textureHeight / 2), -89.0, 0.0, 1.0);
        tessellator.func_78374_a((double)(x + textureWidth / 2), (double)(y + textureHeight / 2), -89.0, 1.0, 1.0);
        tessellator.func_78374_a((double)(x + textureWidth / 2), (double)(y - textureHeight / 2), -89.0, 1.0, 0.0);
        tessellator.func_78374_a((double)(x - textureWidth / 2), (double)(y - textureHeight / 2), -89.0, 0.0, 0.0);
        tessellator.func_78381_a();
        GL11.glPopAttrib();
    }

    private void drawHelicopterTraverseIndicator(Minecraft mc, EntitySeat seat, Seat config, int sight, int centerX, int centerY, int color) {
        float uniformScale = config.getOpticsHudUniformScale(sight);
        float scale = Math.max(0.1f, config.getOpticsHudScale(2, sight) * uniformScale);
        float x = (float)centerX + (float)config.getOpticsHudX(2, sight) * uniformScale;
        float y = (float)centerY + (float)config.getOpticsHudY(2, sight) * uniformScale;
        float rawYaw = seat.playerLooking == null ? 0.0f : seat.playerLooking.getYaw();
        float yaw = MathHelper.func_76131_a((float)rawYaw, (float)seat.seatInfo.minYaw, (float)seat.seatInfo.maxYaw);
        if (config.getOpticsHudTexture(2, sight) == null) {
            float halfWidth = 45.0f * scale;
            float yawSpan = Math.max(1.0f, seat.seatInfo.maxYaw - seat.seatInfo.minYaw);
            float markerX = x - halfWidth + MathHelper.func_76131_a((float)((yaw - seat.seatInfo.minYaw) / yawSpan), (float)0.0f, (float)1.0f) * halfWidth * 2.0f;
            this.beginFcsLines(color, 0.9f);
            this.drawFcsLine(x - halfWidth, y, x + halfWidth, y, 1.0f);
            this.drawFcsLine(x - halfWidth, y - 4.0f * scale, x - halfWidth, y + 4.0f * scale, 1.0f);
            this.drawFcsLine(x + halfWidth, y - 4.0f * scale, x + halfWidth, y + 4.0f * scale, 1.0f);
            this.drawFcsLine(markerX, y - 5.0f * scale, markerX, y + 5.0f * scale, 1.5f);
            GL11.glPopAttrib();
        }
        this.drawCenteredFcsText(mc, String.format("AZ %+.1f", Float.valueOf(yaw)), Math.round(x), Math.round(y + 12.0f * scale), color, scale);
    }

    private void drawHelicopterElevationIndicator(Minecraft mc, EntitySeat seat, Seat config, int sight, int centerX, int centerY, int color) {
        float uniformScale = config.getOpticsHudUniformScale(sight);
        float scale = Math.max(0.1f, config.getOpticsHudScale(4, sight) * uniformScale);
        float x = (float)centerX + (float)config.getOpticsHudX(4, sight) * uniformScale;
        float y = (float)centerY + (float)config.getOpticsHudY(4, sight) * uniformScale;
        float rawPitch = seat.playerLooking == null ? 0.0f : seat.playerLooking.getPitch();
        float pitch = MathHelper.func_76131_a((float)rawPitch, (float)seat.seatInfo.minPitch, (float)seat.seatInfo.maxPitch);
        if (config.getOpticsHudTexture(4, sight) == null) {
            float halfHeight = 45.0f * scale;
            float pitchSpan = Math.max(1.0f, seat.seatInfo.maxPitch - seat.seatInfo.minPitch);
            float markerY = y + halfHeight - MathHelper.func_76131_a((float)((pitch - seat.seatInfo.minPitch) / pitchSpan), (float)0.0f, (float)1.0f) * halfHeight * 2.0f;
            this.beginFcsLines(color, 0.9f);
            this.drawFcsLine(x, y - halfHeight, x, y + halfHeight, 1.0f);
            this.drawFcsLine(x - 4.0f * scale, y - halfHeight, x + 4.0f * scale, y - halfHeight, 1.0f);
            this.drawFcsLine(x - 4.0f * scale, y + halfHeight, x + 4.0f * scale, y + halfHeight, 1.0f);
            this.drawFcsLine(x - 5.0f * scale, markerY, x + 5.0f * scale, markerY, 1.5f);
            GL11.glPopAttrib();
        }
        this.drawCenteredFcsText(mc, String.format("EL %+.1f", Float.valueOf(-pitch)), Math.round(x), Math.round(y + 57.0f * scale), color, scale);
    }

    private void drawHelicopterCompass(Minecraft mc, EntitySeat seat, Seat config, int sight, int centerX, int centerY, int color) {
        float uniformScale = config.getOpticsHudUniformScale(sight);
        float scale = Math.max(0.1f, config.getOpticsHudScale(3, sight) * uniformScale);
        float x = (float)centerX + (float)config.getOpticsHudX(3, sight) * uniformScale;
        float y = (float)centerY + (float)config.getOpticsHudY(3, sight) * uniformScale;
        Vector3f look = seat.getRangefinderLookVector();
        float heading = (float)Math.toDegrees(Math.atan2(look.x, -look.z));
        if (heading < 0.0f) {
            heading += 360.0f;
        }
        if (config.getOpticsHudTexture(3, sight) == null) {
            int offset;
            this.beginFcsLines(color, 0.9f);
            for (offset = -60; offset <= 60; offset += 10) {
                float tickX = x + (float)offset * 1.5f * scale;
                float tickHeight = offset % 30 == 0 ? 7.0f * scale : 4.0f * scale;
                this.drawFcsLine(tickX, y, tickX, y + tickHeight, 1.0f);
            }
            this.drawFcsLine(x, y + 10.0f * scale, x, y + 17.0f * scale, 2.0f);
            GL11.glPopAttrib();
            for (offset = -60; offset <= 60; offset += 30) {
                int mark;
                for (mark = Math.round(heading + (float)offset); mark < 0; mark += 360) {
                }
                while (mark >= 360) {
                    mark -= 360;
                }
                this.drawCenteredFcsText(mc, this.getCompassLabel(mark), Math.round(x + (float)offset * 1.5f * scale), Math.round(y - 10.0f * scale), color, scale);
            }
        }
        this.drawHelicopterCompassMarker(config, sight, Math.round(x), Math.round(y), scale, color);
        this.drawCenteredFcsText(mc, String.format("%03.0f", Float.valueOf(heading)), Math.round(x), Math.round(y + 19.0f * scale), color, scale);
    }

    private void drawHelicopterCompassMarker(Seat config, int sight, int x, int y, float scale, int color) {
        String marker = config.getOpticsHudCompassMarker(sight);
        int markerX = x + Math.round((float)config.opticsHudCompassMarkerX * scale);
        int markerY = y + Math.round((float)config.opticsHudCompassMarkerY * scale);
        if (marker != null && marker.length() > 0) {
            int markerWidth = Math.max(1, Math.round((float)config.opticsHudCompassMarkerWidth * scale));
            int markerHeight = Math.max(1, Math.round((float)config.opticsHudCompassMarkerHeight * scale));
            GL11.glPushAttrib((int)8193);
            GL11.glEnable((int)3553);
            GL11.glEnable((int)3042);
            GL11.glBlendFunc((int)770, (int)771);
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(FlansModResourceHandler.getScope(marker));
            Tessellator tessellator = Tessellator.field_78398_a;
            tessellator.func_78382_b();
            tessellator.func_78374_a((double)(markerX - markerWidth / 2), (double)(markerY + markerHeight / 2), -88.0, 0.0, 1.0);
            tessellator.func_78374_a((double)(markerX + markerWidth / 2), (double)(markerY + markerHeight / 2), -88.0, 1.0, 1.0);
            tessellator.func_78374_a((double)(markerX + markerWidth / 2), (double)(markerY - markerHeight / 2), -88.0, 1.0, 0.0);
            tessellator.func_78374_a((double)(markerX - markerWidth / 2), (double)(markerY - markerHeight / 2), -88.0, 0.0, 0.0);
            tessellator.func_78381_a();
            GL11.glPopAttrib();
            return;
        }
        this.beginFcsLines(color, 1.0f);
        this.drawFcsLine(markerX, (float)markerY - 8.0f * scale, (float)markerX - 5.0f * scale, markerY, 1.5f * scale);
        this.drawFcsLine((float)markerX - 5.0f * scale, markerY, (float)markerX + 5.0f * scale, markerY, 1.5f * scale);
        this.drawFcsLine((float)markerX + 5.0f * scale, markerY, markerX, (float)markerY - 8.0f * scale, 1.5f * scale);
        GL11.glPopAttrib();
    }

    private String getCompassLabel(int heading) {
        int cardinal = (heading + 15) / 30 * 30 % 360;
        if (cardinal == 0) {
            return "N";
        }
        if (cardinal == 90) {
            return "E";
        }
        if (cardinal == 180) {
            return "S";
        }
        if (cardinal == 270) {
            return "W";
        }
        return Integer.toString(cardinal / 10);
    }

    private void beginFcsLines(int color, float alpha) {
        GL11.glPushAttrib((int)8193);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glColor4f((float)((float)(color >> 16 & 0xFF) / 255.0f), (float)((float)(color >> 8 & 0xFF) / 255.0f), (float)((float)(color & 0xFF) / 255.0f), (float)alpha);
    }

    private MovingObjectPosition rayTraceFcsBlocks(Entity view, Vec3 start, Vec3 end) {
        double deltaX = end.field_72450_a - start.field_72450_a;
        double deltaY = end.field_72448_b - start.field_72448_b;
        double deltaZ = end.field_72449_c - start.field_72449_c;
        double length = Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ);
        if (length < 1.0E-6) {
            return null;
        }
        double segmentLength = 64.0;
        int segmentCount = Math.max(1, (int)Math.ceil(length / 64.0));
        Vec3 segmentStart = start;
        for (int segment = 1; segment <= segmentCount; ++segment) {
            double fraction = Math.min(1.0, (double)segment * 64.0 / length);
            Vec3 segmentEnd = start.func_72441_c(deltaX * fraction, deltaY * fraction, deltaZ * fraction);
            MovingObjectPosition hit = view.field_70170_p.func_72933_a(segmentStart, segmentEnd);
            if (hit != null) {
                return hit;
            }
            if (!view.field_70170_p.func_72899_e(MathHelper.func_76128_c((double)segmentEnd.field_72450_a), MathHelper.func_76128_c((double)segmentEnd.field_72448_b), MathHelper.func_76128_c((double)segmentEnd.field_72449_c))) {
                return null;
            }
            segmentStart = segmentEnd;
        }
        return null;
    }

    private boolean isDriveableNearFcsRay(EntityDriveable driveable, Vec3 start, Vec3 end) {
        double rayX = end.field_72450_a - start.field_72450_a;
        double rayY = end.field_72448_b - start.field_72448_b;
        double rayZ = end.field_72449_c - start.field_72449_c;
        double rayLengthSq = rayX * rayX + rayY * rayY + rayZ * rayZ;
        if (rayLengthSq < 1.0E-6) {
            return false;
        }
        double toDriveableX = driveable.field_70165_t - start.field_72450_a;
        double toDriveableY = driveable.field_70163_u - start.field_72448_b;
        double toDriveableZ = driveable.field_70161_v - start.field_72449_c;
        double alongRay = (toDriveableX * rayX + toDriveableY * rayY + toDriveableZ * rayZ) / rayLengthSq;
        if (alongRay < 0.0 || alongRay > 1.0) {
            return false;
        }
        double nearestX = start.field_72450_a + rayX * alongRay;
        double dx = driveable.field_70165_t - nearestX;
        double nearestY = start.field_72448_b + rayY * alongRay;
        double dy = driveable.field_70163_u - nearestY;
        double nearestZ = start.field_72449_c + rayZ * alongRay;
        double dz = driveable.field_70161_v - nearestZ;
        double radius = Math.max(4.0, (double)driveable.getDriveableType().bulletDetectionRadius + 2.0);
        return dx * dx + dy * dy + dz * dz <= radius * radius;
    }

    private Vec3 rayTraceFcsDriveable(EntityDriveable driveable, Vec3 start, Vec3 end) {
        Vector3f origin = new Vector3f((float)start.field_72450_a, (float)start.field_72448_b, (float)start.field_72449_c);
        Vector3f motion = new Vector3f((float)(end.field_72450_a - start.field_72450_a), (float)(end.field_72448_b - start.field_72448_b), (float)(end.field_72449_c - start.field_72449_c));
        ArrayList<BulletHit> hits = driveable.attackFromBulletClassic(origin, motion, false);
        float nearestTime = Float.POSITIVE_INFINITY;
        for (BulletHit hit : hits) {
            if (hit == null || !(hit.intersectTime >= 0.0f) || !(hit.intersectTime <= 1.0f) || !(hit.intersectTime < nearestTime)) continue;
            nearestTime = hit.intersectTime;
        }
        if (!Float.isInfinite(nearestTime)) {
            return start.func_72441_c((double)(motion.x * nearestTime), (double)(motion.y * nearestTime), (double)(motion.z * nearestTime));
        }
        float border = driveable.func_70111_Y();
        AxisAlignedBB fallbackBox = driveable.field_70121_D.func_72314_b((double)border, (double)border, (double)border);
        MovingObjectPosition intercept = fallbackBox.func_72327_a(start, end);
        return fallbackBox.func_72318_a(start) ? start : (intercept == null ? null : intercept.field_72307_f);
    }

    private void updateFcsLasedRange(EntityVehicle vehicle, EntitySeat seat, DriveableType type, int scaledResHeight) {
        if (!this.fcsHasLiveRange) {
            this.fcsHasLasedRange = false;
            return;
        }
        this.fcsLasedRange = this.fcsLiveRange;
        ShootPoint solutionShootPoint = this.getFcsShootPoint(vehicle, type.isFcsSecondaryWeapon());
        Vector3f muzzleOffset = solutionShootPoint == null ? null : (solutionShootPoint.rootPos instanceof PilotGun ? vehicle.getFiringPosition(solutionShootPoint) : vehicle.getFakeFiringPosition(solutionShootPoint));
        double muzzleX = muzzleOffset == null ? vehicle.field_70165_t : vehicle.field_70165_t + (double)muzzleOffset.x;
        double muzzleY = muzzleOffset == null ? vehicle.field_70163_u : vehicle.field_70163_u + (double)muzzleOffset.y;
        double muzzleZ = muzzleOffset == null ? vehicle.field_70161_v : vehicle.field_70161_v + (double)muzzleOffset.z;
        double ballisticX = this.fcsLiveTargetX - muzzleX;
        double ballisticY = this.fcsLiveTargetY - muzzleY;
        double ballisticZ = this.fcsLiveTargetZ - muzzleZ;
        this.fcsLasedHorizontalRange = MathHelper.func_76133_a((double)(ballisticX * ballisticX + ballisticZ * ballisticZ));
        this.fcsLasedVerticalRange = (float)ballisticY;
        boolean secondary = type.isFcsSecondaryWeapon();
        this.fcsLasedBulletSpeed = this.getFcsBulletSpeed(vehicle, seat, secondary);
        this.fcsLasedShellMultiplier = this.getFcsShellMultiplier(vehicle, secondary);
        this.fcsLasedFallSpeed = this.getFcsShellFallSpeed(vehicle, secondary);
        this.fcsLasedDrag = this.getFcsHorizontalDrag(vehicle, type, secondary);
        this.fcsLasedVerticalDrag = this.getFcsVerticalDrag(vehicle, type, secondary);
        this.fcsLasedSpread = this.getFcsBulletSpread(vehicle, seat, secondary);
        this.fcsLasedMarkerOffset = this.getFcsMarkerOffset(vehicle, type, this.fcsLasedHorizontalRange, this.fcsLasedVerticalRange, scaledResHeight, this.fcsLasedBulletSpeed, this.fcsLasedFallSpeed, this.fcsLasedDrag, this.fcsLasedVerticalDrag);
        if (type.isFcsBothWeapon()) {
            this.fcsCoaxBulletSpeed = this.getFcsBulletSpeed(vehicle, seat, true);
            this.fcsCoaxShellMultiplier = this.getFcsShellMultiplier(vehicle, true);
            this.fcsCoaxFallSpeed = this.getFcsShellFallSpeed(vehicle, true);
            this.fcsCoaxDrag = this.getFcsHorizontalDrag(vehicle, type, true);
            this.fcsCoaxVerticalDrag = this.getFcsVerticalDrag(vehicle, type, true);
            this.fcsCoaxSpread = this.getFcsBulletSpread(vehicle, seat, true);
            this.fcsCoaxMarkerOffset = this.getFcsMarkerOffset(vehicle, type, this.fcsLasedHorizontalRange, this.fcsLasedVerticalRange, scaledResHeight, this.fcsCoaxBulletSpeed, this.fcsCoaxFallSpeed, this.fcsCoaxDrag, this.fcsCoaxVerticalDrag);
        } else {
            this.fcsCoaxBulletSpeed = 0.0f;
            this.fcsCoaxMarkerOffset = 0.0f;
            this.fcsCoaxSpread = 0.0f;
        }
        this.fcsHasLasedRange = true;
        fcsRangeCleared = false;
    }

    private void clearFcsSolution(EntitySeat seat) {
        this.fcsHasLasedRange = false;
        this.fcsHasLiveRange = false;
        this.fcsLiveRange = 0.0f;
        this.fcsLiveHorizontalRange = 0.0f;
        this.fcsLiveVerticalRange = 0.0f;
        this.fcsLasedRange = 0.0f;
        this.fcsLasedHorizontalRange = 0.0f;
        this.fcsLasedVerticalRange = 0.0f;
        this.fcsLasedMarkerOffset = 0.0f;
        this.fcsLasedBulletSpeed = 0.0f;
        this.fcsLasedShellMultiplier = 1.0f;
        this.fcsLasedFallSpeed = 1.0f;
        this.fcsLasedDrag = 1.0f;
        this.fcsLasedVerticalDrag = 1.0f;
        this.fcsLasedSpread = 0.0f;
        this.fcsCoaxMarkerOffset = 0.0f;
        this.fcsCoaxBulletSpeed = 0.0f;
        this.fcsCoaxShellMultiplier = 1.0f;
        this.fcsCoaxFallSpeed = 1.0f;
        this.fcsCoaxDrag = 1.0f;
        this.fcsCoaxVerticalDrag = 1.0f;
        this.fcsCoaxSpread = 0.0f;
        this.fcsBarrelPitchOffset = 0.0f;
        this.fcsBarrelRawPitchOffset = 0.0f;
        this.fcsBarrelLinePitch = 0.0f;
        this.fcsBarrelSolutionPitch = 0.0f;
        this.fcsBarrelTargetPitch = 0.0f;
        this.fcsBarrelCurrentPitch = 0.0f;
        this.fcsBarrelPitchError = 0.0f;
        this.fcsBarrelAppliedStep = 0.0f;
        this.fcsBarrelCorrectionClamped = false;
        this.fcsBarrelTrajectoryReachable = false;
        this.fcsBarrelTrajectoryError = 0.0f;
        if (seat != null) {
            seat.clearFcsBarrelPitchOffset();
        }
    }

    private void updateFcsBarrelSolution(EntityVehicle vehicle, EntitySeat seat, DriveableType type) {
        if (seat == null) {
            return;
        }
        if (!type.hasAdjustingBarrelFCS() || !vehicle.aiming || !this.fcsHasLasedRange || this.fcsLasedBulletSpeed <= 0.01f || this.fcsLasedHorizontalRange <= 0.01f) {
            this.fcsBarrelPitchOffset = 0.0f;
            this.fcsBarrelRawPitchOffset = 0.0f;
            this.fcsBarrelPitchError = 0.0f;
            this.fcsBarrelAppliedStep = 0.0f;
            this.fcsBarrelCorrectionClamped = false;
            this.fcsBarrelTrajectoryReachable = false;
            this.fcsBarrelTrajectoryError = 0.0f;
            seat.clearFcsBarrelPitchOffset();
            return;
        }
        float linePitch = (float)Math.atan2(this.fcsLasedVerticalRange, this.fcsLasedHorizontalRange);
        float solutionPitch = this.solveFcsPitch(this.fcsLasedHorizontalRange, this.fcsLasedVerticalRange, this.fcsLasedBulletSpeed, this.fcsLasedFallSpeed, this.fcsLasedDrag, this.fcsLasedVerticalDrag);
        this.fcsBarrelTrajectoryReachable = this.fcsLastSolveReachable;
        this.fcsBarrelTrajectoryError = this.fcsLastSolveError;
        float maxCorrection = Math.max(0.0f, type.fcsBarrelMaxCorrection);
        this.fcsBarrelLinePitch = linePitch * 180.0f / 3.14159f;
        this.fcsBarrelSolutionPitch = solutionPitch * 180.0f / 3.14159f;
        this.fcsBarrelRawPitchOffset = -(solutionPitch - linePitch) * 180.0f / 3.14159f * type.fcsDropScale;
        this.fcsBarrelPitchOffset = MathHelper.func_76131_a((float)this.fcsBarrelRawPitchOffset, (float)(-maxCorrection), (float)maxCorrection);
        this.fcsBarrelCorrectionClamped = Math.abs(this.fcsBarrelRawPitchOffset - this.fcsBarrelPitchOffset) > 1.0E-4f;
        seat.setFcsBarrelPitchOffset(this.fcsBarrelPitchOffset);
        float pitchBefore = seat.looking.getPitch();
        this.fcsBarrelTargetPitch = seat.getFcsBarrelTargetPitch();
        boolean moved = seat.applyFcsBarrelAim();
        this.fcsBarrelCurrentPitch = seat.looking.getPitch();
        this.fcsBarrelAppliedStep = MathHelper.func_76142_g((float)(this.fcsBarrelCurrentPitch - pitchBefore));
        this.fcsBarrelPitchError = MathHelper.func_76142_g((float)(this.fcsBarrelTargetPitch - this.fcsBarrelCurrentPitch));
        if (moved) {
            FlansMod.getPacketHandler().sendToServer(new PacketSeatUpdates(seat));
        }
    }

    private float getFcsMarkerOffset(EntityVehicle vehicle, DriveableType type, float horizontalRange, float verticalRange, int scaledResHeight, float bulletSpeed, float fallSpeed, float horizontalDrag, float verticalDrag) {
        if (bulletSpeed <= 0.01f || horizontalRange <= 0.01f) {
            return 0.0f;
        }
        float linePitch = (float)Math.atan2(verticalRange, horizontalRange);
        float solutionPitch = this.solveFcsPitch(horizontalRange, verticalRange, bulletSpeed, fallSpeed, horizontalDrag, verticalDrag);
        float pitchDelta = (solutionPitch - linePitch) * type.fcsDropScale;
        float zoom = Math.max(1.0f, type.getGunsightZoom(vehicle.currentGunsight));
        float verticalFov = (float)Math.toRadians(70.0f / zoom);
        float focalLength = (float)scaledResHeight / (2.0f * (float)Math.tan(verticalFov / 2.0f));
        float pixels = (float)Math.tan(pitchDelta) * focalLength;
        return MathHelper.func_76131_a((float)pixels, (float)((float)(-scaledResHeight) * 0.45f), (float)((float)scaledResHeight * 0.45f));
    }

    private float getFcsSpreadPixels(EntityVehicle vehicle, DriveableType type, int scaledResHeight, float spread) {
        if (spread <= 0.0f) {
            return 0.0f;
        }
        float zoom = Math.max(1.0f, type.getGunsightZoom(vehicle.currentGunsight));
        float verticalFov = (float)Math.toRadians(70.0f / zoom);
        float focalLength = (float)scaledResHeight / (2.0f * (float)Math.tan(verticalFov / 2.0f));
        float spreadRadians = spread * 0.005f;
        return Math.min((float)scaledResHeight * 0.25f, (float)Math.tan(spreadRadians) * focalLength);
    }

    private float solveFcsPitch(float horizontalRange, float verticalRange, float bulletSpeed, float fallSpeed, float horizontalDrag, float verticalDrag) {
        float linePitch = (float)Math.atan2(verticalRange, horizontalRange);
        float minPitch = Math.max((float)Math.toRadians(-45.0), linePitch - (float)Math.toRadians(20.0));
        float maxPitch = (float)Math.toRadians(89.0);
        float previousPitch = minPitch;
        float previousY = this.simulateFcsProjectileY(horizontalRange, previousPitch, bulletSpeed, fallSpeed, horizontalDrag, verticalDrag);
        float bestError = Float.MAX_VALUE;
        float bracketLow = Float.NaN;
        float bracketHigh = Float.NaN;
        for (float test = minPitch + (float)Math.toRadians(0.5); test <= maxPitch; test += (float)Math.toRadians(0.5)) {
            float testY = this.simulateFcsProjectileY(horizontalRange, test, bulletSpeed, fallSpeed, horizontalDrag, verticalDrag);
            if (!Float.isNaN(testY)) {
                float error = Math.abs(testY - verticalRange);
                if (error < bestError) {
                    bestError = error;
                }
                if (!Float.isNaN(previousY) && (previousY - verticalRange) * (testY - verticalRange) <= 0.0f) {
                    bracketLow = previousPitch;
                    bracketHigh = test;
                    break;
                }
            }
            previousPitch = test;
            previousY = testY;
        }
        if (Float.isNaN(bracketHigh)) {
            this.fcsLastSolveReachable = false;
            this.fcsLastSolveError = bestError;
            return linePitch;
        }
        for (int i = 0; i < 24; ++i) {
            float mid = (bracketLow + bracketHigh) * 0.5f;
            float lowY = this.simulateFcsProjectileY(horizontalRange, bracketLow, bulletSpeed, fallSpeed, horizontalDrag, verticalDrag);
            float midY = this.simulateFcsProjectileY(horizontalRange, mid, bulletSpeed, fallSpeed, horizontalDrag, verticalDrag);
            if (Float.isNaN(midY) || (lowY - verticalRange) * (midY - verticalRange) > 0.0f) {
                bracketLow = mid;
                continue;
            }
            bracketHigh = mid;
        }
        float solvedPitch = (bracketLow + bracketHigh) * 0.5f;
        float solvedY = this.simulateFcsProjectileY(horizontalRange, solvedPitch, bulletSpeed, fallSpeed, horizontalDrag, verticalDrag);
        this.fcsLastSolveReachable = !Float.isNaN(solvedY);
        this.fcsLastSolveError = this.fcsLastSolveReachable ? Math.abs(solvedY - verticalRange) : Float.MAX_VALUE;
        return solvedPitch;
    }

    private float simulateFcsProjectileY(float horizontalRange, float pitch, float bulletSpeed, float fallSpeed, float horizontalDrag, float verticalDrag) {
        float x = 0.0f;
        float y = 0.0f;
        float motionX = (float)Math.cos(pitch) * bulletSpeed;
        float motionY = (float)Math.sin(pitch) * bulletSpeed;
        float lastX = x;
        float lastY = y;
        for (int tick = 0; tick < 600; ++tick) {
            lastX = x;
            lastY = y;
            motionY *= verticalDrag;
            x += (motionX *= horizontalDrag);
            y += (motionY -= 0.02f * fallSpeed);
            if (!(x >= horizontalRange)) continue;
            float step = x - lastX;
            if (step <= 0.001f) {
                return y;
            }
            float lerp = (horizontalRange - lastX) / step;
            return lastY + (y - lastY) * lerp;
        }
        return Float.NaN;
    }

    private float getFcsBulletSpeed(EntityVehicle vehicle, EntitySeat seat) {
        return this.getFcsBulletSpeed(vehicle, seat, vehicle.getDriveableType().isFcsSecondaryWeapon());
    }

    private float getFcsBulletSpeed(EntityVehicle vehicle, EntitySeat seat, boolean secondary) {
        DriveableType type = vehicle.getDriveableType();
        if (type.weaponType(secondary) == EnumWeaponType.MISSILE || this.hasIgnoredFcsAmmo(vehicle, secondary)) {
            return 0.0f;
        }
        float bulletSpeed = type.bulletSpeed;
        GunType gunType = this.getFcsGunType(vehicle, secondary);
        if (gunType != null) {
            bulletSpeed = gunType.bulletSpeed;
        } else if (vehicle.getDriveableData().parts.get((Object)EnumDriveablePart.airframe) != null && vehicle.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.airframe)).maxHealth > 5) {
            bulletSpeed *= 1.3f;
        }
        return bulletSpeed * this.getFcsShellMultiplier(vehicle, secondary);
    }

    private float getFcsShellMultiplier(EntityVehicle vehicle) {
        return this.getFcsShellMultiplier(vehicle, vehicle.getDriveableType().isFcsSecondaryWeapon());
    }

    private float getFcsShellMultiplier(EntityVehicle vehicle, boolean secondary) {
        BulletType bullet = this.getFcsLoadedBullet(vehicle, secondary);
        if (bullet != null) {
            return bullet.speedMultiplier;
        }
        return 1.0f;
    }

    private float getFcsShellFallSpeed(EntityVehicle vehicle) {
        return this.getFcsShellFallSpeed(vehicle, vehicle.getDriveableType().isFcsSecondaryWeapon());
    }

    private float getFcsShellFallSpeed(EntityVehicle vehicle, boolean secondary) {
        BulletType bullet = this.getFcsLoadedBullet(vehicle, secondary);
        if (bullet != null) {
            return bullet.fallSpeed * (bullet.jamiogravity ? 0.98f : 1.0f);
        }
        return 1.0f;
    }

    private float getFcsBulletSpread(EntityVehicle vehicle, EntitySeat seat) {
        return this.getFcsBulletSpread(vehicle, seat, vehicle.getDriveableType().isFcsSecondaryWeapon());
    }

    private float getFcsBulletSpread(EntityVehicle vehicle, EntitySeat seat, boolean secondary) {
        BulletType bullet = this.getFcsLoadedBullet(vehicle, secondary);
        if (bullet != null && bullet.bulletSpread > 0.0f) {
            return bullet.bulletSpread;
        }
        GunType gunType = this.getFcsGunType(vehicle, secondary);
        if (gunType != null) {
            return gunType.bulletSpread;
        }
        return vehicle.getDriveableType().bulletSpread;
    }

    private float getFcsHorizontalDrag(EntityVehicle vehicle, DriveableType type) {
        return this.getFcsHorizontalDrag(vehicle, type, type.isFcsSecondaryWeapon());
    }

    private float getFcsHorizontalDrag(EntityVehicle vehicle, DriveableType type, boolean secondary) {
        if (type.fcsHorizontalDrag >= 0.0f) {
            return type.fcsHorizontalDrag;
        }
        return this.getFcsShellDrag(vehicle, secondary);
    }

    private float getFcsVerticalDrag(EntityVehicle vehicle, DriveableType type) {
        return this.getFcsVerticalDrag(vehicle, type, type.isFcsSecondaryWeapon());
    }

    private float getFcsVerticalDrag(EntityVehicle vehicle, DriveableType type, boolean secondary) {
        float drag = type.fcsVerticalDrag >= 0.0f ? type.fcsVerticalDrag : this.getFcsShellDrag(vehicle, secondary);
        BulletType bullet = this.getFcsLoadedBullet(vehicle, secondary);
        return bullet != null && bullet.jamiogravity ? drag * 0.98f : drag;
    }

    private float getFcsShellDrag(EntityVehicle vehicle) {
        return this.getFcsShellDrag(vehicle, vehicle.getDriveableType().isFcsSecondaryWeapon());
    }

    private float getFcsShellDrag(EntityVehicle vehicle, boolean secondary) {
        BulletType bullet = this.getFcsLoadedBullet(vehicle, secondary);
        if (bullet != null) {
            return bullet.dragInAir;
        }
        return 1.0f;
    }

    private BulletType getFcsLoadedBullet(EntityVehicle vehicle) {
        return this.getFcsLoadedBullet(vehicle, vehicle.getDriveableType().isFcsSecondaryWeapon());
    }

    private BulletType getFcsLoadedBullet(EntityVehicle vehicle, boolean secondary) {
        DriveableType type = vehicle.getDriveableType();
        EnumWeaponType weaponType = type.weaponType(secondary);
        if (weaponType == EnumWeaponType.MISSILE) {
            return null;
        }
        DriveableData data = vehicle.getDriveableData();
        BulletType pilotGunBullet = this.getFcsPilotGunBullet(vehicle, secondary);
        if (pilotGunBullet != null) {
            return pilotGunBullet;
        }
        int start = data.getMissileInventoryStart();
        int count = type.numMissileSlots;
        if (weaponType == EnumWeaponType.BOMB) {
            start = data.getBombInventoryStart();
            count = type.numBombSlots;
        }
        BulletType selectedBullet = null;
        for (int i = start; i < start + count; ++i) {
            BulletType bullet;
            ItemStack stack = data.func_70301_a(i);
            if (stack == null || !(stack.func_77973_b() instanceof ItemBullet) || !type.isValidAmmo(bullet = ((ItemBullet)stack.func_77973_b()).type, weaponType)) continue;
            selectedBullet = bullet;
        }
        return this.shouldIgnoreFcsBullet(selectedBullet, weaponType) ? null : selectedBullet;
    }

    private boolean hasIgnoredFcsAmmo(EntityVehicle vehicle, boolean secondary) {
        DriveableType type = vehicle.getDriveableType();
        EnumWeaponType weaponType = type.weaponType(secondary);
        if (weaponType == EnumWeaponType.MISSILE) {
            return true;
        }
        BulletType pilotGunBullet = this.getFcsPilotGunBulletRaw(vehicle, secondary);
        if (pilotGunBullet != null) {
            return this.shouldIgnoreFcsBullet(pilotGunBullet, weaponType);
        }
        DriveableData data = vehicle.getDriveableData();
        int start = data.getMissileInventoryStart();
        int count = type.numMissileSlots;
        if (weaponType == EnumWeaponType.BOMB) {
            start = data.getBombInventoryStart();
            count = type.numBombSlots;
        }
        BulletType selectedBullet = null;
        for (int i = start; i < start + count; ++i) {
            BulletType bullet;
            ItemStack stack = data.func_70301_a(i);
            if (stack == null || !(stack.func_77973_b() instanceof ItemBullet) || !type.isValidAmmo(bullet = ((ItemBullet)stack.func_77973_b()).type, weaponType)) continue;
            selectedBullet = bullet;
        }
        return selectedBullet != null && this.shouldIgnoreFcsBullet(selectedBullet, weaponType);
    }

    private boolean shouldIgnoreFcsBullet(BulletType bullet, EnumWeaponType weaponType) {
        return bullet == null || weaponType == EnumWeaponType.MISSILE || bullet.manualGuidance;
    }

    private BulletType getFcsPilotGunBullet(EntityVehicle vehicle, boolean secondary) {
        BulletType bullet = this.getFcsPilotGunBulletRaw(vehicle, secondary);
        if (bullet == null || this.shouldIgnoreFcsBullet(bullet, vehicle.getDriveableType().weaponType(secondary))) {
            return null;
        }
        return bullet;
    }

    private BulletType getFcsPilotGunBulletRaw(EntityVehicle vehicle, boolean secondary) {
        DriveableType type = vehicle.getDriveableType();
        ShootPoint shootPoint = this.getFcsShootPoint(vehicle, secondary);
        if (shootPoint == null || !(shootPoint.rootPos instanceof PilotGun)) {
            return null;
        }
        int currentGun = vehicle.getCurrentGun(secondary);
        int slot = type.numPassengerGunners + currentGun;
        DriveableData data = vehicle.getDriveableData();
        if (slot < 0 || slot >= data.ammo.length) {
            return null;
        }
        ItemStack stack = data.ammo[slot];
        if (stack != null && stack.func_77973_b() instanceof ItemBullet) {
            BulletType bullet = ((ItemBullet)stack.func_77973_b()).type;
            GunType gunType = ((PilotGun)shootPoint.rootPos).type;
            if (gunType != null && gunType.isAmmo(bullet)) {
                return bullet;
            }
        }
        return null;
    }

    private GunType getFcsGunType(EntityVehicle vehicle) {
        return this.getFcsGunType(vehicle, vehicle.getDriveableType().isFcsSecondaryWeapon());
    }

    private GunType getFcsGunType(EntityVehicle vehicle, boolean secondary) {
        ShootPoint shootPoint = this.getFcsShootPoint(vehicle, secondary);
        if (shootPoint != null && shootPoint.rootPos instanceof PilotGun) {
            return ((PilotGun)shootPoint.rootPos).type;
        }
        return null;
    }

    private ShootPoint getFcsShootPoint(EntityVehicle vehicle, boolean secondary) {
        DriveableType type = vehicle.getDriveableType();
        ArrayList<ShootPoint> shootPoints = type.shootPoints(secondary);
        if (shootPoints == null || shootPoints.isEmpty()) {
            return null;
        }
        int currentGun = vehicle.getCurrentGun(secondary);
        if (currentGun < 0 || currentGun >= shootPoints.size()) {
            currentGun = 0;
        }
        return shootPoints.get(currentGun);
    }

    private void drawCenteredFcsText(Minecraft mc, String text, int x, int y, int color, float scale) {
        float clampedScale = Math.max(0.1f, scale);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)x, (float)y, (float)0.0f);
        GL11.glScalef((float)clampedScale, (float)clampedScale, (float)clampedScale);
        this.drawFcsString(mc, text, -this.getFcsStringWidth(mc, text) / 2, 0, color);
        GL11.glPopMatrix();
    }

    private void drawFcsLabel(Minecraft mc, DriveableType type, int sight, int scaledResWidth, int scaledResHeight) {
        if (type.fcsLabel == null || type.fcsLabel.equals("")) {
            return;
        }
        float hudScale = this.getFcsHudScale(scaledResWidth, scaledResHeight);
        this.drawCenteredFcsText(mc, type.fcsLabel, scaledResWidth / 2 + this.scaleFcsOffset(type.getFcsLabelX(sight), hudScale), scaledResHeight / 2 + this.scaleFcsOffset(type.getFcsLabelY(sight), hudScale), type.getFcsColor(sight), type.getFcsLabelScale(sight) * hudScale);
    }

    private void drawFcsDebug(Minecraft mc, EntityVehicle vehicle, DriveableType type, int sight, float range, float markerOffset, float bulletSpeed, float shellMultiplier, float fallSpeed) {
        ScaledResolution scaledResolution = new ScaledResolution(mc, mc.field_71443_c, mc.field_71440_d);
        float hudScale = this.getFcsHudScale(scaledResolution.func_78326_a(), scaledResolution.func_78328_b());
        int x = this.scaleFcsOffset(type.getFcsDebugX(sight), hudScale);
        int y = this.scaleFcsOffset(type.getFcsDebugY(sight), hudScale);
        int color = type.getFcsColor(sight);
        float scale = Math.max(0.1f, type.getFcsDebugScale(sight) * hudScale);
        this.drawFcsDebugLine(mc, "FCS DEBUG", x, y, 0, color, scale);
        this.drawFcsDebugLine(mc, "Sight: " + (sight + 1), x, y, 1, color, scale);
        this.drawFcsDebugLine(mc, String.format("Range: %.1f", Float.valueOf(range)), x, y, 2, color, scale);
        this.drawFcsDebugLine(mc, String.format("BulletSpeed: %.2f", Float.valueOf(bulletSpeed)), x, y, 3, color, scale);
        this.drawFcsDebugLine(mc, String.format("Zoom: %.2f", Float.valueOf(type.getGunsightZoom(vehicle.currentGunsight))), x, y, 4, color, scale);
        this.drawFcsDebugLine(mc, String.format("DropScale: %.2f", Float.valueOf(type.fcsDropScale)), x, y, 5, color, scale);
        this.drawFcsDebugLine(mc, String.format("MarkerY: %.1f", Float.valueOf(markerOffset)), x, y, 6, color, scale);
        this.drawFcsDebugLine(mc, String.format("ShellMult: %.2f", Float.valueOf(shellMultiplier)), x, y, 7, color, scale);
        this.drawFcsDebugLine(mc, String.format("FallSpeed: %.2f", Float.valueOf(fallSpeed)), x, y, 8, color, scale);
        this.drawFcsDebugLine(mc, String.format("H/V Drag: %.3f %.3f", Float.valueOf(this.fcsLasedDrag), Float.valueOf(this.fcsLasedVerticalDrag)), x, y, 9, color, scale);
        this.drawFcsDebugLine(mc, "Solution: " + (this.fcsHasLasedRange ? "LOCKED" : "----"), x, y, 10, color, scale);
        this.drawFcsDebugLine(mc, String.format("BarrelOffset: %.2f", Float.valueOf(this.fcsBarrelPitchOffset)), x, y, 11, color, scale);
        this.drawFcsDebugLine(mc, String.format("Spread: %.2f", Float.valueOf(this.fcsLasedSpread)), x, y, 12, color, scale);
        this.drawFcsDebugLine(mc, String.format("Horiz/Vert: %.1f %.1f", Float.valueOf(this.fcsLasedHorizontalRange), Float.valueOf(this.fcsLasedVerticalRange)), x, y, 13, color, scale);
        this.drawFcsDebugLine(mc, "FCSRangePosSight " + (sight + 1) + " " + type.getFcsRangeX(sight) + " " + type.getFcsRangeY(sight), x, y, 14, color, scale);
        this.drawFcsDebugLine(mc, "FCSMarkerOffsetSight " + (sight + 1) + " " + type.getFcsMarkerX(sight) + " " + type.getFcsMarkerY(sight), x, y, 15, color, scale);
        this.drawFcsDebugLine(mc, "FCSLabelPosSight " + (sight + 1) + " " + type.getFcsLabelX(sight) + " " + type.getFcsLabelY(sight), x, y, 16, color, scale);
        this.drawFcsDebugLine(mc, String.format("Scales R/L/D/M %.2f %.2f %.2f %.2f", Float.valueOf(type.getFcsRangeScale(sight)), Float.valueOf(type.getFcsLabelScale(sight)), Float.valueOf(type.getFcsDebugScale(sight)), Float.valueOf(type.getFcsMarkerScale(sight))), x, y, 17, color, scale);
        this.drawFcsDebugLine(mc, "LabelScreen: " + this.getFcsLabelScreenX(mc, type, sight) + " " + this.getFcsLabelScreenY(mc, type, sight), x, y, 18, color, scale);
        this.drawFcsDebugLine(mc, "LabelWidth: " + this.getFcsLabelWidth(mc, type, sight), x, y, 19, color, scale);
        BulletType loadedBullet = this.getFcsLoadedBullet(vehicle, type.isFcsSecondaryWeapon());
        this.drawFcsDebugLine(mc, "Ammo: " + (loadedBullet == null ? "NONE" : loadedBullet.shortName), x, y, 20, color, scale);
        this.drawFcsDebugLine(mc, String.format("LOS/SolvePitch: %.3f %.3f", Float.valueOf(this.fcsBarrelLinePitch), Float.valueOf(this.fcsBarrelSolutionPitch)), x, y, 21, color, scale);
        this.drawFcsDebugLine(mc, String.format("Correction raw/use: %.3f %.3f%s", Float.valueOf(this.fcsBarrelRawPitchOffset), Float.valueOf(this.fcsBarrelPitchOffset), this.fcsBarrelCorrectionClamped ? " CLAMP" : ""), x, y, 22, color, scale);
        this.drawFcsDebugLine(mc, String.format("Barrel target/now: %.3f %.3f", Float.valueOf(this.fcsBarrelTargetPitch), Float.valueOf(this.fcsBarrelCurrentPitch)), x, y, 23, color, scale);
        this.drawFcsDebugLine(mc, String.format("Barrel error/step: %.4f %.4f", Float.valueOf(this.fcsBarrelPitchError), Float.valueOf(this.fcsBarrelAppliedStep)), x, y, 24, color, scale);
        this.drawFcsDebugLine(mc, String.format("Live/Lased delta: %.3f", Float.valueOf(this.fcsLiveRange - this.fcsLasedRange)), x, y, 25, color, scale);
        this.drawFcsDebugLine(mc, "Low trajectory: " + (this.fcsBarrelTrajectoryReachable ? "REACHABLE" : "OUT OF RANGE"), x, y, 26, color, scale);
        this.drawFcsDebugLine(mc, String.format("Trajectory Y error: %.3f", Float.valueOf(this.fcsBarrelTrajectoryError)), x, y, 27, color, scale);
        if (type.isFcsBothWeapon()) {
            this.drawFcsDebugLine(mc, String.format("CoaxSpeed: %.2f", Float.valueOf(this.fcsCoaxBulletSpeed)), x, y, 28, color, scale);
            this.drawFcsDebugLine(mc, String.format("CoaxMarkerY: %.1f", Float.valueOf(this.fcsCoaxMarkerOffset)), x, y, 29, color, scale);
            this.drawFcsDebugLine(mc, String.format("CoaxFall/Drag: %.2f %.3f", Float.valueOf(this.fcsCoaxFallSpeed), Float.valueOf(this.fcsCoaxDrag)), x, y, 30, color, scale);
        }
        this.drawFcsDebugLine(mc, "FCSStabilizerPosSight " + (sight + 1) + " " + type.getFcsStabilizerX(sight) + " " + type.getFcsStabilizerY(sight), x, y, 31, color, scale);
        this.drawFcsDebugLine(mc, String.format("FCSStabilizerScaleSight %d %.2f", sight + 1, Float.valueOf(type.getFcsStabilizerScale(sight))), x, y, 32, color, scale);
    }

    private void drawFcsDebugLine(Minecraft mc, String text, int x, int y, int line, int color, float scale) {
        GL11.glPushMatrix();
        GL11.glTranslatef((float)x, (float)((float)y + (float)line * 10.0f * scale), (float)0.0f);
        GL11.glScalef((float)scale, (float)scale, (float)scale);
        this.drawFcsString(mc, text, 0, 0, color);
        GL11.glPopMatrix();
    }

    private int getFcsLabelScreenX(Minecraft mc, DriveableType type, int sight) {
        if (type.fcsLabel == null || type.fcsLabel.equals("")) {
            return -1;
        }
        ScaledResolution scaledResolution = new ScaledResolution(mc, mc.field_71443_c, mc.field_71440_d);
        float hudScale = this.getFcsHudScale(scaledResolution.func_78326_a(), scaledResolution.func_78328_b());
        return scaledResolution.func_78326_a() / 2 + this.scaleFcsOffset(type.getFcsLabelX(sight), hudScale) - this.getFcsLabelWidth(mc, type, sight) / 2;
    }

    private int getFcsLabelScreenY(Minecraft mc, DriveableType type, int sight) {
        if (type.fcsLabel == null || type.fcsLabel.equals("")) {
            return -1;
        }
        ScaledResolution scaledResolution = new ScaledResolution(mc, mc.field_71443_c, mc.field_71440_d);
        float hudScale = this.getFcsHudScale(scaledResolution.func_78326_a(), scaledResolution.func_78328_b());
        return scaledResolution.func_78328_b() / 2 + this.scaleFcsOffset(type.getFcsLabelY(sight), hudScale);
    }

    private int getFcsLabelWidth(Minecraft mc, DriveableType type, int sight) {
        if (type.fcsLabel == null || type.fcsLabel.equals("")) {
            return 0;
        }
        ScaledResolution scaledResolution = new ScaledResolution(mc, mc.field_71443_c, mc.field_71440_d);
        float hudScale = this.getFcsHudScale(scaledResolution.func_78326_a(), scaledResolution.func_78328_b());
        return Math.round((float)this.getFcsStringWidth(mc, type.fcsLabel) * Math.max(0.1f, type.getFcsLabelScale(sight) * hudScale));
    }

    private float getFcsHudScale(int scaledWidth, int scaledHeight) {
        return Math.max(0.1f, Math.min((float)scaledWidth / 960.0f, (float)scaledHeight / 540.0f));
    }

    private int scaleFcsOffset(int offset, float hudScale) {
        return Math.round((float)offset * hudScale);
    }

    private void drawFcsString(Minecraft mc, String text, int x, int y, int color) {
        mc.field_71466_p.func_78276_b(text, x, y, color);
    }

    private int getFcsStringWidth(Minecraft mc, String text) {
        return mc.field_71466_p.func_78256_a(text);
    }

    private void updateFcsEditTool(DriveableType type, int sight) {
        if (!type.fcsEditMode) {
            return;
        }
        if (this.fcsEditCooldown > 0) {
            --this.fcsEditCooldown;
            return;
        }
        if (Keyboard.isKeyDown((int)25)) {
            this.exportTankFcsSettings(type);
            this.fcsEditCooldown = 12;
            return;
        }
        if (Keyboard.isKeyDown((int)2)) {
            this.fcsEditTarget = 0;
            this.fcsEditCooldown = 8;
            return;
        }
        if (Keyboard.isKeyDown((int)3)) {
            this.fcsEditTarget = 1;
            this.fcsEditCooldown = 8;
            return;
        }
        if (Keyboard.isKeyDown((int)4)) {
            this.fcsEditTarget = 2;
            this.fcsEditCooldown = 8;
            return;
        }
        if (Keyboard.isKeyDown((int)5)) {
            this.fcsEditTarget = 3;
            this.fcsEditCooldown = 8;
            return;
        }
        if (Keyboard.isKeyDown((int)6)) {
            this.fcsEditTarget = 4;
            this.fcsEditCooldown = 8;
            return;
        }
        if (Keyboard.isKeyDown((int)46)) {
            if (this.fcsEditTarget != 4) {
                type.setFcsColor(sight, this.getNextFcsEditColor(type.getFcsColor(sight)));
            }
            this.fcsEditCooldown = 8;
            return;
        }
        int step = Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54) ? 10 : 1;
        int dx = 0;
        int dy = 0;
        if (Keyboard.isKeyDown((int)203)) {
            dx -= step;
        }
        if (Keyboard.isKeyDown((int)205)) {
            dx += step;
        }
        if (Keyboard.isKeyDown((int)200)) {
            dy -= step;
        }
        if (Keyboard.isKeyDown((int)208)) {
            dy += step;
        }
        if (dx != 0 || dy != 0) {
            this.adjustFcsEditPosition(type, sight, dx, dy);
            this.fcsEditCooldown = 3;
            return;
        }
        float scaleDelta = 0.0f;
        if (Keyboard.isKeyDown((int)13) || Keyboard.isKeyDown((int)78)) {
            scaleDelta += 0.05f;
        }
        if (Keyboard.isKeyDown((int)12) || Keyboard.isKeyDown((int)74)) {
            scaleDelta -= 0.05f;
        }
        if (scaleDelta != 0.0f) {
            this.adjustFcsEditScale(type, sight, scaleDelta);
            this.fcsEditCooldown = 4;
        }
    }

    private void adjustFcsEditPosition(DriveableType type, int sight, int dx, int dy) {
        if (this.fcsEditTarget == 0) {
            type.setFcsRangePos(sight, type.getFcsRangeX(sight) + dx, type.getFcsRangeY(sight) + dy);
        } else if (this.fcsEditTarget == 1) {
            type.setFcsLabelPos(sight, type.getFcsLabelX(sight) + dx, type.getFcsLabelY(sight) + dy);
        } else if (this.fcsEditTarget == 2) {
            type.setFcsMarkerPos(sight, type.getFcsMarkerX(sight) + dx, type.getFcsMarkerY(sight) + dy);
        } else if (this.fcsEditTarget == 3) {
            type.setFcsDebugPos(sight, type.getFcsDebugX(sight) + dx, type.getFcsDebugY(sight) + dy);
        } else {
            type.setFcsStabilizerPos(sight, type.getFcsStabilizerX(sight) + dx, type.getFcsStabilizerY(sight) + dy);
        }
    }

    private void adjustFcsEditScale(DriveableType type, int sight, float delta) {
        if (this.fcsEditTarget == 0) {
            type.setFcsRangeScale(sight, this.clampFcsScale(type.getFcsRangeScale(sight) + delta));
        } else if (this.fcsEditTarget == 1) {
            type.setFcsLabelScale(sight, this.clampFcsScale(type.getFcsLabelScale(sight) + delta));
        } else if (this.fcsEditTarget == 2) {
            type.setFcsMarkerScale(sight, this.clampFcsScale(type.getFcsMarkerScale(sight) + delta));
        } else if (this.fcsEditTarget == 3) {
            type.setFcsDebugScale(sight, this.clampFcsScale(type.getFcsDebugScale(sight) + delta));
        } else {
            type.setFcsStabilizerScale(sight, this.clampFcsScale(type.getFcsStabilizerScale(sight) + delta));
        }
    }

    private float clampFcsScale(float scale) {
        return MathHelper.func_76131_a((float)scale, (float)0.1f, (float)5.0f);
    }

    private int getNextFcsEditColor(int color) {
        int[] colors = new int[]{65280, 0xFF0000, 0xFFFFFF, 0xFFAA00, 65535, 0xFF00FF, 0};
        for (int i = 0; i < colors.length; ++i) {
            if ((color & 0xFFFFFF) != colors[i]) continue;
            return colors[(i + 1) % colors.length];
        }
        return colors[0];
    }

    private void drawFcsEditTool(Minecraft mc, DriveableType type, int sight, int scaledResWidth, int scaledResHeight) {
        int color = type.getFcsColor(sight);
        int centerX = scaledResWidth / 2;
        int centerY = scaledResHeight / 2;
        float hudScale = this.getFcsHudScale(scaledResWidth, scaledResHeight);
        this.drawFcsEditCross(centerX + this.scaleFcsOffset(type.getFcsRangeX(sight), hudScale), centerY + this.scaleFcsOffset(type.getFcsRangeY(sight), hudScale), this.fcsEditTarget == 0, color);
        this.drawFcsEditCross(centerX + this.scaleFcsOffset(type.getFcsLabelX(sight), hudScale), centerY + this.scaleFcsOffset(type.getFcsLabelY(sight), hudScale), this.fcsEditTarget == 1, color);
        this.drawFcsEditCross(centerX + this.scaleFcsOffset(type.getFcsMarkerX(sight), hudScale), centerY + this.scaleFcsOffset(type.getFcsMarkerY(sight), hudScale), this.fcsEditTarget == 2, color);
        this.drawFcsEditCross(centerX + this.scaleFcsOffset(type.getFcsStabilizerX(sight), hudScale), centerY + this.scaleFcsOffset(type.getFcsStabilizerY(sight), hudScale), this.fcsEditTarget == 4, 0x55FF55);
        int x = 8;
        int y = 8;
        float scale = 0.75f;
        this.drawFcsDebugLine(mc, "FCS EDIT MODE", x, y, 0, color, scale);
        this.drawFcsDebugLine(mc, "1 Range  2 Label  3 Marker  4 Debug  5 STA", x, y, 1, color, scale);
        this.drawFcsDebugLine(mc, "Arrows move | Shift=10px | +/- scale | C color | P export", x, y, 2, color, scale);
        this.drawFcsDebugLine(mc, "Sight: " + (sight + 1) + "  Selected: " + this.getFcsEditTargetName(), x, y, 3, color, scale);
        this.drawFcsDebugLine(mc, this.getFcsEditConfigLine(type, sight), x, y, 4, color, scale);
        this.drawFcsDebugLine(mc, this.getFcsEditScaleLine(type, sight), x, y, 5, color, scale);
        this.drawFcsDebugLine(mc, this.getFcsEditColorLine(type, sight), x, y, 6, color, scale);
    }

    private void drawFcsEditCross(int x, int y, boolean selected, int color) {
        GL11.glPushAttrib((int)8193);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        float alpha = selected ? 1.0f : 0.35f;
        GL11.glColor4f((float)((float)(color >> 16 & 0xFF) / 255.0f), (float)((float)(color >> 8 & 0xFF) / 255.0f), (float)((float)(color & 0xFF) / 255.0f), (float)alpha);
        this.drawFcsLine(x - 12, y, x + 12, y, selected ? 2.0f : 1.0f);
        this.drawFcsLine(x, y - 12, x, y + 12, selected ? 2.0f : 1.0f);
        GL11.glPopAttrib();
    }

    private String getFcsEditTargetName() {
        if (this.fcsEditTarget == 0) {
            return "Range";
        }
        if (this.fcsEditTarget == 1) {
            return "Label";
        }
        if (this.fcsEditTarget == 2) {
            return "Marker";
        }
        if (this.fcsEditTarget == 3) {
            return "Debug";
        }
        return "STA";
    }

    private String getFcsEditConfigLine(DriveableType type, int sight) {
        if (this.fcsEditTarget == 0) {
            return "FCSRangePosSight " + (sight + 1) + " " + type.getFcsRangeX(sight) + " " + type.getFcsRangeY(sight);
        }
        if (this.fcsEditTarget == 1) {
            return "FCSLabelPosSight " + (sight + 1) + " " + type.getFcsLabelX(sight) + " " + type.getFcsLabelY(sight);
        }
        if (this.fcsEditTarget == 2) {
            return "FCSMarkerOffsetSight " + (sight + 1) + " " + type.getFcsMarkerX(sight) + " " + type.getFcsMarkerY(sight);
        }
        if (this.fcsEditTarget == 3) {
            return "FCSDebugPosSight " + (sight + 1) + " " + type.getFcsDebugX(sight) + " " + type.getFcsDebugY(sight);
        }
        return "FCSStabilizerPosSight " + (sight + 1) + " " + type.getFcsStabilizerX(sight) + " " + type.getFcsStabilizerY(sight);
    }

    private String getFcsEditScaleLine(DriveableType type, int sight) {
        if (this.fcsEditTarget == 0) {
            return String.format("FCSRangeScaleSight %d %.2f", sight + 1, Float.valueOf(type.getFcsRangeScale(sight)));
        }
        if (this.fcsEditTarget == 1) {
            return String.format("FCSLabelScaleSight %d %.2f", sight + 1, Float.valueOf(type.getFcsLabelScale(sight)));
        }
        if (this.fcsEditTarget == 2) {
            return String.format("FCSMarkerScaleSight %d %.2f", sight + 1, Float.valueOf(type.getFcsMarkerScale(sight)));
        }
        if (this.fcsEditTarget == 3) {
            return String.format("FCSDebugScaleSight %d %.2f", sight + 1, Float.valueOf(type.getFcsDebugScale(sight)));
        }
        return String.format("FCSStabilizerScaleSight %d %.2f", sight + 1, Float.valueOf(type.getFcsStabilizerScale(sight)));
    }

    private String getFcsEditColorLine(DriveableType type, int sight) {
        if (this.fcsEditTarget == 4) {
            return "STA color: green=on red=off";
        }
        return String.format("FCSColorSight %d 0x%06X", sight + 1, type.getFcsColor(sight) & 0xFFFFFF);
    }

    private void updateOpticsHudEditTool(DriveableType type, Seat config, int seatId, int sight) {
        if (!config.opticsHudEdit) {
            return;
        }
        if (this.opticsHudEditCooldown > 0) {
            --this.opticsHudEditCooldown;
            return;
        }
        if (Keyboard.isKeyDown((int)25)) {
            this.exportOpticsHudSettings(type, config);
            this.opticsHudEditCooldown = 12;
            return;
        }
        for (int key = 2; key <= 7; ++key) {
            if (!Keyboard.isKeyDown((int)key)) continue;
            this.opticsHudEditTarget = key - 2;
            this.opticsHudEditCooldown = 8;
            return;
        }
        if (Keyboard.isKeyDown((int)46)) {
            config.opticsHudColorBySight.put(sight, this.getNextFcsEditColor(config.getOpticsHudColor(sight)));
            this.opticsHudEditCooldown = 8;
            return;
        }
        int step = Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54) ? 10 : 1;
        int dx = (Keyboard.isKeyDown((int)205) ? step : 0) - (Keyboard.isKeyDown((int)203) ? step : 0);
        int dy = (Keyboard.isKeyDown((int)208) ? step : 0) - (Keyboard.isKeyDown((int)200) ? step : 0);
        if ((dx != 0 || dy != 0) && this.opticsHudEditTarget < 5) {
            config.setOpticsHudPos(this.opticsHudEditTarget, sight, config.getOpticsHudX(this.opticsHudEditTarget, sight) + dx, config.getOpticsHudY(this.opticsHudEditTarget, sight) + dy);
            this.opticsHudEditCooldown = 3;
            return;
        }
        float scaleDelta = 0.0f;
        if (Keyboard.isKeyDown((int)13) || Keyboard.isKeyDown((int)78)) {
            scaleDelta += 0.05f;
        }
        if (Keyboard.isKeyDown((int)12) || Keyboard.isKeyDown((int)74)) {
            scaleDelta -= 0.05f;
        }
        if (scaleDelta != 0.0f) {
            if (this.opticsHudEditTarget == 5) {
                config.setOpticsHudUniformScale(sight, this.clampFcsScale(config.getOpticsHudUniformScale(sight) + scaleDelta));
            } else {
                config.setOpticsHudScale(this.opticsHudEditTarget, sight, this.clampFcsScale(config.getOpticsHudScale(this.opticsHudEditTarget, sight) + scaleDelta));
            }
            this.opticsHudEditCooldown = 4;
        }
    }

    private void drawOpticsHudEditTool(Minecraft mc, Seat config, int seatId, int sight, int width, int height) {
        int color = config.getOpticsHudColor(sight);
        int centerX = width / 2;
        int centerY = height / 2;
        float uniformScale = config.getOpticsHudUniformScale(sight);
        for (int element = 0; element < 5; ++element) {
            if (element == 4 && !config.opticsHudElevationIndicator) continue;
            this.drawFcsEditCross(centerX + Math.round((float)config.getOpticsHudX(element, sight) * uniformScale), centerY + Math.round((float)config.getOpticsHudY(element, sight) * uniformScale), this.opticsHudEditTarget == element, color);
        }
        this.drawFcsDebugLine(mc, "HELI OPTICS HUD EDIT", 8, 8, 0, color, 0.75f);
        this.drawFcsDebugLine(mc, "1 Range  2 Speed  3 Traverse  4 Compass  5 Elevation  6 Whole HUD", 8, 8, 1, color, 0.75f);
        this.drawFcsDebugLine(mc, "Arrows move | Shift=10px | +/- scale | C color | P export", 8, 8, 2, color, 0.75f);
        this.drawFcsDebugLine(mc, "Seat: " + seatId + "  Sight: " + (sight + 1) + "  Selected: " + this.getOpticsHudElementName(this.opticsHudEditTarget), 8, 8, 3, color, 0.75f);
        this.drawFcsDebugLine(mc, this.getOpticsHudPositionLine(config, seatId, sight), 8, 8, 4, color, 0.75f);
        this.drawFcsDebugLine(mc, this.getOpticsHudScaleLine(config, seatId, sight), 8, 8, 5, color, 0.75f);
        this.drawFcsDebugLine(mc, String.format("SeatOpticsHUDColorSight %d %d 0x%06X", seatId, sight + 1, color & 0xFFFFFF), 8, 8, 6, color, 0.75f);
    }

    private String getOpticsHudElementName(int element) {
        if (element == 0) {
            return "Range";
        }
        if (element == 1) {
            return "Speed";
        }
        if (element == 2) {
            return "Traverse";
        }
        if (element == 4) {
            return "Elevation";
        }
        if (element == 5) {
            return "Whole HUD";
        }
        return "Compass";
    }

    private String getOpticsHudElementPrefix(int element) {
        if (element == 5) {
            return "SeatOpticsHUD";
        }
        return "SeatOptics" + this.getOpticsHudElementName(element);
    }

    private String getOpticsHudPositionLine(Seat config, int seatId, int sight) {
        if (this.opticsHudEditTarget == 5) {
            return String.format("SeatOpticsHUDScaleSight %d %d %.2f", seatId, sight + 1, Float.valueOf(config.getOpticsHudUniformScale(sight)));
        }
        return this.getOpticsHudElementPrefix(this.opticsHudEditTarget) + "PosSight " + seatId + " " + (sight + 1) + " " + config.getOpticsHudX(this.opticsHudEditTarget, sight) + " " + config.getOpticsHudY(this.opticsHudEditTarget, sight);
    }

    private String getOpticsHudScaleLine(Seat config, int seatId, int sight) {
        if (this.opticsHudEditTarget == 5) {
            return "Uniform scale changes all positions, PNGs and element scales together";
        }
        return String.format("%sScaleSight %d %d %.2f", this.getOpticsHudElementPrefix(this.opticsHudEditTarget), seatId, sight + 1, Float.valueOf(config.getOpticsHudScale(this.opticsHudEditTarget, sight)));
    }

    private void exportTankFcsSettings(DriveableType type) {
        StringBuilder text = new StringBuilder();
        text.append("// FCS editor export for ").append(type.shortName).append('\n');
        int sightCount = Math.max(1, type.getGunsightCount());
        for (int sight = 0; sight < sightCount; ++sight) {
            int configSight = sight + 1;
            text.append('\n').append("// Sight ").append(configSight).append('\n');
            text.append("FCSColorSight ").append(configSight).append(String.format(" 0x%06X\n", type.getFcsColor(sight) & 0xFFFFFF));
            text.append("FCSRangePosSight ").append(configSight).append(' ').append(type.getFcsRangeX(sight)).append(' ').append(type.getFcsRangeY(sight)).append('\n');
            text.append("FCSLabelPosSight ").append(configSight).append(' ').append(type.getFcsLabelX(sight)).append(' ').append(type.getFcsLabelY(sight)).append('\n');
            text.append("FCSMarkerOffsetSight ").append(configSight).append(' ').append(type.getFcsMarkerX(sight)).append(' ').append(type.getFcsMarkerY(sight)).append('\n');
            text.append("FCSDebugPosSight ").append(configSight).append(' ').append(type.getFcsDebugX(sight)).append(' ').append(type.getFcsDebugY(sight)).append('\n');
            text.append("FCSStabilizerPosSight ").append(configSight).append(' ').append(type.getFcsStabilizerX(sight)).append(' ').append(type.getFcsStabilizerY(sight)).append('\n');
            text.append(String.format("FCSRangeScaleSight %d %.2f\n", configSight, Float.valueOf(type.getFcsRangeScale(sight))));
            text.append(String.format("FCSLabelScaleSight %d %.2f\n", configSight, Float.valueOf(type.getFcsLabelScale(sight))));
            text.append(String.format("FCSMarkerScaleSight %d %.2f\n", configSight, Float.valueOf(type.getFcsMarkerScale(sight))));
            text.append(String.format("FCSDebugScaleSight %d %.2f\n", configSight, Float.valueOf(type.getFcsDebugScale(sight))));
            text.append(String.format("FCSStabilizerScaleSight %d %.2f\n", configSight, Float.valueOf(type.getFcsStabilizerScale(sight))));
        }
        this.saveFcsExport(type.shortName + "_tank_fcs", text.toString());
    }

    private void exportOpticsHudSettings(DriveableType type, Seat config) {
        StringBuilder text = new StringBuilder();
        int seatId = config.id;
        text.append("// Helicopter optics HUD export for ").append(type.shortName).append(", seat ").append(seatId).append('\n');
        text.append("SeatOpticsHUD ").append(seatId).append(' ').append(config.opticsHud).append('\n');
        text.append("SeatOpticsHUDEdit ").append(seatId).append(' ').append(config.opticsHudEdit).append('\n');
        text.append("SeatOpticsHUDMaxRange ").append(seatId).append(' ').append(config.opticsHudMaxRange).append('\n');
        text.append("SeatOpticsHUDRequireRangeKey ").append(seatId).append(' ').append(config.opticsHudRequireRangeKey).append('\n');
        text.append(String.format("SeatOpticsHUDScale %d %.2f\n", seatId, Float.valueOf(config.opticsHudUniformScale)));
        text.append(String.format("SeatOpticsHUDColor %d 0x%06X\n", seatId, config.opticsHudColor & 0xFFFFFF));
        text.append("SeatOpticsElevationIndicator ").append(seatId).append(' ').append(config.opticsHudElevationIndicator).append('\n');
        for (int element = 0; element < 5; ++element) {
            String prefix = this.getOpticsHudElementPrefix(element);
            text.append(prefix).append("Pos ").append(seatId).append(' ').append(config.opticsHudX[element]).append(' ').append(config.opticsHudY[element]).append('\n');
            text.append(String.format("%sScale %d %.2f\n", prefix, seatId, Float.valueOf(config.opticsHudScale[element])));
            text.append(prefix).append("Texture ").append(seatId).append(' ').append(this.exportTextureName(config.opticsHudTexture[element])).append('\n');
            text.append(prefix).append("TextureSize ").append(seatId).append(' ').append(config.opticsHudTextureWidth[element]).append(' ').append(config.opticsHudTextureHeight[element]).append('\n');
        }
        text.append("SeatOpticsCompassMarker ").append(seatId).append(' ').append(this.exportTextureName(config.opticsHudCompassMarker)).append('\n');
        text.append("SeatOpticsCompassMarkerSize ").append(seatId).append(' ').append(config.opticsHudCompassMarkerWidth).append(' ').append(config.opticsHudCompassMarkerHeight).append('\n');
        text.append("SeatOpticsCompassMarkerOffset ").append(seatId).append(' ').append(config.opticsHudCompassMarkerX).append(' ').append(config.opticsHudCompassMarkerY).append('\n');
        int sightCount = Math.max(1, config.getGunsightCount());
        for (int sight = 0; sight < sightCount; ++sight) {
            int configSight = sight + 1;
            text.append('\n').append("// Sight ").append(configSight).append('\n');
            text.append(String.format("SeatOpticsHUDColorSight %d %d 0x%06X\n", seatId, configSight, config.getOpticsHudColor(sight) & 0xFFFFFF));
            text.append(String.format("SeatOpticsHUDScaleSight %d %d %.2f\n", seatId, configSight, Float.valueOf(config.getOpticsHudUniformScale(sight))));
            for (int element = 0; element < 5; ++element) {
                String prefix = this.getOpticsHudElementPrefix(element);
                text.append(prefix).append("PosSight ").append(seatId).append(' ').append(configSight).append(' ').append(config.getOpticsHudX(element, sight)).append(' ').append(config.getOpticsHudY(element, sight)).append('\n');
                text.append(String.format("%sScaleSight %d %d %.2f\n", prefix, seatId, configSight, Float.valueOf(config.getOpticsHudScale(element, sight))));
                if (!config.opticsHudTextureBySight[element].containsKey(sight)) continue;
                text.append(prefix).append("TextureSight ").append(seatId).append(' ').append(configSight).append(' ').append(this.exportTextureName(config.getOpticsHudTexture(element, sight))).append('\n');
            }
            if (!config.opticsHudCompassMarkerBySight.containsKey(sight)) continue;
            text.append("SeatOpticsCompassMarkerSight ").append(seatId).append(' ').append(configSight).append(' ').append(this.exportTextureName(config.getOpticsHudCompassMarker(sight))).append('\n');
        }
        this.saveFcsExport(type.shortName + "_seat" + seatId + "_optics_hud", text.toString());
    }

    private String exportTextureName(String texture) {
        return texture == null || texture.length() == 0 ? "NONE" : texture;
    }

    private void exportIronSightSettings(GunType type, AttachmentType scopeAttachment) {
        StringBuilder text = new StringBuilder();
        if (scopeAttachment != null) {
            GunType.ScopeAlignment alignment = type.getOrCreateScopeAlignment(scopeAttachment);
            text.append("// Per-gun visual correction for the attached scope ").append(scopeAttachment.shortName).append('\n');
            text.append("// This replaces the legacy gunOffset/renderOffset pair for this optic.\n");
            text.append("// X = right, Y = up, Z = depth. This does not change projectile direction.\n");
            text.append(String.format("ScopeAlignment %s %.4f %.4f %.4f %.2f\n", scopeAttachment.shortName, Float.valueOf(alignment.x), Float.valueOf(alignment.y), Float.valueOf(alignment.z), Float.valueOf(alignment.pitch)));
            this.saveFcsExport(type.shortName + "_" + scopeAttachment.shortName + "_scope_alignment", text.toString());
            return;
        }
        text.append("// First-person-only visual correction for ").append(type.shortName).append('\n');
        text.append("// X = right, Y = up, Z = depth. This does not change projectile direction.\n");
        text.append(String.format("IronSightOffset %.4f %.4f %.4f\n", Float.valueOf(type.ironSightOffsetX), Float.valueOf(type.ironSightOffsetY), Float.valueOf(type.ironSightOffsetZ)));
        text.append("// Positive pitch raises the front of the gun while aiming.\n");
        text.append(String.format("IronSightPitch %.2f\n", Float.valueOf(type.ironSightPitch)));
        this.saveFcsExport(type.shortName + "_iron_sight", text.toString());
    }

    private void saveFcsExport(String filePrefix, String text) {
        block4: {
            try {
                Minecraft mc = Minecraft.func_71410_x();
                File directory = new File(mc.field_71412_D, "Flan/FCSExports");
                if (!directory.exists() && !directory.mkdirs()) {
                    throw new IllegalStateException("Could not create export directory");
                }
                String safeName = filePrefix.replaceAll("[^A-Za-z0-9._-]", "_");
                File file = new File(directory, safeName + "_" + System.currentTimeMillis() + ".txt");
                Files.write(file.toPath(), text.getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
                if (mc.field_71439_g != null) {
                    mc.field_71439_g.func_145747_a((IChatComponent)new ChatComponentText("Saved FCS settings: Flan/FCSExports/" + file.getName()));
                }
            }
            catch (Exception e) {
                Minecraft mc = Minecraft.func_71410_x();
                if (mc.field_71439_g == null) break block4;
                mc.field_71439_g.func_145747_a((IChatComponent)new ChatComponentText("Could not save FCS settings: " + e.getMessage()));
            }
        }
    }

    private void drawRemoteDroneHud(EntityPlane drone, int width, int height, float partialTicks) {
        float heading;
        Minecraft mc = Minecraft.func_71410_x();
        if (drone == null || mc == null || mc.field_71466_p == null) {
            return;
        }
        int color = 0xFFFFFF;
        int dimColor = 0xB8D8D8;
        int centerX = width / 2;
        int centerY = height / 2;
        for (heading = -90.0f + drone.axes.getYaw(); heading < 0.0f; heading += 360.0f) {
        }
        while (heading >= 360.0f) {
            heading -= 360.0f;
        }
        float pitch = drone.axes.getPitch();
        float roll = drone.axes.getRoll();
        double horizontalSpeed = Math.sqrt(drone.field_70159_w * drone.field_70159_w + drone.field_70179_y * drone.field_70179_y) * 72.0;
        GL11.glPushAttrib((int)8197);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)0.9f);
        this.drawFcsLine(centerX - 18, centerY, centerX - 5, centerY, 1.0f);
        this.drawFcsLine(centerX + 5, centerY, centerX + 18, centerY, 1.0f);
        this.drawFcsLine(centerX, centerY - 18, centerX, centerY - 5, 1.0f);
        this.drawFcsLine(centerX, centerY + 5, centerX, centerY + 18, 1.0f);
        int frameX = Math.max(22, width / 5);
        int frameY = Math.max(28, height / 5);
        this.drawHudCorner(frameX, frameY, 1, 1);
        this.drawHudCorner(width - frameX, frameY, -1, 1);
        this.drawHudCorner(frameX, height - frameY, 1, -1);
        this.drawHudCorner(width - frameX, height - frameY, -1, -1);
        int tapeY = 24;
        int tapeHalf = Math.min(150, width / 3);
        this.drawFcsLine(centerX - tapeHalf, tapeY + 12, centerX + tapeHalf, tapeY + 12, 1.0f);
        for (int offset = -60; offset <= 60; offset += 5) {
            int x = centerX + offset * 2;
            int tick = offset % 15 == 0 ? 8 : 4;
            this.drawFcsLine(x, tapeY + 12, x, tapeY + 12 - tick, 1.0f);
        }
        this.drawFcsLine(centerX - 5, tapeY + 16, centerX, tapeY + 21, 1.5f);
        this.drawFcsLine(centerX, tapeY + 21, centerX + 5, tapeY + 16, 1.5f);
        int ladderX = Math.max(34, centerX - Math.min(210, width / 3));
        int horizonY = centerY + Math.round(pitch * 2.0f);
        for (int degree = -60; degree <= 60; degree += 15) {
            int y = horizonY - degree * 2;
            if (y <= 48 || y >= height - 38) continue;
            this.drawFcsLine(ladderX - (degree == 0 ? 14 : 8), y, ladderX + (degree == 0 ? 14 : 8), y, degree == 0 ? 1.5f : 1.0f);
        }
        int rollX = centerX + Math.round(MathHelper.func_76131_a((float)roll, (float)-45.0f, (float)45.0f) * 2.0f);
        this.drawFcsLine(rollX - 4, tapeY + 25, rollX, tapeY + 21, 1.0f);
        this.drawFcsLine(rollX, tapeY + 21, rollX + 4, tapeY + 25, 1.0f);
        GL11.glPopAttrib();
        String bearing = String.format("%03d", Math.round(heading) % 360);
        mc.field_71466_p.func_78261_a(bearing, centerX - mc.field_71466_p.func_78256_a(bearing) / 2, 8, color);
        for (int offset = -60; offset <= 60; offset += 30) {
            int tickHeading = (Math.round(heading) + offset + 360) % 360;
            String label = this.compassLabel(tickHeading);
            int x = centerX + offset * 2 - mc.field_71466_p.func_78256_a(label) / 2;
            mc.field_71466_p.func_78261_a(label, x, 27, dimColor);
        }
        String pitchText = String.format("%+03d", Math.round(-pitch));
        mc.field_71466_p.func_78261_a(pitchText, ladderX - mc.field_71466_p.func_78256_a(pitchText) / 2, centerY - 4, color);
        int right = width - 10;
        int controlsY = Math.max(54, height / 3);
        this.drawRightAligned(mc, "SPACE  ASCEND", right, controlsY, color);
        this.drawRightAligned(mc, "SHIFT  DESCEND", right, controlsY + 11, color);
        this.drawRightAligned(mc, "W/S  FORWARD / BACK", right, controlsY + 22, dimColor);
        this.drawRightAligned(mc, "A/D  STRAFE", right, controlsY + 33, dimColor);
        this.drawRightAligned(mc, "MOUSE  TURN", right, controlsY + 44, dimColor);
        this.drawRightAligned(mc, "C  FREE LOOK", right, controlsY + 55, dimColor);
        String channel = FlansModClient.isThermalVisionActive() ? "FLIR" : "TV";
        this.drawRightAligned(mc, "Y  " + channel, right, controlsY + 66, FlansModClient.isThermalVisionActive() ? 0x66FF66 : color);
        this.drawRightAligned(mc, String.format("ALT  %.0f", drone.field_70163_u), right, height - 34, color);
        this.drawRightAligned(mc, String.format("SPD  %.0f", horizontalSpeed), right, height - 23, color);
    }

    private void drawHudCorner(int x, int y, int horizontal, int vertical) {
        this.drawFcsLine(x, y, x + horizontal * 14, y, 1.0f);
        this.drawFcsLine(x, y, x, y + vertical * 14, 1.0f);
    }

    private String compassLabel(int heading) {
        int normalized = (heading + 360) % 360;
        if (normalized >= 338 || normalized < 23) {
            return "N";
        }
        if (normalized < 68) {
            return "NE";
        }
        if (normalized < 113) {
            return "E";
        }
        if (normalized < 158) {
            return "SE";
        }
        if (normalized < 203) {
            return "S";
        }
        if (normalized < 248) {
            return "SW";
        }
        if (normalized < 293) {
            return "W";
        }
        return "NW";
    }

    private void drawRightAligned(Minecraft mc, String text, int right, int y, int color) {
        mc.field_71466_p.func_78261_a(text, right - mc.field_71466_p.func_78256_a(text), y, color);
    }

    private void drawFcsMarker(DriveableType type, int sight, int x, int y, float hudScale) {
        if (type.fcsMarker != null) {
            this.drawFcsMarkerTexture(type, sight, x, y, hudScale);
            return;
        }
        int color = type.getFcsColor(sight);
        float markerScale = Math.max(0.1f, type.getFcsMarkerScale(sight) * hudScale);
        float arm = 8.0f * markerScale;
        float gap = 2.0f * markerScale;
        float thickness = 1.5f * markerScale;
        GL11.glPushAttrib((int)8193);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glColor4f((float)((float)(color >> 16 & 0xFF) / 255.0f), (float)((float)(color >> 8 & 0xFF) / 255.0f), (float)((float)(color & 0xFF) / 255.0f), (float)0.9f);
        this.drawFcsLine((float)x - arm, y, (float)x - gap, y, thickness);
        this.drawFcsLine((float)x + gap, y, (float)x + arm, y, thickness);
        this.drawFcsLine(x, (float)y - arm, x, (float)y - gap, thickness);
        this.drawFcsLine(x, (float)y + gap, x, (float)y + arm, thickness);
        GL11.glPopAttrib();
    }

    private void drawFcsCoaxMarker(DriveableType type, int sight, int x, int y, float hudScale) {
        int color = type.getFcsColor(sight);
        float markerScale = Math.max(0.1f, type.getFcsMarkerScale(sight) * hudScale);
        float size = 5.0f * markerScale;
        float thickness = 1.25f * markerScale;
        GL11.glPushAttrib((int)8193);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glColor4f((float)((float)(color >> 16 & 0xFF) / 255.0f), (float)((float)(color >> 8 & 0xFF) / 255.0f), (float)((float)(color & 0xFF) / 255.0f), (float)0.75f);
        this.drawFcsLine((float)x - size, (float)y - size, (float)x + size, (float)y - size, thickness);
        this.drawFcsLine((float)x + size, (float)y - size, (float)x + size, (float)y + size, thickness);
        this.drawFcsLine((float)x + size, (float)y + size, (float)x - size, (float)y + size, thickness);
        this.drawFcsLine((float)x - size, (float)y + size, (float)x - size, (float)y - size, thickness);
        GL11.glPopAttrib();
        this.drawFcsString(Minecraft.func_71410_x(), "C", x + Math.round(7.0f * markerScale), y - Math.round(4.0f * markerScale), color);
    }

    private void drawFcsSpreadIndicator(DriveableType type, int sight, int x, int y, float spreadPixels) {
        int radius = Math.round(spreadPixels * Math.max(0.1f, type.getFcsMarkerScale(sight)));
        if (radius < 3) {
            return;
        }
        int color = type.getFcsColor(sight);
        GL11.glPushAttrib((int)8193);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glColor4f((float)((float)(color >> 16 & 0xFF) / 255.0f), (float)((float)(color >> 8 & 0xFF) / 255.0f), (float)((float)(color & 0xFF) / 255.0f), (float)0.45f);
        this.drawFcsLine(x - radius, y - 3, x - radius, y + 3, 1.0f);
        this.drawFcsLine(x + radius, y - 3, x + radius, y + 3, 1.0f);
        this.drawFcsLine(x - 3, y - radius, x + 3, y - radius, 1.0f);
        this.drawFcsLine(x - 3, y + radius, x + 3, y + radius, 1.0f);
        GL11.glPopAttrib();
    }

    private void drawFcsMarkerTexture(DriveableType type, int sight, int x, int y, float hudScale) {
        Minecraft mc = Minecraft.func_71410_x();
        int size = Math.max(1, Math.round((float)type.fcsMarkerSize * Math.max(0.1f, type.getFcsMarkerScale(sight) * hudScale)));
        int halfSize = size / 2;
        int color = type.getFcsColor(sight);
        GL11.glPushAttrib((int)8193);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glColor4f((float)((float)(color >> 16 & 0xFF) / 255.0f), (float)((float)(color >> 8 & 0xFF) / 255.0f), (float)((float)(color & 0xFF) / 255.0f), (float)1.0f);
        mc.field_71446_o.func_110577_a(FlansModResourceHandler.getScope(type.fcsMarker));
        Tessellator tessellator = Tessellator.field_78398_a;
        tessellator.func_78382_b();
        tessellator.func_78374_a((double)(x - halfSize), (double)(y + halfSize), -90.0, 0.0, 1.0);
        tessellator.func_78374_a((double)(x + halfSize), (double)(y + halfSize), -90.0, 1.0, 1.0);
        tessellator.func_78374_a((double)(x + halfSize), (double)(y - halfSize), -90.0, 1.0, 0.0);
        tessellator.func_78374_a((double)(x - halfSize), (double)(y - halfSize), -90.0, 0.0, 0.0);
        tessellator.func_78381_a();
        GL11.glPopAttrib();
    }

    private void drawFcsLine(float x1, float y1, float x2, float y2, float thickness) {
        Tessellator tessellator = Tessellator.field_78398_a;
        float dx = x2 - x1;
        float dy = y2 - y1;
        float length = MathHelper.func_76129_c((float)(dx * dx + dy * dy));
        if (length <= 0.0f) {
            return;
        }
        float nx = -dy / length * thickness * 0.5f;
        float ny = dx / length * thickness * 0.5f;
        tessellator.func_78382_b();
        tessellator.func_78377_a((double)(x1 + nx), (double)(y1 + ny), -90.0);
        tessellator.func_78377_a((double)(x2 + nx), (double)(y2 + ny), -90.0);
        tessellator.func_78377_a((double)(x2 - nx), (double)(y2 - ny), -90.0);
        tessellator.func_78377_a((double)(x1 - nx), (double)(y1 - ny), -90.0);
        tessellator.func_78381_a();
    }

    public static void addKillMessage(boolean headshot, InfoType infoType, int itmDmg, String killer, String killed) {
        TickHandlerClient.addKillMessage(new KillMessage(headshot, infoType, itmDmg, killer, killed, 0));
    }

    public static void addVehicleKillMessage(InfoType infoType, int itmDmg, String killer, String killed, byte vehicleIcon) {
        TickHandlerClient.addKillMessage(new KillMessage(false, infoType, itmDmg, killer, killed, vehicleIcon));
    }

    private static void drawModernSuppressionVignette(int width, int height, Tessellator tessellator) {
        float level = FlansModClient.getSuppressionLevel();
        if (level <= 0.002f) {
            return;
        }
        float strength = (float)Math.sqrt(level);
        float alpha = Math.min(0.82f, 0.08f + level * 0.74f);
        float centerX = (float)width * 0.5f;
        float centerY = (float)height * 0.5f;
        float innerRadiusX = (float)width * (0.48f - strength * 0.16f);
        float innerRadiusY = (float)height * (0.46f - strength * 0.16f);
        float middleRadiusX = Math.min((float)width * 0.6f, innerRadiusX + (float)width * 0.11f);
        float middleRadiusY = Math.min((float)height * 0.64f, innerRadiusY + (float)height * 0.13f);
        GL11.glPushAttrib((int)24833);
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2929);
        GL11.glDisable((int)2884);
        GL11.glDepthMask((boolean)false);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glShadeModel((int)7425);
        TickHandlerClient.drawSuppressionEllipseBand(tessellator, centerX, centerY, innerRadiusX, innerRadiusY, middleRadiusX, middleRadiusY, 0.0f, alpha * 0.42f);
        TickHandlerClient.drawSuppressionScreenEdgeBand(tessellator, centerX, centerY, middleRadiusX, middleRadiusY, width, height, alpha * 0.42f, alpha);
        GL11.glShadeModel((int)7424);
        GL11.glPopAttrib();
    }

    private static void drawSuppressionEllipseBand(Tessellator tessellator, float centerX, float centerY, float innerRadiusX, float innerRadiusY, float outerRadiusX, float outerRadiusY, float innerAlpha, float outerAlpha) {
        int segments = 96;
        tessellator.func_78371_b(5);
        for (int i = 0; i <= 96; ++i) {
            double angle = Math.PI * 2 * (double)i / 96.0;
            float cos = (float)Math.cos(angle);
            float sin = (float)Math.sin(angle);
            tessellator.func_78369_a(0.0f, 0.0f, 0.0f, outerAlpha);
            tessellator.func_78377_a((double)(centerX + cos * outerRadiusX), (double)(centerY + sin * outerRadiusY), -90.0);
            tessellator.func_78369_a(0.0f, 0.0f, 0.0f, innerAlpha);
            tessellator.func_78377_a((double)(centerX + cos * innerRadiusX), (double)(centerY + sin * innerRadiusY), -90.0);
        }
        tessellator.func_78381_a();
    }

    private static void drawSuppressionScreenEdgeBand(Tessellator tessellator, float centerX, float centerY, float innerRadiusX, float innerRadiusY, int width, int height, float innerAlpha, float outerAlpha) {
        int segments = 96;
        float halfWidth = (float)width * 0.5f;
        float halfHeight = (float)height * 0.5f;
        tessellator.func_78371_b(5);
        for (int i = 0; i <= 96; ++i) {
            double angle = Math.PI * 2 * (double)i / 96.0;
            float cos = (float)Math.cos(angle);
            float sin = (float)Math.sin(angle);
            float horizontalDistance = Math.abs(cos) > 1.0E-4f ? halfWidth / Math.abs(cos) : Float.MAX_VALUE;
            float verticalDistance = Math.abs(sin) > 1.0E-4f ? halfHeight / Math.abs(sin) : Float.MAX_VALUE;
            float edgeDistance = Math.min(horizontalDistance, verticalDistance) * 1.01f;
            tessellator.func_78369_a(0.0f, 0.0f, 0.0f, outerAlpha);
            tessellator.func_78377_a((double)(centerX + cos * edgeDistance), (double)(centerY + sin * edgeDistance), -90.0);
            tessellator.func_78369_a(0.0f, 0.0f, 0.0f, innerAlpha);
            tessellator.func_78377_a((double)(centerX + cos * innerRadiusX), (double)(centerY + sin * innerRadiusY), -90.0);
        }
        tessellator.func_78381_a();
    }

    private static void addKillMessage(KillMessage message) {
        for (KillMessage killMessage : killMessages) {
            ++killMessage.line;
            if (killMessage.line <= 10) continue;
            killMessage.timer = 0;
        }
        killMessages.add(message);
    }

    private static ResourceLocation getVehicleKillIcon(byte vehicleIcon) {
        switch (vehicleIcon) {
            case 2: {
                return vehicleKillHelicopter;
            }
            case 3: {
                return vehicleKillTank;
            }
            case 4: {
                return vehicleKillShip;
            }
        }
        return vehicleKillPlane;
    }

    private static void drawVehicleKillIcon(Minecraft mc, ResourceLocation texture, int x, int y) {
        Tessellator tessellator = Tessellator.field_78398_a;
        GL11.glPushAttrib((int)24832);
        GL11.glDisable((int)2896);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        mc.field_71446_o.func_110577_a(texture);
        tessellator.func_78382_b();
        tessellator.func_78374_a((double)x, (double)(y + 16), -90.0, 0.0, 1.0);
        tessellator.func_78374_a((double)(x + 16), (double)(y + 16), -90.0, 1.0, 1.0);
        tessellator.func_78374_a((double)(x + 16), (double)y, -90.0, 1.0, 0.0);
        tessellator.func_78374_a((double)x, (double)y, -90.0, 0.0, 0.0);
        tessellator.func_78381_a();
        GL11.glPopAttrib();
    }

    static {
        try {
            fpsField = Minecraft.class.getDeclaredField("debugFPS");
        }
        catch (NoSuchFieldException e) {
            try {
                fpsField = Minecraft.class.getDeclaredField("field_71470_ab");
            }
            catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        if (fpsField != null) {
            fpsField.setAccessible(true);
        }
        itemRenderer = new RenderItem();
        killMessages = new ArrayList<KillMessage>();
    }

    private static class KillMessage {
        public String killerName;
        public String killedName;
        public InfoType weapon;
        public int itemDamage;
        public int timer;
        public int line;
        public boolean headshot;
        public byte vehicleIcon;

        public KillMessage(boolean head, InfoType infoType, int itmDmg, String killer, String killed, byte fallbackIcon) {
            this.headshot = head;
            this.killerName = killer;
            this.killedName = killed;
            this.weapon = infoType;
            this.itemDamage = itmDmg;
            this.vehicleIcon = fallbackIcon;
            this.line = 0;
            this.timer = 200;
        }
    }
}

