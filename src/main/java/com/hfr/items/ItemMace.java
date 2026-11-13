/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.init.Blocks
 */
package com.hfr.items;

import com.hfr.blocks.ModBlocks;
import com.hfr.items.ItemMultitool;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

public class ItemMace
extends ItemMultitool {
    public static final List<Block> interactOverride = new ArrayList(){
        {
            this.add(Blocks.field_150486_ae);
            this.add(Blocks.field_150447_bR);
            this.add(Blocks.field_150367_z);
            this.add(Blocks.field_150409_cd);
            this.add(Blocks.field_150438_bZ);
            this.add(ModBlocks.machine_derrick);
            this.add(ModBlocks.machine_refinery);
            this.add(ModBlocks.machine_tank);
            this.add(ModBlocks.machine_radar);
            this.add(ModBlocks.machine_emp);
            this.add(ModBlocks.rbmk_element);
            this.add(ModBlocks.rbmk_rods);
            this.add(ModBlocks.machine_uni);
            this.add(ModBlocks.clowder_flag);
            this.add(ModBlocks.statue);
            this.add(ModBlocks.machine_grainmill);
            this.add(ModBlocks.machine_blastfurnace);
            this.add(ModBlocks.machine_coalmine);
            this.add(ModBlocks.machine_diesel);
            this.add(ModBlocks.machine_coalgen);
            this.add(ModBlocks.machine_foundry);
            this.add(ModBlocks.machine_sawmill);
        }
    };
    public static final List<Block> breakOverride = new ArrayList(){
        {
            this.add(Blocks.field_150486_ae);
            this.add(Blocks.field_150447_bR);
            this.add(Blocks.field_150367_z);
            this.add(Blocks.field_150409_cd);
            this.add(Blocks.field_150438_bZ);
            this.add(ModBlocks.machine_derrick);
            this.add(ModBlocks.machine_refinery);
            this.add(ModBlocks.machine_tank);
            this.add(ModBlocks.machine_radar);
            this.add(ModBlocks.machine_emp);
            this.add(ModBlocks.rbmk_element);
            this.add(ModBlocks.rbmk_rods);
            this.add(ModBlocks.machine_uni);
            this.add(ModBlocks.med_tent);
            this.add(ModBlocks.statue);
            this.add(ModBlocks.machine_grainmill);
            this.add(ModBlocks.machine_blastfurnace);
            this.add(ModBlocks.machine_coalmine);
            this.add(ModBlocks.machine_diesel);
            this.add(ModBlocks.machine_coalgen);
            this.add(ModBlocks.machine_waterwheel);
            this.add(ModBlocks.machine_windmill);
            this.add(ModBlocks.machine_foundry);
            this.add(ModBlocks.machine_sawmill);
        }
    };
    public static final List<Block> placeOverride = new ArrayList(){
        {
            this.add(ModBlocks.clowder_conquerer);
        }
    };
}

