/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.driveables;

import java.util.ArrayList;

public enum EnumDriveablePart {
    tailWheel(new EnumDriveablePart[0], "tailWheel", "Wheel (Tail)"),
    tail(new EnumDriveablePart[]{tailWheel}, "tail", "Tail"),
    bay(new EnumDriveablePart[]{tail}, "bay", "Bay"),
    topWing(new EnumDriveablePart[0], "topWing", "Top Wing"),
    leftWingWheel(new EnumDriveablePart[0], "leftWingWheel", "Wheel (Left Wing)"),
    leftWing(new EnumDriveablePart[]{topWing, leftWingWheel}, "leftWing", "Wing (Left)"),
    rightWingWheel(new EnumDriveablePart[0], "rightWingWheel", "Wheel (Right Wing)"),
    rightWing(new EnumDriveablePart[]{topWing, rightWingWheel}, "rightWing", "Wing (Right)"),
    nose(new EnumDriveablePart[0], "nose", "Nose"),
    coreWheel(new EnumDriveablePart[0], "coreWheel", "Wheel (Core)"),
    skids(new EnumDriveablePart[0], "skids", "Skids"),
    blades(new EnumDriveablePart[0], "blades", "Blades"),
    turret(new EnumDriveablePart[0], "turret", "Turret"),
    backWheel(new EnumDriveablePart[0], "backWheel", "Wheel (Back)"),
    frontWheel(new EnumDriveablePart[0], "frontWheel", "Wheel (Front)"),
    backLeftWheel(new EnumDriveablePart[0], "backLeftWheel", "Wheel (Back Left)"),
    frontLeftWheel(new EnumDriveablePart[0], "frontLeftWheel", "Wheel (Front Left)"),
    backRightWheel(new EnumDriveablePart[0], "backRightWheel", "Wheel (Back Right)"),
    frontRightWheel(new EnumDriveablePart[0], "frontRightWheel", "Wheel (Front Right)"),
    leftTrack(new EnumDriveablePart[0], "leftTrack", "Track (Left)"),
    rightTrack(new EnumDriveablePart[0], "rightTrack", "Track (Right)"),
    trailer(new EnumDriveablePart[0], "trailer", "Armor (Additional)"),
    harvester(new EnumDriveablePart[0], "harvester", "Harvester"),
    frontalArmor(new EnumDriveablePart[0], "frontalArmor", "Armor (Frontal)"),
    leftsideArmor(new EnumDriveablePart[0], "leftsideArmor", "Armor (Left Side)"),
    rightsideArmor(new EnumDriveablePart[0], "rightsideArmor", "Armor (Right Side)"),
    additionalArmor(new EnumDriveablePart[0], "additionalArmor", "Armor (UFP)"),
    ERA(new EnumDriveablePart[0], "ERA", "ERA"),
    APS(new EnumDriveablePart[0], "APS", "APS"),
    ADS(new EnumDriveablePart[0], "ADS", "ADS"),
    composite(new EnumDriveablePart[0], "composite", "Armor (Composite)"),
    composite2(new EnumDriveablePart[0], "composite2", "Armor (More Comp)"),
    spaced(new EnumDriveablePart[0], "spaced", "Armor (Spaced)"),
    compositeL(new EnumDriveablePart[0], "compositeL", "Armor (Left Comp)"),
    compositeR(new EnumDriveablePart[0], "compositeR", "Armor (Right Comp)"),
    generic0(new EnumDriveablePart[0], "generic0", "Armor (Extra)"),
    generic1(new EnumDriveablePart[0], "generic1", "Armor (Extra 1)"),
    generic2(new EnumDriveablePart[0], "generic2", "Armor (Extra 2)"),
    generic3(new EnumDriveablePart[0], "generic3", "Armor (Extra 3)"),
    generic4(new EnumDriveablePart[0], "generic4", "Armor (Extra 4)"),
    generic5(new EnumDriveablePart[0], "generic5", "Armor (Extra 5)"),
    generic6(new EnumDriveablePart[0], "generic6", "Armor (Extra 6)"),
    generic7(new EnumDriveablePart[0], "generic7", "Armor (Extra 7)"),
    generic8(new EnumDriveablePart[0], "generic8", "Armor (Extra 8)"),
    generic9(new EnumDriveablePart[0], "generic9", "Armor (Extra 9)"),
    turret1(new EnumDriveablePart[0], "turret1", "Turret 1"),
    turret2(new EnumDriveablePart[0], "turret2", "Turret 2"),
    turret3(new EnumDriveablePart[0], "turret3", "Turret 3"),
    turret4(new EnumDriveablePart[0], "turret4", "Turret 4"),
    turret5(new EnumDriveablePart[0], "turret5", "Turret 5"),
    turret6(new EnumDriveablePart[0], "turret6", "Turret 6"),
    turret7(new EnumDriveablePart[0], "turret7", "Turret 7"),
    turret8(new EnumDriveablePart[0], "turret8", "Turret 8"),
    turret9(new EnumDriveablePart[0], "turret9", "Turret 9"),
    bias(new EnumDriveablePart[0], "russianBias", "Stalinium"),
    bulge(new EnumDriveablePart[0], "bulge", "Torpedo Bulge"),
    bulgel(new EnumDriveablePart[0], "bulgel", "Torpedo Bulge (Left)"),
    bulger(new EnumDriveablePart[0], "bulger", "Torpedo Bulge (Right)"),
    superstructure(new EnumDriveablePart[0], "superstructure", "Super Structure"),
    bow(new EnumDriveablePart[0], "bow", "Bow"),
    stern(new EnumDriveablePart[0], "stern", "Stern"),
    midsection(new EnumDriveablePart[0], "midsection", "Midsection"),
    left(new EnumDriveablePart[0], "left", "Center Port"),
    right(new EnumDriveablePart[0], "right", "Center Starboard"),
    citadel(new EnumDriveablePart[0], "citadel", "Citadel"),
    belt(new EnumDriveablePart[0], "belt", "Armor Belt"),
    beltl(new EnumDriveablePart[0], "beltl", "Armor Belt (Left)"),
    beltr(new EnumDriveablePart[0], "beltr", "Armor Belt (Right)"),
    deck(new EnumDriveablePart[0], "deck", "Deck"),
    steering(new EnumDriveablePart[0], "steering", "Steering System"),
    ERA2(new EnumDriveablePart[0], "ERA2", "More ERA"),
    ERA3(new EnumDriveablePart[0], "ERA3", "Even More ERA"),
    infantry(new EnumDriveablePart[0], "infantry", "Meat Shield"),
    turretarmor(new EnumDriveablePart[0], "turretarmor", "Armor (Turret)"),
    moreturretarmor(new EnumDriveablePart[0], "moreturretarmor", "Armor (Turret Comp)"),
    turretside(new EnumDriveablePart[0], "turretside", "Armor (Turret Side)"),
    airframe(new EnumDriveablePart[0], "airframe", "Air Frame"),
    gasbag(new EnumDriveablePart[0], "gasbag", "Gas Bag"),
    buoyancy(new EnumDriveablePart[0], "buoyancy", "Buoyancy"),
    shield(new EnumDriveablePart[0], "shield", "Energy Shield"),
    rightSkirt(new EnumDriveablePart[0], "rightSkirt", "Skirt (Right)"),
    leftSkirt(new EnumDriveablePart[0], "leftSkirt", "Skirt (Left)"),
    turretSkirt(new EnumDriveablePart[0], "turretSkirt", "Skirt (Turret)"),
    turretWeak(new EnumDriveablePart[0], "weakTrt", "Turret Weak Spot"),
    turretWeak2(new EnumDriveablePart[0], "weakTrt2", "Turret Weak Spot"),
    engine(new EnumDriveablePart[0], "engine", "Engine"),
    engine2(new EnumDriveablePart[0], "engine2", "Engine 2"),
    engine3(new EnumDriveablePart[0], "engine3", "Engine 3"),
    engine4(new EnumDriveablePart[0], "engine4", "Engine 4"),
    engine5(new EnumDriveablePart[0], "engine5", "Engine 5"),
    engine6(new EnumDriveablePart[0], "engine6", "Engine 6"),
    weakSpot(new EnumDriveablePart[0], "weakSpot", "Weak Spot"),
    weakSpot2(new EnumDriveablePart[0], "weakSpot2", "Weak Spot"),
    weakSpot3(new EnumDriveablePart[0], "weakSpot3", "Weak Spot"),
    leftArm(new EnumDriveablePart[0], "leftArm", "Left Arm"),
    rightArm(new EnumDriveablePart[0], "rightArm", "Right Arm"),
    head(new EnumDriveablePart[0], "head", "Head"),
    hips(new EnumDriveablePart[0], "hips", "Hips"),
    barrel(new EnumDriveablePart[0], "barrel", "Barrel"),
    core(new EnumDriveablePart[]{bay, leftWing, rightWing, nose, turret, coreWheel, leftArm, rightArm, head, hips, blades, skids, backWheel, frontWheel, backLeftWheel, frontLeftWheel, backRightWheel, frontRightWheel, leftTrack, rightTrack, trailer, harvester, infantry, rightSkirt, leftSkirt}, "core", "Core");

    private String shortName;
    private String name;
    private EnumDriveablePart[] children;

    private EnumDriveablePart(EnumDriveablePart[] parts, String s, String s2) {
        this.children = parts;
        this.shortName = s;
        this.name = s2;
    }

    public EnumDriveablePart[] getChildren() {
        return this.children;
    }

    public EnumDriveablePart[] getParents() {
        ArrayList<EnumDriveablePart> parents = new ArrayList<EnumDriveablePart>();
        for (EnumDriveablePart part : EnumDriveablePart.values()) {
            for (EnumDriveablePart childPart : part.getChildren()) {
                if (childPart != this) continue;
                parents.add(part);
            }
        }
        return parents.toArray(new EnumDriveablePart[parents.size()]);
    }

    public String getShortName() {
        return this.shortName;
    }

    public String getName() {
        return this.name;
    }

    public static EnumDriveablePart getPart(String s) {
        for (EnumDriveablePart part : EnumDriveablePart.values()) {
            if (!part.getShortName().equals(s)) continue;
            return part;
        }
        return null;
    }

    public static boolean isWheel(EnumDriveablePart part) {
        return part == coreWheel || part == tailWheel || part == leftWingWheel || part == rightWingWheel;
    }
}

