package org.achymake.chunkguard.system;

import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.dependency.Dependency;
import com.hypixel.hytale.component.dependency.RootDependency;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.ecs.UseBlockEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.achymake.chunkguard.ChunkGuard;
import org.achymake.chunkguard.handlers.ChunkHandler;
import org.achymake.chunkguard.handlers.UniverseHandler;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import java.awt.*;
import java.util.Collections;
import java.util.Set;

public class UseBlock extends EntityEventSystem<EntityStore, UseBlockEvent.Pre> {
    private ChunkGuard getInstance() {
        return ChunkGuard.getInstance();
    }
    private ChunkHandler getChunkHandler() {
        return getInstance().getChunkHandler();
    }
    private UniverseHandler getUniverseHandler() {
        return getInstance().getUniverseHandler();
    }
    public UseBlock() {
        super(UseBlockEvent.Pre.class);
    }
    @NonNullDecl
    public Set<Dependency<EntityStore>> getDependencies() {
        return Collections.singleton(RootDependency.first());
    }
    @Override
    public Query<EntityStore> getQuery() {
        return PlayerRef.getComponentType();
    }
    @Override
    public void handle(int index,
                       @NonNullDecl ArchetypeChunk<EntityStore> archetypeChunk,
                       @NonNullDecl Store<EntityStore> store,
                       @NonNullDecl CommandBuffer<EntityStore> commandBuffer,
                       @NonNullDecl UseBlockEvent.Pre event) {
        var ref = archetypeChunk.getReferenceTo(index);
        var playerRef = commandBuffer.getComponent(ref, PlayerRef.getComponentType());
        if (playerRef == null)return;
        var vector3i = event.getTargetBlock();
        var chunkLong = getChunkHandler().getChunk(vector3i.x, vector3i.z);
        var world = commandBuffer.getExternalData().getWorld();
        if (!getChunkHandler().isProtected(world, chunkLong))return;
        var uuid = playerRef.getUuid();
        if (getChunkHandler().isBuilder(uuid))return;
        var blockID = event.getBlockType().getId();
        if (blockID == null)return;
        if (getUniverseHandler().isWhitelisted("UseBlock", blockID))return;
        var interactionContext = event.getContext();
        var interactionManager = interactionContext.getInteractionManager();
        if (interactionManager == null)return;
        var chain = interactionContext.getChain();
        if (chain == null)return;
        interactionManager.cancelChains(chain);
        event.setCancelled(true);
        playerRef.sendMessage(Message.join(
                Message.raw("Chunk is protected by ").color(Color.RED),
                Message.raw(world.getName())
        ));
    }
}
