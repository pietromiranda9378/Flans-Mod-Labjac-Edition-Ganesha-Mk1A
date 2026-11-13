/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.IIcon
 *  net.minecraft.util.ResourceLocation
 */
package com.hfr.items;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.ResourceLocation;

public class ItemCassette
extends Item {
    IIcon overlayIcon;

    public ItemCassette() {
        this.func_77627_a(true);
        this.func_77656_e(0);
    }

    @SideOnly(value=Side.CLIENT)
    public void func_150895_a(Item item, CreativeTabs tabs, List list) {
        for (int i = 1; i < TrackType.values().length; ++i) {
            list.add(new ItemStack(item, 1, i));
        }
    }

    public void func_77624_a(ItemStack stack, EntityPlayer player, List list, boolean bool) {
        if (!(stack.func_77973_b() instanceof ItemCassette)) {
            return;
        }
        list.add("Siren sound cassette:");
        list.add("   Name: " + TrackType.getEnum(stack.func_77960_j()).getTrackTitle());
        list.add("   Type: " + TrackType.getEnum(stack.func_77960_j()).getType().name());
        list.add("   Volume: " + TrackType.getEnum(stack.func_77960_j()).getVolume());
    }

    public static TrackType getType(ItemStack stack) {
        if (stack != null && stack.func_77973_b() instanceof ItemCassette) {
            return TrackType.getEnum(stack.func_77960_j());
        }
        return TrackType.NULL;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean func_77623_v() {
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public void func_94581_a(IIconRegister p_94581_1_) {
        super.func_94581_a(p_94581_1_);
        this.overlayIcon = p_94581_1_.func_94245_a("hfr:cassette_overlay");
    }

    @SideOnly(value=Side.CLIENT)
    public IIcon func_77618_c(int p_77618_1_, int p_77618_2_) {
        return p_77618_2_ == 1 ? this.overlayIcon : super.func_77618_c(p_77618_1_, p_77618_2_);
    }

    @SideOnly(value=Side.CLIENT)
    public int func_82790_a(ItemStack stack, int p_82790_2_) {
        if (p_82790_2_ == 0) {
            return 0xFFFFFF;
        }
        int j = TrackType.getEnum(stack.func_77960_j()).getColor();
        if (j < 0) {
            j = 0xFFFFFF;
        }
        return j;
    }

    public static enum SoundType {
        LOOP,
        PASS,
        SOUND;

    }

    public static enum TrackType {
        NULL(" ", null, SoundType.SOUND, 0, 0),
        HATCH("Hatch Siren", new ResourceLocation("hfr:alarm.hatch"), SoundType.LOOP, 3358839, 250),
        ATUOPILOT("Autopilot Disconnected", new ResourceLocation("hfr:alarm.autopilot"), SoundType.LOOP, 0xB5B5B5, 50),
        AMS_SIREN("AMS Siren", new ResourceLocation("hfr:alarm.amsSiren"), SoundType.LOOP, 15055698, 50),
        BLAST_DOOR("Blast Door Alarm", new ResourceLocation("hfr:alarm.blastDoorAlarm"), SoundType.LOOP, 0xB20000, 50),
        APC_LOOP("APC Siren", new ResourceLocation("hfr:alarm.apcLoop"), SoundType.LOOP, 3565216, 50),
        KLAXON("Klaxon", new ResourceLocation("hfr:alarm.klaxon"), SoundType.LOOP, 0x808080, 50),
        KLAXON_A("Vault Door Alarm", new ResourceLocation("hfr:alarm.foKlaxonA"), SoundType.LOOP, 9208075, 50),
        KLAXON_B("Security Alert", new ResourceLocation("hfr:alarm.foKlaxonB"), SoundType.LOOP, 7766414, 50),
        SIREN("Standard Siren", new ResourceLocation("hfr:alarm.regularSiren"), SoundType.LOOP, 0x660000, 100),
        BANK_ALARM("Bank Alarm", new ResourceLocation("hfr:alarm.bankAlarm"), SoundType.LOOP, 3572962, 100),
        BEEP_SIREN("Beep Siren", new ResourceLocation("hfr:alarm.beepSiren"), SoundType.LOOP, 0xD3D3D3, 100),
        CONTAINER_ALARM("Container Alarm", new ResourceLocation("hfr:alarm.containerAlarm"), SoundType.LOOP, 14727839, 100),
        SWEEP_SIREN("Sweep Siren", new ResourceLocation("hfr:alarm.sweepSiren"), SoundType.LOOP, 15592026, 500),
        STRIDER_SIREN("Missile Silo Siren", new ResourceLocation("hfr:alarm.striderSiren"), SoundType.LOOP, 0xABAB9A, 500),
        AIR_RAID("Air Raid Siren", new ResourceLocation("hfr:alarm.airRaid"), SoundType.LOOP, 14628757, 500),
        NOSTROMO_SIREN("Nostromo Self Destruct", new ResourceLocation("hfr:alarm.nostromoSiren"), SoundType.LOOP, 6150144, 100),
        EAS_ALARM("EAS Alarm Screech", new ResourceLocation("hfr:alarm.easAlarm"), SoundType.LOOP, 11774145, 50),
        INCOMING("Incoming! Incoming!", new ResourceLocation("hfr:alarm.incoming"), SoundType.LOOP, 14329120, 500),
        APC_PASS("APC Pass", new ResourceLocation("hfr:alarm.apcPass"), SoundType.PASS, 3422163, 50),
        RAZORTRAIN("Razortrain Horn", new ResourceLocation("hfr:alarm.razortrainHorn"), SoundType.SOUND, 7819501, 250);

        private String title;
        private ResourceLocation location;
        private SoundType type;
        private int color;
        private int volume;

        private TrackType(String name, ResourceLocation loc, SoundType sound, int msa, int intensity) {
            this.title = name;
            this.location = loc;
            this.type = sound;
            this.color = msa;
            this.volume = intensity;
        }

        public String getTrackTitle() {
            return this.title;
        }

        public ResourceLocation getSoundLocation() {
            return this.location;
        }

        public SoundType getType() {
            return this.type;
        }

        public int getColor() {
            return this.color;
        }

        public int getVolume() {
            return this.volume;
        }

        public static TrackType getEnum(int i) {
            if (i < TrackType.values().length) {
                return TrackType.values()[i];
            }
            return NULL;
        }
    }
}

