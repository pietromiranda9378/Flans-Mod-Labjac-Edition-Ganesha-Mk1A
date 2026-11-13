/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.ICommand
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraftforge.client.ClientCommandHandler
 */
package com.flansmod.client;

import com.flansmod.client.FlansModClient;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraftforge.client.ClientCommandHandler;

public class IronSightCalibrationCommand
extends CommandBase {
    public static void register() {
        ClientCommandHandler.instance.func_71560_a((ICommand)new IronSightCalibrationCommand());
    }

    public String func_71517_b() {
        return "flansironsight";
    }

    public String func_71518_a(ICommandSender sender) {
        return "/flansironsight <on|off|toggle>";
    }

    public void func_71515_b(ICommandSender sender, String[] args) throws CommandException {
        String action;
        if (args.length > 1) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        String string = action = args.length == 0 ? "toggle" : args[0].toLowerCase();
        if (action.equals("on")) {
            FlansModClient.ironSightCalibration = true;
        } else if (action.equals("off")) {
            FlansModClient.ironSightCalibration = false;
        } else if (action.equals("toggle")) {
            FlansModClient.ironSightCalibration = !FlansModClient.ironSightCalibration;
        } else {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        if (!FlansModClient.ironSightCalibration) {
            FlansModClient.ironSightCalibrationAdsLock = false;
            FlansModClient.ironSightCalibrationViewZoom = 1.0f;
        }
        sender.func_145747_a((IChatComponent)new ChatComponentText("Iron sight calibration " + (FlansModClient.ironSightCalibration ? "enabled" : "disabled") + "."));
    }

    public boolean func_71519_b(ICommandSender sender) {
        return true;
    }

    public List func_71516_a(ICommandSender sender, String[] args) {
        return args.length == 1 ? IronSightCalibrationCommand.func_71530_a((String[])args, (String[])new String[]{"on", "off", "toggle"}) : null;
    }
}

