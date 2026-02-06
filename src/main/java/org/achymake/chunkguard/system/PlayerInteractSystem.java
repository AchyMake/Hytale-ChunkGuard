package org.achymake.chunkguard.system;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.math.vector.Vector3i;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.client.SimpleBlockInteraction;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.client.UseBlockInteraction;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.achymake.chunkguard.ChunkGuard;
import org.achymake.chunkguard.handlers.ChunkHandler;
import org.achymake.chunkguard.handlers.UniverseHandler;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

import javax.annotation.Nonnull;
import java.awt.Color;

public class PlayerInteractSystem extends UseBlockInteraction {
    private ChunkGuard getInstance() {
        return ChunkGuard.getInstance();
    }
    private ChunkHandler getChunkHandler() {
        return getInstance().getChunkHandler();
    }
    private UniverseHandler getUniverseHandler() {
        return getInstance().getUniverseHandler();
    }
    @Nonnull
    public static final BuilderCodec<PlayerInteractSystem> USE_CODEC =
            BuilderCodec.builder(PlayerInteractSystem.class, PlayerInteractSystem::new, SimpleBlockInteraction.CODEC)
                    .documentation("Interaction Use Event")
                    .build();
    protected void interactWithBlock(@NonNullDecl World world,
                                     @NonNullDecl CommandBuffer<EntityStore> commandBuffer,
                                     @NonNullDecl InteractionType type,
                                     @NonNullDecl InteractionContext context,
                                     @NullableDecl ItemStack itemInHand,
                                     @NonNullDecl Vector3i targetBlock,
                                     @NonNullDecl CooldownHandler cooldownHandler) {
        if (type.equals(InteractionType.Use)) {
            var chunkLong = getChunkHandler().getChunk(targetBlock.x, targetBlock.z);
            if (getChunkHandler().isProtected(world, chunkLong)) {
                var ref = context.getEntity();
                var store = ref.getStore();
                var playerRef = store.getComponent(ref, PlayerRef.getComponentType());
                if (playerRef == null)return;
                var uuid = playerRef.getUuid();
                if (!getChunkHandler().isBuilder(uuid)) {
                    var block = world.getBlockType(targetBlock);
                    if (block == null)return;
                    var blockID = block.getId();
                    if (!getUniverseHandler().isWhitelisted("UseBlock", blockID)) {
                        var interactionManager = context.getInteractionManager();
                        if (interactionManager == null)return;
                        var chain = context.getChain();
                        if (chain == null)return;
                        interactionManager.cancelChains(chain);
                        playerRef.sendMessage(Message.join(
                                Message.raw("Chunk is protected by ").color(Color.RED),
                                Message.raw(world.getName())
                        ));
                    } else super.interactWithBlock(world, commandBuffer, type, context, itemInHand, targetBlock, cooldownHandler);
                } else super.interactWithBlock(world, commandBuffer, type, context, itemInHand, targetBlock, cooldownHandler);
            } else super.interactWithBlock(world, commandBuffer, type, context, itemInHand, targetBlock, cooldownHandler);
        } else super.interactWithBlock(world, commandBuffer, type, context, itemInHand, targetBlock, cooldownHandler);
    }
    protected void simulateInteractWithBlock(@NonNullDecl InteractionType type,
                                             @NonNullDecl InteractionContext context,
                                             @NullableDecl ItemStack itemInHand,
                                             @NonNullDecl World world,
                                             @NonNullDecl Vector3i targetBlock) {
        if (type.equals(InteractionType.Use)) {
            var chunkLong = getChunkHandler().getChunk(targetBlock.x, targetBlock.z);
            if (getChunkHandler().isProtected(world, chunkLong)) {
                var ref = context.getEntity();
                var store = ref.getStore();
                var playerRef = store.getComponent(ref, PlayerRef.getComponentType());
                if (playerRef == null)return;
                var uuid = playerRef.getUuid();
                if (!getChunkHandler().isBuilder(uuid)) {
                    var block = world.getBlockType(targetBlock);
                    if (block == null)return;
                    var blockID = block.getId();
                    if (!getUniverseHandler().isWhitelisted("UseBlock", blockID)) {
                        var interactionManager = context.getInteractionManager();
                        if (interactionManager == null)return;
                        var chain = context.getChain();
                        if (chain == null)return;
                        interactionManager.cancelChains(chain);
                        playerRef.sendMessage(Message.join(
                                Message.raw("Chunk is protected by ").color(Color.RED),
                                Message.raw(world.getName())
                        ));
                    } else super.simulateInteractWithBlock(type, context, itemInHand, world, targetBlock);
                } else super.simulateInteractWithBlock(type, context, itemInHand, world, targetBlock);
            } else super.simulateInteractWithBlock(type, context, itemInHand, world, targetBlock);
        } else super.simulateInteractWithBlock(type, context, itemInHand, world, targetBlock);
    }
}
