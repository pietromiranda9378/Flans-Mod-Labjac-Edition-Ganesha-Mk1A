/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.ReflectionHelper
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.Minecraft
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.potion.Potion
 *  net.minecraft.util.ResourceLocation
 */
package com.hfr.potion;

import com.hfr.main.MainRegistry;
import cpw.mods.fml.relauncher.ReflectionHelper;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;

public class HFRPotion
extends Potion {
    public static HFRPotion emp;

    public HFRPotion(int id, boolean isBad, int color) {
        super(id, isBad, color);
    }

    public static void init() {
        emp = HFRPotion.registerPotion(MainRegistry.empID, true, 255, "potion.hfr_emp", 0, 0);
    }

    public static HFRPotion registerPotion(int id, boolean isBad, int color, String name, int x, int y) {
        if (id >= Potion.field_76425_a.length) {
            Potion[] newArray = new Potion[Math.max(256, id)];
            System.arraycopy(Potion.field_76425_a, 0, newArray, 0, Potion.field_76425_a.length);
            Field field = ReflectionHelper.findField(Potion.class, (String[])new String[]{"field_76425_a", "potionTypes"});
            field.setAccessible(true);
            try {
                Field modfield = Field.class.getDeclaredField("modifiers");
                modfield.setAccessible(true);
                modfield.setInt(field, field.getModifiers() & 0xFFFFFFEF);
                field.set(null, newArray);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        HFRPotion effect = new HFRPotion(id, isBad, color);
        effect.func_76390_b(name);
        effect.func_76399_b(x, y);
        return effect;
    }

    @SideOnly(value=Side.CLIENT)
    public int func_76392_e() {
        ResourceLocation loc = new ResourceLocation("hfr", "textures/gui/potions.png");
        Minecraft.func_71410_x().field_71446_o.func_110577_a(loc);
        return super.func_76392_e();
    }

    public void func_76394_a(EntityLivingBase entity, int level) {
        if (this == emp) {
            // empty if block
        }
    }

    public boolean func_76397_a(int par1, int par2) {
        return false;
    }
}

