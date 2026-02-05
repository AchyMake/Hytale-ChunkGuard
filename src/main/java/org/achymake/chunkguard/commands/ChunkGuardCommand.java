package org.achymake.chunkguard.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;

public class ChunkGuardCommand extends AbstractPlayerCommand {
    public ChunkGuardCommand() {
        super("chunkguard", "chunkguard command", false);
        requirePermission("chunkguard.command.chunkguard");
        addSubCommand(new ChunkGuardBuilderCommand());
        addSubCommand(new ChunkGuardProtectCommand());
        addSubCommand(new ChunkGuardUnprotectCommand());
        addAliases("cg");
    }
    protected void execute(@Nonnull CommandContext context,
                           @Nonnull Store<EntityStore> store,
                           @Nonnull Ref<EntityStore> ref,
                           @Nonnull PlayerRef playerRef,
                           @Nonnull World world) {
    }
}