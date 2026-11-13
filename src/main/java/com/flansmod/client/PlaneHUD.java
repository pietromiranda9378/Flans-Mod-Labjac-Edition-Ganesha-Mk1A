/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$ElementType
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$Post
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client;

import com.flansmod.client.RemoteDroneClientControl;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import org.lwjgl.opengl.GL11;

public class PlaneHUD
extends Gui {
    static double roll;
    static double pitch;
    static double yaw;
    static double w;
    static double h;
    static double y;
    static int kirmizi;
    static int yesil;
    static int mavi;
    static int renk;

    @SubscribeEvent
    public void asd(RenderGameOverlayEvent.Post event) {
        if (event.isCancelable()) {
            event.setCanceled(true);
        }
        if (event.type == RenderGameOverlayEvent.ElementType.HELMET && Minecraft.func_71410_x().field_71474_y.field_74320_O == 0) {
            EntityClientPlayerMP p = Minecraft.func_71410_x().field_71439_g;
            EntityPlane remotePlane = RemoteDroneClientControl.getActivePlane();
            if (p.field_70154_o != null && p.field_70154_o instanceof EntitySeat || remotePlane != null) {
                EntitySeat seat;
                boolean remotePilotView = remotePlane != null && !(p.field_70154_o instanceof EntitySeat);
                EntitySeat entitySeat = seat = remotePilotView ? RemoteDroneClientControl.getActivePilotSeat() : (EntitySeat)p.field_70154_o;
                if (seat == null) {
                    return;
                }
                if (seat.driver && seat.isOpticsModeActive()) {
                    return;
                }
                if (seat.driveable instanceof EntityPlane) {
                    double yawdifference;
                    float Mach;
                    EntityPlane plane = (EntityPlane)seat.driveable;
                    double croll = plane.axes.getRoll();
                    double proll = plane.prevAxes.getRoll();
                    double cpitch = plane.axes.getPitch();
                    double ppitch = plane.prevAxes.getPitch();
                    double cyaw = plane.axes.getYaw();
                    double pyaw = plane.prevAxes.getYaw();
                    roll = proll + (croll - proll) * (double)event.partialTicks;
                    pitch = -(ppitch + (cpitch - ppitch) * (double)event.partialTicks);
                    yaw = -(pyaw + (cyaw - pyaw) * (double)event.partialTicks);
                    w = event.resolution.func_78327_c();
                    h = event.resolution.func_78324_d();
                    y = plane.field_70163_u;
                    float dx = (float)(plane.field_70165_t - plane.field_70142_S);
                    float dy = (float)(plane.field_70163_u - plane.field_70137_T);
                    float dz = (float)(plane.field_70161_v - plane.field_70136_U);
                    Vector3f forwards = (Vector3f)plane.axes.getXAxis().normalise();
                    float speed = forwards.x * (float)plane.field_70159_w * (forwards.x * (float)plane.field_70159_w) + forwards.y * (float)plane.field_70181_x * (forwards.y * (float)plane.field_70181_x) + forwards.z * (float)plane.field_70179_y * (forwards.z * (float)plane.field_70179_y);
                    float advancedSpeed = (float)Math.sqrt(speed);
                    float cringedUniversalBuff = 1.0f;
                    float hiz = Mach = (float)((double)plane.control.V * 2.23694);
                    double cizgiicinyatay = MathHelper.func_76128_c((double)yaw);
                    double cizgiicindikey = MathHelper.func_76128_c((double)pitch);
                    FontRenderer fr = Minecraft.func_71410_x().field_71466_p;
                    double oran = h / 353.0;
                    GL11.glPushMatrix();
                    GL11.glEnable((int)3042);
                    GL11.glColor4d((double)1.0, (double)1.0, (double)1.0, (double)1.0);
                    Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("flansmod:gui/renk.png"));
                    GL11.glTranslated((double)(w / 2.0), (double)(h / 2.0), (double)0.0);
                    GL11.glScaled((double)(oran * 0.8), (double)(oran * 0.8), (double)1.0);
                    EntityClientPlayerMP viewEntity = remotePilotView && Minecraft.func_71410_x().field_71451_h != null ? Minecraft.func_71410_x().field_71451_h : p;
                    double playerpitch = viewEntity.field_70127_C + (viewEntity.field_70125_A - viewEntity.field_70127_C) * event.partialTicks;
                    double playeryaw = viewEntity.field_70126_B + (viewEntity.field_70177_z - viewEntity.field_70126_B) * event.partialTicks;
                    playerpitch = -playerpitch;
                    playeryaw = -playeryaw + 90.0;
                    double planepitch = pitch;
                    double planeyaw = yaw + 180.0;
                    double angleclosesttozero = yawdifference = planeyaw - playeryaw;
                    if (Math.abs(planeyaw + 360.0 - playeryaw) < angleclosesttozero) {
                        angleclosesttozero = planeyaw + 360.0 - playeryaw;
                    }
                    if (Math.abs(planeyaw - 360.0 - playeryaw) < angleclosesttozero) {
                        angleclosesttozero = planeyaw - 360.0 - playeryaw;
                    }
                    if (Math.abs(planeyaw - playeryaw + 360.0) < angleclosesttozero) {
                        angleclosesttozero = planeyaw - playeryaw + 360.0;
                    }
                    if (Math.abs(planeyaw - playeryaw - 360.0) < angleclosesttozero) {
                        angleclosesttozero = planeyaw - playeryaw - 360.0;
                    }
                    yawdifference = angleclosesttozero;
                    double actualplayerpitch = (90.0 - playerpitch) * 2.0 * (1.0 - (Math.cos(Math.toRadians(yawdifference)) / 2.0 + 0.5) + 1.0 - (Math.cos(Math.toRadians(roll)) / 2.0 + 0.5)) + playerpitch;
                    double actualplanepitch = (90.0 - planepitch) * 2.0 * (1.0 - (Math.cos(Math.toRadians(roll)) / 2.0 + 0.5)) + planepitch;
                    double pitchdifference = actualplanepitch - actualplayerpitch;
                    double pitchfactor = Math.cos(Math.toRadians(roll)) * pitchdifference;
                    double yawfactor = Math.sin(Math.toRadians(roll)) * yawdifference;
                    double sum = pitchfactor + yawfactor;
                    GL11.glTranslated((double)0.0, (double)(-sum * 3.0 + 120.0), (double)0.0);
                    double aralik = 20.0;
                    double yaricap = 60.0;
                    GL11.glPopMatrix();
                    if (seat.seatInfo.hasHUD) {
                        double fark;
                        kirmizi = seat.seatInfo.hudColorR;
                        yesil = seat.seatInfo.hudColorG;
                        mavi = seat.seatInfo.hudColorB;
                        renk = (kirmizi << 16) + (yesil << 8) + mavi;
                        GL11.glPushMatrix();
                        GL11.glEnable((int)3042);
                        GL11.glColor4d((double)((double)kirmizi / 255.0 * 1.0), (double)((double)yesil / 255.0 * 1.0), (double)((double)mavi / 255.0 * 1.0), (double)0.8);
                        Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("flansmod:gui/renk.png"));
                        GL11.glTranslated((double)(w / 2.0), (double)(h / 2.0), (double)0.0);
                        GL11.glScaled((double)(oran * 0.8), (double)(oran * 0.8), (double)1.0);
                        PlaneHUD.nisangah(0);
                        PlaneHUD.yukseklik(0);
                        GL11.glColor4d((double)((double)kirmizi / 255.0 * 0.85), (double)((double)yesil / 255.0 * 0.85), (double)((double)mavi / 255.0 * 0.85), (double)0.8);
                        Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("flansmod:gui/renk.png"));
                        while (yaw < 0.0) {
                            yaw += 360.0;
                        }
                        while (yaw > 0.0) {
                            yaw -= 360.0;
                        }
                        GL11.glPushMatrix();
                        GL11.glColor4d((double)((double)kirmizi / 255.0 * 0.85), (double)((double)yesil / 255.0 * 0.85), (double)((double)mavi / 255.0 * 0.85), (double)0.8);
                        Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("flansmod:gui/renk.png"));
                        GL11.glTranslated((double)0.0, (double)-135.0, (double)0.0);
                        GL11.glRotated((double)60.0, (double)0.0, (double)0.0, (double)1.0);
                        PlaneHUD.dortgen(15.0, 2.0, -1, 0);
                        GL11.glRotated((double)60.0, (double)0.0, (double)0.0, (double)1.0);
                        PlaneHUD.dortgen(15.0, 2.0, -1, 0);
                        GL11.glPopMatrix();
                        for (double i = -15.0; i <= 20.0; i += 5.0) {
                            int yatay;
                            GL11.glPushMatrix();
                            GL11.glTranslated((double)0.0, (double)-133.0, (double)0.0);
                            fark = i + yaw % 5.0;
                            GL11.glTranslated((double)(fark * 6.0), (double)0.0, (double)0.0);
                            GL11.glColor4d((double)((double)kirmizi / 255.0 * 0.85), (double)((double)yesil / 255.0 * 0.85), (double)((double)mavi / 255.0 * 0.85), (double)0.8);
                            Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("flansmod:gui/renk.png"));
                            int pi = MathHelper.func_76128_c((double)(yaw - yaw % 5.0 - i));
                            PlaneHUD.dortgen(1.0, 10.0, 0, 1);
                            for (yatay = MathHelper.func_76128_c((double)(yaw - yaw % 5.0 - i)); yatay < 360; yatay += 360) {
                            }
                            while (yatay > 360) {
                                yatay -= 360;
                            }
                            String s = yatay + "";
                            boolean yon = false;
                            if (s.equals("0") || s.equals("360")) {
                                s = "E";
                                yon = true;
                            }
                            if (s.equals("-90") || s.equals("270")) {
                                s = "S";
                                yon = true;
                            }
                            if (s.equals("-180") || s.equals("180")) {
                                s = "W";
                                yon = true;
                            }
                            if (s.equals("90") || s.equals("-270")) {
                                s = "N";
                                yon = true;
                            }
                            if (yon) {
                                GL11.glTranslated((double)0.0, (double)-12.0, (double)0.0);
                                GL11.glScaled((double)2.0, (double)2.0, (double)0.0);
                            }
                            GL11.glTranslated((double)((double)(-fr.func_78256_a(s)) / 2.0), (double)12.0, (double)0.0);
                            fr.func_78276_b(s, 0, 0, renk);
                            GL11.glPopMatrix();
                        }
                        GL11.glColor4d((double)((double)kirmizi / 255.0 * 0.85), (double)((double)yesil / 255.0 * 0.85), (double)((double)mavi / 255.0 * 0.85), (double)0.8);
                        Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("flansmod:gui/renk.png"));
                        GL11.glPushMatrix();
                        GL11.glRotated((double)(-roll), (double)0.0, (double)0.0, (double)1.0);
                        GL11.glPushMatrix();
                        GL11.glTranslated((double)0.0, (double)-15.0, (double)0.0);
                        PlaneHUD.dortgen(1.0, 20.0, 0, -1);
                        GL11.glPopMatrix();
                        GL11.glTranslated((double)-15.0, (double)0.0, (double)0.0);
                        PlaneHUD.dortgen(20.0, 1.0, -1, 0);
                        GL11.glTranslated((double)30.0, (double)0.0, (double)0.0);
                        PlaneHUD.dortgen(20.0, 1.0, 1, 0);
                        GL11.glPopMatrix();
                        for (int i = -90; i < 120; i += 30) {
                            GL11.glPushMatrix();
                            GL11.glRotated((double)i, (double)0.0, (double)0.0, (double)1.0);
                            GL11.glTranslated((double)0.0, (double)40.0, (double)0.0);
                            PlaneHUD.dortgen(1.0, 10.0, 0, 1);
                            GL11.glPopMatrix();
                        }
                        GL11.glPushMatrix();
                        GL11.glTranslated((double)65.0, (double)0.0, (double)0.0);
                        GL11.glTranslated((double)30.0, (double)0.0, (double)0.0);
                        PlaneHUD.dortgen(42.5, 1.0, 1, 0);
                        GL11.glTranslated((double)42.5, (double)-1.0, (double)0.0);
                        PlaneHUD.dortgen(1.0, 12.0, 1, 0);
                        GL11.glPushMatrix();
                        GL11.glTranslated((double)(1 + fr.func_78256_a(String.format("%.2f", y)) + 2), (double)0.0, (double)0.0);
                        PlaneHUD.dortgen(1.0, 12.0, 1, 0);
                        GL11.glPopMatrix();
                        GL11.glTranslated((double)0.0, (double)-6.5, (double)0.0);
                        PlaneHUD.dortgen(2 + fr.func_78256_a(String.format("%.2f", y)) + 2, 1.0, 1, 0);
                        GL11.glTranslated((double)0.0, (double)12.5, (double)0.0);
                        PlaneHUD.dortgen(2 + fr.func_78256_a(String.format("%.2f", y)) + 2, 1.0, 1, 0);
                        GL11.glPopMatrix();
                        GL11.glPushMatrix();
                        GL11.glTranslated((double)((double)fr.func_78256_a(String.format("%.2f", y)) / 2.0), (double)0.0, (double)0.0);
                        PlaneHUD.yazi(String.format("%.2f", y), renk, 140.0, 0.0, 1.0);
                        GL11.glPopMatrix();
                        for (double i = -80.0; i <= 80.0; i += 10.0) {
                            GL11.glPushMatrix();
                            GL11.glTranslated((double)30.0, (double)0.0, (double)0.0);
                            GL11.glTranslated((double)70.0, (double)0.0, (double)0.0);
                            fark = i + y % 10.0;
                            if (-50.0 < fark && fark < 50.0) {
                                GL11.glTranslated((double)0.0, (double)(fark * 2.0), (double)0.0);
                                GL11.glColor4d((double)((double)kirmizi / 255.0 * 0.85), (double)((double)yesil / 255.0 * 0.85), (double)((double)mavi / 255.0 * 0.85), (double)0.8);
                                Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("flansmod:gui/renk.png"));
                                PlaneHUD.dortgen(10.0, 1.0, 0, 0);
                                String s = MathHelper.func_76128_c((double)(y - y % 10.0 - i)) + "";
                                GL11.glTranslated((double)(fr.func_78256_a(s) + 2), (double)0.0, (double)0.0);
                                PlaneHUD.yazi(s, renk, 0.0, 0.0, 1.0);
                            }
                            GL11.glPopMatrix();
                        }
                        GL11.glColor4d((double)((double)kirmizi / 255.0 * 0.85), (double)((double)yesil / 255.0 * 0.85), (double)((double)mavi / 255.0 * 0.85), (double)0.8);
                        Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("flansmod:gui/renk.png"));
                        GL11.glPushMatrix();
                        GL11.glTranslated((double)-30.0, (double)0.0, (double)0.0);
                        GL11.glTranslated((double)-65.0, (double)0.0, (double)0.0);
                        PlaneHUD.dortgen(42.5, 1.0, -1, 0);
                        GL11.glTranslated((double)-42.5, (double)-1.0, (double)0.0);
                        PlaneHUD.dortgen(1.0, 12.0, -1, 0);
                        GL11.glPushMatrix();
                        double genislik = fr.func_78256_a(String.format("%.2f", Float.valueOf(hiz)));
                        GL11.glTranslated((double)(-genislik - 4.0), (double)0.0, (double)0.0);
                        PlaneHUD.dortgen(1.0, 12.0, -1, 0);
                        GL11.glPopMatrix();
                        GL11.glTranslated((double)0.0, (double)-6.5, (double)0.0);
                        PlaneHUD.dortgen(genislik + 5.0, 1.0, -1, 0);
                        GL11.glTranslated((double)0.0, (double)12.5, (double)0.0);
                        PlaneHUD.dortgen(genislik + 5.0, 1.0, -1, 0);
                        GL11.glPopMatrix();
                        GL11.glPushMatrix();
                        GL11.glTranslated((double)(-genislik / 2.0), (double)0.0, (double)0.0);
                        PlaneHUD.yazi(String.format("%.2f", Float.valueOf(hiz)), renk, -140.0, 0.0, 1.0);
                        GL11.glPopMatrix();
                        GL11.glPushMatrix();
                        GL11.glTranslated((double)((double)(-fr.func_78256_a((int)((double)plane.throttle * 100.0 / 1.0) + "%")) / 2.0), (double)0.0, (double)0.0);
                        PlaneHUD.yazi((int)((double)plane.throttle * 100.0 / 1.0) + "%", renk, -140.0, 12.0, 1.0);
                        GL11.glPopMatrix();
                        for (double i = -50.0; i < 50.0; i += 10.0) {
                            GL11.glPushMatrix();
                            GL11.glTranslated((double)-30.0, (double)0.0, (double)0.0);
                            double fark2 = i + (double)(hiz % 10.0f);
                            GL11.glTranslated((double)-70.0, (double)(fark2 * 2.0), (double)0.0);
                            if ((double)hiz - i >= 0.0 && -50.0 < fark2 && fark2 < 50.0) {
                                GL11.glColor4d((double)((double)kirmizi / 255.0 * 0.85), (double)((double)yesil / 255.0 * 0.85), (double)((double)mavi / 255.0 * 0.85), (double)0.8);
                                Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("flansmod:gui/renk.png"));
                                PlaneHUD.dortgen(10.0, 1.0, 0, 0);
                                String shiz = MathHelper.func_76128_c((double)((double)(hiz - hiz % 10.0f) - i)) + "";
                                fr.func_78276_b(shiz, -10 - fr.func_78256_a(shiz) + 4, -4, renk);
                            }
                            GL11.glPopMatrix();
                        }
                        GL11.glPopMatrix();
                    }
                }
            }
        }
    }

    public static void dortgen(double x, double y, int xhiza, int yhiza) {
        Tessellator t = Tessellator.field_78398_a;
        t.func_78382_b();
        double solx = -x / 2.0 + (double)xhiza * x / 2.0;
        double sagx = x / 2.0 + (double)xhiza * x / 2.0;
        double usty = -y / 2.0 + (double)yhiza * y / 2.0;
        double alty = y / 2.0 + (double)yhiza * y / 2.0;
        t.func_78377_a(solx, alty, 0.0);
        t.func_78377_a(sagx, alty, 0.0);
        t.func_78377_a(sagx, usty, 0.0);
        t.func_78377_a(solx, usty, 0.0);
        t.func_78381_a();
    }

    public static void yuvarlak(int i, double yaricap) {
        Tessellator t = Tessellator.field_78398_a;
        t.func_78371_b(9);
        while (i > 0) {
            double c = Math.cos(Math.toRadians(i));
            double s = Math.sin(Math.toRadians(i));
            t.func_78374_a(c * yaricap, s * yaricap, 0.0, (c + 1.0) / 2.0, (s + 1.0) / 2.0);
            --i;
        }
        t.func_78381_a();
    }

    public static void yazi(String s, int renk, double x, double y, double b) {
        FontRenderer fr = Minecraft.func_71410_x().field_71466_p;
        GL11.glPushMatrix();
        GL11.glTranslated((double)x, (double)y, (double)0.0);
        GL11.glScaled((double)b, (double)b, (double)1.0);
        fr.func_78276_b(s, -fr.func_78256_a(s) / 2, -fr.field_78288_b / 2, renk);
        GL11.glPopMatrix();
    }

    public static void nisangah(int tur) {
        switch (tur) {
            case 0: {
                double nisangahgenislik = 6.0;
                GL11.glPushMatrix();
                GL11.glTranslated((double)0.0, (double)(-nisangahgenislik), (double)0.0);
                PlaneHUD.dortgen(1.5, 6.0, 0, 0);
                GL11.glTranslated((double)0.0, (double)(nisangahgenislik * 2.0), (double)0.0);
                PlaneHUD.dortgen(1.5, 6.0, 0, 0);
                GL11.glTranslated((double)nisangahgenislik, (double)(-nisangahgenislik), (double)0.0);
                PlaneHUD.dortgen(6.0, 1.5, 0, 0);
                GL11.glTranslated((double)(-nisangahgenislik * 2.0), (double)0.0, (double)0.0);
                PlaneHUD.dortgen(6.0, 1.5, 0, 0);
                GL11.glPopMatrix();
                break;
            }
            case 1: {
                double nisangahgenislik = 8.0;
                GL11.glPushMatrix();
                GL11.glTranslated((double)(-nisangahgenislik), (double)0.0, (double)0.0);
                PlaneHUD.dortgen(1.5, 8.0, 0, 0);
                GL11.glTranslated((double)(nisangahgenislik * 2.0), (double)0.0, (double)0.0);
                PlaneHUD.dortgen(1.5, 8.0, 0, 0);
                GL11.glTranslated((double)(-nisangahgenislik), (double)nisangahgenislik, (double)0.0);
                PlaneHUD.dortgen(8.0, 1.5, 0, 0);
                GL11.glTranslated((double)0.0, (double)(-nisangahgenislik * 2.0), (double)0.0);
                PlaneHUD.dortgen(8.0, 1.5, 0, 0);
                GL11.glPopMatrix();
            }
        }
    }

    public static void yukseklik(int tur) {
        switch (tur) {
            case 0: {
                for (double i = -15.0; i < 25.0; i += 5.0) {
                    GL11.glPushMatrix();
                    GL11.glRotated((double)roll, (double)0.0, (double)0.0, (double)1.0);
                    double fark = i + pitch % 5.0;
                    GL11.glTranslated((double)0.0, (double)(fark * 5.0), (double)0.0);
                    GL11.glColor4d((double)((double)kirmizi / 255.0), (double)((double)yesil / 255.0), (double)((double)mavi / 255.0), (double)0.8);
                    Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("flansmod:gui/renk.png"));
                    boolean kisa = false;
                    boolean sifir = false;
                    int pi = MathHelper.func_76128_c((double)(pitch - pitch % 5.0 - i));
                    FontRenderer fr = Minecraft.func_71410_x().field_71466_p;
                    if (pi == 0) {
                        sifir = true;
                        GL11.glPushMatrix();
                        GL11.glTranslated((double)13.0, (double)0.0, (double)0.0);
                        PlaneHUD.dortgen(80.0, 1.5, 1, 0);
                        GL11.glPopMatrix();
                        GL11.glPushMatrix();
                        GL11.glTranslated((double)-13.0, (double)0.0, (double)0.0);
                        PlaneHUD.dortgen(80.0, 1.5, -1, 0);
                        GL11.glPopMatrix();
                    } else if (pi % 10 == 0) {
                        PlaneHUD.dortgen(80.0, 1.0, 0, 0);
                        PlaneHUD.yazi(pi + "", renk, fr.func_78256_a(pi + "") + 40, 0.0, 1.0);
                    }
                    GL11.glPopMatrix();
                }
                break;
            }
        }
    }
}

