package org.achymake.chunkguard.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.achymake.chunkguard.ChunkGuard;
import org.achymake.chunkguard.handlers.ChunkHandler;

import javax.annotation.Nonnull;
import java.awt.*;

public class ChunkGuardBuilderCommand extends AbstractPlayerCommand {
    private ChunkGuard getInstance() {
        return ChunkGuard.getInstance();
    }
    private ChunkHandler getChunkHandler() {
        return getInstance().getChunkHandler();
    }
    public ChunkGuardBuilderCommand() {
        super("builder", "chunkguard builder command", false);
        requirePermission("chunkguard.command.chunkguard");
        addAliases("b");
    }
    protected void execute(@Nonnull CommandContext context,
                           @Nonnull Store<EntityStore> store,
                           @Nonnull Ref<EntityStore> ref,
                           @Nonnull PlayerRef playerRef,
                           @Nonnull World world) {
        var uuid = playerRef.getUuid();
        if (getChunkHandler().setBuilder(uuid, !getChunkHandler().isBuilder(uuid))) {
            playerRef.sendMessage(Message.raw("You can now build on protected").color(Color.ORANGE));
        } else playerRef.sendMessage(Message.raw("You can no longer build on protected").color(Color.ORANGE));
    }
}
