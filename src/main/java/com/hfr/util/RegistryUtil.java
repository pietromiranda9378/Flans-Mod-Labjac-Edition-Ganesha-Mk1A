/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 */
package com.hfr.util;

import java.util.Iterator;
import net.minecraft.block.Block;

public class RegistryUtil {
    public static Block getBlockByNameNoCaseOrPoint(String name) {
        Iterator itr = Block.field_149771_c.func_148742_b().iterator();
        name = name.toLowerCase();
        while (itr.hasNext()) {
            String original = (String)itr.next();
            String s = original.toLowerCase().replaceFirst(":", "_").replaceAll("\\.", "");
            if (!name.equals(s)) continue;
            return (Block)Block.field_149771_c.func_82594_a(original);
        }
        return null;
    }
}

