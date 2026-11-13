/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$ClientTickEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$Phase
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommand
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraftforge.client.ClientCommandHandler
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$ElementType
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$Post
 *  net.minecraftforge.common.MinecraftForge
 *  org.lwjgl.input.Keyboard
 */
package com.flansmod.client;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.PictureInPictureEffect;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.IScope;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.types.InfoType;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import org.lwjgl.input.Keyboard;

public class PipCalibrationCommand
extends CommandBase {
    private IScope target;
    private float[] original;
    private boolean originallyEnabled;
    private int cooldown;

    public static void register() {
        PipCalibrationCommand tool = new PipCalibrationCommand();
        ClientCommandHandler.instance.func_71560_a((ICommand)tool);
        FMLCommonHandler.instance().bus().register((Object)tool);
        MinecraftForge.EVENT_BUS.register((Object)tool);
    }

    public String func_71517_b() {
        return "flanspip";
    }

    public String func_71518_a(ICommandSender sender) {
        return "/flanspip [on|off|reset|copy|save|scale <value>|set <x|y|z|radius|scale|reticlescale> <value>]";
    }

    public boolean func_71519_b(ICommandSender sender) {
        return true;
    }

    private IScope heldScope() {
        Minecraft mc = Minecraft.func_71410_x();
        ItemStack stack = mc.field_71439_g == null ? null : mc.field_71439_g.func_70694_bm();
        return stack != null && stack.func_77973_b() instanceof ItemGun ? ((ItemGun)stack.func_77973_b()).type.getCurrentScope(stack) : null;
    }

    public void func_71515_b(ICommandSender sender, String[] args) {
        int index;
        boolean directScale;
        String action = args.length == 0 ? "on" : args[0].toLowerCase(Locale.ROOT);
        boolean bl = directScale = action.equals("scale") || action.equals("reticlescale");
        if (!action.equals("set") && !directScale && args.length > 1 || action.equals("set") && args.length != 3 || directScale && args.length != 2) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        if (action.equals("off")) {
            this.target = null;
            PipCalibrationCommand.message("PiP editor disabled. Live edits remain until restart; use save to export before disabling.");
            return;
        }
        if (action.equals("on")) {
            float[] v;
            IScope held = this.heldScope();
            if (held == null) {
                PipCalibrationCommand.message("Hold a gun first. Its fitted scope, or built-in scope, will be edited.");
                return;
            }
            if (this.target != held) {
                this.target = held;
                this.original = this.values();
                this.originallyEnabled = PictureInPictureEffect.usesModelLens(this.target);
            }
            if ((v = this.values())[3] <= 0.0f) {
                v[3] = 0.5f;
            }
            this.apply(v, true);
            FlansModClient.ironSightCalibration = false;
            FlansModClient.ironSightCalibrationAdsLock = false;
            FlansModClient.ironSightCalibrationViewZoom = 1.0f;
            PipCalibrationCommand.message("PiP editor: " + ((InfoType)((Object)this.target)).shortName + ". Aim to preview; /flanspip save exports config.");
            return;
        }
        if (this.target == null) {
            PipCalibrationCommand.message("Enable the editor with /flanspip on first.");
            return;
        }
        if (action.equals("reset")) {
            this.apply(this.original, this.originallyEnabled);
            PipCalibrationCommand.message("Restored values from when editing started.");
            return;
        }
        if (action.equals("copy")) {
            GuiScreen.func_146275_d((String)this.config());
            PipCalibrationCommand.message("PiP config copied.");
            return;
        }
        if (action.equals("save")) {
            this.export();
            return;
        }
        if (directScale) {
            float[] v = this.values();
            v[4] = PipCalibrationCommand.parseValue(args[1], true);
            this.apply(v, true);
            PipCalibrationCommand.message(String.format(Locale.ROOT, "PiP reticle scale set to %.3f.", Float.valueOf(v[4])));
            return;
        }
        if (action.equals("set") && (index = PipCalibrationCommand.fieldIndex(args[1])) >= 0) {
            float[] v = this.values();
            v[index] = PipCalibrationCommand.parseValue(args[2], index >= 3);
            this.apply(v, true);
            PipCalibrationCommand.message(String.format(Locale.ROOT, "PiP %s set to %.3f.", index == 4 ? "reticle scale" : args[1].toLowerCase(Locale.ROOT), Float.valueOf(v[index])));
            return;
        }
        throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
    }

    private static int fieldIndex(String field) {
        if ("x".equalsIgnoreCase(field)) {
            return 0;
        }
        if ("y".equalsIgnoreCase(field)) {
            return 1;
        }
        if ("z".equalsIgnoreCase(field)) {
            return 2;
        }
        if ("radius".equalsIgnoreCase(field)) {
            return 3;
        }
        if ("scale".equalsIgnoreCase(field) || "reticlescale".equalsIgnoreCase(field)) {
            return 4;
        }
        return -1;
    }

    private static float parseValue(String text, boolean positiveOnly) {
        float value;
        try {
            value = Float.parseFloat(text);
        }
        catch (NumberFormatException e) {
            throw new WrongUsageException("Value must be a finite number.", new Object[0]);
        }
        if (Float.isNaN(value) || Float.isInfinite(value) || Math.abs(value) > 10000.0f || positiveOnly && value < 0.01f) {
            throw new WrongUsageException("Use a finite value within +/-10000; radius and scale must be at least 0.01.", new Object[0]);
        }
        return value;
    }

    private float[] values() {
        if (this.target instanceof AttachmentType) {
            AttachmentType a = (AttachmentType)this.target;
            return new float[]{a.pictureInPictureX, a.pictureInPictureY, a.pictureInPictureZ, a.pictureInPictureRadius, a.pictureInPictureReticleScale};
        }
        GunType g = (GunType)this.target;
        return new float[]{g.pictureInPictureX, g.pictureInPictureY, g.pictureInPictureZ, g.pictureInPictureRadius, g.pictureInPictureReticleScale};
    }

    private void apply(float[] v, boolean enabled) {
        if (this.target instanceof AttachmentType) {
            AttachmentType a = (AttachmentType)this.target;
            a.pictureInPicture = enabled;
            a.pictureInPictureX = v[0];
            a.pictureInPictureY = v[1];
            a.pictureInPictureZ = v[2];
            a.pictureInPictureRadius = v[3];
            a.pictureInPictureReticleScale = v[4];
        } else {
            GunType g = (GunType)this.target;
            g.pictureInPicture = enabled;
            g.pictureInPictureX = v[0];
            g.pictureInPictureY = v[1];
            g.pictureInPictureZ = v[2];
            g.pictureInPictureRadius = v[3];
            g.pictureInPictureReticleScale = v[4];
        }
    }

    private String config() {
        float[] v = this.values();
        if (!PictureInPictureEffect.usesModelLens(this.target)) {
            return "// PiP disabled: remove PictureInPicture from the config.\n";
        }
        String reticle = this.target instanceof AttachmentType ? ((AttachmentType)this.target).pictureInPictureReticle : ((GunType)this.target).pictureInPictureReticle;
        return String.format(Locale.ROOT, "PictureInPicture %.4f %.4f %.4f %.4f%n", Float.valueOf(v[0]), Float.valueOf(v[1]), Float.valueOf(v[2]), Float.valueOf(v[3])) + (reticle == null || reticle.isEmpty() ? "" : "PictureInPictureReticle " + reticle + "\n") + String.format(Locale.ROOT, "PictureInPictureReticleScale %.4f%n", Float.valueOf(v[4]));
    }

    private void export() {
        try {
            Path directory = Minecraft.func_71410_x().field_71412_D.toPath().resolve("flans-pip");
            Files.createDirectories(directory, new FileAttribute[0]);
            String name = ((InfoType)((Object)this.target)).shortName.replaceAll("[^A-Za-z0-9_-]", "_");
            Path output = Files.createTempFile(directory, name + "-", ".txt", new FileAttribute[0]);
            Files.write(output, this.config().getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
            PipCalibrationCommand.message("Saved " + output.toAbsolutePath() + ". Paste these lines into the scope's config to keep them.");
        }
        catch (Exception e) {
            PipCalibrationCommand.message("Could not export PiP settings: " + e.getMessage());
        }
    }

    private static void message(String text) {
        if (Minecraft.func_71410_x().field_71439_g != null) {
            Minecraft.func_71410_x().field_71439_g.func_145747_a((IChatComponent)new ChatComponentText(text));
        }
    }

    @SubscribeEvent
    public void tick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || this.target == null) {
            return;
        }
        Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71441_e == null || mc.field_71439_g == null) {
            this.target = null;
            this.original = null;
            return;
        }
        if (mc.field_71462_r != null || !mc.field_71415_G || this.heldScope() != this.target || FlansModClient.ironSightCalibration) {
            return;
        }
        if (this.cooldown > 0) {
            --this.cooldown;
            return;
        }
        if (Keyboard.isKeyDown((int)25)) {
            this.export();
            this.cooldown = 12;
            return;
        }
        float step = Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54) ? 0.1f : 0.01f;
        float[] v = this.values();
        boolean changed = false;
        int[] negative = new int[]{203, 208, 12, 26, 51};
        int[] positive = new int[]{205, 200, 13, 27, 52};
        for (int i = 0; i < v.length; ++i) {
            int direction;
            boolean positiveDown = Keyboard.isKeyDown((int)positive[i]);
            boolean negativeDown = Keyboard.isKeyDown((int)negative[i]);
            if (i == 4) {
                negativeDown |= Keyboard.isKeyDown((int)199);
                positiveDown |= Keyboard.isKeyDown((int)207);
            }
            if ((direction = (positiveDown ? 1 : 0) - (negativeDown ? 1 : 0)) == 0) continue;
            v[i] = Math.max(i >= 3 ? 0.01f : -10000.0f, Math.min(10000.0f, v[i] + (float)direction * step));
            changed = true;
        }
        if (changed) {
            this.apply(v, true);
            this.cooldown = 2;
        }
    }

    @SubscribeEvent
    public void overlay(RenderGameOverlayEvent.Post event) {
        if (event.type != RenderGameOverlayEvent.ElementType.ALL || this.target == null) {
            return;
        }
        Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71439_g == null || mc.field_71462_r != null) {
            return;
        }
        float[] v = this.values();
        String[] lines = new String[]{"PiP editor: " + ((InfoType)((Object)this.target)).shortName, this.heldScope() == this.target ? "Aim to preview. Changes affect all copies of this scope." : "Paused: hold the original gun/scope.", String.format(Locale.ROOT, "X %.3f  Y %.3f  Z %.3f  Radius %.3f  Reticle %.3f", Float.valueOf(v[0]), Float.valueOf(v[1]), Float.valueOf(v[2]), Float.valueOf(v[3]), Float.valueOf(v[4])), "Left/Right: X | Up/Down: Y | -/=: Z | [/]: radius | ,/. or Home/End: reticle scale", "Shift: faster | P: export | /flanspip reset, copy, save, off", FlansModClient.ironSightCalibration ? "Paused while iron-sight editor is active." : "Units: model pixels after flipAll. Save exports a config snippet."};
        for (int i = 0; i < lines.length; ++i) {
            mc.field_71466_p.func_78261_a(lines[i], 6, 6 + i * 11, 0xFFFFFF);
        }
    }

    public List func_71516_a(ICommandSender sender, String[] args) {
        if (args.length == 1) {
            return PipCalibrationCommand.func_71530_a((String[])args, (String[])new String[]{"on", "off", "reset", "copy", "save", "scale", "reticlescale", "set"});
        }
        return args.length == 2 && args[0].equalsIgnoreCase("set") ? PipCalibrationCommand.func_71530_a((String[])args, (String[])new String[]{"x", "y", "z", "radius", "scale", "reticlescale"}) : null;
    }
}

