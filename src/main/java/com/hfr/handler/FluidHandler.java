/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.StatCollector
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fluids.FluidRegistry
 */
package com.hfr.handler;

import net.minecraft.util.StatCollector;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;

public class FluidHandler {
    public static final Fluid STEAM = new Fluid("hfr_steam"){

        public String getLocalizedName() {
            return StatCollector.func_74838_a((String)(this.getUnlocalizedName() + ".name"));
        }
    }.setGaseous(true).setTemperature(523);
    public static final Fluid OIL = new Fluid("hfr_oil"){

        public String getLocalizedName() {
            return StatCollector.func_74838_a((String)(this.getUnlocalizedName() + ".name"));
        }
    }.setGaseous(true).setTemperature(300);
    public static final Fluid GAS = new Fluid("hfr_gas"){

        public String getLocalizedName() {
            return StatCollector.func_74838_a((String)(this.getUnlocalizedName() + ".name"));
        }
    }.setGaseous(true).setTemperature(300);
    public static final Fluid PETROIL = new Fluid("hfr_petroil"){

        public String getLocalizedName() {
            return StatCollector.func_74838_a((String)(this.getUnlocalizedName() + ".name"));
        }
    }.setGaseous(true).setTemperature(300);
    public static final Fluid DIESEL = new Fluid("hfr_diesel"){

        public String getLocalizedName() {
            return StatCollector.func_74838_a((String)(this.getUnlocalizedName() + ".name"));
        }
    }.setGaseous(true).setTemperature(300);
    public static final Fluid KEROSENE = new Fluid("hfr_kersoene"){

        public String getLocalizedName() {
            return StatCollector.func_74838_a((String)(this.getUnlocalizedName() + ".name"));
        }
    }.setGaseous(true).setTemperature(300);
    public static final Fluid PETROLEUM = new Fluid("hfr_petroleum"){

        public String getLocalizedName() {
            return StatCollector.func_74838_a((String)(this.getUnlocalizedName() + ".name"));
        }
    }.setGaseous(true).setTemperature(300);

    public static void init() {
        FluidRegistry.registerFluid((Fluid)STEAM);
        FluidRegistry.registerFluid((Fluid)OIL);
        FluidRegistry.registerFluid((Fluid)GAS);
        FluidRegistry.registerFluid((Fluid)PETROIL);
        FluidRegistry.registerFluid((Fluid)DIESEL);
        FluidRegistry.registerFluid((Fluid)KEROSENE);
        FluidRegistry.registerFluid((Fluid)PETROLEUM);
    }
}

