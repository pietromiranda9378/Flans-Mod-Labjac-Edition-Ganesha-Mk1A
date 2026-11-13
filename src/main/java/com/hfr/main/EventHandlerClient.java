/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$Phase
 *  cpw.mods.fml.common.gameevent.TickEvent$RenderTickEvent
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.AbstractClientPlayer
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.RenderPlayer
 *  net.minecraft.client.renderer.entity.RendererLivingEntity
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraftforge.client.event.ClientChatReceivedEvent
 *  net.minecraftforge.client.event.RenderGameOverlayEvent
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$ElementType
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$Post
 *  net.minecraftforge.client.event.RenderLivingEvent$Pre
 *  net.minecraftforge.client.event.RenderPlayerEvent$Pre
 *  net.minecraftforge.client.event.RenderWorldLastEvent
 *  net.minecraftforge.common.MinecraftForge
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.main;

import com.flansmod.client.RemoteDroneClientControl;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.hfr.handler.SLBMHandler;
import com.hfr.items.ModItems;
import com.hfr.main.ClientProxy;
import com.hfr.main.MainRegistry;
import com.hfr.packet.effect.PlayerDataPacket;
import com.hfr.render.hud.RenderFlagOverlay;
import com.hfr.render.hud.RenderRVIOverlay;
import com.hfr.render.hud.RenderRadarScreen;
import com.hfr.render.util.RenderAccessoryUtility;
import com.hfr.util.LoggingEngine;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.common.MinecraftForge;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class EventHandlerClient {
    public static boolean zoom = false;
    public static boolean lastEnabled = false;
    public static int lastOffset = 0;
    public static int lastRange = 500;
    boolean lock = false;
    public static boolean fps = false;
    public static boolean tilt = false;
    public static boolean shader = false;
    public static List<int[]> resourceBorders = new ArrayList<int[]>();
    boolean resources = false;
    public static HashMap<String, String> lookup = new HashMap();
    long time = -1L;
    int oldEnt = 0;

    public void register() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        FMLCommonHandler.instance().bus().register((Object)this);
    }

    @SubscribeEvent(receiveCanceled=true)
    public void drawHUD(RenderGameOverlayEvent event) {
        EntityClientPlayerMP player = Minecraft.func_71410_x().field_71439_g;
        if (event.type == RenderGameOverlayEvent.ElementType.CROSSHAIRS) {
            if (Minecraft.func_71410_x().field_71462_r == null) {
                if (Keyboard.isKeyDown((int)ClientProxy.toggleZoom.func_151463_i())) {
                    if (!this.lock) {
                        zoom = !zoom;
                        Minecraft.func_71410_x().field_71439_g.func_85030_a("hfr:item.toggle", 0.5f, 0.75f);
                    }
                    this.lock = true;
                } else if (Keyboard.isKeyDown((int)ClientProxy.hideCoord.func_151463_i())) {
                    if (!this.lock) {
                        RenderRadarScreen.showCoords = !RenderRadarScreen.showCoords;
                        Minecraft.func_71410_x().field_71439_g.func_85030_a("hfr:item.toggle", 0.25f, 1.25f);
                    }
                    this.lock = true;
                } else if (Keyboard.isKeyDown((int)ClientProxy.incScale.func_151463_i()) && RenderRadarScreen.scale < 3.0f) {
                    if (!this.lock) {
                        RenderRadarScreen.scale += 0.1f;
                        Minecraft.func_71410_x().field_71439_g.func_85030_a("hfr:item.toggle", 0.25f, 1.25f);
                    }
                    this.lock = true;
                } else if (Keyboard.isKeyDown((int)ClientProxy.decScale.func_151463_i()) && (double)RenderRadarScreen.scale > 0.5) {
                    if (!this.lock) {
                        RenderRadarScreen.scale -= 0.1f;
                        Minecraft.func_71410_x().field_71439_g.func_85030_a("hfr:item.toggle", 0.25f, 1.1f);
                    }
                    this.lock = true;
                } else if (Keyboard.isKeyDown((int)ClientProxy.slbm.func_151463_i())) {
                    if (!this.lock && SLBMHandler.flight > 0 && player.func_70115_ae()) {
                        player.openGui((Object)MainRegistry.instance, 100, player.field_70170_p, 0, 0, 0);
                    }
                    this.lock = true;
                } else if (Keyboard.isKeyDown((int)ClientProxy.filter.func_151463_i())) {
                    if (!this.lock) {
                        MainRegistry.chatfilter = !MainRegistry.chatfilter;
                        Minecraft.func_71410_x().field_71439_g.func_85030_a("hfr:item.toggle", 0.25f, 0.5f);
                    }
                    this.lock = true;
                } else if (Keyboard.isKeyDown((int)ClientProxy.markers.func_151463_i())) {
                    if (!this.lock) {
                        this.resources = !this.resources;
                        Minecraft.func_71410_x().field_71439_g.func_85030_a("hfr:item.toggle", 0.25f, 0.5f);
                    }
                    this.lock = true;
                } else if (Keyboard.isKeyDown((int)ClientProxy.flushLog.func_151463_i())) {
                    if (!this.lock) {
                        LoggingEngine.flush();
                        Minecraft.func_71410_x().field_71439_g.func_85030_a("hfr:item.toggle", 0.25f, 0.5f);
                    }
                    this.lock = true;
                } else {
                    this.lock = false;
                }
            }
            RenderFlagOverlay.drawFlag();
        }
        if (fps) {
            Minecraft.func_71410_x().field_71474_y.field_74350_i = 5;
        }
        if (tilt) {
            Minecraft.func_71410_x().field_71460_t.field_78532_q = 5;
        }
        if (shader && player.func_70681_au().nextInt(500) == 0) {
            Minecraft.func_71410_x().field_71460_t.func_147705_c();
        }
    }

    @SubscribeEvent
    public void drawRadar(RenderGameOverlayEvent.Post event) {
        if (event.type != RenderGameOverlayEvent.ElementType.ALL) {
            return;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        boolean localRadar = false;
        if (MainRegistry.enableRadar && minecraft.field_71439_g != null) {
            EntityPlane driveable = minecraft.field_71439_g.field_70154_o instanceof EntitySeat ? ((EntitySeat)minecraft.field_71439_g.field_70154_o).driveable : RemoteDroneClientControl.getActivePlane();
            DriveableType type = driveable == null ? null : driveable.getDriveableType();
            boolean bl = localRadar = type != null && (type.hasRadar || type.hasPlaneRadar);
        }
        if (!lastEnabled && !localRadar) {
            return;
        }
        int range = zoom ? 250 : Math.max(1, lastRange);
        RenderRadarScreen.renderRadar(lastOffset, range, zoom);
    }

    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent
    public void onRenderWorldLastEvent(RenderWorldLastEvent event) {
        RenderRVIOverlay.renderIndicators(event.partialTicks);
    }

    private int getLocalY(World world, int x, int y, int z) {
        for (int i = y + 10; i > y - 30; --i) {
            if (!world.func_147439_a(x, i, z).canPlaceTorchOnTop(world, x, i, z)) continue;
            return i;
        }
        return -1;
    }

    private void drawX(double x, double y, double z, int color) {
        GL11.glPushMatrix();
        GL11.glDisable((int)3553);
        GL11.glTranslated((double)x, (double)(y + 1.05), (double)z);
        GL11.glLineWidth((float)3.0f);
        Tessellator tess = Tessellator.field_78398_a;
        tess.func_78371_b(3);
        tess.func_78378_d(color);
        tess.func_78377_a(0.0, 0.0, 0.0);
        tess.func_78377_a(1.0, 0.0, 1.0);
        tess.func_78381_a();
        tess.func_78371_b(3);
        tess.func_78378_d(color);
        tess.func_78377_a(1.0, 0.0, 0.0);
        tess.func_78377_a(0.0, 0.0, 1.0);
        tess.func_78381_a();
        GL11.glLineWidth((float)2.0f);
        GL11.glEnable((int)3553);
        GL11.glPopMatrix();
    }

    @SubscribeEvent
    public void preRenderEvent(RenderPlayerEvent.Pre event) {
        Item item;
        RenderPlayer renderer = event.renderer;
        AbstractClientPlayer player = (AbstractClientPlayer)event.entityPlayer;
        ResourceLocation cloak = RenderAccessoryUtility.getCloakFromPlayer((EntityPlayer)player);
        if (player.func_70694_bm() != null && ((item = player.func_70694_bm().func_77973_b()) == ModItems.flaregun || item == ModItems.pakker)) {
            renderer.field_77109_a.field_78118_o = true;
        }
    }

    @SubscribeEvent
    public void preRenderEvent(RenderLivingEvent.Pre event) {
        if (event.entity instanceof EntityPlayer) {
            String clowder = lookup.get(event.entity.func_110124_au().toString());
            String own = lookup.get(Minecraft.func_71410_x().field_71439_g.func_110124_au().toString());
            if (clowder != null && !clowder.equals("###")) {
                String trueName = clowder.split("_")[0];
                clowder = own == null || own.equals("###") ? EnumChatFormatting.YELLOW + trueName : (own.equals(clowder) ? EnumChatFormatting.GREEN + trueName : (own.contains(trueName) ? EnumChatFormatting.BLUE + trueName : EnumChatFormatting.RED + trueName));
                this.renderTag((EntityPlayer)event.entity, event.x, event.y, event.z, event.renderer, clowder.replaceAll("_", " "));
            }
        }
    }

    private void renderTag(EntityPlayer player, double x, double y, double z, RendererLivingEntity renderer, String name) {
        EntityClientPlayerMP thePlayer = Minecraft.func_71410_x().field_71439_g;
        GL11.glAlphaFunc((int)516, (float)0.1f);
        if (this.func_110813_b((EntityLivingBase)player)) {
            float f2;
            float f = 1.6f;
            float f1 = 0.016666668f * f;
            double d3 = player.func_70068_e((Entity)thePlayer);
            float f3 = player.func_70093_af() ? RendererLivingEntity.NAME_TAG_RANGE_SNEAK : (f2 = RendererLivingEntity.NAME_TAG_RANGE);
            if (d3 < (double)(f2 * f2)) {
                String s = name;
                if (player.func_70093_af()) {
                    FontRenderer fontrenderer = Minecraft.func_71410_x().field_71466_p;
                    GL11.glPushMatrix();
                    GL11.glTranslatef((float)((float)x + 0.0f), (float)((float)y + player.field_70131_O + 0.75f), (float)((float)z));
                    GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
                    GL11.glRotatef((float)(-RenderManager.field_78727_a.field_78735_i), (float)0.0f, (float)1.0f, (float)0.0f);
                    GL11.glRotatef((float)RenderManager.field_78727_a.field_78732_j, (float)1.0f, (float)0.0f, (float)0.0f);
                    GL11.glScalef((float)(-f1), (float)(-f1), (float)f1);
                    GL11.glDisable((int)2896);
                    GL11.glTranslatef((float)0.0f, (float)(0.25f / f1), (float)0.0f);
                    GL11.glDepthMask((boolean)false);
                    GL11.glEnable((int)3042);
                    OpenGlHelper.func_148821_a((int)770, (int)771, (int)1, (int)0);
                    Tessellator tessellator = Tessellator.field_78398_a;
                    GL11.glDisable((int)3553);
                    tessellator.func_78382_b();
                    int i = fontrenderer.func_78256_a(s) / 2;
                    tessellator.func_78369_a(0.0f, 0.0f, 0.0f, 0.25f);
                    tessellator.func_78377_a((double)(-i - 1), -1.0, 0.0);
                    tessellator.func_78377_a((double)(-i - 1), 8.0, 0.0);
                    tessellator.func_78377_a((double)(i + 1), 8.0, 0.0);
                    tessellator.func_78377_a((double)(i + 1), -1.0, 0.0);
                    tessellator.func_78381_a();
                    GL11.glEnable((int)3553);
                    GL11.glDepthMask((boolean)true);
                    fontrenderer.func_78276_b(s, -fontrenderer.func_78256_a(s) / 2, 0, 0x20FFFFFF);
                    GL11.glEnable((int)2896);
                    GL11.glDisable((int)3042);
                    GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                    GL11.glPopMatrix();
                } else {
                    this.func_96449_a((EntityLivingBase)player, x, y, z, name, f1, d3);
                }
            }
        }
    }

    protected boolean func_110813_b(EntityLivingBase p_110813_1_) {
        return Minecraft.func_71382_s() && p_110813_1_ != RenderManager.field_78727_a.field_78734_h && !p_110813_1_.func_98034_c((EntityPlayer)Minecraft.func_71410_x().field_71439_g) && p_110813_1_.field_70153_n == null;
    }

    protected void func_96449_a(EntityLivingBase p_96449_1_, double p_96449_2_, double p_96449_4_, double p_96449_6_, String p_96449_8_, float p_96449_9_, double p_96449_10_) {
        if (p_96449_1_.func_70608_bn()) {
            this.func_147906_a((Entity)p_96449_1_, p_96449_8_, p_96449_2_, p_96449_4_ - 1.5, p_96449_6_, 64);
        } else {
            this.func_147906_a((Entity)p_96449_1_, p_96449_8_, p_96449_2_, p_96449_4_, p_96449_6_, 64);
        }
    }

    protected void func_147906_a(Entity p_147906_1_, String name, double p_147906_3_, double p_147906_5_, double p_147906_7_, int p_147906_9_) {
        double d3 = p_147906_1_.func_70068_e((Entity)RenderManager.field_78727_a.field_78734_h);
        if (d3 <= (double)(p_147906_9_ * p_147906_9_)) {
            FontRenderer fontrenderer = Minecraft.func_71410_x().field_71466_p;
            float f = 1.6f;
            float f1 = 0.016666668f * f;
            GL11.glPushMatrix();
            GL11.glTranslatef((float)((float)p_147906_3_ + 0.0f), (float)((float)p_147906_5_ + p_147906_1_.field_70131_O + 0.75f), (float)((float)p_147906_7_));
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(-RenderManager.field_78727_a.field_78735_i), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)RenderManager.field_78727_a.field_78732_j, (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glScalef((float)(-f1), (float)(-f1), (float)f1);
            GL11.glDisable((int)2896);
            GL11.glDepthMask((boolean)false);
            GL11.glDisable((int)2929);
            GL11.glEnable((int)3042);
            OpenGlHelper.func_148821_a((int)770, (int)771, (int)1, (int)0);
            Tessellator tessellator = Tessellator.field_78398_a;
            int b0 = 0;
            if (name.equals("deadmau5")) {
                b0 = -10;
            }
            GL11.glDisable((int)3553);
            tessellator.func_78382_b();
            int j = fontrenderer.func_78256_a(name) / 2;
            tessellator.func_78369_a(0.0f, 0.0f, 0.0f, 0.25f);
            tessellator.func_78377_a((double)(-j - 1), (double)(-1 + b0), 0.0);
            tessellator.func_78377_a((double)(-j - 1), (double)(8 + b0), 0.0);
            tessellator.func_78377_a((double)(j + 1), (double)(8 + b0), 0.0);
            tessellator.func_78377_a((double)(j + 1), (double)(-1 + b0), 0.0);
            tessellator.func_78381_a();
            GL11.glEnable((int)3553);
            fontrenderer.func_78276_b(name, -fontrenderer.func_78256_a(name) / 2, b0, 0x20FFFFFF);
            GL11.glEnable((int)2929);
            GL11.glDepthMask((boolean)true);
            fontrenderer.func_78276_b(name, -fontrenderer.func_78256_a(name) / 2, b0, -1);
            GL11.glEnable((int)2896);
            GL11.glDisable((int)3042);
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            GL11.glPopMatrix();
        }
    }

    @SubscribeEvent
    public void renderTick(TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            MainRegistry.smoothing = event.renderTickTime;
            if (MainRegistry.hfr_powerlog) {
                LoggingEngine.survey();
            }
        }
    }

    @SubscribeEvent
    public void chatReceivedEvent(ClientChatReceivedEvent event) {
        IChatComponent component = event.message;
        String raw = component.func_150260_c();
        String msg = component.func_150254_d();
        EntityClientPlayerMP player = Minecraft.func_71410_x().field_71439_g;
        Integer i = PlayerDataPacket.vals.get("clowderMute");
        if (i != null && i == 1) {
            System.out.println(raw);
            if (raw.endsWith("Citizen ]") || raw.endsWith("Officer ]") || raw.endsWith("Leader ]")) {
                event.setCanceled(true);
                return;
            }
            if (raw.startsWith("\u00a72<")) {
                return;
            }
            if (raw.startsWith("<")) {
                event.setCanceled(true);
                return;
            }
            return;
        }
        if (!MainRegistry.chatfilter) {
            return;
        }
        for (Map.Entry<String, String> pair : MainRegistry.sub.entrySet()) {
            String prev = msg;
            msg = msg.replaceAll("(?i)" + pair.getKey() + "", pair.getValue());
            while (!prev.equals(msg)) {
                prev = msg = msg.replaceAll("(?i)" + pair.getKey() + "", pair.getValue());
            }
        }
        ChatComponentText text = new ChatComponentText(msg);
        player.func_146105_b((IChatComponent)text);
        event.setCanceled(true);
    }
}

