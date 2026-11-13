/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonIOException
 *  com.google.gson.JsonSyntaxException
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.common.IWorldGenerator
 *  cpw.mods.fml.common.Mod
 *  cpw.mods.fml.common.Mod$EventHandler
 *  cpw.mods.fml.common.Mod$Instance
 *  cpw.mods.fml.common.Mod$Metadata
 *  cpw.mods.fml.common.ModMetadata
 *  cpw.mods.fml.common.SidedProxy
 *  cpw.mods.fml.common.event.FMLInitializationEvent
 *  cpw.mods.fml.common.event.FMLPostInitializationEvent
 *  cpw.mods.fml.common.event.FMLPreInitializationEvent
 *  cpw.mods.fml.common.event.FMLServerStartingEvent
 *  cpw.mods.fml.common.network.IGuiHandler
 *  cpw.mods.fml.common.network.NetworkRegistry
 *  cpw.mods.fml.common.registry.EntityRegistry
 *  cpw.mods.fml.common.registry.GameRegistry
 *  net.minecraft.block.Block
 *  net.minecraft.command.ICommand
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.DamageSource
 *  net.minecraft.world.World
 *  net.minecraftforge.common.DimensionManager
 *  net.minecraftforge.common.ForgeChunkManager
 *  net.minecraftforge.common.ForgeChunkManager$LoadingCallback
 *  net.minecraftforge.common.ForgeChunkManager$Ticket
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.common.config.Configuration
 *  net.minecraftforge.common.config.Property
 *  net.minecraftforge.common.util.EnumHelper
 *  org.apache.logging.log4j.Logger
 */
package com.hfr.main;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.hfr.blocks.ModBlocks;
import com.hfr.blocks.machine.MachineMarket;
import com.hfr.clowder.ClowderEvents;
import com.hfr.clowder.ClowderFlag;
import com.hfr.command.CommandClowder;
import com.hfr.command.CommandClowderAdmin;
import com.hfr.command.CommandClowderChat;
import com.hfr.command.CommandXDebug;
import com.hfr.command.CommandXMarket;
import com.hfr.command.CommandXPlayer;
import com.hfr.command.CommandXShop;
import com.hfr.data.StockData;
import com.hfr.dim.WorldGeneratorMoon;
import com.hfr.dim.WorldProviderMoon;
import com.hfr.entity.EntityFarmer;
import com.hfr.entity.EntityNukeCloudSmall;
import com.hfr.entity.IChunkLoader;
import com.hfr.entity.grenade.EntityGrenadeBoxcar;
import com.hfr.entity.grenade.EntityGrenadeGas;
import com.hfr.entity.grenade.EntityGrenadeNuclear;
import com.hfr.entity.grenade.EntityHook;
import com.hfr.entity.logic.EntityBlast;
import com.hfr.entity.logic.EntityEMP;
import com.hfr.entity.missile.EntityMissileAT;
import com.hfr.entity.missile.EntityMissileAntiBallistic;
import com.hfr.entity.missile.EntityMissileBurst;
import com.hfr.entity.missile.EntityMissileCruise1;
import com.hfr.entity.missile.EntityMissileDecoy;
import com.hfr.entity.missile.EntityMissileDevon1;
import com.hfr.entity.missile.EntityMissileDevon2;
import com.hfr.entity.missile.EntityMissileDevon3;
import com.hfr.entity.missile.EntityMissileEMPStrong;
import com.hfr.entity.missile.EntityMissileGeneric;
import com.hfr.entity.missile.EntityMissileIncendiary;
import com.hfr.entity.missile.EntityMissileIncendiaryStrong;
import com.hfr.entity.missile.EntityMissileInferno;
import com.hfr.entity.missile.EntityMissileMartin;
import com.hfr.entity.missile.EntityMissileNuclear;
import com.hfr.entity.missile.EntityMissilePegasus;
import com.hfr.entity.missile.EntityMissileShell;
import com.hfr.entity.missile.EntityMissileSpear;
import com.hfr.entity.missile.EntityMissileStrong;
import com.hfr.entity.projectile.EntityFlare;
import com.hfr.entity.projectile.EntityPak;
import com.hfr.entity.projectile.EntityRailgunBlast;
import com.hfr.entity.projectile.EntityShell;
import com.hfr.handler.BobbyBreaker;
import com.hfr.handler.FluidHandler;
import com.hfr.handler.GUIHandler;
import com.hfr.items.ModItems;
import com.hfr.main.CommonEventHandler;
import com.hfr.main.CraftingManager;
import com.hfr.main.CreativeTabHFR;
import com.hfr.main.ServerProxy;
import com.hfr.packet.PacketDispatcher;
import com.hfr.potion.HFRPotion;
import com.hfr.schematic.Schematic;
import com.hfr.schematic.SchematicLoader;
import com.hfr.tileentity.TileEntityDebug;
import com.hfr.tileentity.clowder.TileEntityCap;
import com.hfr.tileentity.clowder.TileEntityConquerer;
import com.hfr.tileentity.clowder.TileEntityFlag;
import com.hfr.tileentity.clowder.TileEntityFlagBig;
import com.hfr.tileentity.clowder.TileEntityOfficerChest;
import com.hfr.tileentity.machine.TileEntityBattery;
import com.hfr.tileentity.machine.TileEntityBlastDoor;
import com.hfr.tileentity.machine.TileEntityBox;
import com.hfr.tileentity.machine.TileEntityChlorineSeal;
import com.hfr.tileentity.machine.TileEntityCoalGen;
import com.hfr.tileentity.machine.TileEntityComboProxy;
import com.hfr.tileentity.machine.TileEntityDieselGen;
import com.hfr.tileentity.machine.TileEntityDisplay;
import com.hfr.tileentity.machine.TileEntityDuct;
import com.hfr.tileentity.machine.TileEntityDummy;
import com.hfr.tileentity.machine.TileEntityFluidProxy;
import com.hfr.tileentity.machine.TileEntityForceField;
import com.hfr.tileentity.machine.TileEntityFoundry;
import com.hfr.tileentity.machine.TileEntityHatch;
import com.hfr.tileentity.machine.TileEntityHydro;
import com.hfr.tileentity.machine.TileEntityMachineBlastFurnace;
import com.hfr.tileentity.machine.TileEntityMachineBuilder;
import com.hfr.tileentity.machine.TileEntityMachineCoalMine;
import com.hfr.tileentity.machine.TileEntityMachineDerrick;
import com.hfr.tileentity.machine.TileEntityMachineEFurnace;
import com.hfr.tileentity.machine.TileEntityMachineEMP;
import com.hfr.tileentity.machine.TileEntityMachineFactory;
import com.hfr.tileentity.machine.TileEntityMachineGrainmill;
import com.hfr.tileentity.machine.TileEntityMachineMarket;
import com.hfr.tileentity.machine.TileEntityMachineNet;
import com.hfr.tileentity.machine.TileEntityMachineRadar;
import com.hfr.tileentity.machine.TileEntityMachineRefinery;
import com.hfr.tileentity.machine.TileEntityMachineSawmill;
import com.hfr.tileentity.machine.TileEntityMachineSiren;
import com.hfr.tileentity.machine.TileEntityMachineTemple;
import com.hfr.tileentity.machine.TileEntityMachineTurbine;
import com.hfr.tileentity.machine.TileEntityMachineUni;
import com.hfr.tileentity.machine.TileEntityMachineWindmill;
import com.hfr.tileentity.machine.TileEntityProxy;
import com.hfr.tileentity.machine.TileEntityRBMKElement;
import com.hfr.tileentity.machine.TileEntityRift;
import com.hfr.tileentity.machine.TileEntityTank;
import com.hfr.tileentity.machine.TileEntityTeleporter;
import com.hfr.tileentity.machine.TileEntityVaultDoor;
import com.hfr.tileentity.machine.TileEntityWaterWheel;
import com.hfr.tileentity.prop.TileEntityBerlin;
import com.hfr.tileentity.prop.TileEntityProp;
import com.hfr.tileentity.prop.TileEntityStatue;
import com.hfr.tileentity.weapon.TileEntityLaunchPad;
import com.hfr.tileentity.weapon.TileEntityNaval;
import com.hfr.tileentity.weapon.TileEntityRailgun;
import com.hfr.util.RegistryUtil;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.IWorldGenerator;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.ModMetadata;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;
import cpw.mods.fml.common.network.IGuiHandler;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.command.ICommand;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.init.Blocks;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.common.ForgeChunkManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.common.util.EnumHelper;
import org.apache.logging.log4j.Logger;

