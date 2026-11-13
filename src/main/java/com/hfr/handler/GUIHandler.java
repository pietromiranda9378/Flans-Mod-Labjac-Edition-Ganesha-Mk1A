/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.IGuiHandler
 *  net.minecraft.client.gui.inventory.GuiChest
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.ContainerChest
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.world.World
 */
package com.hfr.handler;

import com.hfr.blocks.machine.MachineMarket;
import com.hfr.inventory.container.ContainerAlloy;
import com.hfr.inventory.container.ContainerBattery;
import com.hfr.inventory.container.ContainerBlastFurnace;
import com.hfr.inventory.container.ContainerBox;
import com.hfr.inventory.container.ContainerCoalGen;
import com.hfr.inventory.container.ContainerCoalMine;
import com.hfr.inventory.container.ContainerCrusher;
import com.hfr.inventory.container.ContainerDieselGen;
import com.hfr.inventory.container.ContainerDistillery;
import com.hfr.inventory.container.ContainerEFurnace;
import com.hfr.inventory.container.ContainerFactory;
import com.hfr.inventory.container.ContainerFlag;
import com.hfr.inventory.container.ContainerFlagBig;
import com.hfr.inventory.container.ContainerForceField;
import com.hfr.inventory.container.ContainerFoundry;
import com.hfr.inventory.container.ContainerGrainMill;
import com.hfr.inventory.container.ContainerHydro;
import com.hfr.inventory.container.ContainerLaunchPad;
import com.hfr.inventory.container.ContainerMachineBuilder;
import com.hfr.inventory.container.ContainerMachineEMP;
import com.hfr.inventory.container.ContainerMachineNet;
import com.hfr.inventory.container.ContainerMachineOilWell;
import com.hfr.inventory.container.ContainerMachineRadar;
import com.hfr.inventory.container.ContainerMachineRefinery;
import com.hfr.inventory.container.ContainerMachineSiren;
import com.hfr.inventory.container.ContainerMachineUni;
import com.hfr.inventory.container.ContainerNaval;
import com.hfr.inventory.container.ContainerRBMKElement;
import com.hfr.inventory.container.ContainerRailgun;
import com.hfr.inventory.container.ContainerSawmill;
import com.hfr.inventory.container.ContainerTank;
import com.hfr.inventory.container.ContainerTemple;
import com.hfr.inventory.container.ContainerTurbine;
import com.hfr.inventory.gui.GUIAlloy;
import com.hfr.inventory.gui.GUIBattery;
import com.hfr.inventory.gui.GUIBlastFurnace;
import com.hfr.inventory.gui.GUIBox;
import com.hfr.inventory.gui.GUICoalGen;
import com.hfr.inventory.gui.GUICoalMine;
import com.hfr.inventory.gui.GUIDieselGen;
import com.hfr.inventory.gui.GUIEFurnace;
import com.hfr.inventory.gui.GUIFactory;
import com.hfr.inventory.gui.GUIFlag;
import com.hfr.inventory.gui.GUIForceField;
import com.hfr.inventory.gui.GUIFoundry;
import com.hfr.inventory.gui.GUIGrainmill;
import com.hfr.inventory.gui.GUIHydro;
import com.hfr.inventory.gui.GUILaunchPad;
import com.hfr.inventory.gui.GUIMachineBuilder;
import com.hfr.inventory.gui.GUIMachineEMP;
import com.hfr.inventory.gui.GUIMachineMarket;
import com.hfr.inventory.gui.GUIMachineNet;
import com.hfr.inventory.gui.GUIMachineOilWell;
import com.hfr.inventory.gui.GUIMachineRadar;
import com.hfr.inventory.gui.GUIMachineRefinery;
import com.hfr.inventory.gui.GUIMachineSiren;
import com.hfr.inventory.gui.GUIMachineUni;
import com.hfr.inventory.gui.GUINaval;
import com.hfr.inventory.gui.GUIRBMKElement;
import com.hfr.inventory.gui.GUIRailgun;
import com.hfr.inventory.gui.GUISawmill;
import com.hfr.inventory.gui.GUIScreenDesignator;
import com.hfr.inventory.gui.GUIScreenSLBM;
import com.hfr.inventory.gui.GUITank;
import com.hfr.inventory.gui.GUITemple;
import com.hfr.inventory.gui.GUITurbine;
import com.hfr.inventory.gui.GuiFlagBig;
import com.hfr.tileentity.clowder.TileEntityFlag;
import com.hfr.tileentity.clowder.TileEntityFlagBig;
import com.hfr.tileentity.clowder.TileEntityOfficerChest;
import com.hfr.tileentity.machine.TileEntityBattery;
import com.hfr.tileentity.machine.TileEntityBox;
import com.hfr.tileentity.machine.TileEntityCoalGen;
import com.hfr.tileentity.machine.TileEntityDieselGen;
import com.hfr.tileentity.machine.TileEntityForceField;
import com.hfr.tileentity.machine.TileEntityFoundry;
import com.hfr.tileentity.machine.TileEntityHydro;
import com.hfr.tileentity.machine.TileEntityMachineAlloy;
import com.hfr.tileentity.machine.TileEntityMachineBlastFurnace;
import com.hfr.tileentity.machine.TileEntityMachineBuilder;
import com.hfr.tileentity.machine.TileEntityMachineCoalMine;
import com.hfr.tileentity.machine.TileEntityMachineCrusher;
import com.hfr.tileentity.machine.TileEntityMachineDerrick;
import com.hfr.tileentity.machine.TileEntityMachineDistillery;
import com.hfr.tileentity.machine.TileEntityMachineEFurnace;
import com.hfr.tileentity.machine.TileEntityMachineEMP;
import com.hfr.tileentity.machine.TileEntityMachineFactory;
import com.hfr.tileentity.machine.TileEntityMachineGrainmill;
import com.hfr.tileentity.machine.TileEntityMachineNet;
import com.hfr.tileentity.machine.TileEntityMachineRadar;
import com.hfr.tileentity.machine.TileEntityMachineRefinery;
import com.hfr.tileentity.machine.TileEntityMachineSawmill;
import com.hfr.tileentity.machine.TileEntityMachineSiren;
import com.hfr.tileentity.machine.TileEntityMachineTemple;
import com.hfr.tileentity.machine.TileEntityMachineTurbine;
import com.hfr.tileentity.machine.TileEntityMachineUni;
import com.hfr.tileentity.machine.TileEntityRBMKElement;
import com.hfr.tileentity.machine.TileEntityTank;
import com.hfr.tileentity.weapon.TileEntityLaunchPad;
import com.hfr.tileentity.weapon.TileEntityNaval;
import com.hfr.tileentity.weapon.TileEntityRailgun;
import cpw.mods.fml.common.network.IGuiHandler;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class GUIHandler
implements IGuiHandler {
    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        TileEntity entity = world.func_147438_o(x, y, z);
        switch (ID) {
            case 1: {
                if (entity instanceof TileEntityMachineSiren) {
                    return new ContainerMachineSiren(player.field_71071_by, (TileEntityMachineSiren)entity);
                }
                return null;
            }
            case 0: {
                if (entity instanceof TileEntityMachineRadar) {
                    return new ContainerMachineRadar(player.field_71071_by, (TileEntityMachineRadar)entity);
                }
                return null;
            }
            case 2: {
                if (entity instanceof TileEntityForceField) {
                    return new ContainerForceField(player.field_71071_by, (TileEntityForceField)entity);
                }
                return null;
            }
            case 3: {
                if (entity instanceof TileEntityLaunchPad) {
                    return new ContainerLaunchPad(player.field_71071_by, (TileEntityLaunchPad)entity);
                }
                return null;
            }
            case 4: {
                if (entity instanceof TileEntityMachineDerrick) {
                    return new ContainerMachineOilWell(player.field_71071_by, (TileEntityMachineDerrick)entity);
                }
                return null;
            }
            case 5: {
                if (entity instanceof TileEntityMachineRefinery) {
                    return new ContainerMachineRefinery(player.field_71071_by, (TileEntityMachineRefinery)entity);
                }
                return null;
            }
            case 7: {
                if (entity instanceof TileEntityRailgun) {
                    return new ContainerRailgun(player.field_71071_by, (TileEntityRailgun)entity);
                }
                return null;
            }
            case 6: {
                if (entity instanceof TileEntityTank) {
                    return new ContainerTank(player.field_71071_by, (TileEntityTank)entity);
                }
                return null;
            }
            case 8: {
                if (entity instanceof TileEntityNaval) {
                    return new ContainerNaval(player.field_71071_by, (TileEntityNaval)entity);
                }
                return null;
            }
            case 9: {
                if (entity instanceof TileEntityHydro) {
                    return new ContainerHydro(player.field_71071_by, (TileEntityHydro)entity);
                }
                return null;
            }
            case 10: {
                if (entity instanceof TileEntityMachineNet) {
                    return new ContainerMachineNet(player.field_71071_by, (TileEntityMachineNet)entity);
                }
                return null;
            }
            case 14: {
                if (entity instanceof TileEntityMachineBuilder) {
                    return new ContainerMachineBuilder(player.field_71071_by, (TileEntityMachineBuilder)entity);
                }
                return null;
            }
            case 15: {
                if (entity instanceof TileEntityMachineUni) {
                    return new ContainerMachineUni(player.field_71071_by, (TileEntityMachineUni)entity);
                }
                return null;
            }
            case 12: {
                if (entity instanceof TileEntityRBMKElement) {
                    return new ContainerRBMKElement(player.field_71071_by, (TileEntityRBMKElement)entity);
                }
                return null;
            }
            case 16: {
                if (entity instanceof TileEntityMachineEMP) {
                    return new ContainerMachineEMP(player.field_71071_by, (TileEntityMachineEMP)entity);
                }
                return null;
            }
            case 17: {
                if (entity instanceof TileEntityFlag) {
                    return new ContainerFlag(player.field_71071_by, (TileEntityFlag)entity);
                }
                return null;
            }
            case 20: {
                if (entity instanceof TileEntityMachineGrainmill) {
                    return new ContainerGrainMill(player.field_71071_by, (TileEntityMachineGrainmill)entity);
                }
                return null;
            }
            case 21: {
                if (entity instanceof TileEntityMachineBlastFurnace) {
                    return new ContainerBlastFurnace(player.field_71071_by, (TileEntityMachineBlastFurnace)entity);
                }
                return null;
            }
            case 22: {
                if (entity instanceof TileEntityBox) {
                    return new ContainerBox(player.field_71071_by, (TileEntityBox)entity);
                }
                return null;
            }
            case 23: {
                if (entity instanceof TileEntityMachineCoalMine) {
                    return new ContainerCoalMine(player.field_71071_by, (TileEntityMachineCoalMine)entity);
                }
                return null;
            }
            case 24: {
                if (entity instanceof TileEntityCoalGen) {
                    return new ContainerCoalGen(player.field_71071_by, (TileEntityCoalGen)entity);
                }
                return null;
            }
            case 25: {
                if (entity instanceof TileEntityMachineFactory) {
                    return new ContainerFactory(player.field_71071_by, (TileEntityMachineFactory)entity);
                }
                return null;
            }
            case 26: {
                if (entity instanceof TileEntityBattery) {
                    return new ContainerBattery(player.field_71071_by, (TileEntityBattery)entity);
                }
                return null;
            }
            case 27: {
                if (entity instanceof TileEntityDieselGen) {
                    return new ContainerDieselGen(player.field_71071_by, (TileEntityDieselGen)entity);
                }
                return null;
            }
            case 29: {
                if (entity instanceof TileEntityMachineTurbine) {
                    return new ContainerTurbine(player.field_71071_by, (TileEntityMachineTurbine)entity);
                }
                return null;
            }
            case 30: {
                if (entity instanceof TileEntityMachineTemple) {
                    return new ContainerTemple(player.field_71071_by, (TileEntityMachineTemple)entity);
                }
                return null;
            }
            case 31: {
                if (entity instanceof TileEntityMachineAlloy) {
                    return new ContainerAlloy(player.field_71071_by, (TileEntityMachineAlloy)entity);
                }
                return null;
            }
            case 32: {
                if (entity instanceof TileEntityMachineSawmill) {
                    return new ContainerSawmill(player.field_71071_by, (TileEntityMachineSawmill)entity);
                }
                return null;
            }
            case 33: {
                if (entity instanceof TileEntityMachineCrusher) {
                    return new ContainerCrusher(player.field_71071_by, (TileEntityMachineCrusher)entity);
                }
                return null;
            }
            case 34: {
                if (entity instanceof TileEntityMachineEFurnace) {
                    return new ContainerEFurnace(player.field_71071_by, (TileEntityMachineEFurnace)entity);
                }
                return null;
            }
            case 35: {
                if (entity instanceof TileEntityMachineDistillery) {
                    return new ContainerDistillery(player.field_71071_by, (TileEntityMachineDistillery)entity);
                }
                return null;
            }
            case 36: {
                if (entity instanceof TileEntityOfficerChest) {
                    return new ContainerChest((IInventory)player.field_71071_by, (IInventory)((TileEntityOfficerChest)entity));
                }
                return null;
            }
            case 19: {
                if (entity instanceof TileEntityFlagBig) {
                    return new ContainerFlagBig(player.field_71071_by, (TileEntityFlagBig)entity);
                }
                return null;
            }
            case 37: {
                if (entity instanceof TileEntityFoundry) {
                    return new ContainerFoundry(player.field_71071_by, (TileEntityFoundry)entity);
                }
                return null;
            }
        }
        return null;
    }

    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        TileEntity entity = world.func_147438_o(x, y, z);
        if (entity != null) {
            switch (ID) {
                case 1: {
                    if (entity instanceof TileEntityMachineSiren) {
                        return new GUIMachineSiren(player.field_71071_by, (TileEntityMachineSiren)entity);
                    }
                    return null;
                }
                case 0: {
                    if (entity instanceof TileEntityMachineRadar) {
                        return new GUIMachineRadar(player.field_71071_by, (TileEntityMachineRadar)entity);
                    }
                    return null;
                }
                case 2: {
                    if (entity instanceof TileEntityForceField) {
                        return new GUIForceField(player.field_71071_by, (TileEntityForceField)entity);
                    }
                    return null;
                }
                case 3: {
                    if (entity instanceof TileEntityLaunchPad) {
                        return new GUILaunchPad(player.field_71071_by, (TileEntityLaunchPad)entity);
                    }
                    return null;
                }
                case 4: {
                    if (entity instanceof TileEntityMachineDerrick) {
                        return new GUIMachineOilWell(player.field_71071_by, (TileEntityMachineDerrick)entity);
                    }
                    return null;
                }
                case 5: {
                    if (entity instanceof TileEntityMachineRefinery) {
                        return new GUIMachineRefinery(player.field_71071_by, (TileEntityMachineRefinery)entity);
                    }
                    return null;
                }
                case 7: {
                    if (entity instanceof TileEntityRailgun) {
                        return new GUIRailgun(player.field_71071_by, (TileEntityRailgun)entity);
                    }
                    return null;
                }
                case 6: {
                    if (entity instanceof TileEntityTank) {
                        return new GUITank(player.field_71071_by, (TileEntityTank)entity);
                    }
                    return null;
                }
                case 8: {
                    if (entity instanceof TileEntityNaval) {
                        return new GUINaval(player.field_71071_by, (TileEntityNaval)entity);
                    }
                    return null;
                }
                case 9: {
                    if (entity instanceof TileEntityHydro) {
                        return new GUIHydro(player.field_71071_by, (TileEntityHydro)entity);
                    }
                    return null;
                }
                case 10: {
                    if (entity instanceof TileEntityMachineNet) {
                        return new GUIMachineNet(player.field_71071_by, (TileEntityMachineNet)entity);
                    }
                    return null;
                }
                case 14: {
                    if (entity instanceof TileEntityMachineBuilder) {
                        return new GUIMachineBuilder(player.field_71071_by, (TileEntityMachineBuilder)entity);
                    }
                    return null;
                }
                case 15: {
                    if (entity instanceof TileEntityMachineUni) {
                        return new GUIMachineUni(player.field_71071_by, (TileEntityMachineUni)entity);
                    }
                    return null;
                }
                case 12: {
                    if (entity instanceof TileEntityRBMKElement) {
                        return new GUIRBMKElement(player.field_71071_by, (TileEntityRBMKElement)entity);
                    }
                    return null;
                }
                case 16: {
                    if (entity instanceof TileEntityMachineEMP) {
                        return new GUIMachineEMP(player.field_71071_by, (TileEntityMachineEMP)entity);
                    }
                    return null;
                }
                case 17: {
                    if (entity instanceof TileEntityFlag) {
                        return new GUIFlag(player.field_71071_by, (TileEntityFlag)entity);
                    }
                    return null;
                }
                case 20: {
                    if (entity instanceof TileEntityMachineGrainmill) {
                        return new GUIGrainmill(player.field_71071_by, (TileEntityMachineGrainmill)entity);
                    }
                    return null;
                }
                case 21: {
                    if (entity instanceof TileEntityMachineBlastFurnace) {
                        return new GUIBlastFurnace(player.field_71071_by, (TileEntityMachineBlastFurnace)entity);
                    }
                    return null;
                }
                case 22: {
                    if (entity instanceof TileEntityBox) {
                        return new GUIBox(player.field_71071_by, (TileEntityBox)entity);
                    }
                    return null;
                }
                case 23: {
                    if (entity instanceof TileEntityMachineCoalMine) {
                        return new GUICoalMine(player.field_71071_by, (TileEntityMachineCoalMine)entity);
                    }
                    return null;
                }
                case 24: {
                    if (entity instanceof TileEntityCoalGen) {
                        return new GUICoalGen(player.field_71071_by, (TileEntityCoalGen)entity);
                    }
                    return null;
                }
                case 25: {
                    if (entity instanceof TileEntityMachineFactory) {
                        return new GUIFactory(player.field_71071_by, (TileEntityMachineFactory)entity);
                    }
                    return null;
                }
                case 26: {
                    if (entity instanceof TileEntityBattery) {
                        return new GUIBattery(player.field_71071_by, (TileEntityBattery)entity);
                    }
                    return null;
                }
                case 27: {
                    if (entity instanceof TileEntityDieselGen) {
                        return new GUIDieselGen(player.field_71071_by, (TileEntityDieselGen)entity);
                    }
                    return null;
                }
                case 29: {
                    if (entity instanceof TileEntityMachineTurbine) {
                        return new GUITurbine(player.field_71071_by, (TileEntityMachineTurbine)entity);
                    }
                    return null;
                }
                case 30: {
                    if (entity instanceof TileEntityMachineTemple) {
                        return new GUITemple(player.field_71071_by, (TileEntityMachineTemple)entity);
                    }
                    return null;
                }
                case 31: {
                    if (entity instanceof TileEntityMachineAlloy) {
                        return new GUIAlloy(player.field_71071_by, (TileEntityMachineAlloy)entity);
                    }
                    return null;
                }
                case 32: {
                    if (entity instanceof TileEntityMachineSawmill) {
                        return new GUISawmill(player.field_71071_by, (TileEntityMachineSawmill)entity);
                    }
                    return null;
                }
                case 36: {
                    if (entity instanceof TileEntityOfficerChest) {
                        return new GuiChest((IInventory)player.field_71071_by, (IInventory)((TileEntityOfficerChest)entity));
                    }
                    return null;
                }
                case 19: {
                    if (entity instanceof TileEntityFlagBig) {
                        return new GuiFlagBig(player.field_71071_by, (TileEntityFlagBig)entity);
                    }
                    return null;
                }
                case 11: {
                    if (entity instanceof MachineMarket.TileEntityMarket) {
                        return new GUIMachineMarket(player, (MachineMarket.TileEntityMarket)entity);
                    }
                }
                case 34: {
                    if (entity instanceof TileEntityMachineEFurnace) {
                        return new GUIEFurnace(player.field_71071_by, (TileEntityMachineEFurnace)entity);
                    }
                    return null;
                }
                case 37: {
                    if (!(entity instanceof TileEntityFoundry)) break;
                    return new GUIFoundry(player.field_71071_by, (TileEntityFoundry)entity);
                }
            }
        } else {
            switch (ID) {
                case 99: {
                    return new GUIScreenDesignator(player);
                }
                case 100: {
                    return new GUIScreenSLBM(player);
                }
            }
        }
        return null;
    }
}

