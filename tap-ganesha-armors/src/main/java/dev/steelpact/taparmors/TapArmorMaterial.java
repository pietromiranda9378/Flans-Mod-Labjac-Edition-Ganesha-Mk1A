package dev.steelpact.taparmors;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

public class TapArmorMaterial implements ArmorMaterial {
    private final String name;
    private final int durability;
    private final int defense;
    private final float toughness;
    private final float knockbackResistance;
    private final SoundEvent equipSound;

    public TapArmorMaterial(TapArmorDefinition def) {
        this.name = TapArmorsMod.MOD_ID + ":" + def.id;
        boolean ballisticHelmet = def.id != null
            && "HELMET".equalsIgnoreCase(def.slot)
            && !TapArmorItem.isAestheticHelmet(def);
        if (ballisticHelmet) {
            this.durability = "altyn".equalsIgnoreCase(def.id) ? 1400 : Math.max(1000, def.durability * 2);
        } else {
            this.durability = Math.max(50, def.durability);
        }
        float clampedDef = Math.max(0.05F, Math.min(1.0F, def.defence));
        // Ganesha uniforms, vests, and helmets provide 0 vanilla ballistic armor;
        // protection is handled by Curios Ballistic Plates (thorax) and Helmet Ricochet/Altyn (head).
        this.defense = 0;
        this.toughness = 0.0F;
        this.knockbackResistance = Math.max(0.0F, Math.min(1.0F, def.knockbackModifier));
        this.equipSound = clampedDef >= 0.45F ? SoundEvents.ARMOR_EQUIP_IRON : SoundEvents.ARMOR_EQUIP_LEATHER;
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return durability;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return defense;
    }

    @Override
    public int getEnchantmentValue() {
        return 12;
    }

    @Override
    public SoundEvent getEquipSound() {
        return equipSound;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.EMPTY;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public float getToughness() {
        return toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return knockbackResistance;
    }
}
