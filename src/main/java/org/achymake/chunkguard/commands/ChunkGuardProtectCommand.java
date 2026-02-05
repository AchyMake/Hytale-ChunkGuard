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
import java.awt.Color;

public class ChunkGuardProtectCommand extends AbstractPlayerCommand {
    private ChunkGuard getInstance() {
        return ChunkGuard.getInstance();
    }
    private ChunkHandler getChunkHandler() {
        return getInstance().getChunkHandler();
    }
    public ChunkGuardProtectCommand() {
        super("protect", "chunkguard protect command", false);
        requirePermission("chunkguard.command.chunkguard");
    }
    protected void execute(@Nonnull CommandContext context,
                           @Nonnull Store<EntityStore> store,
                           @Nonnull Ref<EntityStore> ref,
                           @Nonnull PlayerRef playerRef,
                           @Nonnull World world) {
        var pos = playerRef.getTransform().getPosition();
        var x = pos.getX();
        var z = pos.getZ();
        var chunkLong = getChunkHandler().getChunk(x, z);
        if (!getChunkHandler().isProtected(world, chunkLong)) {
            if (getChunkHandler().setProtected(world, chunkLong)) {
                playerRef.sendMessage(Message.raw("You protected a chunk").color(Color.ORANGE));
            }
        } else playerRef.sendMessage(Message.join(
                Message.raw("Chunk is already protected by ").color(Color.RED),
                Message.raw(world.getName())
        ));
    }
}
