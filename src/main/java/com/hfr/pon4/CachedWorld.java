/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.init.Blocks
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.world.ChunkCoordIntPair
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.BiomeGenBase
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.pon4;

import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.common.util.ForgeDirection;

public class CachedWorld
implements IBlockAccess {
    public final World world;
    public int dimension;
    ConcurrentHashMap<Long, Chunk> chunks = new ConcurrentHashMap();

    public CachedWorld(World world_) {
        this.world = world_;
        this.dimension = this.world.field_73011_w.field_76574_g;
    }

    void addChunk(Chunk chunk) {
        long key = ChunkCoordIntPair.func_77272_a((int)chunk.field_76635_g, (int)chunk.field_76647_h);
        this.chunks.put(key, chunk);
    }

    void removeChunk(Chunk chunk) {
        long key = ChunkCoordIntPair.func_77272_a((int)chunk.field_76635_g, (int)chunk.field_76647_h);
        this.chunks.remove(key);
    }

    public Chunk getChunk(int chunkX, int chunkZ) {
        long key = ChunkCoordIntPair.func_77272_a((int)chunkX, (int)chunkZ);
        return this.chunks.get(key);
    }

    public Block func_147439_a(int x, int y, int z) {
        int i1;
        int l;
        long key;
        Chunk chunk;
        Block block = Blocks.field_150350_a;
        if (y >= 0 && y < this.func_72800_K() && (chunk = this.chunks.get(key = ChunkCoordIntPair.func_77272_a((int)(l = x >> 4), (int)(i1 = z >> 4)))) != null) {
            block = chunk.func_150810_a(x & 0xF, y, z & 0xF);
        }
        return block;
    }

    public TileEntity func_147438_o(int x, int y, int z) {
        int l = x >> 4;
        int i1 = z >> 4;
        long key = ChunkCoordIntPair.func_77272_a((int)l, (int)i1);
        Chunk chunk = this.chunks.get(key);
        if (chunk == null) {
            return null;
        }
        return chunk.func_150806_e(x & 0xF, y, z & 0xF);
    }

    public int func_72802_i(int p_72802_1_, int p_72802_2_, int p_72802_3_, int p_72802_4_) {
        return 0;
    }

    public int func_72805_g(int x, int y, int z) {
        int i1;
        int l;
        long key;
        Chunk chunk;
        if (y >= 0 && y < this.func_72800_K() && (chunk = this.chunks.get(key = ChunkCoordIntPair.func_77272_a((int)(l = x >> 4), (int)(i1 = z >> 4)))) != null) {
            return chunk.func_76628_c(x & 0xF, y, z & 0xF);
        }
        return 0;
    }

    public int func_72879_k(int p_72879_1_, int p_72879_2_, int p_72879_3_, int p_72879_4_) {
        return 0;
    }

    public boolean func_147437_c(int x, int y, int z) {
        return this.func_147439_a(x, y, z).isAir((IBlockAccess)this, x, y, z);
    }

    public BiomeGenBase func_72807_a(int x, int z) {
        return null;
    }

    public int func_72800_K() {
        return this.world.field_73011_w.getActualHeight();
    }

    public boolean func_72806_N() {
        return false;
    }

    public boolean isSideSolid(int x, int y, int z, ForgeDirection side, boolean _default) {
        if (x < -30000000 || z < -30000000 || x >= 30000000 || z >= 30000000) {
            return _default;
        }
        return this.func_147439_a(x, y, z).isSideSolid((IBlockAccess)this, x, y, z, side);
    }
}

