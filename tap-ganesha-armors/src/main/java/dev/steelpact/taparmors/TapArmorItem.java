package dev.steelpact.taparmors;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import dev.steelpact.taparmors.client.TapArmorClientHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import javax.annotation.Nullable;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.regex.Pattern;

public class TapArmorItem extends ArmorItem {
    private static final Pattern AESTHETIC_HELMET_PATTERN = Pattern.compile(
        "\\b(tsh4|tsh-4|hat|beret|boina|cap|kepi|shako|tricorne|bicorne|fez|turban|chechia|ushanka|hair|wig|hood|liripipe|bandana|glasses|headset|goggle|goggles|highlander|suomim36|bork|scothat|landsknecht)\\b|hat$|cap$|beret$|kepi$|shako$|hair$|wig$|tankhelmet",
        Pattern.CASE_INSENSITIVE
    );

    private final TapArmorDefinition def;
    private final boolean hasDurability;
    private final Multimap<Attribute, AttributeModifier> customModifiers;

    public TapArmorItem(TapArmorDefinition def) {
        super(new TapArmorMaterial(def), def.toArmorType(), new Properties().stacksTo(1));
        this.def = def;
        this.hasDurability = this.type.getSlot() == EquipmentSlot.HEAD && !isAestheticHelmet(def);

        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
        builder.putAll(super.getDefaultAttributeModifiers(this.type.getSlot()));
        boolean isAltyn = def.id != null && def.id.toLowerCase(Locale.ROOT).contains("altyn");
        if (isAltyn) {
            float altynPenalty = (def.moveSpeedModifier < 0.95F) ? (def.moveSpeedModifier - 1.0F) : -0.13F;
            UUID speedUuid = UUID.nameUUIDFromBytes(("tap_armors_speed_" + def.id).getBytes(StandardCharsets.UTF_8));
            builder.put(
                Attributes.MOVEMENT_SPEED,
                new AttributeModifier(speedUuid, "TAP Armor Altyn speed penalty", altynPenalty, AttributeModifier.Operation.MULTIPLY_TOTAL)
            );
        }
        this.customModifiers = builder.build();
    }

    public TapArmorDefinition getDefinition() {
        return def;
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        return slot == this.type.getSlot() ? this.customModifiers : super.getDefaultAttributeModifiers(slot);
    }

    @Override
    @Nullable
    public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return TapArmorsMod.MOD_ID + ":textures/armor/" + def.textureId + ".png";
    }

    @Override
    public void onArmorTick(ItemStack stack, Level level, Player player) {
        if (level.isClientSide()) return;
        if (def.nightVision && player.tickCount % 20 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 260, 0, false, false, false));
        }
        if (def.waterBreathing && player.tickCount % 20 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 60, 0, false, false, false));
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        if (def.description != null && !def.description.isEmpty()) {
            tooltip.add(Component.literal(def.description).withStyle(ChatFormatting.GRAY));
        }
    }

    public static boolean isAestheticHelmet(TapArmorDefinition def) {
        if (def == null) return true;
        String id = def.id != null ? def.id.toLowerCase(Locale.ROOT) : "";
        String name = def.name != null ? def.name.toLowerCase(Locale.ROOT) : "";
        if (id.contains("tsh4") || name.contains("tsh-4") || name.contains("tsh4")) return true;
        return AESTHETIC_HELMET_PATTERN.matcher(id).find() || AESTHETIC_HELMET_PATTERN.matcher(name).find();
    }

    @Override
    public boolean isDamageable(ItemStack stack) {
        return hasDurability;
    }

    @Override
    public boolean isDamaged(ItemStack stack) {
        return hasDurability && super.isDamaged(stack);
    }

    @Override
    public void setDamage(ItemStack stack, int damage) {
        if (hasDurability) {
            super.setDamage(stack, damage);
        }
    }

    @Override
    public <T extends LivingEntity> int damageItem(ItemStack stack, int amount, T entity, Consumer<T> onBroken) {
        return hasDurability ? super.damageItem(stack, amount, entity, onBroken) : 0;
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(TapArmorClientHelper.createExtensions());
    }
}
