package org.achymake.chunkguard.handlers;

import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import org.achymake.chunkguard.ChunkGuard;
import org.achymake.chunkguard.files.ChunkGuardConfig;

import java.io.IOException;
import java.util.Collection;

public class UniverseHandler {
    private ChunkGuard getInstance() {
        return ChunkGuard.getInstance();
    }
    private FileHandler getFileHandler() {
        return getInstance().getFileHandler();
    }
    public Universe getUniverse() {
        return Universe.get();
    }
    public Collection<World> getWorlds() {
        return getUniverse().getWorlds().values();
    }
    public World getWorld(String worldName) {
        return getUniverse().getWorld(worldName);
    }
    public boolean isWhitelisted(String category, String id) {
        try (var reader = getFileHandler().getFileReader("mods/ChunkGuard/config.json")) {
            var json = getFileHandler().getGson().fromJson(reader, ChunkGuardConfig.class);
            return json.Whitelisted().get(category).contains(id);
        } catch (IOException e) {
            return false;
        }
    }
}
