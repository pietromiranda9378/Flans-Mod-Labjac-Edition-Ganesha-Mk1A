/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.eventhandler.Event
 */
package com.hfr.clowder.events;

import com.hfr.clowder.ClowderTerritory;
import cpw.mods.fml.common.eventhandler.Event;

public class RegionOwnershipChangedEvent
extends Event {
    public ClowderTerritory.Ownership from;
    public ClowderTerritory.Ownership to;
    public String provinceName;

    public RegionOwnershipChangedEvent(ClowderTerritory.Ownership from, ClowderTerritory.Ownership to, String provinceName) {
        this.from = from;
        this.to = to;
        this.provinceName = provinceName;
    }
}

