/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$ClientTickEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$Phase
 *  cpw.mods.fml.relauncher.ReflectionHelper
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.audio.SoundEventAccessorComposite
 *  net.minecraft.client.audio.SoundHandler
 *  net.minecraft.client.audio.SoundManager
 *  net.minecraft.client.audio.SoundPoolEntry
 *  net.minecraft.client.gui.GuiIngameMenu
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.event.GuiOpenEvent
 *  net.minecraftforge.client.event.sound.SoundLoadEvent
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  paulscode.sound.SoundSystem
 *  paulscode.sound.SoundSystemConfig
 *  paulscode.sound.codecs.CodecJOrbis
 *  paulscode.sound.libraries.LibraryLWJGLOpenAL
 */
package com.flansmod.client;

import com.flansmod.client.RemoteDroneClientControl;
import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntityVehicle;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.relauncher.ReflectionHelper;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.audio.SoundManager;
import net.minecraft.client.audio.SoundPoolEntry;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.client.event.sound.SoundLoadEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.WorldEvent;
import paulscode.sound.SoundSystem;
import paulscode.sound.SoundSystemConfig;
import paulscode.sound.codecs.CodecJOrbis;
import paulscode.sound.libraries.LibraryLWJGLOpenAL;

@SideOnly(value=Side.CLIENT)
public class CustomSoundLoop {
    private static CustomSoundLoop instance;
    private SoundSystem soundSystem;
    private boolean initialized = false;
    private int ticksUntilReinit = 0;
    private Method newSourceMethod;
    private static final float idleRPM = 800.0f;
    private static final float maxRPM = 6000.0f;
    private static final float RPM_LERP_FACTOR = 0.1f;
    private static final double VOLUME_CURVE_EXP = 0.7;
    private static final float basePitch = 0.8f;
    private static final float pitchRange = 0.5f;
    private static final float idleVolume = 1.0f;
    private static final float volumeRange = 2.0f;
    private final Map<UUID, CustomLoopingSound> activeSounds = new ConcurrentHashMap<UUID, CustomLoopingSound>();

    public static void init() {
        if (instance == null) {
            instance = new CustomSoundLoop();
            MinecraftForge.EVENT_BUS.register((Object)instance);
            FMLCommonHandler.instance().bus().register((Object)instance);
        }
    }

    public static CustomSoundLoop get() {
        return instance;
    }

