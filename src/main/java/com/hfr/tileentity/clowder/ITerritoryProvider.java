/*
 * Decompiled with CFR 0.152.
 */
package com.hfr.tileentity.clowder;

import com.hfr.clowder.Clowder;

public interface ITerritoryProvider {
    public int getRadius();

    public Clowder getOwner();

    public String getClaimName();

    public void setClaimName(String var1);
}

