/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bariss26.remastered.alet.BarisTechTreeHandler
 *  cpw.mods.fml.client.event.ConfigChangedEvent$OnConfigChangedEvent
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.common.Mod
 *  cpw.mods.fml.common.Mod$EventHandler
 *  cpw.mods.fml.common.Mod$Instance
 *  cpw.mods.fml.common.SidedProxy
 *  cpw.mods.fml.common.event.FMLInitializationEvent
 *  cpw.mods.fml.common.event.FMLInterModComms$IMCEvent
 *  cpw.mods.fml.common.event.FMLPostInitializationEvent
 *  cpw.mods.fml.common.event.FMLPreInitializationEvent
 *  cpw.mods.fml.common.event.FMLServerStartedEvent
 *  cpw.mods.fml.common.event.FMLServerStoppedEvent
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.network.IGuiHandler
 *  cpw.mods.fml.common.network.NetworkRegistry
 *  cpw.mods.fml.common.registry.EntityRegistry
 *  cpw.mods.fml.common.registry.GameRegistry
 *  cpw.mods.fml.relauncher.Side
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.command.CommandHandler
 *  net.minecraft.command.ICommand
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.monster.EntitySkeleton
 *  net.minecraft.entity.monster.EntityZombie
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.server.MinecraftServer
 *  net.minecraftforge.common.ForgeChunkManager
 *  net.minecraftforge.common.ForgeChunkManager$LoadingCallback
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.common.config.ConfigCategory
 *  net.minecraftforge.common.config.Configuration
 *  net.minecraftforge.common.config.Property
 *  net.minecraftforge.event.entity.item.ItemTossEvent
 *  net.minecraftforge.event.entity.living.LivingSpawnEvent$CheckSpawn
 *  net.minecraftforge.event.entity.player.PlayerDropsEvent
 */
package com.flansmod.common;

import bariss26.remastered.alet.BarisTechTreeHandler;
import com.flansmod.client.AimType;
import com.flansmod.client.ClientProxy;
import com.flansmod.client.FlanMouseButton;
import com.flansmod.client.FlansModClient;
import com.flansmod.client.model.GunAnimations;
import com.flansmod.client.ping.RenderPingHandler;
import com.flansmod.common.BlockFlansWorkbench;
import com.flansmod.common.CommonGuiHandler;
import com.flansmod.common.CommonProxy;
import com.flansmod.common.CommonTickHandler;
import com.flansmod.common.CreativeTabFlan;
import com.flansmod.common.FlansHooks;
import com.flansmod.common.ItemBlockManyNames;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.driveables.EntityDriveableWreck;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntityRemoteDronePlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EntityWheel;
import com.flansmod.common.driveables.ItemPlane;
import com.flansmod.common.driveables.ItemVehicle;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.driveables.RemoteDroneChunkManager;
import com.flansmod.common.driveables.VehicleType;
import com.flansmod.common.driveables.mechas.EntityMecha;
import com.flansmod.common.driveables.mechas.ItemMecha;
import com.flansmod.common.driveables.mechas.ItemMechaAddon;
import com.flansmod.common.driveables.mechas.MechaItemType;
import com.flansmod.common.driveables.mechas.MechaType;
import com.flansmod.common.entity.EntityFlansBot;
import com.flansmod.common.entity.EntityPlaneTarget;
import com.flansmod.common.entity.FlansBotType;
import com.flansmod.common.entity.ItemFlansBot;
import com.flansmod.common.eventhandlers.PlayerDeathEventListener;
import com.flansmod.common.eventhandlers.PlayerLoginEventListener;
import com.flansmod.common.eventhandlers.ServerTickEvent;
import com.flansmod.common.guns.AAGunType;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.BulletType;
import com.flansmod.common.guns.EntityAAGun;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.guns.EntityGrenade;
import com.flansmod.common.guns.EntityGuidanceWire;
import com.flansmod.common.guns.EntityMG;
import com.flansmod.common.guns.GrenadeType;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemAAGun;
import com.flansmod.common.guns.ItemAttachment;
import com.flansmod.common.guns.ItemBullet;
import com.flansmod.common.guns.ItemGrenade;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.ProjectileChunkManager;
import com.flansmod.common.guns.boxes.BlockGunBox;
import com.flansmod.common.guns.boxes.GunBoxType;
import com.flansmod.common.network.PacketHandler;
import com.flansmod.common.paintjob.BlockPaintjobTable;
import com.flansmod.common.paintjob.TileEntityPaintjobTable;
import com.flansmod.common.parts.ItemPart;
import com.flansmod.common.parts.PartType;
import com.flansmod.common.sync.Sync;
import com.flansmod.common.sync.SyncEventHandler;
import com.flansmod.common.teams.ArmourBoxType;
import com.flansmod.common.teams.ArmourType;
import com.flansmod.common.teams.BlockArmourBox;
import com.flansmod.common.teams.BlockSpawner;
import com.flansmod.common.teams.ChunkLoadingHandler;
import com.flansmod.common.teams.CommandPlaneTarget;
import com.flansmod.common.teams.CommandRanks;
import com.flansmod.common.teams.CommandTeams;
import com.flansmod.common.teams.EntityFlag;
import com.flansmod.common.teams.EntityFlagpole;
import com.flansmod.common.teams.EntityGunItem;
import com.flansmod.common.teams.EntityTeamItem;
import com.flansmod.common.teams.ItemFlagpole;
import com.flansmod.common.teams.ItemOpStick;
import com.flansmod.common.teams.ItemTeamArmour;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.teams.TileEntitySpawner;
import com.flansmod.common.teams.capturepoint.BlockCapturePoint;
import com.flansmod.common.teams.capturepoint.TileEntityCapturePoint;
import com.flansmod.common.tools.EntityParachute;
import com.flansmod.common.tools.ItemTool;
import com.flansmod.common.tools.ToolType;
import com.flansmod.common.types.EnumType;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.types.TypeFile;
import cpw.mods.fml.client.event.ConfigChangedEvent;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLInterModComms;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartedEvent;
import cpw.mods.fml.common.event.FMLServerStoppedEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.network.IGuiHandler;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.command.CommandHandler;
import net.minecraft.command.ICommand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.common.ForgeChunkManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.event.entity.player.PlayerDropsEvent;

