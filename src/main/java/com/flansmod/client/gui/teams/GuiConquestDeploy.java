/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.StatCollector
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.gui.teams;

import com.flansmod.client.teams.ClientTeamsData;
import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketConquestSpawnSelect;
import com.flansmod.common.network.PacketDeployLayoutSave;
import com.flansmod.common.network.PacketTeamInfo;
import com.flansmod.common.network.PacketTeamSelect;
import com.flansmod.common.teams.DeployLayoutEntry;
import com.flansmod.common.teams.GameType;
import com.flansmod.common.teams.PlayerClass;
import com.flansmod.common.teams.TeamObjectiveSnapshot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import org.lwjgl.opengl.GL11;

public class GuiConquestDeploy
extends GuiScreen {
    private static final int HQ_BUTTON_ID = 0;
    private static final int POINT_BUTTON_OFFSET = 100;
    private static final int NODE_SIZE = 17;
    private static final int EDIT_BUTTON_X = 6;
    private static final int EDIT_BUTTON_Y = 6;
    private static final int EDIT_BUTTON_W = 34;
    private static final int EDIT_BUTTON_H = 13;
    private static final int IMAGE_HANDLE_SIZE = 6;
    private static final int CLASS_BUTTON_X = 6;
    private static final int CLASS_BUTTON_Y = 6;
    private static final int CLASS_BUTTON_W = 42;
    private static final int CLASS_BUTTON_H = 13;
    private static final int CLASS_ENTRY_W = 112;
    private static final int CLASS_ENTRY_H = 15;
    private static final float MAP_IMAGE_DARKEN_ALPHA = 12.0f;
    private static final long INTRO_FADE_MS = 1250L;
    private static final long DEPLOY_FADE_MS = 900L;
    private static long suppressDeployUntil;
    private List<TeamObjectiveSnapshot> objectives = new ArrayList<TeamObjectiveSnapshot>();
    private List<DeployNode> nodes = new ArrayList<DeployNode>();
    private int playerTeamID;
    private long deployOpenedTime;
    private String objectiveSignature = "";
    private String layoutSignature = "";
    private boolean editMode;
    private DeployNode draggingNode;
    private int draggingImageHandle;
    private int dragOffsetX;
    private int dragOffsetY;
    private float imageMinU = 0.0f;
    private float imageMinV = 0.0f;
    private float imageMaxU = 1.0f;
    private float imageMaxV = 1.0f;
    private boolean classMenuOpen;

    public void func_73866_w_() {
        if (this.deployOpenedTime == 0L) {
            this.deployOpenedTime = System.currentTimeMillis();
        }
        this.field_146292_n.clear();
        this.playerTeamID = this.getPlayerTeamID();
        this.syncImageUVsFromSnapshot();
        this.refreshObjectives(true);
    }

    public void func_73876_c() {
        super.func_73876_c();
        this.playerTeamID = this.getPlayerTeamID();
        if (!this.editMode && this.draggingImageHandle == 0) {
            this.syncImageUVsFromSnapshot();
        }
        this.refreshObjectives(false);
        this.updateButtonStates();
    }

    private void refreshObjectives(boolean forceLayout) {
        ArrayList<TeamObjectiveSnapshot> refreshedObjectives = new ArrayList<TeamObjectiveSnapshot>(ClientTeamsData.hudSnapshot.objectives);
        Collections.sort(refreshedObjectives, new Comparator<TeamObjectiveSnapshot>(){

            @Override
            public int compare(TeamObjectiveSnapshot first, TeamObjectiveSnapshot second) {
                return GuiConquestDeploy.getObjectiveLabel(first.name).compareTo(GuiConquestDeploy.getObjectiveLabel(second.name));
            }
        });
        String refreshedSignature = GuiConquestDeploy.getObjectiveSignature(refreshedObjectives);
        this.objectives = refreshedObjectives;
        String refreshedLayoutSignature = this.getLayoutSignature();
        if (forceLayout || !refreshedSignature.equals(this.objectiveSignature) || !refreshedLayoutSignature.equals(this.layoutSignature)) {
            this.objectiveSignature = refreshedSignature;
            this.layoutSignature = refreshedLayoutSignature;
            this.rebuildButtons();
        } else {
            this.updateButtonStates();
        }
    }

    private void rebuildButtons() {
        this.field_146292_n.clear();
        this.nodes.clear();
        if (this.isAssaultMode()) {
            this.rebuildAssaultButtons();
            this.updateButtonStates();
            return;
        }
        int count = this.objectives.size() + 1;
        int[] mapArea = this.getMapArea();
        int usableWidth = Math.max(80, mapArea[2] - 84);
        int gap = count <= 1 ? 0 : usableWidth / (count - 1);
        int startX = mapArea[0] + mapArea[2] / 2 - usableWidth / 2;
        int y = mapArea[1] + mapArea[3] / 2;
        if (this.editMode) {
            this.nodes.add(this.createNode("hq_" + ClientTeamsData.hudSnapshot.attackingTeamId, 0, "HQ1", "Team 1 HQ", startX, y - 16, null, 0));
            this.nodes.add(this.createNode("hq_" + ClientTeamsData.hudSnapshot.defendingTeamId, 1, "HQ2", "Team 2 HQ", startX, y + 16, null, 0));
        } else {
            int hqTeamID = this.playerTeamID == 0 ? ClientTeamsData.hudSnapshot.attackingTeamId : this.playerTeamID;
            this.nodes.add(this.createNode("hq_" + hqTeamID, 0, "HQ", "Headquarters", startX, y, null, 0));
        }
        for (int i = 0; i < this.objectives.size(); ++i) {
            TeamObjectiveSnapshot objective = this.objectives.get(i);
            this.nodes.add(this.createNode("objective_" + objective.id, 100 + i, GuiConquestDeploy.getObjectiveLabel(objective.name), GuiConquestDeploy.getObjectiveName(objective.name), startX + (i + 1) * gap, y, objective, objective.id));
        }
        this.updateButtonStates();
    }

    private void rebuildAssaultButtons() {
        int[] mapArea = this.getMapArea();
        int count = this.objectives.size() + 1;
        int usableWidth = Math.max(80, mapArea[2] - 84);
        int gap = count <= 1 ? 0 : usableWidth / (count - 1);
        int startX = mapArea[0] + mapArea[2] / 2 - usableWidth / 2;
        int y = mapArea[1] + mapArea[3] / 2;
        if (this.editMode) {
            this.nodes.add(this.createNode("hq_" + ClientTeamsData.hudSnapshot.attackingTeamId, 0, "HQ1", "Attack HQ", startX, y - 16, null, 0));
            this.nodes.add(this.createNode("hq_" + ClientTeamsData.hudSnapshot.defendingTeamId, 1, "HQ2", "Defend HQ", startX, y + 16, null, 0));
        } else {
            int hqTeamID = this.playerTeamID == 0 ? ClientTeamsData.hudSnapshot.attackingTeamId : this.playerTeamID;
            this.nodes.add(this.createNode("hq_" + hqTeamID, 0, "HQ", "Headquarters", startX, y, null, 0));
        }
        for (int i = 0; i < this.objectives.size(); ++i) {
            TeamObjectiveSnapshot objective = this.objectives.get(i);
            this.nodes.add(this.createNode("objective_" + objective.id, 100 + i, GuiConquestDeploy.getObjectiveLabel(objective.name), GuiConquestDeploy.getObjectiveName(objective.name), startX + (i + 1) * gap, y, objective, objective.id));
        }
    }

    private DeployNode createNode(String key, int id, String label, String name, int defaultX, int defaultY, TeamObjectiveSnapshot objective, int selectedBaseID) {
        DeployLayoutEntry entry = this.getLayoutEntry(key);
        int[] mapArea = this.getMapArea();
        int x = entry == null ? defaultX : mapArea[0] + Math.round(entry.x * (float)mapArea[2]);
        int y = entry == null ? defaultY : mapArea[1] + Math.round(entry.y * (float)mapArea[3]);
        return new DeployNode(key, id, label, name, GuiConquestDeploy.clamp(x, mapArea[0] + 8, mapArea[0] + mapArea[2] - 8), GuiConquestDeploy.clamp(y, mapArea[1] + 8, mapArea[1] + mapArea[3] - 8), objective, selectedBaseID);
    }

    private void updateButtonStates() {
        boolean ready = this.getDeployCooldownSeconds() <= 0;
        for (DeployNode node : this.nodes) {
            if (this.editMode) {
                node.enabled = true;
                node.status = "Move";
                continue;
            }
            if (this.isAssaultMode() && node.objective != null) {
                this.updateAssaultObjectiveNode(node, ready);
                continue;
            }
            if (node.selectedBaseID == 0) {
                node.enabled = ready;
                node.status = ready ? "Ready" : "Stand By";
                continue;
            }
            int objectiveIndex = node.id - 100;
            if (objectiveIndex < 0 || objectiveIndex >= this.objectives.size()) continue;
            node.objective = this.objectives.get(objectiveIndex);
            node.label = GuiConquestDeploy.getObjectiveLabel(((DeployNode)node).objective.name);
            node.name = GuiConquestDeploy.getObjectiveName(((DeployNode)node).objective.name);
            node.enabled = ready && this.canSpawnAt(node.objective);
            node.status = ready ? this.getStatus(node.objective) : "Stand By";
        }
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        int cooldown;
        this.refreshObjectives(false);
        float deployFade = this.getDeployFadeAmount();
        GuiConquestDeploy.func_73734_a((int)0, (int)0, (int)this.field_146294_l, (int)this.field_146295_m, (int)-301660923);
        this.drawDeployBackground(deployFade);
        GuiConquestDeploy.func_73734_a((int)0, (int)0, (int)this.field_146294_l, (int)this.field_146295_m, (int)GuiConquestDeploy.withAlpha(0, (int)(35.0f * deployFade)));
        if (this.editMode) {
            this.drawImageCropHandles(deployFade);
        }
        if ((cooldown = this.getDeployCooldownSeconds()) <= 0) {
            this.drawCenteredScaledString("Deploy", this.field_146294_l / 2, 6, 0.95f, GuiConquestDeploy.withAlpha(0xFFFFFF, (int)(255.0f * deployFade)));
        }
        this.drawCenteredScaledString(ClientTeamsData.map + " - " + ClientTeamsData.gametype, this.field_146294_l / 2, 18, 0.84f, GuiConquestDeploy.withAlpha(0xC8C8C8, (int)(255.0f * deployFade)));
        if (cooldown > 0) {
            this.drawCenteredScaledString("Deploy in " + cooldown, this.field_146294_l / 2, 6, 0.95f, GuiConquestDeploy.withAlpha(16769162, (int)(255.0f * deployFade)));
        }
        this.drawConnectionLine(deployFade);
        for (DeployNode node : this.nodes) {
            this.drawNode(node, mouseX, mouseY, deployFade);
        }
        this.drawClassButton(mouseX, mouseY, deployFade);
        this.drawEditButton(mouseX, mouseY, deployFade);
        this.drawIntroFade();
    }

    private void drawDeployBackground(float fade) {
        int[] mapArea = this.getMapArea();
        int mapX = mapArea[0];
        int mapY = mapArea[1];
        int mapW = mapArea[2];
        int mapH = mapArea[3];
        GuiConquestDeploy.func_73734_a((int)(mapX - 4), (int)(mapY - 4), (int)(mapX + mapW + 4), (int)(mapY + mapH + 4), (int)GuiConquestDeploy.withAlpha(0x101010, (int)(230.0f * fade)));
        GuiConquestDeploy.func_73734_a((int)(mapX - 1), (int)(mapY - 1), (int)(mapX + mapW + 1), (int)(mapY + mapH + 1), (int)GuiConquestDeploy.withAlpha(0xB8B8B8, (int)(210.0f * fade)));
        this.field_146297_k.func_110434_K().func_110577_a(this.getDeployBackground());
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)fade);
        Tessellator tessellator = Tessellator.field_78398_a;
        tessellator.func_78382_b();
        tessellator.func_78374_a((double)mapX, (double)(mapY + mapH), (double)this.field_73735_i, (double)this.imageMinU, (double)this.imageMaxV);
        tessellator.func_78374_a((double)(mapX + mapW), (double)(mapY + mapH), (double)this.field_73735_i, (double)this.imageMaxU, (double)this.imageMaxV);
        tessellator.func_78374_a((double)(mapX + mapW), (double)mapY, (double)this.field_73735_i, (double)this.imageMaxU, (double)this.imageMinV);
        tessellator.func_78374_a((double)mapX, (double)mapY, (double)this.field_73735_i, (double)this.imageMinU, (double)this.imageMinV);
        tessellator.func_78381_a();
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GuiConquestDeploy.func_73734_a((int)mapX, (int)mapY, (int)(mapX + mapW), (int)(mapY + mapH), (int)GuiConquestDeploy.withAlpha(0, (int)(12.0f * fade)));
        GuiConquestDeploy.func_73734_a((int)mapX, (int)mapY, (int)(mapX + mapW), (int)(mapY + 1), (int)GuiConquestDeploy.withAlpha(0xFFFFFF, (int)(210.0f * fade)));
        GuiConquestDeploy.func_73734_a((int)mapX, (int)(mapY + mapH - 1), (int)(mapX + mapW), (int)(mapY + mapH), (int)GuiConquestDeploy.withAlpha(0, (int)(190.0f * fade)));
    }

    private void drawImageCropHandles(float fade) {
        int[] mapArea = this.getMapArea();
        int left = mapArea[0] + Math.round(this.imageMinU * (float)mapArea[2]);
        int top = mapArea[1] + Math.round(this.imageMinV * (float)mapArea[3]);
        int right = mapArea[0] + Math.round(this.imageMaxU * (float)mapArea[2]);
        int bottom = mapArea[1] + Math.round(this.imageMaxV * (float)mapArea[3]);
        GuiConquestDeploy.func_73734_a((int)left, (int)top, (int)right, (int)(top + 1), (int)GuiConquestDeploy.withAlpha(0xF0F0F0, (int)(220.0f * fade)));
        GuiConquestDeploy.func_73734_a((int)left, (int)(bottom - 1), (int)right, (int)bottom, (int)GuiConquestDeploy.withAlpha(0x101010, (int)(220.0f * fade)));
        GuiConquestDeploy.func_73734_a((int)left, (int)top, (int)(left + 1), (int)bottom, (int)GuiConquestDeploy.withAlpha(0xF0F0F0, (int)(220.0f * fade)));
        GuiConquestDeploy.func_73734_a((int)(right - 1), (int)top, (int)right, (int)bottom, (int)GuiConquestDeploy.withAlpha(0x101010, (int)(220.0f * fade)));
        this.drawImageCropHandle(1, left, top, fade);
        this.drawImageCropHandle(2, right, top, fade);
        this.drawImageCropHandle(3, left, bottom, fade);
        this.drawImageCropHandle(4, right, bottom, fade);
    }

    private void drawImageCropHandle(int handle, int x, int y, float fade) {
        int half = 3;
        boolean active = this.draggingImageHandle == handle;
        GuiConquestDeploy.func_73734_a((int)(x - half - 1), (int)(y - half - 1), (int)(x + half + 1), (int)(y + half + 1), (int)GuiConquestDeploy.withAlpha(active ? 0xFFFFFF : 0x111111, (int)(230.0f * fade)));
        GuiConquestDeploy.func_73734_a((int)(x - half), (int)(y - half), (int)(x + half), (int)(y + half), (int)GuiConquestDeploy.withAlpha(active ? 7113670 : 0xE6E6E6, (int)(230.0f * fade)));
    }

    private ResourceLocation getDeployBackground() {
        String image;
        String string = image = ClientTeamsData.hudSnapshot == null ? "russianSnowCity" : ClientTeamsData.hudSnapshot.deployImage;
        if (image == null || image.length() == 0) {
            image = "russianSnowCity";
        }
        if ((image = image.replace('\\', '/')).indexOf(47) >= 0 || image.indexOf(58) >= 0 || image.indexOf("..") >= 0) {
            image = "russianSnowCity";
        }
        return new ResourceLocation("flansmod", "gui/deploy/" + image + ".png");
    }

    private void drawConnectionLine(float fade) {
        DeployNode previous = null;
        GL11.glDisable((int)3553);
        GL11.glEnable((int)3042);
        GL11.glLineWidth((float)5.0f);
        Tessellator tessellator = Tessellator.field_78398_a;
        tessellator.func_78371_b(1);
        tessellator.func_78384_a(0x1C1C1C, (int)(170.0f * fade));
        for (DeployNode node : this.nodes) {
            if (node.objective == null) continue;
            if (previous != null) {
                tessellator.func_78377_a((double)previous.x, (double)previous.y, (double)this.field_73735_i);
                tessellator.func_78377_a((double)node.x, (double)node.y, (double)this.field_73735_i);
            }
            previous = node;
        }
        tessellator.func_78381_a();
        GL11.glLineWidth((float)1.0f);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)3553);
        if (previous == null) {
            return;
        }
    }

    private void drawNode(DeployNode node, int mouseX, int mouseY, float fade) {
        boolean hover;
        boolean bl = hover = node.contains(mouseX, mouseY) && (!this.isAssaultMode() || this.editMode || node.enabled || node.objective == null);
        if (node == this.draggingNode) {
            hover = true;
        }
        int half = 8;
        int outline = GuiConquestDeploy.withAlpha(hover ? 0xEFEFEF : 0x111111, (int)((hover ? 255.0f : 205.0f) * fade));
        int fill = GuiConquestDeploy.withAlpha(this.getNodeFill(node), (int)((float)this.getNodeAlpha(node) * fade));
        int textColour = GuiConquestDeploy.withAlpha(node.enabled ? 0xFFFFFF : 0xB0B0B0, (int)(255.0f * fade));
        GuiConquestDeploy.func_73734_a((int)(node.x - half - 2), (int)(node.y - half - 2), (int)(node.x + half + 2), (int)(node.y + half + 2), (int)outline);
        GuiConquestDeploy.func_73734_a((int)(node.x - half), (int)(node.y - half), (int)(node.x + half), (int)(node.y + half), (int)fill);
        this.drawCenteredScaledString(node.label, node.x, node.y - 4, 0.78f, textColour);
        this.drawCenteredScaledString(node.name, node.x, node.y + half + 4, 0.7f, textColour);
        this.drawCenteredScaledString(node.status, node.x, node.y + half + 13, 0.66f, GuiConquestDeploy.withAlpha(this.getStatusColour(node), (int)(255.0f * fade)));
    }

    private void drawEditButton(int mouseX, int mouseY, float fade) {
        if (!this.canUseEditMode() && !this.editMode) {
            return;
        }
        boolean hover = this.isInEditButton(mouseX, mouseY);
        int fill = this.editMode ? 7113670 : 0x202020;
        GuiConquestDeploy.func_73734_a((int)5, (int)5, (int)41, (int)20, (int)GuiConquestDeploy.withAlpha(hover ? 0xF0F0F0 : 0x101010, (int)(220.0f * fade)));
        GuiConquestDeploy.func_73734_a((int)6, (int)6, (int)40, (int)19, (int)GuiConquestDeploy.withAlpha(fill, (int)(210.0f * fade)));
        this.drawCenteredScaledString(this.editMode ? "Save" : "Edit", 23, 9, 0.62f, GuiConquestDeploy.withAlpha(0xFFFFFF, (int)(255.0f * fade)));
    }

    private void drawClassButton(int mouseX, int mouseY, float fade) {
        if (!this.shouldShowClassButton()) {
            return;
        }
        boolean hover = this.isInClassButton(mouseX, mouseY);
        GuiConquestDeploy.func_73734_a((int)5, (int)5, (int)49, (int)20, (int)GuiConquestDeploy.withAlpha(hover ? 0xF0F0F0 : 0x101010, (int)(220.0f * fade)));
        GuiConquestDeploy.func_73734_a((int)6, (int)6, (int)48, (int)19, (int)GuiConquestDeploy.withAlpha(this.classMenuOpen ? 5996472 : 0x202020, (int)(210.0f * fade)));
        this.drawCenteredScaledString("Class", 27, 9, 0.62f, GuiConquestDeploy.withAlpha(0xFFFFFF, (int)(255.0f * fade)));
        if (this.classMenuOpen) {
            this.drawClassMenu(mouseX, mouseY, fade);
        }
    }

    private void drawClassMenu(int mouseX, int mouseY, float fade) {
        PlayerClass[] classes = ClientTeamsData.classChoices;
        if (classes == null || classes.length == 0) {
            return;
        }
        int x = 6;
        int y = 22;
        for (int i = 0; i < classes.length; ++i) {
            String status;
            int fill;
            int outline;
            boolean hover;
            PlayerClass playerClass = classes[i];
            if (playerClass == null) continue;
            boolean selected = this.isCurrentClass(playerClass);
            boolean unlocked = this.isClassUnlocked(playerClass);
            boolean bl = hover = this.isInClassEntry(mouseX, mouseY, i) && unlocked && !selected;
            int n = selected ? 0x8FFFA8 : (outline = hover ? 0xEFEFEF : 0x101010);
            int n2 = selected ? 3112261 : (fill = unlocked ? 0x242424 : 0x3B3B3B);
            int text = selected ? 14221280 : (unlocked ? 0xFFFFFF : 0xB0B0B0);
            GuiConquestDeploy.func_73734_a((int)(x - 1), (int)(y + i * 15 - 1), (int)(x + 112 + 1), (int)(y + i * 15 + 15), (int)GuiConquestDeploy.withAlpha(outline, (int)(220.0f * fade)));
            GuiConquestDeploy.func_73734_a((int)x, (int)(y + i * 15), (int)(x + 112), (int)(y + i * 15 + 15 - 1), (int)GuiConquestDeploy.withAlpha(fill, (int)(225.0f * fade)));
            this.drawScaledString(playerClass.name, x + 5, y + i * 15 + 4, 0.62f, GuiConquestDeploy.withAlpha(text, (int)(255.0f * fade)));
            String string = status = selected ? "Selected" : this.getClassLockText(playerClass);
            if (status.length() <= 0) continue;
            this.drawScaledString(status, x + 112 - 5 - Math.round((float)this.field_146289_q.func_78256_a(status) * 0.56f), y + i * 15 + 4, 0.56f, GuiConquestDeploy.withAlpha(selected ? 13172688 : 16758952, (int)(255.0f * fade)));
        }
    }

    private void drawCenteredScaledString(String text, int x, int y, float scale, int colour) {
        GL11.glPushMatrix();
        GL11.glTranslatef((float)x, (float)y, (float)0.0f);
        GL11.glScalef((float)scale, (float)scale, (float)scale);
        this.field_146289_q.func_78261_a(text, -this.field_146289_q.func_78256_a(text) / 2, 0, colour);
        GL11.glPopMatrix();
    }

    private void drawScaledString(String text, int x, int y, float scale, int colour) {
        GL11.glPushMatrix();
        GL11.glTranslatef((float)x, (float)y, (float)0.0f);
        GL11.glScalef((float)scale, (float)scale, (float)scale);
        this.field_146289_q.func_78261_a(text, 0, 0, colour);
        GL11.glPopMatrix();
    }

    private void drawIntroFade() {
        long age = System.currentTimeMillis() - this.deployOpenedTime;
        if (age >= 1250L) {
            return;
        }
        int alpha = (int)(220.0f * (1.0f - (float)age / 1250.0f));
        if (alpha <= 0) {
            return;
        }
        GuiConquestDeploy.func_73734_a((int)0, (int)0, (int)this.field_146294_l, (int)this.field_146295_m, (int)(alpha << 24));
        int textAlpha = Math.min(255, alpha + 35);
        this.drawCenteredScaledString(StatCollector.func_74838_a((String)"deathScreen.title"), this.field_146294_l / 2, this.field_146295_m / 2 - 8, 1.45f, textAlpha << 24 | 0xFFFFFF);
    }

    private int getNodeFill(DeployNode node) {
        if (this.isAssaultMode() && node.objective != null) {
            if (this.isAssaultNeutralFrontline(node.objective)) {
                return 0xDCDCDC;
            }
            if (!node.enabled && !this.isAssaultFrontline(node.objective)) {
                return 0xA8A8A8;
            }
        }
        if (!node.enabled) {
            return 0x4A4A4A;
        }
        if (node.objective == null) {
            return 6194372;
        }
        if (((DeployNode)node).objective.contested || ((DeployNode)node).objective.captureProgress < 1.0f) {
            return 12094002;
        }
        return 5217629;
    }

    private int getNodeAlpha(DeployNode node) {
        return node.enabled ? 210 : 165;
    }

    private int getStatusColour(DeployNode node) {
        if ("Retake".equals(node.status)) {
            return 0xFFFFFF;
        }
        if ("Locked".equals(node.status)) {
            return 0x8A8A8A;
        }
        if ("Frontline".equals(node.status)) {
            return 16769162;
        }
        if ("Under Attack".equals(node.status)) {
            return 0xFF9C9C;
        }
        return node.enabled ? 0xA8FFA8 : 0xC8C8C8;
    }

    private float getDeployFadeAmount() {
        long age = System.currentTimeMillis() - this.deployOpenedTime;
        if (age <= 250L) {
            return 0.0f;
        }
        return Math.min(1.0f, (float)(age - 250L) / 900.0f);
    }

    private static int withAlpha(int rgb, int alpha) {
        if (alpha < 0) {
            alpha = 0;
        }
        if (alpha > 255) {
            alpha = 255;
        }
        return alpha << 24 | rgb & 0xFFFFFF;
    }

    protected void func_73864_a(int mouseX, int mouseY, int mouseButton) {
        int objectiveIndex;
        super.func_73864_a(mouseX, mouseY, mouseButton);
        if (mouseButton != 0) {
            return;
        }
        if (this.shouldShowClassButton()) {
            if (this.isInClassButton(mouseX, mouseY)) {
                this.classMenuOpen = !this.classMenuOpen;
                return;
            }
            if (this.classMenuOpen) {
                if (this.handleClassMenuClick(mouseX, mouseY)) {
                    return;
                }
                this.classMenuOpen = false;
                return;
            }
        }
        if ((this.canUseEditMode() || this.editMode) && this.isInEditButton(mouseX, mouseY)) {
            if (this.editMode) {
                this.saveLayout();
            }
            this.editMode = !this.editMode;
            this.draggingNode = null;
            this.draggingImageHandle = 0;
            if (this.editMode) {
                this.syncImageUVsFromSnapshot();
            }
            this.classMenuOpen = false;
            this.rebuildButtons();
            return;
        }
        if (this.editMode) {
            this.draggingImageHandle = this.getImageHandleAt(mouseX, mouseY);
            if (this.draggingImageHandle != 0) {
                return;
            }
            this.draggingNode = this.getNodeAt(mouseX, mouseY);
            if (this.draggingNode != null) {
                this.dragOffsetX = mouseX - this.draggingNode.x;
                this.dragOffsetY = mouseY - this.draggingNode.y;
            }
            return;
        }
        if (this.getDeployCooldownSeconds() > 0) {
            return;
        }
        int selectedBaseID = 0;
        DeployNode clickedNode = this.getNodeAt(mouseX, mouseY);
        if (clickedNode == null || !clickedNode.enabled) {
            return;
        }
        if (clickedNode.selectedBaseID < 0) {
            selectedBaseID = clickedNode.selectedBaseID;
        } else if (this.isAssaultMode() && clickedNode.objective != null) {
            selectedBaseID = -1;
        } else if (clickedNode.selectedBaseID > 0 && (objectiveIndex = clickedNode.id - 100) >= 0 && objectiveIndex < this.objectives.size()) {
            if (!this.canSpawnAt(this.objectives.get(objectiveIndex))) {
                return;
            }
            selectedBaseID = this.objectives.get((int)objectiveIndex).id;
        }
        FlansMod.getPacketHandler().sendToServer(new PacketConquestSpawnSelect(selectedBaseID));
        GuiConquestDeploy.beginRespawnWait();
        this.field_146297_k.func_147108_a(null);
    }

    protected void func_146273_a(int mouseX, int mouseY, int mouseButton, long timeSinceLastClick) {
        super.func_146273_a(mouseX, mouseY, mouseButton, timeSinceLastClick);
        if (!this.editMode || mouseButton != 0) {
            return;
        }
        if (this.draggingImageHandle != 0) {
            this.updateImageHandle(mouseX, mouseY);
            return;
        }
        if (this.draggingNode == null) {
            return;
        }
        int[] mapArea = this.getMapArea();
        this.draggingNode.x = GuiConquestDeploy.clamp(mouseX - this.dragOffsetX, mapArea[0] + 8, mapArea[0] + mapArea[2] - 8);
        this.draggingNode.y = GuiConquestDeploy.clamp(mouseY - this.dragOffsetY, mapArea[1] + 8, mapArea[1] + mapArea[3] - 8);
    }

    protected void func_146286_b(int mouseX, int mouseY, int state) {
        super.func_146286_b(mouseX, mouseY, state);
        if (state == 0) {
            this.draggingNode = null;
            this.draggingImageHandle = 0;
        }
    }

    private DeployNode getNodeAt(int mouseX, int mouseY) {
        for (DeployNode node : this.nodes) {
            if (!node.contains(mouseX, mouseY)) continue;
            return node;
        }
        return null;
    }

    public static void beginRespawnWait() {
        suppressDeployUntil = System.currentTimeMillis() + 5000L;
    }

    public static boolean shouldSuppressDeploy() {
        return suppressDeployUntil > System.currentTimeMillis();
    }

    public static void tickRespawnWait(Minecraft mc) {
        if (mc != null && mc.field_71439_g != null && !mc.field_71439_g.field_70128_L && mc.field_71439_g.func_110143_aJ() > 0.0f) {
            suppressDeployUntil = 0L;
        } else if (suppressDeployUntil <= System.currentTimeMillis()) {
            suppressDeployUntil = 0L;
        }
    }

    private boolean canSpawnAt(TeamObjectiveSnapshot objective) {
        return objective.ownerTeamId == this.playerTeamID && objective.spawnPoint;
    }

    private int getDeployCooldownSeconds() {
        if (this.isAssaultMode() && this.playerTeamID == ClientTeamsData.hudSnapshot.attackingTeamId) {
            return 0;
        }
        int delaySeconds = ClientTeamsData.hudSnapshot == null ? 0 : ClientTeamsData.hudSnapshot.deployDelaySeconds;
        long readyTime = this.deployOpenedTime + (long)delaySeconds * 1000L;
        long remaining = readyTime - System.currentTimeMillis();
        return remaining <= 0L ? 0 : (int)((remaining + 999L) / 1000L);
    }

    private void saveLayout() {
        int[] mapArea = this.getMapArea();
        ArrayList<DeployLayoutEntry> entries = new ArrayList<DeployLayoutEntry>();
        for (DeployNode node : this.nodes) {
            float x = (float)(node.x - mapArea[0]) / (float)Math.max(1, mapArea[2]);
            float y = (float)(node.y - mapArea[1]) / (float)Math.max(1, mapArea[3]);
            entries.add(new DeployLayoutEntry(node.key, x, y));
        }
        FlansMod.getPacketHandler().sendToServer(new PacketDeployLayoutSave(ClientTeamsData.mapShortName, entries, this.imageMinU, this.imageMinV, this.imageMaxU, this.imageMaxV));
    }

    private void syncImageUVsFromSnapshot() {
        if (ClientTeamsData.hudSnapshot == null) {
            return;
        }
        this.imageMinU = ClientTeamsData.hudSnapshot.deployImageMinU;
        this.imageMinV = ClientTeamsData.hudSnapshot.deployImageMinV;
        this.imageMaxU = ClientTeamsData.hudSnapshot.deployImageMaxU;
        this.imageMaxV = ClientTeamsData.hudSnapshot.deployImageMaxV;
        this.normaliseImageUVs();
    }

    private DeployLayoutEntry getLayoutEntry(String key) {
        if (ClientTeamsData.hudSnapshot == null || ClientTeamsData.hudSnapshot.deployLayout == null) {
            return null;
        }
        for (DeployLayoutEntry entry : ClientTeamsData.hudSnapshot.deployLayout) {
            if (entry == null || !entry.key.equals(key)) continue;
            return entry;
        }
        return null;
    }

    private String getLayoutSignature() {
        if (ClientTeamsData.hudSnapshot == null || ClientTeamsData.hudSnapshot.deployLayout == null) {
            return "";
        }
        StringBuilder builder = new StringBuilder(ClientTeamsData.hudSnapshot.deployImage).append('|').append(this.playerTeamID).append('|').append(ClientTeamsData.hudSnapshot.deployImageMinU).append(',').append(ClientTeamsData.hudSnapshot.deployImageMinV).append(',').append(ClientTeamsData.hudSnapshot.deployImageMaxU).append(',').append(ClientTeamsData.hudSnapshot.deployImageMaxV).append('|');
        for (DeployLayoutEntry entry : ClientTeamsData.hudSnapshot.deployLayout) {
            builder.append(entry.key).append('=').append(entry.x).append(',').append(entry.y).append(';');
        }
        builder.append(this.editMode);
        return builder.toString();
    }

    private int[] getMapArea() {
        int mapX = 8;
        int mapY = 30;
        int mapW = this.field_146294_l - mapX * 2;
        int mapH = this.field_146295_m - 36;
        return new int[]{mapX, mapY, mapW, mapH};
    }

    private boolean isInEditButton(int mouseX, int mouseY) {
        return mouseX >= 6 && mouseX <= 40 && mouseY >= 6 && mouseY <= 19;
    }

    private boolean shouldShowClassButton() {
        return !this.editMode && !this.canUseEditMode() && ClientTeamsData.classChoices != null && ClientTeamsData.classChoices.length > 0;
    }

    private boolean isInClassButton(int mouseX, int mouseY) {
        return mouseX >= 6 && mouseX <= 48 && mouseY >= 6 && mouseY <= 19;
    }

    private boolean isInClassEntry(int mouseX, int mouseY, int index) {
        int x = 6;
        int y = 22 + index * 15;
        return mouseX >= x && mouseX <= x + 112 && mouseY >= y && mouseY <= y + 15 - 1;
    }

    private boolean handleClassMenuClick(int mouseX, int mouseY) {
        PlayerClass[] classes = ClientTeamsData.classChoices;
        if (classes == null) {
            return false;
        }
        for (int i = 0; i < classes.length; ++i) {
            PlayerClass playerClass = classes[i];
            if (playerClass == null || !this.isInClassEntry(mouseX, mouseY, i)) continue;
            if (this.isClassUnlocked(playerClass) && !this.isCurrentClass(playerClass)) {
                FlansMod.getPacketHandler().sendToServer(new PacketTeamSelect(playerClass.shortName, true));
            }
            this.classMenuOpen = false;
            return true;
        }
        return false;
    }

    private boolean isClassUnlocked(PlayerClass playerClass) {
        return playerClass != null && ClientTeamsData.playerRank >= playerClass.unlockLevel && ClientTeamsData.playerPrestige >= playerClass.requiredPrestigeLevel;
    }

    private String getClassLockText(PlayerClass playerClass) {
        if (playerClass == null) {
            return "";
        }
        if (ClientTeamsData.playerPrestige < playerClass.requiredPrestigeLevel) {
            return "Prestige " + playerClass.requiredPrestigeLevel;
        }
        if (playerClass.unlockLevel > 0 && ClientTeamsData.playerRank < playerClass.unlockLevel) {
            return "Rank " + playerClass.unlockLevel;
        }
        return "";
    }

    private boolean isCurrentClass(PlayerClass playerClass) {
        PacketTeamInfo.PlayerScoreData scoreData = this.field_146297_k == null || this.field_146297_k.field_71439_g == null ? null : ClientTeamsData.GetPlayerScoreData(this.field_146297_k.field_71439_g.func_70005_c_());
        return playerClass != null && scoreData != null && scoreData.playerClass != null && playerClass.shortName.equals(scoreData.playerClass.shortName);
    }

    private int getImageHandleAt(int mouseX, int mouseY) {
        int[] mapArea = this.getMapArea();
        int left = mapArea[0] + Math.round(this.imageMinU * (float)mapArea[2]);
        int top = mapArea[1] + Math.round(this.imageMinV * (float)mapArea[3]);
        int right = mapArea[0] + Math.round(this.imageMaxU * (float)mapArea[2]);
        int bottom = mapArea[1] + Math.round(this.imageMaxV * (float)mapArea[3]);
        if (this.isNear(mouseX, mouseY, left, top)) {
            return 1;
        }
        if (this.isNear(mouseX, mouseY, right, top)) {
            return 2;
        }
        if (this.isNear(mouseX, mouseY, left, bottom)) {
            return 3;
        }
        if (this.isNear(mouseX, mouseY, right, bottom)) {
            return 4;
        }
        return 0;
    }

    private boolean isNear(int mouseX, int mouseY, int x, int y) {
        int range = 9;
        return mouseX >= x - range && mouseX <= x + range && mouseY >= y - range && mouseY <= y + range;
    }

    private void updateImageHandle(int mouseX, int mouseY) {
        int[] mapArea = this.getMapArea();
        float u = (float)(mouseX - mapArea[0]) / (float)Math.max(1, mapArea[2]);
        float v = (float)(mouseY - mapArea[1]) / (float)Math.max(1, mapArea[3]);
        if (this.draggingImageHandle == 1 || this.draggingImageHandle == 3) {
            this.imageMinU = GuiConquestDeploy.clamp01(Math.min(u, this.imageMaxU - 0.02f));
        }
        if (this.draggingImageHandle == 2 || this.draggingImageHandle == 4) {
            this.imageMaxU = GuiConquestDeploy.clamp01(Math.max(u, this.imageMinU + 0.02f));
        }
        if (this.draggingImageHandle == 1 || this.draggingImageHandle == 2) {
            this.imageMinV = GuiConquestDeploy.clamp01(Math.min(v, this.imageMaxV - 0.02f));
        }
        if (this.draggingImageHandle == 3 || this.draggingImageHandle == 4) {
            this.imageMaxV = GuiConquestDeploy.clamp01(Math.max(v, this.imageMinV + 0.02f));
        }
        this.normaliseImageUVs();
    }

    private void normaliseImageUVs() {
        this.imageMinU = GuiConquestDeploy.clamp01(this.imageMinU);
        this.imageMinV = GuiConquestDeploy.clamp01(this.imageMinV);
        this.imageMaxU = GuiConquestDeploy.clamp01(this.imageMaxU);
        this.imageMaxV = GuiConquestDeploy.clamp01(this.imageMaxV);
        if (this.imageMaxU - this.imageMinU < 0.02f) {
            if (this.imageMinU > 0.98f) {
                this.imageMinU = 0.98f;
            }
            this.imageMaxU = this.imageMinU + 0.02f;
        }
        if (this.imageMaxV - this.imageMinV < 0.02f) {
            if (this.imageMinV > 0.98f) {
                this.imageMinV = 0.98f;
            }
            this.imageMaxV = this.imageMinV + 0.02f;
        }
    }

    private boolean canUseEditMode() {
        return this.field_146297_k != null && this.field_146297_k.field_71439_g != null && (this.field_146297_k.field_71439_g.field_71075_bZ.field_75098_d || this.field_146297_k.func_71356_B());
    }

    private boolean isAssaultMode() {
        return ClientTeamsData.gametypeType == GameType.GametypeType.ASSAULT;
    }

    private boolean canUseAssaultFrontline() {
        return this.getAssaultSpawnObjective() != null;
    }

    private void updateAssaultObjectiveNode(DeployNode node, boolean ready) {
        TeamObjectiveSnapshot spawnObjective = this.getAssaultSpawnObjective();
        boolean canSpawn = spawnObjective != null && node.objective != null && spawnObjective.id == ((DeployNode)node).objective.id;
        node.enabled = ready && canSpawn;
        if (!ready) {
            node.status = "Stand By";
        } else if (canSpawn) {
            node.status = "Ready";
        } else if (this.isAssaultNeutralFrontline(node.objective)) {
            node.status = "Retake";
        } else if (this.isAssaultFrontline(node.objective)) {
            node.status = "Frontline";
        } else {
            node.status = "Locked";
        }
    }

    private TeamObjectiveSnapshot getAssaultSpawnObjective() {
        if (!this.isAssaultMode() || this.objectives.isEmpty()) {
            return null;
        }
        int activeIndex = this.getAssaultActiveIndex();
        if (this.playerTeamID == ClientTeamsData.hudSnapshot.defendingTeamId) {
            for (int i = Math.max(0, activeIndex); i < this.objectives.size(); ++i) {
                if (this.objectives.get((int)i).ownerTeamId != this.playerTeamID) continue;
                return this.objectives.get(i);
            }
            return null;
        }
        if (this.playerTeamID == ClientTeamsData.hudSnapshot.attackingTeamId) {
            for (int i = Math.min(activeIndex - 1, this.objectives.size() - 1); i >= 0; --i) {
                if (this.objectives.get((int)i).ownerTeamId != this.playerTeamID) continue;
                return this.objectives.get(i);
            }
        }
        return null;
    }

    private int getAssaultActiveIndex() {
        for (int i = 0; i < this.objectives.size(); ++i) {
            TeamObjectiveSnapshot objective = this.objectives.get(i);
            if (objective.ownerTeamId == ClientTeamsData.hudSnapshot.attackingTeamId && !(objective.captureProgress < 1.0f)) continue;
            return i;
        }
        return this.objectives.size();
    }

    private boolean isAssaultFrontline(TeamObjectiveSnapshot objective) {
        int activeIndex = this.getAssaultActiveIndex();
        return objective != null && activeIndex >= 0 && activeIndex < this.objectives.size() && this.objectives.get((int)activeIndex).id == objective.id;
    }

    private boolean isAssaultNeutralFrontline(TeamObjectiveSnapshot objective) {
        return this.isAssaultFrontline(objective) && objective.ownerTeamId == 0;
    }

    private String getStatus(TeamObjectiveSnapshot objective) {
        if (objective.ownerTeamId != this.playerTeamID) {
            return "Unavailable";
        }
        if (!objective.spawnPoint) {
            return "No Spawn";
        }
        if (objective.contested || objective.captureProgress < 1.0f) {
            return "Under Attack";
        }
        return "Ready";
    }

    private int getPlayerTeamID() {
        if (this.field_146297_k == null || this.field_146297_k.field_71439_g == null) {
            return 0;
        }
        PacketTeamInfo.PlayerScoreData scoreData = ClientTeamsData.GetPlayerScoreData(this.field_146297_k.field_71439_g.func_70005_c_());
        if (scoreData == null || scoreData.team == null || ClientTeamsData.teamData == null) {
            return 0;
        }
        for (int i = 0; i < ClientTeamsData.teamData.length; ++i) {
            if (ClientTeamsData.teamData[i] != scoreData.team) continue;
            return i + 2;
        }
        return 0;
    }

    private static String getObjectiveLabel(String name) {
        int end;
        if (name == null || name.length() == 0) {
            return "?";
        }
        if (name.charAt(0) == '[' && (end = name.indexOf(93)) > 1) {
            return name.substring(1, end);
        }
        return name.substring(0, 1).toUpperCase();
    }

    private static String getObjectiveName(String name) {
        if (name == null) {
            return "";
        }
        int split = name.indexOf(" - ");
        return split >= 0 && split + 3 < name.length() ? name.substring(split + 3) : name;
    }

    private static String getObjectiveSignature(List<TeamObjectiveSnapshot> objectives) {
        StringBuilder builder = new StringBuilder();
        for (TeamObjectiveSnapshot objective : objectives) {
            builder.append(objective.id).append(':');
        }
        return builder.toString();
    }

    private static int clamp(int value, int min, int max) {
        if (value < min) {
            return min;
        }
        if (value > max) {
            return max;
        }
        return value;
    }

    private static float clamp01(float value) {
        if (value < 0.0f) {
            return 0.0f;
        }
        if (value > 1.0f) {
            return 1.0f;
        }
        return value;
    }

    protected void func_73869_a(char typedChar, int keyCode) {
    }

    public boolean func_73868_f() {
        return false;
    }

    private static class DeployNode {
        private final String key;
        private final int id;
        private int x;
        private int y;
        private String label;
        private String name;
        private String status;
        private boolean enabled;
        private TeamObjectiveSnapshot objective;
        private final int selectedBaseID;

        private DeployNode(String key, int id, String label, String name, int x, int y, TeamObjectiveSnapshot objective, int selectedBaseID) {
            this.key = key;
            this.id = id;
            this.label = label;
            this.name = name;
            this.x = x;
            this.y = y;
            this.objective = objective;
            this.selectedBaseID = selectedBaseID;
            this.status = "";
        }

        private boolean contains(int mouseX, int mouseY) {
            int half = 12;
            return mouseX >= this.x - half && mouseX <= this.x + half && mouseY >= this.y - half && mouseY <= this.y + half;
        }
    }
}

