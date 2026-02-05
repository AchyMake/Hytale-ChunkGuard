package org.achymake.chunkguard.handlers;

import com.hypixel.hytale.math.util.ChunkUtil;
import com.hypixel.hytale.server.core.universe.world.World;
import org.achymake.chunkguard.ChunkGuard;
import org.achymake.chunkguard.files.ChunkConfig;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

public class ChunkHandler {
    private final ArrayList<UUID> builder = new ArrayList<>();
    private ChunkGuard getInstance() {
        return ChunkGuard.getInstance();
    }
    private FileHandler getFileHandler() {
        return getInstance().getFileHandler();
    }
    public File getWorldFolder(World world) {
        return getFileHandler().getFile("mods/ChunkGuard/world/" + world.getName());
    }
    public File getChunkFile(World world, long chunkLong) {
        return getFileHandler().getFile("mods/ChunkGuard/world/" + world.getName() + "/" + chunkLong + ".json");
    }
    public long getChunk(int x, int z) {
        return ChunkUtil.indexChunk(chunkCoordinate(x), chunkCoordinate(z));
    }
    public long getChunk(double x, double z) {
        return ChunkUtil.indexChunk(chunkCoordinate((int) x), chunkCoordinate((int) z));
    }
    public int chunkCoordinate(int value) {
        return ChunkUtil.chunkCoordinate(value);
    }
    public boolean isProtected(World world, long chunkLong) {
        return getChunkFile(world, chunkLong).exists();
    }
    public boolean setProtected(World world, long chunkLong) {
        try (var writer = getFileHandler().getFileWriter("mods/ChunkGuard/world/" + world.getName() + "/" + chunkLong + ".json")) {
            getFileHandler().getGson().toJson(new ChunkConfig(world.getWorldConfig().getUuid().toString()), writer);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
    public void unProtect(World world, long chunkLong) {
        var file = getFileHandler().getFile("mods/ChunkGuard/world/" + world.getName() + "/" + chunkLong + ".json");
        if (file.exists()) {
            file.delete();
        }
    }
    public boolean isBuilder(UUID uuid) {
        return getBuilder().contains(uuid);
    }
    public boolean setBuilder(UUID uuid, boolean value) {
        if (value) {
            getBuilder().add(uuid);
        } else getBuilder().remove(uuid);
        return isBuilder(uuid);
    }
    public ArrayList<UUID> getBuilder() {
        return builder;
    }
}