@Mod(modid="hfr", name="Austria Hungary Mod", version="LabCat", guiFactory="com.hfr.config.XRConfigFactory")
public class MainRegistry {
    @Mod.Instance(value="hfr")
    public static MainRegistry instance;
    @SidedProxy(clientSide="com.hfr.main.ClientProxy", serverSide="com.hfr.main.ServerProxy")
    public static ServerProxy proxy;
    @Mod.Metadata
    public static ModMetadata meta;
    public static Logger logger;
    public static WorldGeneratorMoon worldGenMoon;
    public static int bonusPointLimit;
    public static int radarRange;
    public static int radarBuffer;
    public static int radarAltitude;
    public static int radarConsumption;
    public static int coalgenProduction;
    public static int windmillProduction;
    public static int waterwheelProduction;
    public static int dieselProduction;
    public static int fPlaneAltitude;
    public static int fTankAltitude;
    public static int fOffset;
    public static int fieldBase;
    public static int fieldRange;
    public static int fieldHealth;
    public static int upRange;
    public static int upHealth;
    public static int fieldDet;
    public static int baseCooldown;
    public static int rangeCooldown;
    public static double exSpeed;
    public static double exWeight;
    public static int mult;
    public static double flanmult;
    public static boolean flancalc;
    public static int abDelay;
    public static int abRange;
    public static double abSpeed;
    public static int empRadius;
    public static int empDuration;
    public static int empParticle;
    public static boolean empSpecial;
    public static int padBuffer;
    public static int padUse;
    public static int mHealth;
    public static int mDespawn;
    public static int mSpawn;
    public static int derrickBuffer;
    public static int derrickUse;
    public static int derrickLimiter;
    public static int derrickTimer;
    public static int refineryBuffer;
    public static int refineryUse;
    public static int refOil;
    public static int refHeavy;
    public static int refNaph;
    public static int refLight;
    public static int refPetro;
    public static int nukeRadius;
    public static int nukeKill;
    public static float nukeStrength;
    public static int nukeDist;
    public static int nukeStep;
    public static boolean nukeSimple;
    public static int nukeDamage;
    public static int mushLife;
    public static int mushScale;
    public static int fireDuration;
    public static int t1blast;
    public static int t1Damage;
    public static int t2blast;
    public static int t2Damage;
    public static int t3blast;
    public static int t3Damage;
    public static int superFishrate;
    public static int goodFishrate;
    public static int averageFishrate;
    public static int crapFishrate;
    public static int jamRate;
    public static int whaleChance;
    public static int uniRate;
    public static int uniJamRate;
    public static int temple;
    public static int factoryRate;
    public static int factoryConsumption;
    public static int factoryJamRate;
    public static int coalRate;
    public static int coalJamRate;
    public static int navalDamage;
    public static int railgunDamage;
    public static int railgunBuffer;
    public static int railgunUse;
    public static int mlpf;
    public static int caveCap;
    public static int crafting;
    public static int mudrate;
    public static boolean enableStocks;
    public static boolean enableRadar;
    public static int fabricateCost;
    public static int warpCost;
    public static int renameCost;
    public static int territoryDelay;
    public static int territoryAmount;
    public static int prestigeDelay;
    public static int disbandDelay;
    public static int warDelay;
    public static boolean disableChests;
    public static int mold;
    public static boolean freeRaid;
    public static boolean canBuildInWilderness;
    public static boolean bb_rng;
    public static boolean chatfilter;
    public static boolean customAnimalModels;
    public static boolean freeRadar;
    public static boolean sound;
    public static boolean comparator;
    public static boolean border;
    public static int borderBuffer;
    public static int borderPosX;
    public static int borderNegX;
    public static int borderPosZ;
    public static int borderNegZ;
    public static double coalChance;
    public static double ironChance;
    public static double goldChance;
    public static int empID;
    Random rand = new Random();
    public static DamageSource blast;
    public static DamageSource zyklon;
    public static DamageSource wire;
    public static CreativeTabs tab;
    public static float smoothing;
    public static boolean hfr_powerlog;
    public static HashMap<String, String> sub;
    public static List<Block> blastShields;
    public static List<GriefEntry> zombWhitelist;
    public static List<ControlEntry> controlList;
    public static List<PotionEntry> potionList;
    public static List<ImmunityEntry> immunityList;
    public static String[] twilightBuffer;
    public static List<Integer> t2Buffer;
    public static boolean skeletonAIDS;
    public static float skeletonHIV;
    public static boolean zombAI;
    public static boolean creepAI;
    public static boolean surfaceMobs;
    public static List<String> u2;
    public static List<String> u1;
    public static List<String> d1;
    public static List<String> d2;
    public static boolean u2en;
    public static boolean u1en;
    public static boolean d1en;
    public static boolean d2en;
    public static int updateInterval;
    public static int stockCap;
    public static String jsonDir;
    public static Configuration config;
    public static List<Schematic> schems;

