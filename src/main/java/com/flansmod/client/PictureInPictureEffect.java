/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.ObfuscationReflectionHelper
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.EntityRenderer
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.shader.Framebuffer
 *  net.minecraftforge.client.event.RenderWorldLastEvent
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.EXTFramebufferObject
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL13
 */
package com.flansmod.client;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.IScope;
import cpw.mods.fml.common.ObfuscationReflectionHelper;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.event.world.WorldEvent;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

@SideOnly(value=Side.CLIENT)
public final class PictureInPictureEffect {
    private static final int LENS_TEXTURE_SIZE = 1024;
    private static final int LENS_SEGMENTS = 32;
    private static final float MIN_ACTIVE_ZOOM = 0.9f;
    private static int lensTexture = -1;
    private static Framebuffer scopedSceneFramebuffer;
    private static int capturedTexture;
    private static int capturedSide;
    private static boolean captured;
    private static boolean renderingScopedWorld;
    private static int textureWidth;
    private static int textureHeight;
    private static final IntBuffer VIEWPORT;

    public static boolean usesModelLens(IScope scope) {
        if (scope instanceof AttachmentType) {
            return ((AttachmentType)scope).pictureInPicture;
        }
        return scope instanceof GunType && ((GunType)scope).pictureInPicture;
    }

    @SubscribeEvent
    public void onRenderWorldLast(RenderWorldLastEvent event) {
        if (!renderingScopedWorld) {
            PictureInPictureEffect.capture(Minecraft.func_71410_x(), event.partialTicks);
        }
    }

    @SubscribeEvent
    public void onWorldUnload(WorldEvent.Unload event) {
        if (event.world != null && event.world.field_72995_K) {
            PictureInPictureEffect.cleanup();
        }
    }

