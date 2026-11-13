/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.ChunkCoordIntPair
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraftforge.common.ForgeChunkManager
 *  net.minecraftforge.common.ForgeChunkManager$Ticket
 *  net.minecraftforge.common.ForgeChunkManager$Type
 */
package com.flansmod.common.teams;

import com.flansmod.common.FlansMod;
import com.flansmod.common.teams.DeployLayoutEntry;
import com.flansmod.common.teams.ITeamBase;
import com.flansmod.common.teams.ITeamObject;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.teams.TileEntitySpawner;
import com.flansmod.common.teams.capturepoint.TileEntityCapturePoint;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.common.ForgeChunkManager;

public class TeamsMap {
    public static List<TeamsMap> mapList = new ArrayList<TeamsMap>();
    public String shortName;
    public String name;
    public ForgeChunkManager.Ticket chunkLoadingTicket;
    public ArrayList<ITeamBase> bases = new ArrayList();
    public int minPlayers = 0;
    public int maxPlayers = 1000000;
    public String deployImage = "russianSnowCity";
    public float deployImageMinU = 0.0f;
    public float deployImageMinV = 0.0f;
    public float deployImageMaxU = 1.0f;
    public float deployImageMaxV = 1.0f;
    private final Map<String, DeployLayoutEntry> deployLayout = new LinkedHashMap<String, DeployLayoutEntry>();
    private int[] mapBounds = new int[6];
    public Set<ChunkCoordIntPair> forcedChunks = new HashSet<ChunkCoordIntPair>();

    public TeamsMap(World world, String sn, String n, int[] mapBoundsInput) {
        this.shortName = sn;
        this.name = n;
        if (mapBoundsInput != null) {
            if (mapBoundsInput[0] >= mapBoundsInput[3]) {
                this.mapBounds[0] = mapBoundsInput[3];
                this.mapBounds[3] = mapBoundsInput[0];
            } else {
                this.mapBounds[3] = mapBoundsInput[3];
                this.mapBounds[0] = mapBoundsInput[0];
            }
            if (mapBoundsInput[1] >= mapBoundsInput[4]) {
                this.mapBounds[4] = mapBoundsInput[1];
                this.mapBounds[1] = mapBoundsInput[4];
            } else {
                this.mapBounds[4] = mapBoundsInput[4];
                this.mapBounds[1] = mapBoundsInput[1];
            }
            if (mapBoundsInput[2] >= mapBoundsInput[5]) {
                this.mapBounds[5] = mapBoundsInput[2];
                this.mapBounds[2] = mapBoundsInput[5];
            } else {
                this.mapBounds[5] = mapBoundsInput[5];
                this.mapBounds[2] = mapBoundsInput[2];
            }
        }
    }

    public int[] getMapBounds() {
        return this.mapBounds;
    }

    public boolean playerOutOfMapBounds(EntityPlayer player) {
        return player.field_70165_t < (double)this.mapBounds[0] || player.field_70165_t > (double)this.mapBounds[3] || player.field_70163_u < (double)this.mapBounds[1] || player.field_70163_u > (double)this.mapBounds[4] || player.field_70161_v < (double)this.mapBounds[2] || player.field_70161_v > (double)this.mapBounds[5];
    }

    public ArrayList<ITeamBase> getBasesPerTeam(int teamID) {
        ArrayList<ITeamBase> basesForThisTeam = new ArrayList<ITeamBase>();
        for (ITeamBase base : this.bases) {
            if (base.getOwnerID() != teamID) continue;
            basesForThisTeam.add(base);
        }
        return basesForThisTeam;
    }

    public void addBase(ITeamBase base) {
        if (base == null) {
            return;
        }
        this.removeDuplicateBaseReferences(base);
        if (!this.bases.contains(base)) {
            this.bases.add(base);
        }
    }

    public void addBaseFirstTime(ITeamBase base) {
        this.addBase(base);
        ChunkCoordIntPair c = new ChunkCoordIntPair((int)base.getPosX() >> 4, (int)base.getPosZ() >> 4);
        this.forcedChunks.add(c);
        if (this.isChunkLoadingActive()) {
            ForgeChunkManager.forceChunk((ForgeChunkManager.Ticket)this.chunkLoadingTicket, (ChunkCoordIntPair)c);
        }
        FlansMod.log("Added chunk at " + ((int)base.getPosX() >> 4) + ",  " + ((int)base.getPosZ() >> 4) + " to chunk loading ticket for base " + this.name);
    }

