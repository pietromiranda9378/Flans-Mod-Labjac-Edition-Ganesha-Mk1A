/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  cpw.mods.fml.client.FMLClientHandler
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.registry.GameRegistry
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.client.settings.GameSettings
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.attributes.AttributeModifier
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.client.C09PacketHeldItemChange
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.IIcon
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.MovingObjectPosition$MovingObjectType
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 *  net.minecraftforge.event.world.BlockEvent$BreakEvent
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
package com.flansmod.common.guns;

import com.flansmod.client.AimType;
import com.flansmod.client.ClientShotPrediction;
import com.flansmod.client.FlansModClient;
import com.flansmod.client.debug.EntityDebugDot;
import com.flansmod.client.debug.EntityDebugVector;
import com.flansmod.client.model.GunAnimations;
import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.mechas.EntityMecha;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.BulletType;
import com.flansmod.common.guns.EntityAAGun;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.guns.EntityDamageSourceFlans;
import com.flansmod.common.guns.EntityGrenade;
import com.flansmod.common.guns.EntityMG;
import com.flansmod.common.guns.EntityShootable;
import com.flansmod.common.guns.EnumFireMode;
import com.flansmod.common.guns.EnumSecondaryFunction;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.IScope;
import com.flansmod.common.guns.InventoryHelper;
import com.flansmod.common.guns.ItemBullet;
import com.flansmod.common.guns.ItemShootable;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.guns.raytracing.BulletHit;
import com.flansmod.common.guns.raytracing.EntityHit;
import com.flansmod.common.guns.raytracing.EnumHitboxType;
import com.flansmod.common.guns.raytracing.PlayerBulletHit;
import com.flansmod.common.guns.raytracing.PlayerHitbox;
import com.flansmod.common.guns.raytracing.PlayerSnapshot;
import com.flansmod.common.network.PacketFlak;
import com.flansmod.common.network.PacketGunFire;
import com.flansmod.common.network.PacketGunState;
import com.flansmod.common.network.PacketMuzzleFlash;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.network.PacketReload;
import com.flansmod.common.paintjob.IPaintableItem;
import com.flansmod.common.paintjob.PaintableType;
import com.flansmod.common.paintjob.Paintjob;
import com.flansmod.common.teams.EntityFlag;
import com.flansmod.common.teams.EntityFlagpole;
import com.flansmod.common.teams.EntityGunItem;
import com.flansmod.common.teams.ItemTeamArmour;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.vector.Vector3f;
import com.google.common.collect.Multimap;
import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class ItemGun
extends Item
implements IPaintableItem {
    public static Random rand = new Random();
    private static int nextClientShotSequence = 1;
    private static final int[] pendingClientShotSequence = new int[2];
    public GunType type;
    public static boolean rightMouseHeld;
    private static boolean lastRightMouseHeld;
    private static boolean leftMouseHeld;
    private static boolean lastLeftMouseHeld;
    public static boolean DHeld;
    private static boolean lastDHeld;
    public static boolean AHeld;
    private static boolean lastAHeld;
    public static boolean WHeld;
    private static boolean lastWHeld;
    public boolean blocking = false;
    public boolean leftBlock = true;
    public boolean rightBlock = false;
    public boolean topBlock = false;
    public boolean bottomBlock = false;
    public static boolean crouching;
    public static boolean sprinting;
    public static boolean cringedBlockingCheckerClient;
    public static boolean mounted;
    public static boolean shooting;
    public int soundDelay;
    public int lockOnSoundDelay;
    public static boolean sliceCrossHair;
    public int impactX = 0;
    public int impactY = 0;
    public int impactZ = 0;
    public int fullHands = 0;
    public float bulletDamageInfo = 0.0f;
    public boolean isScoped = false;
    public float pouchMultiplier = 1.0f;
    public boolean madeAmmo = false;
    public IIcon[] icons;
    public IIcon defaultIcon;
    private int poopenfarden = 1;
    boolean canClick = true;

    @Override
    public InfoType getInfoType() {
        return this.type;
    }

    @Override
    public PaintableType GetPaintableType() {
        return this.type;
    }

    public ItemGun(GunType gun) {
        this.field_77777_bU = 1;
        this.type = gun;
        this.type.item = this;
        this.func_77627_a(true);
        this.func_77637_a(FlansMod.tabFlanGuns);
        GameRegistry.registerItem((Item)this, (String)this.type.shortName, (String)"flansmod");
    }

    public boolean func_77651_p() {
        return true;
    }

    public ItemStack getBulletItemStack(ItemStack gun, int id) {
        if (!gun.func_77942_o()) {
            gun.field_77990_d = new NBTTagCompound();
            return null;
        }
        String s = this.type.getSecondaryFire(gun) ? "secondaryAmmo" : "ammo";
        if (!gun.field_77990_d.func_74764_b(s)) {
            NBTTagList ammoTagsList = new NBTTagList();
            for (int i = 0; i < this.type.getNumAmmoItemsInGun(gun); ++i) {
                ammoTagsList.func_74742_a((NBTBase)new NBTTagCompound());
            }
            gun.field_77990_d.func_74782_a(s, (NBTBase)ammoTagsList);
            return null;
        }
        NBTTagList ammoTagsList = gun.field_77990_d.func_150295_c(s, 10);
        NBTTagCompound ammoTags = ammoTagsList.func_150305_b(id);
        return ItemStack.func_77949_a((NBTTagCompound)ammoTags);
    }

    public void setBulletItemStack(ItemStack gun, ItemStack bullet, int id) {
        NBTTagList ammoTagsList;
        String s;
        if (!gun.func_77942_o()) {
            gun.field_77990_d = new NBTTagCompound();
        }
        if (!gun.field_77990_d.func_74764_b(s = this.type.getSecondaryFire(gun) ? "secondaryAmmo" : "ammo")) {
            ammoTagsList = new NBTTagList();
            for (int i = 0; i < this.type.getNumAmmoItemsInGun(gun); ++i) {
                ammoTagsList.func_74742_a((NBTBase)new NBTTagCompound());
            }
            gun.field_77990_d.func_74782_a(s, (NBTBase)ammoTagsList);
        }
        ammoTagsList = gun.field_77990_d.func_150295_c(s, 10);
        NBTTagCompound ammoTags = ammoTagsList.func_150305_b(id);
        if (bullet == null) {
            ammoTags = new NBTTagCompound();
        } else {
            bullet.func_77955_b(ammoTags);
        }
    }

    public void func_77624_a(ItemStack stack, EntityPlayer player, List lines, boolean advancedTooltips) {
        KeyBinding shift = Minecraft.func_71410_x().field_71474_y.field_74311_E;
        String paintName = this.type.getPaintjob((int)stack.func_77960_j()).displayName;
        if (!paintName.equals("default") && !paintName.isEmpty()) {
            lines.add("\u00a7b\u00a7o" + paintName);
        }
        if (this.type.tier < -8.0f) {
            lines.add("Reserve Tier");
        } else {
            lines.add("\u00a79Tier\u00a77: " + this.type.tier);
        }
        if (this.type.swordArmorPen > 10.0f) {
            lines.add("\u00a72+Body Armor Penetration: " + this.type.swordArmorPen);
        }
        if (this.type.shieldDamageAbsorption > 0.1f) {
            lines.add("\u00a72+Shield Protection: " + this.type.shieldDamageAbsorption);
        }
        if (!this.type.packName.isEmpty()) {
            lines.add("\u00a7o" + this.type.packName);
        }
        if (this.type.description != null) {
            Collections.addAll(lines, this.type.description.split("_"));
        }
        if (!GameSettings.func_100015_a((KeyBinding)shift)) {
            for (int i = 0; i < this.type.getNumAmmoItemsInGun(stack); ++i) {
                ItemStack bulletStack = this.getBulletItemStack(stack, i);
                if (bulletStack == null || !(bulletStack.func_77973_b() instanceof ItemBullet)) continue;
                BulletType bulletType = ((ItemBullet)bulletStack.func_77973_b()).type;
                String line = bulletType.name + " " + (bulletStack.func_77958_k() - bulletStack.func_77960_j()) + "/" + bulletStack.func_77958_k();
                lines.add(line);
            }
            lines.add("Hold \u00a7b\u00a7o" + GameSettings.func_74298_c((int)shift.func_151463_i()) + "\u00a7r\u00a77 for details");
        } else {
            lines.add("");
            AttachmentType barrel = this.type.getBarrel(stack);
            if (barrel != null && barrel.silencer) {
                lines.add("\u00a7e[Suppressed]");
            }
            if (this.type.getSecondaryFire(stack)) {
                lines.add("\u00a7e[Underbarrel]");
            }
            if (this.bulletDamageInfo != 0.0f) {
                lines.add("\u00a79Damage\u00a77: " + this.bulletDamageInfo);
            }
            lines.add("\u00a79Recoil\u00a77: " + ItemGun.roundFloat(this.type.getRecoilPitch(stack), 2));
            lines.add("\u00a79Accuracy\u00a77: " + ItemGun.roundFloat(this.type.getSpread(stack, false, false), 2));
            lines.add("\u00a79Switch Delay\u00a77: " + ItemGun.roundFloat(this.type.switchDelay / 20.0f, 2) + "s");
            lines.add("\u00a79Reload Time\u00a77: " + ItemGun.roundFloat(this.type.getReloadTime(stack) / 20.0f, 2) + "s");
            if (this.type.roundsPerMin != 0.0f) {
                lines.add("\u00a79FireRate\u00a77: " + this.type.roundsPerMin + "\u00a77rpm ");
            } else if (this.type.shootDelay != 0.0f) {
                lines.add("\u00a79FireRate\u00a77: " + ItemGun.roundFloat(1200.0f / this.type.shootDelay, 2) + "\u00a77rpm ");
            }
            lines.add("\u00a79Mode\u00a77: \u00a7f" + this.type.getFireMode(stack).toString().toLowerCase());
            lines.add("");
            lines.add("\u00a7eAttachments");
            boolean empty = true;
            for (AttachmentType attachment : this.type.getCurrentAttachments(stack)) {
                String line = attachment.name;
                lines.add(line);
                if (line == null) continue;
                empty = false;
            }
            if (empty) {
                lines.add("None");
            }
        }
    }

    @SideOnly(value=Side.CLIENT)
    public void onUpdateClient(ItemStack itemstack, World world, Entity entity, int i, boolean flag) {
        if (entity instanceof EntityPlayer && ((EntityPlayer)entity).field_71071_by.func_70448_g() == itemstack) {
            Minecraft mc = Minecraft.func_71410_x();
            EntityPlayer player = (EntityPlayer)entity;
            PlayerData data = PlayerHandler.getPlayerData(player, Side.CLIENT);
            this.handleGunSwitchDelay(player, mc);
            if (this.soundDelay <= 0 && this.type.idleSound != null) {
                PacketPlaySound.sendSoundPacket(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, this.type.idleSoundRange, entity.field_71093_bK, this.type.idleSound, false);
                this.soundDelay = this.type.idleSoundLength;
            }
            crouching = player.func_70093_af();
            sprinting = player.func_70051_ag();
            mounted = player.func_70115_ae();
            if (this.type.deployable) {
                return;
            }
            GameSettings gameSettings = FMLClientHandler.instance().getClient().field_71474_y;
            if (FMLClientHandler.instance().getClient().field_71462_r != null) {
                leftMouseHeld = false;
                rightMouseHeld = false;
                this.sendGunFirePacket(player, true, false, false);
                this.sendGunFirePacket(player, false, false, false);
                if (FlansModClient.currentScope != null) {
                    FlansModClient.currentScope = null;
                    gameSettings.field_74320_O = FlansModClient.originalThirdPerson;
                    FlansModClient.restoreOriginalFOVIfClean();
                    this.isScoped = false;
                    FlansMod.getPacketHandler().sendToServer(new PacketGunState(false));
                }
            } else if (!(TeamsManager.violence || mc.field_71476_x != null && (mc.field_71476_x.field_72308_g instanceof EntityFlagpole || mc.field_71476_x.field_72308_g instanceof EntityFlag || mc.field_71476_x.field_72308_g instanceof EntityGunItem || mc.field_71476_x.field_72308_g instanceof EntityGrenade && ((EntityGrenade)mc.field_71476_x.field_72308_g).type.isDeployableBag) || !(FlansModClient.switchTime <= 0.0f))) {
                lastRightMouseHeld = rightMouseHeld;
                lastLeftMouseHeld = leftMouseHeld;
                rightMouseHeld = Mouse.isButtonDown((int)FlansModClient.fireButton.getButton());
                leftMouseHeld = Mouse.isButtonDown((int)FlansModClient.aimButton.getButton());
                lastAHeld = AHeld;
                lastWHeld = WHeld;
                lastDHeld = DHeld;
                AHeld = GameSettings.func_100015_a((KeyBinding)Minecraft.func_71410_x().field_71474_y.field_74370_x);
                WHeld = GameSettings.func_100015_a((KeyBinding)Minecraft.func_71410_x().field_71474_y.field_74351_w);
                DHeld = GameSettings.func_100015_a((KeyBinding)Minecraft.func_71410_x().field_71474_y.field_74366_z);
                boolean offHandFull = false;
                if (this.type.oneHanded && FlansModClient.vehicleEngineRevs == PlayerHandler.enginePower) {
                    if (data.offHandGunSlot == player.field_71071_by.field_70461_c + 1) {
                        data.offHandGunSlot = 0;
                    }
                    int dWheel = Mouse.getDWheel();
                    if (Keyboard.isKeyDown((int)mc.field_71474_y.field_74311_E.func_151463_i()) && dWheel != 0) {
                        data.cycleOffHandItem(player, dWheel);
                    }
                    if (data.offHandGunSlot == 0) {
                        this.fullHands = 0;
                    }
                    if (data.offHandGunSlot != 0) {
                        offHandFull = true;
                        this.fullHands = 1;
                        ItemStack offHandGunStack = player.field_71071_by.func_70301_a(data.offHandGunSlot - 1);
                        if (offHandGunStack != null && offHandGunStack.func_77973_b() instanceof ItemGun) {
                            GunType offHandGunType = ((ItemGun)offHandGunStack.func_77973_b()).type;
                            if (offHandGunType.usableByPlayers) {
                                if (offHandGunType.getFireMode(offHandGunStack) == EnumFireMode.BURST && data.burstRoundsRemainingLeft > 0) {
                                    this.sendGunFirePacket(player, true, true, true);
                                    if (this.clientSideShoot(player, offHandGunStack, offHandGunType, true)) {
                                        player.field_71071_by.func_70299_a(data.offHandGunSlot - 1, null);
                                    }
                                } else {
                                    if (leftMouseHeld && !lastLeftMouseHeld && !this.type.shootMelee) {
                                        this.sendGunFirePacket(player, true, true, false);
                                        if (this.clientSideShoot(player, offHandGunStack, offHandGunType, true)) {
                                            player.field_71071_by.func_70299_a(data.offHandGunSlot - 1, null);
                                            if (rightMouseHeld && !lastRightMouseHeld && !this.type.shootMelee || !leftMouseHeld || lastLeftMouseHeld || !this.type.shootMelee || data.isBlockingLeft <= 0) {
                                                // empty if block
                                            }
                                        }
                                    }
                                    if ((offHandGunType.getFireMode(offHandGunStack) == EnumFireMode.FULLAUTO || offHandGunType.getFireMode(offHandGunStack) == EnumFireMode.MINIGUN) && !leftMouseHeld && lastLeftMouseHeld) {
                                        this.sendGunFirePacket(player, true, false, false);
                                    }
                                    if ((offHandGunType.getFireMode(offHandGunStack) == EnumFireMode.FULLAUTO || offHandGunType.getFireMode(offHandGunStack) == EnumFireMode.MINIGUN) && leftMouseHeld) {
                                        if (lastLeftMouseHeld) {
                                            this.sendGunFirePacket(player, true, true, true);
                                        }
                                        if (this.clientSideShoot(player, offHandGunStack, offHandGunType, true)) {
                                            player.field_71071_by.func_70299_a(data.offHandGunSlot - 1, null);
                                        }
                                    }
                                }
                            }
                        } else {
                            data.offHandGunSlot = 0;
                        }
                    }
                }
                if (this.type.usableByPlayers && FlansModClient.vehicleEngineRevs == PlayerHandler.enginePower && this.poopenfarden == 1) {
                    this.updateClientAutomaticTrigger(player, itemstack, rightMouseHeld, lastRightMouseHeld);
                    float shootTime = data.shootTimeRight;
                    while (shootTime <= 0.0f) {
                        shootTime += this.type.getShootDelay(itemstack);
                        if (this.type.getFireMode(itemstack) == EnumFireMode.BURST && data.burstRoundsRemainingRight > 0) {
                            this.sendGunFirePacket(player, false, true, true);
                            if (!this.clientSideShoot(player, itemstack, this.type, false)) continue;
                            player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, null);
                            continue;
                        }
                        if (rightMouseHeld && !lastRightMouseHeld && !this.type.shootMelee || leftMouseHeld && !lastLeftMouseHeld && this.type.shootMelee && data.isBlockingLeft <= 0 || rightMouseHeld && !lastRightMouseHeld && this.type.shootMelee && data.isBlockingLeft <= 0) {
                            GunAnimations animations;
                            if (this.type.shootMelee && this.type.meleeLeft && AHeld && data.stabTimeLeft <= 0.0f && data.isBlockingLeft <= 0) {
                                if (player.field_70170_p.field_72995_K) {
                                    animations = FlansModClient.getGunAnimations((EntityLivingBase)player, false);
                                    animations.doMeleeLeft(this.type.meleeLeftTime);
                                }
                            } else if (this.type.shootMelee && this.type.meleeRight && DHeld && data.stabTimeLeft <= 0.0f && data.isBlockingLeft <= 0) {
                                if (player.field_70170_p.field_72995_K) {
                                    animations = FlansModClient.getGunAnimations((EntityLivingBase)player, false);
                                    animations.doMeleeRight(this.type.meleeRightTime);
                                }
                            } else if (this.type.shootMelee && this.type.meleeDown && WHeld && data.stabTimeLeft <= 0.0f && data.isBlockingLeft <= 0) {
                                if (player.field_70170_p.field_72995_K) {
                                    animations = FlansModClient.getGunAnimations((EntityLivingBase)player, false);
                                    animations.doMeleeDown(this.type.meleeDownTime);
                                }
                            } else if (this.type.shootMelee && data.stabTimeLeft <= 0.0f && data.isBlockingLeft <= 0 && player.field_70170_p.field_72995_K) {
                                animations = FlansModClient.getGunAnimations((EntityLivingBase)player, false);
                                animations.doMelee(this.type.meleeTime);
                            }
                            if (this.type.shootMelee || this.type.getFireMode(itemstack) != EnumFireMode.FULLAUTO && this.type.getFireMode(itemstack) != EnumFireMode.MINIGUN) {
                                this.sendGunFirePacket(player, false, true, false);
                            }
                            if (this.clientSideShoot(player, itemstack, this.type, false)) {
                                player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, null);
                            }
                        }
                        if (this.type.shootMelee && (this.type.getFireMode(itemstack) == EnumFireMode.FULLAUTO || this.type.getFireMode(itemstack) == EnumFireMode.MINIGUN) && !rightMouseHeld && lastRightMouseHeld) {
                            this.sendGunFirePacket(player, false, false, false);
                        }
                        if (this.type.getFireMode(itemstack) != EnumFireMode.FULLAUTO && this.type.getFireMode(itemstack) != EnumFireMode.MINIGUN || !rightMouseHeld) continue;
                        if (lastRightMouseHeld) {
                            this.sendGunFirePacket(player, false, true, true);
                        }
                        if (!this.clientSideShoot(player, itemstack, this.type, false)) continue;
                        player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, null);
                    }
                }
                IScope currentScope = this.type.getCurrentScope(itemstack);
                if (FlansModClient.aimType == AimType.TOGGLE) {
                    if (!(offHandFull || this.type.secondaryFunction != EnumSecondaryFunction.ADS_ZOOM && this.type.secondaryFunction != EnumSecondaryFunction.ZOOM || !Mouse.isButtonDown((int)FlansModClient.aimButton.getButton()) || this.type.shootMelee || FlansModClient.scopeTime > 0 || FMLClientHandler.instance().getClient().field_71462_r != null)) {
                        if (FlansModClient.currentScope == null) {
                            FlansModClient.captureMouseSensitivity();
                            FlansModClient.currentScope = currentScope;
                            FlansModClient.lastZoomLevel = currentScope.hasVariableZoom() ? this.getCurrentVariableZoom(itemstack) : currentScope.getZoomFactor();
                            FlansModClient.lastFOVZoomLevel = currentScope.hasVariableZoom() ? 1.0f : currentScope.getFOVFactor();
                            FlansModClient.originalThirdPerson = gameSettings.field_74320_O;
                            gameSettings.field_74320_O = 0;
                            FlansModClient.captureOriginalFOVIfClean();
                            this.isScoped = FlansModClient.currentScope != null;
                            FlansMod.getPacketHandler().sendToServer(new PacketGunState(FlansModClient.currentScope != null));
                        } else {
                            FlansModClient.currentScope = null;
                            gameSettings.field_74320_O = FlansModClient.originalThirdPerson;
                            FlansModClient.restoreOriginalFOVIfClean();
                            this.isScoped = FlansModClient.currentScope != null;
                            FlansMod.getPacketHandler().sendToServer(new PacketGunState(FlansModClient.currentScope != null));
                        }
                        FlansModClient.scopeTime = 10;
                    }
                } else if (!offHandFull && (this.type.secondaryFunction == EnumSecondaryFunction.ADS_ZOOM || this.type.secondaryFunction == EnumSecondaryFunction.ZOOM) && Mouse.isButtonDown((int)FlansModClient.aimButton.getButton()) && FMLClientHandler.instance().getClient().field_71462_r == null) {
                    if (FlansModClient.currentScope == null) {
                        FlansModClient.captureMouseSensitivity();
                        FlansModClient.currentScope = currentScope;
                        FlansModClient.lastZoomLevel = currentScope.hasVariableZoom() ? this.getCurrentVariableZoom(itemstack) : currentScope.getZoomFactor();
                        FlansModClient.lastFOVZoomLevel = currentScope.hasVariableZoom() ? 1.0f : currentScope.getFOVFactor();
                        FlansModClient.originalThirdPerson = gameSettings.field_74320_O;
                        gameSettings.field_74320_O = 0;
                        FlansModClient.captureOriginalFOVIfClean();
                        this.isScoped = FlansModClient.currentScope != null;
                        FlansMod.getPacketHandler().sendToServer(new PacketGunState(FlansModClient.currentScope != null));
                    }
                    FlansModClient.scopeTime = 10;
                } else if (!Mouse.isButtonDown((int)FlansModClient.aimButton.getButton()) && FlansModClient.currentScope != null) {
                    FlansModClient.currentScope = null;
                    gameSettings.field_74320_O = FlansModClient.originalThirdPerson;
                    FlansModClient.restoreOriginalFOVIfClean();
                    this.isScoped = FlansModClient.currentScope != null;
                    FlansMod.getPacketHandler().sendToServer(new PacketGunState(FlansModClient.currentScope != null));
                }
            }
        }
        if (this.soundDelay > 0) {
            --this.soundDelay;
        }
    }

    @SideOnly(value=Side.CLIENT)
    private void handleGunSwitchDelay(EntityPlayer entity, Minecraft mc) {
        if (mc.field_71439_g == entity && Minecraft.func_71410_x().field_71439_g.field_71071_by.field_70461_c != GunAnimations.lastInventorySlot) {
            GunAnimations.lastInventorySlot = mc.field_71439_g.field_71071_by.field_70461_c;
            ItemStack stack = mc.field_71439_g.func_70694_bm();
            GunAnimations animations = FlansModClient.getGunAnimations((EntityLivingBase)entity, false);
            if (stack != null && stack.func_77973_b() instanceof ItemGun) {
                ItemGun gunItem = (ItemGun)stack.func_77973_b();
                GunType gunType = gunItem.type;
                if (gunType.equipSound != null) {
                    entity.func_85030_a("flansmod:" + gunType.equipSound, 5.0f, 1.0f);
                }
                float animationLength = gunType.switchDelay;
                BulletType type = ItemGun.getLoadedBulletType(gunType, stack);
                if (type != null) {
                    animationLength *= type.getSwitchDelayMultiplierForGun(gunType.shortName);
                }
                if (animationLength == 0.0f) {
                    animations.switchAnimationProgress = 0.0f;
                    animations.switchAnimationLength = 0.0f;
                } else {
                    animations.switchAnimationProgress = 1.0f;
                    animations.switchAnimationLength = animationLength;
                    PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)mc.field_71439_g, Side.CLIENT);
                    data.burstRoundsRemainingLeft = 0;
                    data.burstRoundsRemainingRight = 0;
                    data.shootTimeRight = Math.max(data.shootTimeRight, animationLength);
                    FlansModClient.switchTime = Math.max(FlansModClient.switchTime, animationLength);
                }
            }
        }
    }

    public boolean increaseZoom(ItemStack gun) {
        IScope scope = this.type.getCurrentScope(gun);
        float currentZoom = this.getCurrentVariableZoom(gun);
        float nextZoom = Math.min(scope.getMaxZoom(), currentZoom + Math.abs(scope.getZoomAugment()));
        if (nextZoom <= currentZoom) {
            return false;
        }
        this.setVariableZoom(gun, nextZoom);
        return true;
    }

    public boolean decreaseZoom(ItemStack gun) {
        IScope scope = this.type.getCurrentScope(gun);
        float currentZoom = this.getCurrentVariableZoom(gun);
        float nextZoom = Math.max(scope.getMinZoom(), currentZoom - Math.abs(scope.getZoomAugment()));
        if (nextZoom >= currentZoom) {
            return false;
        }
        this.setVariableZoom(gun, nextZoom);
        return true;
    }

    public float getCurrentVariableZoom(ItemStack gun) {
        String s;
        if (!gun.func_77942_o()) {
            gun.field_77990_d = new NBTTagCompound();
        }
        if (!gun.field_77990_d.func_74764_b(s = "currentZoom")) {
            this.setVariableZoom(gun, this.type.getCurrentScope(gun).getMinZoom());
        }
        return gun.field_77990_d.func_74760_g(s);
    }

    public void setVariableZoom(ItemStack gun, float zoom) {
        String s;
        if (!gun.func_77942_o()) {
            gun.field_77990_d = new NBTTagCompound();
        }
        if (!gun.field_77990_d.func_74764_b(s = "currentZoom")) {
            gun.field_77990_d.func_74776_a(s, zoom);
        }
        gun.field_77990_d.func_74776_a(s, zoom);
    }

    /*
     * Unable to fully structure code
     */
    public boolean clientSideShoot(EntityPlayer player, ItemStack stack, GunType gunType, boolean left) {
        data = PlayerHandler.getPlayerData(player);
        if (this.type.meleeSound != null) {
            PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.meleeSound, true);
        }
        if (this.type.secondaryFunctionWhenShoot != null) {
            if (this.type.secondaryFunctionWhenShoot == EnumSecondaryFunction.CUSTOM_MELEE && !this.blocking && this.type.meleeLeft && ItemGun.AHeld && !this.type.shootMelee) {
                if (player.field_70170_p.field_72995_K && data.isBlockingLeft <= 0) {
                    animations = FlansModClient.getGunAnimations((EntityLivingBase)player, false);
                    animations.doMeleeLeft(this.type.meleeLeftTime);
                }
                if (player instanceof EntityPlayer && !this.type.shootMelee) {
                    whenshootdata = PlayerHandler.getPlayerData(player);
                    data.doMeleeLeft(player, this.type.meleeLeftTime, this.type);
                }
            } else if (this.type.secondaryFunctionWhenShoot == EnumSecondaryFunction.CUSTOM_MELEE && !this.blocking && this.type.meleeRight && ItemGun.DHeld && !this.type.shootMelee) {
                if (player.field_70170_p.field_72995_K && data.isBlockingLeft <= 0) {
                    animations = FlansModClient.getGunAnimations((EntityLivingBase)player, false);
                    animations.doMeleeRight(this.type.meleeRightTime);
                }
                if (player instanceof EntityPlayer && !this.type.shootMelee) {
                    whenshootdata = PlayerHandler.getPlayerData(player);
                    data.doMeleeRight(player, this.type.meleeRightTime, this.type);
                }
            } else if (this.type.secondaryFunctionWhenShoot == EnumSecondaryFunction.CUSTOM_MELEE && !this.blocking && this.type.meleeDown && ItemGun.WHeld && !this.type.shootMelee) {
                if (player.field_70170_p.field_72995_K && data.isBlockingLeft <= 0) {
                    animations = FlansModClient.getGunAnimations((EntityLivingBase)player, false);
                    animations.doMeleeDown(this.type.meleeDownTime);
                }
                if (player instanceof EntityPlayer && !this.type.shootMelee) {
                    whenshootdata = PlayerHandler.getPlayerData(player);
                    data.doMeleeDown(player, this.type.meleeDownTime, this.type);
                }
            } else if (this.type.secondaryFunctionWhenShoot == EnumSecondaryFunction.CUSTOM_MELEE && !this.blocking && !this.type.shootMelee) {
                if (player.field_70170_p.field_72995_K && data.isBlockingLeft <= 0) {
                    animations = FlansModClient.getGunAnimations((EntityLivingBase)player, false);
                    animations.doMelee(this.type.meleeTime);
                }
                if (player instanceof EntityPlayer && !this.type.shootMelee) {
                    whenshootdata = PlayerHandler.getPlayerData(player);
                    data.doMelee(player, this.type.meleeTime, this.type);
                }
            }
        }
        if (gunType.hipFireWhileSprinting != 2 && gunType.hipFireWhileSprinting != 0) ** GOTO lbl-1000
        if (GunType.isBayonetMode(gunType, stack)) lbl-1000:
        // 2 sources

        {
            v0 = true;
        } else {
            v0 = false;
        }
        canActuallyHipFire = v0;
        playerSprinting = player.func_70051_ag();
        if (FlansModClient.switchTime <= 0.0f && FlansModClient.shootTime(left) <= 0.0f && (playerSprinting && this.isScoped || !playerSprinting || canActuallyHipFire) && !(player.field_70154_o instanceof EntitySeat)) {
            hasAmmo = false;
            for (i = 0; i < gunType.getNumAmmoItemsInGun(stack); ++i) {
                bulletStack = this.getBulletItemStack(stack, i);
                if (bulletStack == null || bulletStack.func_77973_b() == null || bulletStack.func_77960_j() >= bulletStack.func_77958_k()) continue;
                hasAmmo = true;
                break;
            }
            lastBullet = false;
            bulletStacks = new ItemStack[this.type.getNumAmmoItemsInGun(stack)];
            for (i = 0; i < this.type.getNumAmmoItemsInGun(stack); ++i) {
                bulletStacks[i] = ((ItemGun)stack.func_77973_b()).getBulletItemStack(stack, i);
                if (bulletStacks[i] == null || !(bulletStacks[i].func_77973_b() instanceof ItemBullet) || bulletStacks[i].func_77958_k() - bulletStacks[i].func_77960_j() != 1) continue;
                lastBullet = true;
            }
            barrel = gunType.getBarrel(stack);
            grip = gunType.getGrip(stack);
            silenced = barrel != null && barrel.silencer != false && gunType.getSecondaryFire(stack) == false;
            soundToPlay = null;
            if (gunType.getSecondaryFire(stack) && grip != null && grip.secondaryShootSound != null) {
                soundToPlay = grip.secondaryShootSound;
            } else if (lastBullet && gunType.lastShootSound != null) {
                soundToPlay = gunType.lastShootSound;
            } else if (silenced && gunType.suppressedShootSound != null) {
                soundToPlay = gunType.suppressedShootSound;
            } else if (gunType.shootSound != null) {
                soundToPlay = gunType.shootSound;
            }
            if (hasAmmo) {
                hand = left != false ? 1 : 0;
                predictedSequence = ItemGun.pendingClientShotSequence[hand];
                ItemGun.pendingClientShotSequence[hand] = 0;
                if (predictedSequence > 0) {
                    for (i = 0; i < gunType.getNumAmmoItemsInGun(stack); ++i) {
                        candidate = this.getBulletItemStack(stack, i);
                        if (candidate == null || !(candidate.func_77973_b() instanceof ItemBullet) || candidate.func_77960_j() >= candidate.func_77958_k()) continue;
                        ClientShotPrediction.show(player, stack, gunType, ((ItemBullet)candidate.func_77973_b()).type, predictedSequence);
                        break;
                    }
                }
                if (player.field_70170_p.field_72995_K) {
                    if (GunType.isBayonetMode(gunType, stack)) {
                        anims = FlansModClient.getGunAnimations((EntityLivingBase)player, false);
                        anims.doMelee(grip.bayonetMeleeTime);
                    }
                }
                if (soundToPlay != null) {
                    FlansModClient.clientShootSound(soundToPlay, silenced, this.type.distortSound);
                }
                animations = null;
                if (left) {
                    if (FlansModClient.gunAnimationsLeft.containsKey(player)) {
                        animations = (GunAnimations)FlansModClient.gunAnimationsLeft.get(player);
                    } else {
                        animations = new GunAnimations();
                        FlansModClient.gunAnimationsLeft.put(player, animations);
                    }
                } else if (FlansModClient.gunAnimationsRight.containsKey(player)) {
                    animations = (GunAnimations)FlansModClient.gunAnimationsRight.get(player);
                } else {
                    animations = new GunAnimations();
                    FlansModClient.gunAnimationsRight.put(player, animations);
                }
                pumpDelay = gunType.model == null ? 0 : gunType.model.pumpDelay;
                pumpTime = gunType.model == null ? 1 : gunType.model.pumpTime;
                hammerDelay = gunType.model == null ? 0 : gunType.model.hammerDelay;
                casingDelay = gunType.model == null ? 0 : gunType.model.casingDelay;
                recoilTime = gunType.model == null ? 20 : gunType.model.recoilTime;
                hammerAngle = gunType.model == null ? 0.0f : gunType.model.hammerAngle;
                althammerAngle = gunType.model == null ? 0.0f : gunType.model.althammerAngle;
                if (!GunType.isBayonetMode(gunType, stack)) {
                    animations.doShoot(pumpDelay, pumpTime, hammerDelay, hammerAngle, althammerAngle, casingDelay, recoilTime);
                } else {
                    animations.doShoot(0, 0, 0, 0.0f, 0.0f, 0, 20);
                }
                if (gunType.hasScreenShake) {
                    if (!GunType.isBayonetMode(gunType, stack)) {
                        FlansModClient.addGunScreenShake(gunType.screenShakeUsesSustainedRecoil, gunType.screenShakeIntensity);
                        if (gunType.screenShakeCameraKick) {
                            FlansModClient.addGunCameraKick(gunType.cameraRecoil * gunType.screenShakeIntensity);
                        }
                    }
                }
                if (gunType.useFancyRecoil) {
                    if (!GunType.isBayonetMode(gunType, stack)) {
                        FlansModClient.playerRecoil.addRecoil(gunType.getRecoil(stack));
                    }
                }
                if (!gunType.useFancyRecoil) {
                    if (!GunType.isBayonetMode(gunType, stack)) {
                        if (!player.func_70093_af()) {
                            if (FlansModClient.peepee >= 0.0f && FlansModClient.peepee < 20.0f) {
                                FlansModClient.playerRecoilPitch += gunType.getRecoilPitch(stack);
                                FlansModClient.playerRecoilYaw += gunType.getRecoilYaw(stack);
                            } else if (FlansModClient.peepee >= 20.0f) {
                                FlansModClient.playerRecoilPitch += gunType.getRecoilPitch(stack) + gunType.getSustainedRecoilPitch(stack) * ((FlansModClient.peepee - 20.0f) / 80.0f) - gunType.getRecoilPitch(stack) * ((FlansModClient.peepee - 20.0f) / 80.0f);
                                FlansModClient.playerRecoilYaw += gunType.getRecoilYaw(stack) + gunType.getSustainedRecoilYaw(stack) * ((FlansModClient.peepee - 20.0f) / 80.0f) - gunType.getRecoilYaw(stack) * ((FlansModClient.peepee - 20.0f) / 80.0f);
                            }
                            if (FlansModClient.peepee < 100.0f) {
                                FlansModClient.previousPeepee = FlansModClient.peepee;
                                FlansModClient.peepee += 10.0f;
                            }
                            FlansModClient.sustainedRecoilPitch = gunType.getSustainedRecoilPitch(stack);
                            FlansModClient.sustainedRecoilYaw = gunType.getSustainedRecoilYaw(stack);
                        } else {
                            if (FlansModClient.peepee >= 0.0f && FlansModClient.peepee < 20.0f) {
                                FlansModClient.playerRecoilPitch += gunType.getRecoilPitch(stack) / gunType.decreaseRecoilPitch;
                                FlansModClient.playerRecoilYaw += gunType.getRecoilYaw(stack) / gunType.decreaseRecoilYaw;
                            } else if (FlansModClient.peepee >= 20.0f) {
                                FlansModClient.playerRecoilPitch += gunType.getRecoilPitch(stack) / gunType.decreaseRecoilPitch + gunType.getSustainedRecoilPitch(stack) / gunType.decreaseRecoilPitch * ((FlansModClient.peepee - 20.0f) / 80.0f) - gunType.getRecoilPitch(stack) / gunType.decreaseRecoilPitch * ((FlansModClient.peepee - 20.0f) / 80.0f);
                                FlansModClient.playerRecoilYaw += gunType.getRecoilYaw(stack) / gunType.decreaseRecoilYaw + gunType.getSustainedRecoilYaw(stack) / gunType.decreaseRecoilYaw * ((FlansModClient.peepee - 20.0f) / 80.0f) - gunType.getRecoilYaw(stack) / gunType.decreaseRecoilYaw * ((FlansModClient.peepee - 20.0f) / 80.0f);
                            }
                            if (FlansModClient.peepee < 100.0f) {
                                FlansModClient.previousPeepee = FlansModClient.peepee;
                                FlansModClient.peepee += 6.0f;
                            }
                            FlansModClient.sustainedRecoilPitch = gunType.getSustainedRecoilPitch(stack) / gunType.decreaseRecoilPitch;
                            FlansModClient.sustainedRecoilYaw = gunType.getSustainedRecoilYaw(stack) / gunType.decreaseRecoilYaw;
                        }
                    }
                }
                if (left) {
                    if (!this.type.shootMelee) {
                        FlansModClient.shootTimeLeft = gunType.getShootDelay(stack);
                    }
                    if (this.type.shootMelee) {
                        FlansModClient.shootTimeLeft = gunType.getShootDelay(stack);
                    }
                } else {
                    if (!this.type.shootMelee) {
                        FlansModClient.shootTimeRight = gunType.getShootDelay(stack);
                    }
                    if (this.type.shootMelee) {
                        FlansModClient.shootTimeRight = gunType.getShootDelay(stack);
                    }
                }
            }
            if (hasAmmo && gunType.getFireMode(stack) == EnumFireMode.BURST) {
                if (left) {
                    data.burstRoundsRemainingLeft = data.burstRoundsRemainingLeft > 0 ? --data.burstRoundsRemainingLeft : Math.max(gunType.numBurstRounds - 1, 0);
                } else {
                    data.burstRoundsRemainingRight = data.burstRoundsRemainingRight > 0 ? --data.burstRoundsRemainingRight : Math.max(gunType.numBurstRounds - 1, 0);
                }
            }
        }
        return false;
    }

    public void onUpdateServer(ItemStack itemstack, World world, Entity entity, int i, boolean flag) {
        if (itemstack.func_77978_p() == null) {
            GunType gunType = this.type;
            NBTTagCompound tags = new NBTTagCompound();
            tags.func_74778_a("Paint", gunType.defaultPaintjob.iconName);
            NBTTagList ammoTagsList = new NBTTagList();
            for (int j = 0; j < gunType.getNumAmmoItemsInGun(itemstack); ++j) {
                ammoTagsList.func_74742_a((NBTBase)new NBTTagCompound());
            }
            tags.func_74782_a("ammo", (NBTBase)ammoTagsList);
            itemstack.field_77990_d = tags;
        }
        if (entity instanceof EntityPlayerMP) {
            ItemStack offHandGunStack;
            EntityPlayerMP player = (EntityPlayerMP)entity;
            PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)player);
            if (data == null) {
                return;
            }
            if (player.field_71071_by.func_70448_g() == itemstack) {
                if (data.shootSoundDelayRight > 0) {
                    --data.shootSoundDelayRight;
                }
                if (data.shootSoundDelayLeft > 0) {
                    --data.shootSoundDelayLeft;
                }
            }
            if (player.field_71071_by.func_70448_g() != itemstack) {
                if (player.field_71071_by.func_70448_g() == null || player.field_71071_by.func_70448_g().func_77973_b() == null || !(player.field_71071_by.func_70448_g().func_77973_b() instanceof ItemGun)) {
                    data.isShootingLeft = false;
                    data.isShootingRight = false;
                    data.offHandGunSlot = 0;
                }
                return;
            }
            if (this.type.getFireMode(itemstack) == EnumFireMode.BURST && data.burstRoundsRemainingRight > 0) {
                player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, this.tryToShoot(itemstack, this.type, world, player, false));
            }
            if (data.isShootingRight) {
                if (this.type.getFireMode(itemstack) == EnumFireMode.FULLAUTO && !this.type.labigunDelay) {
                    player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, this.tryToShoot(itemstack, this.type, world, player, false));
                }
                if (this.type.useLoopingSounds && data.loopedSoundDelay <= 0 && (float)data.minigunSpeed > 0.1f && !data.reloadingRight) {
                    data.loopedSoundDelay = data.shouldPlayWarmupSound ? this.type.warmupSoundLength : this.type.loopedSoundLength;
                    PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, 50.0, player.field_71093_bK, data.shouldPlayWarmupSound ? this.type.warmupSound : this.type.loopedSound, false);
                    data.shouldPlayWarmupSound = false;
                }
                if (!(this.type.getFireMode(itemstack) != EnumFireMode.MINIGUN && !this.type.labigunDelay || data.minigunSpeed != 0 && data.minigunSpeed != -1 && data.minigunSpeed != -2)) {
                    player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, this.tryToShoot(itemstack, this.type, world, player, false));
                }
            } else if (this.type.useLoopingSounds && data.shouldPlayCooldownSound) {
                PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, 50.0, player.field_71093_bK, this.type.cooldownSound, false);
                data.shouldPlayCooldownSound = false;
            }
            if (this.type.oneHanded && data.offHandGunSlot != 0 && (offHandGunStack = player.field_71071_by.func_70301_a(data.offHandGunSlot - 1)) != null && offHandGunStack.func_77973_b() instanceof ItemGun) {
                GunType offHandGunType = ((ItemGun)offHandGunStack.func_77973_b()).type;
                if (offHandGunType.getFireMode(offHandGunStack) == EnumFireMode.BURST && data.burstRoundsRemainingLeft > 0) {
                    player.field_71071_by.func_70299_a(data.offHandGunSlot - 1, this.tryToShoot(offHandGunStack, offHandGunType, world, player, true));
                }
                if (data.isShootingLeft) {
                    if (offHandGunType.getFireMode(offHandGunStack) == EnumFireMode.FULLAUTO && !this.type.labigunDelay) {
                        player.field_71071_by.func_70299_a(data.offHandGunSlot - 1, this.tryToShoot(offHandGunStack, offHandGunType, world, player, true));
                    }
                    if (offHandGunType.useLoopingSounds && data.loopedSoundDelay <= 0 && (float)data.minigunSpeed > 0.1f && !data.reloadingLeft) {
                        data.loopedSoundDelay = data.shouldPlayWarmupSound ? offHandGunType.warmupSoundLength : offHandGunType.loopedSoundLength;
                        PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, 50.0, player.field_71093_bK, data.shouldPlayWarmupSound ? offHandGunType.warmupSound : offHandGunType.loopedSound, false);
                        data.shouldPlayWarmupSound = false;
                    }
                    if ((offHandGunType.getFireMode(offHandGunStack) == EnumFireMode.MINIGUN || this.type.labigunDelay) && data.minigunSpeed > offHandGunType.minigunStartSpeed) {
                        player.field_71071_by.func_70299_a(data.offHandGunSlot - 1, this.tryToShoot(offHandGunStack, offHandGunType, world, player, true));
                    }
                } else if (offHandGunType.useLoopingSounds && data.shouldPlayCooldownSound) {
                    PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, 50.0, player.field_71093_bK, offHandGunType.cooldownSound, false);
                    data.shouldPlayCooldownSound = false;
                }
            }
        }
    }

    public void func_77663_a(ItemStack itemstack, World world, Entity pEnt, int i, boolean flag) {
        if (world.field_72995_K) {
            this.onUpdateClient(itemstack, world, pEnt, i, flag);
        } else {
            this.onUpdateServer(itemstack, world, pEnt, i, flag);
        }
        if (pEnt instanceof EntityPlayer) {
            ArrayList<BulletHit> hits;
            Vector3f nextPosInWorldCoords;
            Vector3f nextPosInPlayerCoords;
            Vector3f nextAngles;
            Vector3f nextPos;
            Vector3f meleeDamagePoint;
            EntityPlayer player = (EntityPlayer)pEnt;
            PlayerData data = PlayerHandler.getPlayerData(player);
            if (data == null) {
                return;
            }
            for (int n = 0; n < 5; ++n) {
                ItemStack stacko = player.func_71124_b(n);
                if (stacko != null && stacko.func_77973_b() instanceof ItemTeamArmour) {
                    if (((ItemTeamArmour)stacko.func_77973_b()).type.hasPouch && ((ItemTeamArmour)stacko.func_77973_b()).type.pouchMultiplier != 1.0f) {
                        this.pouchMultiplier = ((ItemTeamArmour)stacko.func_77973_b()).type.pouchMultiplier;
                    } else if (((ItemTeamArmour)stacko.func_77973_b()).type.hasGunPouch && this.type.RepeatingGun && ((ItemTeamArmour)stacko.func_77973_b()).type.pouchMultiplier != 1.0f) {
                        this.pouchMultiplier = ((ItemTeamArmour)stacko.func_77973_b()).type.pouchMultiplier;
                    } else if (((ItemTeamArmour)stacko.func_77973_b()).type.hasOldGunPouch && this.type.OldGun && ((ItemTeamArmour)stacko.func_77973_b()).type.pouchMultiplier != 1.0f) {
                        this.pouchMultiplier = ((ItemTeamArmour)stacko.func_77973_b()).type.pouchMultiplier;
                    } else if (((ItemTeamArmour)stacko.func_77973_b()).type.hasHeavyPouch && this.type.Heavy && ((ItemTeamArmour)stacko.func_77973_b()).type.pouchMultiplier != 1.0f) {
                        this.pouchMultiplier = ((ItemTeamArmour)stacko.func_77973_b()).type.pouchMultiplier;
                    } else if (((ItemTeamArmour)stacko.func_77973_b()).type.hasBowPouch && this.type.Bow && ((ItemTeamArmour)stacko.func_77973_b()).type.pouchMultiplier != 1.0f) {
                        this.pouchMultiplier = ((ItemTeamArmour)stacko.func_77973_b()).type.pouchMultiplier;
                    }
                }
                if (stacko != null) continue;
                this.pouchMultiplier = 1.0f;
            }
            if (this.pouchMultiplier != 1.0f && !this.type.canSetPosition) {
                this.impactZ = 0;
                this.impactY = 0;
                this.impactX = 0;
            }
            if (this.lockOnSoundDelay > 0) {
                --this.lockOnSoundDelay;
            }
            Entity closestEntity = null;
            if (this.type.lockOnToLivings || this.type.lockOnToMechas || this.type.lockOnToPlanes || this.type.lockOnToPlayers || this.type.lockOnToVehicles) {
                for (Object obj : player.field_70170_p.field_72996_f) {
                    Entity entity = (Entity)obj;
                    Vec3 playerVec = player.func_70040_Z();
                    double dXYZ = Math.sqrt((entity.field_70165_t - player.field_70165_t) * (entity.field_70165_t - player.field_70165_t) + (entity.field_70163_u - player.field_70163_u) * (entity.field_70163_u - player.field_70163_u) + (entity.field_70161_v - player.field_70161_v) * (entity.field_70161_v - player.field_70161_v));
                    Vector3f playerVec3f = new Vector3f(playerVec.field_72450_a, playerVec.field_72448_b, playerVec.field_72449_c);
                    Vector3f relPosVec = new Vector3f(entity.field_70165_t - player.field_70165_t, entity.field_70163_u - player.field_70163_u, entity.field_70161_v - player.field_70161_v);
                    float angle = Math.abs(Vector3f.angle(playerVec3f, relPosVec));
                    if (!((double)angle < Math.toRadians(this.type.canLockOnAngle)) || !(dXYZ < (double)this.type.maxRangeLockOn)) continue;
                    String etype = entity.getEntityData().func_74779_i("EntityType");
                    if (!(this.type.lockOnToMechas && entity instanceof EntityMecha || this.type.lockOnToVehicles && entity instanceof EntityVehicle || this.type.lockOnToVehicles && etype.equals("Vehicle") || this.type.lockOnToPlanes && entity instanceof EntityPlane || this.type.lockOnToPlanes && etype.equals("Plane") || this.type.lockOnToPlayers && entity instanceof EntityPlayer) && (!this.type.lockOnToLivings || !(entity instanceof EntityLivingBase)) || data.reloadingRight) continue;
                    closestEntity = entity;
                }
                if (closestEntity != null) {
                    closestEntity.getEntityData().func_74757_a("LockOn", true);
                }
                if (closestEntity != null && this.lockOnSoundDelay <= 0 && !player.field_70170_p.field_72995_K && player.func_71045_bC() != null && player.func_71045_bC().func_77973_b() instanceof ItemGun) {
                    ItemGun itemGun = (ItemGun)player.func_71045_bC().func_77973_b();
                    PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, 10.0, player.field_71093_bK, itemGun.type.lockOnSound, false);
                    this.lockOnSoundDelay = this.type.lockOnSoundTime;
                    if (closestEntity instanceof EntityDriveable && ((EntityDriveable)closestEntity).getDriveableType().hasFlare) {
                        EntityDriveable entityDriveable = (EntityDriveable)closestEntity;
                        PacketPlaySound.sendSoundPacket(closestEntity.field_70165_t, closestEntity.field_70163_u, closestEntity.field_70161_v, entityDriveable.getDriveableType().lockedOnSoundRange, closestEntity.field_71093_bK, entityDriveable.getDriveableType().lockingOnSound, false);
                    }
                }
            }
            if (data.meleeDownLength > 0 && this.type.meleeDownPath.size() > 0 && player.field_71071_by.func_70448_g() == itemstack && this.type.meleeDown && data.meleeProgressDown != data.meleeDownLength) {
                for (int k = 0; k < this.type.meleeDamagePoints.size(); ++k) {
                    Vector3f dPos;
                    meleeDamagePoint = this.type.meleeDownDamagePoints.get(k);
                    nextPos = this.type.meleeDownPath.get((data.meleeProgressDown + 1) % this.type.meleeDownPath.size());
                    nextAngles = this.type.meleeDownPathAngles.get((data.meleeProgressDown + 1) % this.type.meleeDownPathAngles.size());
                    RotatedAxes nextAxes = new RotatedAxes().rotateGlobalRoll(-nextAngles.x).rotateGlobalPitch(-nextAngles.z).rotateGlobalYaw(-nextAngles.y);
                    Vector3f nextPosInGunCoords = nextAxes.findLocalVectorGlobally(meleeDamagePoint);
                    Vector3f.add(nextPos, nextPosInGunCoords, nextPosInGunCoords);
                    Vector3f.add(new Vector3f(0.0f, 0.0f, 0.0f), nextPosInGunCoords, nextPosInGunCoords);
                    nextPosInPlayerCoords = new RotatedAxes(player.field_70177_z + 90.0f, player.field_70125_A, 0.0f).findLocalVectorGlobally(nextPosInGunCoords);
                    if (!FlansMod.proxy.isThePlayer(player)) {
                        nextPosInPlayerCoords.y += 1.6f;
                    }
                    nextPosInWorldCoords = new Vector3f(player.field_70165_t + (double)nextPosInPlayerCoords.x, player.field_70163_u + (double)nextPosInPlayerCoords.y, player.field_70161_v + (double)nextPosInPlayerCoords.z);
                    Vector3f vector3f = dPos = data.lastMeleeDownPositions[k] == null ? new Vector3f() : Vector3f.sub(nextPosInWorldCoords, data.lastMeleeDownPositions[k], null);
                    if (player.field_70170_p.field_72995_K && FlansMod.DEBUG) {
                        player.field_70170_p.func_72838_d((Entity)new EntityDebugVector(player.field_70170_p, data.lastMeleeDownPositions[k], dPos, 200, 1.0f, 0.0f, 0.0f));
                    }
                    hits = new ArrayList();
                    for (int j = 0; j < world.field_72996_f.size(); ++j) {
                        MovingObjectPosition mop;
                        Object obj = world.field_72996_f.get(j);
                        if (obj instanceof EntityPlayer) {
                            MovingObjectPosition mop2;
                            EntityPlayer otherPlayer = (EntityPlayer)obj;
                            PlayerData otherData = PlayerHandler.getPlayerData(otherPlayer);
                            boolean shouldDoNormalHitDetect = false;
                            if (otherPlayer == player) continue;
                            if (otherData != null) {
                                PlayerSnapshot snapshot;
                                int snapshotToTry;
                                if (otherPlayer.field_70128_L || otherData.team == Team.spectators) continue;
                                int n = snapshotToTry = player instanceof EntityPlayerMP ? ((EntityPlayerMP)player).field_71138_i / 50 : 0;
                                if (snapshotToTry >= otherData.snapshots.length) {
                                    snapshotToTry = otherData.snapshots.length - 1;
                                }
                                if ((snapshot = otherData.snapshots[snapshotToTry]) == null) {
                                    snapshot = otherData.snapshots[0];
                                }
                                if (snapshot == null) {
                                    shouldDoNormalHitDetect = true;
                                } else {
                                    ArrayList<BulletHit> playerHits = snapshot.raytrace(data.lastMeleeDownPositions[k] == null ? nextPosInWorldCoords : data.lastMeleeDownPositions[k], dPos);
                                    hits.addAll(playerHits);
                                }
                            }
                            if (otherData != null && !shouldDoNormalHitDetect) continue;
                            MovingObjectPosition movingObjectPosition = mop2 = data.lastMeleeDownPositions[k] == null ? player.field_70121_D.func_72327_a(nextPosInWorldCoords.toVec3(), Vec3.func_72443_a((double)0.0, (double)0.0, (double)0.0)) : player.field_70121_D.func_72327_a(data.lastMeleeDownPositions[k].toVec3(), nextPosInWorldCoords.toVec3());
                            if (mop2 == null) continue;
                            Vector3f hitPoint = new Vector3f(mop2.field_72307_f.field_72450_a - (double)data.lastMeleeDownPositions[k].x, mop2.field_72307_f.field_72448_b - (double)data.lastMeleeDownPositions[k].y, mop2.field_72307_f.field_72449_c - (double)data.lastMeleeDownPositions[k].z);
                            float hitLambda = 1.0f;
                            if (dPos.x != 0.0f) {
                                hitLambda = hitPoint.x / dPos.x;
                            } else if (dPos.y != 0.0f) {
                                hitLambda = hitPoint.y / dPos.y;
                            } else if (dPos.z != 0.0f) {
                                hitLambda = hitPoint.z / dPos.z;
                            }
                            if (hitLambda < 0.0f) {
                                hitLambda = -hitLambda;
                            }
                            hits.add(new PlayerBulletHit(new PlayerHitbox(otherPlayer, new RotatedAxes(), new Vector3f(), new Vector3f(), new Vector3f(), EnumHitboxType.BODY), hitLambda));
                            continue;
                        }
                        Entity entity = (Entity)obj;
                        if (entity == player || entity.field_70128_L || !(entity instanceof EntityLivingBase) && !(entity instanceof EntityAAGun) || (mop = entity.field_70121_D.func_72327_a(data.lastMeleeDownPositions[k].toVec3(), nextPosInWorldCoords.toVec3())) == null) continue;
                        Vector3f hitPoint = new Vector3f(mop.field_72307_f.field_72450_a - (double)data.lastMeleeDownPositions[k].x, mop.field_72307_f.field_72448_b - (double)data.lastMeleeDownPositions[k].y, mop.field_72307_f.field_72449_c - (double)data.lastMeleeDownPositions[k].z);
                        float hitLambda = 1.0f;
                        if (dPos.x != 0.0f) {
                            hitLambda = hitPoint.x / dPos.x;
                        } else if (dPos.y != 0.0f) {
                            hitLambda = hitPoint.y / dPos.y;
                        } else if (dPos.z != 0.0f) {
                            hitLambda = hitPoint.z / dPos.z;
                        }
                        if (hitLambda < 0.0f) {
                            hitLambda = -hitLambda;
                        }
                        hits.add(new EntityHit(entity, hitLambda));
                    }
                    if (!hits.isEmpty()) {
                        Collections.sort(hits);
                        float swingDistance = dPos.length();
                        for (BulletHit bulletHit : hits) {
                            if (bulletHit instanceof PlayerBulletHit) {
                                PlayerBulletHit playerHit = (PlayerBulletHit)bulletHit;
                                float damageMultiplier = 1.0f;
                                switch (playerHit.hitbox.type) {
                                    case LEFTITEM: 
                                    case RIGHTITEM: {
                                        PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                        data.meleeDownLength = 0;
                                        data.meleeProgressDown = 0;
                                        return;
                                    }
                                    case NAPE: {
                                        ItemStack stack;
                                        int n;
                                        damageMultiplier = 2.0f;
                                        for (n = 0; n < 5; ++n) {
                                            stack = playerHit.hitbox.player.func_71124_b(n);
                                            if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour) || !(((ItemTeamArmour)stack.func_77973_b()).type.bodyArmor > this.type.swordArmorPen)) continue;
                                            PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                            data.meleeLeftLength = 0;
                                            data.meleeProgressLeft = 0;
                                            return;
                                        }
                                        break;
                                    }
                                    case RIGHTARM: 
                                    case LEFTARM: {
                                        ItemStack stack;
                                        int n;
                                        damageMultiplier = 0.6f;
                                        for (n = 0; n < 5; ++n) {
                                            stack = playerHit.hitbox.player.func_71124_b(n);
                                            if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour) || !(((ItemTeamArmour)stack.func_77973_b()).type.armArmor > this.type.swordArmorPen)) continue;
                                            PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                            data.meleeLeftLength = 0;
                                            data.meleeProgressLeft = 0;
                                            return;
                                        }
                                        break;
                                    }
                                    case BODY: {
                                        ItemStack stack;
                                        int n;
                                        for (n = 0; n < 5; ++n) {
                                            stack = playerHit.hitbox.player.func_71124_b(n);
                                            if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour) || !(((ItemTeamArmour)stack.func_77973_b()).type.bodyArmor > this.type.swordArmorPen)) continue;
                                            PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                            data.meleeLeftLength = 0;
                                            data.meleeProgressLeft = 0;
                                            return;
                                        }
                                        break;
                                    }
                                }
                                if (playerHit.hitbox.player.func_70097_a(this.getMeleeDamage(player), swingDistance * this.type.meleeDamage)) {
                                    ++playerHit.hitbox.player.field_70720_be;
                                    playerHit.hitbox.player.field_70172_ad = playerHit.hitbox.player.field_70771_an / 2;
                                    PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.meleeHitSound, true);
                                    sliceCrossHair = true;
                                }
                                if (!FlansMod.DEBUG) continue;
                                world.func_72838_d((Entity)new EntityDebugDot(world, new Vector3f(data.lastMeleeDownPositions[k].x + dPos.x * playerHit.intersectTime, data.lastMeleeDownPositions[k].y + dPos.y * playerHit.intersectTime, data.lastMeleeDownPositions[k].z + dPos.z * playerHit.intersectTime), 1000, 1.0f, 0.0f, 0.0f));
                                continue;
                            }
                            if (!(bulletHit instanceof EntityHit)) continue;
                            EntityHit entityHit = (EntityHit)bulletHit;
                            if (entityHit.entity.func_70097_a(DamageSource.func_76365_a((EntityPlayer)player), swingDistance * this.type.meleeDamage) && entityHit.entity instanceof EntityLivingBase) {
                                EntityLivingBase living = (EntityLivingBase)entityHit.entity;
                                ++living.field_70720_be;
                                living.field_70172_ad = living.field_70771_an / 2;
                                PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.meleeHitSound, true);
                            }
                            if (!FlansMod.DEBUG) continue;
                            world.func_72838_d((Entity)new EntityDebugDot(world, new Vector3f(data.lastMeleeDownPositions[k].x + dPos.x * entityHit.intersectTime, data.lastMeleeDownPositions[k].y + dPos.y * entityHit.intersectTime, data.lastMeleeDownPositions[k].z + dPos.z * entityHit.intersectTime), 1000, 1.0f, 0.0f, 0.0f));
                        }
                    }
                    data.lastMeleeDownPositions[k] = nextPosInWorldCoords;
                }
                ++data.meleeProgressDown;
                if (data.meleeProgressDown == data.meleeDownLength) {
                    data.meleeDownLength = 0;
                    data.meleeProgressDown = 0;
                }
            } else if (data.meleeLeftLength > 0 && this.type.meleeLeftPath.size() > 0 && player.field_71071_by.func_70448_g() == itemstack && this.type.meleeLeft && data.meleeProgressLeft != data.meleeLeftLength) {
                for (int k = 0; k < this.type.meleeDamagePoints.size(); ++k) {
                    Vector3f dPos;
                    meleeDamagePoint = this.type.meleeLeftDamagePoints.get(k);
                    nextPos = this.type.meleeLeftPath.get((data.meleeProgressLeft + 1) % this.type.meleeLeftPath.size());
                    nextAngles = this.type.meleeLeftPathAngles.get((data.meleeProgressLeft + 1) % this.type.meleeLeftPathAngles.size());
                    RotatedAxes nextAxes = new RotatedAxes().rotateGlobalRoll(-nextAngles.x).rotateGlobalPitch(-nextAngles.z).rotateGlobalYaw(-nextAngles.y);
                    Vector3f nextPosInGunCoords = nextAxes.findLocalVectorGlobally(meleeDamagePoint);
                    Vector3f.add(nextPos, nextPosInGunCoords, nextPosInGunCoords);
                    Vector3f.add(new Vector3f(0.0f, 0.0f, 0.0f), nextPosInGunCoords, nextPosInGunCoords);
                    nextPosInPlayerCoords = new RotatedAxes(player.field_70177_z + 90.0f, player.field_70125_A, 0.0f).findLocalVectorGlobally(nextPosInGunCoords);
                    if (!FlansMod.proxy.isThePlayer(player)) {
                        nextPosInPlayerCoords.y += 1.6f;
                    }
                    nextPosInWorldCoords = new Vector3f(player.field_70165_t + (double)nextPosInPlayerCoords.x, player.field_70163_u + (double)nextPosInPlayerCoords.y, player.field_70161_v + (double)nextPosInPlayerCoords.z);
                    Vector3f vector3f = dPos = data.lastMeleeLeftPositions[k] == null ? new Vector3f() : Vector3f.sub(nextPosInWorldCoords, data.lastMeleeLeftPositions[k], null);
                    if (player.field_70170_p.field_72995_K && FlansMod.DEBUG) {
                        player.field_70170_p.func_72838_d((Entity)new EntityDebugVector(player.field_70170_p, data.lastMeleeLeftPositions[k], dPos, 200, 1.0f, 0.0f, 0.0f));
                    }
                    hits = new ArrayList();
                    for (int j = 0; j < world.field_72996_f.size(); ++j) {
                        MovingObjectPosition mop;
                        Object obj = world.field_72996_f.get(j);
                        if (obj instanceof EntityPlayer) {
                            MovingObjectPosition mop3;
                            EntityPlayer otherPlayer = (EntityPlayer)obj;
                            PlayerData otherData = PlayerHandler.getPlayerData(otherPlayer);
                            boolean shouldDoNormalHitDetect = false;
                            if (otherPlayer == player) continue;
                            if (otherData != null) {
                                PlayerSnapshot snapshot;
                                int snapshotToTry;
                                if (otherPlayer.field_70128_L || otherData.team == Team.spectators) continue;
                                int n = snapshotToTry = player instanceof EntityPlayerMP ? ((EntityPlayerMP)player).field_71138_i / 50 : 0;
                                if (snapshotToTry >= otherData.snapshots.length) {
                                    snapshotToTry = otherData.snapshots.length - 1;
                                }
                                if ((snapshot = otherData.snapshots[snapshotToTry]) == null) {
                                    snapshot = otherData.snapshots[0];
                                }
                                if (snapshot == null) {
                                    shouldDoNormalHitDetect = true;
                                } else {
                                    ArrayList<BulletHit> playerHits = snapshot.raytrace(data.lastMeleeLeftPositions[k] == null ? nextPosInWorldCoords : data.lastMeleeLeftPositions[k], dPos);
                                    hits.addAll(playerHits);
                                }
                            }
                            if (otherData != null && !shouldDoNormalHitDetect) continue;
                            MovingObjectPosition movingObjectPosition = mop3 = data.lastMeleeLeftPositions[k] == null ? player.field_70121_D.func_72327_a(nextPosInWorldCoords.toVec3(), Vec3.func_72443_a((double)0.0, (double)0.0, (double)0.0)) : player.field_70121_D.func_72327_a(data.lastMeleeLeftPositions[k].toVec3(), nextPosInWorldCoords.toVec3());
                            if (mop3 == null) continue;
                            Vector3f hitPoint = new Vector3f(mop3.field_72307_f.field_72450_a - (double)data.lastMeleeLeftPositions[k].x, mop3.field_72307_f.field_72448_b - (double)data.lastMeleeLeftPositions[k].y, mop3.field_72307_f.field_72449_c - (double)data.lastMeleeLeftPositions[k].z);
                            float hitLambda = 1.0f;
                            if (dPos.x != 0.0f) {
                                hitLambda = hitPoint.x / dPos.x;
                            } else if (dPos.y != 0.0f) {
                                hitLambda = hitPoint.y / dPos.y;
                            } else if (dPos.z != 0.0f) {
                                hitLambda = hitPoint.z / dPos.z;
                            }
                            if (hitLambda < 0.0f) {
                                hitLambda = -hitLambda;
                            }
                            hits.add(new PlayerBulletHit(new PlayerHitbox(otherPlayer, new RotatedAxes(), new Vector3f(), new Vector3f(), new Vector3f(), EnumHitboxType.BODY), hitLambda));
                            continue;
                        }
                        Entity entity = (Entity)obj;
                        if (entity == player || entity.field_70128_L || !(entity instanceof EntityLivingBase) && !(entity instanceof EntityAAGun) || (mop = entity.field_70121_D.func_72327_a(data.lastMeleeLeftPositions[k].toVec3(), nextPosInWorldCoords.toVec3())) == null) continue;
                        Vector3f hitPoint = new Vector3f(mop.field_72307_f.field_72450_a - (double)data.lastMeleeLeftPositions[k].x, mop.field_72307_f.field_72448_b - (double)data.lastMeleeLeftPositions[k].y, mop.field_72307_f.field_72449_c - (double)data.lastMeleeLeftPositions[k].z);
                        float hitLambda = 1.0f;
                        if (dPos.x != 0.0f) {
                            hitLambda = hitPoint.x / dPos.x;
                        } else if (dPos.y != 0.0f) {
                            hitLambda = hitPoint.y / dPos.y;
                        } else if (dPos.z != 0.0f) {
                            hitLambda = hitPoint.z / dPos.z;
                        }
                        if (hitLambda < 0.0f) {
                            hitLambda = -hitLambda;
                        }
                        hits.add(new EntityHit(entity, hitLambda));
                    }
                    if (!hits.isEmpty()) {
                        Collections.sort(hits);
                        float swingDistance = dPos.length();
                        for (BulletHit bulletHit : hits) {
                            if (bulletHit instanceof PlayerBulletHit) {
                                PlayerBulletHit playerHit = (PlayerBulletHit)bulletHit;
                                float damageMultiplier = 1.0f;
                                switch (playerHit.hitbox.type) {
                                    case LEFTITEM: 
                                    case RIGHTITEM: {
                                        PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                        data.meleeLeftLength = 0;
                                        data.meleeProgressLeft = 0;
                                        return;
                                    }
                                    case NAPE: {
                                        ItemStack stack;
                                        int n;
                                        damageMultiplier = 2.0f;
                                        for (n = 0; n < 5; ++n) {
                                            stack = playerHit.hitbox.player.func_71124_b(n);
                                            if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour) || !(((ItemTeamArmour)stack.func_77973_b()).type.bodyArmor > this.type.swordArmorPen)) continue;
                                            PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                            data.meleeLeftLength = 0;
                                            data.meleeProgressLeft = 0;
                                            return;
                                        }
                                        break;
                                    }
                                    case RIGHTARM: 
                                    case LEFTARM: {
                                        ItemStack stack;
                                        int n;
                                        damageMultiplier = 0.6f;
                                        for (n = 0; n < 5; ++n) {
                                            stack = playerHit.hitbox.player.func_71124_b(n);
                                            if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour) || !(((ItemTeamArmour)stack.func_77973_b()).type.armArmor > this.type.swordArmorPen)) continue;
                                            PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                            data.meleeLeftLength = 0;
                                            data.meleeProgressLeft = 0;
                                            return;
                                        }
                                        break;
                                    }
                                    case BODY: {
                                        ItemStack stack;
                                        int n;
                                        for (n = 0; n < 5; ++n) {
                                            stack = playerHit.hitbox.player.func_71124_b(n);
                                            if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour) || !(((ItemTeamArmour)stack.func_77973_b()).type.bodyArmor > this.type.swordArmorPen)) continue;
                                            PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                            data.meleeLeftLength = 0;
                                            data.meleeProgressLeft = 0;
                                            return;
                                        }
                                        break;
                                    }
                                }
                                if (playerHit.hitbox.player.func_70097_a(this.getMeleeDamage(player), swingDistance * this.type.meleeDamage)) {
                                    PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.meleeHitSound, true);
                                    ++playerHit.hitbox.player.field_70720_be;
                                    playerHit.hitbox.player.field_70172_ad = playerHit.hitbox.player.field_70771_an / 2;
                                    sliceCrossHair = true;
                                }
                                if (!FlansMod.DEBUG) continue;
                                world.func_72838_d((Entity)new EntityDebugDot(world, new Vector3f(data.lastMeleeLeftPositions[k].x + dPos.x * playerHit.intersectTime, data.lastMeleeLeftPositions[k].y + dPos.y * playerHit.intersectTime, data.lastMeleeLeftPositions[k].z + dPos.z * playerHit.intersectTime), 1000, 1.0f, 0.0f, 0.0f));
                                continue;
                            }
                            if (!(bulletHit instanceof EntityHit)) continue;
                            EntityHit entityHit = (EntityHit)bulletHit;
                            if (entityHit.entity.func_70097_a(DamageSource.func_76365_a((EntityPlayer)player), swingDistance * this.type.meleeDamage) && entityHit.entity instanceof EntityLivingBase) {
                                EntityLivingBase living = (EntityLivingBase)entityHit.entity;
                                PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.meleeHitSound, true);
                                ++living.field_70720_be;
                                living.field_70172_ad = living.field_70771_an / 2;
                            }
                            if (!FlansMod.DEBUG) continue;
                            world.func_72838_d((Entity)new EntityDebugDot(world, new Vector3f(data.lastMeleeLeftPositions[k].x + dPos.x * entityHit.intersectTime, data.lastMeleeLeftPositions[k].y + dPos.y * entityHit.intersectTime, data.lastMeleeLeftPositions[k].z + dPos.z * entityHit.intersectTime), 1000, 1.0f, 0.0f, 0.0f));
                        }
                    }
                    data.lastMeleeLeftPositions[k] = nextPosInWorldCoords;
                }
                ++data.meleeProgressLeft;
                if (data.meleeProgressLeft == data.meleeLeftLength) {
                    data.meleeLeftLength = 0;
                    data.meleeProgressLeft = 0;
                }
            } else if (data.meleeRightLength > 0 && this.type.meleeRightPath.size() > 0 && player.field_71071_by.func_70448_g() == itemstack && this.type.meleeRight && data.meleeProgressRight != data.meleeRightLength) {
                for (int k = 0; k < this.type.meleeRightDamagePoints.size(); ++k) {
                    Vector3f dPos;
                    meleeDamagePoint = this.type.meleeRightDamagePoints.get(k);
                    nextPos = this.type.meleeRightPath.get((data.meleeProgressRight + 1) % this.type.meleeRightPath.size());
                    nextAngles = this.type.meleeRightPathAngles.get((data.meleeProgressRight + 1) % this.type.meleeRightPathAngles.size());
                    RotatedAxes nextAxes = new RotatedAxes().rotateGlobalRoll(-nextAngles.x).rotateGlobalPitch(-nextAngles.z).rotateGlobalYaw(-nextAngles.y);
                    Vector3f nextPosInGunCoords = nextAxes.findLocalVectorGlobally(meleeDamagePoint);
                    Vector3f.add(nextPos, nextPosInGunCoords, nextPosInGunCoords);
                    Vector3f.add(new Vector3f(0.0f, 0.0f, 0.0f), nextPosInGunCoords, nextPosInGunCoords);
                    nextPosInPlayerCoords = new RotatedAxes(player.field_70177_z + 90.0f, player.field_70125_A, 0.0f).findLocalVectorGlobally(nextPosInGunCoords);
                    if (!FlansMod.proxy.isThePlayer(player)) {
                        nextPosInPlayerCoords.y += 1.6f;
                    }
                    nextPosInWorldCoords = new Vector3f(player.field_70165_t + (double)nextPosInPlayerCoords.x, player.field_70163_u + (double)nextPosInPlayerCoords.y, player.field_70161_v + (double)nextPosInPlayerCoords.z);
                    Vector3f vector3f = dPos = data.lastMeleeRightPositions[k] == null ? new Vector3f() : Vector3f.sub(nextPosInWorldCoords, data.lastMeleeRightPositions[k], null);
                    if (player.field_70170_p.field_72995_K && FlansMod.DEBUG) {
                        player.field_70170_p.func_72838_d((Entity)new EntityDebugVector(player.field_70170_p, data.lastMeleeRightPositions[k], dPos, 200, 1.0f, 0.0f, 0.0f));
                    }
                    hits = new ArrayList();
                    for (int j = 0; j < world.field_72996_f.size(); ++j) {
                        MovingObjectPosition mop;
                        Object obj = world.field_72996_f.get(j);
                        if (obj instanceof EntityPlayer) {
                            MovingObjectPosition mop4;
                            EntityPlayer otherPlayer = (EntityPlayer)obj;
                            PlayerData otherData = PlayerHandler.getPlayerData(otherPlayer);
                            boolean shouldDoNormalHitDetect = false;
                            if (otherPlayer == player) continue;
                            if (otherData != null) {
                                PlayerSnapshot snapshot;
                                int snapshotToTry;
                                if (otherPlayer.field_70128_L || otherData.team == Team.spectators) continue;
                                int n = snapshotToTry = player instanceof EntityPlayerMP ? ((EntityPlayerMP)player).field_71138_i / 50 : 0;
                                if (snapshotToTry >= otherData.snapshots.length) {
                                    snapshotToTry = otherData.snapshots.length - 1;
                                }
                                if ((snapshot = otherData.snapshots[snapshotToTry]) == null) {
                                    snapshot = otherData.snapshots[0];
                                }
                                if (snapshot == null) {
                                    shouldDoNormalHitDetect = true;
                                } else {
                                    ArrayList<BulletHit> playerHits = snapshot.raytrace(data.lastMeleeRightPositions[k] == null ? nextPosInWorldCoords : data.lastMeleeRightPositions[k], dPos);
                                    hits.addAll(playerHits);
                                }
                            }
                            if (otherData != null && !shouldDoNormalHitDetect) continue;
                            MovingObjectPosition movingObjectPosition = mop4 = data.lastMeleeRightPositions[k] == null ? player.field_70121_D.func_72327_a(nextPosInWorldCoords.toVec3(), Vec3.func_72443_a((double)0.0, (double)0.0, (double)0.0)) : player.field_70121_D.func_72327_a(data.lastMeleeRightPositions[k].toVec3(), nextPosInWorldCoords.toVec3());
                            if (mop4 == null) continue;
                            Vector3f hitPoint = new Vector3f(mop4.field_72307_f.field_72450_a - (double)data.lastMeleeRightPositions[k].x, mop4.field_72307_f.field_72448_b - (double)data.lastMeleeRightPositions[k].y, mop4.field_72307_f.field_72449_c - (double)data.lastMeleeRightPositions[k].z);
                            float hitLambda = 1.0f;
                            if (dPos.x != 0.0f) {
                                hitLambda = hitPoint.x / dPos.x;
                            } else if (dPos.y != 0.0f) {
                                hitLambda = hitPoint.y / dPos.y;
                            } else if (dPos.z != 0.0f) {
                                hitLambda = hitPoint.z / dPos.z;
                            }
                            if (hitLambda < 0.0f) {
                                hitLambda = -hitLambda;
                            }
                            hits.add(new PlayerBulletHit(new PlayerHitbox(otherPlayer, new RotatedAxes(), new Vector3f(), new Vector3f(), new Vector3f(), EnumHitboxType.BODY), hitLambda));
                            continue;
                        }
                        Entity entity = (Entity)obj;
                        if (entity == player || entity.field_70128_L || !(entity instanceof EntityLivingBase) && !(entity instanceof EntityAAGun) || (mop = entity.field_70121_D.func_72327_a(data.lastMeleeRightPositions[k].toVec3(), nextPosInWorldCoords.toVec3())) == null) continue;
                        Vector3f hitPoint = new Vector3f(mop.field_72307_f.field_72450_a - (double)data.lastMeleeRightPositions[k].x, mop.field_72307_f.field_72448_b - (double)data.lastMeleeRightPositions[k].y, mop.field_72307_f.field_72449_c - (double)data.lastMeleeRightPositions[k].z);
                        float hitLambda = 1.0f;
                        if (dPos.x != 0.0f) {
                            hitLambda = hitPoint.x / dPos.x;
                        } else if (dPos.y != 0.0f) {
                            hitLambda = hitPoint.y / dPos.y;
                        } else if (dPos.z != 0.0f) {
                            hitLambda = hitPoint.z / dPos.z;
                        }
                        if (hitLambda < 0.0f) {
                            hitLambda = -hitLambda;
                        }
                        hits.add(new EntityHit(entity, hitLambda));
                    }
                    if (!hits.isEmpty()) {
                        Collections.sort(hits);
                        float swingDistance = dPos.length();
                        for (BulletHit bulletHit : hits) {
                            if (bulletHit instanceof PlayerBulletHit) {
                                PlayerBulletHit playerHit = (PlayerBulletHit)bulletHit;
                                float damageMultiplier = 1.0f;
                                switch (playerHit.hitbox.type) {
                                    case LEFTITEM: 
                                    case RIGHTITEM: {
                                        PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                        data.meleeRightLength = 0;
                                        data.meleeProgressRight = 0;
                                        return;
                                    }
                                    case NAPE: {
                                        ItemStack stack;
                                        int n;
                                        damageMultiplier = 2.0f;
                                        for (n = 0; n < 5; ++n) {
                                            stack = playerHit.hitbox.player.func_71124_b(n);
                                            if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour) || !(((ItemTeamArmour)stack.func_77973_b()).type.bodyArmor > this.type.swordArmorPen)) continue;
                                            PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                            data.meleeLeftLength = 0;
                                            data.meleeProgressLeft = 0;
                                            return;
                                        }
                                        break;
                                    }
                                    case RIGHTARM: 
                                    case LEFTARM: {
                                        ItemStack stack;
                                        int n;
                                        damageMultiplier = 0.6f;
                                        for (n = 0; n < 5; ++n) {
                                            stack = playerHit.hitbox.player.func_71124_b(n);
                                            if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour) || !(((ItemTeamArmour)stack.func_77973_b()).type.armArmor > this.type.swordArmorPen)) continue;
                                            PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                            data.meleeLeftLength = 0;
                                            data.meleeProgressLeft = 0;
                                            return;
                                        }
                                        break;
                                    }
                                    case BODY: {
                                        ItemStack stack;
                                        int n;
                                        for (n = 0; n < 5; ++n) {
                                            stack = playerHit.hitbox.player.func_71124_b(n);
                                            if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour) || !(((ItemTeamArmour)stack.func_77973_b()).type.bodyArmor > this.type.swordArmorPen)) continue;
                                            PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                            data.meleeLeftLength = 0;
                                            data.meleeProgressLeft = 0;
                                            return;
                                        }
                                        break;
                                    }
                                }
                                if (playerHit.hitbox.player.func_70097_a(this.getMeleeDamage(player), swingDistance * this.type.meleeDamage)) {
                                    PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.meleeHitSound, true);
                                    ++playerHit.hitbox.player.field_70720_be;
                                    playerHit.hitbox.player.field_70172_ad = playerHit.hitbox.player.field_70771_an / 2;
                                    sliceCrossHair = true;
                                }
                                if (!FlansMod.DEBUG) continue;
                                world.func_72838_d((Entity)new EntityDebugDot(world, new Vector3f(data.lastMeleeRightPositions[k].x + dPos.x * playerHit.intersectTime, data.lastMeleeRightPositions[k].y + dPos.y * playerHit.intersectTime, data.lastMeleeRightPositions[k].z + dPos.z * playerHit.intersectTime), 1000, 1.0f, 0.0f, 0.0f));
                                continue;
                            }
                            if (!(bulletHit instanceof EntityHit)) continue;
                            EntityHit entityHit = (EntityHit)bulletHit;
                            if (entityHit.entity.func_70097_a(DamageSource.func_76365_a((EntityPlayer)player), swingDistance * this.type.meleeDamage) && entityHit.entity instanceof EntityLivingBase) {
                                EntityLivingBase living = (EntityLivingBase)entityHit.entity;
                                PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.meleeHitSound, true);
                                ++living.field_70720_be;
                                living.field_70172_ad = living.field_70771_an / 2;
                            }
                            if (!FlansMod.DEBUG) continue;
                            world.func_72838_d((Entity)new EntityDebugDot(world, new Vector3f(data.lastMeleeRightPositions[k].x + dPos.x * entityHit.intersectTime, data.lastMeleeRightPositions[k].y + dPos.y * entityHit.intersectTime, data.lastMeleeRightPositions[k].z + dPos.z * entityHit.intersectTime), 1000, 1.0f, 0.0f, 0.0f));
                        }
                    }
                    data.lastMeleeRightPositions[k] = nextPosInWorldCoords;
                }
                ++data.meleeProgressRight;
                if (data.meleeProgressRight == data.meleeRightLength) {
                    data.meleeRightLength = 0;
                    data.meleeProgressRight = 0;
                }
            } else if (data.meleeLength > 0 && this.type.meleePath.size() > 0 && player.field_71071_by.func_70448_g() == itemstack) {
                for (int k = 0; k < this.type.meleeDamagePoints.size(); ++k) {
                    Vector3f dPos;
                    meleeDamagePoint = this.type.meleeDamagePoints.get(k);
                    nextPos = this.type.meleePath.get((data.meleeProgress + 1) % this.type.meleePath.size());
                    nextAngles = this.type.meleePathAngles.get((data.meleeProgress + 1) % this.type.meleePathAngles.size());
                    RotatedAxes nextAxes = new RotatedAxes().rotateGlobalRoll(-nextAngles.x).rotateGlobalPitch(-nextAngles.z).rotateGlobalYaw(-nextAngles.y);
                    Vector3f nextPosInGunCoords = nextAxes.findLocalVectorGlobally(meleeDamagePoint);
                    Vector3f.add(nextPos, nextPosInGunCoords, nextPosInGunCoords);
                    Vector3f.add(new Vector3f(0.0f, 0.0f, 0.0f), nextPosInGunCoords, nextPosInGunCoords);
                    nextPosInPlayerCoords = new RotatedAxes(player.field_70177_z + 90.0f, player.field_70125_A, 0.0f).findLocalVectorGlobally(nextPosInGunCoords);
                    if (!FlansMod.proxy.isThePlayer(player)) {
                        nextPosInPlayerCoords.y += 1.6f;
                    }
                    nextPosInWorldCoords = new Vector3f(player.field_70165_t + (double)nextPosInPlayerCoords.x, player.field_70163_u + (double)nextPosInPlayerCoords.y, player.field_70161_v + (double)nextPosInPlayerCoords.z);
                    Vector3f vector3f = dPos = data.lastMeleePositions[k] == null ? new Vector3f() : Vector3f.sub(nextPosInWorldCoords, data.lastMeleePositions[k], null);
                    if (player.field_70170_p.field_72995_K && FlansMod.DEBUG) {
                        player.field_70170_p.func_72838_d((Entity)new EntityDebugVector(player.field_70170_p, data.lastMeleePositions[k], dPos, 200, 1.0f, 0.0f, 0.0f));
                    }
                    hits = new ArrayList<BulletHit>();
                    for (int j = 0; j < world.field_72996_f.size(); ++j) {
                        MovingObjectPosition mop;
                        Object obj = world.field_72996_f.get(j);
                        if (obj instanceof EntityPlayer) {
                            MovingObjectPosition mop5;
                            EntityPlayer otherPlayer = (EntityPlayer)obj;
                            PlayerData otherData = PlayerHandler.getPlayerData(otherPlayer);
                            boolean shouldDoNormalHitDetect = false;
                            if (otherPlayer == player) continue;
                            if (otherData != null) {
                                PlayerSnapshot snapshot;
                                int snapshotToTry;
                                if (otherPlayer.field_70128_L || otherData.team == Team.spectators) continue;
                                int n = snapshotToTry = player instanceof EntityPlayerMP ? ((EntityPlayerMP)player).field_71138_i / 50 : 0;
                                if (snapshotToTry >= otherData.snapshots.length) {
                                    snapshotToTry = otherData.snapshots.length - 1;
                                }
                                if ((snapshot = otherData.snapshots[snapshotToTry]) == null) {
                                    snapshot = otherData.snapshots[0];
                                }
                                if (snapshot == null) {
                                    shouldDoNormalHitDetect = true;
                                } else {
                                    ArrayList<BulletHit> playerHits = snapshot.raytrace(data.lastMeleePositions[k] == null ? nextPosInWorldCoords : data.lastMeleePositions[k], dPos);
                                    hits.addAll(playerHits);
                                }
                            }
                            if (otherData != null && !shouldDoNormalHitDetect) continue;
                            MovingObjectPosition movingObjectPosition = mop5 = data.lastMeleePositions[k] == null ? player.field_70121_D.func_72327_a(nextPosInWorldCoords.toVec3(), Vec3.func_72443_a((double)0.0, (double)0.0, (double)0.0)) : player.field_70121_D.func_72327_a(data.lastMeleePositions[k].toVec3(), nextPosInWorldCoords.toVec3());
                            if (mop5 == null) continue;
                            Vector3f hitPoint = new Vector3f(mop5.field_72307_f.field_72450_a - (double)data.lastMeleePositions[k].x, mop5.field_72307_f.field_72448_b - (double)data.lastMeleePositions[k].y, mop5.field_72307_f.field_72449_c - (double)data.lastMeleePositions[k].z);
                            float hitLambda = 1.0f;
                            if (dPos.x != 0.0f) {
                                hitLambda = hitPoint.x / dPos.x;
                            } else if (dPos.y != 0.0f) {
                                hitLambda = hitPoint.y / dPos.y;
                            } else if (dPos.z != 0.0f) {
                                hitLambda = hitPoint.z / dPos.z;
                            }
                            if (hitLambda < 0.0f) {
                                hitLambda = -hitLambda;
                            }
                            hits.add(new PlayerBulletHit(new PlayerHitbox(otherPlayer, new RotatedAxes(), new Vector3f(), new Vector3f(), new Vector3f(), EnumHitboxType.BODY), hitLambda));
                            continue;
                        }
                        Entity entity = (Entity)obj;
                        if (entity == player || entity.field_70128_L || !(entity instanceof EntityLivingBase) && !(entity instanceof EntityAAGun) || (mop = entity.field_70121_D.func_72327_a(data.lastMeleePositions[k].toVec3(), nextPosInWorldCoords.toVec3())) == null) continue;
                        Vector3f hitPoint = new Vector3f(mop.field_72307_f.field_72450_a - (double)data.lastMeleePositions[k].x, mop.field_72307_f.field_72448_b - (double)data.lastMeleePositions[k].y, mop.field_72307_f.field_72449_c - (double)data.lastMeleePositions[k].z);
                        float hitLambda = 1.0f;
                        if (dPos.x != 0.0f) {
                            hitLambda = hitPoint.x / dPos.x;
                        } else if (dPos.y != 0.0f) {
                            hitLambda = hitPoint.y / dPos.y;
                        } else if (dPos.z != 0.0f) {
                            hitLambda = hitPoint.z / dPos.z;
                        }
                        if (hitLambda < 0.0f) {
                            hitLambda = -hitLambda;
                        }
                        hits.add(new EntityHit(entity, hitLambda));
                    }
                    if (!hits.isEmpty()) {
                        Collections.sort(hits);
                        float swingDistance = dPos.length();
                        for (BulletHit bulletHit : hits) {
                            if (bulletHit instanceof PlayerBulletHit) {
                                PlayerBulletHit playerHit = (PlayerBulletHit)bulletHit;
                                float damageMultiplier = 1.0f;
                                switch (playerHit.hitbox.type) {
                                    case LEFTITEM: 
                                    case RIGHTITEM: {
                                        PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                        data.meleeLength = 0;
                                        data.meleeProgress = 0;
                                        return;
                                    }
                                    case NAPE: {
                                        ItemStack stack;
                                        int n;
                                        damageMultiplier = 2.0f;
                                        for (n = 0; n < 5; ++n) {
                                            stack = playerHit.hitbox.player.func_71124_b(n);
                                            if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour) || !(((ItemTeamArmour)stack.func_77973_b()).type.bodyArmor > this.type.swordArmorPen)) continue;
                                            PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                            data.meleeLeftLength = 0;
                                            data.meleeProgressLeft = 0;
                                            return;
                                        }
                                        break;
                                    }
                                    case RIGHTARM: 
                                    case LEFTARM: {
                                        ItemStack stack;
                                        int n;
                                        damageMultiplier = 0.6f;
                                        for (n = 0; n < 5; ++n) {
                                            stack = playerHit.hitbox.player.func_71124_b(n);
                                            if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour) || !(((ItemTeamArmour)stack.func_77973_b()).type.armArmor > this.type.swordArmorPen)) continue;
                                            PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                            data.meleeLeftLength = 0;
                                            data.meleeProgressLeft = 0;
                                            return;
                                        }
                                        break;
                                    }
                                    case BODY: {
                                        ItemStack stack;
                                        int n;
                                        for (n = 0; n < 5; ++n) {
                                            stack = playerHit.hitbox.player.func_71124_b(n);
                                            if (stack == null || !(stack.func_77973_b() instanceof ItemTeamArmour) || !(((ItemTeamArmour)stack.func_77973_b()).type.bodyArmor > this.type.swordArmorPen)) continue;
                                            PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.ShieldHitSound, true);
                                            data.meleeLeftLength = 0;
                                            data.meleeProgressLeft = 0;
                                            return;
                                        }
                                        break;
                                    }
                                }
                                if (playerHit.hitbox.player.func_70097_a(this.getMeleeDamage(player), swingDistance * this.type.meleeDamage)) {
                                    PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.meleeHitSound, true);
                                    ++playerHit.hitbox.player.field_70720_be;
                                    playerHit.hitbox.player.field_70172_ad = playerHit.hitbox.player.field_70771_an / 2;
                                    sliceCrossHair = true;
                                }
                                if (!FlansMod.DEBUG) continue;
                                world.func_72838_d((Entity)new EntityDebugDot(world, new Vector3f(data.lastMeleePositions[k].x + dPos.x * playerHit.intersectTime, data.lastMeleePositions[k].y + dPos.y * playerHit.intersectTime, data.lastMeleePositions[k].z + dPos.z * playerHit.intersectTime), 1000, 1.0f, 0.0f, 0.0f));
                                continue;
                            }
                            if (!(bulletHit instanceof EntityHit)) continue;
                            EntityHit entityHit = (EntityHit)bulletHit;
                            if (entityHit.entity.func_70097_a(DamageSource.func_76365_a((EntityPlayer)player), swingDistance * this.type.meleeDamage) && entityHit.entity instanceof EntityLivingBase) {
                                EntityLivingBase living = (EntityLivingBase)entityHit.entity;
                                PacketPlaySound.sendSoundPacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.type.meleeSoundRange, player.field_71093_bK, this.type.meleeHitSound, true);
                                ++living.field_70720_be;
                                living.field_70172_ad = living.field_70771_an / 2;
                            }
                            if (!FlansMod.DEBUG) continue;
                            world.func_72838_d((Entity)new EntityDebugDot(world, new Vector3f(data.lastMeleePositions[k].x + dPos.x * entityHit.intersectTime, data.lastMeleePositions[k].y + dPos.y * entityHit.intersectTime, data.lastMeleePositions[k].z + dPos.z * entityHit.intersectTime), 1000, 1.0f, 0.0f, 0.0f));
                        }
                    }
                    data.lastMeleePositions[k] = nextPosInWorldCoords;
                }
                ++data.meleeProgress;
                if (data.meleeProgress == data.meleeLength) {
                    data.meleeLength = 0;
                    data.meleeProgress = 0;
                }
            }
        }
    }

    public DamageSource getMeleeDamage(EntityPlayer attacker) {
        return new EntityDamageSourceFlans(this.type.shortName, (Entity)attacker, attacker, this.type, false, true);
    }

    @SideOnly(value=Side.CLIENT)
    void updateClientAutomaticTrigger(EntityPlayer player, ItemStack stack, boolean held, boolean previousHeld) {
        EnumFireMode mode = this.type.getFireMode(stack);
        if (!(this.type.shootMelee || mode != EnumFireMode.FULLAUTO && mode != EnumFireMode.MINIGUN || held == previousHeld)) {
            this.sendGunFirePacket(player, false, held, false);
        }
    }

    @SideOnly(value=Side.CLIENT)
    protected void sendGunFirePacket(EntityPlayer player, boolean left, boolean held, boolean aimOnly) {
        if (held && !aimOnly) {
            FlansMod.getPacketHandler().sendToServer((Packet)new C09PacketHeldItemChange(player.field_71071_by.field_70461_c));
        }
        PacketGunFire packet = new PacketGunFire(player, left, held, aimOnly);
        if (held && !aimOnly) {
            if (nextClientShotSequence <= 0) {
                nextClientShotSequence = 1;
            }
            packet.shotSequence = nextClientShotSequence++;
            packet.clientShotTimeMs = System.currentTimeMillis();
            ItemGun.pendingClientShotSequence[left ? 1 : 0] = packet.shotSequence;
            ClientShotPrediction.recordSent(packet.shotSequence);
        } else if (!held) {
            ItemGun.pendingClientShotSequence[left ? 1 : 0] = 0;
        }
        FlansMod.getPacketHandler().sendToServer(packet);
    }

    public void onMouseHeld(ItemStack stack, World world, EntityPlayerMP player, boolean left, boolean isShooting) {
        PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)player);
        if (data != null && data.shootClickDelay == 0) {
            if (player.field_70154_o instanceof EntitySeat && !((EntitySeat)player.field_70154_o).seatInfo.canSmallArms) {
                return;
            }
            if (left && data.offHandGunSlot != 0) {
                ItemStack offHandGunStack = player.field_71071_by.func_70301_a(data.offHandGunSlot - 1);
                GunType gunType = ((ItemGun)offHandGunStack.func_77973_b()).type;
                boolean startedShooting = isShooting && !data.isShootingLeft;
                data.isShootingLeft = isShooting;
                if (startedShooting && gunType.getFireMode(offHandGunStack) == EnumFireMode.FULLAUTO && !this.type.labigunDelay && !gunType.labigunDelay) {
                    player.field_71071_by.func_70299_a(data.offHandGunSlot - 1, this.tryToShoot(offHandGunStack, gunType, world, player, true));
                }
                if (gunType.getFireMode(offHandGunStack) == EnumFireMode.SEMIAUTO && isShooting) {
                    data.isShootingLeft = false;
                    player.field_71071_by.func_70299_a(data.offHandGunSlot - 1, this.tryToShoot(offHandGunStack, gunType, world, player, true));
                }
                if (gunType.getFireMode(offHandGunStack) == EnumFireMode.BURST && isShooting && data.burstRoundsRemainingLeft == 0) {
                    data.isShootingLeft = false;
                    data.burstRoundsRemainingLeft = gunType.numBurstRounds;
                    player.field_71071_by.func_70299_a(data.offHandGunSlot - 1, this.tryToShoot(offHandGunStack, gunType, world, player, true));
                }
            } else {
                boolean startedShooting = isShooting && !data.isShootingRight;
                data.isShootingRight = isShooting;
                if (startedShooting && this.type.getFireMode(stack) == EnumFireMode.FULLAUTO && !this.type.labigunDelay) {
                    player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, this.tryToShoot(stack, this.type, world, player, false));
                }
                if (this.type.getFireMode(stack) == EnumFireMode.SEMIAUTO && isShooting) {
                    data.isShootingRight = false;
                    player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, this.tryToShoot(stack, this.type, world, player, false));
                }
                if (this.type.getFireMode(stack) == EnumFireMode.BURST && isShooting && data.burstRoundsRemainingRight == 0) {
                    data.isShootingRight = false;
                    data.burstRoundsRemainingRight = this.type.numBurstRounds;
                    player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, this.tryToShoot(stack, this.type, world, player, false));
                }
            }
            if (this.type.useLoopingSounds && isShooting) {
                data.shouldPlayWarmupSound = true;
            }
            if (this.type.labigunDelay) {
                data.isShootingRight = true;
                System.out.println("it should be fuckign working");
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    public ItemStack tryToShoot(ItemStack gunStack, GunType gunType, World world, EntityPlayerMP entityplayer, boolean left) {
        block33: {
            ItemGun.sprinting = entityplayer.func_70051_ag();
            if (this.type.deployable) {
                return gunStack;
            }
            data = PlayerHandler.getPlayerData((EntityPlayer)entityplayer);
            if (!(left != false && this.type.shootMelee == false && data.shootTimeLeft <= 0.0f || left == false && this.type.shootMelee == false && data.shootTimeRight <= 0.0f || left != false && this.type.shootMelee != false && data.stabTimeLeft <= 0.0f || left == false && this.type.shootMelee != false && data.stabTimeRight <= 0.0f || left == false && this.type.sidearm != false && data.stabTimeRight <= 0.0f) && (left || !this.type.sidearm || !(data.stabTimeRight <= 0.0f))) break block33;
            bulletStack = null;
            for (bulletID = 0; bulletID < gunType.getNumAmmoItemsInGun(gunStack); ++bulletID) {
                checkingStack = this.getBulletItemStack(gunStack, bulletID);
                if (checkingStack == null || checkingStack.func_77973_b() == null || checkingStack.func_77960_j() >= checkingStack.func_77958_k()) continue;
                bulletStack = checkingStack;
                break;
            }
            if (gunType.hipFireWhileSprinting != 2 && gunType.hipFireWhileSprinting != 0) ** GOTO lbl-1000
            if (GunType.isBayonetMode(gunType, gunStack)) lbl-1000:
            // 2 sources

            {
                v0 = true;
            } else {
                v0 = canActuallyHipFire = false;
            }
            if (bulletStack == null) {
                maxAmmo = this.type.getNumAmmoItemsInGun(gunStack);
                singlesReload = maxAmmo > 1;
                empty = true;
                if (singlesReload) {
                    reloadCount = 0;
                    for (i = 0; i < this.type.getNumAmmoItemsInGun(gunStack); ++i) {
                        oldBulletStack = ((ItemGun)gunStack.func_77973_b()).getBulletItemStack(gunStack, i);
                        if (oldBulletStack != null && oldBulletStack.func_77958_k() - oldBulletStack.func_77960_j() == 0) {
                            ++reloadCount;
                            empty = false;
                            continue;
                        }
                        if (oldBulletStack != null) continue;
                        ++reloadCount;
                    }
                } else {
                    reloadCount = 1;
                }
                loopReload = false;
                loopAmmoCount = 1;
                magCapacityForLoop = 1;
                if (!singlesReload && this.type.shouldUseStagedReload(gunStack, empty)) {
                    loopReload = true;
                    loaded = ((ItemGun)gunStack.func_77973_b()).getBulletItemStack(gunStack, 0);
                    if (loaded != null) {
                        roundsInGun = loaded.func_77958_k() - loaded.func_77960_j();
                        magCapacity = loaded.func_77958_k();
                        magCapacityForLoop = Math.max(1, magCapacity);
                        missing = magCapacity - roundsInGun;
                        loopAmmoCount = Math.max(1, missing);
                    } else {
                        defaultAmmo = this.type.getDefaultAmmoForMode(gunStack);
                        if (defaultAmmo != null && defaultAmmo.item != null) {
                            magCapacityForLoop = magCapacity = Math.max(1, defaultAmmo.item.func_77612_l());
                            loopAmmoCount = magCapacity;
                        } else {
                            loopAmmoCount = 1;
                            magCapacityForLoop = 1;
                        }
                    }
                }
                if (this.reload(gunStack, gunType, world, (EntityPlayer)entityplayer, false, left, false, false, reloadTime = loopReload != false && this.type.hasForceStagedReloadAttachment(gunStack) != false && this.type.getSecondaryFire(gunStack) == false ? this.type.getStagedReloadTime(gunStack) / (float)magCapacityForLoop * (float)loopAmmoCount : (empty != false || this.type.getSecondaryFire(gunStack) != false ? (singlesReload != false ? this.type.getEmptyReloadTime(gunStack) / (float)maxAmmo * (float)reloadCount * this.pouchMultiplier + 1.0f : this.type.getEmptyReloadTime(gunStack)) : (loopReload != false ? this.type.getStagedReloadTime(gunStack) / (float)magCapacityForLoop * (float)loopAmmoCount : this.type.getTacticalReloadTime(gunStack) / (float)maxAmmo * (float)reloadCount)), true)) {
                    if (!this.type.shootMelee) {
                        data.shootTimeRight += reloadTime;
                        data.shootTimeLeft += reloadTime;
                        if (this.type.sidearm || this.type.getSecondaryFire(gunStack)) {
                            data.stabTimeRight = data.stabTimeLeft = (float)((int)(gunType.getReloadTime(gunStack) * this.pouchMultiplier) + 1);
                        }
                    }
                    if (left) {
                        data.reloadingLeft = true;
                        data.burstRoundsRemainingLeft = 0;
                    } else {
                        data.reloadingRight = true;
                        data.burstRoundsRemainingRight = 0;
                    }
                    FlansMod.getPacketHandler().sendTo(new PacketReload(left, reloadCount, (int)reloadTime, singlesReload, loopReload, loopAmmoCount, false, false), entityplayer);
                    soundToPlay = null;
                    grip = gunType.getGrip(gunStack);
                    if (gunType.getSecondaryFire(gunStack) && grip != null && grip.secondaryReloadSound != null) {
                        soundToPlay = grip.secondaryReloadSound;
                    } else if (!loopReload && empty && gunType.reloadSoundOnEmpty != null) {
                        soundToPlay = gunType.reloadSoundOnEmpty;
                    } else if (gunType.reloadSound != null) {
                        soundToPlay = gunType.reloadSound;
                    }
                    if (soundToPlay != null) {
                        PacketPlaySound.sendSoundPacket(entityplayer.field_70165_t, entityplayer.field_70163_u, entityplayer.field_70161_v, this.type.reloadSoundRange, entityplayer.field_71093_bK, soundToPlay, false, false, 0, entityplayer.func_70005_c_());
                    }
                } else if (gunType.clickSoundOnEmpty != null && this.canClick) {
                    PacketPlaySound.sendSoundPacket(entityplayer.field_70165_t, entityplayer.field_70163_u, entityplayer.field_70161_v, this.type.reloadSoundRange, entityplayer.field_71093_bK, gunType.clickSoundOnEmpty, false);
                }
            } else if (bulletStack != null && bulletStack.func_77973_b() instanceof ItemShootable && (ItemGun.sprinting && !left && data != null && data.isScopedWith((EntityPlayer)entityplayer, gunStack) || !ItemGun.sprinting || canActuallyHipFire) && !(entityplayer.field_70154_o instanceof EntitySeat)) {
                this.shoot(gunStack, gunType, world, bulletStack, (EntityPlayer)entityplayer, left);
                this.canClick = true;
                bulletStack.func_77964_b(bulletStack.func_77960_j() + 1);
                this.setBulletItemStack(gunStack, bulletStack, bulletID);
                if (gunType.getFireMode(gunStack) == EnumFireMode.BURST) {
                    if (left && data.burstRoundsRemainingLeft > 0) {
                        --data.burstRoundsRemainingLeft;
                    }
                    if (!left && data.burstRoundsRemainingRight > 0) {
                        --data.burstRoundsRemainingRight;
                    }
                }
                if (gunType.consumeGunUponUse && bulletStack.func_77960_j() == bulletStack.func_77958_k()) {
                    return null;
                }
            }
        }
        return gunStack;
    }

    public boolean reload(ItemStack gunStack, GunType gunType, World world, EntityPlayer player, boolean forceReload, boolean left, boolean combineAmmoOnReload, boolean ammoToUpperInventory, float reloadTime, boolean onlyCheckIfPlayerCanReload) {
        return this.reload(gunStack, gunType, world, (Entity)player, (IInventory)player.field_71071_by, player.field_71075_bZ.field_75098_d, forceReload, combineAmmoOnReload, ammoToUpperInventory, reloadTime, onlyCheckIfPlayerCanReload);
    }

    public boolean reload(ItemStack gunStack, GunType gunType, World world, Entity entity, IInventory inventory, boolean creative, boolean forceReload, boolean combineAmmoOnReload, boolean ammoToUpperInventory, float reloadTime, boolean onlyCheckIfPlayerCanReload) {
        int j;
        boolean bestSlotIsPreferred;
        int bulletsInBestSlot;
        int bestSlot;
        boolean reloadedSomething = false;
        if (gunType.ammo.isEmpty()) {
            return false;
        }
        if (creative) {
            ShootableType ammo = this.type.getDefaultAmmoForMode(gunStack);
            String preferredAmmoShortname = ((ItemGun)gunStack.func_77973_b()).getPreferredAmmoStack(gunStack);
            for (int i = 0; i < gunType.getNumAmmoItemsInGun(gunStack); ++i) {
                if (ammo == null) continue;
                bestSlot = -1;
                bulletsInBestSlot = 0;
                bestSlotIsPreferred = false;
                for (j = 0; j < inventory.func_70302_i_(); ++j) {
                    ItemStack item = inventory.func_70301_a(j);
                    if (item == null || !(item.func_77973_b() instanceof ItemShootable) || !gunType.isAmmo(((ItemShootable)item.func_77973_b()).type, gunStack)) continue;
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
                if (bestSlot != -1) continue;
                ItemStack stackToLoad = new ItemStack(ammo.item);
                stackToLoad.field_77994_a = 1;
                this.setBulletItemStack(gunStack, stackToLoad, i);
                if (ammo instanceof BulletType) {
                    int ammoModel = ((BulletType)ammo).getAmmoModelTypeForGun(gunType.shortName);
                    ItemGun.setCachedAmmoModel(gunStack, ammoModel);
                }
                reloadedSomething = true;
            }
        }
        if (gunType.deployable) {
            return false;
        }
        if (forceReload && !gunType.canForceReload) {
            return false;
        }
        String preferredAmmoShortname = ((ItemGun)gunStack.func_77973_b()).getPreferredAmmoStack(gunStack);
        for (int i = 0; i < gunType.getNumAmmoItemsInGun(gunStack); ++i) {
            ItemStack bulletStack;
            block21: {
                block20: {
                    bulletStack = this.getBulletItemStack(gunStack, i);
                    if (bulletStack != null && bulletStack.func_77960_j() != bulletStack.func_77958_k() && !forceReload) continue;
                    if (this.type.shootMelee) break block20;
                    if (!GunType.isBayonetMode(gunType, gunStack)) break block21;
                }
                ShootableType ammo = this.type.getDefaultAmmoForMode(gunStack);
                ItemStack stackToLoad = new ItemStack(ammo.item);
                stackToLoad.field_77994_a = 1;
                this.setBulletItemStack(gunStack, stackToLoad, i);
                reloadedSomething = true;
            }
            bestSlot = -1;
            bulletsInBestSlot = 0;
            bestSlotIsPreferred = false;
            for (j = 0; j < inventory.func_70302_i_(); ++j) {
                ItemStack item = inventory.func_70301_a(j);
                if (item == null || !(item.func_77973_b() instanceof ItemShootable) || !gunType.isAmmo(((ItemShootable)item.func_77973_b()).type, gunStack)) continue;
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
            if (bestSlot == -1) continue;
            boolean isPlayer = entity instanceof EntityPlayer;
            if (isPlayer && onlyCheckIfPlayerCanReload) {
                EntityPlayer player = (EntityPlayer)entity;
                PlayerHandler.getPlayerData(player).queueReload(gunStack, player.field_71071_by.field_70461_c, reloadTime, world, entity, inventory, creative, forceReload, combineAmmoOnReload, ammoToUpperInventory);
                return true;
            }
            ItemStack newBulletStack = inventory.func_70301_a(bestSlot);
            ShootableType newBulletType = ((ItemShootable)newBulletStack.func_77973_b()).type;
            if (bulletStack != null && bulletStack.func_77973_b() instanceof ItemShootable && ((ItemShootable)bulletStack.func_77973_b()).type.dropItemOnReload != null && !creative && bulletStack.func_77960_j() == bulletStack.func_77958_k()) {
                ItemGun.dropItem(world, entity, ((ItemShootable)bulletStack.func_77973_b()).type.dropItemOnReload);
            }
            if (bulletStack != null && bulletStack.func_77960_j() < bulletStack.func_77958_k() && !InventoryHelper.addItemStackToInventory(inventory, bulletStack, creative, combineAmmoOnReload, ammoToUpperInventory)) {
                entity.func_70099_a(bulletStack, 0.5f);
            }
            this.bulletDamageInfo = newBulletType.damageVsLiving;
            ItemStack stackToLoad = newBulletStack.func_77946_l();
            stackToLoad.field_77994_a = 1;
            this.setBulletItemStack(gunStack, stackToLoad, i);
            if (newBulletType instanceof BulletType) {
                int ammoModel = ((BulletType)newBulletType).getAmmoModelTypeForGun(gunType.shortName);
                ItemGun.setCachedAmmoModel(gunStack, ammoModel);
            }
            if (!creative) {
                --newBulletStack.field_77994_a;
            }
            if (newBulletStack.field_77994_a <= 0) {
                newBulletStack = null;
            }
            inventory.func_70299_a(bestSlot, newBulletStack);
            reloadedSomething = true;
        }
        return reloadedSomething;
    }

    public static void dropItem(World world, Entity entity, String itemName) {
        if (itemName != null) {
            int damage = 0;
            if (itemName.contains(".")) {
                damage = Integer.parseInt(itemName.split("\\.")[1]);
                itemName = itemName.split("\\.")[0];
            }
            ItemStack dropStack = InfoType.getRecipeElement(itemName, damage);
            entity.func_70099_a(dropStack, 0.5f);
        }
    }

    public static BulletType getLoadedBulletType(GunType gunType, ItemStack gunStack) {
        if (gunType == null || gunStack == null) {
            return null;
        }
        if (!(gunStack.func_77973_b() instanceof ItemGun)) {
            return null;
        }
        ItemGun gunItem = (ItemGun)gunStack.func_77973_b();
        int slots = gunType.getNumAmmoItemsInGun(gunStack);
        for (int i = 0; i < slots; ++i) {
            ItemStack ammoStack = gunItem.getBulletItemStack(gunStack, i);
            if (ammoStack == null || !(ammoStack.func_77973_b() instanceof ItemShootable) || ammoStack.func_77960_j() >= ammoStack.func_77958_k()) continue;
            ShootableType st = ((ItemShootable)ammoStack.func_77973_b()).type;
            if (st instanceof BulletType) {
                return (BulletType)st;
            }
            return null;
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void shoot(ItemStack stack, GunType gunType, World world, ItemStack bulletStack, EntityPlayer entityPlayer, boolean left) {
        PlayerData data;
        AttachmentType barrel;
        int playerSoundDelay;
        ShootableType bullet = ((ItemShootable)bulletStack.func_77973_b()).type;
        boolean lastBullet = false;
        this.bulletDamageInfo = bullet.damageVsLiving;
        ItemStack[] bulletStacks = new ItemStack[this.type.getNumAmmoItemsInGun(stack)];
        for (int i = 0; i < this.type.getNumAmmoItemsInGun(stack); ++i) {
            bulletStacks[i] = ((ItemGun)stack.func_77973_b()).getBulletItemStack(stack, i);
            if (bulletStacks[i] == null || !(bulletStacks[i].func_77973_b() instanceof ItemBullet) || bulletStacks[i].func_77958_k() - bulletStacks[i].func_77960_j() != 1) continue;
            lastBullet = true;
        }
        PlayerData playerData = PlayerHandler.getPlayerData(entityPlayer);
        int n = playerData == null ? 0 : (playerSoundDelay = left ? playerData.shootSoundDelayLeft : playerData.shootSoundDelayRight);
        if (playerSoundDelay <= 0 && gunType.shootSound != null) {
            barrel = gunType.getBarrel(stack);
            AttachmentType grip = gunType.getGrip(stack);
            boolean silenced = barrel != null && barrel.silencer && !gunType.getSecondaryFire(stack);
            String soundToPlay = null;
            if (gunType.getSecondaryFire(stack) && grip != null && grip.secondaryShootSound != null) {
                soundToPlay = grip.secondaryShootSound;
            } else if (lastBullet && gunType.lastShootSound != null) {
                soundToPlay = gunType.lastShootSound;
            } else if (silenced && gunType.suppressedShootSound != null) {
                soundToPlay = gunType.suppressedShootSound;
            } else if (gunType.shootSound != null) {
                soundToPlay = gunType.shootSound;
            }
            if (soundToPlay != null) {
                PacketPlaySound soundPacket = new PacketPlaySound(entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v, soundToPlay, gunType.distortSound, silenced, 250.0f);
                FlansMod.packetHandler.sendToAllAroundExcept(soundPacket, (EntityPlayerMP)entityPlayer, entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v, this.type.gunSoundRange, entityPlayer.field_71093_bK);
                if (playerData != null) {
                    if (left) {
                        playerData.shootSoundDelayLeft = gunType.shootSoundLength;
                    } else {
                        playerData.shootSoundDelayRight = gunType.shootSoundLength;
                    }
                }
            }
            if (this.type.distantShootSound != null) {
                FlansMod.packetHandler.sendToDonut(new PacketPlaySound(entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v, this.type.distantShootSound, 250.0f), entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v, this.type.gunSoundRange, this.type.distantSoundRange, entityPlayer.field_71093_bK);
            }
        }
        if ((barrel = gunType.getBarrel(stack)) == null || !barrel.disableMuzzleFlash) {
            PacketMuzzleFlash p = new PacketMuzzleFlash((EntityLivingBase)entityPlayer, false);
            FlansMod.packetHandler.sendToAllAroundExcept(p, (EntityPlayerMP)entityPlayer, entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v, 250.0f, entityPlayer.field_71093_bK);
        }
        if (!world.field_72995_K && bulletStack.func_77973_b() instanceof ItemShootable) {
            ItemShootable itemShootable = (ItemShootable)bulletStack.func_77973_b();
            ShootableType shootableType = itemShootable.type;
            boolean useAlternateBulletModel = shootableType instanceof BulletType && ((BulletType)shootableType).shouldUseAlternateModel(bulletStack.func_77960_j());
            int numBullets = -1;
            float spread = -1.0f;
            if (shootableType instanceof BulletType) {
                if (gunType.allowNumBulletsByBulletType) {
                    numBullets = ((BulletType)shootableType).numBullets;
                }
                if (gunType.allowSpreadByBullet) {
                    spread = ((BulletType)shootableType).bulletSpread;
                }
            }
            if (numBullets <= 0) {
                numBullets = gunType.getNumBullets(stack);
            }
            if (spread <= 0.0f) {
                float result = gunType.getSpread(stack, entityPlayer.func_70093_af(), entityPlayer.func_70051_ag());
                spread = !left && playerData != null && playerData.isScopedWith(entityPlayer, stack) ? result * gunType.adsSpreadModifier : result;
            }
            float shotDamage = gunType.getDamage(stack);
            float shotSpeed = gunType.getBulletSpeed(stack);
            Vec3 muzzleLook = null;
            double muzzleParticleX = 0.0;
            double muzzleParticleY = 0.0;
            double muzzleParticleZ = 0.0;
            if (this.type.muzzleParticleHave && !this.type.getSecondaryFire(stack)) {
                muzzleLook = entityPlayer.func_70040_Z();
                muzzleParticleX = entityPlayer.field_70165_t + muzzleLook.field_72450_a * (double)this.type.muzzleOffset;
                muzzleParticleY = entityPlayer.field_70163_u + muzzleLook.field_72448_b * (double)this.type.muzzleOffset;
                muzzleParticleZ = entityPlayer.field_70161_v + muzzleLook.field_72449_c * (double)this.type.muzzleOffset;
            }
            for (int k = 0; k < numBullets; ++k) {
                EntityShootable shootable;
                float previousYaw = entityPlayer.field_70177_z;
                float previousPitch = entityPlayer.field_70125_A;
                try {
                    if (playerData != null && playerData.gunFireState.hasAim(left, entityPlayer.field_70173_aa, stack)) {
                        entityPlayer.field_70177_z = playerData.gunFireState.yaw(left);
                        entityPlayer.field_70125_A = playerData.gunFireState.pitch(left);
                    }
                    shootable = itemShootable.getEntity(world, (EntityLivingBase)entityPlayer, spread, shotDamage, shotSpeed, numBullets > 1, bulletStack.func_77960_j(), gunType, gunType.Xoffset, gunType.Yoffset, gunType.Zoffset);
                }
                finally {
                    entityPlayer.field_70177_z = previousYaw;
                    entityPlayer.field_70125_A = previousPitch;
                }
                if (shootable instanceof EntityBullet) {
                    EntityBullet entityBullet = (EntityBullet)shootable;
                    entityBullet.useAlternateModel = useAlternateBulletModel;
                    if (playerData != null && playerData.gunFireState.activeShotSequence() > 0) {
                        entityBullet.shotSequence = playerData.gunFireState.activeShotSequence();
                        entityBullet.shotReceiptNanos = playerData.gunFireState.activeReceiptNanos();
                    }
                    if (playerData != null && entityBullet.canInheritShooterMotion() && playerData.gunFireState.hasMotion(entityPlayer.field_70173_aa, entityPlayer.func_145782_y(), entityPlayer.field_71093_bK, entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v, entityPlayer.field_70154_o != null)) {
                        shootable.field_70159_w += playerData.gunFireState.velocityX();
                        shootable.field_70179_y += playerData.gunFireState.velocityZ();
                    }
                    entityBullet.catchUpNetworkDelay(playerData == null ? 0 : playerData.gunFireState.activeCatchUpTicks());
                    entityBullet.traceShot(entityBullet.field_70128_L ? "impact_during_catchup" : "spawn_after_catchup");
                }
                if (!shootable.field_70128_L) {
                    world.func_72838_d((Entity)shootable);
                }
                if (muzzleLook == null) continue;
                FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(muzzleParticleX, muzzleParticleY, muzzleParticleZ, this.type.muzzleParticleCount, this.type.muzzleParticle), entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v, 200.0f, entityPlayer.field_71093_bK);
            }
            if (bullet.dropItemOnShoot != null && !entityPlayer.field_71075_bZ.field_75098_d) {
                ItemGun.dropItem(world, (Entity)entityPlayer, bullet.dropItemOnShoot);
            }
            if (gunType.dropItemOnShoot != null) {
                ItemGun.dropItem(world, (Entity)entityPlayer, gunType.dropItemOnShoot);
            }
        }
        if (left) {
            data = PlayerHandler.getPlayerData(entityPlayer);
            float shootDelay = gunType.getShootDelay(stack);
            if (!(this.type.shootMelee && this.type.sidearm && this.type.getSecondaryFire(stack))) {
                data.shootTimeLeft += shootDelay;
            }
            if (this.type.shootMelee || this.type.sidearm || this.type.getSecondaryFire(stack)) {
                data.stabTimeLeft += shootDelay;
            }
        } else {
            data = PlayerHandler.getPlayerData(entityPlayer);
            float shootDelay = gunType.getShootDelay(stack);
            if (!(this.type.shootMelee && this.type.sidearm && this.type.getSecondaryFire(stack))) {
                data.shootTimeRight += shootDelay;
            }
            if (this.type.shootMelee || this.type.sidearm || this.type.getSecondaryFire(stack)) {
                data.stabTimeRight += shootDelay;
            }
        }
        if (gunType.knockback > 0.0f) {
            // empty if block
        }
    }

    public ItemStack func_77659_a(ItemStack itemstack, World world, EntityPlayer entityplayer) {
        PlayerData data = PlayerHandler.getPlayerData(entityplayer);
        if (data.isBlockingLeft < 10 && this.type.canBlock) {
            data.isBlockingLeft = this.type.blockTime;
            PacketPlaySound.sendSoundPacket(entityplayer.field_70165_t, entityplayer.field_70163_u, entityplayer.field_70161_v, 12.0, entityplayer.field_71093_bK, "swordDraw", true);
            entityplayer.func_70690_d(new PotionEffect(Potion.field_76421_d.field_76415_H, this.type.blockTime, 4));
            if (entityplayer.field_70170_p.field_72995_K) {
                GunAnimations animations = FlansModClient.getGunAnimations((EntityLivingBase)entityplayer, false);
                animations.doMeleeLeft(this.type.meleeTime);
            }
        }
        if (data.minigunSpeed < 0 && this.type.labigunDelay) {
            data.minigunSpeed = this.type.minigunStartSpeed;
        }
        if (this.type.deployable) {
            Vec3 lookVec;
            float cosYaw = MathHelper.func_76134_b((float)(-entityplayer.field_70177_z * 0.01745329f - 3.141593f));
            float sinYaw = MathHelper.func_76126_a((float)(-entityplayer.field_70177_z * 0.01745329f - 3.141593f));
            float cosPitch = -MathHelper.func_76134_b((float)(-entityplayer.field_70125_A * 0.01745329f));
            float sinPitch = MathHelper.func_76126_a((float)(-entityplayer.field_70125_A * 0.01745329f));
            double length = 5.0;
            Vec3 posVec = Vec3.func_72443_a((double)entityplayer.field_70165_t, (double)(entityplayer.field_70163_u + 1.62 - (double)entityplayer.field_70129_M), (double)entityplayer.field_70161_v);
            MovingObjectPosition look = world.func_72901_a(posVec, lookVec = posVec.func_72441_c((double)(sinYaw * cosPitch) * length, (double)sinPitch * length, (double)(cosYaw * cosPitch) * length), true);
            if (look != null && look.field_72313_a == MovingObjectPosition.MovingObjectType.BLOCK && look.field_72310_e == 1) {
                int playerDir = MathHelper.func_76128_c((double)((double)(entityplayer.field_70177_z * 4.0f / 360.0f) + 0.5)) & 3;
                int i = look.field_72311_b;
                int j = look.field_72312_c;
                int k = look.field_72309_d;
                if (!world.field_72995_K) {
                    if (world.func_147439_a(i, j, k) == Blocks.field_150433_aE) {
                        --j;
                    }
                    if (!(!ItemGun.isSolid(world, i, j, k) || world.func_147439_a(i, j + 1, k) != Blocks.field_150350_a && world.func_147439_a(i, j + 1, k) != Blocks.field_150433_aE || world.func_147439_a(i + (playerDir == 1 ? 1 : 0) - (playerDir == 3 ? 1 : 0), j + 1, k - (playerDir == 0 ? 1 : 0) + (playerDir == 2 ? 1 : 0)) != Blocks.field_150350_a || world.func_147439_a(i + (playerDir == 1 ? 1 : 0) - (playerDir == 3 ? 1 : 0), j, k - (playerDir == 0 ? 1 : 0) + (playerDir == 2 ? 1 : 0)) != Blocks.field_150350_a && world.func_147439_a(i + (playerDir == 1 ? 1 : 0) - (playerDir == 3 ? 1 : 0), j, k - (playerDir == 0 ? 1 : 0) + (playerDir == 2 ? 1 : 0)) != Blocks.field_150433_aE)) {
                        for (EntityMG mg : EntityMG.mgs) {
                            if (mg.field_70170_p != world || mg.blockX != i || mg.blockY != j + 1 || mg.blockZ != k || mg.field_70128_L) continue;
                            return itemstack;
                        }
                        if (!world.field_72995_K) {
                            world.func_72838_d((Entity)new EntityMG(world, i, j + 1, k, playerDir, this.type));
                        }
                        if (!entityplayer.field_71075_bZ.field_75098_d) {
                            itemstack.field_77994_a = 0;
                        }
                    }
                }
            }
        }
        if (world.field_72995_K) {
            for (int i = 0; i < 3; ++i) {
                Minecraft.func_71410_x().field_71460_t.field_78516_c.func_78441_a();
            }
        }
        return itemstack;
    }

    private static boolean isSolid(World world, int i, int j, int k) {
        Block block = world.func_147439_a(i, j, k);
        return block != null && block.func_149688_o().func_76220_a() && block.func_149662_c();
    }

    public boolean onLeftClickEntity(ItemStack stack, EntityPlayer player, Entity entity) {
        return this.type.secondaryFunction != EnumSecondaryFunction.MELEE && !this.type.shootMelee || this.type.secondaryFunction != EnumSecondaryFunction.MELEE && this.type.meleeDamage == 1.0f || this.type.shootMelee && (double)this.type.meleeDamage == 0.1;
    }

    public boolean func_77662_d() {
        return true;
    }

    public boolean onEntitySwing(EntityLivingBase entityLiving, ItemStack stack) {
        if (this.type.meleeSound != null) {
            PacketPlaySound.sendSoundPacket(entityLiving.field_70165_t, entityLiving.field_70163_u, entityLiving.field_70161_v, this.type.meleeSoundRange, entityLiving.field_71093_bK, this.type.meleeSound, true);
        }
        if (this.type.secondaryFunction == EnumSecondaryFunction.CUSTOM_MELEE && !this.blocking && this.type.meleeLeft && AHeld) {
            if (entityLiving.field_70170_p.field_72995_K && PlayerHandler.getPlayerData((EntityPlayer)((EntityPlayer)entityLiving)).isBlockingLeft <= 0) {
                GunAnimations animations = FlansModClient.getGunAnimations(entityLiving, false);
                animations.doMeleeLeft(this.type.meleeTime);
            }
            if (entityLiving instanceof EntityPlayer && !this.type.shootMelee) {
                PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)entityLiving);
                data.doMeleeLeft((EntityPlayer)entityLiving, this.type.meleeTime, this.type);
            }
        } else if (this.type.secondaryFunction == EnumSecondaryFunction.CUSTOM_MELEE && !this.blocking && this.type.meleeRight && DHeld) {
            if (entityLiving.field_70170_p.field_72995_K && PlayerHandler.getPlayerData((EntityPlayer)((EntityPlayer)entityLiving)).isBlockingLeft <= 0) {
                GunAnimations animations = FlansModClient.getGunAnimations(entityLiving, false);
                animations.doMeleeRight(this.type.meleeTime);
            }
            if (entityLiving instanceof EntityPlayer && !this.type.shootMelee) {
                PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)entityLiving);
                data.doMeleeRight((EntityPlayer)entityLiving, this.type.meleeTime, this.type);
            }
        } else if (this.type.secondaryFunction == EnumSecondaryFunction.CUSTOM_MELEE && !this.blocking && this.type.meleeDown && WHeld) {
            if (entityLiving.field_70170_p.field_72995_K && PlayerHandler.getPlayerData((EntityPlayer)((EntityPlayer)entityLiving)).isBlockingLeft <= 0) {
                GunAnimations animations = FlansModClient.getGunAnimations(entityLiving, false);
                animations.doMeleeDown(this.type.meleeTime);
            }
            if (entityLiving instanceof EntityPlayer && !this.type.shootMelee) {
                PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)entityLiving);
                data.doMeleeDown((EntityPlayer)entityLiving, this.type.meleeTime, this.type);
            }
        } else if (this.type.secondaryFunction == EnumSecondaryFunction.CUSTOM_MELEE && !this.blocking && !this.type.lance || this.type.secondaryFunction == EnumSecondaryFunction.CUSTOM_MELEE && !this.blocking && this.type.lance && WHeld) {
            if (entityLiving.field_70170_p.field_72995_K && PlayerHandler.getPlayerData((EntityPlayer)((EntityPlayer)entityLiving)).isBlockingLeft <= 0) {
                GunAnimations animations = FlansModClient.getGunAnimations(entityLiving, false);
                animations.doMelee(this.type.meleeTime);
            }
            if (entityLiving instanceof EntityPlayer && !this.type.shootMelee) {
                PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)entityLiving);
                data.doMelee((EntityPlayer)entityLiving, this.type.meleeTime, this.type);
            }
        }
        return this.type.secondaryFunction != EnumSecondaryFunction.MELEE;
    }

    public boolean onBlockStartBreak(ItemStack itemstack, int X, int Y, int Z, EntityPlayer player) {
        return true;
    }

    public boolean func_150897_b(Block p_150897_1_) {
        return false;
    }

    @SubscribeEvent
    public void onEventBlockBreak(BlockEvent.BreakEvent event) {
        EntityPlayer player = event.getPlayer();
        if (player != null && player.func_70694_bm() != null && player.func_70694_bm().func_77973_b() instanceof ItemGun) {
            event.setCanceled(true);
        }
    }

    @SideOnly(value=Side.CLIENT)
    public int func_82790_a(ItemStack par1ItemStack, int par2) {
        return this.type.colour;
    }

    public boolean isItemStackDamageable() {
        return true;
    }

    public void func_150895_a(Item item, CreativeTabs tabs, List list) {
        PaintableType type = ((IPaintableItem)item).GetPaintableType();
        if (FlansMod.addAllPaintjobsToCreative) {
            for (Paintjob paintjob : type.paintjobs) {
                ItemGun.addPaintjobToList(item, type, paintjob, list);
            }
        } else {
            ItemGun.addPaintjobToList(item, type, type.defaultPaintjob, list);
        }
    }

    private static void addPaintjobToList(Item item, PaintableType type, Paintjob paintjob, List list) {
        ItemStack paintableStack = new ItemStack(item, 1, paintjob.ID);
        NBTTagCompound tags = new NBTTagCompound();
        paintableStack.func_77982_d(tags);
        list.add(paintableStack);
    }

    @SideOnly(value=Side.CLIENT)
    public void func_94581_a(IIconRegister icon) {
        this.icons = new IIcon[this.type.paintjobs.size()];
        this.defaultIcon = icon.func_94245_a("flansmod:null");
        this.field_77791_bV = icon.func_94245_a("FlansMod:" + this.type.iconPath);
        for (int i = 0; i < this.type.paintjobs.size(); ++i) {
            this.icons[i] = icon.func_94245_a("FlansMod:" + ((Paintjob)this.type.paintjobs.get((int)i)).iconName);
        }
    }

    @SideOnly(value=Side.CLIENT)
    public IIcon func_77650_f(ItemStack stack) {
        try {
            if (stack.func_77960_j() < this.icons.length) {
                return this.icons[stack.func_77960_j()];
            }
            return this.icons[0];
        }
        catch (NullPointerException e) {
            return null;
        }
    }

    public int func_77626_a(ItemStack par1ItemStack) {
        return 100;
    }

    public EnumAction func_77661_b(ItemStack par1ItemStack) {
        if (this.type.shootMelee && !this.type.spear && this.fullHands == 0) {
            return null;
        }
        return this.type != null ? this.type.itemUseAction : EnumAction.bow;
    }

    public Multimap getAttributeModifiers(ItemStack stack) {
        Multimap map = super.getAttributeModifiers(stack);
        map.put((Object)SharedMonsterAttributes.field_111266_c.func_111108_a(), (Object)new AttributeModifier(field_111210_e, "KnockbackResist", (double)this.type.knockbackModifier, 0));
        map.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(field_111210_e, "MovementSpeed", (double)(this.type.getMovementSpeed(stack) - 1.0f), 2));
        if (this.type.secondaryFunction == EnumSecondaryFunction.MELEE) {
            map.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(field_111210_e, "Weapon modifier", (double)this.type.meleeDamage, 0));
        }
        return map;
    }

    public static void clearAmmoKeyAndRefund(GunType type, ItemStack gun, EntityPlayerMP player, String key) {
        if (gun == null || type == null || !gun.func_77942_o()) {
            return;
        }
        if (!gun.func_77978_p().func_74764_b(key)) {
            return;
        }
        NBTTagList list = gun.func_77978_p().func_150295_c(key, 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            ItemStack loaded = ItemStack.func_77949_a((NBTTagCompound)list.func_150305_b(i));
            if (loaded == null) continue;
            list.func_150304_a(i, (NBTBase)new NBTTagCompound());
            if (loaded.func_77960_j() >= loaded.func_77958_k() || player.field_71071_by.func_70441_a(loaded)) continue;
            player.func_71019_a(loaded, false);
        }
        player.field_71069_bz.func_75142_b();
    }

    public static boolean hasUsableAmmoInKey(GunType type, ItemStack gun, String key) {
        if (gun == null || type == null || !gun.func_77942_o()) {
            return false;
        }
        if (!gun.func_77978_p().func_74764_b(key)) {
            return false;
        }
        NBTTagList list = gun.func_77978_p().func_150295_c(key, 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            ItemStack s = ItemStack.func_77949_a((NBTTagCompound)list.func_150305_b(i));
            if (s == null || !(s.func_77973_b() instanceof ItemShootable) || s.func_77960_j() >= s.func_77958_k()) continue;
            return true;
        }
        return false;
    }

    public static float roundFloat(float value, int points) {
        int pow = 10;
        for (int i = 1; i < points; ++i) {
            pow *= 10;
        }
        float result = value * (float)pow;
        return (float)((int)(result - (float)((int)result) >= 0.5f ? result + 1.0f : result)) / (float)pow;
    }

    public static int getCachedAmmoModel(ItemStack gunStack) {
        if (gunStack == null) {
            return 1;
        }
        if (!gunStack.func_77942_o()) {
            return 1;
        }
        return gunStack.func_77978_p().func_74762_e("LastAmmoModelType");
    }

    public static void setCachedAmmoModel(ItemStack gunStack, int type) {
        if (gunStack == null) {
            return;
        }
        if (!gunStack.func_77942_o()) {
            gunStack.func_77982_d(new NBTTagCompound());
        }
        gunStack.func_77978_p().func_74768_a("LastAmmoModelType", type);
    }

    public void setPreferredAmmoStack(ItemStack gun, String ammoName) {
        String s;
        if (!gun.func_77942_o()) {
            gun.field_77990_d = new NBTTagCompound();
        }
        if (!gun.field_77990_d.func_74764_b(s = "preferredAmmo")) {
            gun.field_77990_d.func_74778_a(s, ammoName);
        }
        gun.field_77990_d.func_74778_a(s, ammoName);
    }

    public String getPreferredAmmoStack(ItemStack gun) {
        String s;
        if (!gun.func_77942_o()) {
            gun.field_77990_d = new NBTTagCompound();
        }
        if (!gun.field_77990_d.func_74764_b(s = "preferredAmmo")) {
            this.setPreferredAmmoStack(gun, this.type.ammo.get((int)0).shortName);
        }
        return gun.field_77990_d.func_74779_i(s);
    }

    static {
        crouching = false;
        sprinting = false;
        cringedBlockingCheckerClient = false;
        mounted = false;
        shooting = false;
    }
}