    @Mod.EventHandler
    public void PreLoad(FMLPreInitializationEvent PreEvent) {
        if (logger == null) {
            logger = PreEvent.getModLog();
        }
        ModBlocks.mainRegistry();
        ModItems.mainRegistry();
        this.loadConfig(PreEvent);
        CraftingManager.mainRegistry();
        proxy.registerRenderInfo();
        FluidHandler.init();
        HFRPotion.init();
        sub.put(this.regexify("tiananmen"), "nothing");
        sub.put(this.regexify("sex mod"), "funnies");
        sub.put(this.regexify("fuck"), "frick");
        sub.put(this.regexify("penis"), "pee pee");
        sub.put(this.regexify("goddamn"), "goshdarn");
        sub.put(this.regexify("damn"), "darn");
        sub.put(this.regexify("chink"), "master");
        sub.put(this.regexify(" ass "), " butt\u00e9 ");
        sub.put(this.regexify("cracker"), "caucasian");
        sub.put(this.regexify("india"), "south pakistan");
        sub.put(this.regexify("gook"), "master");
        sub.put(this.regexify("hentai"), "art");
        sub.put(this.regexify("wally"), "walter");
        sub.put(this.regexify(" god "), " Allah ");
        sub.put(this.regexify("god "), "Allah ");
        sub.put(this.regexify(" god"), " Allah");
        sub.put(this.regexify("yahweh"), "YHWH");
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)instance, (IGuiHandler)new GUIHandler());
        GameRegistry.registerTileEntity(TileEntityMachineSiren.class, (String)"tileentity_hfr_siren");
        GameRegistry.registerTileEntity(TileEntityMachineRadar.class, (String)"tileentity_hfr_radar");
        GameRegistry.registerTileEntity(TileEntityForceField.class, (String)"tileentity_hfr_field");
        GameRegistry.registerTileEntity(TileEntityVaultDoor.class, (String)"tileentity_hfr_vault");
        GameRegistry.registerTileEntity(TileEntityDummy.class, (String)"tileentity_hfr_dummy");
        GameRegistry.registerTileEntity(TileEntityHatch.class, (String)"tileentity_hfr_hatch");
        GameRegistry.registerTileEntity(TileEntityLaunchPad.class, (String)"tileentity_hfr_launchpad");
        GameRegistry.registerTileEntity(TileEntityChlorineSeal.class, (String)"tileentity_hfr_gaschamber");
        GameRegistry.registerTileEntity(TileEntityMachineDerrick.class, (String)"tileentity_hfr_derrick");
        GameRegistry.registerTileEntity(TileEntityDebug.class, (String)"tileentity_hfr_devon_truck");
        GameRegistry.registerTileEntity(TileEntityMachineRefinery.class, (String)"tileentity_hfr_refinery");
        GameRegistry.registerTileEntity(TileEntityRailgun.class, (String)"tileentity_hfr_railgun");
        GameRegistry.registerTileEntity(TileEntityTank.class, (String)"tileentity_hfr_barrel");
        GameRegistry.registerTileEntity(TileEntityNaval.class, (String)"tileentity_hfr_naval");
        GameRegistry.registerTileEntity(TileEntityDuct.class, (String)"tileentity_hfr_duct");
        GameRegistry.registerTileEntity(TileEntityHydro.class, (String)"tileentity_hfr_hydro");
        GameRegistry.registerTileEntity(TileEntityMachineNet.class, (String)"tileentity_hfr_net");
        GameRegistry.registerTileEntity(TileEntityMachineMarket.class, (String)"tileentity_hfr_stonks");
        GameRegistry.registerTileEntity(TileEntityDisplay.class, (String)"tileentity_hfr_display");
        GameRegistry.registerTileEntity(TileEntityMachineBuilder.class, (String)"tileentity_hfr_builder");
        GameRegistry.registerTileEntity(TileEntityMachineUni.class, (String)"tileentity_hfr_university");
        GameRegistry.registerTileEntity(TileEntityRBMKElement.class, (String)"tileentity_hfr_rbmk_fuel");
        GameRegistry.registerTileEntity(TileEntityMachineEMP.class, (String)"tileentity_hfr_emp");
        GameRegistry.registerTileEntity(TileEntityFlag.class, (String)"tileentity_hfr_flag");
        GameRegistry.registerTileEntity(TileEntityCap.class, (String)"tileentity_hfr_cap");
        GameRegistry.registerTileEntity(TileEntityFlagBig.class, (String)"tileentity_hfr_flag_big");
        GameRegistry.registerTileEntity(TileEntityProp.class, (String)"tileentity_hfr_prop");
        GameRegistry.registerTileEntity(TileEntityStatue.class, (String)"tileentity_hfr_statue");
        GameRegistry.registerTileEntity(TileEntityMachineGrainmill.class, (String)"tileentity_hfr_mill");
        GameRegistry.registerTileEntity(TileEntityMachineBlastFurnace.class, (String)"tileentity_hfr_furnace");
        GameRegistry.registerTileEntity(TileEntityBerlin.class, (String)"tileentity_hfr_berlin");
        GameRegistry.registerTileEntity(TileEntityBox.class, (String)"tileentity_hfr_smelly_box");
        GameRegistry.registerTileEntity(TileEntityMachineCoalMine.class, (String)"tileentity_hfr_coalmine");
        GameRegistry.registerTileEntity(TileEntityCoalGen.class, (String)"tileentity_hfr_coalgenerator");
        GameRegistry.registerTileEntity(TileEntityMachineFactory.class, (String)"tileentity_hfr_factory");
        GameRegistry.registerTileEntity(TileEntityProxy.class, (String)"tileentity_hfr_energy_proxy");
        GameRegistry.registerTileEntity(TileEntityFluidProxy.class, (String)"tileentity_hfr_fluid_proxy");
        GameRegistry.registerTileEntity(TileEntityComboProxy.class, (String)"tileentity_hfr_combo_proxy");
        GameRegistry.registerTileEntity(TileEntityBattery.class, (String)"tileentity_hfr_battery");
        GameRegistry.registerTileEntity(TileEntityMachineWindmill.class, (String)"tileentity_hfr_windmill");
        GameRegistry.registerTileEntity(TileEntityWaterWheel.class, (String)"tileentity_hfr_waterwheel");
        GameRegistry.registerTileEntity(TileEntityDieselGen.class, (String)"tileentity_hfr_dieselgen");
        GameRegistry.registerTileEntity(TileEntityRift.class, (String)"tileentity_hfr_rift");
        GameRegistry.registerTileEntity(TileEntityMachineTurbine.class, (String)"tileentity_hfr_turbine");
        GameRegistry.registerTileEntity(TileEntityTeleporter.class, (String)"tileentity_hfr_teleporter");
        GameRegistry.registerTileEntity(TileEntityMachineTemple.class, (String)"tileentity_hfr_temple");
        GameRegistry.registerTileEntity(TileEntityBlastDoor.class, (String)"tileentity_hfr_blastdoor");
        GameRegistry.registerTileEntity(TileEntityConquerer.class, (String)"tileentity_hfr_conquest_flag");
        GameRegistry.registerTileEntity(TileEntityOfficerChest.class, (String)"tileentity_hfr_chest");
        GameRegistry.registerTileEntity(MachineMarket.TileEntityMarket.class, (String)"tileentity_hfr_shop");
        GameRegistry.registerTileEntity(TileEntityFoundry.class, (String)"tileentity_hfr_foundry");
        GameRegistry.registerTileEntity(TileEntityMachineSawmill.class, (String)"tileentity_hfr_sawmill");
        GameRegistry.registerTileEntity(TileEntityMachineEFurnace.class, (String)"tileentity_hfr_efurnace");
        int id = 0;
        EntityRegistry.registerModEntity(EntityMissileAT.class, (String)"entity_missile_v2AT", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileGeneric.class, (String)"entity_missile_v2", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileIncendiary.class, (String)"entity_missile_v2F", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileStrong.class, (String)"entity_missile_large", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileIncendiaryStrong.class, (String)"entity_missile_largeF", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileBurst.class, (String)"entity_missile_korea", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileInferno.class, (String)"entity_missile_koreaF", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileAntiBallistic.class, (String)"entity_missile_anti", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileEMPStrong.class, (String)"entity_missile_emp", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityNukeCloudSmall.class, (String)"entity_mushroom_cloud", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileDecoy.class, (String)"entity_missile_decoy", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileNuclear.class, (String)"entity_missile_nuclear", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityEMP.class, (String)"entity_lingering_emp", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityBlast.class, (String)"entity_deathblast", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityRailgunBlast.class, (String)"entity_railgun_pellet", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityShell.class, (String)"entity_naval_pellet", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityFlare.class, (String)"entity_flaregun_pellet", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityPak.class, (String)"entity_pak_rocket", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityGrenadeGas.class, (String)"entity_hfr_gas_grenade", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityGrenadeNuclear.class, (String)"entity_hfr_nuke_grenade", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityGrenadeBoxcar.class, (String)"entity_hfr_grb_grenade", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityHook.class, (String)"entity_hfr_hook_baall", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityFarmer.class, (String)"entity_hfr_slave", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileMartin.class, (String)"entity_missile_martin", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissilePegasus.class, (String)"entity_missile_pegasus", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileSpear.class, (String)"entity_missile_spear", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileShell.class, (String)"entity_missile_shell", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileDevon1.class, (String)"entity_missile_devon1", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileDevon2.class, (String)"entity_missile_devon2", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileDevon3.class, (String)"entity_missile_devon3", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityMissileCruise1.class, (String)"entity_missile_cruise1", (int)id++, (Object)this, (int)1000, (int)1, (boolean)true);
        ForgeChunkManager.setForcedChunkLoadingCallback((Object)this, (ForgeChunkManager.LoadingCallback)new ForgeChunkManager.LoadingCallback(){

            public void ticketsLoaded(List<ForgeChunkManager.Ticket> tickets, World world) {
                for (ForgeChunkManager.Ticket ticket : tickets) {
                    if (!(ticket.getEntity() instanceof IChunkLoader)) continue;
                    ((IChunkLoader)ticket.getEntity()).init(ticket);
                }
            }
        });
        CommonEventHandler handler = new CommonEventHandler();
        ClowderEvents clowder = new ClowderEvents();
        FMLCommonHandler.instance().bus().register((Object)handler);
        FMLCommonHandler.instance().bus().register((Object)clowder);
        MinecraftForge.EVENT_BUS.register((Object)handler);
        MinecraftForge.EVENT_BUS.register((Object)clowder);
        GameRegistry.registerWorldGenerator((IWorldGenerator)worldGenMoon, (int)0);
        DimensionManager.registerProviderType((int)15, WorldProviderMoon.class, (boolean)false);
        DimensionManager.registerDimension((int)15, (int)15);
    }

    private String regexify(String string) {
        String neue = "(?i)";
        boolean first = true;
        for (char c : string.toCharArray()) {
            if (!first) {
                neue = neue + "[ \\.\\-_@$!#:;&\\(\\)\\-\u00b6,\\.\\?+\u00d7\u00f7=%/*\u20ac\u00a3\uffe6\u00a5\u00bf\u00a1^\\[\\]<>~`\u00a7\u03bc\u00ac\u0413\u00b4\u00b7\\{\\}\u00a9|\u00a4\u03a9\u03b8\u0e2f]{0,3}";
            }
            first = false;
            neue = c == 'a' ? neue + "[a\u00e4\u00e1\u00e0\u00e2\u00e5\u01ce]" : (c == 'c' ? neue + "[c\u0109\u010d\u0107\u00e7]" : (c == 'e' ? neue + "[e\u00eb\u00e9\u00e8\u00ea\u011b]" : (c == 'i' ? neue + "[i\u1ecb\u01d0\u00ed\u00ec\u00ee\u00ef]" : (c == 'j' ? neue + "[j\u0135\u01f0]" : (c == 'm' ? neue + "[m\u1e43]" : (c == 'n' ? neue + "[n\u0148\u1e47\u0144\u0146]" : (c == 'o' ? neue + "[o\u00f6\u00f3\u00f2\u00f4\u01d2\u1ecd]" : (c == 's' ? neue + "[s\u015d\u0161\u1e63\u015b\u015f\u015d]" : (c == 'u' ? neue + "[u\u00fc\u00fa\u00f9\u00fb\u016f\u01d4\u1ee5]" : neue + c)))))))));
        }
        return neue;
    }

    @Mod.EventHandler
    public static void load(FMLInitializationEvent event) {
    }

    @Mod.EventHandler
    public static void PostLoad(FMLPostInitializationEvent event) {
        MainRegistry.processBuffer();
        try {
            BobbyBreaker.loadConfiguration(jsonDir);
        }
        catch (JsonIOException e) {
            e.printStackTrace();
        }
        catch (JsonSyntaxException e) {
            e.printStackTrace();
        }
        catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    @Mod.EventHandler
    public void ServerLoad(FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandXPlayer());
        event.registerServerCommand((ICommand)new CommandXDebug());
        event.registerServerCommand((ICommand)new CommandXMarket());
        event.registerServerCommand((ICommand)new CommandClowder());
        event.registerServerCommand((ICommand)new CommandClowderChat());
        event.registerServerCommand((ICommand)new CommandClowderAdmin());
        event.registerServerCommand((ICommand)new CommandXShop());
    }

    public void loadConfig(FMLPreInitializationEvent event) {
        String[] flags;
        String[] d2;
        String[] d1;
        String[] u1;
        String[] u2;
        String[] sto;
        String[] imm;
        String[] fx;
        String[] ec;
        String[] vals;
        if (logger == null) {
            logger = event.getModLog();
        }
        PacketDispatcher.registerPackets();
        config = new Configuration(event.getSuggestedConfigurationFile());
        jsonDir = config.getConfigFile().getAbsolutePath().replace("cfg", "json");
        config.load();
        Property propRadarRange = config.get("RADAR", "radarRange", 1000);
        propRadarRange.comment = "Range of the radar, 50 will result in 100x100 block area covered";
        radarRange = propRadarRange.getInt();
        Property propRadarBuffer = config.get("RADAR", "radarBuffer", 30);
        propRadarBuffer.comment = "How high entities have to be above the radar to be detected";
        radarBuffer = propRadarBuffer.getInt();
        Property propRadarAltitude = config.get("RADAR", "radarAltitude", 55);
        propRadarAltitude.comment = "Y height required for the radar to work";
        radarAltitude = propRadarAltitude.getInt();
        Property propRadarConsumption = config.get("RADAR", "radarConsumptionNew", 2000);
        propRadarConsumption.comment = "Amount of RF per tick required for the radar to work";
        radarConsumption = propRadarConsumption.getInt();
        Property pFPlaneAltitude = config.get("RADAR", "FxR_planeAltitude", 40);
        pFPlaneAltitude.comment = "Minimum altitude for flans planes' radars to work";
        fPlaneAltitude = pFPlaneAltitude.getInt();
        Property pFTankAltitude = config.get("RADAR", "FxR_tankAltitude", 30);
        pFTankAltitude.comment = "Minimum altitude for flans non-planes' radars to work";
        fTankAltitude = pFTankAltitude.getInt();
        enableRadar = MainRegistry.createConfigBool(config, "RADAR", "FxR_enableRadar", "Whether FMU+ radars should be enaables (dissaable to fix crashes with McHeli)", true);
        Property pFOffset = config.get("RADAR", "FxR_radarYOffset", 2);
        pFOffset.comment = "Y-axis offset from where the \"is below roof\" measurement is taken (to avoid ship radars from breaking)";
        fOffset = pFOffset.getInt();
        Property propCrafting = config.get("general", "craftingDifficulty", 0);
        propCrafting.comment = "How difficult the crafting recipes are, from 0 - 2 (very easy to hard), values outside this range make most stuff uncraftable";
        crafting = propCrafting.getInt();
        mudrate = MainRegistry.createConfigInt(config, "general", "mudRate", "How many mud-checks are done per tick, 0 turns mud off", 10);
        Property propFree = config.get("general", "freeRadar", false).setDefaultValue(false);
        propFree.comment = "Whether or not the radar and shield are free to use, i.e. do not require RF";
        freeRadar = propFree.getBoolean();
        Property propSound = config.get("RADAR", "radarPing", true).setDefaultValue(true);
        propSound.comment = "Whether or not the radar makes frequent pinging sounds";
        sound = propSound.getBoolean();
        Property propComp = config.get("RADAR", "comparatorOutput", false).setDefaultValue(false);
        propComp.comment = "Whether or not the radar uses a comparator to output it's signal, will directly output otherwise";
        comparator = propComp.getBoolean();
        Property propFB = config.get("FORCEFIELD", "fieldBaseConsumption", 100);
        propFB.comment = "Amount of RF per tick required for the forcefield to work";
        fieldBase = propFB.getInt();
        Property propFR = config.get("FORCEFIELD", "fieldRangeConsumption", 50);
        propFR.comment = "Amount of RF per tick per forcefield range upgrade";
        fieldRange = propFR.getInt();
        Property propFH = config.get("FORCEFIELD", "fieldHealthConsumption", 25);
        propFH.comment = "Amount of RF per tick per forcefield shield upgrade";
        fieldHealth = propFH.getInt();
        Property propER = config.get("FORCEFIELD", "fieldRangeUpgradeEffect", 16);
        propER.comment = "The radius increase per forcefield range upgrade";
        upRange = propER.getInt();
        Property propEH = config.get("FORCEFIELD", "fieldHealthUpgradeEffect", 50);
        propEH.comment = "The HP increase per forcefield shield upgrade";
        upHealth = propEH.getInt();
        Property propMS = config.get("FORCEFIELD", "fieldSpeedImpactExponent", 100);
        propMS.comment = "The exponent of the projectile's speed in the damage equation (100 -> ^1)";
        exSpeed = (double)propMS.getInt() * 0.01;
        Property propMM = config.get("FORCEFIELD", "fieldMassImpactExponent", 200);
        propMM.comment = "The exponent of the projectile's mass (hitbox size) in the damage equation (200 -> ^2)";
        exWeight = (double)propMM.getInt() * 0.01;
        Property propM = config.get("FORCEFIELD", "fieldImpactMultiplier", 100);
        propM.comment = "The general multiplier of the damage equation (hitbox size ^ massExp * entity speed ^ speedExp * mult)";
        mult = propM.getInt();
        Property propFLAN = config.get("FORCEFIELD", "fieldImpactFlanMultiplier", 100);
        propFLAN.comment = "The damage multiplier of flan's mod projectiles. 100 is the normal damage it would do to a player, 200 is double damage, etc.";
        flanmult = (double)propFLAN.getInt() * 0.01;
        Property propDet = config.get("FORCEFIELD", "fieldEntityDetectionRange", 25);
        propDet.comment = "Padding of the entity detection range (effective range is this + shield radius), may requires to be increased to detect VERY fast projectiles";
        fieldDet = propDet.getInt();
        Property propAF = config.get("FORCEFIELD", "useFlanSpecialCase", true).setDefaultValue(true);
        propAF.comment = "Whether or not the forcefield should use a special function to pull the damage value out of flan's mod projectiles. Utilizes the worst code and the shittiest programming techniques in the universe, but flan's bullets may not behave as expected if this option is turned off";
        flancalc = propAF.getBoolean();
        Property propBC = config.get("FORCEFIELD", "fieldBaseCooldown", 300);
        propBC.comment = "Duration of the base cooldown in ticks after the forcefield has been broken";
        baseCooldown = propBC.getInt();
        Property propRC = config.get("FORCEFIELD", "fieldRangeCooldown", 3);
        propRC.comment = "Duration of the additional cooldown in ticks per block of radius. Standard radius is 16, the additional cooldown duraion is therefore 48 ticks, or 348 in total. Values below 5 are recommended.";
        rangeCooldown = propRC.getInt();
        Property propABDelay = config.get("MISSILE", "antiBallisticDelay", 40);
        propABDelay.comment = "Targeting delay of the AB missile in ticks. The AB will fly straight up ignoring missiles until this much time has passed.";
        abDelay = propABDelay.getInt();
        Property propABRadius = config.get("MISSILE", "antiBallisticRange", 500);
        propABRadius.comment = "The detection range of the AB missile.";
        abRange = propABRadius.getInt();
        Property propABSpeed = config.get("MISSILE", "antiBallisticSpeed", 0.125);
        propABSpeed.comment = "The speed of an AB after a target has been found";
        abSpeed = propABSpeed.getDouble();
        Property propEMPDura = config.get("MISSILE", "empDuration", 6000);
        propEMPDura.comment = "How long machines will stay disabled after EMP strike";
        empDuration = propEMPDura.getInt();
        Property propEMPRange = config.get("MISSILE", "empRange", 100);
        propEMPRange.comment = "The radius of the EMP effect";
        empRadius = propEMPRange.getInt();
        Property propEMPPart = config.get("MISSILE", "empParticleDelay", 20);
        propEMPPart.comment = "The average delay between spark particles of disabled machines. Should be above 10. 0 will crash the game, so don't do that.";
        empParticle = propEMPPart.getInt();
        Property empSpecialP = config.get("MISSILE", "empHFSpecialFunction", true);
        empSpecialP.comment = "Whether or not the EMP should use a special function to properly set all machine's RF to 0";
        empSpecial = empSpecialP.getBoolean();
        Property padBuf = config.get("MISSILE", "launchPadStorage", 100000000);
        padBuf.comment = "The amount of RF the launch pad can hold.";
        padBuffer = padBuf.getInt();
        Property padUseP = config.get("MISSILE", "launchPadRequirement", 50000000);
        padUseP.comment = "How much RF is required for a rocket launch. Has to be smaller or equal to the buffer size.";
        padUse = padUseP.getInt();
        Property mushLifeP = config.get("MISSILE", "fireballLife", 300);
        mushLifeP.comment = "How many ticks the mushroom cloud will persist";
        mushLife = mushLifeP.getInt();
        Property mushScaleP = config.get("MISSILE", "fireballScale", 80);
        mushScaleP.comment = "Scale of the mushroom cloud";
        mushScale = mushScaleP.getInt();
        Property fireDurationP = config.get("MISSILE", "fireDuration", 80);
        fireDurationP.comment = "How long the fire blast will last";
        fireDuration = fireDurationP.getInt();
        Property t1blastP = config.get("MISSILE", "tier1Blast", 50);
        t1blastP.comment = "Blast radius(c) of tier 1 missiles";
        t1blast = t1blastP.getInt();
        Property t2blastP = config.get("MISSILE", "tier2Blast", 100);
        t2blastP.comment = "Blast radius(c) of tier 2 missiles";
        t2blast = t2blastP.getInt();
        Property t3blastP = config.get("MISSILE", "tier3Blast", 150);
        t3blastP.comment = "Blast radius(c) of tier 3 missiles";
        t3blast = t3blastP.getInt();
        t1Damage = MainRegistry.createConfigInt(config, "MISSILE", "tier1Damage", "How much damage a tier 1 death blast does per tick", 100);
        t2Damage = MainRegistry.createConfigInt(config, "MISSILE", "tier2Damage", "How much damage a tier 2 death blast does per tick", 100);
        t3Damage = MainRegistry.createConfigInt(config, "MISSILE", "tier3Damage", "How much damage a tier 3 death blast does per tick", 1000);
        Property mHealthP = config.get("MISSILE", "missileHealth", 15);
        mHealthP.comment = "How much beating a missile can take before it goes to commit unlive.";
        mHealth = mHealthP.getInt();
        Property mDespawnP = config.get("MISSILE", "simpleMissileDespawn", 5000);
        mDespawnP.comment = "Altitude at which cheapo missiles despawn and teleport to the target";
        mDespawn = mDespawnP.getInt();
        Property mSpawnP = config.get("MISSILE", "simpleMissileSpawn", 6000);
        mSpawnP.comment = "Altitude at which cheapo missiles spawn in when teleporting";
        mSpawn = mSpawnP.getInt();
        Property drywall = config.get("MISSILE", "blastShields", new String[]{"" + Block.func_149682_b((Block)Blocks.field_150343_Z), "" + Block.func_149682_b((Block)ModBlocks.concrete), "" + Block.func_149682_b((Block)ModBlocks.concrete_bricks), "" + Block.func_149682_b((Block)ModBlocks.vault_door), "" + Block.func_149682_b((Block)ModBlocks.vault_door_dummy)});
        drywall.comment = "What blocks can block fire blasts (default: obsidian, concrete, concrete bricks, vault door, vault door dummy)";
        for (String val : vals = drywall.getStringList()) {
            int i = Integer.parseInt(val);
            if (i == 0) continue;
            t2Buffer.add(i);
        }
        Property nukeRadiusP = config.get("NUKE", "nukeRadius", 100);
        nukeRadiusP.comment = "Maximum radius of a nuclear explosion";
        nukeRadius = nukeRadiusP.getInt();
        Property nukeKillP = config.get("NUKE", "nukeKillRadius", 250);
        nukeKillP.comment = "Radius of a nuke's death blast effect";
        nukeKill = nukeKillP.getInt();
        Property nukeStrengthP = config.get("NUKE", "nukeStrength", 5.0);
        nukeStrengthP.comment = "Maximum radius of a nuclear explosion";
        nukeStrength = (float)nukeStrengthP.getDouble();
        Property nukeDistP = config.get("NUKE", "nukeSpacing", 5);
        nukeDistP.comment = "How many blocks between explosions per destruction ring";
        nukeDist = nukeDistP.getInt();
        Property nukeStepP = config.get("NUKE", "nukeStep", 5);
        nukeStepP.comment = "How many blocks between destruction rings";
        nukeStep = nukeStepP.getInt();
        Property nukeSimpleP = config.get("NUKE", "nukeSimple", false);
        nukeSimpleP.comment = "Simple mode causes the explosion to be totally flat, saving on CPU power";
        nukeSimple = nukeSimpleP.getBoolean();
        nukeDamage = MainRegistry.createConfigInt(config, "NUKE", "nukeDamage", "How much damage a nuclear death blast does per tick", 1000);
        Property dBufferP = config.get("DERRICK", "derrickBuffer", 100000);
        dBufferP.comment = "How much energy the derrick can store";
        derrickBuffer = dBufferP.getInt();
        Property dUseP = config.get("DERRICK", "derrickConsumption", 1000);
        dUseP.comment = "How much energy the derrick uses per tick";
        derrickUse = dUseP.getInt();
        Property dLimP = config.get("DERRICK", "derrickLimiter", 250);
        dLimP.comment = "How many steps a derrick can take (large numbers can crash the game)";
        derrickLimiter = dLimP.getInt();
        derrickTimer = MainRegistry.createConfigInt(config, "DERRICK", "derrickPumpDelay", "How many ticks inbetween each derrick operation (pump and drill)", 50);
        Property rBufferP = config.get("REFINERY", "refineryBuffer", 100000);
        rBufferP.comment = "How much energy the refinery can store";
        refineryBuffer = rBufferP.getInt();
        Property rUseP = config.get("REFINERY", "refineryConsumption", 1000);
        rUseP.comment = "How much energy the refinery uses per tick";
        refineryUse = rUseP.getInt();
        refOil = MainRegistry.createConfigInt(config, "REFINERY", "refineryOilConsumption", "How much crude oil the refinery consumes per tick", 50);
        refHeavy = MainRegistry.createConfigInt(config, "REFINERY", "refineryOil_Heavy", "How much bunker fuel the refinery creates per tick", 20);
        refNaph = MainRegistry.createConfigInt(config, "REFINERY", "refineryOil_Diesel", "How much diesel the refinery creates per tick", 15);
        refLight = MainRegistry.createConfigInt(config, "REFINERY", "refineryOil_Kerosene", "How much kerosene the refinery creates per tick", 10);
        refPetro = MainRegistry.createConfigInt(config, "REFINERY", "refineryOil_Petroleum", "How much petroleum the refinery creates per tick", 5);
        navalDamage = MainRegistry.createConfigInt(config, "RAILGUN", "navalDamage", "How much damage a naval cannon death blast does per tick", 100);
        railgunDamage = MainRegistry.createConfigInt(config, "RAILGUN", "railgunDamage", "How much damage a railgun death blast does per tick", 1000);
        railgunBuffer = MainRegistry.createConfigInt(config, "RAILGUN", "railgunBuffer", "How much RF the railgun can store", 500000000);
        railgunUse = MainRegistry.createConfigInt(config, "RAILGUN", "railgunConsumption", "How much RF the railgun requires per shot", 250000000);
        superFishrate = MainRegistry.createConfigInt(config, "FISHING", "superFishrate", "Average amount of seconds for fish in oceans", 300);
        goodFishrate = MainRegistry.createConfigInt(config, "FISHING", "goodFishrate", "Average amount of seconds for fish in rivers", 300);
        averageFishrate = MainRegistry.createConfigInt(config, "FISHING", "averageFishrate", "Average amount of seconds for fish in most biomes", 300);
        crapFishrate = MainRegistry.createConfigInt(config, "FISHING", "crapFishrate", "Average amount of seconds for fish in hills, deserts and savannas", 1000000);
        jamRate = MainRegistry.createConfigInt(config, "FISHING", "jamRate", "Average amount of seconds for net to get jammed", 1000000);
        whaleChance = MainRegistry.createConfigInt(config, "FISHING", "whaleChance", "Chance in percent of chatching whale meat", 0);
        uniRate = MainRegistry.createConfigInt(config, "UNIVERSITY", "uniRate", "Average amount of seconds for uni to generate research", 180);
        uniJamRate = MainRegistry.createConfigInt(config, "UNIVERSITY", "uniJamRate", "Average amount of seconds for uni to get jammed", 900);
        temple = MainRegistry.createConfigInt(config, "TEMPLE", "templeRate", "Average amount of seconds for temple to generate scrolls", 1800);
        factoryRate = MainRegistry.createConfigInt(config, "FACTORY", "factoryRate", "Average amount of seconds for factory to generate cogs", 180);
        factoryConsumption = MainRegistry.createConfigInt(config, "FACTORY", "factoryConsumption", "How much RF a factory needs per tick to operate", 300);
        factoryJamRate = MainRegistry.createConfigInt(config, "FACTORY", "factoryJamRate", "Average amount of seconds for actory to get jammed", 900);
        coalRate = MainRegistry.createConfigInt(config, "COALMINE", "coalRate", "Average amount of seconds for mine to generate coal", 60);
        coalJamRate = MainRegistry.createConfigInt(config, "COALMINE", "accidentRate", "Average amount of seconds for mine to have an accident", 1800);
        coalgenProduction = MainRegistry.createConfigInt(config, "COALGEN", "coalgenProduction", "How much RF the coal generator produces per tick", 200);
        windmillProduction = MainRegistry.createConfigInt(config, "WINDTURBINE", "windturbineProduction", "How much RF the wind turbine produces per tick", 500);
        waterwheelProduction = MainRegistry.createConfigInt(config, "WATERMILL", "watermillProduction", "How much RF the water mill produces per tick", 100);
        dieselProduction = MainRegistry.createConfigInt(config, "DIESELGEN", "dieselProduction", "How much RF the diesel generator produces per tick", 1000);
        Property pAids = config.get("SKELETON", "explosiveArrows", false).setDefaultValue(false);
        pAids.comment = "Whether or not skeleton arrows should be explosive";
        skeletonAIDS = pAids.getBoolean();
        Property pHiv = config.get("SKELETON", "arrowStrength", 1.5).setDefaultValue(1.5);
        pHiv.comment = "How powerful exploding arrows are";
        skeletonHIV = (float)pHiv.getDouble();
        Property zombgrief = config.get("ZOMBIE", "griefableBlocks", new String[]{"dirt:1", "grass:1", "planks:2", "cobblestone:3"});
        zombgrief.comment = "What blocks can be griefed by zomberts (syntax: [shortname]:[HP amount])";
        twilightBuffer = zombgrief.getStringList();
        Property entcontrol = config.get("ENTITYCONTROL", "entityRestrictions", new String[0]);
        entcontrol.comment = "What entities should be regulated (syntax: [entity name]:[new spawn chance])";
        for (String val : ec = entcontrol.getStringList()) {
            try {
                String s = val.split(":")[0];
                int chance = Integer.valueOf(val.split(":")[1]);
                controlList.add(new ControlEntry(s, chance));
            }
            catch (Exception ex) {
                logger.error("Invalid config entry '" + val + "'");
            }
        }
        Property entfx = config.get("ENTITYCONTROL", "entityEffects", new String[0]);
        entfx.comment = "What entities should receive effects (syntax: [entity name]:[potion id]:[level, 0=I, 1=II, 2=III, etc.]:[duration])";
        for (String val : fx = entfx.getStringList()) {
            try {
                String s = val.split(":")[0];
                int id = Integer.valueOf(val.split(":")[1]);
                int level = Integer.valueOf(val.split(":")[2]);
                int dura = Integer.valueOf(val.split(":")[3]);
                potionList.add(new PotionEntry(s, id, dura, level));
            }
            catch (Exception ex) {
                logger.error("Invalid config entry '" + val + "'");
            }
        }
        Property entimm = config.get("ENTITYCONTROL", "entityImmunity", new String[0]);
        entimm.comment = "What entities should receive damage immunity (syntax: [entity name]:[damage source name])";
        for (String val : imm = entimm.getStringList()) {
            try {
                String s = val.split(":")[0];
                String d = val.split(":")[1];
                immunityList.add(new ImmunityEntry(s, d));
            }
            catch (Exception ex) {
                logger.error("Invalid config entry '" + val + "'");
            }
        }
        Property stocks = config.get("STOCKMARKET", "stocks", new String[]{"Bobcum Motors:CUM:50:2.5:7.5:10:7.5:2.5", "Bingus International:BIN:50:2.5:7.5:10:7.5:2.5", "Spark Corporation:SPK:50:2.5:7.5:10:7.5:2.5", "FlimFlam Industries:FLIM:50:2.5:7.5:10:7.5:2.5", "Magpie Electricals:MAG:50:2.5:7.5:10:7.5:2.5", "Papa G Softworks:PAPA:50:2.5:7.5:10:7.5:2.5"});
        stocks.comment = "NAME:SHORTNAME:STARTING VALUE:U2CHANCE:U1CHANCE:NCHANCE:D1CHANCE:D2CHANCE";
        for (String val : sto = stocks.getStringList()) {
            try {
                String name = val.split(":")[0];
                String shortname = val.split(":")[1];
                float start = Float.parseFloat(val.split(":")[2]);
                float u22 = Float.parseFloat(val.split(":")[3]);
                float u12 = Float.parseFloat(val.split(":")[4]);
                float n = Float.parseFloat(val.split(":")[5]);
                float d12 = Float.parseFloat(val.split(":")[6]);
                float d22 = Float.parseFloat(val.split(":")[7]);
                StockData.stocks.add(new StockData.Stock(name, shortname, start, u22, u12, n, d12, d22));
            }
            catch (Exception ex) {
                logger.error("Invalid config entry '" + val + "'");
            }
        }
        for (String val : u2 = MainRegistry.createConfigStringList(config, "STOCKMARKET", "u2messages", "Broadcast for econ boosts, %s replaces company short", new String[]{"%s's newest product proved to be a smash hit!", "%s is doing very well this quarter!"})) {
            if (val.contains("%s")) {
                MainRegistry.u2.add(val);
                continue;
            }
            logger.error("Invalid config entry '" + val + "'");
        }
        for (String val : u1 = MainRegistry.createConfigStringList(config, "STOCKMARKET", "u1messages", "Broadcast for small econ boosts, %s replaces company short", new String[]{"%s's newest product was featured in a famous television show!", "Customer ratings for %s's services are on the rise!"})) {
            if (val.contains("%s")) {
                MainRegistry.u1.add(val);
                continue;
            }
            logger.error("Invalid config entry '" + val + "'");
        }
        for (String val : d1 = MainRegistry.createConfigStringList(config, "STOCKMARKET", "d1messages", "Broadcast for small econ falls, %s replaces company short", new String[]{"%s's newest product was poorly received.", "%s lost a lawsuit over a faulty product."})) {
            if (val.contains("%s")) {
                MainRegistry.d1.add(val);
                continue;
            }
            logger.error("Invalid config entry '" + val + "'");
        }
        for (String val : d2 = MainRegistry.createConfigStringList(config, "STOCKMARKET", "d2messages", "Broadcast for econ falls, %s replaces company short", new String[]{"%s's newest product was an utter flop.", "Public outrage after a poor advertising campaign made by %s."})) {
            if (val.contains("%s")) {
                MainRegistry.d2.add(val);
                continue;
            }
            logger.error("Invalid config entry '" + val + "'");
        }
        for (String val : flags = MainRegistry.createConfigStringList(config, "CLOWDER", "flags", "[name of the flag]:[whether it's shown in the listing]:[whether it has a tintable base]:[whether it has a static overlay]", new String[]{"usa:true:true:true"})) {
            try {
                String fname = val.split(":")[0];
                boolean vis = Boolean.parseBoolean(val.split(":")[1]);
                boolean base = Boolean.parseBoolean(val.split(":")[2]);
                boolean over = Boolean.parseBoolean(val.split(":")[3]);
                EnumHelper.addEnum(ClowderFlag.class, (String)fname, (Class[])new Class[]{String.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE}, (Object[])new Object[]{fname, vis, base, over});
                System.out.println("Successfully added flag " + fname);
            }
            catch (Exception ex) {
                logger.error("Invalid config entry '" + val + "'");
            }
        }
        EnumHelper.addEnum(ClowderFlag.class, (String)"GETTY", (Class[])new Class[]{String.class, Boolean.TYPE}, (Object[])new Object[]{"getty", false});
        EnumHelper.addEnum(ClowderFlag.class, (String)"COMRADES", (Class[])new Class[]{String.class, Boolean.TYPE}, (Object[])new Object[]{"comrades", false});
        warpCost = MainRegistry.createConfigInt(config, "CLOWDER", "warpCost", "How much prestige a warp point costs to create", 25);
        territoryDelay = MainRegistry.createConfigInt(config, "CLOWDER", "territoryDelay", "How many ticks inbetween territory validation operations", 5);
        territoryAmount = MainRegistry.createConfigInt(config, "CLOWDER", "territoryAmount", "How many chunks are checked eaach operation", 50);
        prestigeDelay = MainRegistry.createConfigInt(config, "CLOWDER", "prestigeDelay", "How many ticks inbetween prestige updates (1h per default)", 72000);
        disableChests = MainRegistry.createConfigBool(config, "CLOWDER", "disableChests", "Whether chests should not be placable outside of claims", false);
        mold = MainRegistry.createConfigInt(config, "CLOWDER", "mold", "How many ticks cardboard boxes can remain loaded until rotting (5h by default)", 360000);
        freeRaid = MainRegistry.createConfigBool(config, "CLOWDER", "freeRaid", "Enabling this will cause all raidability checks to be ignored, everyone will alway be raidable", true);
        canBuildInWilderness = MainRegistry.createConfigBool(config, "CLOWDER", "canBuildInWilderness", "Whether players can place blocks in wilderness / unclaimed territory", true);
        bb_rng = MainRegistry.createConfigBool(config, "BOBBYBREAKER", "enableFineCalc", "Whether or not BB uses exact position values or rounded ones, exact values simulate RNG due to bomb spread and highly varying damage", false);
        customAnimalModels = MainRegistry.createConfigBool(config, "general", "customAnimalModels", "Replaces vanilla passive animal renderers with HFR custom models", false);
        Property prop_chatfilter = config.get("CHATFILTER", "enableChatFilter", false);
        prop_chatfilter.comment = "Enables the swear filter for chat";
        prop_chatfilter.setRequiresMcRestart(false);
        prop_chatfilter.setRequiresWorldRestart(false);
        chatfilter = prop_chatfilter.getBoolean(false);
        u2en = MainRegistry.createConfigBool(config, "STOCKMARKET", "u2enable", "Whether econ boost messages should be broadcasted", false);
        u1en = MainRegistry.createConfigBool(config, "STOCKMARKET", "u1enable", "Whether small econ boost messages should be broadcasted", false);
        d1en = MainRegistry.createConfigBool(config, "STOCKMARKET", "d1enable", "Whether small econ fall messages should be broadcasted", false);
        d2en = MainRegistry.createConfigBool(config, "STOCKMARKET", "d2enable", "Whether econ fall messages should be broadcasted", false);
        updateInterval = MainRegistry.createConfigInt(config, "STOCKMARKET", "updateInterval", "Time in seconds between market updates", 600);
        stockCap = MainRegistry.createConfigInt(config, "STOCKMARKET", "stockCap", "How many shares a player can own per stock", 50);
        enableStocks = MainRegistry.createConfigBool(config, "STOCKMARKET", "enableStocks", "Enables the stock market", false);
        mlpf = MainRegistry.createConfigInt(config, "ENTITYCONTROL", "MLPF", "How far the multi-layered pathfinder for zombs and creeps reaches", 0);
        caveCap = MainRegistry.createConfigInt(config, "ENTITYCONTROL", "caveCap_New", "Sets the maximum Y-coord where cave sickness kick in", -64);
        zombAI = MainRegistry.createConfigBool(config, "ENTITYCONTROL", "zombAI", "Enables advanced zombert AI", false);
        creepAI = MainRegistry.createConfigBool(config, "ENTITYCONTROL", "creepAI", "Enables advanced creeper AI", false);
        surfaceMobs = MainRegistry.createConfigBool(config, "ENTITYCONTROL", "surfaceMobs", "Forces hostiles to spawn on the surface", false);
        border = MainRegistry.createConfigBool(config, "WORLDBORDER", "enableBorder", "Toggles the world border", false);
        borderBuffer = MainRegistry.createConfigInt(config, "WORLDBORDER", "borderBuffer", "The width of the warning area", 100);
        borderPosX = MainRegistry.createConfigInt(config, "WORLDBORDER", "borderPosX", "World border in the positive X direction", 10000);
        borderNegX = MainRegistry.createConfigInt(config, "WORLDBORDER", "borderNegX", "World border in the negative X direction", -10000);
        borderPosZ = MainRegistry.createConfigInt(config, "WORLDBORDER", "borderPosZ", "World border in the positive Z direction", 10000);
        borderNegZ = MainRegistry.createConfigInt(config, "WORLDBORDER", "borderNegZ", "World border in the negative Z direction", -10000);
        coalChance = MainRegistry.createConfigDouble(config, "WORLD", "coalChance", "Chance for coal when stone is mined", 0.04);
        ironChance = MainRegistry.createConfigDouble(config, "WORLD", "ironChance", "Chance for iron when stone is mined", 0.05);
        goldChance = MainRegistry.createConfigDouble(config, "WORLD", "goldChance", "Chance for gold when stone is mined", 0.01);
        hfr_powerlog = MainRegistry.createConfigBool(config, "LOGGING", "hfrExtendedLogging", "Enables the HFR powerlogging(tm) feature which prints a shitton of debugging information", false);
        config.save();
        File schemDir = new File(event.getModConfigurationDirectory() + "/schematics");
        if (!schemDir.exists()) {
            schemDir.mkdir();
        }
        for (File f : schemDir.listFiles()) {
            if (!f.isFile() || !f.getName().endsWith(".schematic") || f.getName().split("_").length != 2) continue;
            Schematic schem = SchematicLoader.readFromFile(f);
            int val = Integer.parseInt(f.getName().split("_")[1].replace("_", "").replace(".schematic", ""));
            if (schem == null) continue;
            schem.value = val;
            schems.add(schem);
        }
    }

    private static int createConfigInt(Configuration config, String category, String name, String comment, int def) {
        Property prop = config.get(category, name, def);
        prop.comment = comment;
        return prop.getInt();
    }

    private static boolean createConfigBool(Configuration config, String category, String name, String comment, boolean def) {
        Property prop = config.get(category, name, def);
        prop.comment = comment;
        return prop.getBoolean();
    }

    private static double createConfigDouble(Configuration config, String category, String name, String comment, double def) {
        Property prop = config.get(category, name, def);
        prop.comment = comment;
        return prop.getDouble();
    }

    private static String[] createConfigStringList(Configuration config, String category, String name, String comment, String[] def) {
        Property prop = config.get(category, name, def);
        prop.comment = comment;
        return prop.getStringList();
    }

    private static void processBuffer() {
        for (String val : twilightBuffer) {
            try {
                String name = val.split(":")[0];
                Block b = Block.func_149684_b((String)name);
                if (b == null) {
                    try {
                        b = Block.func_149729_e((int)Integer.parseInt(name));
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
                if (b == null) {
                    b = RegistryUtil.getBlockByNameNoCaseOrPoint(name);
                }
                if (b == null) {
                    String nname = name.replaceFirst("tile", "tile.");
                    b = RegistryUtil.getBlockByNameNoCaseOrPoint(nname);
                }
                int hp = Integer.valueOf(val.split(":")[1]);
                if (b != null) {
                    zombWhitelist.add(new GriefEntry(b, hp));
                    continue;
                }
                logger.error("Invalid block entry '" + val.split(":")[0] + "'");
            }
            catch (Exception ex) {
                logger.error("Invalid config entry '" + val + "'");
            }
        }
        for (Integer i : t2Buffer) {
            Block b = Block.func_149729_e((int)i);
            if (b == Blocks.field_150350_a) continue;
            blastShields.add(b);
        }
    }

    static {
        worldGenMoon = new WorldGeneratorMoon();
        bonusPointLimit = 10;
        radarRange = 1000;
        radarBuffer = 30;
        radarAltitude = 55;
        radarConsumption = 2000;
        coalgenProduction = 200;
        windmillProduction = 500;
        waterwheelProduction = 100;
        dieselProduction = 1000;
        fPlaneAltitude = 40;
        fTankAltitude = 30;
        fOffset = 2;
        fieldBase = 100;
        fieldRange = 50;
        fieldHealth = 25;
        upRange = 16;
        upHealth = 50;
        fieldDet = 25;
        baseCooldown = 100;
        rangeCooldown = 100;
        exSpeed = 1.0;
        exWeight = 2.0;
        mult = 100;
        flanmult = 1.0;
        flancalc = true;
        abDelay = 40;
        abRange = 500;
        abSpeed = 0.125;
        empRadius = 100;
        empDuration = 6000;
        empParticle = 20;
        empSpecial = true;
        padBuffer = 100000000;
        padUse = 50000000;
        mHealth = 15;
        mDespawn = 5000;
        mSpawn = 6000;
        derrickBuffer = 100000;
        derrickUse = 1000;
        derrickLimiter = 250;
        derrickTimer = 50;
        refineryBuffer = 100000;
        refineryUse = 1000;
        refOil = 50;
        refHeavy = 20;
        refNaph = 15;
        refLight = 10;
        refPetro = 5;
        nukeRadius = 100;
        nukeKill = 250;
        nukeStrength = 5.0f;
        nukeDist = 5;
        nukeStep = 5;
        nukeSimple = false;
        nukeDamage = 100;
        mushLife = 300;
        mushScale = 80;
        fireDuration = 80;
        t1blast = 50;
        t1Damage = 100;
        t2blast = 100;
        t2Damage = 100;
        t3blast = 150;
        t3Damage = 100;
        superFishrate = 300;
        goodFishrate = 300;
        averageFishrate = 300;
        crapFishrate = 1000000;
        jamRate = 1000000;
        whaleChance = 0;
        uniRate = 180;
        uniJamRate = 900;
        temple = 1800;
        factoryRate = 180;
        factoryConsumption = 300;
        factoryJamRate = 900;
        coalRate = 60;
        coalJamRate = 1800;
        navalDamage = 100;
        railgunDamage = 100;
        railgunBuffer = 500000000;
        railgunUse = 250000000;
        mlpf = 0;
        caveCap = -64;
        crafting = 0;
        mudrate = 10;
        enableStocks = false;
        enableRadar = true;
        fabricateCost = 30;
        warpCost = 15;
        renameCost = 10;
        territoryDelay = 5;
        territoryAmount = 50;
        prestigeDelay = 72000;
        disbandDelay = 1728000;
        warDelay = 1200;
        disableChests = false;
        mold = 360000;
        freeRaid = true;
        canBuildInWilderness = true;
        bb_rng = false;
        chatfilter = false;
        customAnimalModels = false;
        freeRadar = false;
        sound = true;
        comparator = false;
        border = false;
        borderBuffer = 0;
        borderPosX = 0;
        borderNegX = 0;
        borderPosZ = 0;
        borderNegZ = 0;
        coalChance = 0.04;
        ironChance = 0.05;
        goldChance = 0.01;
        empID = 66;
        blast = new DamageSource("blast").func_94540_d().func_76348_h().func_151518_m();
        zyklon = new DamageSource("zyklon").func_76348_h().func_151518_m();
        wire = new DamageSource("wire");
        tab = new CreativeTabHFR(CreativeTabs.getNextID(), "tabHFR");
        smoothing = 0.0f;
        hfr_powerlog = false;
        sub = new HashMap();
        blastShields = new ArrayList<Block>();
        zombWhitelist = new ArrayList<GriefEntry>();
        controlList = new ArrayList<ControlEntry>();
        potionList = new ArrayList<PotionEntry>();
        immunityList = new ArrayList<ImmunityEntry>();
        t2Buffer = new ArrayList<Integer>();
        skeletonAIDS = false;
        skeletonHIV = 1.5f;
        zombAI = false;
        creepAI = false;
        surfaceMobs = false;
        u2 = new ArrayList<String>();
        u1 = new ArrayList<String>();
        d1 = new ArrayList<String>();
        d2 = new ArrayList<String>();
        u2en = false;
        u1en = false;
        d1en = false;
        d2en = false;
        updateInterval = 600;
        stockCap = 50;
        schems = new ArrayList<Schematic>();
    }

    public static class ImmunityEntry {
        String entity;
        String damage;

        public ImmunityEntry(String e, String atk) {
            this.entity = e;
            this.damage = atk;
        }

        public static List<String> getEntry(Entity e) {
            ArrayList<String> list = new ArrayList<String>();
            for (ImmunityEntry ent : immunityList) {
                if (!ent.entity.equals(EntityList.func_75621_b((Entity)e))) continue;
                list.add(ent.damage);
            }
            return list;
        }
    }

    public static class PotionEntry {
        int potion;
        int duration;
        int amplifier;
        String entity;

        public PotionEntry(String e, int potion, int duration, int amplifier) {
            this.entity = e;
            this.potion = potion;
            this.duration = duration;
            this.amplifier = amplifier;
        }

        public static int[] getEntry(Entity e) {
            for (PotionEntry ent : potionList) {
                if (!ent.entity.equals(EntityList.func_75621_b((Entity)e))) continue;
                return new int[]{ent.potion, ent.duration, ent.amplifier};
            }
            return null;
        }
    }

    public static class ControlEntry {
        int chance;
        String entity;

        public ControlEntry(String e, int chance) {
            this.entity = e;
            this.chance = chance;
        }

        public static int getEntry(Entity e) {
            for (ControlEntry ent : controlList) {
                if (!ent.entity.equals(EntityList.func_75621_b((Entity)e))) continue;
                return ent.chance;
            }
            return -1;
        }
    }

    public static class GriefEntry {
        int hp;
        Block block;

        public GriefEntry(Block b, int hp) {
            this.block = b;
            this.hp = hp;
        }

        public static int getEntry(Block b) {
            for (GriefEntry ent : zombWhitelist) {
                if (ent.block != b) continue;
                return ent.hp;
            }
            return -1;
        }
    }
}

