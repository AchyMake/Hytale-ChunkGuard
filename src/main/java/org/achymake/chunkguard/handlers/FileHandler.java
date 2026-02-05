package org.achymake.chunkguard.handlers;

import com.google.gson.Gson;
import com.hypixel.hytale.server.core.universe.Universe;
import org.achymake.chunkguard.files.ChunkGuardConfig;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class FileHandler {
    public File getFile(String path) {
        return new File(path);
    }
    public FileReader getFileReader(String path) throws FileNotFoundException {
        return new FileReader(path);
    }
    public FileWriter getFileWriter(String path) throws IOException {
        return new FileWriter(path);
    }
    public Gson getGson() {
        return new Gson();
    }
    public void createFolder(String path) {
        var file = getFile(path);
        if (file.exists())return;
        file.mkdir();
    }
    private void createConfig() {
        if (getFile("mods/ChunkGuard/config.json").exists())return;
        var whiteListed = new HashMap<String, ArrayList<String>>();
        var hostiles = new ArrayList<String>();
        hostiles.add("Rat");
        hostiles.add("Zombie");
        hostiles.add("Skeleton");
        hostiles.add("Outlander_Hunter");
        hostiles.add("Outlander_Berserker");
        hostiles.add("Leopard_Snow");
        whiteListed.put("Damage", hostiles);
        var useBlock = new ArrayList<String>();
        useBlock.add("Furniture_Ancient_Door");
        useBlock.add("*Furniture_Ancient_Door_State_Definitions_OpenDoorOut");
        useBlock.add("*Furniture_Ancient_Door_State_Definitions_OpenDoorIn");
        useBlock.add("*Furniture_Ancient_Door_State_Definitions_CloseDoorOut");
        useBlock.add("*Furniture_Ancient_Door_State_Definitions_CloseDoorIn");
        useBlock.add("Furniture_Village_Chest_Small");
        useBlock.add("*Furniture_Village_Chest_Small_State_Definitions_CloseWindow");
        useBlock.add("Furniture_Dungeon_Chest_Epic");
        useBlock.add("*Furniture_Dungeon_Chest_Epic_State_Definitions_CloseWindow");
        whiteListed.put("UseBlock", useBlock);
        var breakBlock = new ArrayList<String>();
        breakBlock.add("Furniture_Ancient_Barrel");
        breakBlock.add("Furniture_Ancient_Crate");
        whiteListed.put("BreakBlock", breakBlock);
        try (var writer = getFileWriter("mods/ChunkGuard/config.json")) {
            getGson().toJson(new ChunkGuardConfig(whiteListed), writer);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private void createWorlds() {
        Universe.get().getWorlds().values().forEach(world ->
                createFolder("mods/ChunkGuard/world/" + world.getName()));
    }
    public void create() {
        if (!getFile("mods/ChunkGuard").exists()) {
            createFolder("mods/ChunkGuard");
            createConfig();
            createFolder("mods/ChunkGuard/world");
            createWorlds();
        }
    }
}
