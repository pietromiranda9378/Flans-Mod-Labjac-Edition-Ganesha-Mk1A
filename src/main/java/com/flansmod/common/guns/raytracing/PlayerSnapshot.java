/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.MathHelper
 */
package com.flansmod.common.guns.raytracing;

import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.raytracing.BulletHit;
import com.flansmod.common.guns.raytracing.EnumHitboxType;
import com.flansmod.common.guns.raytracing.ExperimentalHitDetection;
import com.flansmod.common.guns.raytracing.PlayerBulletHit;
import com.flansmod.common.guns.raytracing.PlayerHitbox;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;

public class PlayerSnapshot {
    public EntityPlayer player;
    public Vector3f pos;
    public ArrayList<PlayerHitbox> hitboxes;
    public long time = System.nanoTime();
    public AxisAlignedBB collisionBox;
    public double worldX;
    public double worldY;
    public double worldZ;
    public double velocityX;
    public double velocityY;
    public double velocityZ;
    public float eyeHeight;
    public int dimension;
    public int entityTick;
    public boolean crouching;
    public boolean mounted;
    public int shieldTimer = 0;

    public PlayerSnapshot(EntityPlayer p, PlayerSnapshot previous) {
        this(p);
        if (previous != null && this.follows(previous) && !this.mounted && !previous.mounted) {
            this.velocityX = this.worldX - previous.worldX;
            this.velocityY = this.worldY - previous.worldY;
            this.velocityZ = this.worldZ - previous.worldZ;
        }
    }

    public boolean follows(PlayerSnapshot previous) {
        return previous != null && previous.player == this.player && previous.dimension == this.dimension && this.entityTick - previous.entityTick == 1 && ExperimentalHitDetection.validMovement(this.worldX - previous.worldX, this.worldY - previous.worldY, this.worldZ - previous.worldZ);
    }