    private static void capture(Minecraft mc, float partialTicks) {
        captured = false;
        capturedTexture = -1;
        capturedSide = 0;
        if (!PictureInPictureEffect.isActive(mc)) {
            return;
        }
        if (PictureInPictureEffect.renderScopedWorld(mc, partialTicks)) {
            capturedTexture = PictureInPictureEffect.scopedSceneFramebuffer.field_147617_g;
            capturedSide = 1024;
            captured = true;
            return;
        }
        PictureInPictureEffect.captureScreenCrop(mc);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static boolean renderScopedWorld(Minecraft mc, float partialTicks) {
        Double previousZoom;
        Framebuffer previousMainFramebuffer;
        float magnification = PictureInPictureEffect.getModelMagnification();
        if (magnification <= 1.0f || !OpenGlHelper.func_148822_b()) {
            return false;
        }
        int previousFramebuffer = GL11.glGetInteger((int)36006);
        GL11.glGetInteger((int)2978, (IntBuffer)VIEWPORT);
        int previousViewportX = VIEWPORT.get(0);
        int previousViewportY = VIEWPORT.get(1);
        int previousViewportWidth = VIEWPORT.get(2);
        int previousViewportHeight = VIEWPORT.get(3);
        int previousActiveTexture = GL11.glGetInteger((int)34016);
        GL13.glActiveTexture((int)33984);
        int previousTextureUnit0 = GL11.glGetInteger((int)32873);
        GL13.glActiveTexture((int)previousActiveTexture);
        try {
            PictureInPictureEffect.ensureScopedSceneFramebuffer();
        }
        catch (RuntimeException exception) {
            GL13.glActiveTexture((int)33984);
            GL11.glBindTexture((int)3553, (int)previousTextureUnit0);
            GL13.glActiveTexture((int)previousActiveTexture);
            PictureInPictureEffect.restoreFramebuffer(previousFramebuffer);
            GL11.glViewport((int)previousViewportX, (int)previousViewportY, (int)previousViewportWidth, (int)previousViewportHeight);
            return false;
        }
        GL13.glActiveTexture((int)33984);
        try {
            previousMainFramebuffer = (Framebuffer)ObfuscationReflectionHelper.getPrivateValue(Minecraft.class, (Object)mc, (String[])new String[]{"framebufferMc", "field_147124_at"});
            previousZoom = (Double)ObfuscationReflectionHelper.getPrivateValue(EntityRenderer.class, (Object)mc.field_71460_t, (String[])new String[]{"cameraZoom", "af", "field_78503_V"});
        }
        catch (RuntimeException exception) {
            GL13.glActiveTexture((int)33984);
            GL11.glBindTexture((int)3553, (int)previousTextureUnit0);
            GL13.glActiveTexture((int)previousActiveTexture);
            PictureInPictureEffect.restoreFramebuffer(previousFramebuffer);
            GL11.glViewport((int)previousViewportX, (int)previousViewportY, (int)previousViewportWidth, (int)previousViewportHeight);
            return false;
        }
        int previousDisplayWidth = mc.field_71443_c;
        int previousDisplayHeight = mc.field_71440_d;
        boolean previousHideGui = mc.field_71474_y.field_74319_N;
        boolean previousAdvancedOpenGl = mc.field_71474_y.field_74349_h;
        boolean success = false;
        GL11.glPushAttrib((int)1048575);
        GL11.glMatrixMode((int)5889);
        GL11.glPushMatrix();
        GL11.glMatrixMode((int)5888);
        GL11.glPushMatrix();
        try {
            renderingScopedWorld = true;
            mc.field_71474_y.field_74319_N = true;
            mc.field_71474_y.field_74349_h = false;
            mc.field_71443_c = 1024;
            mc.field_71440_d = 1024;
            ObfuscationReflectionHelper.setPrivateValue(Minecraft.class, (Object)mc, (Object)scopedSceneFramebuffer, (String[])new String[]{"framebufferMc", "field_147124_at"});
            ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)mc.field_71460_t, (Object)Float.valueOf(magnification), (String[])new String[]{"cameraZoom", "af", "field_78503_V"});
            scopedSceneFramebuffer.func_147610_a(true);
            GL11.glClear((int)16640);
            mc.field_71460_t.func_78471_a(partialTicks, 0L);
            success = true;
            renderingScopedWorld = false;
        }
        catch (RuntimeException exception) {
            try {
                success = false;
                renderingScopedWorld = false;
                mc.field_71443_c = previousDisplayWidth;
                mc.field_71440_d = previousDisplayHeight;
                mc.field_71474_y.field_74319_N = previousHideGui;
                mc.field_71474_y.field_74349_h = previousAdvancedOpenGl;
            }
            catch (Throwable throwable) {
                renderingScopedWorld = false;
                mc.field_71443_c = previousDisplayWidth;
                mc.field_71440_d = previousDisplayHeight;
                mc.field_71474_y.field_74319_N = previousHideGui;
                mc.field_71474_y.field_74349_h = previousAdvancedOpenGl;
                ObfuscationReflectionHelper.setPrivateValue(Minecraft.class, (Object)mc, (Object)previousMainFramebuffer, (String[])new String[]{"framebufferMc", "field_147124_at"});
                ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)mc.field_71460_t, (Object)(previousZoom == null ? 1.0 : previousZoom), (String[])new String[]{"cameraZoom", "af", "field_78503_V"});
                PictureInPictureEffect.restoreFramebuffer(previousFramebuffer);
                GL11.glMatrixMode((int)5888);
                GL11.glPopMatrix();
                GL11.glMatrixMode((int)5889);
                GL11.glPopMatrix();
                GL11.glMatrixMode((int)5888);
                GL11.glPopAttrib();
                GL13.glActiveTexture((int)33984);
                GL11.glBindTexture((int)3553, (int)previousTextureUnit0);
                GL13.glActiveTexture((int)previousActiveTexture);
                GL11.glViewport((int)previousViewportX, (int)previousViewportY, (int)previousViewportWidth, (int)previousViewportHeight);
                throw throwable;
            }
            ObfuscationReflectionHelper.setPrivateValue(Minecraft.class, (Object)mc, (Object)previousMainFramebuffer, (String[])new String[]{"framebufferMc", "field_147124_at"});
            ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)mc.field_71460_t, (Object)(previousZoom == null ? 1.0 : previousZoom), (String[])new String[]{"cameraZoom", "af", "field_78503_V"});
            PictureInPictureEffect.restoreFramebuffer(previousFramebuffer);
            GL11.glMatrixMode((int)5888);
            GL11.glPopMatrix();
            GL11.glMatrixMode((int)5889);
            GL11.glPopMatrix();
            GL11.glMatrixMode((int)5888);
            GL11.glPopAttrib();
            GL13.glActiveTexture((int)33984);
            GL11.glBindTexture((int)3553, (int)previousTextureUnit0);
            GL13.glActiveTexture((int)previousActiveTexture);
            GL11.glViewport((int)previousViewportX, (int)previousViewportY, (int)previousViewportWidth, (int)previousViewportHeight);
        }
        mc.field_71443_c = previousDisplayWidth;
        mc.field_71440_d = previousDisplayHeight;
        mc.field_71474_y.field_74319_N = previousHideGui;
        mc.field_71474_y.field_74349_h = previousAdvancedOpenGl;
        ObfuscationReflectionHelper.setPrivateValue(Minecraft.class, (Object)mc, (Object)previousMainFramebuffer, (String[])new String[]{"framebufferMc", "field_147124_at"});
        ObfuscationReflectionHelper.setPrivateValue(EntityRenderer.class, (Object)mc.field_71460_t, (Object)(previousZoom == null ? 1.0 : previousZoom), (String[])new String[]{"cameraZoom", "af", "field_78503_V"});
        PictureInPictureEffect.restoreFramebuffer(previousFramebuffer);
        GL11.glMatrixMode((int)5888);
        GL11.glPopMatrix();
        GL11.glMatrixMode((int)5889);
        GL11.glPopMatrix();
        GL11.glMatrixMode((int)5888);
        GL11.glPopAttrib();
        GL13.glActiveTexture((int)33984);
        GL11.glBindTexture((int)3553, (int)previousTextureUnit0);
        GL13.glActiveTexture((int)previousActiveTexture);
        GL11.glViewport((int)previousViewportX, (int)previousViewportY, (int)previousViewportWidth, (int)previousViewportHeight);
        return success;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void captureScreenCrop(Minecraft mc) {
        int width = Math.max(1, mc.field_71443_c);
        int height = Math.max(1, mc.field_71440_d);
        int desiredSide = Math.max(1, Math.min(width, height));
        float magnification = PictureInPictureEffect.getModelMagnification();
        desiredSide = Math.max(1, Math.round((float)desiredSide / magnification));
        int side = Math.min(1024, desiredSide);
        int sourceX = Math.max(0, (width - side) / 2);
        int sourceY = Math.max(0, (height - side) / 2);
        PictureInPictureEffect.ensureLensTexture();
        int previousFramebuffer = GL11.glGetInteger((int)36006);
        int previousActiveTexture = GL11.glGetInteger((int)34016);
        GL13.glActiveTexture((int)33984);
        int previousTexture = GL11.glGetInteger((int)32873);
        GL11.glGetInteger((int)2978, (IntBuffer)VIEWPORT);
        try {
            PictureInPictureEffect.bindMainFramebufferIfNeeded(mc, previousFramebuffer);
            GL11.glBindTexture((int)3553, (int)lensTexture);
            GL11.glCopyTexSubImage2D((int)3553, (int)0, (int)0, (int)0, (int)sourceX, (int)sourceY, (int)side, (int)side);
            capturedTexture = lensTexture;
            capturedSide = side;
            captured = true;
        }
        finally {
            GL11.glBindTexture((int)3553, (int)previousTexture);
            PictureInPictureEffect.restoreFramebuffer(previousFramebuffer);
            GL11.glViewport((int)VIEWPORT.get(0), (int)VIEWPORT.get(1), (int)VIEWPORT.get(2), (int)VIEWPORT.get(3));
            GL13.glActiveTexture((int)previousActiveTexture);
        }
    }

    private static boolean isActive(Minecraft mc) {
        return mc != null && mc.field_71439_g != null && mc.field_71441_e != null && mc.field_71462_r == null && mc.field_71474_y.field_74320_O == 0 && FlansModClient.zoomProgress > 0.9f && PictureInPictureEffect.usesModelLens(FlansModClient.currentScope);
    }

    private static float getModelMagnification() {
        IScope scope = FlansModClient.currentScope;
        if (scope == null) {
            return 1.0f;
        }
        float scopeZoom = scope.hasVariableZoom() ? FlansModClient.lastZoomLevel : scope.getZoomFactor();
        float fovZoom = scope.hasVariableZoom() ? 1.0f : scope.getFOVFactor();
        return Math.max(1.0f, scopeZoom) * Math.max(1.0f, fovZoom);
    }

    private static void ensureLensTexture() {
        if (lensTexture < 0) {
            lensTexture = GL11.glGenTextures();
        }
        int activeTexture = GL11.glGetInteger((int)34016);
        GL13.glActiveTexture((int)33984);
        int previousTexture = GL11.glGetInteger((int)32873);
        GL11.glBindTexture((int)3553, (int)lensTexture);
        GL11.glTexParameteri((int)3553, (int)10241, (int)9729);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        GL11.glTexParameteri((int)3553, (int)10242, (int)33071);
        GL11.glTexParameteri((int)3553, (int)10243, (int)33071);
        if (textureWidth != 1024 || textureHeight != 1024) {
            textureWidth = 1024;
            textureHeight = 1024;
            GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)1024, (int)1024, (int)0, (int)6408, (int)5121, (ByteBuffer)null);
        }
        GL11.glBindTexture((int)3553, (int)previousTexture);
        GL13.glActiveTexture((int)activeTexture);
    }

    private static void ensureScopedSceneFramebuffer() {
        if (scopedSceneFramebuffer == null) {
            scopedSceneFramebuffer = new Framebuffer(1024, 1024, true);
            scopedSceneFramebuffer.func_147607_a(9729);
        } else if (PictureInPictureEffect.scopedSceneFramebuffer.field_147621_c != 1024 || PictureInPictureEffect.scopedSceneFramebuffer.field_147618_d != 1024) {
            scopedSceneFramebuffer.func_147613_a(1024, 1024);
            scopedSceneFramebuffer.func_147607_a(9729);
        }
        GL11.glBindTexture((int)3553, (int)PictureInPictureEffect.scopedSceneFramebuffer.field_147617_g);
        GL11.glTexParameteri((int)3553, (int)10242, (int)33071);
        GL11.glTexParameteri((int)3553, (int)10243, (int)33071);
    }

    private static void bindMainFramebufferIfNeeded(Minecraft mc, int previousFramebuffer) {
        if (mc.func_147110_a() == null || !OpenGlHelper.func_148822_b()) {
            return;
        }
        int mainFramebuffer = mc.func_147110_a().field_147616_f;
        if (previousFramebuffer != mainFramebuffer) {
            EXTFramebufferObject.glBindFramebufferEXT((int)36160, (int)mainFramebuffer);
            GL11.glViewport((int)0, (int)0, (int)Math.max(1, mc.field_71443_c), (int)Math.max(1, mc.field_71440_d));
        }
    }

    private static void restoreFramebuffer(int framebuffer) {
        int current = GL11.glGetInteger((int)36006);
        if (current != framebuffer) {
            EXTFramebufferObject.glBindFramebufferEXT((int)36160, (int)framebuffer);
        }
    }

    public static void renderGunLens(GunType gunType, float scale) {
        if (gunType == null || !gunType.pictureInPicture || !(FlansModClient.currentScope instanceof GunType) || FlansModClient.currentScope != gunType) {
            return;
        }
        PictureInPictureEffect.renderLens(gunType.pictureInPictureX, gunType.pictureInPictureY, gunType.pictureInPictureZ, gunType.pictureInPictureRadius, scale, gunType.pictureInPictureReticle, gunType.pictureInPictureReticleScale);
    }

    public static void renderAttachmentLens(AttachmentType attachment, float scale) {
        if (attachment == null || !attachment.pictureInPicture || !(FlansModClient.currentScope instanceof AttachmentType) || FlansModClient.currentScope != attachment) {
            return;
        }
        PictureInPictureEffect.renderLens(attachment.pictureInPictureX, attachment.pictureInPictureY, attachment.pictureInPictureZ, attachment.pictureInPictureRadius, scale, attachment.pictureInPictureReticle, attachment.pictureInPictureReticleScale);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void renderLens(float lensX, float lensY, float lensZ, float lensRadius, float scale, String reticle, float reticleScale) {
        if (!captured || capturedSide <= 0 || lensRadius <= 0.0f || scale <= 0.0f) {
            return;
        }
        Minecraft mc = Minecraft.func_71410_x();
        float uvScale = (float)capturedSide / 1024.0f;
        float x = lensX * scale;
        float centerY = lensY * scale;
        float centerZ = lensZ * scale;
        float radius = lensRadius * scale;
        GL11.glPushAttrib((int)1048575);
        int previousActiveTexture = GL11.glGetInteger((int)34016);
        try {
            GL13.glActiveTexture((int)33984);
            GL11.glDisable((int)2929);
            GL11.glDepthMask((boolean)false);
            GL11.glDisable((int)2896);
            GL11.glDisable((int)2884);
            GL11.glDisable((int)3008);
            GL11.glEnable((int)3553);
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            GL11.glBindTexture((int)3553, (int)capturedTexture);
            GL11.glDisable((int)3042);
            PictureInPictureEffect.drawLensDisk(x, centerY, centerZ, radius, uvScale, uvScale, false);
            if (reticle != null && reticle.length() > 0) {
                float overlayScale = Math.max(0.1f, reticleScale);
                GL11.glEnable((int)3042);
                GL11.glBlendFunc((int)770, (int)771);
                mc.field_71446_o.func_110577_a(FlansModResourceHandler.getScope(reticle));
                PictureInPictureEffect.drawLensDisk(x, centerY, centerZ, radius * overlayScale, 1.0f, 1.0f, true);
            }
        }
        finally {
            GL13.glActiveTexture((int)previousActiveTexture);
            GL11.glPopAttrib();
        }
    }

    private static void drawLensDisk(float x, float centerY, float centerZ, float radius, float textureUScale, float textureVScale, boolean flipVertical) {
        GL11.glBegin((int)6);
        GL11.glTexCoord2f((float)(textureUScale * 0.5f), (float)(textureVScale * 0.5f));
        GL11.glVertex3f((float)x, (float)centerY, (float)centerZ);
        for (int index = 0; index <= 32; ++index) {
            double angle = Math.PI * 2 * (double)index / 32.0;
            float horizontal = (float)Math.cos(angle);
            float vertical = (float)Math.sin(angle);
            float textureVertical = flipVertical ? -vertical : vertical;
            GL11.glTexCoord2f((float)(textureUScale * (0.5f + horizontal * 0.5f)), (float)(textureVScale * (0.5f + textureVertical * 0.5f)));
            GL11.glVertex3f((float)x, (float)(centerY + vertical * radius), (float)(centerZ + horizontal * radius));
        }
        GL11.glEnd();
    }

    public static void cleanup() {
        if (scopedSceneFramebuffer != null) {
            scopedSceneFramebuffer.func_147608_a();
            scopedSceneFramebuffer = null;
        }
        if (lensTexture >= 0) {
            GL11.glDeleteTextures((int)lensTexture);
            lensTexture = -1;
        }
        textureWidth = -1;
        textureHeight = -1;
        capturedTexture = -1;
        captured = false;
        capturedSide = 0;
    }

    static {
        capturedTexture = -1;
        textureWidth = -1;
        textureHeight = -1;
        VIEWPORT = BufferUtils.createIntBuffer((int)16);
    }
}

