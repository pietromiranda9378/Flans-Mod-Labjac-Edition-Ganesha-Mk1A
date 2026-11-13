/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 */
package com.flansmod.common.entity;

import com.flansmod.common.FlansMod;
import com.flansmod.common.teams.ArmourType;
import com.flansmod.common.teams.ItemTeamArmour;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.types.TypeFile;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import net.minecraft.client.model.ModelBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class FlansBotType
extends InfoType {
    public static ArrayList<FlansBotType> types = new ArrayList();
    public ItemStack hat;
    public ItemStack chest;
    public ItemStack legs;
    public ItemStack shoes;
    public String CommonGun = null;
    public String RareGun = null;
    public String SuperRareGun = null;
    public String trueGun = null;
    public String fakeShortName = null;
    public ItemStack gun;
    public boolean evil = false;
    public double maxHealth = 20.0;
    public double knockbackResistance = 5.0;
    public double movementSpeed = 0.3;
    public float armor = 5.0f;
    public float coverage = 0.6f;
    public float IQlevel = 100.0f;

    public FlansBotType(TypeFile file) {
        super(file);
        types.add(this);
    }

    @Override
    public void preRead(TypeFile file) {
    }

    @Override
    public void postRead(TypeFile file) {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected void read(String[] split, TypeFile file) {
        block31: {
            super.read(split, file);
            try {
                ArmourType armour;
                if (split[0].equals("Texture")) {
                    this.texture = split[1];
                }
                if (split[0].equals("ShortName")) {
                    this.fakeShortName = split[1];
                }
                if (split[0].equals("evil")) {
                    this.evil = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("maxHealth")) {
                    this.maxHealth = Integer.parseInt(split[1]);
                }
                if (split[0].equals("knockbackResistance")) {
                    this.knockbackResistance = Integer.parseInt(split[1]);
                }
                if (split[0].equals("movementSpeed")) {
                    this.movementSpeed = Integer.parseInt(split[1]);
                }
                if (split[0].equals("armor")) {
                    this.armor = Float.parseFloat(split[1]);
                }
                if (split[0].equals("coverage")) {
                    this.coverage = Float.parseFloat(split[1]);
                }
                if (split[0].equals("IQlevel")) {
                    this.IQlevel = Float.parseFloat(split[1]);
                    if (this.IQlevel > 300.0f) {
                        this.IQlevel = 300.0f;
                    }
                    if (this.IQlevel <= 0.0f) {
                        this.IQlevel = 1.0f;
                    }
                }
                if (split[0].equals("Hat") || split[0].equals("Helmet")) {
                    if (split[1].equals("None")) {
                        return;
                    }
                    for (Item item : FlansMod.armourItems) {
                        armour = ((ItemTeamArmour)item).type;
                        if (armour == null || !armour.shortName.equals(split[1])) continue;
                        this.hat = new ItemStack(item);
                    }
                }
                if (split[0].equals("Chest") || split[0].equals("Top")) {
                    if (split[1].equals("None")) {
                        return;
                    }
                    for (Item item : FlansMod.armourItems) {
                        armour = ((ItemTeamArmour)item).type;
                        if (armour == null || !armour.shortName.equals(split[1])) continue;
                        this.chest = new ItemStack(item);
                    }
                }
                if (split[0].equals("Legs") || split[0].equals("Bottom")) {
                    if (split[1].equals("None")) {
                        return;
                    }
                    for (Item item : FlansMod.armourItems) {
                        armour = ((ItemTeamArmour)item).type;
                        if (armour == null || !armour.shortName.equals(split[1])) continue;
                        this.legs = new ItemStack(item);
                    }
                }
                if (split[0].equals("Shoes") || split[0].equals("Boots")) {
                    if (split[1].equals("None")) {
                        return;
                    }
                    for (Item item : FlansMod.armourItems) {
                        armour = ((ItemTeamArmour)item).type;
                        if (armour == null || !armour.shortName.equals(split[1])) continue;
                        this.shoes = new ItemStack(item);
                    }
                }
                if (split[0].equals("CommonGun") || split[0].equals("AddGun")) {
                    this.CommonGun = split[1];
                }
                if (split[0].equals("RareGun")) {
                    this.RareGun = split[1];
                }
                if (split[0].equals("SuperRareGun")) {
                    this.SuperRareGun = split[1];
                }
            }
            catch (Exception e) {
                if (split != null) {
                    String string = " : ";
                    for (String s : split) {
                        void var4_13;
                        String string2 = (String)var4_13 + " " + s;
                    }
                    FlansMod.log("Errored reading " + file.name + "");
                } else {
                    FlansMod.log("Errored reading " + file.name);
                }
                if (!FlansMod.printStackTrace) break block31;
                e.printStackTrace();
            }
        }
    }

    public static FlansBotType getFlansBot(String s) {
        for (FlansBotType bot : types) {
            if (!bot.shortName.equals(s)) continue;
            return bot;
        }
        return null;
    }

    @Override
    public float GetRecommendedScale() {
        return 50.0f;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public ModelBase GetModel() {
        return null;
    }
}

