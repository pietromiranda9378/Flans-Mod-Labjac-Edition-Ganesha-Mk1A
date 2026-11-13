/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.FMLClientHandler
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.renderer.entity.RenderItem
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.gui.teams;

import com.flansmod.client.gui.teams.GuiTooltipScreen;
import com.flansmod.client.teams.ClientTeamsData;
import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketTeamSelect;
import com.flansmod.common.teams.PlayerClass;
import com.flansmod.common.teams.Team;
import cpw.mods.fml.client.FMLClientHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GuiTeamSelect
extends GuiTooltipScreen {
    private static final ResourceLocation texture = new ResourceLocation("flansmod", "gui/teams.png");
    private static RenderItem itemRenderer = new RenderItem();
    private boolean classMenu;
    public static Team[] teamChoices;
    private PlayerClass[] classChoices;
    private int guiHeight;

    public GuiTeamSelect() {
        teamChoices = ClientTeamsData.teamChoices;
        if (teamChoices == null) {
            FMLClientHandler.instance().getClient().func_147108_a(null);
            return;
        }
        this.classMenu = false;
        this.guiHeight = 29 + 24 * teamChoices.length;
    }

    public GuiTeamSelect(Team[] teams) {
        this.classMenu = false;
        teamChoices = teams;
        ClientTeamsData.UpdateTeamChoices(teams);
        this.guiHeight = 29 + 24 * teams.length;
    }

    public GuiTeamSelect(PlayerClass[] classes) {
        this.classMenu = true;
        this.classChoices = classes;
        this.guiHeight = 29 + 24 * classes.length;
    }

    public GuiTeamSelect(PlayerClass[] classes, int lvl, int prestige) {
        ClientTeamsData.UpdateClassChoices(classes, lvl, prestige);
        this.classMenu = true;
        this.classChoices = classes;
        this.guiHeight = 29 + 24 * classes.length;
    }

    public void func_73866_w_() {
        super.func_73866_w_();
        if (this.classMenu) {
            for (int i = 0; i < this.classChoices.length; ++i) {
                if (this.classChoices[i] == null) continue;
                GuiButton toAdd = new GuiButton(i, this.field_146294_l / 2 - 128 + 9, this.field_146295_m / 2 - this.guiHeight / 2 + 24 + 24 * i, 73, 20, this.classChoices[i].name);
                if (ClientTeamsData.playerRank < this.classChoices[i].unlockLevel || ClientTeamsData.playerPrestige < this.classChoices[i].requiredPrestigeLevel) {
                    toAdd.field_146124_l = false;
                }
                this.field_146292_n.add(toAdd);
            }
        } else {
            if (teamChoices == null) {
                FMLClientHandler.instance().getClient().func_147108_a(null);
                return;
            }
            for (int i = 0; i < teamChoices.length; ++i) {
                if (teamChoices[i] != null) {
                    this.field_146292_n.add(new GuiButton(i, this.field_146294_l / 2 - 128 + 10, this.field_146295_m / 2 - this.guiHeight / 2 + 24 + 24 * i, 236, 20, "\u00a7" + GuiTeamSelect.teamChoices[i].textColour + GuiTeamSelect.teamChoices[i].name));
                    continue;
                }
                this.field_146292_n.add(new GuiButton(i, this.field_146294_l / 2 - 128 + 10, this.field_146295_m / 2 - this.guiHeight / 2 + 24 + 24 * i, 236, 20, "No Team / Builder"));
            }
        }
    }

    @Override
    public void func_73863_a(int i, int j, float f) {
        int n;
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(texture);
        this.func_73729_b(this.field_146294_l / 2 - 128, this.field_146295_m / 2 - this.guiHeight / 2, 0, 0, 256, 22);
        this.func_73729_b(this.field_146294_l / 2 - 128, this.field_146295_m / 2 + this.guiHeight / 2 - 6, 0, 73, 256, 7);
        if (this.classMenu) {
            GuiTeamSelect.func_146110_a((int)(this.field_146294_l / 2 + 113), (int)(this.field_146295_m / 2 - this.guiHeight / 2 + 5), (float)246.0f, (float)80.0f, (int)10, (int)10, (float)256.0f, (float)256.0f);
            for (n = 0; n < this.classChoices.length; ++n) {
                this.func_73729_b(this.field_146294_l / 2 - 128, this.field_146295_m / 2 - this.guiHeight / 2 + 22 + 24 * n, 0, 23, 256, 24);
            }
        } else {
            for (n = 0; n < teamChoices.length; ++n) {
                this.func_73729_b(this.field_146294_l / 2 - 128, this.field_146295_m / 2 - this.guiHeight / 2 + 22 + 24 * n, 0, 48, 256, 24);
            }
        }
        this.field_146289_q.func_78261_a(this.classMenu ? "Choose a Class" : "Choose a Team", this.field_146294_l / 2 - 120, this.field_146295_m / 2 - this.guiHeight / 2 + 8, 0xFFFFFF);
        super.func_73863_a(i, j, f);
        if (this.classMenu) {
            for (n = 0; n < this.classChoices.length; ++n) {
                for (int m = 0; m < this.classChoices[n].startingItems.size() && m < 9; ++m) {
                    this.drawSlotInventory(this.classChoices[n].startingItems.get(m), this.field_146294_l / 2 - 128 + 85 + 18 * m, this.field_146295_m / 2 - this.guiHeight / 2 + 26 + 24 * n);
                }
            }
        }
    }

    @Override
    protected String GetButtonTooltip(int buttonId) {
        if (this.classMenu) {
            if (ClientTeamsData.playerPrestige < this.classChoices[buttonId].requiredPrestigeLevel) {
                return "Requires Prestige " + this.classChoices[buttonId].requiredPrestigeLevel;
            }
            if (this.classChoices[buttonId].unlockLevel > 0 && ClientTeamsData.playerRank < this.classChoices[buttonId].unlockLevel) {
                return "Unlocks at " + this.classChoices[buttonId].unlockLevel;
            }
        }
        return null;
    }

    protected void func_146284_a(GuiButton button) {
        if (this.classMenu) {
            FlansMod.getPacketHandler().sendToServer(new PacketTeamSelect(this.classChoices[button.field_146127_k].shortName, true));
            Minecraft.func_71410_x().func_147108_a(null);
        } else {
            FlansMod.getPacketHandler().sendToServer(new PacketTeamSelect(teamChoices[button.field_146127_k] == null ? "null" : GuiTeamSelect.teamChoices[button.field_146127_k].shortName, false));
            if (teamChoices[button.field_146127_k] == null || GuiTeamSelect.teamChoices[button.field_146127_k].shortName == Team.spectators.shortName) {
                Minecraft.func_71410_x().func_147108_a(null);
            }
        }
    }

    private void drawSlotInventory(ItemStack itemstack, int i, int j) {
        itemRenderer.func_77015_a(this.field_146289_q, this.field_146297_k.field_71446_o, itemstack, i, j);
        itemRenderer.func_77021_b(this.field_146289_q, this.field_146297_k.field_71446_o, itemstack, i, j);
    }

    public boolean func_73868_f() {
        return false;
    }

    protected void func_73869_a(char c, int i) {
        if (i == 1 || i == this.field_146297_k.field_71474_y.field_151445_Q.func_151463_i()) {
            this.field_146297_k.field_71439_g.func_71053_j();
            if (this.classMenu) {
                if (this.classChoices != null && this.classChoices.length > 0) {
                    FlansMod.getPacketHandler().sendToServer(new PacketTeamSelect(this.classChoices[0].shortName, true));
                }
            } else {
                FlansMod.getPacketHandler().sendToServer(new PacketTeamSelect(Team.spectators.shortName, false));
            }
        }
    }

    protected void func_73864_a(int i, int j, int k) {
        super.func_73864_a(i, j, k);
        int x = i - this.field_146294_l / 2;
        int y = j - this.field_146295_m / 2 - this.guiHeight / 2;
        if (x > 113 && x < 123 && y > 5 - this.guiHeight && y < 15 - this.guiHeight) {
            FMLClientHandler.instance().getClient().func_147108_a((GuiScreen)new GuiTeamSelect());
        }
    }

    public void func_146281_b() {
    }
}

