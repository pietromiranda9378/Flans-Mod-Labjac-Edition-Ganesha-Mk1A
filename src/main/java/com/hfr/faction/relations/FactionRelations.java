/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  akka.japi.Pair
 */
package com.hfr.faction.relations;

import akka.japi.Pair;
import com.hfr.faction.IFaction;
import java.util.HashSet;

public class FactionRelations {
    public static Object relations;

    public class Relation {
        public HashSet<Pair<IFaction, Proposal>> getIncomingProposals(IFaction faction) {
            HashSet<Pair<IFaction, Proposal>> out = new HashSet<Pair<IFaction, Proposal>>();
            return out;
        }
    }

    public class Proposal {
    }
}

