/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.ByteBufUtils
 *  cpw.mods.fml.common.registry.IEntityAdditionalSpawnData
 *  cpw.mods.fml.relauncher.Side
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.block.Block
 *  net.minecraft.command.IEntitySelector
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.IRangedAttackMob
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIHurtByTarget
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAINearestAttackableTarget
 *  net.minecraft.entity.ai.EntityAIOpenDoor
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.monster.EntityIronGolem
 *  net.minecraft.entity.monster.EntityMob
 *  net.minecraft.entity.monster.EntityZombie
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagInt
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.world.World
 */
package com.flansmod.common.entity;

import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.entity.EntityAIArrowAttackFlan;
import com.flansmod.common.entity.EntityAIFollowOwner;
import com.flansmod.common.entity.FlansBotType;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.ItemShootable;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.network.PacketMuzzleFlash;
import com.flansmod.common.network.PacketParticle;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.paintjob.Paintjob;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.registry.IEntityAdditionalSpawnData;
import cpw.mods.fml.relauncher.Side;
import io.netty.buffer.ByteBuf;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.command.IEntitySelector;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIOpenDoor;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityFlansBot
extends EntityMob
implements IEntityAdditionalSpawnData,
IRangedAttackMob {
    public FlansBotType type;
    public String botType;
    private EntityAIArrowAttackFlan aiArrowAttack = new EntityAIArrowAttackFlan(this, 1.0, 1, 2, 256.0f);
    public ItemStack[] ammoStacks = new ItemStack[2];
    public float shootDelay = 0.0f;
    public float hesitation = 0.0f;
    public float minigunSpeed = 0.0f;
    public int loopedSoundDelay = 0;
    public boolean reloading = false;
    public boolean shouldPlayWarmupSound = true;
    private int soundDelay = 0;
    public boolean isFollowingOwner = false;
    public String ownerName;
    public EntityPlayer master;
    public Team masterTeam;
    public Entity lastTarget = null;

    public EntityFlansBot(World world) {
        super(world);
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIOpenDoor((EntityLiving)this, true));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIWander((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIFollowOwner(this, 1.0, 15.0f, 35.0f));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityIronGolem.class, 0, false));
        this.field_70715_bh.func_75776_a(5, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityZombie.class, 0, false));
        if (world != null && !world.field_72995_K) {
            this.field_70714_bg.func_85156_a((EntityAIBase)this.aiArrowAttack);
            this.field_70714_bg.func_75776_a(3, (EntityAIBase)this.aiArrowAttack);
            this.func_98053_h(this.field_70146_Z.nextFloat() < 0.55f * this.field_70170_p.func_147462_b(this.field_70165_t, this.field_70163_u, this.field_70161_v));
        }
        this.field_70155_l = 200.0;
        for (int i = 0; i < this.field_82174_bp.length; ++i) {
            this.field_82174_bp[i] = 0.5f;
        }
        this.field_82174_bp[0] = 1.0f;
        this.field_70728_aV = 20;
    }

    public EntityFlansBot(World world, FlansBotType type1, double d, double d1, double d2, EntityPlayer player) {
        this(world);
        PlayerData placerData;
        this.type = type1;
        this.func_70107_b(d, d1, d2);
        this.ownerName = player.func_70005_c_();
        this.master = player;
        if (this.master != null && (placerData = PlayerHandler.getPlayerData(this.master, this.field_70170_p.field_72995_K ? Side.CLIENT : Side.SERVER)) != null) {
            this.masterTeam = placerData.team;
        }
        if (!this.type.evil) {
            this.isFollowingOwner = true;
        }
        if (this.type.evil) {
            this.ownerName = "Lucifer";
        }
        this.dressMeUp((EntityLivingBase)this, this.type);
        this.armMe((EntityLivingBase)this, this.type);
        this.initType(type1);
    }

    public void func_70071_h_() {
        EntityPlayer target;
        PlayerData placerData;
        super.func_70071_h_();
        if (this.type == null) {
            FlansMod.log("EntityFlansBot.onUpdate() Error: FlansBotType is null (" + (Object)((Object)this) + ")");
            this.func_70106_y();
            return;
        }
        if (this.shootDelay > 0.0f) {
            this.shootDelay -= 1.0f;
        }
        if (this.hesitation > 0.0f) {
            this.hesitation -= 1.0f;
        }
        if (this.lastTarget != this.func_70638_az()) {
            this.hesitation = 85.0f - 0.25f * this.type.IQlevel;
            this.shootDelay += 50.0f - 0.15f * this.type.IQlevel;
        }
        this.lastTarget = this.func_70638_az();
        if (this.master != null && (placerData = PlayerHandler.getPlayerData(this.master, this.field_70170_p.field_72995_K ? Side.CLIENT : Side.SERVER)) != null && TeamsManager.enabled && this.masterTeam != placerData.team) {
            if (placerData.activeTroops > 0) {
                --placerData.activeTroops;
            }
            this.func_70106_y();
        }
        if (!this.field_70170_p.field_72995_K && this.ownerName != null && this.func_70638_az() instanceof EntityPlayer && this.ownerName.equals((target = (EntityPlayer)this.func_70638_az()).func_70005_c_())) {
            this.func_70624_b(null);
        }
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(80.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.25);
    }

    public void func_82196_d(EntityLivingBase entity, float range) {
        ItemStack stack = this.func_70694_bm();
        if (stack != null && stack.func_77973_b() instanceof ItemGun) {
            ItemGun item = (ItemGun)stack.func_77973_b();
            GunType type = item.type;
            boolean shouldShoot = false;
            switch (type.mode) {
                case MINIGUN: {
                    shouldShoot = this.minigunSpeed >= (float)type.minigunStartSpeed && this.shootDelay <= 0.0f;
                    break;
                }
                case BURST: 
                case FULLAUTO: 
                case SEMIAUTO: {
                    boolean bl = shouldShoot = this.shootDelay <= 0.0f;
                }
            }
            if (type.useLoopingSounds && this.loopedSoundDelay <= 0 && this.minigunSpeed > 0.1f && !this.reloading) {
                this.loopedSoundDelay = this.shouldPlayWarmupSound ? type.warmupSoundLength : type.loopedSoundLength;
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, this.shouldPlayWarmupSound ? type.warmupSound : type.loopedSound, false);
                this.shouldPlayWarmupSound = false;
            }
            if (shouldShoot) {
                int bulletID;
                int damage = 0;
                ItemStack bulletStack = null;
                for (bulletID = 0; bulletID < type.numPrimaryAmmoItems; ++bulletID) {
                    ItemStack checkingStack = item.getBulletItemStack(stack, bulletID);
                    if (checkingStack == null || checkingStack.func_77973_b() == null || checkingStack.func_77960_j() >= checkingStack.func_77958_k()) continue;
                    bulletStack = checkingStack;
                    break;
                }
                if (bulletStack == null) {
                    if (this.reload(stack, type, this.field_70170_p, (Entity)this, false, false)) {
                        this.shootDelay += (float)((int)type.getEmptyReloadTime(stack));
                        this.reloading = true;
                        if (type.reloadSound != null) {
                            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, type.reloadSound, true);
                        }
                    }
                } else if (bulletStack.func_77973_b() instanceof ItemShootable) {
                    this.shoot(stack, type, this.field_70170_p, bulletStack, (Entity)this, false, entity);
                    damage = bulletStack.func_77960_j() + 1;
                    bulletStack.func_77964_b(damage);
                    PacketMuzzleFlash p = new PacketMuzzleFlash((EntityLivingBase)this, false);
                    FlansMod.packetHandler.sendToAllAround(p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0f, this.field_71093_bK);
                    item.setBulletItemStack(stack, bulletStack, bulletID);
                }
                switch (type.mode) {
                    case MINIGUN: 
                    case FULLAUTO: {
                        this.shootDelay += type.getShootDelay(stack);
                        break;
                    }
                    case SEMIAUTO: {
                        this.shootDelay += 2.0f * type.shootDelay;
                        break;
                    }
                    case BURST: {
                        this.shootDelay += damage % 3 == 0 ? 3.0f * this.shootDelay : this.shootDelay;
                    }
                }
            }
        }
    }

    public boolean reload(ItemStack gunStack, GunType gunType, World world, Entity entity, boolean creative, boolean forceReload) {
        ItemGun item = (ItemGun)gunType.item;
        if (gunType.deployable) {
            return false;
        }
        if (forceReload && !gunType.canForceReload) {
            return false;
        }
        boolean reloadedSomething = false;
        for (int i = 0; i < gunType.getNumAmmoItemsInGun(gunStack); ++i) {
            ItemStack bulletStack = item.getBulletItemStack(gunStack, i);
            if (bulletStack != null && bulletStack.func_77960_j() != bulletStack.func_77958_k() && !forceReload) continue;
            int bestSlot = -1;
            int bulletsInBestSlot = 0;
            for (int j = 0; j < this.ammoStacks.length; ++j) {
                int bulletsInThisSlot;
                ItemStack searchingStack = this.ammoStacks[j];
                if (searchingStack == null || !(searchingStack.func_77973_b() instanceof ItemShootable) || !gunType.isAmmo(((ItemShootable)searchingStack.func_77973_b()).type) || (bulletsInThisSlot = searchingStack.func_77958_k() - searchingStack.func_77960_j()) <= bulletsInBestSlot) continue;
                bestSlot = j;
                bulletsInBestSlot = bulletsInThisSlot;
            }
            if (bestSlot == -1) continue;
            ItemStack newBulletStack = this.ammoStacks[bestSlot];
            ShootableType newBulletType = ((ItemShootable)newBulletStack.func_77973_b()).type;
            if (bulletStack != null && bulletStack.func_77973_b() instanceof ItemShootable && ((ItemShootable)bulletStack.func_77973_b()).type.dropItemOnReload != null && !creative) {
                ItemGun.dropItem(world, (Entity)this, ((ItemShootable)bulletStack.func_77973_b()).type.dropItemOnReload);
            }
            ItemStack stackToLoad = newBulletStack.func_77946_l();
            stackToLoad.field_77994_a = 1;
            item.setBulletItemStack(gunStack, stackToLoad, i);
            if (newBulletStack.field_77994_a <= 0) {
                newBulletStack = null;
            }
            this.ammoStacks[bestSlot] = newBulletStack;
            reloadedSomething = true;
        }
        return reloadedSomething;
    }

    private void shoot(ItemStack stack, GunType gunType, World world, ItemStack bulletStack, Entity entity, boolean left, EntityLivingBase target) {
        ItemGun item = (ItemGun)gunType.item;
        ShootableType bullet = ((ItemShootable)bulletStack.func_77973_b()).type;
        if (this.soundDelay <= 0 && gunType.shootSound != null) {
            AttachmentType barrel = gunType.getBarrel(stack);
            boolean silenced = barrel != null && barrel.silencer;
            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, gunType.gunSoundRange, this.field_71093_bK, gunType.shootSound, gunType.distortSound, silenced);
            this.soundDelay = gunType.shootSoundLength;
        }
        if (!world.field_72995_K) {
            float inaccuracy = 3.0f - 0.01f * this.type.IQlevel + 0.1f * this.hesitation;
            for (int k = 0; k < gunType.numBullets; ++k) {
                Vector3f origin = new Vector3f(this.field_70165_t, this.field_70163_u + (double)this.func_70047_e(), this.field_70161_v);
                Vector3f direction = new Vector3f(target.field_70165_t - this.field_70165_t, target.field_70163_u + (double)target.func_70047_e() - (this.field_70163_u + (double)this.func_70047_e()), target.field_70161_v - this.field_70161_v).normalise(null);
                Vector3f.add(direction, new Vector3f(this.field_70146_Z.nextFloat() * direction.x * inaccuracy, this.field_70146_Z.nextFloat() * direction.y * inaccuracy, this.field_70146_Z.nextFloat() * direction.z * inaccuracy), direction);
                this.field_70170_p.func_72838_d((Entity)((ItemShootable)bulletStack.func_77973_b()).getEntity(this.field_70170_p, origin, direction, (EntityLivingBase)this, gunType.getSpread(stack, false, false) / 2.0f, gunType.getDamage(stack), gunType.getBulletSpeed(stack), bulletStack.func_77960_j(), (InfoType)bullet));
            }
            if (bullet.dropItemOnShoot != null) {
                ItemGun.dropItem(world, (Entity)this, bullet.dropItemOnShoot);
            }
            if (gunType.dropItemOnShoot != null) {
                ItemGun.dropItem(world, (Entity)this, gunType.dropItemOnShoot);
            }
        }
        this.shootDelay = gunType.getShootDelay(stack);
    }

    protected boolean func_70692_ba() {
        return false;
    }

    protected boolean func_70814_o() {
        return true;
    }

    public boolean func_70650_aV() {
        return true;
    }

    public boolean func_70601_bi() {
        return true;
    }

    protected void func_70628_a(boolean p_70628_1_, int p_70628_2_) {
        int i;
        PlayerData placerData = PlayerHandler.getPlayerData(this.master, this.field_70170_p.field_72995_K ? Side.CLIENT : Side.SERVER);
        if (placerData != null && placerData.activeTroops > 0) {
            --placerData.activeTroops;
        }
        for (i = 0; i < 2; ++i) {
            if (this.ammoStacks[i] == null || TeamsManager.instance.currentRound != null) continue;
            this.field_70170_p.func_72838_d((Entity)new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.ammoStacks[i]));
        }
        if (this.field_70146_Z.nextBoolean() && TeamsManager.instance.currentRound != null) {
            this.field_70170_p.func_72838_d((Entity)new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.getSurvivorJournal(this.field_70146_Z)));
        }
        for (i = 0; i < 5; ++i) {
            FlansMod.proxy.spawnParticle("flansmod.groundBlood", this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0);
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.groundBlood", this.field_70165_t, this.field_70163_u, this.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), this.field_70165_t, this.field_70163_u, this.field_70161_v, 255.0f, this.field_71093_bK);
        }
        int random = 0;
        random = new Random().nextInt(11);
        String sound = "";
        sound = "death" + random;
        if (this != null) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketPlaySound(this.field_70165_t, this.field_70163_u, this.field_70161_v, sound, false, false, 0, 10.0f, ""), this.field_70165_t, this.field_70163_u, this.field_70161_v, 10.0f, this.field_71093_bK);
            FlansMod.getPacketHandler().sendToAllAround(new PacketPlaySound(this.field_70165_t, this.field_70163_u, this.field_70161_v, sound, false, false, 0, 25.0f, ""), this.field_70165_t, this.field_70163_u, this.field_70161_v, 25.0f, this.field_71093_bK);
        }
    }

    public void initType(FlansBotType type) {
        this.setupAttackAILogic(type);
        this.equipGunFromBotType();
    }

    public void equipGunFromBotType() {
        if (this.type == null || this.type.gun == null) {
            return;
        }
        ItemStack baseGun = this.type.gun;
        if (!(baseGun.func_77973_b() instanceof ItemGun)) {
            return;
        }
        GunType gun = ((ItemGun)baseGun.func_77973_b()).type;
        ItemStack gunStack = this.loadAndPaintGun(gun, this.field_70170_p.field_73012_v);
        this.func_70062_b(0, gunStack);
        this.ammoStacks = new ItemStack[5];
        if (gun.ammo != null && gun.ammo.size() > 0) {
            int numAmmo = this.field_70170_p.field_73012_v.nextInt(4) + 2;
            for (int i = 0; i < numAmmo && i < this.ammoStacks.length; ++i) {
                ShootableType ammoType = gun.ammo.get(this.field_70170_p.field_73012_v.nextInt(gun.ammo.size()));
                this.ammoStacks[i] = new ItemStack(ammoType.item);
            }
        }
    }

    public ItemStack loadAndPaintGun(GunType gun, Random rand) {
        Paintjob paintjob = (Paintjob)gun.paintjobs.get(rand.nextInt(gun.paintjobs.size()));
        ItemStack stack = new ItemStack(gun.item, 1, paintjob.ID);
        NBTTagCompound tags = new NBTTagCompound();
        if (gun.ammo.size() > 0) {
            NBTTagList ammoTagsList = new NBTTagList();
            for (int i = 0; i < gun.getNumAmmoItemsInGun(stack); ++i) {
                NBTTagCompound ammoTag = new NBTTagCompound();
                ShootableType ammoType = gun.ammo.get(rand.nextInt(gun.ammo.size()));
                ItemStack ammoStack = new ItemStack(ammoType.item);
                if (ammoStack == null || ammoType == null || ammoTag == null) continue;
                ammoStack.func_77964_b(rand.nextInt(ammoType.roundsPerItem));
                ammoStack.func_77955_b(ammoTag);
                ammoTagsList.func_74742_a((NBTBase)ammoTag);
            }
            tags.func_74782_a("ammo", (NBTBase)ammoTagsList);
        }
        stack.func_77982_d(tags);
        return stack;
    }

    public void setupAttackAILogic(final FlansBotType type) {
        this.field_70715_bh.func_75776_a(4, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityLivingBase.class, 0, true, false, new IEntitySelector(){

            public boolean func_82704_a(Entity entity) {
                if (entity == EntityFlansBot.this) {
                    return false;
                }
                if (!type.evil && entity instanceof EntityPlayer && EntityFlansBot.this.ownerName != null) {
                    String name = ((EntityPlayer)entity).func_70005_c_();
                    if (TeamsManager.enabled && TeamsManager.getInstance().currentRound != null && EntityFlansBot.this.master != null) {
                        PlayerData placerData = PlayerHandler.getPlayerData(EntityFlansBot.this.master, EntityFlansBot.this.field_70170_p.field_72995_K ? Side.CLIENT : Side.SERVER);
                        PlayerData candidateData = PlayerHandler.getPlayerData((EntityPlayer)entity, EntityFlansBot.this.field_70170_p.field_72995_K ? Side.CLIENT : Side.SERVER);
                        if (candidateData.team == Team.spectators || candidateData.team == null) {
                            return false;
                        }
                        if (!TeamsManager.getInstance().currentRound.gametype.playerCanAttack((EntityPlayerMP)EntityFlansBot.this.master, placerData.team, (EntityPlayerMP)entity, candidateData.team)) {
                            return false;
                        }
                    }
                    if (EntityFlansBot.this.ownerName.equals(name)) {
                        return false;
                    }
                }
                if (entity instanceof EntityFlansBot) {
                    EntityFlansBot other = (EntityFlansBot)entity;
                    if (type == null || other.type == null) {
                        return false;
                    }
                    if (other.type.shortName.equals(type.shortName)) {
                        return false;
                    }
                    if (EntityFlansBot.this.ownerName != null && EntityFlansBot.this.ownerName.equals(other.ownerName) && !type.evil) {
                        return false;
                    }
                    return !type.evil || !other.type.evil;
                }
                return entity instanceof EntityPlayer;
            }
        }));
    }

    public void dressMeUp(EntityLivingBase entity, FlansBotType type) {
        if (type.hat != null) {
            entity.func_70062_b(1, type.hat.func_77946_l());
        }
        if (type.chest != null) {
            entity.func_70062_b(2, type.chest.func_77946_l());
        }
        if (type.legs != null) {
            entity.func_70062_b(3, type.legs.func_77946_l());
        }
        if (type.shoes != null) {
            entity.func_70062_b(4, type.shoes.func_77946_l());
        }
    }

    public void armMe(EntityLivingBase entity, FlansBotType type) {
        int random = this.field_70146_Z.nextInt(9);
        String Chosen = null;
        Chosen = random == 8 && type.SuperRareGun != null ? type.SuperRareGun : (random > 5 && type.RareGun != null ? type.RareGun : type.CommonGun);
        if (Chosen.equals("None") || Chosen == null) {
            return;
        }
        for (Item item : FlansMod.gunItems) {
            GunType gunType = ((ItemGun)item).type;
            if (gunType == null || !gunType.shortName.equals(Chosen)) continue;
            type.gun = new ItemStack(item);
        }
    }

    public ItemStack getSurvivorJournal(Random rand) {
        ItemStack stack = new ItemStack(Items.field_151164_bB);
        switch (rand.nextInt(1)) {
            case 0: {
                stack.func_77983_a("author", (NBTBase)new NBTTagString("jamioFlan"));
            }
        }
        NBTTagList pages = new NBTTagList();
        if (!this.type.evil) {
            switch (rand.nextInt(8)) {
                case 0: {
                    stack.func_77983_a("title", (NBTBase)new NBTTagString("Help me!"));
                    pages.func_74742_a((NBTBase)new NBTTagString("I have no food. My squad leader has no food. Our APC was destroyed. Why did this have to happen?"));
                    break;
                }
                case 1: {
                    stack.func_77983_a("title", (NBTBase)new NBTTagString("Conscription"));
                    pages.func_74742_a((NBTBase)new NBTTagString("It's amazing how fast your world can be torn down around you. Just three days ago, I was happily trading emeralds at the village market. Now all that is gone ever since I was kidnapped into the recruiter van. I don't know how long I'll last, or how long I'll stay sane..."));
                    break;
                }
                case 2: {
                    stack.func_77983_a("title", (NBTBase)new NBTTagString("Day 5"));
                    pages.func_74742_a((NBTBase)new NBTTagString("We found a player base today! At the bottom of a village well. We drank and bathed and filled our bottles and left. But watch out, it seems it was built by the Voltz empi- *bloodstains*"));
                    break;
                }
                case 3: {
                    stack.func_77983_a("title", (NBTBase)new NBTTagString("Day 7"));
                    pages.func_74742_a((NBTBase)new NBTTagString("The player got my brother! Just after we left the base, I think the username was... Walter... Also, I think the water may have been contaminated. I've been sweating an awful lot, and it's not just the heat."));
                    break;
                }
                case 4: {
                    stack.func_77983_a("title", (NBTBase)new NBTTagString("Day 10"));
                    pages.func_74742_a((NBTBase)new NBTTagString("I have been violently ill, but have not found a new water source yet. I may have to drink more horse milk to stay alive. At least Walter has stopped pursuing me?"));
                    break;
                }
                case 5: {
                    stack.func_77983_a("title", (NBTBase)new NBTTagString("The Frontline"));
                    pages.func_74742_a((NBTBase)new NBTTagString("This world is harsh and unforgiving. I've had to make difficult choices, but they are necessary in order to survive. If I hadn't pulled the trigger, they would have done so instead. I'm sure of it."));
                    break;
                }
                case 6: {
                    stack.func_77983_a("title", (NBTBase)new NBTTagString(""));
                    pages.func_74742_a((NBTBase)new NBTTagString("We spotted an airstrip in the distance! We're going to head over there under cover of darkness and see if we can spawn camp the enemy. Let's end this terrible skirmish."));
                    break;
                }
                case 7: {
                    stack.func_77983_a("title", (NBTBase)new NBTTagString("Clowder Flag: Instruction Manual"));
                    stack.func_77983_a("generation", (NBTBase)new NBTTagInt(3));
                    pages.func_74742_a((NBTBase)new NBTTagString("The clowder flag uses the properties of austrian code combined with-"));
                    pages.func_74742_a((NBTBase)new NBTTagString("Beware! Walter is coming! The conquest flag is of great importance! You must-"));
                }
            }
        } else {
            stack.func_77983_a("title", (NBTBase)new NBTTagString("Lucifer's orders:"));
            pages.func_74742_a((NBTBase)new NBTTagString("Kill all aryans, this includes all sons of Abraham."));
        }
        stack.func_77983_a("pages", (NBTBase)pages);
        return stack;
    }

    public boolean func_70085_c(EntityPlayer player) {
        if (this.field_70170_p.field_72995_K) {
            return true;
        }
        if (this.ownerName == null) {
            return false;
        }
        if (!player.func_70005_c_().equals(this.ownerName)) {
            return false;
        }
        boolean bl = this.isFollowingOwner = !this.isFollowingOwner;
        if (!this.isFollowingOwner) {
            this.func_70661_as().func_75499_g();
        }
        player.func_145747_a((IChatComponent)new ChatComponentText(this.isFollowingOwner ? this.type.name + " is now following you." : this.type.name + " is now holding ground."));
        return true;
    }

    public boolean func_70617_f_() {
        int z;
        int y;
        int x = MathHelper.func_76128_c((double)this.field_70165_t);
        Block block = this.field_70170_p.func_147439_a(x, y = MathHelper.func_76128_c((double)this.field_70121_D.field_72338_b), z = MathHelper.func_76128_c((double)this.field_70161_v));
        return block == Blocks.field_150468_ap || block == Blocks.field_150395_bd;
    }

    public void writeSpawnData(ByteBuf data) {
        if (this.type == null) {
            FlansMod.log("BRUH: Bot spawned without type on server!");
            ByteBufUtils.writeUTF8String((ByteBuf)data, (String)"");
            return;
        }
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(this.type.maxHealth);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(160.0);
        this.func_70606_j(this.func_110138_aP());
        this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(this.type.knockbackResistance);
        this.func_70606_j(this.func_110138_aP());
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(this.type.movementSpeed);
        this.func_70606_j(this.func_110138_aP());
        ByteBufUtils.writeUTF8String((ByteBuf)data, (String)this.type.shortName);
    }

    public void readSpawnData(ByteBuf data) {
        String typeName = ByteBufUtils.readUTF8String((ByteBuf)data);
        if (typeName == null || typeName.isEmpty()) {
            FlansMod.log("Failed to retrieve bot type from server (empty name).");
            this.func_70106_y();
            return;
        }
        this.type = FlansBotType.getFlansBot(typeName);
        if (this.type == null) {
            FlansMod.log("Failed to retrieve bot type from server: " + typeName);
            this.func_70106_y();
            return;
        }
    }

    public void func_70014_b(NBTTagCompound nbttagcompound) {
        super.func_70014_b(nbttagcompound);
        if (this.type == null) {
            FlansMod.log("EntityFlansBot.writeEntityToNBT() Error: FlansBotType is null (" + (Object)((Object)this) + ")");
            this.func_70106_y();
            return;
        }
        nbttagcompound.func_74778_a("Type", this.type.shortName);
        if (this.ownerName != null) {
            nbttagcompound.func_74778_a("Placer", this.ownerName);
        }
    }

    public void func_70037_a(NBTTagCompound nbttagcompound) {
        super.func_70037_a(nbttagcompound);
        this.type = FlansBotType.getFlansBot(nbttagcompound.func_74779_i("Type"));
        if (this.type == null) {
            FlansMod.log("EntityFlansBot.readEntityFromNBT() Error: FlansBotType is null (" + (Object)((Object)this) + ")");
            this.func_70106_y();
            return;
        }
        if (nbttagcompound.func_74764_b("Placer")) {
            this.ownerName = nbttagcompound.func_74779_i("Placer");
        }
        this.initType(this.type);
    }

    public ItemStack getPickedResult(MovingObjectPosition target) {
        ItemStack stack = new ItemStack(this.type.item, 1, 0);
        return stack;
    }
}

