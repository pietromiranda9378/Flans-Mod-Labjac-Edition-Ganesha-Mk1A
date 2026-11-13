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

import com.flansmod.client.FlansModClient;
import com.flansmod.client.model.GunAnimations;
import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.ItemShootable;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.network.PacketPlaySound;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;

public class PacketReload
extends PacketBase {
    public boolean left;
    public Integer amount = 0;
    public Integer reloadTime = 0;
    public Boolean singlesReload = false;
    public boolean loopReload;
    public int loopAmmoCount = 1;
    public boolean combineAmmo;
    public boolean ammoToUpperInventory;

    public PacketReload() {
    }

    public PacketReload(boolean l, boolean combineAmmo, boolean ammoToUpperInventory) {
        this.left = l;
        this.combineAmmo = combineAmmo;
        this.ammoToUpperInventory = ammoToUpperInventory;
    }

    public PacketReload(boolean l, int count, int reload, boolean single, boolean loopReload, int loopAmmoCount, boolean combineAmmo, boolean ammoToUpperInventory) {
        this.left = l;
        this.amount = count;
        this.reloadTime = reload;
        this.singlesReload = single;
        this.loopReload = loopReload;
        this.loopAmmoCount = loopAmmoCount;
        this.combineAmmo = combineAmmo;
        this.ammoToUpperInventory = ammoToUpperInventory;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeBoolean(this.left);
        data.writeInt(this.amount.intValue());
        data.writeInt(this.reloadTime.intValue());
        data.writeBoolean(this.singlesReload.booleanValue());
        data.writeBoolean(this.loopReload);
        data.writeInt(this.loopAmmoCount);
        data.writeBoolean(this.combineAmmo);
        data.writeBoolean(this.ammoToUpperInventory);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.left = data.readBoolean();
        this.amount = data.readInt();
        this.reloadTime = data.readInt();
        this.singlesReload = data.readBoolean();
        this.loopReload = data.readBoolean();
        this.loopAmmoCount = data.readInt();
        this.combineAmmo = data.readBoolean();
        this.ammoToUpperInventory = data.readBoolean();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)playerEntity);
        ItemStack gunStack = playerEntity.func_71045_bC();
        if (this.left && data.offHandGunSlot != 0) {
            gunStack = playerEntity.field_71071_by.func_70301_a(data.offHandGunSlot - 1);
        }
        if (data != null && gunStack != null && gunStack.func_77973_b() instanceof ItemGun) {
            int reloadCount;
            int maxAmmo;
            boolean singlesReload;
            GunType type = ((ItemGun)gunStack.func_77973_b()).type;
            boolean empty = true;
            for (int i = 0; i < type.getNumAmmoItemsInGun(gunStack); ++i) {
                ItemStack bulletStack = ((ItemGun)gunStack.func_77973_b()).getBulletItemStack(gunStack, i);
                if (bulletStack == null || bulletStack.func_77973_b() == null || bulletStack.func_77960_j() >= bulletStack.func_77958_k()) continue;
                empty = false;
                break;
            }
            boolean bl = singlesReload = (maxAmmo = type.getNumAmmoItemsInGun(gunStack)) > 1;
            if (singlesReload) {
                reloadCount = 0;
                for (int i = 0; i < type.getNumAmmoItemsInGun(gunStack); ++i) {
                    ItemStack oldBulletStack = ((ItemGun)gunStack.func_77973_b()).getBulletItemStack(gunStack, i);
                    if (oldBulletStack != null && oldBulletStack.func_77958_k() - oldBulletStack.func_77960_j() == 0) {
                        ++reloadCount;
                        continue;
                    }
                    if (oldBulletStack != null) continue;
                    ++reloadCount;
                }
            } else {
                reloadCount = 1;
            }
            boolean loopReload = false;
            int loopAmmoCount = 1;
            int magCapacityForLoop = 1;
            if (!singlesReload && type.shouldUseStagedReload(gunStack, empty)) {
                int magCapacity;
                loopReload = true;
                ItemStack loaded = ((ItemGun)gunStack.func_77973_b()).getBulletItemStack(gunStack, 0);
                if (loaded != null) {
                    int roundsInGun = loaded.func_77958_k() - loaded.func_77960_j();
                    magCapacity = loaded.func_77958_k();
                    magCapacityForLoop = Math.max(1, magCapacity);
                    int missing = magCapacity - roundsInGun;
                    loopAmmoCount = Math.max(1, missing);
                } else {
                    ShootableType defaultAmmo = type.getDefaultAmmoForMode(gunStack);
                    if (defaultAmmo != null && defaultAmmo.item != null) {
                        magCapacityForLoop = magCapacity = Math.max(1, defaultAmmo.item.func_77612_l());
                        loopAmmoCount = magCapacity;
                    } else {
                        loopAmmoCount = 1;
                        magCapacityForLoop = 1;
                    }
                }
            }
            float reloadTime = loopReload && type.hasForceStagedReloadAttachment(gunStack) && !type.getSecondaryFire(gunStack) ? type.getStagedReloadTime(gunStack) / (float)magCapacityForLoop * (float)loopAmmoCount : (empty || type.getSecondaryFire(gunStack) ? (singlesReload ? type.getEmptyReloadTime(gunStack) / (float)maxAmmo * (float)reloadCount : type.getEmptyReloadTime(gunStack)) : (loopReload ? type.getStagedReloadTime(gunStack) / (float)magCapacityForLoop * (float)loopAmmoCount : type.getTacticalReloadTime(gunStack) / (float)maxAmmo * (float)reloadCount));
            if (((ItemGun)gunStack.func_77973_b()).reload(gunStack, type, playerEntity.field_70170_p, (EntityPlayer)playerEntity, true, this.left, this.combineAmmo, this.ammoToUpperInventory, reloadTime, true)) {
                data.shootTimeRight += reloadTime;
                data.shootTimeLeft += reloadTime;
                if (this.left) {
                    data.reloadingLeft = true;
                } else {
                    data.reloadingRight = true;
                }
                FlansMod.getPacketHandler().sendTo(new PacketReload(this.left, reloadCount, (int)reloadTime, singlesReload, loopReload, loopAmmoCount, this.combineAmmo, this.ammoToUpperInventory), playerEntity);
                String soundToPlay = null;
                AttachmentType grip = type.getGrip(gunStack);
                if (type.getSecondaryFire(gunStack) && grip != null && grip.secondaryReloadSound != null) {
                    soundToPlay = grip.secondaryReloadSound;
                } else if (!loopReload && empty && type.reloadSoundOnEmpty != null) {
                    soundToPlay = type.reloadSoundOnEmpty;
                } else if (type.reloadSound != null) {
                    soundToPlay = type.reloadSound;
                }
                if (soundToPlay != null) {
                    PacketPlaySound.sendSoundPacket(playerEntity.field_70165_t, playerEntity.field_70163_u, playerEntity.field_70161_v, type.reloadSoundRange, playerEntity.field_71093_bK, soundToPlay, false, false, 0, playerEntity.func_70005_c_());
                }
            }
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        ItemStack stack = clientPlayer.func_71045_bC();
        PlayerData data = PlayerHandler.getPlayerData(clientPlayer, Side.CLIENT);
        if (this.left) {
            stack = clientPlayer.field_71071_by.func_70301_a(data.offHandGunSlot - 1);
        }
        if (stack != null && stack.func_77973_b() instanceof ItemGun) {
            GunType type = ((ItemGun)stack.func_77973_b()).type;
            if (this.left) {
                FlansModClient.shootTimeLeft += (float)this.reloadTime.intValue();
            } else {
                FlansModClient.shootTimeRight += (float)this.reloadTime.intValue();
            }
            if (this.left) {
                data.burstRoundsRemainingLeft = 0;
            } else {
                data.burstRoundsRemainingRight = 0;
            }
            GunAnimations animations = null;
            if (this.left) {
                if (FlansModClient.gunAnimationsLeft.containsKey(clientPlayer)) {
                    animations = (GunAnimations)FlansModClient.gunAnimationsLeft.get(clientPlayer);
                } else {
                    animations = new GunAnimations();
                    FlansModClient.gunAnimationsLeft.put(clientPlayer, animations);
                }
            } else if (FlansModClient.gunAnimationsRight.containsKey(clientPlayer)) {
                animations = (GunAnimations)FlansModClient.gunAnimationsRight.get(clientPlayer);
            } else {
                animations = new GunAnimations();
                FlansModClient.gunAnimationsRight.put(clientPlayer, animations);
            }
            int pumpDelay = type.model == null ? 0 : type.model.pumpDelayAfterReload;
            int pumpTime = type.model == null ? 1 : type.model.pumpTime;
            int chargeDelay = type.model == null ? 0 : type.model.chargeDelayAfterReload;
            int chargeTime = type.model == null ? 1 : type.model.chargeTime;
            boolean empty = true;
            for (int i = 0; i < type.getNumAmmoItemsInGun(stack); ++i) {
                ItemStack bulletStack = ((ItemGun)stack.func_77973_b()).getBulletItemStack(stack, i);
                if (bulletStack == null || bulletStack.func_77973_b() == null || bulletStack.func_77960_j() >= bulletStack.func_77958_k()) continue;
                empty = false;
                break;
            }
            if (type.model.hasEmptyReload && !animations.isGunEmpty && !animations.isGunEmptyAlt && !empty) {
                chargeDelay = 0;
            }
            if (this.singlesReload.booleanValue() && this.reloadTime != (int)type.getReloadTime(stack)) {
                pumpDelay = 0;
            }
            PlayerData playerData = PlayerHandler.getPlayerData(clientPlayer, Side.CLIENT);
            playerData.gunToReload = stack;
            playerData.reloadSlot = clientPlayer.field_71071_by.field_70461_c;
            animations.doReload(this.reloadTime, pumpDelay, pumpTime, chargeDelay, chargeTime, this.amount, this.singlesReload, !empty, this.loopReload, this.loopAmmoCount);
            String preferredAmmoShortname = ((ItemGun)stack.func_77973_b()).getPreferredAmmoStack(stack);
            int bestSlot = -1;
            int bulletsInBestSlot = 0;
            boolean bestSlotIsPreferred = false;
            for (int j = 0; j < clientPlayer.field_71071_by.func_70302_i_(); ++j) {
                ItemStack item = clientPlayer.field_71071_by.func_70301_a(j);
                if (item == null || !(item.func_77973_b() instanceof ItemShootable) || !type.isAmmo(((ItemShootable)item.func_77973_b()).type, stack)) continue;
                int bulletsInThisSlot = item.func_77958_k() - item.func_77960_j();
                boolean isPreferred = ((ItemShootable)item.func_77973_b()).type.shortName.equals(preferredAmmoShortname);
                if (isPreferred) {
                    if (bestSlotIsPreferred && bulletsInThisSlot <= bulletsInBestSlot) continue;
                    bestSlot = j;
                    bulletsInBestSlot = bulletsInThisSlot;
                    bestSlotIsPreferred = true;
                    continue;
                }
                if (bestSlotIsPreferred || bulletsInThisSlot <= bulletsInBestSlot) continue;
                bestSlot = j;
                bestSlotIsPreferred = false;
            }
        }
    }
}

