package org.achymake.chunkguard.system;

import com.hypixel.hytale.component.*;
import com.hypixel.hytale.component.dependency.Dependency;
import com.hypixel.hytale.component.dependency.RootDependency;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.modules.entity.component.TransformComponent;
import com.hypixel.hytale.server.core.modules.entity.damage.Damage;
import com.hypixel.hytale.server.core.modules.entity.damage.DamageModule;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.npc.entities.NPCEntity;
import org.achymake.chunkguard.ChunkGuard;
import org.achymake.chunkguard.handlers.ChunkHandler;
import org.achymake.chunkguard.handlers.EntityHandler;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import java.awt.Color;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

public class DamageEvent extends EntityEventSystem<EntityStore, Damage> {
    private ChunkGuard getInstance() {
        return ChunkGuard.getInstance();
    }
    private ChunkHandler getChunkHandler() {
        return getInstance().getChunkHandler();
    }
    private EntityHandler getEntityHandler() {
        return getInstance().getEntityHandler();
    }
    public DamageEvent() {
        super(Damage.class);
    }
    @NonNullDecl
    public Set<Dependency<EntityStore>> getDependencies() {
        return Collections.singleton(RootDependency.first());
    }
    @Override
    public Query<EntityStore> getQuery() {
        return Archetype.empty();
    }
    public void handle(int index,
                       @NonNullDecl ArchetypeChunk<EntityStore> archetypeChunk,
                       @NonNullDecl Store<EntityStore> store,
                       @NonNullDecl CommandBuffer<EntityStore> commandBuffer,
                       @NonNullDecl Damage event) {
        var ref = archetypeChunk.getReferenceTo(index);
        var victim = store.getComponent(ref, Objects.requireNonNull(NPCEntity.getComponentType()));
        if (victim == null)return;
        if (event.getSource() instanceof Damage.EntitySource entitySource) {
            var attackerRef = entitySource.getRef();
            if (!attackerRef.isValid())return;
            var attackerStore = attackerRef.getStore();
            var attackerPlayerRef = attackerStore.getComponent(attackerRef, PlayerRef.getComponentType());
            if (attackerPlayerRef == null)return;
            var victimRef = victim.getReference();
            if (victimRef == null)return;
            var victimStore = victimRef.getStore();
            var transformComponent = victimStore.getComponent(victimRef, TransformComponent.getComponentType());
            if (transformComponent == null)return;
            var pos = transformComponent.getPosition();
            var chunkLong = getChunkHandler().getChunk(pos.getX(), pos.getZ());
            var world = victimStore.getExternalData().getWorld();
            if (!getChunkHandler().isProtected(world, chunkLong))return;
            var uuid = attackerPlayerRef.getUuid();
            if (getChunkHandler().isBuilder(uuid))return;
            var npcID = victim.getNPCTypeId();
            if (npcID == null)return;
            if (!getEntityHandler().isLivestock(npcID))return;
            event.setCancelled(true);
            attackerPlayerRef.sendMessage(Message.join(
                    Message.raw("Chunk is protected by ").color(Color.RED),
                    Message.raw(world.getName())
            ));
        }
    }
    public SystemGroup<EntityStore> getGroup() {
        return DamageModule.get().getFilterDamageGroup();
    }
}
