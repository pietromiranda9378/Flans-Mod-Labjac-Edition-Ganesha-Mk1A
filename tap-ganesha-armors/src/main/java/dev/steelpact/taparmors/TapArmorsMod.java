package dev.steelpact.taparmors;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import dev.steelpact.taparmors.client.TapFirstPersonArmRenderer;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Mod(TapArmorsMod.MOD_ID)
public class TapArmorsMod {
    public static final String MOD_ID = "tap_armors";

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    private static final List<RegistryObject<Item>> HELMET_ITEMS = new ArrayList<>();
    private static final List<RegistryObject<Item>> UNIFORM_ITEMS = new ArrayList<>();
    private static final List<RegistryObject<Item>> LEG_BOOT_ITEMS = new ArrayList<>();

    static {
        List<TapArmorDefinition> defs = loadDefinitions();
        for (TapArmorDefinition def : defs) {
            RegistryObject<Item> reg = ITEMS.register(def.id, () -> new TapArmorItem(def));
            ArmorItem.Type type = def.toArmorType();
            if (type == ArmorItem.Type.HELMET) {
                HELMET_ITEMS.add(reg);
            } else if (type == ArmorItem.Type.CHESTPLATE) {
                UNIFORM_ITEMS.add(reg);
            } else {
                LEG_BOOT_ITEMS.add(reg);
            }
        }
    }

    public static final RegistryObject<CreativeModeTab> HELMETS_TAB = TABS.register("helmets", () ->
        CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.tap_armors.helmets"))
            .icon(() -> HELMET_ITEMS.isEmpty() ? ItemStack.EMPTY : new ItemStack(HELMET_ITEMS.get(0).get()))
            .displayItems((params, output) -> HELMET_ITEMS.forEach(ro -> output.accept(ro.get())))
            .build()
    );

    public static final RegistryObject<CreativeModeTab> UNIFORMS_TAB = TABS.register("uniforms", () ->
        CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.tap_armors.uniforms"))
            .icon(() -> UNIFORM_ITEMS.isEmpty() ? ItemStack.EMPTY : new ItemStack(UNIFORM_ITEMS.get(0).get()))
            .displayItems((params, output) -> UNIFORM_ITEMS.forEach(ro -> output.accept(ro.get())))
            .build()
    );

    public static final RegistryObject<CreativeModeTab> LEGS_BOOTS_TAB = TABS.register("legs_boots", () ->
        CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.tap_armors.legs_boots"))
            .icon(() -> LEG_BOOT_ITEMS.isEmpty() ? ItemStack.EMPTY : new ItemStack(LEG_BOOT_ITEMS.get(0).get()))
            .displayItems((params, output) -> LEG_BOOT_ITEMS.forEach(ro -> output.accept(ro.get())))
            .build()
    );

    public TapArmorsMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(modBus);
        TABS.register(modBus);
        if (FMLEnvironment.dist == Dist.CLIENT) {
            TapFirstPersonArmRenderer.register();
        }
    }

    private static List<TapArmorDefinition> loadDefinitions() {
        try (InputStream is = TapArmorsMod.class.getResourceAsStream("/data/tap_armors/armors.json")) {
            if (is == null) {
                return List.of();
            }
            Type listType = new TypeToken<List<TapArmorDefinition>>() {}.getType();
            List<TapArmorDefinition> parsed = new Gson().fromJson(new InputStreamReader(is, StandardCharsets.UTF_8), listType);
            return parsed != null ? parsed : List.of();
        } catch (Exception e) {
            throw new RuntimeException("Failed to load /data/tap_armors/armors.json", e);
        }
    }
}