    public PlayerSnapshot(EntityPlayer p) {
        this.player = p;
        this.collisionBox = p.field_70121_D.func_72329_c();
        this.worldX = p.field_70165_t;
        this.worldY = p.field_70163_u;
        this.worldZ = p.field_70161_v;
        this.eyeHeight = p.func_70047_e();
        this.dimension = p.field_71093_bK;
        this.entityTick = p.field_70173_aa;
        this.crouching = p.func_70093_af();
        this.mounted = p.field_70154_o != null;
        this.pos = new Vector3f(p.field_70165_t, p.field_70163_u, p.field_70161_v);
        if (FlansMod.proxy.isThePlayer(p)) {
            this.pos = new Vector3f(p.field_70165_t, p.field_70163_u - (double)1.6f, p.field_70161_v);
        }
        this.hitboxes = new ArrayList();
        RotatedAxes bodyAxes = new RotatedAxes(p.field_70761_aq, 0.0f, 0.0f);
        RotatedAxes headAxes = new RotatedAxes(p.field_70759_as - p.field_70761_aq, 0.0f, -p.field_70125_A);
        this.hitboxes.add(new PlayerHitbox(this.player, bodyAxes, new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(-0.25f, 0.7f, -0.2f), new Vector3f(0.5f, 0.7f, 0.2f), EnumHitboxType.BACK));
        this.hitboxes.add(new PlayerHitbox(this.player, bodyAxes, new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(-0.25f, 0.7f, 0.0f), new Vector3f(0.5f, 0.7f, 0.2f), EnumHitboxType.BODY));
        this.hitboxes.add(new PlayerHitbox(this.player, bodyAxes, new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(-0.25f, 0.0f, -0.15f), new Vector3f(0.5f, 0.7f, 0.3f), EnumHitboxType.LEGS));
        this.hitboxes.add(new PlayerHitbox(this.player, bodyAxes.findLocalAxesGlobally(headAxes), new Vector3f(0.0f, 1.4f, 0.0f), new Vector3f(-0.25f, 0.0f, -0.3f), new Vector3f(0.5f, 0.25f, 0.45f), EnumHitboxType.NAPE));
        this.hitboxes.add(new PlayerHitbox(this.player, bodyAxes.findLocalAxesGlobally(headAxes), new Vector3f(0.0f, 1.4f, 0.0f), new Vector3f(-0.2f, 0.0f, 0.15f), new Vector3f(0.4f, 0.25f, 0.1f), EnumHitboxType.FACE));
        this.hitboxes.add(new PlayerHitbox(this.player, bodyAxes.findLocalAxesGlobally(headAxes), new Vector3f(0.0f, 1.4f, 0.0f), new Vector3f(-0.25f, 0.25f, -0.3f), new Vector3f(0.5f, 0.25f, 0.6f), EnumHitboxType.CRANIUM));
        this.hitboxes.add(new PlayerHitbox(this.player, bodyAxes, new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(-2.25f, 0.0f, -2.15f), new Vector3f(4.5f, 6.0f, 4.3f), EnumHitboxType.NEARBY));
        float yHead = (p.field_70759_as - p.field_70761_aq) / 57.295776f;
        float xHead = p.field_70125_A / 57.295776f;
        float zRight = 0.0f;
        float zLeft = 0.0f;
        float yRight = -0.1f + yHead - 1.5707964f;
        float yLeft = 0.1f + yHead + 0.4f - 1.5707964f;
        float xRight = -1.5707964f + xHead;
        float xLeft = -1.5707964f + xHead;
        RotatedAxes leftArmAxes = new RotatedAxes().rotateGlobalPitchInRads(xLeft -= MathHelper.func_76126_a((float)((float)p.field_70173_aa * 0.067f)) * 0.05f).rotateGlobalYawInRads((float)Math.PI + yLeft).rotateGlobalRollInRads(-(zLeft -= MathHelper.func_76134_b((float)((float)p.field_70173_aa * 0.09f)) * 0.05f + 0.05f));
        RotatedAxes rightArmAxes = new RotatedAxes().rotateGlobalPitchInRads(xRight += MathHelper.func_76126_a((float)((float)p.field_70173_aa * 0.067f)) * 0.05f).rotateGlobalYawInRads((float)Math.PI + yRight).rotateGlobalRollInRads(-(zRight += MathHelper.func_76134_b((float)((float)p.field_70173_aa * 0.09f)) * 0.05f + 0.05f));
        float originZRight = MathHelper.func_76126_a((float)(-p.field_70761_aq * (float)Math.PI / 180.0f)) * 5.0f / 16.0f;
        float originXRight = -MathHelper.func_76134_b((float)(-p.field_70761_aq * (float)Math.PI / 180.0f)) * 5.0f / 16.0f;
        float originZLeft = -MathHelper.func_76126_a((float)(-p.field_70761_aq * (float)Math.PI / 180.0f)) * 5.0f / 16.0f;
        float originXLeft = MathHelper.func_76134_b((float)(-p.field_70761_aq * (float)Math.PI / 180.0f)) * 5.0f / 16.0f;
        this.hitboxes.add(new PlayerHitbox(this.player, bodyAxes.findLocalAxesGlobally(leftArmAxes), new Vector3f(originXLeft, 1.3f, originZLeft), new Vector3f(-0.125f, -0.6f, -0.125f), new Vector3f(0.25f, 0.7f, 0.25f), EnumHitboxType.LEFTARM));
        this.hitboxes.add(new PlayerHitbox(this.player, bodyAxes.findLocalAxesGlobally(rightArmAxes), new Vector3f(originXRight, 1.3f, originZRight), new Vector3f(-0.125f, -0.6f, -0.125f), new Vector3f(0.25f, 0.7f, 0.25f), EnumHitboxType.RIGHTARM));
        ItemStack playerRightHandStack = this.player.func_71045_bC();
        if (playerRightHandStack != null && playerRightHandStack.func_77973_b() instanceof ItemGun) {
            GunType gunType = ((ItemGun)playerRightHandStack.func_77973_b()).type;
            ItemGun allahu = (ItemGun)playerRightHandStack.func_77973_b();
            if (gunType.shield && !gunType.canBlock || allahu.blocking && gunType.canBlock) {
                this.hitboxes.add(new PlayerHitbox(this.player, bodyAxes.findLocalAxesGlobally(rightArmAxes), new Vector3f(originXRight, 1.3f, originZRight), new Vector3f(gunType.shieldOrigin.y, -1.05f + gunType.shieldOrigin.x, -0.0625f + gunType.shieldOrigin.z), new Vector3f(gunType.shieldDimensions.y, gunType.shieldDimensions.x, gunType.shieldDimensions.z), EnumHitboxType.RIGHTITEM));
            }
            PlayerData data = PlayerHandler.getPlayerData(this.player);
            if (gunType.oneHanded && data.offHandGunSlot != 0) {
                ItemStack leftHandStack = null;
                leftHandStack = this.player.field_70170_p.field_72995_K && !FlansMod.proxy.isThePlayer(this.player) ? data.offHandGunStack : this.player.field_71071_by.func_70301_a(data.offHandGunSlot - 1);
                if (leftHandStack != null && leftHandStack.func_77973_b() instanceof ItemGun) {
                    GunType leftGunType = ((ItemGun)leftHandStack.func_77973_b()).type;
                    if (leftGunType.shield) {
                        this.hitboxes.add(new PlayerHitbox(this.player, bodyAxes.findLocalAxesGlobally(leftArmAxes), new Vector3f(originXLeft, 1.3f, originZLeft), new Vector3f(leftGunType.shieldOrigin.y, -1.05f + leftGunType.shieldOrigin.x, -0.0625f + leftGunType.shieldOrigin.z), new Vector3f(leftGunType.shieldDimensions.y, leftGunType.shieldDimensions.x, leftGunType.shieldDimensions.z), EnumHitboxType.LEFTITEM));
                    }
                }
            }
        }
    }

    public static PlayerSnapshot closestToTime(PlayerSnapshot[] history, long target, long now, long maxAge) {
        PlayerSnapshot best = null;
        long bestDistance = Long.MAX_VALUE;
        if (history != null) {
            for (PlayerSnapshot snapshot : history) {
                if (snapshot == null || now - snapshot.time < 0L || now - snapshot.time > maxAge) continue;
                long distance = Math.abs(snapshot.time - target);
                if (distance < bestDistance) {
                    best = snapshot;
                    bestDistance = distance;
                }
                if (snapshot.time <= target) break;
            }
        }
        return best;
    }

    public ArrayList<BulletHit> raytrace(Vector3f origin, Vector3f motion) {
        Vector3f localOrigin = Vector3f.sub(origin, this.pos, null);
        ArrayList<BulletHit> hits = new ArrayList<BulletHit>();
        for (PlayerHitbox hitbox : this.hitboxes) {
            PlayerBulletHit hit = hitbox.raytrace(localOrigin, motion);
            if (hit == null || !(hit.intersectTime >= 0.0f) || !(hit.intersectTime <= 1.0f)) continue;
            hits.add(hit);
            this.shieldTimer = 10;
        }
        return hits;
    }

    @SideOnly(value=Side.CLIENT)
    public void renderSnapshot() {
        for (PlayerHitbox hitbox : this.hitboxes) {
            hitbox.renderHitbox(this.player.field_70170_p, this.pos);
        }
    }
}

