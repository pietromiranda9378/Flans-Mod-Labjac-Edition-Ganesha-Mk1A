/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.FMLClientHandler
 *  cpw.mods.fml.client.registry.ClientRegistry
 *  cpw.mods.fml.client.registry.RenderingRegistry
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.common.FMLModContainer
 *  cpw.mods.fml.common.MetadataCollection
 *  cpw.mods.fml.common.ModContainer
 *  cpw.mods.fml.common.discovery.ContainerType
 *  cpw.mods.fml.common.discovery.ModCandidate
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.network.FMLNetworkEvent$ClientDisconnectionFromServerEvent
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.multiplayer.WorldClient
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
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.world.World
 *  net.minecraftforge.client.IItemRenderer
 *  net.minecraftforge.client.MinecraftForgeClient
 *  net.minecraftforge.common.MinecraftForge
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
package com.flansmod.client;

import com.flansmod.client.CustomSoundLoop;
import com.flansmod.client.EntityTurretTest;
import com.flansmod.client.FlansModClient;
import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.client.IronSightCalibrationCommand;
import com.flansmod.client.JourneyMapPerformanceFix;
import com.flansmod.client.KeyInputHandler;
import com.flansmod.client.PictureInPictureEffect;
import com.flansmod.client.PipCalibrationCommand;
import com.flansmod.client.PlaneHUD;
import com.flansmod.client.ProNavDebugTrailRenderer;
import com.flansmod.client.RemoteDroneClientControl;
import com.flansmod.client.TickHandlerClient;
import com.flansmod.client.TileEntitySpawnerRenderer;
import com.flansmod.client.debug.EntityDebugAABB;
import com.flansmod.client.debug.EntityDebugDot;
import com.flansmod.client.debug.EntityDebugVector;
import com.flansmod.client.debug.RenderDebugAABB;
import com.flansmod.client.debug.RenderDebugDot;
import com.flansmod.client.debug.RenderDebugVector;
import com.flansmod.client.gui.GuiArmourBox;
import com.flansmod.client.gui.GuiDriveableCrafting;
import com.flansmod.client.gui.GuiDriveableFuel;
import com.flansmod.client.gui.GuiDriveableInventory;
import com.flansmod.client.gui.GuiDriveableMenu;
import com.flansmod.client.gui.GuiDriveableRepair;
import com.flansmod.client.gui.GuiGunBox;
import com.flansmod.client.gui.GuiGunModTable;
import com.flansmod.client.gui.GuiMechaInventory;
import com.flansmod.client.gui.GuiPaintjobTable;
import com.flansmod.client.model.ModelDriveable;
import com.flansmod.client.model.RenderAAGun;
import com.flansmod.client.model.RenderBullet;
import com.flansmod.client.model.RenderCapturePoint;
import com.flansmod.client.model.RenderDriveableWreck;
import com.flansmod.client.model.RenderFlag;
import com.flansmod.client.model.RenderFlagpole;
import com.flansmod.client.model.RenderFlansBot;
import com.flansmod.client.model.RenderGrenade;
import com.flansmod.client.model.RenderGuidanceWire;
import com.flansmod.client.model.RenderGun;
import com.flansmod.client.model.RenderMG;
import com.flansmod.client.model.RenderMecha;
import com.flansmod.client.model.RenderNull;
import com.flansmod.client.model.RenderParachute;
import com.flansmod.client.model.RenderPlane;
import com.flansmod.client.model.RenderVehicle;
import com.flansmod.client.model.animation.gltf.AnimationResourceHandler;
import com.flansmod.client.particle.EntityAPSGrenade;
import com.flansmod.client.particle.EntityAfterburn;
import com.flansmod.client.particle.EntityBigSmoke;
import com.flansmod.client.particle.EntityDebris1;
import com.flansmod.client.particle.EntityFMFlame;
import com.flansmod.client.particle.EntityFMMuzzleFlash;
import com.flansmod.client.particle.EntityFMNuke;
import com.flansmod.client.particle.EntityFMSmoke;
import com.flansmod.client.particle.EntityFMTracer;
import com.flansmod.client.particle.EntityFMTracerGreen;
import com.flansmod.client.particle.EntityFMTracerRed;
import com.flansmod.client.particle.EntityFlare;
import com.flansmod.client.particle.EntityFlash;
import com.flansmod.client.particle.EntityGroundBlood;
import com.flansmod.client.particle.EntityLocked;
import com.flansmod.client.particle.EntityNuFlash;
import com.flansmod.client.particle.EntityNuMuzzle;
import com.flansmod.client.particle.EntityNuSpark;
import com.flansmod.client.particle.EntityOverKill;
import com.flansmod.client.particle.EntityRocketexhaust;
import com.flansmod.client.particle.EntityShipSmoke;
import com.flansmod.client.particle.EntitySmallSmoke;
import com.flansmod.client.particle.EntitySmokeBurst;
import com.flansmod.client.particle.EntitySmokeGrenade;
import com.flansmod.client.particle.EntitySmokeShell;
import com.flansmod.client.particle.EntitySmokeShellChlorine;
import com.flansmod.client.particle.EntitySmokeShellMustard;
import com.flansmod.client.particle.EntityWaterSmoke;
import com.flansmod.client.particle.EntityWaterSmokeMini;
import com.flansmod.client.particle.Entityblood;
import com.flansmod.client.particle.EntityshipDeath;
import com.flansmod.client.particle.EntitytankDeath;
import com.flansmod.client.teams.JourneyMapCapturePointHook;
import com.flansmod.client.virtualreality.AngelicaFirstPersonBodyCompat;
import com.flansmod.client.virtualreality.HardnessMultiplier;
import com.flansmod.client.virtualreality.HolyGrailOfSemen;
import com.flansmod.client.virtualreality.LibidoListener;
import com.flansmod.client.virtualreality.SexDoll;
import com.flansmod.common.CommonProxy;
import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityDriveableWreck;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntityRemoteDronePlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EntityWheel;
import com.flansmod.common.driveables.EnumPlaneMode;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.driveables.VehicleType;
import com.flansmod.common.driveables.mechas.EntityMecha;
import com.flansmod.common.driveables.mechas.MechaType;
import com.flansmod.common.entity.EntityFlansBot;
import com.flansmod.common.entity.EntityPlaneTarget;
import com.flansmod.common.guns.EntityAAGun;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.guns.EntityGrenade;
import com.flansmod.common.guns.EntityGuidanceWire;
import com.flansmod.common.guns.EntityMG;
import com.flansmod.common.guns.GrenadeType;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.boxes.BlockGunBox;
import com.flansmod.common.guns.boxes.GunBoxType;
import com.flansmod.common.network.PacketBuyArmour;
import com.flansmod.common.network.PacketBuyWeapon;
import com.flansmod.common.network.PacketCraftDriveable;
import com.flansmod.common.network.PacketGiveItem;
import com.flansmod.common.network.PacketRepairDriveable;
import com.flansmod.common.paintjob.TileEntityPaintjobTable;
import com.flansmod.common.teams.ArmourBoxType;
import com.flansmod.common.teams.BlockArmourBox;
import com.flansmod.common.teams.EntityFlag;
import com.flansmod.common.teams.EntityFlagpole;
import com.flansmod.common.teams.TileEntitySpawner;
import com.flansmod.common.teams.capturepoint.TileEntityCapturePoint;
import com.flansmod.common.tools.EntityParachute;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.client.registry.RenderingRegistry;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.FMLModContainer;
import cpw.mods.fml.common.MetadataCollection;
import cpw.mods.fml.common.ModContainer;
import cpw.mods.fml.common.discovery.ContainerType;
import cpw.mods.fml.common.discovery.ModCandidate;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.network.FMLNetworkEvent;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.multiplayer.WorldClient;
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
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;
import net.minecraftforge.client.IItemRenderer;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.common.MinecraftForge;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class ClientProxy
extends CommonProxy {
    public static String modelDir = "com.flansmod.client.model.";
    private static final Set<String> THERMAL_HOT_PARTICLES = new HashSet<String>(Arrays.asList("hugeexplosion", "largeexplode", "explode", "flame", "lava", "dripLava", "fireworksSpark", "flansmod.flash", "flansmod.flasher", "flansmod.flare", "flansmod.smokeburst", "flansmod.bigsmoke", "flansmod.fmsmoke", "flansmod.debris1", "flansmod.muzzleflash", "flansmod.NuMuzzle", "flansmod.NuSpark", "flansmod.fmflame", "flansmod.FMNuke", "flansmod.afterburn", "flansmod.rocketexhaust", "flansmod.fmtracer", "flansmod.fmtracergreen", "flansmod.fmtracerred", "flansmod.tankDeath", "flansmod.shipDeath"));
    private static final Set<EntityFX> TRACKED_THERMAL_HOT_PARTICLES = Collections.newSetFromMap(new WeakHashMap());
    private static final String[] THERMAL_HOT_PARTICLE_KEYWORDS = new String[]{"explosion", "explode", "flame", "fire", "flash", "muzzle", "spark", "lava", "plasma", "nuke", "napalm", "thermite", "fireball", "exhaust", "afterburn", "flare", "tracer", "incendiary"};
    public static RenderGun gunRenderer;
    public static RenderGrenade grenadeRenderer;
    public static RenderPlane planeRenderer;
    public static RenderVehicle vehicleRenderer;
    public static RenderMecha mechaRenderer;
    public static String facts;
    public List<File> contentPacks;

    @Override
    public void load() {
        new FlansModClient().load();
        gunRenderer = new RenderGun();
        grenadeRenderer = new RenderGrenade();
        planeRenderer = new RenderPlane();
        vehicleRenderer = new RenderVehicle();
        mechaRenderer = new RenderMecha();
        CustomSoundLoop.init();
        JourneyMapCapturePointHook.initIfPresent();
        for (GunType gunType : GunType.guns.values()) {
            MinecraftForgeClient.registerItemRenderer((Item)gunType.item, (IItemRenderer)gunRenderer);
        }
        for (GrenadeType grenadeType : GrenadeType.grenades) {
            MinecraftForgeClient.registerItemRenderer((Item)grenadeType.item, (IItemRenderer)grenadeRenderer);
        }
        for (PlaneType planeType : PlaneType.types) {
            MinecraftForgeClient.registerItemRenderer((Item)planeType.item, (IItemRenderer)planeRenderer);
        }
        for (VehicleType vehicleType : VehicleType.types) {
            MinecraftForgeClient.registerItemRenderer((Item)vehicleType.item, (IItemRenderer)vehicleRenderer);
        }
        for (MechaType mechaType : MechaType.types) {
            MinecraftForgeClient.registerItemRenderer((Item)mechaType.item, (IItemRenderer)mechaRenderer);
        }
        FMLCommonHandler.instance().bus().register((Object)new KeyInputHandler());
        FMLCommonHandler.instance().bus().register((Object)this);
        IronSightCalibrationCommand.register();
        PipCalibrationCommand.register();
        new TickHandlerClient();
        MinecraftForge.EVENT_BUS.register((Object)new PictureInPictureEffect());
        MinecraftForge.EVENT_BUS.register((Object)new PlaneHUD());
        MinecraftForge.EVENT_BUS.register((Object)ProNavDebugTrailRenderer.INSTANCE);
        facts = "u";
        FlansMod.log(facts);
        if (FlansMod.firstPersonBodyEnable) {
            SexDoll firstPersonBodyRenderer = new SexDoll();
            RenderingRegistry.registerEntityRenderingHandler(HolyGrailOfSemen.class, (Render)firstPersonBodyRenderer);
            MinecraftForge.EVENT_BUS.register((Object)new AngelicaFirstPersonBodyCompat(firstPersonBodyRenderer));
            MinecraftForge.EVENT_BUS.register((Object)new HardnessMultiplier());
            FMLCommonHandler.instance().bus().register((Object)new LibidoListener());
        }
        new JourneyMapPerformanceFix();
    }

    @Override
    public void forceReload() {
        ModelDriveable.clearAllModelCaches();
        RenderBullet.clearModelCache();
        ProNavDebugTrailRenderer.clear();
        Minecraft.func_71410_x().func_110436_a();
    }

    @SubscribeEvent
    public void onClientDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        Minecraft.func_71410_x().func_152344_a(new Runnable(){

            @Override
            public void run() {
                ModelDriveable.clearAllModelCaches();
                RenderBullet.clearModelCache();
                ProNavDebugTrailRenderer.clear();
            }
        });
    }

    @Override
    public List<File> getContentList(Method method, ClassLoader classloader) {
        this.contentPacks = new ArrayList<File>();
        for (File file : FlansMod.flanDir.listFiles()) {
            if (!file.isDirectory() && !zipJar.matcher(file.getName()).matches()) continue;
            try {
                method.invoke(classloader, file.toURI().toURL());
                HashMap<String, String> map = new HashMap<String, String>();
                map.put("modid", "FlansMod");
                map.put("name", "Flan's Mod : " + file.getName());
                map.put("version", "1");
                FMLModContainer container = new FMLModContainer("com.flansmod.common.FlansMod", new ModCandidate(file, file, file.isDirectory() ? ContainerType.DIR : ContainerType.JAR), map);
                container.bindMetadata(MetadataCollection.from(null, (String)""));
                FMLClientHandler.instance().addModAsResource((ModContainer)container);
            }
            catch (Exception e) {
                FlansMod.log("Failed to load images for content pack : " + file.getName());
                e.printStackTrace();
            }
            FlansMod.log("Loaded content pack : " + file.getName());
            this.contentPacks.add(file);
        }
        FlansMod.log("Loaded textures and models.");
        return this.contentPacks;
    }

    @Override
    public void registerRenderers() {
        RenderingRegistry.registerEntityRenderingHandler(EntityBullet.class, (Render)new RenderBullet());
        RenderingRegistry.registerEntityRenderingHandler(EntityGuidanceWire.class, (Render)new RenderGuidanceWire());
        RenderingRegistry.registerEntityRenderingHandler(EntityGrenade.class, (Render)new RenderGrenade());
        RenderingRegistry.registerEntityRenderingHandler(EntityPlane.class, (Render)new RenderPlane());
        RenderingRegistry.registerEntityRenderingHandler(EntityRemoteDronePlane.class, (Render)new RenderPlane());
        RenderingRegistry.registerEntityRenderingHandler(EntityVehicle.class, (Render)new RenderVehicle());
        RenderingRegistry.registerEntityRenderingHandler(EntityDriveableWreck.class, (Render)new RenderDriveableWreck());
        RenderingRegistry.registerEntityRenderingHandler(EntityAAGun.class, (Render)new RenderAAGun());
        RenderingRegistry.registerEntityRenderingHandler(EntityFlagpole.class, (Render)new RenderFlagpole());
        RenderingRegistry.registerEntityRenderingHandler(EntityFlag.class, (Render)new RenderFlag());
        RenderingRegistry.registerEntityRenderingHandler(EntitySeat.class, (Render)new RenderNull());
        RenderingRegistry.registerEntityRenderingHandler(EntityWheel.class, (Render)new RenderNull());
        RenderingRegistry.registerEntityRenderingHandler(EntityMG.class, (Render)new RenderMG());
        RenderingRegistry.registerEntityRenderingHandler(EntityParachute.class, (Render)new RenderParachute());
        RenderingRegistry.registerEntityRenderingHandler(EntityDebugDot.class, (Render)new RenderDebugDot());
        RenderingRegistry.registerEntityRenderingHandler(EntityDebugVector.class, (Render)new RenderDebugVector());
        RenderingRegistry.registerEntityRenderingHandler(EntityDebugAABB.class, (Render)new RenderDebugAABB());
        RenderingRegistry.registerEntityRenderingHandler(EntityMecha.class, (Render)new RenderMecha());
        RenderingRegistry.registerEntityRenderingHandler(EntityFlansBot.class, (Render)new RenderFlansBot(new ModelBiped(), 0.0f));
        RenderingRegistry.registerEntityRenderingHandler(EntityPlaneTarget.class, (Render)new RenderPlane());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntitySpawner.class, (TileEntitySpecialRenderer)new TileEntitySpawnerRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityCapturePoint.class, (TileEntitySpecialRenderer)new RenderCapturePoint());
    }

    @Override
    public void doTutorialStuff(EntityPlayer player, EntityDriveable entityType) {
        player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.inventoryKey.func_151463_i()) + " to open the menu"));
        player.func_146105_b((IChatComponent)new ChatComponentText("Hold " + Keyboard.getKeyName((int)Minecraft.func_71410_x().field_71474_y.field_74311_E.func_151463_i()) + " to get out"));
        player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.eject.func_151463_i()) + " to eject passengers and enable driver-controlled passenger guns"));
        player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.openBorders.func_151463_i()) + " to allow passengers and passenger-controlled guns again"));
        if (entityType instanceof EntityPlane) {
            player.func_146105_b((IChatComponent)new ChatComponentText("Hold " + Keyboard.getKeyName((int)KeyInputHandler.nintendoSwitch.func_151463_i()) + " to switch seats"));
            player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.controlSwitchKey.func_151463_i()) + " for mouse control mode"));
            if (PlaneType.getPlane((String)((EntityPlane)entityType).driveableType).hasGear) {
                player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.gearKey.func_151463_i()) + " to switch the gear"));
            }
            if (PlaneType.getPlane((String)((EntityPlane)entityType).driveableType).hasDoor) {
                player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.doorKey.func_151463_i()) + " to switch the doors"));
            }
            if (PlaneType.getPlane((String)((EntityPlane)entityType).driveableType).hasAfterBurner) {
                player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.trimKey.func_151463_i()) + " to toggle afterburner"));
            }
            if (PlaneType.getPlane((String)((EntityPlane)entityType).driveableType).mode == EnumPlaneMode.VTOL) {
                player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.modeKey.func_151463_i()) + " to switch VTOL mode"));
            } else if (PlaneType.getPlane((String)((EntityPlane)entityType).driveableType).mode != EnumPlaneMode.VTOL && PlaneType.getPlane((String)((EntityPlane)entityType).driveableType).mode == EnumPlaneMode.PLANE) {
                player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.modeKey.func_151463_i()) + " to toggle landing flaps"));
            }
            if (PlaneType.getPlane((String)((EntityPlane)entityType).driveableType).carrierLandable || PlaneType.getPlane((String)((EntityPlane)entityType).driveableType).helipadLandable) {
                player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.gunKey.func_151463_i()) + " to dock on helipad / floatplane hangar"));
            }
            if (entityType.getDriveableType().hasMagicArtilleryMode) {
                player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.artilleryMode.func_151463_i()) + " to toggle magic ammo vision"));
            }
        }
        if (entityType instanceof EntityVehicle) {
            player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.controlSwitchKey.func_151463_i()) + " for mouse control mode"));
            player.func_146105_b((IChatComponent)new ChatComponentText("Hold " + Keyboard.getKeyName((int)KeyInputHandler.nintendoSwitch.func_151463_i()) + " to switch seats"));
            if (((EntityVehicle)entityType).getVehicleType().thermalSight) {
                player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.thermal.func_151463_i()) + " to toggle thermal sights"));
            }
            if (entityType.getDriveableType().hasMagicArtilleryMode) {
                player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.artilleryMode.func_151463_i()) + " to toggle magic ammo vision"));
            }
            if (entityType.getDriveableType().hasRadar) {
                player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.artilleryMode.func_151463_i()) + " to toggle active / passive radar"));
            }
            if (entityType.getDriveableType().hasScope) {
                player.func_146105_b((IChatComponent)new ChatComponentText("Press " + Keyboard.getKeyName((int)KeyInputHandler.downKey.func_151463_i()) + " to toggle gun optic"));
            }
            player.func_146105_b((IChatComponent)new ChatComponentText("Hold the spacebar to brake"));
        }
    }

    @Override
    public void changeControlMode(EntityPlayer player) {
        if (FlansModClient.flipControlMode()) {
            player.func_146105_b((IChatComponent)new ChatComponentText("Mouse Control mode is now set to " + FlansModClient.controlModeMouse));
        }
    }

    @Override
    public boolean mouseControlEnabled() {
        return FlansModClient.controlModeMouse;
    }

    @Override
    public void setMouseControlEnabled(boolean enabled) {
        FlansModClient.setControlModeMouse(enabled);
    }

    @Override
    public int getThirdPersonView() {
        return Minecraft.func_71410_x().field_71474_y.field_74320_O;
    }

    @Override
    public void spawnSeatDebug(World world, Vector3f origin, Vector3f direction) {
        world.func_72838_d((Entity)new EntityDebugDot(world, origin, 12, 1.0f, 0.85f, 0.05f));
        world.func_72838_d((Entity)new EntityDebugVector(world, origin, direction, 12, 1.0f, 0.85f, 0.05f));
    }

    @Override
    public Object getClientGui(int ID, EntityPlayer player, World world, int x, int y, int z) {
        EntityDriveable guiDriveable = null;
        if (player.field_70154_o instanceof EntitySeat) {
            guiDriveable = ((EntitySeat)player.field_70154_o).driveable;
        } else if (y == 1380208197 && world.func_73045_a(x) instanceof EntityPlane) {
            guiDriveable = (EntityDriveable)world.func_73045_a(x);
        } else if (y == 1380208197 && RemoteDroneClientControl.getActivePlane() != null && RemoteDroneClientControl.getActivePlane().func_145782_y() == x) {
            guiDriveable = RemoteDroneClientControl.getActivePlane();
        }
        if ((ID >= 6 && ID <= 10 || ID == 12) && guiDriveable == null) {
            return null;
        }
        switch (ID) {
            case 0: {
                return new GuiDriveableCrafting(player.field_71071_by, world, x, y, z);
            }
            case 1: {
                if (guiDriveable == null) {
                    guiDriveable = RemoteDroneClientControl.getActivePlane();
                }
                return guiDriveable == null ? null : new GuiDriveableRepair(player, guiDriveable);
            }
            case 2: {
                return new GuiGunModTable(player.field_71071_by, world, y == 1196772933);
            }
            case 5: {
                return new GuiGunBox(player.field_71071_by, ((BlockGunBox)world.func_147439_a((int)x, (int)y, (int)z)).type, world);
            }
            case 6: {
                return new GuiDriveableInventory(player.field_71071_by, world, guiDriveable, 0);
            }
            case 7: {
                return new GuiDriveableInventory(player.field_71071_by, world, guiDriveable, 1);
            }
            case 8: {
                return new GuiDriveableFuel(player.field_71071_by, world, guiDriveable);
            }
            case 9: {
                return new GuiDriveableInventory(player.field_71071_by, world, guiDriveable, 2);
            }
            case 10: {
                return new GuiMechaInventory(player.field_71071_by, world, (EntityMecha)((EntitySeat)player.field_70154_o).driveable);
            }
            case 11: {
                return new GuiArmourBox(player.field_71071_by, ((BlockArmourBox)world.func_147439_a((int)x, (int)y, (int)z)).type);
            }
            case 12: {
                return new GuiDriveableInventory(player.field_71071_by, world, guiDriveable, 3);
            }
            case 13: {
                return new GuiPaintjobTable(player.field_71071_by, world, (TileEntityPaintjobTable)world.func_147438_o(x, y, z));
            }
        }
        return null;
    }

    @Override
    public void openDriveableMenu(EntityPlayer player, World world, EntityDriveable driveable) {
        FMLClientHandler.instance().getClient().func_147108_a((GuiScreen)new GuiDriveableMenu(player.field_71071_by, world, driveable));
    }

    private static String getModelName(String in) {
        String[] split = in.split("\\.");
        if (split.length == 1) {
            return "Model" + in;
        }
        if (split.length > 1) {
            String out = "Model" + split[split.length - 1];
            for (int i = split.length - 2; i >= 0; --i) {
                out = split[i] + "." + out;
            }
            return out;
        }
        return in;
    }

    @Override
    public <T> T loadModel(String s, String shortName, Class<T> typeClass) {
        if (s == null || shortName == null) {
            return null;
        }
        try {
            return typeClass.cast(Class.forName(modelDir + ClientProxy.getModelName(s)).getConstructor(new Class[0]).newInstance(new Object[0]));
        }
        catch (Exception e) {
            FlansMod.log("Failed to load model : " + shortName + " (" + s + ")");
            if (FlansMod.printStackTrace) {
                e.printStackTrace();
            }
            return null;
        }
    }

    @Override
    public void loadSound(String contentPack, String type, String sound) {
        FlansModResourceHandler.getSound(sound);
    }

    @Override
    public void loadAnimation(String key, String path) {
        AnimationResourceHandler.registerAnimation(key, path);
    }

    @Override
    public boolean isThePlayer(EntityPlayer player) {
        return player == FMLClientHandler.instance().getClient().field_71439_g;
    }

    @Override
    public EntityPlayer getThePlayer() {
        return FMLClientHandler.instance().getClient().field_71439_g;
    }

    @Override
    public boolean isOnSameTeamClientPlayer(EntityLivingBase entity) {
        return FMLClientHandler.instance().getClient().field_71439_g.func_142014_c(entity);
    }

    @Override
    public void buyGun(GunBoxType type, InfoType gun) {
        FlansMod.getPacketHandler().sendToServer(new PacketBuyWeapon(type, gun));
        FlansModClient.shootTimeRight = 10.0f;
        FlansModClient.shootTimeLeft = 10.0f;
        FlansModClient.stabTimeRight = 10;
        FlansModClient.stabTimeLeft = 10;
    }

    @Override
    public void buyArmour(String shortName, int piece, ArmourBoxType box) {
        FlansMod.getPacketHandler().sendToServer(new PacketBuyArmour(box.shortName, shortName, piece));
        FlansModClient.shootTimeRight = 10.0f;
        FlansModClient.shootTimeLeft = 10.0f;
        FlansModClient.stabTimeRight = 10;
        FlansModClient.stabTimeLeft = 10;
    }

    @Override
    public void addItem(EntityPlayer player, int id) {
        super.addItem(player, id);
        if (player.field_70170_p.field_72995_K) {
            FlansMod.getPacketHandler().sendToServer(new PacketGiveItem(57));
        }
    }

    @Override
    public void craftDriveable(EntityPlayer player, DriveableType type) {
        super.craftDriveable(player, type);
        if (player.field_70170_p.field_72995_K) {
            FlansMod.getPacketHandler().sendToServer(new PacketCraftDriveable(type.shortName));
        }
    }

    @Override
    public void repairDriveable(EntityPlayer driver, EntityDriveable driving, DriveablePart part) {
        super.repairDriveable(driver, driving, part);
        if (driver.field_70170_p.field_72995_K) {
            FlansMod.getPacketHandler().sendToServer(new PacketRepairDriveable(part.type, driving == null ? -1 : driving.func_145782_y()));
        }
    }

    @Override
    public boolean isScreenOpen() {
        return Minecraft.func_71410_x().field_71462_r != null;
    }

    @Override
    public boolean isKeyDown(int key) {
        switch (key) {
            case 0: {
                return this.keyDown(Minecraft.func_71410_x().field_71474_y.field_74351_w.func_151463_i());
            }
            case 1: {
                return this.keyDown(Minecraft.func_71410_x().field_71474_y.field_74368_y.func_151463_i());
            }
            case 2: {
                return this.keyDown(Minecraft.func_71410_x().field_71474_y.field_74370_x.func_151463_i());
            }
            case 3: {
                return this.keyDown(Minecraft.func_71410_x().field_71474_y.field_74366_z.func_151463_i());
            }
            case 4: {
                return this.keyDown(Minecraft.func_71410_x().field_71474_y.field_74314_A.func_151463_i());
            }
        }
        return false;
    }

    @Override
    public boolean keyDown(int keyCode) {
        boolean state = keyCode < 0 ? Mouse.isButtonDown((int)(keyCode + 100)) : Keyboard.isKeyDown((int)keyCode);
        return state;
    }

    @Override
    public void spawnParticle(String s, double x, double y, double z, double mx, double my, double mz) {
        this.spawnParticle(s, x, y, z, mx, my, mz, 1.0f);
    }

    @Override
    public void spawnParticle(String s, double x, double y, double z, double mx, double my, double mz, float scale) {
        try {
            ClientProxy.doSpawnParticle(s, x, y, z, mx, my, mz, scale);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    private static EntityFX doSpawnParticle(String p_72726_1_, double p_72726_2_, double p_72726_4_, double p_72726_6_, double p_72726_8_, double p_72726_10_, double p_72726_12_, float scale) {
        Minecraft mc = Minecraft.func_71410_x();
        WorldClient theWorld = mc.field_71441_e;
        if (mc.field_71451_h != null && mc.field_71452_i != null) {
            int i = mc.field_71474_y.field_74362_aa;
            if (i == 1 && theWorld.field_73012_v.nextInt(3) == 0) {
                i = 2;
            }
            double d6 = mc.field_71451_h.field_70165_t - p_72726_2_;
            double d7 = mc.field_71451_h.field_70163_u - p_72726_4_;
            double d8 = mc.field_71451_h.field_70161_v - p_72726_6_;
            Object entityfx = null;
            if (p_72726_1_.equals("hugeexplosion")) {
                entityfx = new EntityHugeExplodeFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
                mc.field_71452_i.func_78873_a((EntityFX)entityfx);
            } else if (p_72726_1_.equals("largeexplode")) {
                entityfx = new EntityLargeExplodeFX(mc.field_71446_o, (World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
                mc.field_71452_i.func_78873_a((EntityFX)entityfx);
            } else if (p_72726_1_.equals("fireworksSpark")) {
                entityfx = new EntityFireworkSparkFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_, mc.field_71452_i);
                mc.field_71452_i.func_78873_a((EntityFX)entityfx);
            }
            if (entityfx != null) {
                ClientProxy.applyThermalHotParticle(p_72726_1_, entityfx);
                return entityfx;
            }
            double d9 = 160.0;
            if (d6 * d6 + d7 * d7 + d8 * d8 > d9 * d9) {
                return null;
            }
            if (i > 1) {
                return null;
            }
            if (p_72726_1_.equals("flansmod.flare")) {
                entityfx = new EntityFlare((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.smokeShell")) {
                entityfx = new EntitySmokeShell((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.smokeShellMustard")) {
                entityfx = new EntitySmokeShellMustard((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.smokeShellChlorine")) {
                entityfx = new EntitySmokeShellChlorine((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.gunSmoke")) {
                entityfx = new EntitySmallSmoke((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.shipSmoke")) {
                entityfx = new EntityShipSmoke((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.blood")) {
                entityfx = new Entityblood((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.groundBlood")) {
                if (i > 1) {
                    return null;
                }
                entityfx = new EntityGroundBlood((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_);
            }
            if (p_72726_1_.equals("flansmod.overkill")) {
                entityfx = new EntityOverKill((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.FMNuke")) {
                entityfx = new EntityFMNuke((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.shipDeath")) {
                entityfx = new EntityshipDeath((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.tankDeath")) {
                entityfx = new EntitytankDeath((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.locked")) {
                entityfx = new EntityLocked((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.WaterSmoke")) {
                entityfx = new EntityWaterSmoke((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.WaterSmokeMini")) {
                entityfx = new EntityWaterSmokeMini((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.smoker")) {
                entityfx = new EntitySmokeGrenade((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.flasher")) {
                entityfx = new EntityAPSGrenade((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.flash")) {
                entityfx = new EntityFlash((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.smokeburst")) {
                entityfx = new EntitySmokeBurst((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.bigsmoke")) {
                entityfx = new EntityBigSmoke((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.debris1")) {
                entityfx = new EntityDebris1((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.fmflame")) {
                entityfx = new EntityFMFlame((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.fmtracer")) {
                entityfx = new EntityFMTracer((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.fmtracergreen")) {
                entityfx = new EntityFMTracerGreen((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.fmtracerred")) {
                entityfx = new EntityFMTracerRed((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.afterburn")) {
                entityfx = new EntityAfterburn((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.muzzleflash")) {
                entityfx = new EntityFMMuzzleFlash((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
                entityfx.func_70541_f(scale);
            }
            if (p_72726_1_.equals("flansmod.fmsmoke")) {
                entityfx = new EntityFMSmoke((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.NuFlash")) {
                entityfx = new EntityNuFlash((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.NuMuzzle")) {
                entityfx = new EntityNuMuzzle((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.TurretTest")) {
                entityfx = new EntityTurretTest((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.NuSpark")) {
                entityfx = new EntityNuSpark((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("flansmod.rocketexhaust")) {
                entityfx = new EntityRocketexhaust((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            }
            if (p_72726_1_.equals("bubble")) {
                entityfx = new EntityBubbleFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("suspended")) {
                entityfx = new EntitySuspendFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("depthsuspend")) {
                entityfx = new EntityAuraFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("townaura")) {
                entityfx = new EntityAuraFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("crit")) {
                entityfx = new EntityCritFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("magicCrit")) {
                entityfx = new EntityCritFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
                entityfx.func_70538_b(entityfx.func_70534_d() * 0.3f, entityfx.func_70542_f() * 0.8f, entityfx.func_70535_g());
                entityfx.func_94053_h();
            } else if (p_72726_1_.equals("smoke")) {
                entityfx = new EntitySmokeFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("mobSpell")) {
                entityfx = new EntitySpellParticleFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, 0.0, 0.0, 0.0);
                entityfx.func_70538_b((float)p_72726_8_, (float)p_72726_10_, (float)p_72726_12_);
            } else if (p_72726_1_.equals("mobSpellAmbient")) {
                entityfx = new EntitySpellParticleFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, 0.0, 0.0, 0.0);
                entityfx.func_82338_g(0.15f);
                entityfx.func_70538_b((float)p_72726_8_, (float)p_72726_10_, (float)p_72726_12_);
            } else if (p_72726_1_.equals("spell")) {
                entityfx = new EntitySpellParticleFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("instantSpell")) {
                entityfx = new EntitySpellParticleFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
                ((EntitySpellParticleFX)entityfx).func_70589_b(144);
            } else if (p_72726_1_.equals("witchMagic")) {
                entityfx = new EntitySpellParticleFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
                ((EntitySpellParticleFX)entityfx).func_70589_b(144);
                float f = theWorld.field_73012_v.nextFloat() * 0.5f + 0.35f;
                entityfx.func_70538_b(1.0f * f, 0.0f * f, 1.0f * f);
            } else if (p_72726_1_.equals("note")) {
                entityfx = new EntityNoteFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("portal")) {
                entityfx = new EntityPortalFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("enchantmenttable")) {
                entityfx = new EntityEnchantmentTableParticleFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("explode")) {
                entityfx = new EntityExplodeFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("flame")) {
                entityfx = new EntityFlameFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("lava")) {
                entityfx = new EntityLavaFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_);
            } else if (p_72726_1_.equals("footstep")) {
                entityfx = new EntityFootStepFX(mc.field_71446_o, (World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_);
            } else if (p_72726_1_.equals("splash")) {
                entityfx = new EntitySplashFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("wake")) {
                entityfx = new EntityFishWakeFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("largesmoke")) {
                entityfx = new EntitySmokeFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_, 2.5f);
            } else if (p_72726_1_.equals("cloud")) {
                entityfx = new EntityCloudFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("reddust")) {
                entityfx = new EntityReddustFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, (float)p_72726_8_, (float)p_72726_10_, (float)p_72726_12_);
            } else if (p_72726_1_.equals("snowballpoof")) {
                entityfx = new EntityBreakingFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, Items.field_151126_ay);
            } else if (p_72726_1_.equals("dripWater")) {
                entityfx = new EntityDropParticleFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, Material.field_151586_h);
            } else if (p_72726_1_.equals("dripLava")) {
                entityfx = new EntityDropParticleFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, Material.field_151587_i);
            } else if (p_72726_1_.equals("snowshovel")) {
                entityfx = new EntitySnowShovelFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("slime")) {
                entityfx = new EntityBreakingFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, Items.field_151123_aH);
            } else if (p_72726_1_.equals("heart")) {
                entityfx = new EntityHeartFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
            } else if (p_72726_1_.equals("angryVillager")) {
                entityfx = new EntityHeartFX((World)theWorld, p_72726_2_, p_72726_4_ + 0.5, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
                entityfx.func_70536_a(81);
                entityfx.func_70538_b(1.0f, 1.0f, 1.0f);
            } else if (p_72726_1_.equals("happyVillager")) {
                entityfx = new EntityAuraFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_);
                entityfx.func_70536_a(82);
                entityfx.func_70538_b(1.0f, 1.0f, 1.0f);
            } else if (p_72726_1_.startsWith("iconcrack_")) {
                String[] astring = p_72726_1_.split("_", 3);
                int j = Integer.parseInt(astring[1]);
                if (astring.length > 2) {
                    int k = Integer.parseInt(astring[2]);
                    entityfx = new EntityBreakingFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_, Item.func_150899_d((int)j), k);
                } else {
                    entityfx = new EntityBreakingFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_, Item.func_150899_d((int)j), 0);
                }
            } else if (p_72726_1_.startsWith("blockcrack_")) {
                String[] astring = p_72726_1_.split("_", 3);
                Block block = Block.func_149729_e((int)Integer.parseInt(astring[1]));
                int k = Integer.parseInt(astring[2]);
                entityfx = new EntityDiggingFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_, block, k).func_90019_g(k);
            } else if (p_72726_1_.startsWith("blockdust_")) {
                String[] astring = p_72726_1_.split("_", 3);
                Block block = Block.func_149729_e((int)Integer.parseInt(astring[1]));
                int k = Integer.parseInt(astring[2]);
                entityfx = new EntityBlockDustFX((World)theWorld, p_72726_2_, p_72726_4_, p_72726_6_, p_72726_8_, p_72726_10_, p_72726_12_, block, k).func_90019_g(k);
            }
            if (entityfx != null) {
                ClientProxy.applyThermalHotParticle(p_72726_1_, (EntityFX)entityfx);
                mc.field_71452_i.func_78873_a((EntityFX)entityfx);
            }
            return entityfx;
        }
        return null;
    }

    private static void applyThermalHotParticle(String particleName, EntityFX entityfx) {
        if (entityfx == null || !ClientProxy.isThermalHotParticle(particleName)) {
            return;
        }
        TRACKED_THERMAL_HOT_PARTICLES.add(entityfx);
        if (FlansModClient.isThermalVisionActive()) {
            entityfx.func_70538_b(1.0f, 0.0f, 1.0f);
        }
    }

    public static void refreshThermalHotParticles() {
        if (!FlansModClient.isThermalVisionActive()) {
            return;
        }
        for (EntityFX particle : TRACKED_THERMAL_HOT_PARTICLES) {
            if (particle == null || particle.field_70128_L || particle instanceof EntityNuFlash) continue;
            particle.func_70538_b(1.0f, 0.0f, 1.0f);
        }
    }

    private static boolean isThermalHotParticle(String particleName) {
        if ("flansmod.NuFlash".equalsIgnoreCase(particleName)) {
            return false;
        }
        if (THERMAL_HOT_PARTICLES.contains(particleName)) {
            return true;
        }
        String lowerParticleName = particleName.toLowerCase(Locale.ENGLISH);
        for (String keyword : THERMAL_HOT_PARTICLE_KEYWORDS) {
            if (!lowerParticleName.contains(keyword)) continue;
            return true;
        }
        return false;
    }

    public static void addThermalHotParticles(String[] particleNames) {
        for (String particleName : particleNames) {
            if (particleName == null || particleName.trim().length() <= 0) continue;
            THERMAL_HOT_PARTICLES.add(particleName.trim());
        }
    }

    @Override
    public float getMouseSensitivity() {
        return Minecraft.func_71410_x().field_71474_y.field_74341_c;
    }
}

