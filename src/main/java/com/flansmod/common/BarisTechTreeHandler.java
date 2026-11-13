/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bariss26.remastered.Ana
 *  com.google.common.collect.LinkedHashMultimap
 *  com.google.gson.ExclusionStrategy
 *  com.google.gson.FieldAttributes
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonObject
 *  cpw.mods.fml.common.Mod$EventHandler
 *  cpw.mods.fml.common.event.FMLInterModComms
 *  cpw.mods.fml.common.event.FMLInterModComms$IMCEvent
 *  cpw.mods.fml.common.event.FMLInterModComms$IMCMessage
 */
package com.flansmod.common;

import bariss26.remastered.Ana;
import com.google.common.collect.LinkedHashMultimap;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInterModComms;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;

public class BarisTechTreeHandler {
    private static final String BARISMODID = "barismodremaster";
    public static Gson gson = new GsonBuilder().setPrettyPrinting().setExclusionStrategies(new ExclusionStrategy[]{new ExclusionStrategy(){

        public boolean shouldSkipField(FieldAttributes f) {
            return f.getAnnotation(Skip.class) != null;
        }

        public boolean shouldSkipClass(Class<?> clazz) {
            return false;
        }
    }}).create();

    public static Object getModInstance() {
        return Ana.mod;
    }

    @Mod.EventHandler
    public void imcCallback(FMLInterModComms.IMCEvent event) {
        BarisTechTreeHandler._messageReceived(event);
    }

    private static void messageReceived(JsonObject o) {
    }

    private static void exampleSendMessage() {
        BarisPacket myCustomPacket = new BarisPacket();
        myCustomPacket.add("type", "addXP");
        myCustomPacket.add("parameter1", "air");
        myCustomPacket.add("parameter2", "RealIrenchin");
        myCustomPacket.add("parameter3", 12345);
        myCustomPacket.add("sentAt", System.currentTimeMillis());
        BarisTechTreeHandler.sendMessage(myCustomPacket);
        BarisPacket myCustomPacket2 = new BarisPacket();
        myCustomPacket2.add("you can", "put ( most likely ) anything");
        myCustomPacket2.add("string here", "anything here");
        myCustomPacket2.add("key", "value");
        myCustomPacket2.add("try to use", "basic stuff like primitives or basic arrays or basic lists");
        myCustomPacket2.add("random thing which will probably turn into a basic list interface", LinkedHashMultimap.create());
        BarisTechTreeHandler.sendMessage(myCustomPacket2);
    }

    public static void sendMessage(BarisPacket data) {
        FMLInterModComms.sendRuntimeMessage((Object)BarisTechTreeHandler.getModInstance(), (String)BARISMODID, (String)"", (String)gson.toJson((Object)data));
    }

    public static void _messageReceived(FMLInterModComms.IMCEvent event) {
        for (FMLInterModComms.IMCMessage imcMessage : event.getMessages()) {
            JsonObject o;
            if (!imcMessage.getSender().equals(BARISMODID) || !imcMessage.isStringMessage() || (o = (JsonObject)gson.fromJson(imcMessage.getStringValue(), JsonObject.class)) == null) continue;
            BarisTechTreeHandler.messageReceived(o);
        }
    }

    public static class BarisPacket {
        public HashMap<String, Object> elements = new HashMap();

        public void add(String key, Object value) {
            this.elements.put(key, value);
        }
    }

    private static class BarisPair {
        String left;
        Object right;

        private BarisPair(String left, Object right) {
            this.left = left;
            this.right = right;
        }
    }

    @Retention(value=RetentionPolicy.RUNTIME)
    @Target(value={ElementType.FIELD})
    public static @interface Skip {
    }
}