    private CustomSoundLoop() {
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            if (this.ticksUntilReinit > 0) {
                --this.ticksUntilReinit;
                return;
            }
            if ((this.soundSystem == null || this.newSourceMethod == null) && Minecraft.func_71410_x().field_71439_g != null) {
                try {
                    Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)new PositionedSoundRecord(new ResourceLocation("minecraft", "random.click"), 0.0f, 1.0f, 0.0f, 0.0f, 0.0f));
                    SoundManager mgr = CustomSoundLoop.findSoundManagerInstance();
                    this.soundSystem = (SoundSystem)ReflectionHelper.getPrivateValue(SoundManager.class, (Object)mgr, (String[])new String[]{"sndSystem", "field_148620_e"});
                    try {
                        SoundSystemConfig.addLibrary(LibraryLWJGLOpenAL.class);
                        SoundSystemConfig.setCodec((String)"ogg", CodecJOrbis.class);
                    }
                    catch (Throwable t) {
                        t.printStackTrace();
                    }
                    this.newSourceMethod = SoundSystem.class.getDeclaredMethod("newSource", Boolean.TYPE, String.class, URL.class, String.class, Boolean.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Integer.TYPE, Float.TYPE);
                    this.newSourceMethod.setAccessible(true);
                    if (this.soundSystem != null && this.newSourceMethod != null) {
                        this.initialized = true;
                        FlansMod.log("SoundSystem and newSourceMethod are ready");
                    } else {
                        FlansMod.log("SoundSystem or newSourceMethod are still null, will retry next tick...");
                    }
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (this.soundSystem != null && this.newSourceMethod != null) {
                for (CustomLoopingSound cls : this.activeSounds.values()) {
                    this.updateLoopingSound(cls);
                }
            }
        }
    }

    private static SoundManager findSoundManagerInstance() {
        SoundHandler sh = Minecraft.func_71410_x().func_147118_V();
        return (SoundManager)ReflectionHelper.getPrivateValue(SoundHandler.class, (Object)sh, (String[])new String[]{"sndManager", "field_147694_f"});
    }

    public void startLoopingSound(EntityDriveable driveable, String key, float range) {
        if (key == null || key.isEmpty()) {
            FlansMod.log("Tried to startEngineSound with null/empty key for driveable " + driveable.func_145782_y());
            return;
        }
        for (CustomLoopingSound cls : this.activeSounds.values()) {
            if (!CustomSoundLoop.matchesDriveable(cls, driveable) || !cls.baseKey.equals(key)) continue;
            cls.driveable = driveable;
            return;
        }
        CustomLoopingSound cls = new CustomLoopingSound(driveable, key, range);
        this.activeSounds.put(cls.id, cls);
    }

    public void stopLoopingSound(EntityDriveable driveable) {
        this.activeSounds.values().removeIf(cls -> {
            if (CustomSoundLoop.matchesDriveable(cls, driveable)) {
                if (cls.started && this.soundSystem != null) {
                    this.soundSystem.stop(cls.sourceName);
                }
                return true;
            }
            return false;
        });
    }

    public boolean isPlaying(EntityDriveable driveable) {
        for (CustomLoopingSound cls : this.activeSounds.values()) {
            if (!CustomSoundLoop.matchesDriveable(cls, driveable)) continue;
            return true;
        }
        return false;
    }

    public boolean isPlaying(EntityDriveable driveable, String key) {
        return this.activeSounds.values().stream().anyMatch(cls -> CustomSoundLoop.matchesDriveable(cls, driveable) && cls.baseKey.equals(key));
    }

    private static boolean matchesDriveable(CustomLoopingSound sound, EntityDriveable driveable) {
        if (sound.driveable == driveable) {
            return true;
        }
        return driveable instanceof EntityPlane && sound.driveable instanceof EntityPlane && sound.driveableId != null && sound.driveableId.equals(driveable.getPersistentID()) && (sound.listenerRelative || CustomSoundLoop.isLocalRemoteDrone(driveable));
    }

    private static URL getURLForSoundResource(final ResourceLocation loc) {
        String s = String.format("%s:%s:%s", "mcsounddomain", loc.func_110624_b(), loc.func_110623_a());
        URLStreamHandler handler = new URLStreamHandler(){

            @Override
            protected URLConnection openConnection(URL url) {
                return new URLConnection(url){

                    @Override
                    public void connect() throws IOException {
                    }

                    @Override
                    public InputStream getInputStream() throws IOException {
                        return Minecraft.func_71410_x().func_110442_L().func_110536_a(loc).func_110527_b();
                    }
                };
            }
        };
        try {
            return new URL((URL)null, s, handler);
        }
        catch (MalformedURLException e) {
            throw new Error("Failed to construct sound URL for " + loc, e);
        }
    }

    private void updateLoopingSound(CustomLoopingSound cls) {
        boolean shouldStop;
        if (this.soundSystem == null || this.newSourceMethod == null) {
            return;
        }
        EntityDriveable drv = cls.driveable;
        EntityPlane activeRemote = RemoteDroneClientControl.getActivePlane();
        if (drv instanceof EntityPlane && activeRemote != null && cls.driveableId != null && cls.driveableId.equals(activeRemote.getPersistentID()) && drv != activeRemote) {
            cls.driveable = activeRemote;
            drv = activeRemote;
        }
        boolean turning = false;
        if (drv.throttle == 0.0f && !(drv instanceof EntityPlane)) {
            turning = Math.abs(((EntityVehicle)drv).wheelsYaw) > 1.0f;
        }
        boolean localRemoteDrone = CustomSoundLoop.isLocalRemoteDrone(drv);
        boolean bl = shouldStop = drv.field_70128_L || !drv.func_70089_S() || !localRemoteDrone && !drv.field_70170_p.field_72996_f.contains(drv) || !localRemoteDrone && !drv.hasEnoughFuel() || Math.abs(drv.throttle) < 0.01f && !turning;
        if (shouldStop) {
            if (cls.started) {
                this.soundSystem.stop(cls.sourceName);
                this.soundSystem.removeSource(cls.sourceName);
                cls.started = false;
            }
            this.activeSounds.remove(cls.id);
            return;
        }
        float absTh = MathHelper.func_76131_a((float)Math.abs(drv.throttle), (float)0.0f, (float)1.0f);
        float targetRPM = 800.0f + absTh * 5200.0f;
        cls.currentRPM += (targetRPM - cls.currentRPM) * 0.1f;
        float rpmFrac = MathHelper.func_76131_a((float)((cls.currentRPM - 800.0f) / 5200.0f), (float)0.0f, (float)1.0f);
        float finalPitch = 0.8f + rpmFrac * 0.5f;
        float volumeFactor = (float)Math.pow(rpmFrac, 0.7);
        float engineVolume = 1.0f + volumeFactor * 2.0f;
        float x = (float)drv.field_70165_t;
        float y = (float)drv.field_70163_u + 2.5f;
        float z = (float)drv.field_70161_v;
        boolean remoteDroneListener = localRemoteDrone;
        if (cls.started && cls.listenerRelative != remoteDroneListener) {
            this.soundSystem.stop(cls.sourceName);
            this.soundSystem.removeSource(cls.sourceName);
            cls.started = false;
        }
        cls.listenerRelative = remoteDroneListener;
        if (remoteDroneListener) {
            EntityLivingBase listener = Minecraft.func_71410_x().field_71451_h;
            if (listener == null) {
                listener = Minecraft.func_71410_x().field_71439_g;
            }
            if (listener != null) {
                x = (float)listener.field_70165_t;
                y = (float)listener.field_70163_u;
                z = (float)listener.field_70161_v;
            }
        } else if (drv.seats != null && drv.seats[0] != null && drv.seats[0].field_70153_n != null) {
            x = (float)drv.seats[0].field_70153_n.field_70165_t;
            y = (float)drv.seats[0].field_70153_n.field_70163_u;
            z = (float)drv.seats[0].field_70153_n.field_70161_v;
        }
        if (cls.started && !this.soundSystem.playing(cls.sourceName)) {
            cls.started = false;
        }
        if (!cls.started) {
            try {
                SoundHandler sh = Minecraft.func_71410_x().func_147118_V();
                ResourceLocation soundKey = new ResourceLocation("flansmod", cls.baseKey);
                SoundEventAccessorComposite comp = sh.func_147680_a(soundKey);
                if (comp == null) {
                    throw new IllegalStateException("No sound composite");
                }
                SoundPoolEntry entry = comp.func_148720_g();
                if (entry == null) {
                    throw new IllegalStateException("No pool entry");
                }
                ResourceLocation rl = entry.func_148652_a();
                URL url = CustomSoundLoop.getURLForSoundResource(rl);
                int attModel = remoteDroneListener ? 0 : 2;
                this.newSourceMethod.invoke(this.soundSystem, false, cls.sourceName, url, rl.toString(), true, Float.valueOf(x), Float.valueOf(y), Float.valueOf(z), attModel, Float.valueOf(cls.maxRange));
                this.soundSystem.setPitch(cls.sourceName, finalPitch);
                this.soundSystem.setVolume(cls.sourceName, engineVolume);
                this.soundSystem.play(cls.sourceName);
                cls.started = true;
            }
            catch (Exception e) {
                e.printStackTrace();
                this.activeSounds.remove(cls.id);
            }
        } else {
            this.soundSystem.setPosition(cls.sourceName, x, y, z);
            this.soundSystem.setPitch(cls.sourceName, finalPitch);
            this.soundSystem.setVolume(cls.sourceName, engineVolume);
        }
    }

    public static boolean isLocalRemoteDrone(EntityDriveable driveable) {
        EntityPlane activeRemote = RemoteDroneClientControl.getActivePlane();
        return driveable instanceof EntityPlane && activeRemote != null && activeRemote.getPersistentID().equals(driveable.getPersistentID());
    }

    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent
    public void onGuiOpen(GuiOpenEvent event) {
        Minecraft mc = Minecraft.func_71410_x();
        if (!mc.func_71387_A()) {
            return;
        }
        boolean isPauseMenu = event.gui instanceof GuiIngameMenu;
        if (!isPauseMenu && event.gui != null) {
            return;
        }
        for (CustomLoopingSound cls : this.activeSounds.values()) {
            if (isPauseMenu) {
                this.soundSystem.pause(cls.sourceName);
                continue;
            }
            this.soundSystem.play(cls.sourceName);
        }
    }

    @SubscribeEvent
    public void onWorldUnload(WorldEvent.Unload event) {
        if (!event.world.field_72995_K) {
            return;
        }
        for (CustomLoopingSound cls : this.activeSounds.values()) {
            if (!cls.started) continue;
            this.soundSystem.stop(cls.sourceName);
            this.soundSystem.removeSource(cls.sourceName);
        }
        this.activeSounds.clear();
    }

    @SubscribeEvent
    public void onSoundLoad(SoundLoadEvent event) {
        FlansMod.log("Sound system was reloaded! Re-initializing...");
        this.ticksUntilReinit = 10;
        this.initialized = false;
        this.soundSystem = null;
        this.newSourceMethod = null;
    }

    private static class CustomLoopingSound {
        public final UUID id = UUID.randomUUID();
        public final String baseKey;
        public final float maxRange;
        public final String sourceName;
        public final UUID driveableId;
        public EntityDriveable driveable;
        public float currentRPM;
        public boolean started;
        public boolean listenerRelative;

        public CustomLoopingSound(EntityDriveable drv, String baseKey, float range) {
            this.baseKey = baseKey;
            this.maxRange = range;
            this.sourceName = "driveable.engine." + this.id;
            this.driveableId = drv.getPersistentID();
            this.driveable = drv;
            this.currentRPM = 800.0f;
            this.started = false;
            this.listenerRelative = false;
        }
    }
}

