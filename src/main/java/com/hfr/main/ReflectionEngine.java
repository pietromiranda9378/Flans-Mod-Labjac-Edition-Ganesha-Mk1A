/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.ReflectionHelper
 */
package com.hfr.main;

import com.hfr.main.MainRegistry;
import cpw.mods.fml.relauncher.ReflectionHelper;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class ReflectionEngine {
    public static List<Field> crackOpenAColdOne(Class<?> type, Class<?> clazz) {
        ArrayList<Field> fields = new ArrayList<Field>();
        for (Field field : clazz.getFields()) {
            if (!field.getType().isAssignableFrom(type)) continue;
            fields.add(field);
        }
        if (clazz.getSuperclass() != null) {
            fields.addAll(ReflectionEngine.crackOpenAColdOne(type, clazz.getSuperclass()));
        }
        return fields;
    }

    public static void setDoubleToZero(Object o, String name) {
        Class<?> clazz = o.getClass();
        while (clazz.getSuperclass() != null) {
            try {
                Field type = ReflectionHelper.findField(o.getClass(), (String[])new String[]{name});
                Object val = type.get(o);
                if (val != null && val instanceof Double) {
                    type.setDouble(o, 0.0);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            clazz = clazz.getSuperclass();
        }
    }

    public static List<Object> pryObjectsFromFieldList(List<Field> fields, Object o) {
        ArrayList<Object> objects = new ArrayList<Object>();
        for (Field field : fields) {
            try {
                objects.add(field.get(o));
            }
            catch (Exception exception) {}
        }
        return objects;
    }

    public static <T> T hasValue(Object e, Class<T> ret, String name, T def) {
        if (e == null) {
            return def;
        }
        Class<?> clazz = e.getClass();
        while (clazz.getSuperclass() != null) {
            try {
                Field type = ReflectionHelper.findField(clazz, (String[])new String[]{name});
                Object val = type.get(e);
                if (val != null) {
                    return (T)val;
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            clazz = clazz.getSuperclass();
        }
        return def;
    }

    public static Object getVehicleFromSeat(Object e) {
        if (e == null || !MainRegistry.enableRadar) {
            return null;
        }
        Object driveable = ReflectionEngine.hasValue(e, Object.class, "driveable", null);
        if (driveable == null) {
            return null;
        }
        return driveable;
    }
}

