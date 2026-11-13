/*
 * Decompiled with CFR 0.152.
 */
package com.hfr.util;

public class ThreeInts
implements Comparable {
    public int x;
    public int y;
    public int z;

    public ThreeInts(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public int hashCode() {
        int prime = 31;
        int result = 1;
        result = 31 * result + this.x;
        result = 31 * result + this.y;
        result = 31 * result + this.z;
        return result;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        ThreeInts other = (ThreeInts)obj;
        if (this.x != other.x) {
            return false;
        }
        if (this.y != other.y) {
            return false;
        }
        return this.z == other.z;
    }

    public int compareTo(Object o) {
        return this.equals(o) ? 0 : 1;
    }
}

