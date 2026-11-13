/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EntityDamageSourceIndirect
 *  net.minecraft.util.IChatComponent
 */
package com.flansmod.common.entity;

import com.flansmod.common.entity.EntityFlansBot;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.IChatComponent;

public class DamageSourceFlansBot
extends EntityDamageSourceIndirect {
    private final String ownerName;
    private final String botName;

    public DamageSourceFlansBot(String damageType, EntityFlansBot bot, Entity ownerEntity, String ownerName) {
        super(damageType, (Entity)bot, ownerEntity);
        this.ownerName = ownerName;
        this.botName = bot.type != null ? bot.type.name : "FlansBot";
        this.func_76349_b();
    }

    public IChatComponent func_151519_b(EntityLivingBase victim) {
        IChatComponent victimComp = victim.func_145748_c_();
        if (this.ownerName != null && !this.ownerName.isEmpty()) {
            return new ChatComponentText(victimComp.func_150260_c() + " was killed by " + this.ownerName + "'s " + this.botName);
        }
        return new ChatComponentText(victimComp.func_150260_c() + " was killed by a " + this.botName);
    }
}

