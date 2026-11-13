/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.World
 */
package com.hfr.pon4;

import com.hfr.pon4.ExplosionNukeRay;
import com.hfr.util.FourInts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.world.World;

public class ExplosionController {
    public static final int memCap = 10000;
    public static final int collectCap = 1000;
    public static final int convertCap = 500;
    public static final int processCap = 1000;
    public static List<ExplosionNukeRay> explosions = Collections.synchronizedList(new ArrayList());
    public static Set<FourInts> affectedBlocks = Collections.synchronizedSet(new HashSet());
    public static Thread demon = null;
    public static Thread demonTemplate = new Thread(){

        @Override
        public void run() {
            this.setPriority(3);
            this.setName("PON4_EXPLOSION_THREAD");
            System.out.println("PON4 THREAD - STARTUP");
            while (explosions.size() > 0) {
                ExplosionController.collectTips();
                ExplosionController.processTips();
            }
            System.out.println("PON4 THREAD - SHUTTING DOWN");
        }
    };

    public static void start() {
        System.out.println("PON4 THREAD - INVOKE ATTEMPT TAKEN");
        demon = new Thread(demonTemplate);
        demon.start();
    }

    public static void collectTips() {
        for (ExplosionNukeRay explosion : explosions) {
            if (explosion.isAusf3Complete) continue;
            explosion.collectTipMk4_5(1000);
        }
    }

    public static void processTips() {
        ArrayList<ExplosionNukeRay> del = new ArrayList<ExplosionNukeRay>();
        for (ExplosionNukeRay explosion : explosions) {
            if (!explosion.isAusf3Complete || affectedBlocks.size() >= 10000) continue;
            affectedBlocks.addAll(explosion.processTipCNB(500));
            if (explosion.getStoredSize() != 0) continue;
            del.add(explosion);
        }
        explosions.removeAll(del);
    }

    public static void registerExplosion(ExplosionNukeRay explosion) {
        explosions.add(explosion);
        System.out.println("PON4 THREAD - EXPLOSION REGISTERED");
        if (demon == null || !demon.isAlive()) {
            ExplosionController.start();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void automaton(World world) {
        int cap = 1000;
        int count = 0;
        if (affectedBlocks.size() == 0) {
            return;
        }
        Set<FourInts> set = affectedBlocks;
        synchronized (set) {
            Iterator<FourInts> iterator = affectedBlocks.iterator();
            while (iterator.hasNext() && count < cap) {
                FourInts entry = iterator.next();
                if (entry.w != world.field_73011_w.field_76574_g) continue;
                world.func_147468_f(entry.x, entry.y, entry.z);
                iterator.remove();
                ++count;
            }
        }
    }
}

