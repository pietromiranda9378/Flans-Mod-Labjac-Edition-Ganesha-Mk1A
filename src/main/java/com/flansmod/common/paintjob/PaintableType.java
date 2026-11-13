/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 */
package com.flansmod.common.paintjob;

import com.flansmod.common.FlansMod;
import com.flansmod.common.paintjob.Paintjob;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.types.TypeFile;
import java.util.ArrayList;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public abstract class PaintableType
extends InfoType {
    public ArrayList<Paintjob> paintjobs = new ArrayList();
    public Paintjob defaultPaintjob;
    public Boolean addAnyPaintjobToTables = true;
    private int nextPaintjobID = 1;
    private String paintjobName;

    public PaintableType(TypeFile file) {
        super(file);
    }

    @Override
    public void preRead(TypeFile file) {
    }

    @Override
    public void postRead(TypeFile file) {
        this.defaultPaintjob = new Paintjob(0, this.iconPath, this.texture, new ItemStack[0], true);
        this.defaultPaintjob = new Paintjob(0, "default", this.iconPath, this.texture, new ItemStack[0], true);
        ArrayList<Paintjob> newPaintjobList = new ArrayList<Paintjob>();
        newPaintjobList.add(this.defaultPaintjob);
        newPaintjobList.addAll(this.paintjobs);
        this.paintjobs = newPaintjobList;
    }

    @Override
    protected void read(String[] split, TypeFile file) {
        int i;
        ItemStack[] dyeStacks;
        block15: {
            super.read(split, file);
            try {
                if (split[0].toLowerCase().equals("paintjob")) {
                    dyeStacks = new ItemStack[(split.length - 3) / 2];
                    for (i = 0; i < (split.length - 3) / 2; ++i) {
                        dyeStacks[i] = new ItemStack(Items.field_151100_aR, Integer.parseInt(split[i * 2 + 4]), this.getDyeDamageValue(split[i * 2 + 3]));
                    }
                    this.paintjobs.add(new Paintjob(this.nextPaintjobID++, split[1], split[2], dyeStacks, true));
                }
            }
            catch (Exception e) {
                FlansMod.log("Reading paintable file failed : " + this.shortName);
                if (!FlansMod.printStackTrace) break block15;
                e.printStackTrace();
            }
        }
        try {
            if (split[0].toLowerCase().equals("advpaintjob")) {
                dyeStacks = new ItemStack[(split.length - 4) / 2];
                for (i = 0; i < (split.length - 4) / 2; ++i) {
                    dyeStacks[i] = new ItemStack(Items.field_151100_aR, Integer.parseInt(split[i * 2 + 5]), this.getDyeDamageValue(split[i * 2 + 4]));
                }
                this.paintjobs.add(new Paintjob(this.nextPaintjobID++, split[1], split[2], split[3], dyeStacks, true));
            }
        }
        catch (Exception e) {
            FlansMod.log("Reading file failed : " + this.shortName);
            e.printStackTrace();
        }
        try {
            if (split[0].equalsIgnoreCase("AddPaintableToTables")) {
                if (split.length == 2) {
                    this.addAnyPaintjobToTables = Boolean.parseBoolean(split[1]);
                } else if (split.length == 3) {
                    String paintjobId = split[1];
                    for (Paintjob paintjob : this.paintjobs) {
                        if (!paintjob.textureName.equals(paintjobId)) continue;
                        paintjob.addToTables = Boolean.parseBoolean(split[2]);
                    }
                }
            }
        }
        catch (Exception e) {
            FlansMod.log("Reading file failed : " + this.shortName);
            e.printStackTrace();
        }
    }

    public Paintjob getPaintjob(int i) {
        return this.paintjobs.get(i);
    }

    @Override
    public float GetRecommendedScale() {
        return 50.0f;
    }
}

