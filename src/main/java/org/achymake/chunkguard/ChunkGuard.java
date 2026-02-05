package org.achymake.chunkguard;

import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import org.achymake.chunkguard.commands.*;
import org.achymake.chunkguard.handlers.*;
import org.achymake.chunkguard.system.*;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class ChunkGuard extends JavaPlugin {
    private static ChunkGuard instance;
    private ChunkHandler chunkHandler;
    private EntityHandler entityHandler;
    private FileHandler fileHandler;
    private UniverseHandler universeHandler;
    public ChunkGuard(@NonNullDecl JavaPluginInit init) {
        super(init);
    }
    @Override
    protected void setup() {
        super.setup();
        instance = this;
        chunkHandler = new ChunkHandler();
        entityHandler = new EntityHandler();
        fileHandler = new FileHandler();
        universeHandler = new UniverseHandler();
        getFileHandler().create();
        commands();
        events();
    }
    private void commands() {
        var commandRegistry = getCommandRegistry();
        commandRegistry.registerCommand(new ChunkGuardCommand());
    }
    private void events() {
        var entityStoreRegistry = getEntityStoreRegistry();
        entityStoreRegistry.registerSystem(new BreakBlock());
        entityStoreRegistry.registerSystem(new DamageBlock());
        entityStoreRegistry.registerSystem(new DamageEvent());
        entityStoreRegistry.registerSystem(new PlaceBlock());
        entityStoreRegistry.registerSystem(new UseBlock());
        getCodecRegistry(Interaction.CODEC).register("UseBlock_ChunkGuard", PlayerInteractSystem.class, PlayerInteractSystem.CODEC);
    }
    @Override
    protected void shutdown() {
        super.shutdown();
    }
    public UniverseHandler getUniverseHandler() {
        return universeHandler;
    }
    public FileHandler getFileHandler() {
        return fileHandler;
    }
    public EntityHandler getEntityHandler() {
        return entityHandler;
    }
    public ChunkHandler getChunkHandler() {
        return chunkHandler;
    }
    public static ChunkGuard getInstance() {
        return instance;
    }
}