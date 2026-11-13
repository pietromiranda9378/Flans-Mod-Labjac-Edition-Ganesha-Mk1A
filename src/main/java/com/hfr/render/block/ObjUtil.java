/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.util.IIcon
 *  net.minecraft.util.Vec3
 *  net.minecraftforge.client.model.obj.Face
 *  net.minecraftforge.client.model.obj.GroupObject
 *  net.minecraftforge.client.model.obj.TextureCoordinate
 *  net.minecraftforge.client.model.obj.Vertex
 *  net.minecraftforge.client.model.obj.WavefrontObject
 */
package com.hfr.render.block;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.IIcon;
import net.minecraft.util.Vec3;
import net.minecraftforge.client.model.obj.Face;
import net.minecraftforge.client.model.obj.GroupObject;
import net.minecraftforge.client.model.obj.TextureCoordinate;
import net.minecraftforge.client.model.obj.Vertex;
import net.minecraftforge.client.model.obj.WavefrontObject;

public class ObjUtil {
    public static void renderWithIcon(WavefrontObject model, IIcon icon, Tessellator tes, float rot, boolean shadow) {
        for (GroupObject go : model.groupObjects) {
            for (Face f : go.faces) {
                Vertex n = f.faceNormal;
                tes.func_78375_b(n.x, n.y, n.z);
                if (shadow) {
                    float brightness = (n.y + 1.0f) * 0.65f;
                    if (brightness < 0.45f) {
                        brightness = 0.45f;
                    }
                    tes.func_78386_a(brightness, brightness, brightness);
                }
                for (int i = 0; i < f.vertices.length; ++i) {
                    Vertex v = f.vertices[i];
                    Vec3 vec = Vec3.func_72443_a((double)v.x, (double)v.y, (double)v.z);
                    vec.func_72442_b(rot);
                    double x = vec.field_72450_a;
                    double y = vec.field_72448_b;
                    double z = vec.field_72449_c;
                    TextureCoordinate t = f.textureCoordinates[i];
                    tes.func_78374_a(x, y, z, (double)icon.func_94214_a((double)t.u * 16.0), (double)icon.func_94207_b((double)t.v * 16.0));
                    if (i % 3 != 2) continue;
                    tes.func_78374_a(x, y, z, (double)icon.func_94214_a((double)t.u * 16.0), (double)icon.func_94207_b((double)t.v * 16.0));
                }
            }
        }
    }
}