@Mod(modid="flansmod", name="Flan's Mod LabJac Edition", version="LabJac Mod Mark 20 - TACZ hitreg experimental 5", acceptableRemoteVersions="[LabJac Mod Mark 20 - TACZ hitreg experimental 5]", guiFactory="com.flansmod.client.gui.config.ModGuiFactory")
public class FlansMod {
    public static boolean DEBUG = false;
    public static Configuration configFile;
    public static final String MODID = "flansmod";
    public static final String VERSION = "LabJac Mod Mark 20 - TACZ hitreg experimental 5";
    @Mod.Instance(value="flansmod")
    public static FlansMod INSTANCE;
    public static int generalConfigInteger;
    public static String generalConfigString;
    public static boolean printDebugLog;
    public static boolean printStackTrace;
    public static int noticeSpawnKillTime;
    public static boolean enableKillMessages;
    public static boolean gunCarryLimitEnable;
    public static int gunCarryLimit;
    public static int armorDurability;
    public static boolean showHitMarker;
    public static boolean armsEnable;
    public static boolean firstPersonBodyEnable;
    public static boolean casingEnable;
    public static boolean hitCrossHairEnable;
    public static boolean hdHitCrosshair;
    public static boolean bulletGuiEnable;
    public static boolean fancyBulletGui;
    public static float[] hitCrossHairColor;
    public static boolean addGunpowderRecipe;
    public static boolean addAllPaintjobsToCreative;
    public static int teamsConfigInteger;
    public static String teamsConfigString;
    public static boolean teamsConfigBoolean;
    @SidedProxy(clientSide="com.flansmod.client.ClientProxy", serverSide="com.flansmod.common.CommonProxy")
    public static CommonProxy proxy;
    public static int ticker;
    public static long lastTime;
    public static File flanDir;
    public static final float soundRange = 50.0f;
    public static float driveableUpdateRange;
    public static boolean enableProjectileChunkLoading;
    public static int maxProjectileTicketsPerDimension;
    public static int maxProjectileTicketsServer;
    public static int maxProjectileTicketsPerPlayer;
    public static int projectileForcedChunksPerProjectile;
    public static int projectileChunkLoadingTicks;
    public static int projectileChunkLoadingDistance;
    public static int optimizationFpsFloor;
    public static int bulletTrackingRange;
    public static boolean enableVehiclePerformanceDiagnostics;
    public static int vehicleDiagnosticsIntervalSeconds;
    public static boolean writeVehicleDiagnosticsCsv;
    public static boolean enableDriveableWrecks;
    public static boolean enableClientProjectileRenderGovernor;
    public static int clientProjectileCullFps;
    public static int clientProjectileEmergencyFps;
    public static boolean enableLowFpsFancyTrackBatching;
    public static int clientFancyTrackBatchFps;
    public static int clientFancyTrackResumeFps;
    public static volatile boolean clientFancyTrackAnimationFrozen;
    public static float clientFancyTrackDetailDistance;
    public static boolean modernSuppressionBulletCrack;
    public static final int numPlayerSnapshots = 20;
    public static boolean kickNonMatchingHashes;
    public static boolean showDistanceInKillMessage;
    public static int armourSpawnRate;
    public static Team spectators;
    public static final PacketHandler packetHandler;
    public static final PlayerHandler playerHandler;
    public static final TeamsManager teamsManager;
    public static final CommonTickHandler tickHandler;
    public static FlansHooks hooks;
    public static boolean isInFlash;
    public static int flashTime;
    public static BlockFlansWorkbench workbench;
    public static BlockPaintjobTable paintjobTable;
    public static BlockSpawner spawner;
    public static BlockCapturePoint capturePoint;
    public static ItemOpStick opStick;
    public static ItemFlagpole flag;
    public static Item crosshairsymbol;
    public static ArrayList<BlockGunBox> gunBoxBlocks;
    public static ArrayList<ItemBullet> bulletItems;
    public static ArrayList<ItemGun> gunItems;
    public static ArrayList<ItemAttachment> attachmentItems;
    public static ArrayList<ItemPart> partItems;
    public static ArrayList<ItemPlane> planeItems;
    public static ArrayList<ItemVehicle> vehicleItems;
    public static ArrayList<ItemMechaAddon> mechaToolItems;
    public static ArrayList<ItemMecha> mechaItems;
    public static ArrayList<ItemAAGun> aaGunItems;
    public static ArrayList<ItemGrenade> grenadeItems;
    public static ArrayList<ItemTool> toolItems;
    public static ArrayList<ItemTeamArmour> armourItems;
    public static ArrayList<BlockArmourBox> armourBoxBlocks;
    public static ArrayList<ItemFlansBot> botItems;
    public static CreativeTabFlan tabFlanGuns;
    public static CreativeTabFlan tabFlanDriveables;
    public static CreativeTabFlan tabFlanParts;
    public static CreativeTabFlan tabFlanTeams;
    public static CreativeTabFlan tabFlanMechas;
    public static HashMap<EntityLivingBase, GunAnimations> gunAnimationsRight;
    public static HashMap<EntityLivingBase, GunAnimations> gunAnimationsLeft;
    public static boolean debugMode;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        FlansMod.log("Preinitialising Flan's mod.");
        configFile = new Configuration(event.getSuggestedConfigurationFile());
        FlansMod.syncConfig(event.getSide());
        flanDir = new File(event.getModConfigurationDirectory().getParentFile(), "/Flan/");
        if (!flanDir.exists()) {
            FlansMod.log("Flan folder not found. Creating empty folder.");
            FlansMod.log("You should get some content packs and put them in the Flan folder.");
            flanDir.mkdirs();
            flanDir.mkdir();
        }
        workbench = (BlockFlansWorkbench)new BlockFlansWorkbench(1, 0).func_149663_c("flansWorkbench").func_149658_d("flansWorkbench");
        GameRegistry.registerBlock((Block)workbench, ItemBlockManyNames.class, (String)"flansWorkbench");
        GameRegistry.addRecipe((ItemStack)new ItemStack((Block)workbench, 1, 0), (Object[])new Object[]{"BBB", "III", "III", Character.valueOf('B'), Items.field_151054_z, Character.valueOf('I'), Items.field_151042_j});
        GameRegistry.addRecipe((ItemStack)new ItemStack((Block)workbench, 1, 1), (Object[])new Object[]{"ICI", "III", Character.valueOf('C'), Items.field_151066_bu, Character.valueOf('I'), Items.field_151042_j});
        opStick = new ItemOpStick();
        GameRegistry.registerItem((Item)opStick, (String)"opStick", (String)MODID);
        crosshairsymbol = new Item().func_77655_b("crosshairsymbol").func_111206_d("FlansMod:crosshairsymbol");
        GameRegistry.registerItem((Item)crosshairsymbol, (String)"crosshairsymbol", (String)MODID);
        flag = (ItemFlagpole)new ItemFlagpole().func_77655_b("flagpole");
        GameRegistry.registerItem((Item)flag, (String)"flagpole", (String)MODID);
        spawner = (BlockSpawner)new BlockSpawner(Material.field_151573_f).func_149663_c("teamsSpawner").func_149722_s().func_149752_b(1000000.0f);
        GameRegistry.registerBlock((Block)spawner, ItemBlockManyNames.class, (String)"teamsSpawner");
        GameRegistry.registerTileEntity(TileEntitySpawner.class, (String)"teamsSpawner");
        capturePoint = (BlockCapturePoint)new BlockCapturePoint(Material.field_151574_g).func_149711_c(2.5f).func_149752_b(6000.0f).func_149663_c("capturePoint").func_149658_d("flansmod:capturePointIcon");
        GameRegistry.registerBlock((Block)capturePoint, (String)"capturePoint");
        GameRegistry.registerTileEntity(TileEntityCapturePoint.class, (String)"flansmodCapturePoint");
        paintjobTable = new BlockPaintjobTable();
        GameRegistry.registerBlock((Block)paintjobTable, (String)"paintjobTable");
        GameRegistry.registerTileEntity(TileEntityPaintjobTable.class, (String)MODID);
        proxy.registerRenderers();
        this.readContentPacks(event);
        if (gunItems.size() >= 1) {
            MinecraftForge.EVENT_BUS.register((Object)gunItems.get(0));
        }
        proxy.load();
        proxy.forceReload();
        FlansMod.log("Preinitializing complete.");
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        FlansMod.log("Initialising Flan's Mod.");
        int id = EntityRegistry.findGlobalUniqueEntityId();
        packetHandler.initialise();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)new CommonGuiHandler());
        for (InfoType type : InfoType.infoTypes) {
            type.addRecipe();
        }
        if (addGunpowderRecipe) {
            ItemStack charcoal = new ItemStack(Items.field_151044_h, 1, 1);
            GameRegistry.addShapelessRecipe((ItemStack)new ItemStack(Items.field_151016_H), (Object[])new Object[]{charcoal, charcoal, charcoal, new ItemStack(Items.field_151114_aO)});
        }
        FlansMod.log("Loaded recipes.");
        EntityRegistry.registerGlobalEntityID(EntityFlagpole.class, (String)"Flagpole", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityFlagpole.class, (String)"Flagpole", (int)93, (Object)this, (int)40, (int)5, (boolean)true);
        EntityRegistry.registerGlobalEntityID(EntityFlag.class, (String)"Flag", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityFlag.class, (String)"Flag", (int)94, (Object)this, (int)40, (int)5, (boolean)true);
        EntityRegistry.registerGlobalEntityID(EntityTeamItem.class, (String)"TeamsItem", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityTeamItem.class, (String)"TeamsItem", (int)97, (Object)this, (int)100, (int)10000, (boolean)true);
        EntityRegistry.registerGlobalEntityID(EntityGunItem.class, (String)"GunItem", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityGunItem.class, (String)"GunItem", (int)98, (Object)this, (int)100, (int)20, (boolean)true);
        EntityRegistry.registerGlobalEntityID(EntityFlansBot.class, (String)"Survivor", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityFlansBot.class, (String)"Survivor", (int)104, (Object)this, (int)160, (int)1, (boolean)true);
        EntityRegistry.registerGlobalEntityID(EntityPlaneTarget.class, (String)"PlaneTarget", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityPlaneTarget.class, (String)"PlaneTarget", (int)108, (Object)this, (int)4096, (int)1, (boolean)true);
        EntityRegistry.registerGlobalEntityID(EntityPlane.class, (String)"Plane", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityPlane.class, (String)"Plane", (int)90, (Object)this, (int)256, (int)5, (boolean)true);
        EntityRegistry.registerGlobalEntityID(EntityRemoteDronePlane.class, (String)"RemoteDronePlane", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityRemoteDronePlane.class, (String)"RemoteDronePlane", (int)105, (Object)this, (int)4096, (int)1, (boolean)false);
        EntityRegistry.registerGlobalEntityID(EntityVehicle.class, (String)"Vehicle", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityVehicle.class, (String)"Vehicle", (int)95, (Object)this, (int)256, (int)10, (boolean)true);
        EntityRegistry.registerGlobalEntityID(EntityDriveableWreck.class, (String)"DriveableWreck", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityDriveableWreck.class, (String)"DriveableWreck", (int)107, (Object)this, (int)256, (int)20, (boolean)true);
        EntityRegistry.registerGlobalEntityID(EntitySeat.class, (String)"Seat", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntitySeat.class, (String)"Seat", (int)99, (Object)this, (int)256, (int)10, (boolean)true);
        EntityRegistry.registerGlobalEntityID(EntityWheel.class, (String)"Wheel", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityWheel.class, (String)"Wheel", (int)103, (Object)this, (int)64, (int)10, (boolean)true);
        EntityRegistry.registerGlobalEntityID(EntityParachute.class, (String)"Parachute", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityParachute.class, (String)"Parachute", (int)256, (Object)this, (int)256, (int)20, (boolean)false);
        EntityRegistry.registerGlobalEntityID(EntityMecha.class, (String)"Mecha", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityMecha.class, (String)"Mecha", (int)102, (Object)this, (int)256, (int)20, (boolean)false);
        EntityRegistry.registerGlobalEntityID(EntityBullet.class, (String)"Bullet", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityBullet.class, (String)"Bullet", (int)96, (Object)this, (int)bulletTrackingRange, (int)20, (boolean)false);
        EntityRegistry.registerGlobalEntityID(EntityGuidanceWire.class, (String)"GuidanceWire", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityGuidanceWire.class, (String)"GuidanceWire", (int)106, (Object)this, (int)Math.max(2048, bulletTrackingRange), (int)1, (boolean)false);
        EntityRegistry.registerGlobalEntityID(EntityGrenade.class, (String)"Grenade", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityGrenade.class, (String)"Grenade", (int)100, (Object)this, (int)256, (int)20, (boolean)true);
        EntityRegistry.registerGlobalEntityID(EntityMG.class, (String)"MG", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityMG.class, (String)"MG", (int)91, (Object)this, (int)128, (int)5, (boolean)true);
        EntityRegistry.registerGlobalEntityID(EntityAAGun.class, (String)"AAGun", (int)EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerModEntity(EntityAAGun.class, (String)"AAGun", (int)92, (Object)this, (int)128, (int)500, (boolean)false);
        ForgeChunkManager.setForcedChunkLoadingCallback((Object)this, (ForgeChunkManager.LoadingCallback)new ChunkLoadingHandler());
        MinecraftForge.EVENT_BUS.register((Object)ProjectileChunkManager.INSTANCE);
        MinecraftForge.EVENT_BUS.register((Object)RemoteDroneChunkManager.INSTANCE);
        FMLCommonHandler.instance().bus().register((Object)INSTANCE);
        new PlayerDeathEventListener();
        new PlayerLoginEventListener();
        new ServerTickEvent();
        FlansMod.log("Loading complete.");
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        packetHandler.postInitialise();
        hooks.hook();
        FMLCommonHandler.instance().bus().register((Object)new SyncEventHandler());
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
            MinecraftForge.EVENT_BUS.register((Object)new RenderPingHandler());
        }
    }

    @Mod.EventHandler
    public void imcCallback(FMLInterModComms.IMCEvent event) {
        BarisTechTreeHandler._messageReceived((FMLInterModComms.IMCEvent)event);
    }

    @SubscribeEvent
    public void playerDrops(PlayerDropsEvent event) {
        for (int i = event.drops.size() - 1; i >= 0; --i) {
            EntityItem ent = (EntityItem)event.drops.get(i);
            InfoType type = InfoType.getType(ent.func_92059_d());
            if (type == null || type.canDrop) continue;
            event.drops.remove(i);
        }
    }

    @SubscribeEvent
    public void playerDrops(ItemTossEvent event) {
        InfoType type = InfoType.getType(event.entityItem.func_92059_d());
        if (type != null && !type.canDrop) {
            event.setCanceled(true);
        }
    }

    @Mod.EventHandler
    public void registerCommand(FMLServerStartedEvent e) {
        CommandHandler handler = (CommandHandler)FMLCommonHandler.instance().getSidedDelegate().getServer().func_71187_D();
        handler.func_71560_a((ICommand)new CommandTeams());
        handler.func_71560_a((ICommand)new CommandRanks());
        handler.func_71560_a((ICommand)new CommandPlaneTarget());
    }

    @Mod.EventHandler
    public void serverStopped(FMLServerStoppedEvent event) {
        ProjectileChunkManager.INSTANCE.releaseAll();
    }

    @SubscribeEvent
    public void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent eventArgs) {
        if (eventArgs.modID.equals(MODID)) {
            FlansMod.syncConfig();
        }
    }

    @SubscribeEvent
    public void onLivingSpecialSpawn(LivingSpawnEvent.CheckSpawn event) {
        int chance = event.world.field_73012_v.nextInt(101);
        if (chance < armourSpawnRate && (event.entityLiving instanceof EntityZombie || event.entityLiving instanceof EntitySkeleton)) {
            if (event.world.field_73012_v.nextBoolean() && ArmourType.armours.size() > 0) {
                ArmourType armour = ArmourType.armours.get(event.world.field_73012_v.nextInt(ArmourType.armours.size()));
                if (armour != null && armour.type != 2) {
                    event.entityLiving.func_70062_b(armour.type + 1, new ItemStack(armour.item));
                }
            } else if (Team.teams.size() > 0) {
                Team team = Team.teams.get(event.world.field_73012_v.nextInt(Team.teams.size()));
                if (team.hat != null) {
                    event.entityLiving.func_70062_b(1, team.hat.func_77946_l());
                }
                if (team.chest != null) {
                    event.entityLiving.func_70062_b(2, team.chest.func_77946_l());
                }
                if (team.shoes != null) {
                    event.entityLiving.func_70062_b(4, team.shoes.func_77946_l());
                }
            }
        }
    }

    private static void getTypeFiles(List<File> contentPacks) {
        for (File contentPack : contentPacks) {
            if (contentPack.isDirectory()) {
                for (EnumType typeToCheckFor : EnumType.values()) {
                    File typesDir = new File(contentPack, "/" + typeToCheckFor.folderName + "/");
                    if (!typesDir.exists()) continue;
                    for (File file : typesDir.listFiles()) {
                        try (BufferedReader reader = new BufferedReader(new InputStreamReader((InputStream)new FileInputStream(file), StandardCharsets.UTF_8));){
                            String[] splitName = file.getName().split("/");
                            TypeFile typeFile = new TypeFile(typeToCheckFor, splitName[splitName.length - 1].split("\\.")[0], contentPack.getName());
                            while (true) {
                                String line = null;
                                try {
                                    line = reader.readLine();
                                }
                                catch (Exception e) {
                                    break;
                                }
                                if (line == null) break;
                                typeFile.lines.add(line);
                            }
                            reader.close();
                        }
                        catch (FileNotFoundException e) {
                            e.printStackTrace();
                        }
                        catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
                continue;
            }
            try {
                ZipFile zip = new ZipFile(contentPack);
                Throwable throwable = null;
                try {
                    ZipInputStream zipStream = new ZipInputStream(new FileInputStream(contentPack));
                    Throwable throwable2 = null;
                    try {
                        BufferedReader reader = new BufferedReader(new InputStreamReader((InputStream)zipStream, StandardCharsets.UTF_8));
                        Object object = null;
                        try {
                            ZipEntry zipEntry = zipStream.getNextEntry();
                            block49: do {
                                if ((zipEntry = zipStream.getNextEntry()) == null) continue;
                                TypeFile typeFile = null;
                                for (EnumType type : EnumType.values()) {
                                    if (!zipEntry.getName().startsWith(type.folderName + "/") || zipEntry.getName().split(type.folderName + "/").length <= 1 || zipEntry.getName().split(type.folderName + "/")[1].length() <= 0) continue;
                                    String[] splitName = zipEntry.getName().split("/");
                                    typeFile = new TypeFile(type, splitName[splitName.length - 1].split("\\.")[0], contentPack.getName());
                                }
                                if (typeFile == null) continue;
                                while (true) {
                                    String string;
                                    Object var11_26 = null;
                                    try {
                                        string = reader.readLine();
                                    }
                                    catch (Exception e2) {
                                        continue block49;
                                    }
                                    if (string == null) continue block49;
                                    typeFile.lines.add(string);
                                }
                            } while (zipEntry != null);
                            reader.close();
                            zip.close();
                            zipStream.close();
                        }
                        catch (Throwable throwable3) {
                            object = throwable3;
                            throw throwable3;
                        }
                        finally {
                            if (reader == null) continue;
                            if (object != null) {
                                try {
                                    reader.close();
                                }
                                catch (Throwable throwable4) {
                                    ((Throwable)object).addSuppressed(throwable4);
                                }
                                continue;
                            }
                            reader.close();
                        }
                    }
                    catch (Throwable throwable5) {
                        throwable2 = throwable5;
                        throw throwable5;
                    }
                    finally {
                        if (zipStream == null) continue;
                        if (throwable2 != null) {
                            try {
                                zipStream.close();
                            }
                            catch (Throwable throwable6) {
                                throwable2.addSuppressed(throwable6);
                            }
                            continue;
                        }
                        zipStream.close();
                    }
                }
                catch (Throwable throwable7) {
                    throwable = throwable7;
                    throw throwable7;
                }
                finally {
                    if (zip == null) continue;
                    if (throwable != null) {
                        try {
                            zip.close();
                        }
                        catch (Throwable throwable8) {
                            throwable.addSuppressed(throwable8);
                        }
                        continue;
                    }
                    zip.close();
                }
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void readContentPacks(FMLPreInitializationEvent event) {
        Method method;
        ClassLoader classloader;
        block27: {
            classloader = MinecraftServer.class.getClassLoader();
            method = null;
            try {
                method = URLClassLoader.class.getDeclaredMethod("addURL", URL.class);
                method.setAccessible(true);
            }
            catch (Exception e) {
                FlansMod.log("Failed to get class loader. All content loading will now fail.");
                if (!printStackTrace) break block27;
                e.printStackTrace();
            }
        }
        List<File> contentPacks = proxy.getContentList(method, classloader);
        if (!event.getSide().equals((Object)Side.CLIENT)) {
            // empty if block
        }
        FlansMod.getTypeFiles(contentPacks);
        for (EnumType type : EnumType.values()) {
            Class<? extends InfoType> typeClass = type.getTypeClass();
            for (TypeFile typeFile : TypeFile.files.get((Object)type)) {
                try {
                    InfoType infoType = typeClass.getConstructor(TypeFile.class).newInstance(typeFile);
                    infoType.read(typeFile);
                    switch (type) {
                        case bullet: {
                            bulletItems.add((ItemBullet)new ItemBullet((BulletType)infoType).func_77655_b(infoType.shortName));
                            break;
                        }
                        case attachment: {
                            attachmentItems.add((ItemAttachment)new ItemAttachment((AttachmentType)infoType).func_77655_b(infoType.shortName));
                            break;
                        }
                        case gun: {
                            gunItems.add((ItemGun)new ItemGun((GunType)infoType).func_77655_b(infoType.shortName));
                            break;
                        }
                        case grenade: {
                            grenadeItems.add((ItemGrenade)new ItemGrenade((GrenadeType)infoType).func_77655_b(infoType.shortName));
                            break;
                        }
                        case part: {
                            partItems.add((ItemPart)new ItemPart((PartType)infoType).func_77655_b(infoType.shortName));
                            break;
                        }
                        case plane: {
                            planeItems.add((ItemPlane)new ItemPlane((PlaneType)infoType).func_77655_b(infoType.shortName));
                            break;
                        }
                        case vehicle: {
                            vehicleItems.add((ItemVehicle)new ItemVehicle((VehicleType)infoType).func_77655_b(infoType.shortName));
                            break;
                        }
                        case aa: {
                            aaGunItems.add((ItemAAGun)new ItemAAGun((AAGunType)infoType).func_77655_b(infoType.shortName));
                            break;
                        }
                        case mechaItem: {
                            mechaToolItems.add((ItemMechaAddon)new ItemMechaAddon((MechaItemType)infoType).func_77655_b(infoType.shortName));
                            break;
                        }
                        case mecha: {
                            mechaItems.add((ItemMecha)new ItemMecha((MechaType)infoType).func_77655_b(infoType.shortName));
                            break;
                        }
                        case tool: {
                            toolItems.add((ItemTool)new ItemTool((ToolType)infoType).func_77655_b(infoType.shortName));
                            break;
                        }
                        case box: {
                            gunBoxBlocks.add((BlockGunBox)new BlockGunBox((GunBoxType)infoType).func_149663_c(infoType.shortName));
                            break;
                        }
                        case armour: {
                            armourItems.add((ItemTeamArmour)new ItemTeamArmour((ArmourType)infoType).func_77655_b(infoType.shortName));
                            break;
                        }
                        case armourBox: {
                            armourBoxBlocks.add((BlockArmourBox)new BlockArmourBox((ArmourBoxType)infoType).func_149663_c(infoType.shortName));
                            break;
                        }
                        case bot: {
                            botItems.add((ItemFlansBot)new ItemFlansBot((FlansBotType)infoType).func_77655_b(infoType.shortName));
                            break;
                        }
                        case planeTarget: {
                            break;
                        }
                        case playerClass: {
                            break;
                        }
                        case team: {
                            break;
                        }
                        default: {
                            FlansMod.log("Unrecognised type for " + infoType.shortName);
                        }
                    }
                    Sync.addHash(typeFile.lines.toString(), infoType.shortName);
                }
                catch (Exception e) {
                    FlansMod.log("Failed to add " + type.name() + " : " + typeFile.name);
                    if (!printStackTrace) continue;
                    e.printStackTrace();
                }
            }
            TypeFile.files.get((Object)type).clear();
            TypeFile.files.get((Object)type).trimToSize();
            FlansMod.log("Loaded " + type.name() + ".");
        }
        Sync.getUnifiedHash();
        FlansMod.log("Client Hash: " + Sync.getUnifiedHash());
        Team.spectators = spectators;
    }

    public static PacketHandler getPacketHandler() {
        return packetHandler;
    }

    public static void syncConfig() {
        printDebugLog = configFile.getBoolean("Print Debug Log", "Teams/advanced settings", printDebugLog, "");
        printStackTrace = configFile.getBoolean("Print Stack Trace", "Teams/advanced settings", printStackTrace, "");
        noticeSpawnKillTime = configFile.getInt("NoticeSpawnKillTime", "Teams/advanced settings", 10, 0, 600, "Min(default=10)");
        enableKillMessages = configFile.getBoolean("enableKillMessages", "Gameplay Settings (synced)", enableKillMessages, "Enable killMessage display");
        kickNonMatchingHashes = configFile.getBoolean("KickNonMatchingHashes", "Gameplay Settings (synced)", kickNonMatchingHashes, "Wether to kick clients connected to a dedicated server with non-identical packs.");
        showDistanceInKillMessage = configFile.getBoolean("ShowDistanceInKillMessage", "Gameplay Settings (synced)", showDistanceInKillMessage, "List distance between killer and killed in kill message.");
        driveableUpdateRange = configFile.getFloat("Driveable update range", "Gameplay Settings (synced)", driveableUpdateRange, 0.0f, 1000.0f, "Range in blocks for vehicles and planes to be updated.");
        enableDriveableWrecks = configFile.getBoolean("Enable Driveable Wrecks", "Gameplay Settings (synced)", enableDriveableWrecks, "Global server-side switch for destroyed driveable wreck entities. If false, LeaveWreck in vehicle configs is ignored.");
        FlansMod.loadProjectileChunkConfig();
        TeamsManager.bulletSnapshotMax = configFile.getInt("Bullet maximum rewind (ms)", "Gameplay Settings (synced)", 250, 0, 500, "Server-side maximum player hitbox history rewind. Bounds compensation for high ping.");
        addGunpowderRecipe = configFile.getBoolean("Gunpowder Recipe", "Gameplay Settings (synced)", addGunpowderRecipe, "Whether or not to add the extra gunpowder recipe (3 charcoal + 1 lightstone)");
        armourSpawnRate = configFile.getInt("ArmourSpawnRate", "Gameplay Settings (synced)", 20, 0, 100, "The rate of Zombie or Skeleton to spawn equipped with armor. [0=0%, 100=100%]");
        gunCarryLimitEnable = configFile.getBoolean("gunCarryLimitEnable", "Gameplay Settings (synced)", gunCarryLimitEnable, "Enable a soft limit to hotbar weapons, applies slowness++ when >= limit");
        gunCarryLimit = configFile.getInt("gunCarryLimit", "Gameplay Settings (synced)", 3, 2, 9, "Set the soft carry limit for guns(2-9)");
        bulletGuiEnable = configFile.getBoolean("Enable bullet HUD", "Gameplay Settings (synced)", bulletGuiEnable, "Enable bullet gui default=true");
        hitCrossHairEnable = configFile.getBoolean("Enable hitmarkers", "Gameplay Settings (synced)", hitCrossHairEnable, "");
        showHitMarker = configFile.getBoolean("Enable Hit Marker", "general", showHitMarker, "Enable hit marker rendering - WARNING! This setting only works if the server-side hitCrossHairEnable is set to true!");
        armsEnable = configFile.getBoolean("Enable Arms", "general", armsEnable, "Enable arms rendering default=true");
        firstPersonBodyEnable = configFile.getBoolean("Enable First Person Body", "general", firstPersonBodyEnable, "Render the local player's body in first person. Client-side only.");
        casingEnable = configFile.getBoolean("Enable casings", "general", casingEnable, "Enable bullet casing ejections default=true");
        fancyBulletGui = configFile.getBoolean("Enable fancy bullet HUD", "general", fancyBulletGui, "Enable fancy bullet gui");
        modernSuppressionBulletCrack = configFile.getBoolean("Modern Suppression Bullet Crack", "general", modernSuppressionBulletCrack, "Play configured bullet flyby sounds in modern suppression mode.");
        addAllPaintjobsToCreative = configFile.getBoolean("Add All Paintjobs To Creative", "general", addAllPaintjobsToCreative, "Whether to list all available paintjobs in the Creative menu");
        hdHitCrosshair = configFile.getBoolean("Enable HD hit marker", "general", hdHitCrosshair, "");
        for (int i = 0; i < hitCrossHairColor.length; ++i) {
            String[] COLOR = new String[]{"Alpha", "Red", "Green", "Blue"};
            FlansMod.hitCrossHairColor[i] = configFile.getFloat("HitCrossHairColor" + COLOR[i], "general", hitCrossHairColor[i], 0.0f, 1.0f, "Hit cross hair color " + COLOR[i] + "(default=1.0)");
        }
        if (configFile.hasChanged()) {
            configFile.save();
        }
    }

    public static void syncConfig(Side side) {
        printDebugLog = configFile.getBoolean("Print Debug Log", "Teams/advanced settings", printDebugLog, "");
        printStackTrace = configFile.getBoolean("Print Stack Trace", "Teams/advanced settings", printStackTrace, "");
        noticeSpawnKillTime = configFile.getInt("NoticeSpawnKillTime", "Teams/advanced settings", 10, 0, 600, "Min(default=10)");
        enableKillMessages = configFile.getBoolean("enableKillMessages", "Gameplay Settings (synced)", enableKillMessages, "Enable killMessage display");
        kickNonMatchingHashes = configFile.getBoolean("KickNonMatchingHashes", "Gameplay Settings (synced)", kickNonMatchingHashes, "Wether to kick clients connected to a dedicated server with non-identical packs.");
        showDistanceInKillMessage = configFile.getBoolean("ShowDistanceInKillMessage", "Gameplay Settings (synced)", showDistanceInKillMessage, "List distance between killer and killed in kill message.");
        driveableUpdateRange = configFile.getFloat("Driveable update range", "Gameplay Settings (synced)", driveableUpdateRange, 0.0f, 1000.0f, "Range in blocks for vehicles and planes to be updated.");
        enableDriveableWrecks = configFile.getBoolean("Enable Driveable Wrecks", "Gameplay Settings (synced)", enableDriveableWrecks, "Global server-side switch for destroyed driveable wreck entities. If false, LeaveWreck in vehicle configs is ignored.");
        FlansMod.loadProjectileChunkConfig();
        addGunpowderRecipe = configFile.getBoolean("Gunpowder Recipe", "Gameplay Settings (synced)", addGunpowderRecipe, "Whether or not to add the extra gunpowder recipe (3 charcoal + 1 lightstone)");
        armourSpawnRate = configFile.getInt("ArmourSpawnRate", "Gameplay Settings (synced)", 20, 0, 100, "The rate of Zombie or Skeleton to spawn equipped with armor. [0=0%, 100=100%]");
        gunCarryLimitEnable = configFile.getBoolean("gunCarryLimitEnable", "Gameplay Settings (synced)", gunCarryLimitEnable, "Enable a soft limit to hotbar weapons, applies slowness++ when >= limit");
        gunCarryLimit = configFile.getInt("gunCarryLimit", "Gameplay Settings (synced)", 3, 2, 9, "Set the soft carry limit for guns(2-9)");
        bulletGuiEnable = configFile.getBoolean("Enable bullet HUD", "Gameplay Settings (synced)", bulletGuiEnable, "Enable bullet gui default=true");
        hitCrossHairEnable = configFile.getBoolean("Enable hitmarkers", "Gameplay Settings (synced)", hitCrossHairEnable, "");
        showHitMarker = configFile.getBoolean("Enable Hit Marker", "general", showHitMarker, "Enable hit marker rendering - WARNING! This setting only works if the server-side hitCrossHairEnable is set to true!");
        armsEnable = configFile.getBoolean("Enable Arms", "general", armsEnable, "Enable arms rendering default=true");
        firstPersonBodyEnable = configFile.getBoolean("Enable First Person Body", "general", firstPersonBodyEnable, "Render the local player's body in first person. Client-side only.");
        casingEnable = configFile.getBoolean("Enable casings", "general", casingEnable, "Enable bullet casing ejections default=true");
        fancyBulletGui = configFile.getBoolean("Enable fancy bullet HUD", "general", fancyBulletGui, "Enable fancy bullet gui");
        modernSuppressionBulletCrack = configFile.getBoolean("Modern Suppression Bullet Crack", "general", modernSuppressionBulletCrack, "Play configured bullet flyby sounds in modern suppression mode.");
        addAllPaintjobsToCreative = configFile.getBoolean("Add All Paintjobs To Creative", "general", addAllPaintjobsToCreative, "Whether to list all available paintjobs in the Creative menu");
        hdHitCrosshair = configFile.getBoolean("Enable HD hit marker", "general", hdHitCrosshair, "");
        for (int i = 0; i < hitCrossHairColor.length; ++i) {
            String[] COLOR = new String[]{"Alpha", "Red", "Green", "Blue"};
            FlansMod.hitCrossHairColor[i] = configFile.getFloat("HitCrossHairColor" + COLOR[i], "general", hitCrossHairColor[i], 0.0f, 1.0f, "Hit cross hair color " + COLOR[i] + "(default=1.0)");
        }
        if (side.isClient()) {
            String aimTypeInput = configFile.getString("Aim Type", "Input Settings", "toggle", "The type of aiming that you want to use 'toggle' or 'hold'");
            AimType aimType = AimType.fromString(aimTypeInput);
            if (aimType != null) {
                FlansModClient.aimType = aimType;
            } else {
                FlansMod.log(String.format("The aim type '%s' does not exist.", aimTypeInput));
                FlansModClient.aimType = AimType.TOGGLE;
            }
            String aimButtonInput = configFile.getString("Aim Button", "Input Settings", "right", "The mouse button used to aim a gun 'left' or 'right'");
            FlanMouseButton aimButtonType = FlanMouseButton.fromString(aimButtonInput);
            if (aimButtonType != null) {
                FlansModClient.aimButton = aimButtonType;
            } else {
                FlansMod.log(String.format("The aim button type '%s' does not exist.", aimTypeInput));
                FlansModClient.aimButton = FlanMouseButton.LEFT;
            }
            String shootButtonInput = configFile.getString("Fire Button", "Input Settings", "left", "The mouse button used to fire a gun 'left' or 'right'");
            FlanMouseButton shootButtonType = FlanMouseButton.fromString(shootButtonInput);
            if (shootButtonType != null) {
                FlansModClient.fireButton = shootButtonType;
            } else {
                FlansMod.log(String.format("The fire button type '%s' does not exist.", aimTypeInput));
                FlansModClient.fireButton = FlanMouseButton.RIGHT;
            }
            FlansModClient.combineAmmoOnReload = configFile.getBoolean("Combine Ammo On Reload", "Input Settings", true, "Whether or not to combine unloaded ammo with damaged ammo in the inventory");
            FlansModClient.ammoToUpperInventoryOnReload = configFile.getBoolean("Ammo To Upper Inventory On Reload", "Input Settings", true, "Whether or not to first try to put unloaded ammo in the upper inventory instead of the hotbar");
            FlansModClient.renderBloodParticles = configFile.getBoolean("Render Blood Particles", "Input Settings", true, "Whether or not to render blood particles");
            FlansModClient.allowTransparentTextures = configFile.getBoolean("Render Transparent Textures", "Input Settings", false, "Render transparent textures (performance-heavy)");
            ClientProxy.addThermalHotParticles(configFile.getStringList("Additional Thermal Hot Particles", "Input Settings", new String[0], "Extra particle names to tint hot while thermal vision is active. Use this for other mods or content pack particle names."));
            Property tacticalUglinessFps = configFile.get("Optimizations", "Optimization FPS Floor", 30, "The desired minimum frame rate before tactical ugliness optimizations begin.");
            int configuredUglinessFps = tacticalUglinessFps.getInt(30);
            optimizationFpsFloor = Math.max(10, Math.min(120, configuredUglinessFps));
            if (configuredUglinessFps != optimizationFpsFloor) {
                tacticalUglinessFps.set(optimizationFpsFloor);
            }
            String performanceCategory = "Client Performance Safeguards";
            enableClientProjectileRenderGovernor = configFile.getBoolean("Enable low-FPS projectile visual culling", performanceCategory, enableClientProjectileRenderGovernor, "Render-only fallback. Entity ticking, collision, guidance and server hit registration are never skipped.");
            clientProjectileCullFps = configFile.getInt("Projectile culling FPS", performanceCategory, clientProjectileCullFps, 10, 120, "Begin hiding a deterministic fraction of non-critical projectile models below this sampled FPS.");
            if ((clientProjectileEmergencyFps = configFile.getInt("Projectile emergency FPS", performanceCategory, clientProjectileEmergencyFps, 5, 60, "Hide more non-critical projectile models below this sampled FPS. Must be lower than the culling threshold.")) >= clientProjectileCullFps) {
                clientProjectileEmergencyFps = Math.max(5, clientProjectileCullFps - 1);
            }
            enableLowFpsFancyTrackBatching = configFile.getBoolean("Enable low-FPS fancy track batching", performanceCategory, enableLowFpsFancyTrackBatching, "Freeze client-side fancy track animation and render all links through one display list when FPS is low. Server movement and track damage are unchanged.");
            clientFancyTrackBatchFps = configFile.getInt("Fancy track batching FPS", performanceCategory, clientFancyTrackBatchFps, 10, 120, "Activate the frozen/batched fancy-track fallback at or below this sampled FPS.");
            if ((clientFancyTrackResumeFps = configFile.getInt("Fancy track batching resume FPS", performanceCategory, clientFancyTrackResumeFps, 10, 120, "Return to animated fancy tracks at or above this sampled FPS. Keep it higher than the activation threshold to prevent rapid toggling.")) <= clientFancyTrackBatchFps) {
                clientFancyTrackResumeFps = Math.min(120, clientFancyTrackBatchFps + 5);
            }
            clientFancyTrackDetailDistance = configFile.getFloat("Fancy track detail distance", performanceCategory, clientFancyTrackDetailDistance, 0.0f, 512.0f, "Beyond this client distance, animated track links use the cached static track shell. Set 0 to keep full detail everywhere.");
        }
        if (configFile.hasChanged()) {
            configFile.save();
        }
    }

    private static void loadProjectileChunkConfig() {
        String category = "Projectile Chunk Loading (server)";
        enableProjectileChunkLoading = configFile.getBoolean("Enable", category, false, "Master switch. Only ammo with ProjectileChunkLoading true may request a ticket.");
        maxProjectileTicketsPerDimension = configFile.getInt("Max tickets per dimension", category, 32, 1, 32, "Authoritative per-dimension ticket cap.");
        maxProjectileTicketsServer = configFile.getInt("Max tickets per server", category, 64, 1, 64, "Authoritative server-wide ticket cap.");
        maxProjectileTicketsPerPlayer = configFile.getInt("Max tickets per player", category, 4, 1, 4, "Authoritative simultaneous BVR rounds per player.");
        projectileForcedChunksPerProjectile = configFile.getInt("Forced chunks per projectile", category, 2, 1, 4, "Swept current/next corridor; never a 3x3 area.");
        projectileChunkLoadingTicks = configFile.getInt("Max loaded ticks", category, 600, 1, 2400, "Ticket lifetime. Existing projectile fuse/lifetime limits still apply.");
        projectileChunkLoadingDistance = configFile.getInt("Max loaded distance", category, 4096, 16, 8192, "Maximum distance from launch position in blocks.");
        bulletTrackingRange = configFile.getInt("Bullet tracking range", category, 256, 64, 2048, "Client visibility only; restart required. Larger values increase bandwidth and do not load chunks.");
    }

    public static void updateBltssConfig(int min, int divisor) {
        ConfigCategory category = configFile.getCategory("general");
        if (category == null) {
            return;
        }
        if (category.containsKey("BltSS_Min")) {
            category.get("BltSS_Min").set(min);
        }
        if (category.containsKey("BltSS_Divisor")) {
            category.get("BltSS_Divisor").set(divisor);
        }
        configFile.save();
    }

    public static void setOptimizationFpsFloor(int fps) {
        optimizationFpsFloor = Math.max(10, Math.min(120, fps));
        if (configFile == null) {
            return;
        }
        Property property = configFile.get("Optimizations", "Optimization FPS Floor", 30, "The desired minimum frame rate before tactical ugliness optimizations begin.");
        property.set(optimizationFpsFloor);
        configFile.save();
    }

    public static void log(String string) {
        if (printDebugLog) {
            System.out.println("[Flan's Mod] " + string);
        }
    }

    public static void log(String format, Object ... args) {
        FlansMod.log(String.format(format, args));
    }

    static {
        generalConfigInteger = 32;
        generalConfigString = "Hello!";
        printDebugLog = true;
        printStackTrace = false;
        noticeSpawnKillTime = 10;
        enableKillMessages = true;
        gunCarryLimitEnable = false;
        gunCarryLimit = 3;
        armorDurability = 1;
        showHitMarker = true;
        armsEnable = true;
        firstPersonBodyEnable = true;
        casingEnable = true;
        hitCrossHairEnable = true;
        hdHitCrosshair = true;
        bulletGuiEnable = true;
        fancyBulletGui = true;
        hitCrossHairColor = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
        addGunpowderRecipe = true;
        addAllPaintjobsToCreative = false;
        teamsConfigInteger = 32;
        teamsConfigString = "Hello!";
        teamsConfigBoolean = false;
        ticker = 0;
        driveableUpdateRange = 450.0f;
        enableProjectileChunkLoading = false;
        maxProjectileTicketsPerDimension = 32;
        maxProjectileTicketsServer = 64;
        maxProjectileTicketsPerPlayer = 4;
        projectileForcedChunksPerProjectile = 2;
        projectileChunkLoadingTicks = 600;
        projectileChunkLoadingDistance = 4096;
        optimizationFpsFloor = 30;
        bulletTrackingRange = 256;
        enableVehiclePerformanceDiagnostics = false;
        vehicleDiagnosticsIntervalSeconds = 5;
        writeVehicleDiagnosticsCsv = false;
        enableDriveableWrecks = true;
        enableClientProjectileRenderGovernor = false;
        clientProjectileCullFps = 30;
        clientProjectileEmergencyFps = 20;
        enableLowFpsFancyTrackBatching = true;
        clientFancyTrackBatchFps = 30;
        clientFancyTrackResumeFps = 35;
        clientFancyTrackAnimationFrozen = false;
        clientFancyTrackDetailDistance = 64.0f;
        modernSuppressionBulletCrack = true;
        kickNonMatchingHashes = false;
        showDistanceInKillMessage = true;
        armourSpawnRate = 20;
        spectators = new Team("spectators", "Spectators", 0x404040, '7');
        packetHandler = new PacketHandler();
        playerHandler = new PlayerHandler();
        teamsManager = new TeamsManager();
        tickHandler = new CommonTickHandler();
        hooks = new FlansHooks();
        isInFlash = false;
        flashTime = 10;
        gunBoxBlocks = new ArrayList();
        bulletItems = new ArrayList();
        gunItems = new ArrayList();
        attachmentItems = new ArrayList();
        partItems = new ArrayList();
        planeItems = new ArrayList();
        vehicleItems = new ArrayList();
        mechaToolItems = new ArrayList();
        mechaItems = new ArrayList();
        aaGunItems = new ArrayList();
        grenadeItems = new ArrayList();
        toolItems = new ArrayList();
        armourItems = new ArrayList();
        armourBoxBlocks = new ArrayList();
        botItems = new ArrayList();
        tabFlanGuns = new CreativeTabFlan(0);
        tabFlanDriveables = new CreativeTabFlan(1);
        tabFlanParts = new CreativeTabFlan(2);
        tabFlanTeams = new CreativeTabFlan(3);
        tabFlanMechas = new CreativeTabFlan(4);
        gunAnimationsRight = new HashMap();
        gunAnimationsLeft = new HashMap();
        debugMode = true;
    }
}

