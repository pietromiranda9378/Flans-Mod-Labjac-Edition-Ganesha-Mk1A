/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.registry.IEntityAdditionalSpawnData
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.Entity
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.flansmod.common.guns;

import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.common.registry.IEntityAdditionalSpawnData;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityGuidanceWire
extends Entity
implements IEntityAdditionalSpawnData {
    private static final double MAX_RENDER_DISTANCE = 2048.0;
    private static final double POINT_SPACING_SQUARED = 0.0625;
    private static final int MAX_POINTS = 96;
    private static final int FADE_TICKS = 40;
    private final List<CablePoint> cablePoints = new ArrayList<CablePoint>();
    private int fadeTicks = -1;
    private Entity owner;
    private Entity projectile;
    private int ownerEntityId = -1;
    private int projectileEntityId = -1;
    private int mountedSeatEntityId = -1;
    private float mountedAnchorX;
    private float mountedAnchorY;
    private float mountedAnchorZ;

    public EntityGuidanceWire(World world) {
        super(world);
        this.func_70105_a(0.25f, 0.25f);
        this.field_70158_ak = true;
        this.field_70145_X = true;
    }

    public List<CablePoint> getCablePoints() {
        return Collections.unmodifiableList(this.cablePoints);
    }

    public int getFadeTicks() {
        return this.fadeTicks;
    }

    public boolean isCableLive() {
        return this.field_70180_af.func_75683_a(20) != 0;
    }

    public void finish() {
        if (this.field_70170_p.field_72995_K || this.fadeTicks >= 0) {
            return;
        }
        if (this.projectile != null) {
            this.func_70107_b(this.projectile.field_70165_t, this.projectile.field_70163_u, this.projectile.field_70161_v);
        }
        this.fadeTicks = 0;
        this.field_70180_af.func_75692_b(20, (Object)0);
    }

    public boolean func_70112_a(double distanceSquared) {
        return distanceSquared < 4194304.0;
    }

    public EntityGuidanceWire(World world, Entity owner, Entity projectile) {
        this(world);
        this.owner = owner;
        this.projectile = projectile;
        this.ownerEntityId = owner == null ? -1 : owner.func_145782_y();
        int n = this.projectileEntityId = projectile == null ? -1 : projectile.func_145782_y();
        if (projectile != null) {
            this.func_70107_b(projectile.field_70165_t, projectile.field_70163_u, projectile.field_70161_v);
        }
        this.captureMountedAnchor(owner, projectile);
    }

    private void captureMountedAnchor(Entity ownerEntity, Entity projectileEntity) {
        if (ownerEntity == null || projectileEntity == null || !(ownerEntity.field_70154_o instanceof EntitySeat)) {
            return;
        }
        EntitySeat seat = (EntitySeat)ownerEntity.field_70154_o;
        if (seat.driveable == null || seat.driveable.axes == null) {
            return;
        }
        this.mountedSeatEntityId = seat.func_145782_y();
        Vector3f worldOffset = new Vector3f((float)(projectileEntity.field_70165_t - seat.field_70165_t), (float)(projectileEntity.field_70163_u - seat.field_70163_u), (float)(projectileEntity.field_70161_v - seat.field_70161_v));
        Vector3f localOffset = seat.driveable.axes.findGlobalVectorLocally(worldOffset);
        this.mountedAnchorX = localOffset.x;
        this.mountedAnchorY = localOffset.y;
        this.mountedAnchorZ = localOffset.z;
    }

    protected void func_70088_a() {
        this.field_70180_af.func_75682_a(20, (Object)1);
    }

    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.owner == null && this.ownerEntityId >= 0) {
            this.owner = this.field_70170_p.func_73045_a(this.ownerEntityId);
        }
        if (this.projectile == null && this.projectileEntityId >= 0) {
            this.projectile = this.field_70170_p.func_73045_a(this.projectileEntityId);
        }
        if (this.field_70170_p.field_72995_K) {
            if (this.projectile != null && !this.projectile.field_70128_L) {
                this.func_70107_b(this.projectile.field_70165_t, this.projectile.field_70163_u, this.projectile.field_70161_v);
            } else {
                this.projectile = null;
            }
            if (!this.isCableLive() && this.fadeTicks < 0) {
                this.fadeTicks = 0;
            }
            if (this.fadeTicks >= 0 && ++this.fadeTicks > 40) {
                this.func_70106_y();
                return;
            }
            if (this.fadeTicks < 0) {
                this.updateCablePath(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            }
            return;
        }
        if (this.fadeTicks >= 0) {
            if (++this.fadeTicks > 40) {
                this.func_70106_y();
            }
            return;
        }
        if (this.owner == null || this.owner.field_70128_L || this.projectile == null || this.projectile.field_70128_L) {
            this.finish();
            return;
        }
        this.func_70107_b(this.projectile.field_70165_t, this.projectile.field_70163_u, this.projectile.field_70161_v);
        this.field_70159_w = 0.0;
        this.field_70181_x = 0.0;
        this.field_70179_y = 0.0;
    }

    private void updateCablePath(double x, double y, double z) {
        for (CablePoint point : this.cablePoints) {
            point.previousX = point.x;
            point.previousY = point.y;
            point.previousZ = point.z;
        }
        if (this.cablePoints.isEmpty()) {
            this.cablePoints.add(new CablePoint(x, y, z, this.field_70173_aa, this.groundHeight(x, z)));
            return;
        }
        CablePoint last = this.cablePoints.get(this.cablePoints.size() - 1);
        double dx = x - last.x;
        double dy = y - last.y;
        double dz = z - last.z;
        if (dx * dx + dy * dy + dz * dz >= 0.0625) {
            CablePoint next = new CablePoint(x, y, z, this.field_70173_aa, this.groundHeight(x, z));
            next.previousX = last.x;
            next.previousY = last.y;
            next.previousZ = last.z;
            this.cablePoints.add(next);
            if (this.cablePoints.size() > 96) {
                this.simplifyCablePath();
            }
        } else {
            last.x = x;
            last.y = y;
            last.z = z;
        }
    }

    private double groundHeight(double x, double z) {
        int blockX = (int)Math.floor(x);
        int blockZ = (int)Math.floor(z);
        return this.field_70170_p.func_72863_F().func_73149_a(blockX >> 4, blockZ >> 4) ? (double)this.field_70170_p.func_72825_h(blockX, blockZ) + 0.04 : Double.NEGATIVE_INFINITY;
    }

    private void simplifyCablePath() {
        int best = 1;
        double smallest = Double.POSITIVE_INFINITY;
        for (int i = 1; i < this.cablePoints.size() - 1; ++i) {
            double ez;
            double ey;
            double dx;
            CablePoint a = this.cablePoints.get(i - 1);
            CablePoint b = this.cablePoints.get(i);
            CablePoint c = this.cablePoints.get(i + 1);
            double dy = c.y - a.y;
            double dz = c.z - a.z;
            double lengthSquared = (dx = c.x - a.x) * dx + dy * dy + dz * dz;
            double t = lengthSquared < 1.0E-6 ? 0.0 : Math.max(0.0, Math.min(1.0, ((b.x - a.x) * dx + (b.y - a.y) * dy + (b.z - a.z) * dz) / lengthSquared));
            double ex = b.x - a.x - dx * t;
            double error = ex * ex + (ey = b.y - a.y - dy * t) * ey + (ez = b.z - a.z - dz * t) * ez;
            if (!(error < smallest)) continue;
            smallest = error;
            best = i;
        }
        this.cablePoints.remove(best);
    }

    public Entity getWireOwner() {
        return this.owner;
    }

    public Entity getWiredProjectile() {
        return this.projectile;
    }

    public Vec3 getRenderTravelDirection() {
        double z;
        double y;
        double x = this.projectile == null ? 0.0 : this.projectile.field_70159_w;
        double length = Math.sqrt(x * x + (y = this.projectile == null ? 0.0 : this.projectile.field_70181_x) * y + (z = this.projectile == null ? 0.0 : this.projectile.field_70179_y) * z);
        if (length < 1.0E-4) {
            x = this.field_70165_t - this.field_70169_q;
            y = this.field_70163_u - this.field_70167_r;
            z = this.field_70161_v - this.field_70166_s;
            length = Math.sqrt(x * x + y * y + z * z);
        }
        if (length < 1.0E-4) {
            return null;
        }
        return Vec3.func_72443_a((double)(x / length), (double)(y / length), (double)(z / length));
    }

    public Vec3 getMountedWireOrigin(float partialTicks) {
        if (this.mountedSeatEntityId < 0) {
            return null;
        }
        Entity entity = this.field_70170_p.func_73045_a(this.mountedSeatEntityId);
        if (!(entity instanceof EntitySeat)) {
            return null;
        }
        EntitySeat seat = (EntitySeat)entity;
        if (seat.driveable == null || seat.driveable.axes == null) {
            return null;
        }
        double seatX = seat.field_70169_q + (seat.field_70165_t - seat.field_70169_q) * (double)partialTicks;
        double seatY = seat.field_70167_r + (seat.field_70163_u - seat.field_70167_r) * (double)partialTicks;
        double seatZ = seat.field_70166_s + (seat.field_70161_v - seat.field_70166_s) * (double)partialTicks;
        Vector3f offset = seat.driveable.axes.findLocalVectorGlobally(new Vector3f(this.mountedAnchorX, this.mountedAnchorY, this.mountedAnchorZ));
        return Vec3.func_72443_a((double)(seatX + (double)offset.x), (double)(seatY + (double)offset.y), (double)(seatZ + (double)offset.z));
    }

    public boolean func_70067_L() {
        return false;
    }

    public boolean func_70104_M() {
        return false;
    }

    protected void func_70037_a(NBTTagCompound tag) {
    }

    protected void func_70014_b(NBTTagCompound tag) {
    }

    public void writeSpawnData(ByteBuf data) {
        data.writeInt(this.ownerEntityId);
        data.writeInt(this.projectileEntityId);
        data.writeInt(this.mountedSeatEntityId);
        data.writeFloat(this.mountedAnchorX);
        data.writeFloat(this.mountedAnchorY);
        data.writeFloat(this.mountedAnchorZ);
    }

    public void readSpawnData(ByteBuf data) {
        this.ownerEntityId = data.readInt();
        this.projectileEntityId = data.readInt();
        this.mountedSeatEntityId = data.readInt();
        this.mountedAnchorX = data.readFloat();
        this.mountedAnchorY = data.readFloat();
        this.mountedAnchorZ = data.readFloat();
        this.owner = this.field_70170_p.func_73045_a(this.ownerEntityId);
        this.projectile = this.field_70170_p.func_73045_a(this.projectileEntityId);
    }

    public static final class CablePoint {
        public double x;
        public double y;
        public double z;
        public double previousX;
        public double previousY;
        public double previousZ;
        public final int laidTick;
        public final double groundY;

        private CablePoint(double x, double y, double z, int tick, double groundY) {
            this.x = this.previousX = x;
            this.y = this.previousY = y;
            this.z = this.previousZ = z;
            this.laidTick = tick;
            this.groundY = groundY;
        }
    }
}

