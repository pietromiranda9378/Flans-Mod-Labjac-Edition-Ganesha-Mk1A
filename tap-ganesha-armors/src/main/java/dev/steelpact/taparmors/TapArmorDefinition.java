package dev.steelpact.taparmors;

import net.minecraft.world.item.ArmorItem;

public class TapArmorDefinition {
    public String id;
    public String name;
    public String slot;
    public String meshId;
    public String textureId;
    public String iconId;
    public float modelScale = 1.0F;
    public float defence = 0.2F;
    public int durability = 400;
    public float moveSpeedModifier = 1.0F;
    public float knockbackModifier = 0.0F;
    public boolean nightVision = false;
    public boolean waterBreathing = false;
    public int colorRgb = 0xFFFFFF;
    public String description = "";

    public ArmorItem.Type toArmorType() {
        return switch (slot) {
            case "HELMET" -> ArmorItem.Type.HELMET;
            case "CHESTPLATE" -> ArmorItem.Type.CHESTPLATE;
            case "LEGGINGS" -> ArmorItem.Type.LEGGINGS;
            case "BOOTS" -> ArmorItem.Type.BOOTS;
            default -> ArmorItem.Type.CHESTPLATE;
        };
    }
}