    public void removeBase(ITeamBase base) {
        if (this.bases == null) {
            FlansMod.log("Base array for map " + this.name + " null");
            return;
        }
        this.removeBaseReference(base);
        ChunkCoordIntPair coord = new ChunkCoordIntPair((int)base.getPosX() >> 4, (int)base.getPosZ() >> 4);
        this.forcedChunks.remove(coord);
        if (this.isChunkLoadingActive()) {
            ForgeChunkManager.unforceChunk((ForgeChunkManager.Ticket)this.chunkLoadingTicket, (ChunkCoordIntPair)coord);
        }
        FlansMod.log("Removed chunk at " + coord.field_77276_a + ", " + coord.field_77275_b + " from chunk loading ticket for base " + this.name);
    }

    public void removeBaseReference(ITeamBase base) {
        if (base == null || this.bases == null) {
            return;
        }
        this.bases.remove(base);
        this.removeDuplicateBaseReferences(base);
    }

    private void removeDuplicateBaseReferences(ITeamBase base) {
        if (base == null || this.bases == null) {
            return;
        }
        for (int i = this.bases.size() - 1; i >= 0; --i) {
            ITeamBase existing = this.bases.get(i);
            if (existing == base || !this.isSameBaseReference(existing, base)) continue;
            this.bases.remove(i);
        }
    }

    private boolean isSameBaseReference(ITeamBase first, ITeamBase second) {
        if (first == null || second == null) {
            return false;
        }
        if (first.getBaseID() != 0 && first.getBaseID() == second.getBaseID()) {
            return true;
        }
        World firstWorld = first.getWorld();
        World secondWorld = second.getWorld();
        if (firstWorld == null || secondWorld == null || firstWorld.field_73011_w.field_76574_g != secondWorld.field_73011_w.field_76574_g) {
            return false;
        }
        return MathHelper.func_76128_c((double)first.getPosX()) == MathHelper.func_76128_c((double)second.getPosX()) && MathHelper.func_76128_c((double)first.getPosY()) == MathHelper.func_76128_c((double)second.getPosY()) && MathHelper.func_76128_c((double)first.getPosZ()) == MathHelper.func_76128_c((double)second.getPosZ());
    }

    public void addObject(ITeamObject object) {
    }

    public void addObjectFirstTime(ITeamObject object) {
        if (!object.forceChunkLoading()) {
            return;
        }
        ChunkCoordIntPair c = new ChunkCoordIntPair((int)object.getPosX() >> 4, (int)object.getPosZ() >> 4);
        this.forcedChunks.add(c);
        if (this.isChunkLoadingActive()) {
            ForgeChunkManager.forceChunk((ForgeChunkManager.Ticket)this.chunkLoadingTicket, (ChunkCoordIntPair)c);
        }
    }

    public TeamsMap(World world, NBTTagCompound tags) {
        this.shortName = tags.func_74779_i("ShortName");
        this.name = tags.func_74779_i("Name");
        this.minPlayers = tags.func_74762_e("MinPlayers");
        this.maxPlayers = tags.func_74762_e("MaxPlayers");
        this.mapBounds = tags.func_74759_k("MapBounds");
        this.deployImage = tags.func_74764_b("DeployImage") ? tags.func_74779_i("DeployImage") : "russianSnowCity";
        this.deployImageMinU = tags.func_74764_b("DeployImageMinU") ? TeamsMap.clamp01(tags.func_74760_g("DeployImageMinU")) : 0.0f;
        this.deployImageMinV = tags.func_74764_b("DeployImageMinV") ? TeamsMap.clamp01(tags.func_74760_g("DeployImageMinV")) : 0.0f;
        this.deployImageMaxU = tags.func_74764_b("DeployImageMaxU") ? TeamsMap.clamp01(tags.func_74760_g("DeployImageMaxU")) : 1.0f;
        this.deployImageMaxV = tags.func_74764_b("DeployImageMaxV") ? TeamsMap.clamp01(tags.func_74760_g("DeployImageMaxV")) : 1.0f;
        this.normaliseDeployImageUVs();
        this.readDeployLayout(tags);
        this.readForcedChunks(tags);
    }

