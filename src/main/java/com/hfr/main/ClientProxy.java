/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.registry.ClientRegistry
 *  cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler
 *  cpw.mods.fml.client.registry.RenderingRegistry
 *  cpw.mods.fml.relauncher.ReflectionHelper
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.client.particle.EntityBreakingFX
 *  net.minecraft.client.particle.EntityCloudFX
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.client.particle.EntityFireworkSparkFX
 *  net.minecraft.client.particle.EntityFlameFX
 *  net.minecraft.client.particle.EntityLargeExplodeFX
 *  net.minecraft.client.particle.EntityLavaFX
 *  net.minecraft.client.particle.EntityReddustFX
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderSnowball
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.passive.EntityChicken
 *  net.minecraft.entity.passive.EntityCow
 *  net.minecraft.entity.passive.EntityPig
 *  net.minecraft.entity.passive.EntitySheep
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 *  net.minecraftforge.client.IItemRenderer
 *  net.minecraftforge.client.MinecraftForgeClient
 *  net.minecraftforge.client.model.AdvancedModelLoader
 *  net.minecraftforge.client.model.IModelCustomLoader
 */
package com.hfr.main;

import com.hfr.effect.ParticleContrail;
import com.hfr.effect.ParticleMush;
import com.hfr.entity.EntityFarmer;
import com.hfr.entity.EntityNukeCloudSmall;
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
import com.hfr.handler.ExplosionSound;
import com.hfr.items.ModItems;
import com.hfr.loader.HmfModelLoader;
import com.hfr.main.EventHandlerClient;
import com.hfr.main.MainRegistry;
import com.hfr.main.ServerProxy;
import com.hfr.render.block.RenderBarbedWire;
import com.hfr.render.block.RenderBerliner;
import com.hfr.render.block.RenderControlRods;
import com.hfr.render.block.RenderHesco;
import com.hfr.render.block.RenderPalisade;
import com.hfr.render.block.RenderRBMK;
import com.hfr.render.block.RenderRope;
import com.hfr.render.block.RenderSandbags;
import com.hfr.render.block.RenderWall;
import com.hfr.render.entity.RenderBoxcar;
import com.hfr.render.entity.RenderEmpty;
import com.hfr.render.entity.RenderMissileGeneric;
import com.hfr.render.entity.RenderMissileHuge;
import com.hfr.render.entity.RenderMissileMartin;
import com.hfr.render.entity.RenderMissilePegasus;
import com.hfr.render.entity.RenderMissileSpear;
import com.hfr.render.entity.RenderMissileStrong;
import com.hfr.render.entity.RenderPakRocket;
import com.hfr.render.entity.RenderSmallNukeMK3;
import com.hfr.render.entity.RenderTom;
import com.hfr.render.hud.RenderFlagOverlay;
import com.hfr.render.hud.RenderRVIOverlay;
import com.hfr.render.hud.RenderRadarScreen;
import com.hfr.render.item.RenderFlaregun;
import com.hfr.render.item.RenderPak;
import com.hfr.render.living.RenderChicken;
import com.hfr.render.living.RenderCow;
import com.hfr.render.living.RenderFarmer;
import com.hfr.render.living.RenderPig;
import com.hfr.render.living.RenderSheep;
import com.hfr.render.mob.ModelBuffalo;
import com.hfr.render.mob.ModelChicken;
import com.hfr.render.mob.ModelPig;
import com.hfr.render.mob.ModelSheep;
import com.hfr.render.tileentity.RenderBlastDoor;
import com.hfr.render.tileentity.RenderBlastFurnace;
import com.hfr.render.tileentity.RenderBuilder;
import com.hfr.render.tileentity.RenderCap;
import com.hfr.render.tileentity.RenderChest;
import com.hfr.render.tileentity.RenderCoalGen;
import com.hfr.render.tileentity.RenderCoalMine;
import com.hfr.render.tileentity.RenderConquerer;
import com.hfr.render.tileentity.RenderDebug;
import com.hfr.render.tileentity.RenderDerrick;
import com.hfr.render.tileentity.RenderDieselGen;
import com.hfr.render.tileentity.RenderDisplay;
import com.hfr.render.tileentity.RenderDuct;
import com.hfr.render.tileentity.RenderEFurnace;
import com.hfr.render.tileentity.RenderEMP;
import com.hfr.render.tileentity.RenderFactory;
import com.hfr.render.tileentity.RenderFlag;
import com.hfr.render.tileentity.RenderFlagBig;
import com.hfr.render.tileentity.RenderFoundry;
import com.hfr.render.tileentity.RenderLaunch;
import com.hfr.render.tileentity.RenderMachineForceField;
import com.hfr.render.tileentity.RenderMill;
import com.hfr.render.tileentity.RenderNaval;
import com.hfr.render.tileentity.RenderNet;
import com.hfr.render.tileentity.RenderProp;
import com.hfr.render.tileentity.RenderRadar;
import com.hfr.render.tileentity.RenderRailgun;
import com.hfr.render.tileentity.RenderRefinery;
import com.hfr.render.tileentity.RenderRift;
import com.hfr.render.tileentity.RenderSawmill;
import com.hfr.render.tileentity.RenderTank;
import com.hfr.render.tileentity.RenderTemple;
import com.hfr.render.tileentity.RenderTurbine;
import com.hfr.render.tileentity.RenderUni;
import com.hfr.render.tileentity.RenderVaultDoor;
import com.hfr.render.tileentity.RenderWaterwheel;
import com.hfr.render.tileentity.RenderWindmill;
import com.hfr.rvi.RVICommon;
import com.hfr.tileentity.TileEntityDebug;
import com.hfr.tileentity.clowder.TileEntityCap;
import com.hfr.tileentity.clowder.TileEntityConquerer;
import com.hfr.tileentity.clowder.TileEntityFlag;
import com.hfr.tileentity.clowder.TileEntityFlagBig;
import com.hfr.tileentity.clowder.TileEntityOfficerChest;
import com.hfr.tileentity.machine.TileEntityBlastDoor;
import com.hfr.tileentity.machine.TileEntityCoalGen;
import com.hfr.tileentity.machine.TileEntityDieselGen;
import com.hfr.tileentity.machine.TileEntityDisplay;
import com.hfr.tileentity.machine.TileEntityDuct;
import com.hfr.tileentity.machine.TileEntityForceField;
import com.hfr.tileentity.machine.TileEntityFoundry;
import com.hfr.tileentity.machine.TileEntityMachineBlastFurnace;
import com.hfr.tileentity.machine.TileEntityMachineBuilder;
import com.hfr.tileentity.machine.TileEntityMachineCoalMine;
import com.hfr.tileentity.machine.TileEntityMachineDerrick;
import com.hfr.tileentity.machine.TileEntityMachineEFurnace;
import com.hfr.tileentity.machine.TileEntityMachineEMP;
import com.hfr.tileentity.machine.TileEntityMachineFactory;
import com.hfr.tileentity.machine.TileEntityMachineGrainmill;
import com.hfr.tileentity.machine.TileEntityMachineNet;
import com.hfr.tileentity.machine.TileEntityMachineRadar;
import com.hfr.tileentity.machine.TileEntityMachineRefinery;
import com.hfr.tileentity.machine.TileEntityMachineSawmill;
import com.hfr.tileentity.machine.TileEntityMachineTemple;
import com.hfr.tileentity.machine.TileEntityMachineTurbine;
import com.hfr.tileentity.machine.TileEntityMachineUni;
import com.hfr.tileentity.machine.TileEntityMachineWindmill;
import com.hfr.tileentity.machine.TileEntityRift;
import com.hfr.tileentity.machine.TileEntityTank;
import com.hfr.tileentity.machine.TileEntityVaultDoor;
import com.hfr.tileentity.machine.TileEntityWaterWheel;
import com.hfr.tileentity.prop.TileEntityProp;
import com.hfr.tileentity.prop.TileEntityStatue;
import com.hfr.tileentity.weapon.TileEntityLaunchPad;
import com.hfr.tileentity.weapon.TileEntityNaval;
import com.hfr.tileentity.weapon.TileEntityRailgun;
import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;
import cpw.mods.fml.client.registry.RenderingRegistry;
import cpw.mods.fml.relauncher.ReflectionHelper;
import java.awt.Desktop;
import java.net.URI;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EntityBreakingFX;
import net.minecraft.client.particle.EntityCloudFX;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.EntityFireworkSparkFX;
import net.minecraft.client.particle.EntityFlameFX;
import net.minecraft.client.particle.EntityLargeExplodeFX;
import net.minecraft.client.particle.EntityLavaFX;
import net.minecraft.client.particle.EntityReddustFX;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderSnowball;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraftforge.client.IItemRenderer;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.IModelCustomLoader;

