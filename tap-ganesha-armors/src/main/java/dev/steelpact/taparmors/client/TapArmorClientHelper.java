package dev.steelpact.taparmors.client;

import dev.steelpact.taparmors.TapArmorDefinition;
import dev.steelpact.taparmors.TapArmorItem;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

public class TapArmorClientHelper {
    public static IClientItemExtensions createExtensions() {
        return new IClientItemExtensions() {
            private TapArmorModel cachedModel;

            @Override
            public HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
                TapArmorDefinition def = (itemStack != null && itemStack.getItem() instanceof TapArmorItem item)
                    ? item.getDefinition()
                    : null;
                if (def == null) {
                    return original;
                }
                if (cachedModel == null) {
                    cachedModel = new TapArmorModel(def.meshId, def.modelScale, def.colorRgb);
                }
                cachedModel.setAllVisible(true);
                if (original != null) {
                    @SuppressWarnings("unchecked")
                    HumanoidModel<LivingEntity> orig = (HumanoidModel<LivingEntity>) original;
                    orig.copyPropertiesTo(cachedModel);
                    cachedModel.leftArm.visible = orig.leftArm.visible;
                    cachedModel.rightArm.visible = orig.rightArm.visible;
                }
                return cachedModel;
            }
        };
    }
}
