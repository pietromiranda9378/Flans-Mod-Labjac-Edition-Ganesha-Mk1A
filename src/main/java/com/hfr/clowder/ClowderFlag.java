/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.ResourceLocation
 */
package com.hfr.clowder;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public enum ClowderFlag {
    NONE("none", false),
    TRICOLOR("tri"),
    TRICOLOR_VERTICAL("vtri"),
    BCROSS("bcross"),
    WCROSS("wcross"),
    JULIA("julia"),
    USSR("ussr"),
    CRESCENT("islammoon"),
    ASTERISK("asterisk"),
    AFGHANISTAN("afghanistan"),
    ALBANIA("albania"),
    ALGERIA("algeria"),
    AMERICA("america"),
    AMERICACALIPHATE("americaCaliphate"),
    ARMENIYIKES("armeniyikes"),
    AZERBAIJAN("azerbaijan"),
    BANGLADESH("bangladesh"),
    BRITAIN("britbong"),
    LONDONISTAN("britishCaliphate"),
    CHAD("chad"),
    CHECHNYA("chechen"),
    UYGHERS("chinaMuslim"),
    EGYPTKINGDOM("egyptKingdom"),
    MAMLUK("egyptMedeieval"),
    EGYPTMODERN("egyptRepublic"),
    EU("euCaliphate"),
    FRANCE("france"),
    FRENCHSUDAN("franceSudan"),
    GERMANY("germany"),
    GERMANISTAN("germanyCaliphate"),
    GREEK("grekoid"),
    GREEKALLAH("grekoidCaliphate"),
    HEZBOLLAH("hezbollah"),
    INDIA("india"),
    MUGHAL("indiaMughalMuslim"),
    IRAN("iran"),
    ACHAEMENID("iranAncient"),
    SASSANID("iranClassic"),
    SHAH("iranImperial"),
    SADDAM("iraqBaathist"),
    IRAQKINGDOM("iraqKingdom"),
    IRAQ("iraqModern"),
    ISIS("isis"),
    ISRAEL("israel"),
    JUDEA("israelAncient"),
    ISRAELCIVIL("israelCivil"),
    ISRAELISTAN("israelMuslim"),
    ISRAELNAVY("israelNavy"),
    MOSSAD("israelPresident"),
    ITALY("italy"),
    ITALISTAN("italyCaliphate"),
    JORDAN("jordan"),
    KAZAKHSTAN("kazakhstan"),
    TRANISTAN("kurdistan"),
    KUWAIT("kuwait"),
    KRYGYZSTAN("kyrgyzstan"),
    LEBANON("lebanon"),
    LIBYA("libya"),
    MALAYSIA("malaysia"),
    MALI("mali"),
    MAURITANIA("mauritania"),
    MOROCCO("morocco"),
    NIGGER("niger"),
    PAKISTAN("pakistan"),
    FATAH("palestineFatah"),
    HAMAS("palestineHamas"),
    QATAR("qatar"),
    RUSSIA("russia"),
    SOVIET("russiaSoviet"),
    USSRALLAH("russiaSovietCaliphate"),
    SAUDI("saudi"),
    SHAHADA("shahada"),
    SINGAPORE("singapore"),
    SOMALIA("somalia"),
    SPAIN("spain"),
    GRANADA("spainGranadaMuslim"),
    SYRIA("syria"),
    SYRIAFAKE("syriaRebel"),
    TAJIKISTAN("tajikistan"),
    TALIBAN("taliban"),
    TEXAS("texasCaliphate"),
    TUNISIA("tunisia"),
    TURKIYE("turkey"),
    TURKMENISTAN("turkmenistan"),
    UKRAINE("ukraine"),
    GOLDENHORDE("ukraineMongolMuslim"),
    UAE("unitedArabEmirates"),
    UZBEKISTAN("uzbekistan"),
    YEMENKINGDOM("yemenKingdom"),
    YEMEN("yemenRepublic"),
    PONYCUM("pc", false);

    public String name = "";
    public boolean show = true;
    private ResourceLocation flag;
    private ResourceLocation overlay;
    public static final ResourceLocation WILDERNESS;
    public static final ResourceLocation SAFEZONE;
    public static final ResourceLocation WARZONE;

    private ClowderFlag(String name) {
        this.name = name;
        this.flag = new ResourceLocation(this.getLoc() + ".png");
        this.overlay = new ResourceLocation(this.getLoc() + "_overlay.png");
    }

    private ClowderFlag(String name, boolean show) {
        this.name = name;
        this.show = show;
        this.flag = new ResourceLocation(this.getLoc() + ".png");
        this.overlay = new ResourceLocation(this.getLoc() + "_overlay.png");
    }

    private ClowderFlag(String name, boolean show, boolean base, boolean over) {
        this.name = name;
        this.show = show;
        this.flag = base ? new ResourceLocation(this.getCustomLoc() + ".png") : new ResourceLocation("hfr:textures/flags/flag_blank.png");
        this.overlay = over ? new ResourceLocation(this.getCustomLoc() + "_overlay.png") : new ResourceLocation("hfr:textures/flags/flag_blank.png");
    }

    private String getLoc() {
        return "hfr:textures/flags/flag_" + this.name;
    }

    private String getCustomLoc() {
        return "hfr:textures/customflags/flag_" + this.name;
    }

    public ResourceLocation getFlag() {
        return this.flag;
    }

    public ResourceLocation getFlagOverlay() {
        return this.overlay;
    }

    public static ClowderFlag getFromName(String name) {
        for (ClowderFlag flag : ClowderFlag.values()) {
            if (!flag.name.toLowerCase().equals(name.toLowerCase())) continue;
            return flag;
        }
        return NONE;
    }

    public static List<String> getFlags() {
        ArrayList<String> list = new ArrayList<String>();
        for (ClowderFlag flag : ClowderFlag.values()) {
            if (!flag.show) continue;
            list.add(flag.name);
        }
        return list;
    }

    static {
        WILDERNESS = new ResourceLocation("hfr:textures/flags/special_wilderness.png");
        SAFEZONE = new ResourceLocation("hfr:textures/flags/special_safezone.png");
        WARZONE = new ResourceLocation("hfr:textures/flags/special_warzone.png");
    }
}