public class ClientProxy
extends ServerProxy {
    public static KeyBinding toggleZoom = new KeyBinding("Toggle Radar Zoom", 33, "xRadar");
    public static KeyBinding incScale = new KeyBinding("Increase Radar Scale", 78, "xRadar");
    public static KeyBinding decScale = new KeyBinding("Decrease Radar Scale", 74, "xRadar");
    public static KeyBinding hideCoord = new KeyBinding("Hides radar target coords", 144, "xRadar");
    public static KeyBinding slbm = new KeyBinding("Access SLBM Menu", 0, "xRadar");
    public static KeyBinding filter = new KeyBinding("Toggle chat filter", 62, "xRadar");
    public static KeyBinding markers = new KeyBinding("Toggle resource markers", 0, "xRadar");
    public static KeyBinding flushLog = new KeyBinding("Flush extended debugging log", 0, "xRadar");

    @Override
    public void registerRenderInfo() {
        new EventHandlerClient().register();
        AdvancedModelLoader.registerModelHandler((IModelCustomLoader)new HmfModelLoader());
        RenderingRegistry.addNewArmourRendererPrefix((String)"5");
        RenderingRegistry.registerBlockHandler((ISimpleBlockRenderingHandler)new RenderRBMK());
        RenderingRegistry.registerBlockHandler((ISimpleBlockRenderingHandler)new RenderControlRods());
        RenderingRegistry.registerBlockHandler((ISimpleBlockRenderingHandler)new RenderPalisade());
        RenderingRegistry.registerBlockHandler((ISimpleBlockRenderingHandler)new RenderWall());
        RenderingRegistry.registerBlockHandler((ISimpleBlockRenderingHandler)new RenderBerliner());
        RenderingRegistry.registerBlockHandler((ISimpleBlockRenderingHandler)new RenderBarbedWire());
        RenderingRegistry.registerBlockHandler((ISimpleBlockRenderingHandler)new RenderSandbags());
        RenderingRegistry.registerBlockHandler((ISimpleBlockRenderingHandler)new RenderHesco());
        RenderingRegistry.registerBlockHandler((ISimpleBlockRenderingHandler)new RenderRope());
        ClientRegistry.registerKeyBinding((KeyBinding)toggleZoom);
        ClientRegistry.registerKeyBinding((KeyBinding)incScale);
        ClientRegistry.registerKeyBinding((KeyBinding)decScale);
        ClientRegistry.registerKeyBinding((KeyBinding)hideCoord);
        ClientRegistry.registerKeyBinding((KeyBinding)slbm);
        ClientRegistry.registerKeyBinding((KeyBinding)filter);
        ClientRegistry.registerKeyBinding((KeyBinding)markers);
        ClientRegistry.registerKeyBinding((KeyBinding)flushLog);
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineRadar.class, (TileEntitySpecialRenderer)new RenderRadar());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityForceField.class, (TileEntitySpecialRenderer)new RenderMachineForceField());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityVaultDoor.class, (TileEntitySpecialRenderer)new RenderVaultDoor());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityBlastDoor.class, (TileEntitySpecialRenderer)new RenderBlastDoor());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityLaunchPad.class, (TileEntitySpecialRenderer)new RenderLaunch());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityDebug.class, (TileEntitySpecialRenderer)new RenderDebug());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineDerrick.class, (TileEntitySpecialRenderer)new RenderDerrick());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineRefinery.class, (TileEntitySpecialRenderer)new RenderRefinery());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityRailgun.class, (TileEntitySpecialRenderer)new RenderRailgun());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityTank.class, (TileEntitySpecialRenderer)new RenderTank());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityNaval.class, (TileEntitySpecialRenderer)new RenderNaval());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityDuct.class, (TileEntitySpecialRenderer)new RenderDuct());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineNet.class, (TileEntitySpecialRenderer)new RenderNet());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityDisplay.class, (TileEntitySpecialRenderer)new RenderDisplay());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineBuilder.class, (TileEntitySpecialRenderer)new RenderBuilder());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineUni.class, (TileEntitySpecialRenderer)new RenderUni());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineEMP.class, (TileEntitySpecialRenderer)new RenderEMP());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityFlag.class, (TileEntitySpecialRenderer)new RenderFlag());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityCap.class, (TileEntitySpecialRenderer)new RenderCap());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityFlagBig.class, (TileEntitySpecialRenderer)new RenderFlagBig());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityProp.class, (TileEntitySpecialRenderer)new RenderProp());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityStatue.class, (TileEntitySpecialRenderer)new RenderProp());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineGrainmill.class, (TileEntitySpecialRenderer)new RenderMill());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineBlastFurnace.class, (TileEntitySpecialRenderer)new RenderBlastFurnace());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineCoalMine.class, (TileEntitySpecialRenderer)new RenderCoalMine());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityCoalGen.class, (TileEntitySpecialRenderer)new RenderCoalGen());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineFactory.class, (TileEntitySpecialRenderer)new RenderFactory());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineWindmill.class, (TileEntitySpecialRenderer)new RenderWindmill());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityWaterWheel.class, (TileEntitySpecialRenderer)new RenderWaterwheel());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityRift.class, (TileEntitySpecialRenderer)new RenderRift());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineTurbine.class, (TileEntitySpecialRenderer)new RenderTurbine());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineTemple.class, (TileEntitySpecialRenderer)new RenderTemple());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityConquerer.class, (TileEntitySpecialRenderer)new RenderConquerer());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityOfficerChest.class, (TileEntitySpecialRenderer)new RenderChest());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityFoundry.class, (TileEntitySpecialRenderer)new RenderFoundry());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineSawmill.class, (TileEntitySpecialRenderer)new RenderSawmill());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityDieselGen.class, (TileEntitySpecialRenderer)new RenderDieselGen());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityMachineEFurnace.class, (TileEntitySpecialRenderer)new RenderEFurnace());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileAT.class, (Render)new RenderMissileGeneric());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileGeneric.class, (Render)new RenderMissileGeneric());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileIncendiary.class, (Render)new RenderMissileGeneric());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileAntiBallistic.class, (Render)new RenderMissileGeneric());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileDecoy.class, (Render)new RenderMissileGeneric());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileStrong.class, (Render)new RenderMissileStrong());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileIncendiaryStrong.class, (Render)new RenderMissileStrong());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileEMPStrong.class, (Render)new RenderMissileStrong());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileBurst.class, (Render)new RenderMissileHuge());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileInferno.class, (Render)new RenderMissileHuge());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileNuclear.class, (Render)new RenderMissileHuge());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileMartin.class, (Render)new RenderMissileMartin());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissilePegasus.class, (Render)new RenderMissilePegasus());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileSpear.class, (Render)new RenderMissileSpear());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileShell.class, (Render)new RenderTom());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileDevon1.class, (Render)new RenderMissileSpear());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileDevon2.class, (Render)new RenderMissileSpear());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileDevon3.class, (Render)new RenderMissileSpear());
        RenderingRegistry.registerEntityRenderingHandler(EntityMissileCruise1.class, (Render)new RenderMissileSpear());
        RenderingRegistry.registerEntityRenderingHandler(EntityEMP.class, (Render)new RenderEmpty());
        RenderingRegistry.registerEntityRenderingHandler(EntityBlast.class, (Render)new RenderEmpty());
        RenderingRegistry.registerEntityRenderingHandler(EntityNukeCloudSmall.class, (Render)new RenderSmallNukeMK3());
        RenderingRegistry.registerEntityRenderingHandler(EntityRailgunBlast.class, (Render)new RenderTom());
        RenderingRegistry.registerEntityRenderingHandler(EntityShell.class, (Render)new RenderTom());
        RenderingRegistry.registerEntityRenderingHandler(EntityFlare.class, (Render)new RenderEmpty());
        RenderingRegistry.registerEntityRenderingHandler(EntityPak.class, (Render)new RenderPakRocket());
        RenderingRegistry.registerEntityRenderingHandler(EntityGrenadeGas.class, (Render)new RenderSnowball(ModItems.grenade_gas));
        RenderingRegistry.registerEntityRenderingHandler(EntityGrenadeNuclear.class, (Render)new RenderSnowball(ModItems.grenade_nuclear));
        RenderingRegistry.registerEntityRenderingHandler(EntityGrenadeBoxcar.class, (Render)new RenderBoxcar());
        RenderingRegistry.registerEntityRenderingHandler(EntityHook.class, (Render)new RenderSnowball(ModItems.hook));
        RenderingRegistry.registerEntityRenderingHandler(EntityFarmer.class, (Render)new RenderFarmer());
        if (MainRegistry.customAnimalModels) {
            RenderingRegistry.registerEntityRenderingHandler(EntityCow.class, (Render)new RenderCow(new ModelBuffalo(), 1.0f));
            RenderingRegistry.registerEntityRenderingHandler(EntityPig.class, (Render)new RenderPig(new ModelPig(), 1.0f));
            RenderingRegistry.registerEntityRenderingHandler(EntitySheep.class, (Render)new RenderSheep(new ModelSheep(), new ModelSheep.ModelSheepWooly(), 1.0f));
            RenderingRegistry.registerEntityRenderingHandler(EntityChicken.class, (Render)new RenderChicken(new ModelChicken(), 0.5f));
        }
        MinecraftForgeClient.registerItemRenderer((Item)ModItems.flaregun, (IItemRenderer)new RenderFlaregun());
        MinecraftForgeClient.registerItemRenderer((Item)ModItems.pakker, (IItemRenderer)new RenderPak());
    }

    @Override
    public boolean isPressed(int id) {
        switch (id) {
            case 0: {
                return toggleZoom.func_151468_f();
            }
            case 1: {
                return incScale.func_151468_f();
            }
            case 2: {
                return decScale.func_151468_f();
            }
            case 3: {
                return slbm.func_151468_f();
            }
            case 4: {
                return filter.func_151468_f();
            }
            case 5: {
                return markers.func_151468_f();
            }
            case 6: {
                return hideCoord.func_151468_f();
            }
        }
        return false;
    }

    @Override
    public void registerTileEntitySpecialRenderer() {
    }

    @Override
    public void howDoIUseTheZOMG(World world, double posX, double posY, double posZ, int type) {
        switch (type) {
            case 0: {
                ParticleContrail contrail = new ParticleContrail(Minecraft.func_71410_x().func_110434_K(), world, posX, posY, posZ);
                Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)contrail);
                break;
            }
            case 1: {
                EntityReddustFX fx = new EntityReddustFX(world, posX, posY, posZ, 0.19921875f, 0.25f, 0.46484375f);
                Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)fx);
                break;
            }
            case 2: {
                EntityReddustFX fx1 = new EntityReddustFX(world, posX, posY, posZ, 0.4140625f, 0.16015625f, 0.55859375f);
                Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)fx1);
                break;
            }
            case 3: {
                EntityReddustFX fx2 = new EntityReddustFX(world, posX, posY, posZ, 0.87109375f, 0.21484375f, 0.58203125f);
                Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)fx2);
                break;
            }
            case 4: {
                EntityLargeExplodeFX fx3 = new EntityLargeExplodeFX(Minecraft.func_71410_x().func_110434_K(), world, posX, posY, posZ, 0.0, 0.0, 0.0);
                Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)fx3);
                break;
            }
            case 5: {
                EntityCloudFX fx4 = new EntityCloudFX(world, posX, posY, posZ, 0.0, 0.0, 0.0);
                Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)fx4);
                break;
            }
            case 6: {
                EntityReddustFX fx5 = new EntityReddustFX(world, posX, posY, posZ, 0.0f, 0.0f, 0.0f);
                Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)fx5);
                break;
            }
            case 7: {
                ParticleMush mush = new ParticleMush(Minecraft.func_71410_x().func_110434_K(), world, posX, posY, posZ);
                Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)mush);
                break;
            }
        }
    }

    @Override
    public void spawnSFX(World world, double posX, double posY, double posZ, int type, Object payload) {
        int part = Minecraft.func_71410_x().field_71474_y.field_74362_aa;
        switch (type) {
            case 0: {
                int pow = 250;
                float angle = 25.0f;
                float base = 0.5f;
                for (int i = 0; i < pow; ++i) {
                    float momentum = base * world.field_73012_v.nextFloat();
                    float sway = (float)(pow - i) / (float)pow;
                    Vec3 vec = Vec3.func_72443_a((double)((Vec3)payload).field_72450_a, (double)((Vec3)payload).field_72448_b, (double)((Vec3)payload).field_72449_c);
                    vec.func_72446_c((float)((double)angle * world.field_73012_v.nextGaussian() * (double)sway * Math.PI / 180.0));
                    vec.func_72442_b((float)((double)angle * world.field_73012_v.nextGaussian() * (double)sway * Math.PI / 180.0));
                    EntityFireworkSparkFX blast = new EntityFireworkSparkFX(world, posX, posY, posZ, vec.field_72450_a * (double)momentum, vec.field_72448_b * (double)momentum, vec.field_72449_c * (double)momentum, Minecraft.func_71410_x().field_71452_i);
                    if (world.field_73012_v.nextBoolean()) {
                        blast.func_92044_a(35050);
                    } else {
                        blast.func_92044_a(5417190);
                    }
                    Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)blast);
                }
                break;
            }
            case 1: {
                if (!(payload instanceof int[])) {
                    return;
                }
                int[] pl = (int[])payload;
                if (pl.length != 5) {
                    return;
                }
                int x1 = pl[0];
                int z1 = pl[1];
                int x2 = pl[2];
                int z2 = pl[3];
                int color = pl[4];
                int a = 1;
                for (int i = 0; i < a; ++i) {
                    double xs = (double)x1 + (double)(x2 - x1) * world.field_73012_v.nextDouble();
                    double zs = (double)z1 + (double)(z2 - z1) * world.field_73012_v.nextDouble();
                    double ys = (double)world.func_72976_f((int)xs, (int)zs - 1) + 0.25;
                    EntityFireworkSparkFX blast = new EntityFireworkSparkFX(world, xs, ys, zs, 0.0, 0.4 * world.field_73012_v.nextGaussian() + 0.6, 0.0, Minecraft.func_71410_x().field_71452_i);
                    blast.func_92044_a(color);
                    Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)blast);
                }
                break;
            }
            case 3: {
                EntityBreakingFX cum = new EntityBreakingFX(world, posX, posY, posZ, Items.field_151126_ay);
                cum.field_70159_w = ((double[])payload)[0];
                cum.field_70181_x = ((double[])payload)[1];
                cum.field_70179_y = ((double[])payload)[2];
                Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)cum);
                break;
            }
        }
    }

    @Override
    public void spawnEFX(double posX, double posY, double posZ, float pow) {
        ExplosionSound.handleClient((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (int)posX, (int)posY, (int)posZ, pow);
    }

    @Override
    public void addBlip(float x, float y, float z, float posX, float posZ, int type, float Distance) {
        RenderRadarScreen.blips.add(new RenderRadarScreen.Blip(x, y, z, posX, posZ, type, Distance));
    }

    @Override
    public void addRVIs(List<RVICommon.Indicator> indicators) {
        RenderRVIOverlay.setIndicators(indicators);
    }

    @Override
    public void addRVIDeath(RVICommon.DeathTransition transition) {
        RenderRVIOverlay.addDeathTransition(transition);
    }

    @Override
    public void clearBlips(boolean sufficient, boolean enabled, int offset, int range) {
        RenderRadarScreen.blips.clear();
        RenderRadarScreen.sufficient = sufficient;
        EventHandlerClient.lastEnabled = enabled;
        EventHandlerClient.lastOffset = offset;
        EventHandlerClient.lastRange = range;
    }

    @Override
    public void updateFlag(ResourceLocation flag, ResourceLocation overlay, int color, String name, String title, Boolean holyland) {
        RenderFlagOverlay.flag = flag;
        RenderFlagOverlay.overlay = overlay;
        RenderFlagOverlay.color = color;
        RenderFlagOverlay.title = name;
        RenderFlagOverlay.zone = title;
        RenderFlagOverlay.startingTime = System.currentTimeMillis();
        RenderFlagOverlay.holyland = holyland;
    }

    @Override
    public void openURL(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    public void effectNT(NBTTagCompound nbt) {
        block8: {
            WorldClient world;
            String type;
            block7: {
                type = nbt.func_74779_i("type");
                world = Minecraft.func_71410_x().field_71441_e;
                if (type.equals("clowderNotif")) {
                    EventHandlerClient.lookup.put(nbt.func_74779_i("player"), nbt.func_74779_i("clowder"));
                    return;
                }
                if (!type.equals("resources")) break block7;
                int count = nbt.func_74762_e("count");
                for (int i = 0; i < count; ++i) {
                    int minX = nbt.func_74762_e("minX" + i);
                    int minZ = nbt.func_74762_e("minZ" + i);
                    int maxX = nbt.func_74762_e("maxX" + i);
                    int maxZ = nbt.func_74762_e("maxZ" + i);
                    int color = nbt.func_74762_e("color" + i);
                    EventHandlerClient.resourceBorders.add(new int[]{minX, minZ, maxX, maxZ, color});
                }
                break block8;
            }
            if (!type.equals("explosion")) break block8;
            try {
                EntityLavaFX flames;
                float strength = nbt.func_74760_g("strength");
                double x = nbt.func_74769_h("posX");
                double y = nbt.func_74769_h("posY") + 0.5;
                double z = nbt.func_74769_h("posZ");
                int i = 0;
                while ((float)i < strength * 10.0f) {
                    flames = new EntityFlameFX((World)world, x, y, z, world.field_73012_v.nextGaussian() * 0.1 * (double)strength, world.field_73012_v.nextGaussian() * 0.1 * (double)strength, world.field_73012_v.nextGaussian() * 0.1 * (double)strength);
                    ReflectionHelper.setPrivateValue(EntityFX.class, (Object)flames, (Object)100, (String[])new String[]{"particleMaxAge", "field_70547_e"});
                    Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)flames);
                    ++i;
                }
                i = 0;
                while ((float)i < strength * 25.0f) {
                    flames = new EntityLavaFX((World)world, x, y, z);
                    ReflectionHelper.setPrivateValue(EntityFX.class, (Object)flames, (Object)200, (String[])new String[]{"particleMaxAge", "field_70547_e"});
                    ReflectionHelper.setPrivateValue(Entity.class, (Object)flames, (Object)(world.field_73012_v.nextGaussian() * 0.1 * (double)strength), (String[])new String[]{"motionX", "field_70159_w"});
                    ReflectionHelper.setPrivateValue(Entity.class, (Object)flames, (Object)(world.field_73012_v.nextDouble() * 0.25 * (double)strength), (String[])new String[]{"motionY", "field_70181_x"});
                    ReflectionHelper.setPrivateValue(Entity.class, (Object)flames, (Object)(world.field_73012_v.nextGaussian() * 0.1 * (double)strength), (String[])new String[]{"motionZ", "field_70179_y"});
                    Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)flames);
                    ++i;
                }
                i = 0;
                while ((float)i < strength * 50.0f) {
                    flames = new EntityCloudFX((World)world, x, y, z, world.field_73012_v.nextGaussian() * 0.025 * (double)strength, world.field_73012_v.nextGaussian() * 0.025 * (double)strength, world.field_73012_v.nextGaussian() * 0.025 * (double)strength);
                    ReflectionHelper.setPrivateValue(EntityFX.class, (Object)flames, (Object)100, (String[])new String[]{"particleMaxAge", "field_70547_e"});
                    ReflectionHelper.setPrivateValue(EntityFX.class, (Object)flames, (Object)10, (String[])new String[]{"particleScale", "field_70544_f"});
                    ReflectionHelper.setPrivateValue(EntityCloudFX.class, (Object)flames, (Object)10, (String[])new String[]{"field_70569_a"});
                    Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)flames);
                    ++i;
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }
}

