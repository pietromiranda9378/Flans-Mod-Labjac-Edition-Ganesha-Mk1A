/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.attributes.AttributeModifier
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.flansmod.common.guns;

import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.guns.EntityGrenade;
import com.flansmod.common.guns.EntityShootable;
import com.flansmod.common.guns.GrenadeType;
import com.flansmod.common.guns.ItemShootable;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.types.IFlanItem;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.vector.Vector3f;
import com.google.common.collect.Multimap;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ItemGrenade
extends ItemShootable
implements IFlanItem {
    public GrenadeType type;
    private static final String PRIMED_TAG = "FlansGrenadePrimed";

    public ItemGrenade(GrenadeType t) {
        super(t);
        this.type = t;
        this.type.item = this;
        this.func_77637_a(FlansMod.tabFlanGuns);
    }

    public Multimap getAttributeModifiers(ItemStack stack) {
        Multimap multimap = super.getAttributeModifiers(stack);
        multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(field_111210_e, "Weapon modifier", (double)this.type.meleeDamage, 0));
        return multimap;
    }

    public boolean func_77662_d() {
        return true;
    }

    public boolean onEntitySwing(EntityLivingBase entityLiving, ItemStack stack) {
        return this.type.holdToThrow || this.type.meleeDamage == 0;
    }

    public ItemStack func_77659_a(ItemStack stack, World world, EntityPlayer player) {
        PlayerData data = PlayerHandler.getPlayerData(player, world.field_72995_K ? Side.CLIENT : Side.SERVER);
        if (this.type.canThrow && data != null && data.shootTimeRight <= 0.0f && data.shootTimeLeft <= 0.0f && !TeamsManager.violence) {
            if (this.type.holdToThrow) {
                ItemGrenade.setPrimed(stack, true);
                player.func_71008_a(stack, this.func_77626_a(stack));
            } else {
                this.throwGrenade(stack, world, player, false);
            }
        }
        return stack;
    }

    public void func_77615_a(ItemStack stack, World world, EntityPlayer player, int timeLeft) {
        if (this.type.holdToThrow) {
            ItemGrenade.setPrimed(stack, false);
        }
    }

    public int func_77626_a(ItemStack stack) {
        return this.type.holdToThrow ? 72000 : 0;
    }

    public EnumAction func_77661_b(ItemStack stack) {
        return this.type.holdToThrow ? EnumAction.bow : EnumAction.none;
    }

    public boolean throwPrimedGrenade(ItemStack stack, World world, EntityPlayer player, boolean underhand) {
        if (stack == null || stack.func_77973_b() != this || !this.type.holdToThrow || !ItemGrenade.isPrimed(stack)) {
            return false;
        }
        boolean thrown = this.throwGrenade(stack, world, player, underhand);
        if (thrown) {
            ItemGrenade.setPrimed(stack, false);
        }
        return thrown;
    }

    public boolean throwGrenade(ItemStack stack, World world, EntityPlayer player, boolean underhand) {
        PlayerData data = PlayerHandler.getPlayerData(player, world.field_72995_K ? Side.CLIENT : Side.SERVER);
        if (stack == null || !this.type.canThrow || data == null || data.shootTimeRight > 0.0f || data.shootTimeLeft > 0.0f || TeamsManager.violence) {
            return false;
        }
        data.shootTimeRight = this.type.throwDelay;
        EntityGrenade grenade = new EntityGrenade(world, this.type, (EntityLivingBase)player, null, 0.0f, 0.0f, 0.0f, underhand);
        if (!world.field_72995_K) {
            world.func_72838_d((Entity)grenade);
            if (this.type.dropItemOnThrow != null) {
                this.dropThrowItem(world, player);
            }
        }
        if (this.type.remote) {
            data.remoteExplosives.add(grenade);
        }
        if (!player.field_71075_bZ.field_75098_d) {
            --stack.field_77994_a;
        }
        return true;
    }

    private void dropThrowItem(World world, EntityPlayer player) {
        ItemStack dropStack;
        String itemName = this.type.dropItemOnThrow;
        int damage = 0;
        if (itemName.contains(".")) {
            damage = Integer.parseInt(itemName.split("\\.")[1]);
            itemName = itemName.split("\\.")[0];
        }
        if ((dropStack = InfoType.getRecipeElement(itemName, damage)) != null) {
            world.func_72838_d((Entity)new EntityItem(world, player.field_70165_t, player.field_70163_u, player.field_70161_v, dropStack));
        }
    }

    public static boolean isPrimed(ItemStack stack) {
        return stack != null && stack.func_77942_o() && stack.func_77978_p().func_74767_n(PRIMED_TAG);
    }

    public static void setPrimed(ItemStack stack, boolean primed) {
        if (stack == null) {
            return;
        }
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74757_a(PRIMED_TAG, primed);
    }

    @SideOnly(value=Side.CLIENT)
    public int func_82790_a(ItemStack par1ItemStack, int par2) {
        return this.type.colour;
    }

    @SideOnly(value=Side.CLIENT)
    public void func_94581_a(IIconRegister icon) {
        this.field_77791_bV = icon.func_94245_a("FlansMod:" + this.type.iconPath);
    }

    @Override
    public InfoType getInfoType() {
        return this.type;
    }

    @SideOnly(value=Side.CLIENT)
    public void func_77624_a(ItemStack stack, EntityPlayer player, List lines, boolean b) {
        if (!this.type.packName.isEmpty()) {
            lines.add("\u00a7o" + this.type.packName);
        }
        if (this.type.description != null) {
            Collections.addAll(lines, this.type.description.split("_"));
        }
        if (this.type.tier < -8.0f) {
            lines.add("Reserve Tier");
        } else {
            lines.add("\u00a79Tier\u00a77: " + this.type.tier);
        }
        if (this.type.fuse > 0) {
            lines.add("\u00a76Fuse\u00a77: " + (float)this.type.fuse / 20.0f + "s");
        }
        if (this.type.explosionRadius > 0.0f) {
            lines.add("\u00a76Explosion Radius\u00a77: " + this.type.explosionRadius);
        }
        if (this.type.explodeOnImpact) {
            lines.add("\u00a7eExplodes on impact");
        }
        if (this.type.holdToThrow) {
            lines.add("\u00a7eHold left click for overhand, hold right click for underhand.");
        }
        if (this.type.bounciness != 0.9f) {
            lines.add("\u00a76Bounciness\u00a77: " + this.type.bounciness);
        }
    }

    @Override
    public EntityShootable getEntity(World worldObj, Vec3 origin, float yaw, float pitch, double motionX, double motionY, double motionZ, EntityLivingBase shooter, float gunDamage, int itemDamage, InfoType shotFrom) {
        return null;
    }

    @Override
    public EntityShootable getEntity(World worldObj, Vector3f origin, Vector3f direction, EntityLivingBase thrower, float spread, float damage, float speed, int itemDamage, InfoType shotFrom) {
        return this.getGrenade(worldObj, thrower, null);
    }

    @Override
    public EntityShootable getEntity(World worldObj, Vec3 origin, float yaw, float pitch, EntityLivingBase shooter, float spread, float damage, int itemDamage, InfoType shotFrom) {
        return null;
    }

    @Override
    public EntityShootable getEntity(World worldObj, EntityLivingBase player, float bulletSpread, float damage, float bulletSpeed, boolean b, int itemDamage, InfoType shotFrom, float Xoffset, float Yoffset, float Zoffset) {
        return this.getGrenade(worldObj, player, null);
    }

    public EntityGrenade getGrenade(World world, EntityLivingBase thrower, EntityDriveable master) {
        EntityGrenade grenade = new EntityGrenade(world, this.type, thrower, master, 0.0f, 0.0f, 0.0f);
        if (this.type.remote && thrower instanceof EntityPlayer) {
            PlayerHandler.getPlayerData((EntityPlayer)((EntityPlayer)thrower)).remoteExplosives.add(grenade);
        }
        return grenade;
    }

    @Override
    public EntityShootable getEntity(World worldObj, Vector3f origin, Vector3f direction, EntityLivingBase shooter, float spread, float damage, float speed, int itemDamage, InfoType shotFrom, Boolean ai) {
        return null;
    }
}

