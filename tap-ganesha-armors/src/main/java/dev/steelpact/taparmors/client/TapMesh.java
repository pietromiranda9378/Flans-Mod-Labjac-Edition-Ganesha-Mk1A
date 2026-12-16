package dev.steelpact.taparmors.client;

import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TapMesh {
    public static final int MAGIC = 0x5441504D;

    public static final int PART_HEAD = 0;
    public static final int PART_BODY = 1;
    public static final int PART_LEFT_ARM = 2;
    public static final int PART_RIGHT_ARM = 3;
    public static final int PART_LEFT_LEG = 4;
    public static final int PART_RIGHT_LEG = 5;
    public static final int PART_SKIRT_FRONT = 6;
    public static final int PART_SKIRT_REAR = 7;

    public static class Quad {
        public final float nx, ny, nz;
        public final float[] vx = new float[4];
        public final float[] vy = new float[4];
        public final float[] vz = new float[4];
        public final float[] vu = new float[4];
        public final float[] vv = new float[4];

        public Quad(float nx, float ny, float nz) {
            this.nx = nx;
            this.ny = ny;
            this.nz = nz;
        }
    }

    @SuppressWarnings("unchecked")
    public final List<Quad>[] parts = new List[8];

    private TapMesh() {
        for (int i = 0; i < 8; i++) {
            parts[i] = new ArrayList<>();
        }
    }

    public static TapMesh read(DataInputStream dis) throws IOException {
        int magic = dis.readInt();
        if (magic != MAGIC) {
            throw new IOException("Invalid TAPMesh magic: 0x" + Integer.toHexString(magic));
        }
        short version = dis.readShort();
        if (version != 1) {
            throw new IOException("Unsupported TAPMesh version: " + version);
        }
        TapMesh mesh = new TapMesh();
        for (int p = 0; p < 8; p++) {
            int count = dis.readInt();
            List<Quad> list = new ArrayList<>(count);
            for (int q = 0; q < count; q++) {
                float nx = dis.readFloat();
                float ny = dis.readFloat();
                float nz = dis.readFloat();
                Quad quad = new Quad(nx, ny, nz);
                for (int i = 0; i < 4; i++) {
                    quad.vx[i] = dis.readFloat();
                    quad.vy[i] = dis.readFloat();
                    quad.vz[i] = dis.readFloat();
                    quad.vu[i] = dis.readFloat();
                    quad.vv[i] = dis.readFloat();
                }
                list.add(quad);
            }
            mesh.parts[p] = list;
        }
        return mesh;
    }
}
