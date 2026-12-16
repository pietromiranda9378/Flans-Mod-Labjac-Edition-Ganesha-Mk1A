package dev.steelpact.taparmors.client;

import dev.steelpact.taparmors.TapArmorsMod;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;

import javax.annotation.Nullable;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class TapMeshLoader {
    private static final Map<String, Optional<TapMesh>> CACHE = new ConcurrentHashMap<>();

    @Nullable
    public static TapMesh get(String meshId) {
        if (meshId == null || meshId.isEmpty()) {
            return null;
        }
        return CACHE.computeIfAbsent(meshId, id -> {
            ResourceLocation loc = ResourceLocation.fromNamespaceAndPath(TapArmorsMod.MOD_ID, "meshes/" + id + ".tapmesh");
            Optional<Resource> res = Minecraft.getInstance().getResourceManager().getResource(loc);
            if (res.isEmpty()) {
                return Optional.empty();
            }
            try (DataInputStream dis = new DataInputStream(new BufferedInputStream(res.get().open()))) {
                return Optional.of(TapMesh.read(dis));
            } catch (Exception e) {
                return Optional.empty();
            }
        }).orElse(null);
    }
}
