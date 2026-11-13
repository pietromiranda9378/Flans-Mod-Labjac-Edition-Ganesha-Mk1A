/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.flansmod.common.teams;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.DriveableData;
import com.flansmod.common.driveables.ItemPlane;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.entity.EntityPlaneTarget;
import com.flansmod.common.entity.PlaneTargetType;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class CommandPlaneTarget
extends CommandBase {
    public String func_71517_b() {
        return "flanTargetPlane";
    }

    public int func_82362_a() {
        return 2;
    }

    public void func_71515_b(ICommandSender sender, String[] args) {
        DriveableData data;
        int profileIndex;
        if (args.length == 0 || args[0].equalsIgnoreCase("help") || args[0].equals("?")) {
            this.sendHelp(sender);
            return;
        }
        if (args[0].equalsIgnoreCase("list")) {
            this.listTargets(sender);
            return;
        }
        if (args[0].equalsIgnoreCase("clear")) {
            this.clearTargets(sender);
            return;
        }
        int n = profileIndex = args[0].equalsIgnoreCase("spawn") ? 1 : 0;
        if (args.length <= profileIndex) {
            this.sendHelp(sender);
            return;
        }
        PlaneTargetType profile = PlaneTargetType.getTarget(args[profileIndex]);
        if (profile == null) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("Unknown plane target profile: " + args[profileIndex]));
            return;
        }
        PlaneType planeType = profile.getPlaneType();
        if (planeType == null || planeType.item == null || !(planeType.item instanceof ItemPlane)) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("Target profile " + profile.shortName + " references an unavailable plane: " + profile.planeShortName));
            return;
        }
        if (!(sender instanceof EntityPlayerMP)) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("Spawn a target from in-game so its default position and heading can be calculated."));
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)sender;
        String maneuverOverride = null;
        int nextArgument = profileIndex + 1;
        if (args.length > nextArgument && EntityPlaneTarget.isManeuverName(args[nextArgument])) {
            maneuverOverride = args[nextArgument];
            ++nextArgument;
        }
        World world = player.field_70170_p;
        Vec3 look = player.func_70040_Z();
        double x = player.field_70165_t + look.field_72450_a * 48.0;
        double y = Math.max(player.field_70163_u + 5.0, player.field_70163_u + 10.0 + look.field_72448_b * 48.0);
        double z = player.field_70161_v + look.field_72449_c * 48.0;
        int remaining = args.length - nextArgument;
        if (remaining != 0 && remaining != 3) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("Coordinates must be omitted or supplied as x y z."));
            return;
        }
        if (remaining == 3) {
            try {
                x = Double.parseDouble(args[nextArgument]);
                y = Double.parseDouble(args[nextArgument + 1]);
                z = Double.parseDouble(args[nextArgument + 2]);
            }
            catch (NumberFormatException e) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Coordinates must be numbers."));
                return;
            }
        }
        if ((data = this.createPlaneData((ItemPlane)planeType.item, world, profile.paintjobID)) == null) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("Could not create driveable data for plane " + planeType.shortName));
            return;
        }
        EntityPlaneTarget target = new EntityPlaneTarget(world, x, y, z, player.field_70177_z, 0.0f, 0.0f, planeType, data);
        target.configure(profile, maneuverOverride);
        world.func_72838_d((Entity)target);
        sender.func_145747_a((IChatComponent)new ChatComponentText("Spawned " + profile.shortName + " using " + planeType.shortName + " in a " + EntityPlaneTarget.maneuverName(EntityPlaneTarget.parseManeuver(maneuverOverride == null ? profile.maneuver : maneuverOverride)) + " maneuver."));
    }

    private void listTargets(ICommandSender sender) {
        if (PlaneTargetType.types.isEmpty()) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("No plane target profiles are loaded."));
            return;
        }
        sender.func_145747_a((IChatComponent)new ChatComponentText("Loaded plane target profiles:"));
        for (PlaneTargetType profile : PlaneTargetType.types) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("- " + profile.shortName + " -> " + profile.planeShortName + " [" + EntityPlaneTarget.maneuverName(EntityPlaneTarget.parseManeuver(profile.maneuver)) + "]"));
        }
    }

    private void clearTargets(ICommandSender sender) {
        if (!(sender instanceof EntityPlayerMP)) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("Run clear in-game so the current dimension can be selected."));
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)sender;
        World world = player.field_70170_p;
        AxisAlignedBB area = AxisAlignedBB.func_72330_a((double)(player.field_70165_t - 8192.0), (double)(player.field_70163_u - 8192.0), (double)(player.field_70161_v - 8192.0), (double)(player.field_70165_t + 8192.0), (double)(player.field_70163_u + 8192.0), (double)(player.field_70161_v + 8192.0));
        List targets = world.func_72872_a(EntityPlaneTarget.class, area);
        for (EntityPlaneTarget target : targets) {
            target.func_70106_y();
        }
        sender.func_145747_a((IChatComponent)new ChatComponentText("Removed " + targets.size() + " plane target(s)."));
    }

    private DriveableData createPlaneData(ItemPlane item, World world, int paintjobID) {
        ArrayList stacks = new ArrayList();
        item.func_150895_a(item, FlansMod.tabFlanDriveables, stacks);
        if (stacks.isEmpty()) {
            return null;
        }
        ItemStack stack = ((ItemStack)stacks.get(0)).func_77946_l();
        int maxPaintjob = Math.max(0, item.type.paintjobs.size() - 1);
        stack.func_77964_b(Math.max(0, Math.min(maxPaintjob, paintjobID)));
        return item.getPlaneData(stack, world);
    }

    private void sendHelp(ICommandSender sender) {
        sender.func_145747_a((IChatComponent)new ChatComponentText("/flanTargetPlane list"));
        sender.func_145747_a((IChatComponent)new ChatComponentText("/flanTargetPlane spawn <profile> [straight|circle|figure8|loop|weave] [x y z]"));
        sender.func_145747_a((IChatComponent)new ChatComponentText("/flanTargetPlane clear"));
    }

    public List func_71516_a(ICommandSender sender, String[] args) {
        if (args.length <= 1) {
            ArrayList<String> choices = new ArrayList<String>();
            choices.add("list");
            choices.add("spawn");
            choices.add("clear");
            choices.add("help");
            for (PlaneTargetType profile : PlaneTargetType.types) {
                choices.add(profile.shortName);
            }
            return CommandPlaneTarget.func_71530_a((String[])args, (String[])choices.toArray(new String[choices.size()]));
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("spawn")) {
            String[] profiles = new String[PlaneTargetType.types.size()];
            for (int i = 0; i < profiles.length; ++i) {
                profiles[i] = PlaneTargetType.types.get((int)i).shortName;
            }
            return CommandPlaneTarget.func_71530_a((String[])args, (String[])profiles);
        }
        if (args.length == 2 && !args[0].equalsIgnoreCase("spawn") || args.length == 3 && args[0].equalsIgnoreCase("spawn")) {
            return CommandPlaneTarget.func_71530_a((String[])args, (String[])new String[]{"straight", "circle", "figure8", "loop", "weave"});
        }
        return null;
    }

    public String func_71518_a(ICommandSender sender) {
        return "/flanTargetPlane <list|spawn|clear>";
    }
}

