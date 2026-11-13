/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.handler;

import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class MultiblockHandler {
    public static int[] uni = new int[]{3, 0, 4, 4, 4, 4};
    public static int[] hesco = new int[]{2, 0, 1, 0, 1, 0};
    public static int[] wall = new int[]{3, 0, 0, 0, 1, 1};
    public static int[] berlin = new int[]{5, 0, 0, 0, 1, 1};
    public static int[] tent = new int[]{2, 0, 2, 2, 2, 2};
    public static int[] statue = new int[]{3, 0, 1, 1, 1, 1};
    public static int[] mill = new int[]{5, 0, 1, 1, 1, 1};
    public static int[] furnace = new int[]{4, 0, 1, 1, 1, 1};
    public static int[] mine = new int[]{3, 0, 2, 2, 1, 1};
    public static int[] windmill = new int[]{31, 0, 1, 1, 1, 1};
    public static int[] turbine = new int[]{1, 0, 3, 1, 1, 1};

    public static boolean checkSpace(World world, int x, int y, int z, int[] dim, int ox, int oy, int oz, ForgeDirection dir) {
        if (dim == null || dim.length != 6) {
            return false;
        }
        int count = 0;
        int[] rot = MultiblockHandler.rotate(dim, dir);
        for (int a = x - rot[4]; a <= x + rot[5]; ++a) {
            for (int b = y - rot[1]; b <= y + rot[0]; ++b) {
                for (int c = z - rot[2]; c <= z + rot[3]; ++c) {
                    if (a == ox && b == oy && c == oz) continue;
                    if (!world.func_147439_a(a, b, c).func_149742_c(world, a, b, c)) {
                        return false;
                    }
                    if (++count <= 2000) continue;
                    System.out.println("checkspace: ded " + a + " " + b + " " + c + " " + x + " " + y + " " + z);
                    return false;
                }
            }
        }
        return true;
    }

    public static void fillSpace(World world, int x, int y, int z, int[] dim, Block block, ForgeDirection dir) {
        if (dim == null || dim.length != 6) {
            return;
        }
        int count = 0;
        int[] rot = MultiblockHandler.rotate(dim, dir);
        for (int a = x - rot[4]; a <= x + rot[5]; ++a) {
            for (int b = y - rot[1]; b <= y + rot[0]; ++b) {
                for (int c = z - rot[2]; c <= z + rot[3]; ++c) {
                    int meta = 0;
                    if (b < y) {
                        meta = ForgeDirection.DOWN.ordinal();
                    } else if (b > y) {
                        meta = ForgeDirection.UP.ordinal();
                    } else if (a < x) {
                        meta = ForgeDirection.WEST.ordinal();
                    } else if (a > x) {
                        meta = ForgeDirection.EAST.ordinal();
                    } else if (c < z) {
                        meta = ForgeDirection.NORTH.ordinal();
                    } else {
                        if (c <= z) continue;
                        meta = ForgeDirection.SOUTH.ordinal();
                    }
                    world.func_147465_d(a, b, c, block, meta, 3);
                    if (++count <= 2000) continue;
                    System.out.println("fillspace: ded " + a + " " + b + " " + c + " " + x + " " + y + " " + z);
                    return;
                }
            }
        }
    }

    @Deprecated
    public static void emptySpace(World world, int x, int y, int z, int[] dim, Block block, ForgeDirection dir) {
        if (dim == null || dim.length != 6) {
            return;
        }
        int count = 0;
        System.out.println("emptyspace is deprecated and shouldn't even be executed");
        int[] rot = MultiblockHandler.rotate(dim, dir);
        for (int a = x - rot[4]; a <= x + rot[5]; ++a) {
            for (int b = y - rot[1]; b <= y + rot[0]; ++b) {
                for (int c = z - rot[2]; c <= z + rot[3]; ++c) {
                    if (world.func_147439_a(a, b, c) == block) {
                        world.func_147468_f(a, b, c);
                    }
                    if (++count <= 2000) continue;
                    System.out.println("emptyspace: ded " + a + " " + b + " " + c);
                    return;
                }
            }
        }
    }

    public static int[] rotate(int[] dim, ForgeDirection dir) {
        if (dim == null) {
            return null;
        }
        if (dir == ForgeDirection.SOUTH) {
            return dim;
        }
        if (dir == ForgeDirection.NORTH) {
            return new int[]{dim[0], dim[1], dim[3], dim[2], dim[5], dim[4]};
        }
        if (dir == ForgeDirection.EAST) {
            return new int[]{dim[0], dim[1], dim[5], dim[4], dim[2], dim[3]};
        }
        if (dir == ForgeDirection.WEST) {
            return new int[]{dim[0], dim[1], dim[4], dim[5], dim[3], dim[2]};
        }
        return dim;
    }
}

