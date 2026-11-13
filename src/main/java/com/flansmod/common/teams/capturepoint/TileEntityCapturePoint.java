/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.Entity
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.S35PacketUpdateTileEntity
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.flansmod.common.teams.capturepoint;

import com.flansmod.common.FlansMod;
import com.flansmod.common.teams.ITeamBase;
import com.flansmod.common.teams.ITeamCapturePoint;
import com.flansmod.common.teams.ITeamObject;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamObjectiveSnapshot;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.teams.TeamsMap;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class TileEntityCapturePoint
extends TileEntity
implements ITeamBase,
ITeamCapturePoint {
    private static final float SYNC_PROGRESS_STEP = 0.02f;
    private int baseID;
    private int defaultTeamID;
    private int ownerTeamID;
    private int capturingTeamID;
    private float captureProgress;
    private boolean contested;
    private boolean registered;
    private float lastSyncedProgress = -1.0f;
    private int lastSyncedOwner = Integer.MIN_VALUE;
    private int lastSyncedCapturing = Integer.MIN_VALUE;
    private boolean lastSyncedContested;
    private TeamsMap map;
    private String pendingMapShortName = "";
    private String name = "Capture Point";
    private char symbol = (char)65;
    private String flagTexture = "Neutral";
    private float renderYaw;
    private int captureRadius = 16;
    private final List<ITeamObject> objects = new ArrayList<ITeamObject>();
    private float clientRenderedProgress;
    private float clientProgressStart;
    private float clientProgressTarget;
    private long clientProgressStartTime;
    private boolean clientProgressInitialized;

    public void func_145845_h() {
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return;
        }
        this.ensureRegistered();
        this.resolvePendingMap();
    }

    public void ensureRegistered() {
        if (this.registered || this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return;
        }
        TeamsManager.getInstance().registerBase(this);
        this.registered = true;
    }

    private void resolvePendingMap() {
        if (this.map != null || this.pendingMapShortName == null || this.pendingMapShortName.length() == 0) {
            return;
        }
        TeamsMap loadedMap = TeamsManager.getInstance().maps.get(this.pendingMapShortName);
        if (loadedMap != null) {
            this.setMap(loadedMap);
        }
    }

    public void func_145841_b(NBTTagCompound tags) {
        super.func_145841_b(tags);
        tags.func_74768_a("ID", this.baseID);
        tags.func_74768_a("DefaultTeamID", this.defaultTeamID);
        tags.func_74778_a("Name", this.name);
        tags.func_74778_a("Symbol", String.valueOf(this.symbol));
        tags.func_74778_a("Map", this.map == null ? this.pendingMapShortName : this.map.shortName);
        tags.func_74776_a("RenderYaw", this.renderYaw);
        tags.func_74768_a("CaptureRadius", this.captureRadius);
    }

    public void func_145839_a(NBTTagCompound tags) {
        super.func_145839_a(tags);
        this.baseID = tags.func_74762_e("ID");
        this.defaultTeamID = tags.func_74762_e("DefaultTeamID");
        this.resetRuntimeCaptureState();
        this.name = tags.func_74764_b("Name") ? tags.func_74779_i("Name") : "Capture Point";
        String symbolText = tags.func_74779_i("Symbol");
        this.symbol = (char)(symbolText.length() == 0 ? 65 : (int)TileEntityCapturePoint.normalizeSymbol(symbolText.charAt(0)));
        this.pendingMapShortName = tags.func_74779_i("Map");
        this.renderYaw = tags.func_74764_b("RenderYaw") ? tags.func_74760_g("RenderYaw") : 0.0f;
        this.captureRadius = tags.func_74764_b("CaptureRadius") ? MathHelper.func_76125_a((int)tags.func_74762_e("CaptureRadius"), (int)1, (int)256) : 16;
        TeamsMap loadedMap = TeamsManager.getInstance().maps.get(this.pendingMapShortName);
        if (loadedMap != null) {
            this.setMap(loadedMap);
        }
    }

    public Packet func_145844_m() {
        NBTTagCompound tags = new NBTTagCompound();
        tags.func_74768_a("ID", this.baseID);
        tags.func_74768_a("DefaultTeamID", this.defaultTeamID);
        tags.func_74768_a("OwnerTeamID", this.ownerTeamID);
        tags.func_74768_a("CapturingTeamID", this.capturingTeamID);
        tags.func_74776_a("CaptureProgress", this.captureProgress);
        tags.func_74757_a("Contested", this.contested);
        tags.func_74778_a("Name", this.name);
        tags.func_74778_a("Symbol", String.valueOf(this.symbol));
        tags.func_74778_a("Map", this.map == null ? this.pendingMapShortName : this.map.shortName);
        tags.func_74778_a("FlagTexture", this.getRenderFlagTexture());
        tags.func_74776_a("RenderYaw", this.renderYaw);
        tags.func_74768_a("CaptureRadius", this.captureRadius);
        return new S35PacketUpdateTileEntity(this.field_145851_c, this.field_145848_d, this.field_145849_e, 1, tags);
    }

    public void onDataPacket(NetworkManager net, S35PacketUpdateTileEntity packet) {
        NBTTagCompound tags = packet.func_148857_g();
        this.baseID = tags.func_74762_e("ID");
        this.defaultTeamID = tags.func_74762_e("DefaultTeamID");
        this.ownerTeamID = tags.func_74762_e("OwnerTeamID");
        this.capturingTeamID = tags.func_74762_e("CapturingTeamID");
        this.captureProgress = MathHelper.func_76131_a((float)tags.func_74760_g("CaptureProgress"), (float)0.0f, (float)1.0f);
        this.updateClientProgressTarget(this.captureProgress);
        this.contested = tags.func_74767_n("Contested");
        this.name = tags.func_74779_i("Name");
        String symbolText = tags.func_74779_i("Symbol");
        this.symbol = (char)(symbolText.length() == 0 ? 65 : (int)TileEntityCapturePoint.normalizeSymbol(symbolText.charAt(0)));
        this.pendingMapShortName = tags.func_74779_i("Map");
        this.flagTexture = tags.func_74779_i("FlagTexture");
        this.renderYaw = tags.func_74760_g("RenderYaw");
        this.captureRadius = tags.func_74764_b("CaptureRadius") ? MathHelper.func_76125_a((int)tags.func_74762_e("CaptureRadius"), (int)1, (int)256) : 16;
    }

    public void markSettingsChanged() {
        this.func_70296_d();
        this.syncToClients();
    }

    private void resetRuntimeCaptureState() {
        this.ownerTeamID = this.defaultTeamID;
        this.capturingTeamID = 0;
        this.captureProgress = this.ownerTeamID == 0 ? 0.0f : 1.0f;
        this.contested = false;
        this.updateFlagTexture();
    }

    public void setCaptureState(int newOwnerTeamID, int newCapturingTeamID, float newCaptureProgress, boolean newContested) {
        int oldOwnerTeamID = this.ownerTeamID;
        this.ownerTeamID = newOwnerTeamID;
        this.capturingTeamID = newCapturingTeamID;
        this.captureProgress = MathHelper.func_76131_a((float)newCaptureProgress, (float)0.0f, (float)1.0f);
        this.contested = newContested;
        this.updateFlagTexture();
        if (oldOwnerTeamID != this.ownerTeamID) {
            this.notifyObjectsOfCapture();
        }
        this.func_70296_d();
        if (this.shouldSyncCaptureState()) {
            this.syncToClients();
        }
    }

    private void notifyObjectsOfCapture() {
        for (ITeamObject object : this.objects) {
            if (object == null) continue;
            object.onBaseCapture(this.ownerTeamID);
        }
    }

    private boolean shouldSyncCaptureState() {
        if (this.ownerTeamID != this.lastSyncedOwner || this.capturingTeamID != this.lastSyncedCapturing || this.contested != this.lastSyncedContested) {
            return true;
        }
        return Math.abs(this.captureProgress - this.lastSyncedProgress) >= 0.02f;
    }

    private void syncToClients() {
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return;
        }
        this.lastSyncedOwner = this.ownerTeamID;
        this.lastSyncedCapturing = this.capturingTeamID;
        this.lastSyncedContested = this.contested;
        this.lastSyncedProgress = this.captureProgress;
        this.field_145850_b.func_147471_g(this.field_145851_c, this.field_145848_d, this.field_145849_e);
        FlansMod.getPacketHandler().sendToDimension(this.func_145844_m(), this.field_145850_b.field_73011_w.field_76574_g);
    }

    public void updateFlagTexture() {
        Team team = TeamsManager.getInstance().getTeam(this.ownerTeamID != 0 ? this.ownerTeamID : this.capturingTeamID);
        this.flagTexture = team != null && team.victoryFlagTexture != null && team.victoryFlagTexture.length() > 0 ? team.victoryFlagTexture : "Neutral";
    }

    public String getRenderFlagTexture() {
        if (this.flagTexture == null || this.flagTexture.length() == 0) {
            return "Neutral";
        }
        return this.flagTexture;
    }

    public boolean hasCustomRenderFlagTexture() {
        return this.getRenderFlagTexture() != null && !"Neutral".equals(this.getRenderFlagTexture());
    }

    public int getRenderTeamColour() {
        Team team = TeamsManager.getInstance().getTeam(this.ownerTeamID != 0 ? this.ownerTeamID : this.capturingTeamID);
        if (team != null) {
            return team.teamColour;
        }
        switch (this.ownerTeamID != 0 ? this.ownerTeamID : this.capturingTeamID) {
            case 1: {
                return 0x404040;
            }
            case 2: {
                return 10584063;
            }
            case 3: {
                return 16744374;
            }
        }
        return 0x808080;
    }

    public int getRenderTeamID() {
        return this.ownerTeamID != 0 ? this.ownerTeamID : this.capturingTeamID;
    }

    public void setPlacementYaw(float yaw) {
        this.renderYaw = TileEntityCapturePoint.normalizeYaw(yaw);
        this.markSettingsChanged();
    }

    public float getRenderYaw() {
        return this.renderYaw;
    }

    public int getCaptureRadius() {
        return this.captureRadius;
    }

    public void setCaptureRadius(int radius) {
        this.captureRadius = MathHelper.func_76125_a((int)radius, (int)1, (int)256);
    }

    private static float normalizeYaw(float yaw) {
        if ((yaw %= 360.0f) < 0.0f) {
            yaw += 360.0f;
        }
        return yaw;
    }

    public float getInterpolatedRenderProgress(float partialTicks) {
        if (!this.clientProgressInitialized) {
            this.clientRenderedProgress = this.captureProgress;
            this.clientProgressStart = this.captureProgress;
            this.clientProgressTarget = this.captureProgress;
            this.clientProgressStartTime = System.currentTimeMillis();
            this.clientProgressInitialized = true;
        }
        float elapsed = (float)(System.currentTimeMillis() - this.clientProgressStartTime) / 550.0f;
        float t = MathHelper.func_76131_a((float)elapsed, (float)0.0f, (float)1.0f);
        this.clientRenderedProgress = this.clientProgressStart + (this.clientProgressTarget - this.clientProgressStart) * t;
        return this.clientRenderedProgress;
    }

    private void updateClientProgressTarget(float target) {
        if (!this.clientProgressInitialized) {
            this.clientRenderedProgress = target;
            this.clientProgressStart = target;
            this.clientProgressTarget = target;
            this.clientProgressStartTime = System.currentTimeMillis();
            this.clientProgressInitialized = true;
            return;
        }
        this.clientProgressStart = this.getInterpolatedRenderProgress(0.0f);
        this.clientProgressTarget = target;
        this.clientProgressStartTime = System.currentTimeMillis();
    }

    public void onBlockDestroyed() {
        if (this.map != null) {
            this.map.removeBase(this);
        }
        TeamsManager.getInstance().unregisterBase(this);
        this.map = null;
        this.registered = false;
    }

    public void func_145843_s() {
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            if (this.map != null) {
                this.map.removeBaseReference(this);
            }
            TeamsManager.getInstance().unregisterBase(this);
            this.registered = false;
        }
        super.func_145843_s();
    }

    @Override
    public void destroy() {
        this.onBlockDestroyed();
        if (this.field_145850_b != null) {
            this.field_145850_b.func_147449_b(this.field_145851_c, this.field_145848_d, this.field_145849_e, Blocks.field_150350_a);
        }
    }

    @Override
    public void setBaseID(int id) {
        this.baseID = id;
    }

    @Override
    public int getBaseID() {
        return this.baseID;
    }

    @Override
    public int getDefaultOwnerID() {
        return this.defaultTeamID;
    }

    @Override
    public void setDefaultOwnerID(int id) {
        this.defaultTeamID = id;
        for (ITeamObject object : this.objects) {
            object.onBaseSet(id);
        }
    }

    @Override
    public int getOwnerID() {
        return this.ownerTeamID;
    }

    @Override
    public void setOwnerID(int id) {
        this.ownerTeamID = id;
        this.updateFlagTexture();
        this.markSettingsChanged();
    }

    @Override
    public void startRound() {
        this.resetRuntimeCaptureState();
        this.notifyObjectsOfCapture();
        this.syncToClients();
    }

    @Override
    public void roundCleanup() {
        this.startRound();
    }

    @Override
    public TeamsMap getMap() {
        return this.map;
    }

    @Override
    public void setMap(TeamsMap newMap) {
        if (newMap == null) {
            this.pendingMapShortName = "";
            return;
        }
        if (this.map != null && this.map != newMap) {
            this.map.removeBase(this);
        }
        this.map = newMap;
        this.pendingMapShortName = newMap.shortName;
        if (!newMap.bases.contains(this)) {
            newMap.addBase(this);
        }
        this.markSettingsChanged();
    }

    @Override
    public void setMapFirstTime(TeamsMap newMap) {
        if (newMap == null) {
            FlansMod.log("Capture point given invalid map");
            return;
        }
        if (this.map != null && this.map != newMap) {
            this.map.removeBase(this);
        }
        this.map = newMap;
        this.pendingMapShortName = newMap.shortName;
        if (!newMap.bases.contains(this)) {
            newMap.addBaseFirstTime(this);
        }
        this.markSettingsChanged();
    }

    @Override
    public List<ITeamObject> getObjects() {
        return this.objects;
    }

    @Override
    public void addObject(ITeamObject object) {
        if (object != null && !this.objects.contains(object)) {
            this.objects.add(object);
        }
    }

    @Override
    public void tick() {
    }

    @Override
    public Entity getEntity() {
        return null;
    }

    @Override
    public double getPosX() {
        return (double)this.field_145851_c + 0.5;
    }

    @Override
    public double getPosY() {
        return (double)this.field_145848_d + 0.5;
    }

    @Override
    public double getPosZ() {
        return (double)this.field_145849_e + 0.5;
    }

    @Override
    public World getWorld() {
        return this.field_145850_b;
    }

    @Override
    public ITeamObject getFlag() {
        return null;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void setName(String newName) {
        this.name = newName == null || newName.length() == 0 ? "Capture Point" : newName;
    }

    public char getSymbol() {
        return this.symbol;
    }

    public void setSymbol(char newSymbol) {
        this.symbol = TileEntityCapturePoint.normalizeSymbol(newSymbol);
    }

    private static char normalizeSymbol(char value) {
        char upper = Character.toUpperCase(value);
        if (upper < 'A' || upper > 'E') {
            return 'A';
        }
        return upper;
    }

    @Override
    public int getCapturePointID() {
        return this.getBaseID();
    }

    @Override
    public String getCapturePointName() {
        return this.getName();
    }

    @Override
    public int getOwnerTeamID() {
        return this.ownerTeamID;
    }

    @Override
    public int getCapturingTeamID() {
        return this.capturingTeamID;
    }

    @Override
    public float getCaptureProgress() {
        return this.captureProgress;
    }

    @Override
    public boolean isContested() {
        return this.contested;
    }

    @Override
    public boolean canSpawnForTeam(Team team) {
        return team != null && this.getTeamID(team) == this.ownerTeamID && this.getSpawnPoint(team) != null;
    }

    @Override
    public Vec3 getSpawnPoint(Team team) {
        for (ITeamObject object : this.objects) {
            if (object == null || !object.isSpawnPoint()) continue;
            return Vec3.func_72443_a((double)object.getPosX(), (double)object.getPosY(), (double)object.getPosZ());
        }
        return null;
    }

    @Override
    public TeamObjectiveSnapshot createObjectiveSnapshot() {
        return new TeamObjectiveSnapshot(this.baseID, String.valueOf(this.symbol) + " - " + this.name, this.ownerTeamID, this.capturingTeamID, this.captureProgress, this.contested, this.getSpawnPoint(null) != null, this.captureRadius, this.getPosX(), this.getPosY(), this.getPosZ());
    }

    private int getTeamID(Team team) {
        if (team == Team.spectators) {
            return 1;
        }
        if (TeamsManager.getInstance().currentRound != null && TeamsManager.getInstance().currentRound.teams != null) {
            Team[] teams = TeamsManager.getInstance().currentRound.teams;
            for (int i = 0; i < teams.length; ++i) {
                if (teams[i] != team) continue;
                return i + 2;
            }
        }
        return 0;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 19600.0;
    }
}

