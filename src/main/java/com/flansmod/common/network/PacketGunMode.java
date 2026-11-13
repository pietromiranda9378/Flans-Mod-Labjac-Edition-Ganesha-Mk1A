/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.EntityLivingBase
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
import com.flansmod.common.guns.EnumFireMode;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.network.PacketPlaySound;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;

public class PacketGunMode
extends PacketBase {
    private int handle;
    public EnumFireMode mode = EnumFireMode.SEMIAUTO;
    public boolean secondaryMode = false;
    public boolean hadSecondaryLoaded = false;

    public PacketGunMode() {
    }

    public PacketGunMode(int aHandle) {
        this.handle = aHandle;
    }

    private PacketGunMode(EnumFireMode md) {
        this.mode = md;
    }

    public PacketGunMode(boolean secondaryMode, boolean hadSecondaryLoaded) {
        this.handle = 2;
        this.secondaryMode = secondaryMode;
        this.hadSecondaryLoaded = hadSecondaryLoaded;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeByte(this.mode.ordinal());
        data.writeByte(this.handle);
        data.writeBoolean(this.secondaryMode);
        data.writeBoolean(this.hadSecondaryLoaded);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        byte i = data.readByte();
        if (i < EnumFireMode.values().length) {
            this.mode = EnumFireMode.values()[i];
        }
        this.handle = data.readByte();
        this.secondaryMode = data.readBoolean();
        this.hadSecondaryLoaded = data.readBoolean();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        ItemStack itemStack = playerEntity.field_71071_by.func_70448_g();
        if (this.handle == 1) {
            if (itemStack != null && itemStack.func_77973_b() instanceof ItemGun) {
                EnumFireMode currentMode;
                ItemGun gun = (ItemGun)itemStack.func_77973_b();
                EnumFireMode nextMode = currentMode = gun.type.getFireMode(itemStack);
                EnumFireMode[] submode = gun.type.submode;
                for (int i = 0; i < submode.length; ++i) {
                    if (currentMode != submode[i]) continue;
                    nextMode = submode[(i + 1) % submode.length];
                    break;
                }
                if (currentMode != nextMode) {
                    gun.type.setFireMode(itemStack, nextMode.ordinal());
                    FlansMod.getPacketHandler().sendTo(new PacketGunMode(nextMode), playerEntity);
                }
            }
        } else {
            GunType type;
            AttachmentType attachment;
            PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)playerEntity);
            if (data.shootTimeLeft <= 0.0f && itemStack != null && itemStack.func_77973_b() instanceof ItemGun && (attachment = (type = ((ItemGun)itemStack.func_77973_b()).type).getGrip(itemStack)) != null && attachment.secondaryFire) {
                boolean mode = type.getSecondaryFire(itemStack);
                boolean toSecondary = !mode;
                boolean hadLoaded = false;
                boolean wasEmpty = false;
                if (mode && !toSecondary && attachment.refundAmmoOnSwitch && (hadLoaded = ItemGun.hasUsableAmmoInKey(type, itemStack, "secondaryAmmo"))) {
                    ItemGun.clearAmmoKeyAndRefund(type, itemStack, playerEntity, "secondaryAmmo");
                }
                if (!attachment.unSwitchAnimationOnEmpty) {
                    boolean bl = wasEmpty = !hadLoaded;
                }
                if (attachment.hasSecondaryModeAnimations) {
                    float delay = toSecondary ? type.secondarySwitchTime : (wasEmpty ? 0.0f : type.secondaryUnSwitchTime);
                    data.shootTimeLeft = Math.max(data.shootTimeLeft, delay);
                    data.shootTimeRight = Math.max(data.shootTimeRight, delay);
                }
                ((ItemGun)itemStack.func_77973_b()).type.setSecondaryFire(itemStack, toSecondary);
                if (attachment.toggleSound != null && (toSecondary || !toSecondary && !wasEmpty)) {
                    PacketPlaySound.sendSoundPacket(playerEntity.field_70165_t, playerEntity.field_70163_u, playerEntity.field_70161_v, type.reloadSoundRange, playerEntity.field_71093_bK, attachment.toggleSound, true);
                }
                FlansMod.getPacketHandler().sendTo(new PacketGunMode(toSecondary, hadLoaded), playerEntity);
            }
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        GunType type;
        AttachmentType grip;
        ItemStack itemStack = clientPlayer.field_71071_by.func_70448_g();
        if (this.handle == 1) {
            if (itemStack != null && itemStack.func_77973_b() instanceof ItemGun) {
                ((ItemGun)itemStack.func_77973_b()).type.setFireMode(itemStack, this.mode.ordinal());
            }
        } else if (FlansModClient.shootTimeLeft <= 0.0f && itemStack != null && itemStack.func_77973_b() instanceof ItemGun && (grip = (type = ((ItemGun)itemStack.func_77973_b()).type).getGrip(itemStack)) != null && grip.secondaryFire) {
            boolean wasSecondary = type.getSecondaryFire(itemStack);
            boolean newSecondary = this.secondaryMode;
            boolean wasEmpty = false;
            type.setSecondaryFire(itemStack, this.secondaryMode);
            if (grip.refundAmmoOnSwitch && wasSecondary && !newSecondary && this.hadSecondaryLoaded) {
                FlansModClient.lingerSecondaryAmmoTicks = (int)Math.max((float)FlansModClient.lingerSecondaryAmmoTicks, type.secondaryUnSwitchTime);
            }
            if (!grip.unSwitchAnimationOnEmpty) {
                boolean bl = wasEmpty = !this.hadSecondaryLoaded;
            }
            if (grip.hasSecondaryModeAnimations) {
                GunAnimations anims = FlansModClient.getGunAnimations((EntityLivingBase)clientPlayer, false);
                float delay = this.secondaryMode ? type.secondarySwitchTime : (wasEmpty ? 0.0f : type.secondaryUnSwitchTime);
                FlansModClient.shootTimeRight = Math.max(FlansModClient.shootTimeRight, delay);
                FlansModClient.shootTimeLeft = Math.max(FlansModClient.shootTimeLeft, delay);
                if (!wasSecondary && this.secondaryMode && grip.useSecondarySwitchAnimation && type.secondarySwitchAnimation != null) {
                    anims.doSecondaryModeSwitch(type.secondarySwitchTime, true);
                } else if (wasSecondary && !this.secondaryMode && grip.useSecondaryUnSwitchAnimation && type.secondaryUnSwitchAnimation != null && !wasEmpty) {
                    anims.doSecondaryModeSwitch(type.secondaryUnSwitchTime, false);
                }
            }
        }
    }
}

