/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 */
package com.flansmod.common.network;

import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.guns.EnumFireMode;
import com.flansmod.common.guns.GunFireState;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;

public class PacketGunFire
extends PacketBase {
    public boolean held;
    public boolean left;
    public float yaw;
    public float pitch;
    public boolean aimOnly;
    public int selectedSlot = -1;
    public int shotSequence;
    public long clientShotTimeMs;

    public PacketGunFire() {
    }

    public PacketGunFire(boolean l, boolean h, float y, float p) {
        this.left = l;
        this.held = h;
        this.yaw = y;
        this.pitch = p;
    }

    public PacketGunFire(EntityPlayer player, boolean left, boolean held, boolean aimOnly) {
        this(left, held, player.field_70177_z, player.field_70125_A);
        this.aimOnly = aimOnly;
        this.selectedSlot = player.field_71071_by.field_70461_c;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeBoolean(this.held);
        data.writeBoolean(this.left);
        data.writeFloat(this.yaw);
        data.writeFloat(this.pitch);
        data.writeBoolean(this.aimOnly);
        data.writeInt(this.selectedSlot);
        data.writeInt(this.shotSequence);
        data.writeLong(this.clientShotTimeMs);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.held = data.readBoolean();
        this.left = data.readBoolean();
        this.yaw = data.readFloat();
        this.pitch = data.readFloat();
        if (data.readableBytes() > 0 && data.readableBytes() < 5) {
            throw new IllegalArgumentException("Truncated gun fire context");
        }
        if (data.readableBytes() >= 5) {
            this.aimOnly = data.readBoolean();
            this.selectedSlot = data.readInt();
        }
        if (data.readableBytes() != 0 && data.readableBytes() != 12) {
            throw new IllegalArgumentException("Truncated gun shot metadata");
        }
        if (data.readableBytes() == 12) {
            this.shotSequence = data.readInt();
            this.clientShotTimeMs = data.readLong();
        }
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        PlayerData playerData = PlayerHandler.getPlayerData((EntityPlayer)playerEntity);
        if (playerData == null) {
            return;
        }
        if (!this.held) {
            if (this.left) {
                playerData.isShootingLeft = false;
            } else {
                playerData.isShootingRight = false;
            }
            playerData.gunFireState.clearAim(this.left);
            playerData.gunFireState.clearBuffered(this.left);
            return;
        }
        if (!playerEntity.func_70089_S() || !GunFireState.validAim(this.yaw, this.pitch) || this.selectedSlot != -1 && this.selectedSlot != playerEntity.field_71071_by.field_70461_c) {
            return;
        }
        ItemStack currentItem = playerEntity.field_71071_by.func_70448_g();
        if (currentItem != null && currentItem.func_77973_b() != null && currentItem.func_77973_b() instanceof ItemGun) {
            float cooldown;
            ItemStack firingItem = currentItem;
            if (this.left) {
                if (playerData.offHandGunSlot < 1 || playerData.offHandGunSlot > 9) {
                    return;
                }
                firingItem = playerEntity.field_71071_by.func_70301_a(playerData.offHandGunSlot - 1);
                if (firingItem == null || !(firingItem.func_77973_b() instanceof ItemGun)) {
                    return;
                }
            }
            playerData.gunFireState.setAim(this.left, this.yaw, this.pitch, playerEntity.field_70173_aa, firingItem);
            if (this.aimOnly) {
                return;
            }
            long receipt = System.nanoTime();
            if (Boolean.getBoolean("flans.hitreg.debug")) {
                FlansMod.log("[HitReg] shot=" + this.shotSequence + " event=packet_received ping=" + playerEntity.field_71138_i + " clientTimeMs=" + this.clientShotTimeMs);
            }
            float f = cooldown = this.left ? playerData.shootTimeLeft : playerData.shootTimeRight;
            if (cooldown > 0.0f && cooldown <= 2.0f && PacketGunFire.canBuffer(playerEntity, playerData, currentItem, firingItem) && playerData.gunFireState.bufferTrigger(this.left, cooldown, new GunFireState.BufferedTrigger(currentItem, firingItem, playerEntity.field_71071_by.field_70461_c, playerEntity.func_145782_y(), playerEntity.field_71093_bK, this.shotSequence, this.yaw, this.pitch, receipt))) {
                if (Boolean.getBoolean("flans.hitreg.debug")) {
                    FlansMod.log("[HitReg] shot=" + this.shotSequence + " event=buffered_cooldown");
                }
                return;
            }
            playerData.gunFireState.clearBuffered(this.left);
            this.dispatch(playerEntity, currentItem, receipt);
        }
    }

    private static boolean canBuffer(EntityPlayerMP player, PlayerData data, ItemStack primary, ItemStack weapon) {
        if (primary == null || !(primary.func_77973_b() instanceof ItemGun) || weapon == null || !(weapon.func_77973_b() instanceof ItemGun)) {
            return false;
        }
        GunType type = ((ItemGun)weapon.func_77973_b()).type;
        GunType mainType = ((ItemGun)primary.func_77973_b()).type;
        return player.func_70089_S() && player.field_70154_o == null && data.shootClickDelay == 0 && !data.reloadingLeft && !data.reloadingRight && !mainType.shootMelee && !mainType.sidearm && !mainType.labigunDelay && !type.shootMelee && !type.sidearm && !type.deployable && !type.labigunDelay && !type.getSecondaryFire(weapon) && type.getFireMode(weapon) == EnumFireMode.SEMIAUTO;
    }

    public static void tickBufferedShots(EntityPlayerMP player) {
        PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)player);
        for (int hand = 0; hand < 2; ++hand) {
            ItemStack weapon;
            boolean left;
            boolean bl = left = hand == 1;
            if (!data.gunFireState.hasBuffered(left)) continue;
            ItemStack primary = player.field_71071_by.func_70448_g();
            Object object = left ? (data.offHandGunSlot > 0 && data.offHandGunSlot <= 9 ? player.field_71071_by.func_70301_a(data.offHandGunSlot - 1) : null) : (weapon = primary);
            if (!PacketGunFire.canBuffer(player, data, primary, weapon)) {
                data.gunFireState.clearBuffered(left);
                continue;
            }
            GunFireState.BufferedTrigger trigger = data.gunFireState.takeBuffered(left, primary, weapon, player.field_71071_by.field_70461_c, player.func_145782_y(), player.field_71093_bK, left ? data.shootTimeLeft : data.shootTimeRight, System.nanoTime());
            if (trigger == null) continue;
            data.gunFireState.setAim(left, trigger.yaw, trigger.pitch, player.field_70173_aa, weapon);
            PacketGunFire shot = new PacketGunFire(left, true, trigger.yaw, trigger.pitch);
            shot.shotSequence = trigger.sequence;
            shot.dispatch(player, primary, trigger.receiptNanos);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void dispatch(EntityPlayerMP playerEntity, ItemStack currentItem, long receipt) {
        PlayerData playerData = PlayerHandler.getPlayerData((EntityPlayer)playerEntity);
        float bkYaw = playerEntity.field_70177_z;
        float bkPitch = playerEntity.field_70125_A;
        playerEntity.field_70177_z = this.yaw;
        playerEntity.field_70125_A = this.pitch;
        try {
            int catchUpTicks = this.shotSequence > 0 && playerEntity.field_70154_o == null ? GunFireState.catchUpTicks(playerEntity.field_71138_i) : 0;
            playerData.gunFireState.beginShot(this.shotSequence, catchUpTicks, receipt);
            if (Boolean.getBoolean("flans.hitreg.debug") && this.shotSequence > 0) {
                FlansMod.log("[HitReg] shot=" + this.shotSequence + " event=shot_dispatch ping=" + playerEntity.field_71138_i + " catchUpTicks=" + catchUpTicks + " queuedMs=" + (System.nanoTime() - receipt) / 1000000L);
            }
            ((ItemGun)currentItem.func_77973_b()).onMouseHeld(currentItem, playerEntity.field_70170_p, playerEntity, this.left, this.held);
        }
        finally {
            playerData.gunFireState.endShot();
            playerEntity.field_70177_z = bkYaw;
            playerEntity.field_70125_A = bkPitch;
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        FlansMod.log("Received gun button packet on client. Skipping.");
        ItemStack currentItem = clientPlayer.field_71071_by.func_70448_g();
    }
}