    public void writeToNBT(NBTTagCompound tags) {
        tags.func_74778_a("ShortName", this.shortName);
        tags.func_74778_a("Name", this.name);
        tags.func_74768_a("MinPlayers", this.minPlayers);
        tags.func_74768_a("MaxPlayers", this.maxPlayers);
        tags.func_74783_a("MapBounds", this.getMapBounds());
        tags.func_74778_a("DeployImage", this.deployImage == null || this.deployImage.length() == 0 ? "russianSnowCity" : this.deployImage);
        tags.func_74776_a("DeployImageMinU", this.deployImageMinU);
        tags.func_74776_a("DeployImageMinV", this.deployImageMinV);
        tags.func_74776_a("DeployImageMaxU", this.deployImageMaxU);
        tags.func_74776_a("DeployImageMaxV", this.deployImageMaxV);
        this.writeDeployLayout(tags);
        this.writeForcedChunks(tags);
    }

    private void writeForcedChunks(NBTTagCompound tags) {
        NBTTagList list = new NBTTagList();
        for (ChunkCoordIntPair c : this.forcedChunks) {
            NBTTagCompound chunkTags = new NBTTagCompound();
            chunkTags.func_74768_a("X", c.field_77276_a);
            chunkTags.func_74768_a("Z", c.field_77275_b);
            list.func_74742_a((NBTBase)chunkTags);
        }
        tags.func_74782_a("ForcedChunks", (NBTBase)list);
    }

    private void readForcedChunks(NBTTagCompound tags) {
        this.forcedChunks.clear();
        if (tags.func_74764_b("ForcedChunks")) {
            NBTTagList list = tags.func_150295_c("ForcedChunks", 10);
            for (int i = 0; i < list.func_74745_c(); ++i) {
                NBTTagCompound chunkTags = list.func_150305_b(i);
                this.forcedChunks.add(new ChunkCoordIntPair(chunkTags.func_74762_e("X"), chunkTags.func_74762_e("Z")));
            }
            return;
        }
        int count = tags.func_74762_e("ForcedCount");
        for (int i = 0; i < count; ++i) {
            int x = tags.func_74762_e("ForcedX_" + i);
            int z = tags.func_74762_e("ForcedZ_" + i);
            this.forcedChunks.add(new ChunkCoordIntPair(x, z));
        }
    }

    public void forceChunkLoading(ForgeChunkManager.Ticket ticket) {
        this.chunkLoadingTicket = ticket;
        for (ChunkCoordIntPair coord : this.forcedChunks) {
            ForgeChunkManager.forceChunk((ForgeChunkManager.Ticket)ticket, (ChunkCoordIntPair)coord);
            this.registerLoadedTeamData(ticket.world, coord);
        }
    }

    public void enableChunkLoading(World world) {
        if (world == null || this.isChunkLoadingActive()) {
            return;
        }
        ForgeChunkManager.Ticket ticket = ForgeChunkManager.requestTicket((Object)FlansMod.INSTANCE, (World)world, (ForgeChunkManager.Type)ForgeChunkManager.Type.NORMAL);
        if (ticket == null) {
            FlansMod.log("Failed to add chunk loading ticket for map " + this.shortName + " as Flan's Mod has run out");
            return;
        }
        ticket.getModData().func_74778_a("ShortName", this.shortName);
        this.forceChunkLoading(ticket);
        FlansMod.log("Enabled chunk loading for map " + this.shortName);
    }

    private void registerLoadedTeamData(World world, ChunkCoordIntPair coord) {
        if (world == null || world.field_72995_K || coord == null) {
            return;
        }
        world.func_72863_F().func_73158_c(coord.field_77276_a, coord.field_77275_b);
        Chunk chunk = world.func_72964_e(coord.field_77276_a, coord.field_77275_b);
        if (chunk == null) {
            return;
        }
        TeamsManager manager = TeamsManager.getInstance();
        for (List list : chunk.field_76645_j) {
            for (Entity entity : list) {
                if (entity instanceof ITeamBase) {
                    manager.registerBase((ITeamBase)entity);
                }
                if (!(entity instanceof ITeamObject)) continue;
                manager.registerObject((ITeamObject)entity);
            }
        }
        ArrayList<TileEntitySpawner> spawners = new ArrayList<TileEntitySpawner>();
        for (Object object : chunk.field_150816_i.values()) {
            if (object instanceof TileEntityCapturePoint) {
                ((TileEntityCapturePoint)object).func_145845_h();
                continue;
            }
            if (!(object instanceof TileEntitySpawner)) continue;
            spawners.add((TileEntitySpawner)object);
        }
        for (TileEntitySpawner spawner : spawners) {
            spawner.func_145845_h();
        }
    }

