/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.types;

import com.flansmod.common.types.EnumType;
import java.util.ArrayList;
import java.util.HashMap;

public class TypeFile {
    public EnumType type;
    public String name;
    public final String pack;
    public ArrayList<String> lines;
    public static HashMap<EnumType, ArrayList<TypeFile>> files = new HashMap();
    private int readerPosition = 0;

    public TypeFile(EnumType t, String s, String packName) {
        this(t, s, packName, true);
    }

    public TypeFile(EnumType t, String s, String packName, boolean addToTypeFileList) {
        this.type = t;
        this.name = s;
        this.pack = packName;
        this.lines = new ArrayList();
        if (addToTypeFileList) {
            files.get((Object)this.type).add(this);
        }
    }

    public String readLine() {
        if (this.readerPosition == this.lines.size()) {
            return null;
        }
        return this.lines.get(this.readerPosition++);
    }

    static {
        for (EnumType type : EnumType.values()) {
            files.put(type, new ArrayList());
        }
    }
}

