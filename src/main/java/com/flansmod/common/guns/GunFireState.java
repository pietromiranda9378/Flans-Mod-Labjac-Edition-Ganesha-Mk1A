/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.guns;

public final class GunFireState {
    private final Object[] weapons = new Object[2];
    private final float[] yaw = new float[2];
    private final float[] pitch = new float[2];
    private final int[] aimTick = new int[2];
    private final BufferedTrigger[] buffered = new BufferedTrigger[2];
    private int activeShotSequence;
    private int activeCatchUpTicks;
    private long activeReceiptNanos;
    private boolean sampled;
    private int sampleTick;
    private int entityId;
    private int dimension;
    private double x;
    private double y;
    private double z;
    private double velocityX;
    private double velocityZ;
    private static final double MAX_MOVEMENT_PER_TICK = 1.5;

    public static boolean validAim(float yaw, float pitch) {
        return Float.isFinite(yaw) && Float.isFinite(pitch) && pitch >= -90.0f && pitch <= 90.0f;
    }

    public void setAim(boolean left, float yaw, float pitch, int tick, Object weapon) {
        int hand = left ? 1 : 0;
        this.weapons[hand] = weapon;
        this.yaw[hand] = yaw;
        this.pitch[hand] = pitch;
        this.aimTick[hand] = tick;
    }

    public void clearAim(boolean left) {
        this.weapons[left ? 1 : 0] = null;
    }

    public void resetSession() {
        this.clearAim(false);
        this.clearAim(true);
        this.endShot();
        this.sampled = false;
        this.velocityZ = 0.0;
        this.velocityX = 0.0;
        this.clearBuffered(false);
        this.clearBuffered(true);
    }

    public boolean bufferTrigger(boolean left, float cooldown, BufferedTrigger trigger) {
        if (!Float.isFinite(cooldown) || cooldown <= 0.0f || cooldown > 2.0f) {
            return false;
        }
        int hand = left ? 1 : 0;
        BufferedTrigger previous = this.buffered[hand];
        if (previous == null || previous.expired(trigger.receiptNanos) || previous.primary != trigger.primary || previous.weapon != trigger.weapon || previous.slot != trigger.slot || previous.entityId != trigger.entityId || previous.dimension != trigger.dimension) {
            this.buffered[hand] = trigger;
        }
        return true;
    }

    public void clearBuffered(boolean left) {
        this.buffered[left ? 1 : 0] = null;
    }

    public boolean hasBuffered(boolean left) {
        return this.buffered[left ? 1 : 0] != null;
    }

    public BufferedTrigger takeBuffered(boolean left, Object primary, Object weapon, int slot, int entityId, int dimension, float cooldown, long now) {
        int hand = left ? 1 : 0;
        BufferedTrigger trigger = this.buffered[hand];
        if (trigger == null) {
            return null;
        }
        if (trigger.expired(now) || trigger.primary != primary || trigger.weapon != weapon || trigger.slot != slot || trigger.entityId != entityId || trigger.dimension != dimension || !Float.isFinite(cooldown) || cooldown > 2.0f) {
            this.buffered[hand] = null;
            return null;
        }
        if (cooldown > 0.0f) {
            return null;
        }
        this.buffered[hand] = null;
        return trigger;
    }

    public void beginShot(int sequence, int catchUpTicks, long receiptNanos) {
        this.activeShotSequence = sequence;
        this.activeCatchUpTicks = catchUpTicks;
        this.activeReceiptNanos = receiptNanos;
    }

    public int activeShotSequence() {
        return this.activeShotSequence;
    }

    public int activeCatchUpTicks() {
        return this.activeCatchUpTicks;
    }

    public long activeReceiptNanos() {
        return this.activeReceiptNanos;
    }

    public void endShot() {
        this.activeCatchUpTicks = 0;
        this.activeShotSequence = 0;
        this.activeReceiptNanos = 0L;
    }

    public static int catchUpTicks(int pingMillis) {
        return Math.min(2, Math.max(0, pingMillis) / 100);
    }

    public boolean hasAim(boolean left, int tick, Object weapon) {
        int hand = left ? 1 : 0;
        int age = tick - this.aimTick[hand];
        return weapon != null && this.weapons[hand] == weapon && age >= 0 && age <= 3;
    }

    public float yaw(boolean left) {
        return this.yaw[left ? 1 : 0];
    }

    public float pitch(boolean left) {
        return this.pitch[left ? 1 : 0];
    }

    public void sample(int tick, int entityId, int dimension, double x, double y, double z, boolean mounted) {
        double dx = x - this.x;
        double dy = y - this.y;
        double dz = z - this.z;
        boolean consecutive = this.sampled && tick - this.sampleTick == 1 && entityId == this.entityId && dimension == this.dimension;
        boolean valid = consecutive && !mounted && Double.isFinite(dx) && Double.isFinite(dy) && Double.isFinite(dz) && dx * dx + dy * dy + dz * dz <= 2.25;
        this.velocityX = valid ? dx : 0.0;
        this.velocityZ = valid ? dz : 0.0;
        this.x = x;
        this.y = y;
        this.z = z;
        this.sampleTick = tick;
        this.entityId = entityId;
        this.dimension = dimension;
        this.sampled = true;
        if (!valid) {
            this.clearAim(false);
            this.clearAim(true);
        }
    }

    public boolean hasMotion(int tick, int entityId, int dimension, double x, double y, double z, boolean mounted) {
        double dx = x - this.x;
        double dy = y - this.y;
        double dz = z - this.z;
        return this.sampled && !mounted && tick - this.sampleTick >= 0 && tick - this.sampleTick <= 1 && entityId == this.entityId && dimension == this.dimension && dx * dx + dy * dy + dz * dz <= 2.25;
    }

    public double velocityX() {
        return this.velocityX;
    }

    public double velocityZ() {
        return this.velocityZ;
    }

    public static long rewindNanos(int ping, int minimumTicks, int divisor, int maximumMillis) {
        double millis = (double)Math.max(0, minimumTicks) * 50.0;
        if (divisor > 0) {
            millis += (double)Math.max(0, ping) * 50.0 / (double)divisor;
        }
        return Math.round(Math.min((double)Math.max(0, maximumMillis), millis) * 1000000.0);
    }

    public static final class BufferedTrigger {
        public final Object primary;
        public final Object weapon;
        public final int slot;
        public final int entityId;
        public final int dimension;
        public final int sequence;
        public final float yaw;
        public final float pitch;
        public final long receiptNanos;

        public BufferedTrigger(Object primary, Object weapon, int slot, int entityId, int dimension, int sequence, float yaw, float pitch, long receiptNanos) {
            this.primary = primary;
            this.weapon = weapon;
            this.slot = slot;
            this.entityId = entityId;
            this.dimension = dimension;
            this.sequence = sequence;
            this.yaw = yaw;
            this.pitch = pitch;
            this.receiptNanos = receiptNanos;
        }

        private boolean expired(long now) {
            return now - this.receiptNanos < 0L || now - this.receiptNanos > 150000000L;
        }
    }
}