    public void disableChunkLoading(World world) {
        if (this.chunkLoadingTicket == null) {
            return;
        }
        for (ChunkCoordIntPair coord : new HashSet<ChunkCoordIntPair>(this.forcedChunks)) {
            try {
                ForgeChunkManager.unforceChunk((ForgeChunkManager.Ticket)this.chunkLoadingTicket, (ChunkCoordIntPair)coord);
            }
            catch (Exception exception) {}
        }
        try {
            ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)this.chunkLoadingTicket);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.chunkLoadingTicket = null;
        FlansMod.log("Disabled chunk loading for map " + this.shortName);
    }

    public boolean isChunkLoadingActive() {
        return this.chunkLoadingTicket != null;
    }

    public void unforceObjectChunk(ITeamObject object) {
        if (!this.isChunkLoadingActive()) {
            return;
        }
        ChunkCoordIntPair c = new ChunkCoordIntPair((int)object.getPosX() >> 4, (int)object.getPosZ() >> 4);
        ForgeChunkManager.unforceChunk((ForgeChunkManager.Ticket)this.chunkLoadingTicket, (ChunkCoordIntPair)c);
        this.forcedChunks.remove(c);
    }

    public List<DeployLayoutEntry> getDeployLayoutEntries() {
        return new ArrayList<DeployLayoutEntry>(this.deployLayout.values());
    }

    public DeployLayoutEntry getDeployLayoutEntry(String key) {
        return this.deployLayout.get(key);
    }

    public void setDeployLayoutEntry(String key, float x, float y) {
        if (key == null || key.length() == 0) {
            return;
        }
        this.deployLayout.put(key, new DeployLayoutEntry(key, x, y));
    }

    public void replaceDeployLayout(List<DeployLayoutEntry> entries) {
        this.deployLayout.clear();
        if (entries == null) {
            return;
        }
        for (DeployLayoutEntry entry : entries) {
            if (entry == null || entry.key.length() <= 0) continue;
            this.deployLayout.put(entry.key, entry);
        }
    }

    public void setDeployImageUVs(float minU, float minV, float maxU, float maxV) {
        this.deployImageMinU = TeamsMap.clamp01(minU);
        this.deployImageMinV = TeamsMap.clamp01(minV);
        this.deployImageMaxU = TeamsMap.clamp01(maxU);
        this.deployImageMaxV = TeamsMap.clamp01(maxV);
        this.normaliseDeployImageUVs();
    }

    private void writeDeployLayout(NBTTagCompound tags) {
        NBTTagList list = new NBTTagList();
        for (DeployLayoutEntry entry : this.deployLayout.values()) {
            NBTTagCompound entryTags = new NBTTagCompound();
            entryTags.func_74778_a("Key", entry.key);
            entryTags.func_74776_a("X", entry.x);
            entryTags.func_74776_a("Y", entry.y);
            list.func_74742_a((NBTBase)entryTags);
        }
        tags.func_74782_a("DeployLayout", (NBTBase)list);
    }

    private void readDeployLayout(NBTTagCompound tags) {
        this.deployLayout.clear();
        if (!tags.func_74764_b("DeployLayout")) {
            return;
        }
        NBTTagList list = tags.func_150295_c("DeployLayout", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            NBTTagCompound entryTags = list.func_150305_b(i);
            this.setDeployLayoutEntry(entryTags.func_74779_i("Key"), entryTags.func_74760_g("X"), entryTags.func_74760_g("Y"));
        }
    }

    private void normaliseDeployImageUVs() {
        float swap;
        if (this.deployImageMinU > this.deployImageMaxU) {
            swap = this.deployImageMinU;
            this.deployImageMinU = this.deployImageMaxU;
            this.deployImageMaxU = swap;
        }
        if (this.deployImageMinV > this.deployImageMaxV) {
            swap = this.deployImageMinV;
            this.deployImageMinV = this.deployImageMaxV;
            this.deployImageMaxV = swap;
        }
        if (this.deployImageMaxU - this.deployImageMinU < 0.02f) {
            if (this.deployImageMinU > 0.98f) {
                this.deployImageMinU = 0.98f;
            }
            this.deployImageMaxU = this.deployImageMinU + 0.02f;
        }
        if (this.deployImageMaxV - this.deployImageMinV < 0.02f) {
            if (this.deployImageMinV > 0.98f) {
                this.deployImageMinV = 0.98f;
            }
            this.deployImageMaxV = this.deployImageMinV + 0.02f;
        }
    }

    private static float clamp01(float value) {
        if (value < 0.0f) {
            return 0.0f;
        }
        if (value > 1.0f) {
            return 1.0f;
        }
        return value;
    }
}

