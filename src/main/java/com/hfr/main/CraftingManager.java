/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.registry.GameRegistry
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.IRecipe
 *  net.minecraftforge.oredict.ShapedOreRecipe
 */
package com.hfr.main;

import com.hfr.blocks.ModBlocks;
import com.hfr.items.ModItems;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class CraftingManager {
    public static void mainRegistry() {
        CraftingManager.AddCraftingRec();
        CraftingManager.AddSmeltingRec();
    }

    public static void AddCraftingRec() {
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack(ModBlocks.box, 2), (Object[])new Object[]{Blocks.field_150486_ae});
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack(ModBlocks.box, 2), (Object[])new Object[]{Blocks.field_150447_bR});
        GameRegistry.addRecipe((ItemStack)new ItemStack(Items.field_151121_aF, 3), (Object[])new Object[]{"##", Character.valueOf('#'), ModItems.part_sawdust});
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack(ModBlocks.barricade, 4), (Object[])new Object[]{Blocks.field_150354_m, ModItems.part_rubber});
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack(ModBlocks.barricade, 6), (Object[])new Object[]{Blocks.field_150354_m, ModItems.part_rubber, ModItems.part_sawdust});
        GameRegistry.addRecipe((ItemStack)new ItemStack(ModBlocks.machine_grainmill, 1), (Object[])new Object[]{"WWW", "BWB", "BMB", Character.valueOf('W'), ModItems.components_wood, Character.valueOf('M'), ModItems.components_mechanical, Character.valueOf('B'), Blocks.field_150347_e});
        GameRegistry.addRecipe((IRecipe)new ShapedOreRecipe(new ItemStack(ModItems.components_wood), new Object[]{"WSW", "WSW", "WSW", Character.valueOf('W'), "logWood", Character.valueOf('S'), Items.field_151055_y}));
        GameRegistry.addRecipe((IRecipe)new ShapedOreRecipe(new ItemStack(ModItems.components_scaffold), new Object[]{"IBI", "ISI", "IBI", Character.valueOf('I'), "ingotIron", Character.valueOf('B'), Blocks.field_150411_aY, Character.valueOf('S'), Blocks.field_150348_b}));
        GameRegistry.addRecipe((IRecipe)new ShapedOreRecipe(new ItemStack(ModItems.components_steel), new Object[]{"IBI", "ISI", "IBI", Character.valueOf('I'), ModItems.ingot_tap_steel, Character.valueOf('B'), "ingotIron", Character.valueOf('S'), ModItems.components_scaffold}));
        GameRegistry.addRecipe((IRecipe)new ShapedOreRecipe(new ItemStack(ModItems.components_mechanical), new Object[]{"FIF", "IGI", "FIF", Character.valueOf('I'), "ingotIron", Character.valueOf('F'), Items.field_151145_ak, Character.valueOf('G'), "ingotGold"}));
        GameRegistry.addRecipe((IRecipe)new ShapedOreRecipe(new ItemStack(ModItems.components_electronics), new Object[]{"BRD", "RGR", "DRB", Character.valueOf('R'), "dustRedstone", Character.valueOf('G'), "ingotGold", Character.valueOf('B'), Blocks.field_150430_aB, Character.valueOf('D'), Items.field_151107_aW}));
        GameRegistry.addRecipe((ItemStack)new ItemStack(ModItems.can, 24), (Object[])new Object[]{"S S", " S ", Character.valueOf('S'), ModItems.ingot_tap_steel});
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack(ModItems.canned_spam, 1), (Object[])new Object[]{Items.field_151115_aP, ModItems.can});
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack(ModItems.canned_jizz, 1), (Object[])new Object[]{Items.field_151123_aH, ModItems.can});
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack(ModItems.miner_supplies, 4), (Object[])new Object[]{Items.field_151028_Y, Items.field_151035_b, Items.field_151016_H, Items.field_151025_P});
        GameRegistry.addRecipe((ItemStack)new ItemStack(ModItems.canary), (Object[])new Object[]{"NNN", "NEN", "NNN", Character.valueOf('N'), Items.field_151074_bl, Character.valueOf('E'), Items.field_151110_aK});
        GameRegistry.addRecipe((ItemStack)new ItemStack(ModItems.clowder_banner), (Object[])new Object[]{"SS", "WS", "WS", Character.valueOf('W'), Blocks.field_150325_L, Character.valueOf('S'), Items.field_151055_y});
        GameRegistry.addRecipe((ItemStack)new ItemStack(ModItems.part_rubber, 1), (Object[])new Object[]{" A ", "AAA", " A ", Character.valueOf('A'), ModItems.part_raw_rubber});
    }

    public static void AddSmeltingRec() {
        GameRegistry.addSmelting((Item)ModItems.flour, (ItemStack)new ItemStack(Items.field_151025_P), (float)0.5f);
        GameRegistry.addSmelting((Item)Items.field_151103_aS, (ItemStack)new ItemStack(Items.field_151123_aH), (float)0.25f);
        GameRegistry.addSmelting((Item)ModItems.mutton_raw, (ItemStack)new ItemStack(ModItems.mutton_cooked), (float)0.5f);
        GameRegistry.addSmelting((Item)ModItems.squid_raw, (ItemStack)new ItemStack(ModItems.squid_cooked), (float)0.5f);
        GameRegistry.addSmelting((Item)ModItems.part_rubber_drop, (ItemStack)new ItemStack(ModItems.part_raw_rubber), (float)0.5f);
    }
}

