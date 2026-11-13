/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.inventory.gui;

import com.hfr.inventory.container.ContainerMachineRadar;
import com.hfr.main.MainRegistry;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.client.AuxButtonPacket;
import com.hfr.tileentity.machine.TileEntityMachineRadar;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUIMachineRadar
extends GuiContainer {
    private static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_radar.png");
    private TileEntityMachineRadar diFurnace;

    public GUIMachineRadar(InventoryPlayer invPlayer, TileEntityMachineRadar tedf) {
        super((Container)new ContainerMachineRadar(invPlayer, tedf));
        this.diFurnace = tedf;
        this.field_146999_f = 216;
        this.field_147000_g = 234;
    }

    public void func_73863_a(int mouseX, int mouseY, float f) {
        super.func_73863_a(mouseX, mouseY, f);
        if (!this.diFurnace.nearbyMissiles.isEmpty()) {
            for (TileEntityMachineRadar.RadarEntry m : this.diFurnace.nearbyMissiles) {
                int x = this.field_147003_i + (int)((double)(m.posX - this.diFurnace.field_145851_c) / ((double)MainRegistry.radarRange * 2.0 + 1.0) * 192.0) + 108;
                int z = this.field_147009_r + (int)((double)(m.posZ - this.diFurnace.field_145849_e) / ((double)MainRegistry.radarRange * 2.0 + 1.0) * 192.0) + 117;
                if (mouseX + 4 <= x || mouseX - 4 >= x || mouseY + 4 <= z || mouseY - 4 >= z) continue;
                String[] text = new String[]{"Error."};
                text = m.name.equals("Tier 1 Missile") ? new String[]{m.name + ": ", m.posX + " / " + m.posZ, "Alt.: " + m.posY} : (m.name.equals("Tier 2 Missile") ? new String[]{m.name + ": ", m.posX + " / " + m.posZ, "Alt.: " + m.posY} : (m.name.equals("Tier 3 Missile") ? new String[]{m.name + ": ", m.posX + " / " + m.posZ, "Alt.: " + m.posY} : (m.name.equals("Tier 1 Missile (Ascending)") ? new String[]{m.name + ": ", m.posX + " / " + m.posZ, "Alt.: " + m.posY} : (m.name.equals("Tier 2 Missile (Ascending)") ? new String[]{m.name + ": ", m.posX + " / " + m.posZ, "Alt.: " + m.posY} : (m.name.equals("Tier 3 Missile (Ascending)") ? new String[]{m.name + ": ", m.posX + " / " + m.posZ, "Alt.: " + m.posY} : (m.name.equals("Anti-Ballistic Missile") ? new String[]{m.name + ": ", m.posX + " / " + m.posZ, "Alt.: " + m.posY} : (m.name.equals("Explosive Shell") ? new String[]{m.name + ": ", m.posX + " / " + m.posZ, "Alt.: " + m.posY} : (m.name.equals("Railgun Charge") ? new String[]{m.name + ": ", m.posX + " / " + m.posZ, "Alt.: " + m.posY} : new String[]{"Player " + m.name + ": ", m.posX + " / " + m.posZ, "Alt.: " + m.posY}))))))));
                this.func_146283_a(Arrays.asList(text), x, z);
                return;
            }
        }
    }

    private String getNameFromPlayer(int id) {
        List players = Minecraft.func_71410_x().field_71441_e.field_73010_i;
        for (EntityPlayer player : players) {
            if (player.func_145782_y() != id) continue;
            return player.getDisplayName();
        }
        return "UNKNOWN";
    }

    protected void func_146979_b(int i, int j) {
        String name = I18n.func_135052_a((String)"container.radar", (Object[])new Object[0]);
        this.field_146289_q.func_78276_b(name, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(name) / 2, 6, 0x404040);
    }

    protected void func_73864_a(int x, int y, int i) {
        super.func_73864_a(x, y, i);
        if (this.field_147003_i + 218 <= x && this.field_147003_i + 218 + 18 > x && this.field_147009_r + 108 < y && this.field_147009_r + 108 + 18 >= y) {
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
            PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.diFurnace.field_145851_c, this.diFurnace.field_145848_d, this.diFurnace.field_145849_e, 0, 0));
        }
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        if (this.diFurnace.storage.getEnergyStored() > 0) {
            int i = (int)this.diFurnace.getPowerScaled(200L);
            this.func_73729_b(this.field_147003_i + 8, this.field_147009_r + 221, 0, 234, i, 16);
        }
        this.func_73729_b(this.field_147003_i + 216, this.field_147009_r + 105, 216, 156, 23, 24);
        this.func_73729_b(this.field_147003_i + 218, this.field_147009_r + 108, 216, 180 + this.diFurnace.mode * 18, 18, 18);
        if (!this.diFurnace.nearbyMissiles.isEmpty()) {
            for (TileEntityMachineRadar.RadarEntry m : this.diFurnace.nearbyMissiles) {
                int x = (int)((double)(m.posX - this.diFurnace.field_145851_c) / ((double)MainRegistry.radarRange * 2.0 + 1.0) * 192.0) - 4;
                int z = (int)((double)(m.posZ - this.diFurnace.field_145849_e) / ((double)MainRegistry.radarRange * 2.0 + 1.0) * 192.0) - 4;
                int t = 1;
                t = m.name.equals("Tier 1 Missile") ? 0 : (m.name.equals("Tier 2 Missile") ? 1 : (m.name.equals("Tier 3 Missile") ? 2 : (m.name.equals("Tier 1 Missile (Ascending)") ? 0 : (m.name.equals("Tier 2 Missile (Ascending)") ? 1 : (m.name.equals("Tier 3 Missile (Ascending)") ? 2 : (m.name.equals("Anti-Ballistic Missile") ? 4 : (m.name.equals("Explosive Shell") ? 9 : (m.name.equals("Railgun Charge") ? 9 : 6))))))));
                this.func_73729_b(this.field_147003_i + 108 + x, this.field_147009_r + 117 + z, 216, 8 * t, 8, 8);
            }
        }
    }
}

