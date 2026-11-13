/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 */
package com.flansmod.common.teams;

import com.flansmod.common.FlansMod;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.paintjob.Paintjob;
import com.flansmod.common.teams.ArmourType;
import com.flansmod.common.teams.ItemTeamArmour;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.types.TypeFile;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.ModelBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class PlayerClass
extends InfoType {
    public static List<PlayerClass> classes = new ArrayList<PlayerClass>();
    public List<String[]> startingItemStrings = new ArrayList<String[]>();
    public List<ItemStack> startingItems = new ArrayList<ItemStack>();
    public int unlockLevel = 0;
    public int requiredPrestigeLevel = 0;
    public int classLimit = -1;
    public float classLimitPercent = -1.0f;
    public ItemStack hat;
    public ItemStack chest;
    public ItemStack legs;
    public ItemStack shoes;
    public boolean hasArmorOverride;

    public PlayerClass(TypeFile file) {
        super(file);
        classes.add(this);
    }

    @Override
    protected void read(String[] split, TypeFile file) {
        ArmourType armour;
        super.read(split, file);
        if (split[0].equals("AddItem")) {
            this.startingItemStrings.add(split);
        }
        if (split[0].equals("UnlockLevel")) {
            this.unlockLevel = Integer.parseInt(split[1]);
        }
        if (split[0].equals("RequiredPrestigeLevel")) {
            this.requiredPrestigeLevel = Integer.parseInt(split[1]);
        }
        if (split[0].equals("ClassLimit")) {
            try {
                this.classLimit = Math.max(-1, Integer.parseInt(split[1]));
            }
            catch (NumberFormatException e) {
                FlansMod.log("Invalid ClassLimit for player class " + this.shortName + ": " + split[1]);
                this.classLimit = -1;
            }
        }
        if (split[0].equals("ClassLimitPercent") || split[0].equals("ClassLimitPercentage")) {
            try {
                this.classLimitPercent = Math.max(-1.0f, Math.min(100.0f, Float.parseFloat(split[1])));
            }
            catch (NumberFormatException e) {
                FlansMod.log("Invalid ClassLimitPercent for player class " + this.shortName + ": " + split[1]);
                this.classLimitPercent = -1.0f;
            }
        }
        if (split[0].equals("SkinOverride")) {
            this.texture = split[1];
        }
        if (split[0].equals("Hat") || split[0].equals("Helmet")) {
            this.hasArmorOverride = true;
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
            this.hasArmorOverride = true;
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
            this.hasArmorOverride = true;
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
            this.hasArmorOverride = true;
            if (split[1].equals("None")) {
                return;
            }
            for (Item item : FlansMod.armourItems) {
                armour = ((ItemTeamArmour)item).type;
                if (armour == null || !armour.shortName.equals(split[1])) continue;
                this.shoes = new ItemStack(item);
            }
        }
    }

    @Override
    protected void preRead(TypeFile file) {
    }

    @Override
    protected void postRead(TypeFile file) {
        this.onWorldLoad(null);
    }

    @Override
    public void onWorldLoad(World world) {
        if (world != null && world.field_72995_K) {
            return;
        }
        try {
            this.startingItems.clear();
            long start = System.currentTimeMillis();
            for (String[] split : this.startingItemStrings) {
                Item matchingItem = null;
                int amount = 1;
                int damage = 0;
                String[] itemNames = split[1].split("\\+");
                Item vanillaMatch = (Item)Item.field_150901_e.func_82594_a(itemNames[0]);
                if (vanillaMatch != null) {
                    matchingItem = vanillaMatch;
                } else {
                    Item flansMatch = (Item)Item.field_150901_e.func_82594_a("flansmod:" + itemNames[0]);
                    if (flansMatch != null) {
                        matchingItem = flansMatch;
                    }
                }
                if (matchingItem == null) {
                    for (InfoType object : Item.field_150901_e) {
                        Item item = (Item)object;
                        if (item == null || item.func_77658_a() == null || !item.func_77658_a().equals(itemNames[0]) && (item.func_77658_a().split("\\.").length <= 1 || !item.func_77658_a().split("\\.")[1].equals(itemNames[0]))) continue;
                        matchingItem = item;
                    }
                }
                for (InfoType type : InfoType.infoTypes) {
                    if (!type.shortName.equals(itemNames[0]) || type.item == null) continue;
                    matchingItem = type.item;
                }
                if (matchingItem == null) {
                    FlansMod.log("Tried to add " + split[1] + " to player class " + this.shortName + " but the item did not exist");
                    return;
                }
                if (split.length > 2) {
                    amount = Integer.parseInt(split[2]);
                }
                if (split.length > 3) {
                    damage = Integer.parseInt(split[3]);
                }
                ItemStack stack = new ItemStack(matchingItem, amount, damage);
                if (itemNames.length > 1 && matchingItem instanceof ItemGun) {
                    GunType gunType = ((ItemGun)matchingItem).type;
                    NBTTagCompound tags = new NBTTagCompound();
                    NBTTagCompound attachmentTags = new NBTTagCompound();
                    int genericID = 0;
                    for (int i = 0; i < itemNames.length - 1; ++i) {
                        AttachmentType attachment = AttachmentType.getAttachment(itemNames[i + 1]);
                        if (attachment != null) {
                            String tagName = null;
                            switch (attachment.type) {
                                case sights: {
                                    tagName = "scope";
                                    break;
                                }
                                case barrel: {
                                    tagName = "barrel";
                                    break;
                                }
                                case stock: {
                                    tagName = "stock";
                                    break;
                                }
                                case grip: {
                                    tagName = "grip";
                                    break;
                                }
                                case generic: {
                                    tagName = "generic_" + genericID++;
                                    break;
                                }
                                case accessory: {
                                    break;
                                }
                                case gadget: {
                                    break;
                                }
                                case pump: {
                                    break;
                                }
                            }
                            NBTTagCompound specificAttachmentTags = new NBTTagCompound();
                            new ItemStack(attachment.item).func_77955_b(specificAttachmentTags);
                            attachmentTags.func_74782_a(tagName, (NBTBase)specificAttachmentTags);
                            continue;
                        }
                        Paintjob paintjob = gunType.getPaintjob(itemNames[i + 1]);
                        if (paintjob == null) continue;
                        stack.func_77964_b(paintjob.ID);
                    }
                    tags.func_74782_a("attachments", (NBTBase)attachmentTags);
                    stack.field_77990_d = tags;
                }
                this.startingItems.add(stack);
            }
        }
        catch (Exception e) {
            FlansMod.log("Interpreting player class file failed.");
            e.printStackTrace();
        }
    }

    public static PlayerClass getClass(String s) {
        for (PlayerClass playerClass : classes) {
            if (!playerClass.shortName.equals(s)) continue;
            return playerClass;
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

