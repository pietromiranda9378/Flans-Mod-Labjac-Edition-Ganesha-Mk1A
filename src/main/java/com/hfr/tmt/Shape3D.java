/*
 * Decompiled with CFR 0.152.
 */
package com.hfr.tmt;

import com.hfr.tmt.PositionTransformVertex;
import com.hfr.tmt.TexturedPolygon;

public class Shape3D {
    public PositionTransformVertex[] vertices;
    public TexturedPolygon[] faces;

    public Shape3D(PositionTransformVertex[] verts, TexturedPolygon[] poly) {
        this.vertices = verts;
        this.faces = poly;
    }
}

