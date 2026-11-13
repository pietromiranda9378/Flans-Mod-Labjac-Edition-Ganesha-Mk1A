/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 */
package com.flansmod.common;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.model.GunAnimations;
import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.guns.EntityGrenade;
import com.flansmod.common.guns.EntityMG;
import com.flansmod.common.guns.GunFireState;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.QueuedReload;
import com.flansmod.common.guns.raytracing.PlayerSnapshot;
import com.flansmod.common.network.PacketBlockerino;
import com.flansmod.common.network.PacketCancelReloadSound;
import com.flansmod.common.network.PacketGunFire;
import com.flansmod.common.network.PacketGunState;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.network.PacketSelectOffHandGun;
import com.flansmod.common.teams.ItemTeamArmour;
import com.flansmod.common.teams.PlayerClass;
import com.flansmod.common.teams.Team;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class PlayerData {
    public final GunFireState gunFireState = new GunFireState();
    private int scopedGunSlot = -1;
    private ItemGun scopedGunItem;
    public String username;
    public float prevRotationRoll;
    public float rotationRoll;
    public PlayerSnapshot[] snapshots;
    public float sprintProgress = 0.0f;
    public float lastSprintProgress = 0.0f;
    public int offHandGunSlot = 0;
    @SideOnly(value=Side.CLIENT)
    public ItemStack offHandGunStack;
    public EntityMG mountingGun;
    public int isBlockingLeft;
    public int isBlockingRight;
    public int isBlockingTop;
    public int isBlockingBottom;
    public int minigunSpeed;
    public int nintendoSwitch;
    public int drawTime;
    public int s0;
    public int s1;
    public int s2;
    public int s3;
    public int s4;
    public int s5;
    public int s6;
    public int s7;
    public int s8;
    public int s9;
    public float shootTimeRight;
    public float shootTimeLeft;
    public float stabTimeLeft;
    public float stabTimeRight;
    public int shootClickDelay;
    public boolean isShootingRight;
    public boolean isShootingLeft;
    @SideOnly(value=Side.CLIENT)
    public int previousSlot;
    public String lastVehicle = "null";
    public int labigunTimer = 0;
    public int originX = 0;
    public int originY = 69;
    public int originZ = 0;
    public float blubber = 0.0f;
    public int activeTroops = 0;
    public boolean reloadingRight;
    public boolean reloadingLeft;
    public ArrayList<EntityGrenade> remoteExplosives = new ArrayList();
    public int loopedSoundDelay;
    public int shootSoundDelayRight;
    public int shootSoundDelayLeft;
    public boolean shouldPlayCooldownSound;
    public boolean shouldPlayWarmupSound;
    public int meleeProgress;
    public int meleeLength;
    public boolean playerMovedByAutobalancer = false;
    public float pouchMultiplier = 1.0f;
    public int burstRoundsRemainingLeft = 0;
    public int burstRoundsRemainingRight = 0;
    public ItemStack gunToReload;
    public int reloadSlot;
    private QueuedReload queuedReload;
    public boolean isAmmoEmpty;
    public boolean invisArmor = false;
    public Vector3f[] lastMeleePositions;
    public Vector3f[] lastMeleeLeftPositions;
    public Vector3f[] lastMeleeRightPositions;
    public Vector3f[] lastMeleeDownPositions;
    public int meleeProgressLeft;
    public int meleeLengthLeft;
    public int meleeLeftLength;
    public int meleeProgressRight;
    public int meleeLengthRight;
    public int meleeRightLength;
    public int meleeProgressDown;
    public int meleeLengthDown;
    public int meleeDownLength;
    public int score;
    public int kills;
    public int deaths;
    public int level;
    public int prestige;
    public int killStreak = 0;
    public int killStreakTimer = 0;
    public int died = 0;
    public float blood = 100.0f;
    public int timer = 0;
    public int timerSlow = 0;
    public int minorBleed = 0;
    public int Bleed = 0;
    public int hemorrhaging = 0;
    public int totalScore;
    public int zombieScore;
    public boolean out;
    public int vote;
    public Team team;
    public Team newTeam;
    public PlayerClass playerClass;
    public PlayerClass newPlayerClass;
    public boolean builder;
    public int outOfBoundsTime = 0;
    @SideOnly(value=Side.CLIENT)
    public ResourceLocation skin;
    @SideOnly(value=Side.CLIENT)
    public String lastVehicleClient;
    public int shieldTimer = 0;
    public int rechargeTimer = 0;
    public int SoundTimer = 0;
    public int shieldHit = 0;

    public PlayerData(String name) {
        this.username = name;
        this.snapshots = new PlayerSnapshot[20];
    }

    public void tick(EntityPlayer player) {
        if (!player.field_70170_p.field_72995_K) {
            this.gunFireState.sample(player.field_70173_aa, player.func_145782_y(), player.field_71093_bK, player.field_70165_t, player.field_70163_u, player.field_70161_v, player.field_70154_o != null);
            if (this.scopedGunSlot >= 0 && !this.isScopedWith(player, player.func_70694_bm())) {
                this.setScopedGun(player, false);
            }
        }
        if (this.killStreak > 0) {
            ++this.killStreakTimer;
        }
        if (this.killStreakTimer > 80) {
            this.killStreak = 0;
            this.killStreakTimer = 0;
        }
        if (!player.func_70115_ae()) {
            this.blubber = 0.0f;
        }
        if (this.died > 0) {
            int random = 0;
            random = new Random().nextInt(11);
            String sound = "";
            sound = player.getDisplayName().contains("Wally") || player.getDisplayName().contains("Walter") || player.getDisplayName().contains("wally") || player.getDisplayName().contains("walter") ? "walter" : "death" + random;
            if (player != null) {
                FlansMod.getPacketHandler().sendToAllAround(new PacketPlaySound(player.field_70165_t, player.field_70163_u, player.field_70161_v, sound, false, false, 0, 10.0f, ""), player.field_70165_t, player.field_70163_u, player.field_70161_v, 10.0f, player.field_71093_bK);
                FlansMod.getPacketHandler().sendToAllAround(new PacketPlaySound(player.field_70165_t, player.field_70163_u, player.field_70161_v, sound, false, false, 0, 25.0f, ""), player.field_70165_t, player.field_70163_u, player.field_70161_v, 25.0f, player.field_71093_bK);
            }
            this.died = 0;
        }
        if (PlayerHandler.getPlayerData((EntityPlayer)player).killStreakTimer == 10) {
            if (PlayerHandler.getPlayerData((EntityPlayer)player).killStreak == 1) {
                PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, 3.0, player.field_71093_bK, "killSound", false);
            } else if (PlayerHandler.getPlayerData((EntityPlayer)player).killStreak > 1) {
                PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, 5.0, player.field_71093_bK, "killStreak" + this.killStreak, false);
            }
        }
        if (this.shieldHit > 0) {
            --this.shieldHit;
        }
        if (player.field_70170_p.field_72995_K) {
            this.clientTick(player);
        }
        if (this.shootTimeRight > 0.0f) {
            this.shootTimeRight -= 1.0f;
        }
        if (this.shootTimeRight <= 0.0f) {
            this.reloadingRight = false;
        }
        if (this.stabTimeRight > 0.0f) {
            this.stabTimeRight -= 1.0f;
        }
        if (this.stabTimeRight <= 0.0f) {
            this.reloadingRight = false;
        }
        if (this.isBlockingLeft > 0) {
            --this.isBlockingLeft;
        }
        if (this.isBlockingRight > 0) {
            --this.isBlockingRight;
        }
        if (this.isBlockingTop > 0) {
            --this.isBlockingTop;
        }
        if (this.isBlockingBottom > 0) {
            --this.isBlockingBottom;
        }
        if (this.loopedSoundDelay > 0) {
            --this.loopedSoundDelay;
            if (this.loopedSoundDelay == 0 && !this.isShootingRight) {
                this.shouldPlayCooldownSound = true;
            }
        }
        if (this.minigunSpeed > -3) {
            --this.minigunSpeed;
        }
        FlansMod.getPacketHandler().sendToServer(new PacketBlockerino(this.isBlockingLeft, this.isBlockingRight, this.isBlockingTop, this.isBlockingBottom, this.minigunSpeed));
        if (this.shootTimeLeft > 0.0f) {
            this.shootTimeLeft -= 1.0f;
        }
        if (this.shootTimeLeft <= 0.0f) {
            this.reloadingLeft = false;
        }
        if (this.stabTimeLeft > 0.0f) {
            this.stabTimeLeft -= 1.0f;
        }
        if (this.stabTimeLeft <= 0.0f) {
            this.reloadingLeft = false;
        }
        if (this.nintendoSwitch > 0) {
            --this.nintendoSwitch;
        }
        if (this.drawTime > 0) {
            --this.drawTime;
        }
        if (this.s0 > 0) {
            --this.s0;
        }
        if (this.s1 > 0) {
            --this.s1;
        }
        if (this.s2 > 0) {
            --this.s2;
        }
        if (this.s3 > 0) {
            --this.s3;
        }
        if (this.s4 > 0) {
            --this.s4;
        }
        if (this.s5 > 0) {
            --this.s5;
        }
        if (this.s6 > 0) {
            --this.s6;
        }
        if (this.s7 > 0) {
            --this.s7;
        }
        if (this.s8 > 0) {
            --this.s8;
        }
        if (this.s9 > 0) {
            --this.s9;
        }
        if (this.shootClickDelay > 0) {
            --this.shootClickDelay;
        }
        if (this.gunToReload != null && !this.isHoldingGunToReload(player)) {
            this.shootTimeLeft = 0.0f;
            this.shootTimeRight = 0.0f;
            if (player.field_70170_p.field_72995_K) {
                FlansModClient.shootTimeRight = 0.0f;
                FlansModClient.shootTimeLeft = 0.0f;
                GunAnimations gunAnimationRight = FlansModClient.getGunAnimations((EntityLivingBase)player, false);
                gunAnimationRight.reloadAnimationProgress = 0.0f;
                gunAnimationRight.reloading = false;
                gunAnimationRight.timeUntilCharge = 0;
                gunAnimationRight.timeUntilPump = 0;
                GunAnimations gunAnimationLeft = FlansModClient.getGunAnimations((EntityLivingBase)player, true);
                gunAnimationLeft.reloadAnimationProgress = 0.0f;
                gunAnimationLeft.reloading = false;
                gunAnimationLeft.timeUntilCharge = 0;
                gunAnimationLeft.timeUntilPump = 0;
            } else {
                GunType type = ((ItemGun)this.gunToReload.func_77973_b()).type;
                FlansMod.getPacketHandler().sendToAllAround(new PacketCancelReloadSound(player.func_70005_c_()), player.field_70165_t, player.field_70163_u, player.field_70161_v, type.reloadSoundRange, player.field_71093_bK);
            }
            this.queuedReload = null;
            this.gunToReload = null;
        } else if (!player.field_70170_p.field_72995_K && this.queuedReload != null) {
            if (this.queuedReload.getReloadTime() > 1.0f) {
                this.queuedReload.decrementReloadTime();
            } else {
                this.queuedReload.doReload();
                this.queuedReload = null;
            }
        }
        for (int i = 0; i < 5; ++i) {
            ItemStack stack = player.func_71124_b(i);
            if (stack != null) {
                if (player.field_70154_o instanceof EntitySeat || player.func_82165_m(Potion.field_76441_p.field_76415_H) || stack.func_77973_b() instanceof ItemTeamArmour) continue;
                player.func_82142_c(false);
                continue;
            }
            if (player.field_70154_o instanceof EntitySeat || player.func_82165_m(Potion.field_76441_p.field_76415_H)) continue;
            player.func_82142_c(false);
        }
        if (this.timer < 60 && !(player.field_70154_o instanceof EntitySeat)) {
            ++this.timer;
        }
        if (this.timer >= 60) {
            this.timer = 0;
        }
        if (this.timerSlow < 120 && !(player.field_70154_o instanceof EntitySeat)) {
            ++this.timerSlow;
        }
        if (this.timerSlow >= 120) {
            this.timerSlow = 0;
        }
        if (this.blood > 50.0f && this.blood < 100.0f && this.timer == 59) {
            this.blood += 1.0f;
        }
        if (this.blood > 30.0f && this.blood <= 50.0f && this.timerSlow == 119) {
            this.blood += 1.0f;
        }
        if (this.timerSlow == 119 && this.minorBleed > 0) {
            this.blood -= 1.0f;
            this.blood -= 1.0f;
            this.blood -= 1.0f;
            --this.minorBleed;
        }
        if (this.timerSlow == 119 && this.Bleed > 0) {
            this.blood -= 1.0f;
            this.blood -= 1.0f;
            --this.Bleed;
        }
        if (this.timer == 59 && this.hemorrhaging > 0) {
            this.blood -= 1.0f;
            this.blood -= 1.0f;
            --this.Bleed;
        }
        if (this.blood > 100.0f) {
            this.blood = 100.0f;
        }
        if (this.minorBleed < 0) {
            this.minorBleed = 0;
        }
        if (this.Bleed < 0) {
            this.Bleed = 0;
        }
        if (this.hemorrhaging < 0) {
            this.hemorrhaging = 0;
        }
        if (this.minorBleed > 5) {
            this.Bleed = this.minorBleed - 5;
        }
        if (this.Bleed > 25) {
            this.hemorrhaging = (this.Bleed - 25) * 2;
        }
        if (this.blood <= 80.0f) {
            player.func_70690_d(new PotionEffect(Potion.field_76438_s.field_76415_H, 200));
        }
        if (this.blood <= 60.0f) {
            player.func_70690_d(new PotionEffect(Potion.field_76437_t.field_76415_H, 200));
        }
        if (this.blood <= 45.0f) {
            player.func_70690_d(new PotionEffect(Potion.field_76437_t.field_76415_H, 400));
        }
        if (this.blood <= 40.0f) {
            player.func_70690_d(new PotionEffect(Potion.field_76431_k.field_76415_H, 240));
        }
        if (this.blood <= 30.0f) {
            player.func_70690_d(new PotionEffect(Potion.field_76440_q.field_76415_H, 240));
        }
        if (this.blood <= 0.0f) {
            player.func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
            this.minorBleed = 0;
            this.Bleed = 0;
            this.hemorrhaging = 0;
            this.blood = 100.0f;
        }
        if (this.pouchMultiplier != 1.0f && this.isShootingRight && !this.reloadingRight) {
            this.minigunSpeed += 2;
            System.out.println(this.minigunSpeed + "from growth");
        }
        if (this.labigunTimer > 0) {
            --this.labigunTimer;
        }
        PlayerSnapshot nextSnapshot = new PlayerSnapshot(player, this.snapshots[0]);
        if (this.snapshots[0] != null && !nextSnapshot.follows(this.snapshots[0])) {
            Arrays.fill(this.snapshots, null);
        }
        System.arraycopy(this.snapshots, 0, this.snapshots, 1, this.snapshots.length - 2 + 1);
        this.snapshots[0] = nextSnapshot;
        if (!player.field_70170_p.field_72995_K && player instanceof EntityPlayerMP) {
            PacketGunFire.tickBufferedShots((EntityPlayerMP)player);
        }
    }

    public void queueReload(ItemStack gunStack, int reloadSlot, float reloadTime, World world, Entity entity, IInventory inventory, boolean creative, boolean forceReload, boolean combineAmmoOnReload, boolean ammoToUpperInventory) {
        this.gunToReload = gunStack;
        this.reloadSlot = reloadSlot;
        this.queuedReload = new QueuedReload(gunStack, reloadTime, world, entity, inventory, creative, forceReload, combineAmmoOnReload, ammoToUpperInventory);
    }

    public boolean isHoldingGunToReload(EntityPlayer player) {
        ItemStack heldItem = player.func_70694_bm();
        return heldItem != null && this.gunToReload.func_77973_b() == heldItem.func_77973_b() && player.field_71071_by.field_70461_c == this.reloadSlot;
    }

    public void clientTick(EntityPlayer player) {
        int slot;
        if (player.func_71045_bC() == null || !(player.func_71045_bC().func_77973_b() instanceof ItemGun) || ((ItemGun)player.func_71045_bC().func_77973_b()).type.getOneHanded() || player.func_71045_bC() == this.offHandGunStack) {
            this.offHandGunStack = null;
        }
        if (Minecraft.func_71410_x().field_71462_r instanceof GuiContainer) {
            this.previousSlot = -1;
        }
        if (player == Minecraft.func_71410_x().field_71439_g && (slot = Minecraft.func_71410_x().field_71439_g.field_71071_by.field_70461_c) != this.previousSlot) {
            GunAnimations.lastInventorySlot = slot;
        }
    }

    public PlayerClass getPlayerClass() {
        if (this.playerClass != this.newPlayerClass) {
            this.playerClass = this.newPlayerClass;
        }
        return this.playerClass;
    }

    public void resetScore() {
        this.deaths = 0;
        this.kills = 0;
        this.zombieScore = 0;
        this.score = 0;
        this.newTeam = null;
        this.team = null;
        this.newPlayerClass = null;
        this.playerClass = null;
    }

    public void playerKilled() {
        this.scopedGunSlot = -1;
        this.scopedGunItem = null;
        this.gunFireState.clearBuffered(false);
        this.gunFireState.clearBuffered(true);
        this.gunFireState.clearAim(false);
        this.gunFireState.clearAim(true);
        this.mountingGun = null;
        this.isShootingLeft = false;
        this.isShootingRight = false;
        this.snapshots = new PlayerSnapshot[20];
    }

    public void resetGunSession() {
        this.gunFireState.resetSession();
        this.scopedGunSlot = -1;
        this.scopedGunItem = null;
        this.isShootingLeft = false;
        this.isShootingRight = false;
        this.burstRoundsRemainingLeft = 0;
        this.burstRoundsRemainingRight = 0;
        this.shootTimeLeft = 0.0f;
        this.shootTimeRight = 0.0f;
        this.shootClickDelay = 0;
        this.reloadingLeft = false;
        this.reloadingRight = false;
        this.queuedReload = null;
        this.gunToReload = null;
        this.labigunTimer = 0;
        this.minigunSpeed = 0;
    }

    public void setScopedGun(EntityPlayer player, boolean scoped) {
        ItemStack held = player.func_70694_bm();
        if (scoped && held != null && held.func_77973_b() instanceof ItemGun) {
            this.scopedGunSlot = player.field_71071_by.field_70461_c;
            this.scopedGunItem = (ItemGun)held.func_77973_b();
        } else {
            this.scopedGunSlot = -1;
            this.scopedGunItem = null;
        }
    }

    public boolean isScopedWith(EntityPlayer player, ItemStack stack) {
        return this.scopedGunSlot == player.field_71071_by.field_70461_c && this.scopedGunItem != null && stack != null && stack.func_77973_b() == this.scopedGunItem;
    }

    public void selectOffHandWeapon(EntityPlayer player, int slot) {
        if (this.isValidOffHandWeapon(player, slot)) {
            this.offHandGunSlot = slot;
        }
    }

    public boolean isValidOffHandWeapon(EntityPlayer player, int slot) {
        if (slot == 0) {
            return true;
        }
        if (slot - 1 == player.field_71071_by.field_70461_c) {
            return false;
        }
        ItemStack stackInSlot = player.field_71071_by.func_70301_a(slot - 1);
        if (stackInSlot == null) {
            return false;
        }
        if (stackInSlot.func_77973_b() instanceof ItemGun) {
            ItemGun item = (ItemGun)stackInSlot.func_77973_b();
            if (item.type.oneHanded) {
                return true;
            }
        }
        return false;
    }

    public void cycleOffHandItem(EntityPlayer player, int dWheel) {
        if (dWheel < 0) {
            this.offHandGunSlot = (this.offHandGunSlot + 1) % 10;
            while (!this.isValidOffHandWeapon(player, this.offHandGunSlot)) {
                this.offHandGunSlot = (this.offHandGunSlot + 1) % 10;
            }
        } else if (dWheel > 0) {
            this.offHandGunSlot = (this.offHandGunSlot + 9) % 10;
            while (!this.isValidOffHandWeapon(player, this.offHandGunSlot)) {
                this.offHandGunSlot = (this.offHandGunSlot + 9) % 10;
            }
        }
        FlansModClient.currentScope = null;
        FlansMod.getPacketHandler().sendToServer(new PacketGunState(false));
        FlansMod.getPacketHandler().sendToServer(new PacketSelectOffHandGun(this.offHandGunSlot));
    }

    public void doMelee(EntityPlayer player, int meleeTime, GunType type) {
        this.meleeLength = meleeTime;
        this.lastMeleePositions = new Vector3f[type.meleePath.size()];
        for (int k = 0; k < type.meleeDamagePoints.size(); ++k) {
            Vector3f meleeDamagePoint = type.meleeDamagePoints.get(k);
            Vector3f nextPos = type.meleePath.get(0);
            Vector3f nextAngles = type.meleePathAngles.get(0);
            RotatedAxes nextAxes = new RotatedAxes(-nextAngles.y, -nextAngles.z, nextAngles.x);
            Vector3f nextPosInPlayerCoords = new RotatedAxes(player.field_70177_z + 90.0f, player.field_70125_A, 0.0f).findLocalVectorGlobally(nextAxes.findLocalVectorGlobally(meleeDamagePoint));
            Vector3f.add(nextPos, nextPosInPlayerCoords, nextPosInPlayerCoords);
            if (!FlansMod.proxy.isThePlayer(player)) {
                nextPosInPlayerCoords.y += 1.6f;
            }
            this.lastMeleePositions[k] = new Vector3f(player.field_70165_t + (double)nextPosInPlayerCoords.x, player.field_70163_u + (double)nextPosInPlayerCoords.y, player.field_70161_v + (double)nextPosInPlayerCoords.z);
        }
    }

    public void doMeleeLeft(EntityPlayer player, int meleeLeftTime, GunType type) {
        this.meleeLeftLength = meleeLeftTime;
        this.lastMeleeLeftPositions = new Vector3f[type.meleeLeftPath.size()];
        for (int k = 0; k < type.meleeLeftDamagePoints.size(); ++k) {
            Vector3f meleeDamagePoint = type.meleeLeftDamagePoints.get(k);
            Vector3f nextPos = type.meleeLeftPath.get(0);
            Vector3f nextAngles = type.meleeLeftPathAngles.get(0);
            RotatedAxes nextAxes = new RotatedAxes(-nextAngles.y, -nextAngles.z, nextAngles.x);
            Vector3f nextPosInPlayerCoordsLeft = new RotatedAxes(player.field_70177_z + 90.0f, player.field_70125_A, 0.0f).findLocalVectorGlobally(nextAxes.findLocalVectorGlobally(meleeDamagePoint));
            Vector3f.add(nextPos, nextPosInPlayerCoordsLeft, nextPosInPlayerCoordsLeft);
            if (!FlansMod.proxy.isThePlayer(player)) {
                nextPosInPlayerCoordsLeft.y += 1.6f;
            }
            this.lastMeleeLeftPositions[k] = new Vector3f(player.field_70165_t + (double)nextPosInPlayerCoordsLeft.x, player.field_70163_u + (double)nextPosInPlayerCoordsLeft.y, player.field_70161_v + (double)nextPosInPlayerCoordsLeft.z);
        }
    }

    public void doMeleeRight(EntityPlayer player, int meleeRightTime, GunType type) {
        this.meleeRightLength = meleeRightTime;
        this.lastMeleeRightPositions = new Vector3f[type.meleeRightPath.size()];
        for (int k = 0; k < type.meleeRightDamagePoints.size(); ++k) {
            Vector3f meleeDamagePoint = type.meleeRightDamagePoints.get(k);
            Vector3f nextPos = type.meleeRightPath.get(0);
            Vector3f nextAngles = type.meleeRightPathAngles.get(0);
            RotatedAxes nextAxes = new RotatedAxes(-nextAngles.y, -nextAngles.z, nextAngles.x);
            Vector3f nextPosInPlayerCoords = new RotatedAxes(player.field_70177_z + 90.0f, player.field_70125_A, 0.0f).findLocalVectorGlobally(nextAxes.findLocalVectorGlobally(meleeDamagePoint));
            Vector3f.add(nextPos, nextPosInPlayerCoords, nextPosInPlayerCoords);
            if (!FlansMod.proxy.isThePlayer(player)) {
                nextPosInPlayerCoords.y += 1.6f;
            }
            this.lastMeleeRightPositions[k] = new Vector3f(player.field_70165_t + (double)nextPosInPlayerCoords.x, player.field_70163_u + (double)nextPosInPlayerCoords.y, player.field_70161_v + (double)nextPosInPlayerCoords.z);
        }
    }

    public void doMeleeDown(EntityPlayer player, int meleeDownTime, GunType type) {
        this.meleeDownLength = meleeDownTime;
        this.lastMeleeDownPositions = new Vector3f[type.meleeDownPath.size()];
        for (int k = 0; k < type.meleeDownDamagePoints.size(); ++k) {
            Vector3f meleeDamagePointDown = type.meleeDownDamagePoints.get(k);
            Vector3f nextPosDown = type.meleeDownPath.get(0);
            Vector3f nextAnglesDown = type.meleeDownPathAngles.get(0);
            RotatedAxes nextAxesDown = new RotatedAxes(-nextAnglesDown.y, -nextAnglesDown.z, nextAnglesDown.x);
            Vector3f nextPosInPlayerCoordsDown = new RotatedAxes(player.field_70177_z + 90.0f, player.field_70125_A, 0.0f).findLocalVectorGlobally(nextAxesDown.findLocalVectorGlobally(meleeDamagePointDown));
            Vector3f.add(nextPosDown, nextPosInPlayerCoordsDown, nextPosInPlayerCoordsDown);
            if (!FlansMod.proxy.isThePlayer(player)) {
                nextPosInPlayerCoordsDown.y += 1.6f;
            }
            this.lastMeleeDownPositions[k] = new Vector3f(player.field_70165_t + (double)nextPosInPlayerCoordsDown.x, player.field_70163_u + (double)nextPosInPlayerCoordsDown.y, player.field_70161_v + (double)nextPosInPlayerCoordsDown.z);
        }
    }
}

