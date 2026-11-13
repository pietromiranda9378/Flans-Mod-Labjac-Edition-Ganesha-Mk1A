/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.hfr.pon4;

import com.hfr.pon4.CachedWorld;
import com.hfr.pon4.WorldController;
import com.hfr.util.FourInts;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ExplosionNukeRay {
    List<FloatTriplet> affectedBlocks = new ArrayList<FloatTriplet>();
    int posX;
    int posY;
    int posZ;
    Random rand = new Random();
    CachedWorld world;
    int strength;
    int processed;
    int length;
    int startY;
    int startCir;
    public boolean isAusf3Complete = false;

    public ExplosionNukeRay(World world, int x, int y, int z, int strength, int length) {
        this.world = WorldController.getWorld(world.field_73011_w.field_76574_g);
        this.posX = x;
        this.posY = y;
        this.posZ = z;
        this.strength = strength;
        this.length = length;
        this.startY = 0;
        this.startCir = 0;
    }

    public List<FourInts> processTipCNB(int count) {
        int processedBlocks = 0;
        int braker = 0;
        ArrayList<FourInts> poss = new ArrayList<FourInts>();
        for (int l = 0; l < Integer.MAX_VALUE; ++l) {
            if (processedBlocks >= count) {
                return poss;
            }
            if (braker >= count * 50) {
                return poss;
            }
            if (l > this.affectedBlocks.size() - 1) break;
            if (this.affectedBlocks.isEmpty()) {
                return poss;
            }
            int in = this.affectedBlocks.size() - 1;
            float x = this.affectedBlocks.get((int)in).xCoord;
            float y = this.affectedBlocks.get((int)in).yCoord;
            float z = this.affectedBlocks.get((int)in).zCoord;
            poss.add(new FourInts((int)x, (int)y, (int)z, this.world.dimension));
            Vec3 vec = Vec3.func_72443_a((double)(x - (float)this.posX), (double)(y - (float)this.posY), (double)(z - (float)this.posZ));
            double pX = vec.field_72450_a / vec.func_72433_c();
            double pY = vec.field_72448_b / vec.func_72433_c();
            double pZ = vec.field_72449_c / vec.func_72433_c();
            int i = 0;
            while ((double)i < vec.func_72433_c()) {
                int x0 = (int)((double)this.posX + pX * (double)i);
                int y0 = (int)((double)this.posY + pY * (double)i);
                int z0 = (int)((double)this.posZ + pZ * (double)i);
                if (!this.world.func_147437_c(x0, y0, z0)) {
                    poss.add(new FourInts(x0, y0, z0, this.world.dimension));
                    ++processedBlocks;
                }
                ++braker;
                ++i;
            }
            this.affectedBlocks.remove(in);
        }
        this.processed += count;
        return poss;
    }

    public void collectTipMk4_5(int count) {
        int amountProcessed = 0;
        double bow = Math.PI * (double)this.strength;
        double bowCount = Math.ceil(bow);
        int v = this.startY;
        while ((double)v <= bowCount) {
            float part = (float)(Math.PI / bow);
            float rot = part * (float)(-v);
            Vec3 heightVec = Vec3.func_72443_a((double)0.0, (double)(-this.strength), (double)0.0);
            heightVec.func_72446_c(rot);
            double y = heightVec.field_72448_b;
            double sectionRad = Math.sqrt(Math.pow(this.strength, 2.0) - Math.pow(y, 2.0));
            double circumference = Math.PI * 2 * sectionRad;
            int r = this.startCir;
            while ((double)r < circumference) {
                Vec3 vec = Vec3.func_72443_a((double)sectionRad, (double)y, (double)0.0);
                vec = vec.func_72432_b();
                vec.func_72442_b((float)(360.0 / circumference * (double)r));
                int length = (int)Math.ceil(this.strength);
                float res = this.strength;
                FloatTriplet lastPos = null;
                for (int i = 0; i < length && i <= this.length; ++i) {
                    float x0 = (float)((double)this.posX + vec.field_72450_a * (double)i);
                    float y0 = (float)((double)this.posY + vec.field_72448_b * (double)i);
                    float z0 = (float)((double)this.posZ + vec.field_72449_c * (double)i);
                    double fac = 100.0 - (double)i / (double)length * 100.0;
                    res = !this.world.func_147439_a((int)x0, (int)y0, (int)z0).func_149688_o().func_76224_d() ? (float)((double)res - Math.pow(this.world.func_147439_a((int)x0, (int)y0, (int)z0).func_149638_a(null), 7.5 - fac)) : (float)((double)res - Math.pow(Blocks.field_150350_a.func_149638_a(null), 7.5 - (fac *= 0.07)));
                    if (res > 0.0f && this.world.func_147439_a((int)x0, (int)y0, (int)z0) != Blocks.field_150350_a) {
                        lastPos = new FloatTriplet(x0, y0, z0);
                    }
                    if (!(res <= 0.0f) && i + 1 < this.length) continue;
                    if (this.affectedBlocks.size() >= 2147483547 || lastPos == null) break;
                    this.affectedBlocks.add(new FloatTriplet(lastPos.xCoord, lastPos.yCoord, lastPos.zCoord));
                    break;
                }
                if (++amountProcessed >= count) {
                    this.startY = v;
                    ++this.startCir;
                    return;
                }
                ++r;
            }
            ++v;
        }
        this.isAusf3Complete = true;
    }

    public void deleteStorage() {
        this.affectedBlocks.clear();
    }

    public int getStoredSize() {
        return this.affectedBlocks.size();
    }

    public int getProgress() {
        return this.processed;
    }

    public class FloatTriplet {
        public float xCoord;
        public float yCoord;
        public float zCoord;

        public FloatTriplet(float x, float y, float z) {
            this.xCoord = x;
            this.yCoord = y;
            this.zCoord = z;
        }
    }
}

