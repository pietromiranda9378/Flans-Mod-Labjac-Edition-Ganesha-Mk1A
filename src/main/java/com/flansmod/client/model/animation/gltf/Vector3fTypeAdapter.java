/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package com.flansmod.client.model.animation.gltf;

import com.flansmod.common.vector.Vector3f;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

public class Vector3fTypeAdapter
extends TypeAdapter<Vector3f> {
    public void write(JsonWriter out, Vector3f value) throws IOException {
        if (value == null) {
            out.nullValue();
            return;
        }
        out.beginArray();
        out.value((double)value.getX());
        out.value((double)value.getY());
        out.value((double)value.getZ());
        out.endArray();
    }

    public Vector3f read(JsonReader in) throws IOException {
        if (in.peek() == JsonToken.NULL) {
            in.nextNull();
            return null;
        }
        in.beginArray();
        float x = (float)in.nextDouble();
        float y = (float)in.nextDouble();
        float z = (float)in.nextDouble();
        in.endArray();
        return new Vector3f(x, y, z);
    }
}

