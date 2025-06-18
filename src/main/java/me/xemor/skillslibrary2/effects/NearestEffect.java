package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@JsonTypeData(value = "NEAREST", description = "Acts like a trigger. \nTriggers for the nearest entity in the radius. \nThe target entity will be set as the nearest entity")
public class NearestEffect extends WrapperEffect implements EntityEffect, TargetEffect, ComplexLocationEffect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The maximum distance to the entity")
    private double radius = 5;

    @Override
    public void useEffect(Execution execution, Entity entity, Location location) {
        getNearest(execution, entity, location).thenAccept((nearest) -> {
            if (nearest == null) return;
            handleEffects(execution, entity, nearest);
        });
    }

    @Override
    public void useEffect(Execution execution, Entity entity) {
        getNearest(execution, entity, entity.getLocation()).thenAccept((nearest) -> {
            if (nearest == null) return;
            handleEffects(execution, entity, nearest);
        });
    }

    @Override
    public void useEffect(Execution execution, Entity livingEntity, Entity target) {
        getNearest(execution, livingEntity, target.getLocation()).thenAccept((nearest) -> {
            if (nearest == null) return;
            handleEffects(execution, livingEntity, nearest);
        });
    }

    @NotNull
    public CompletableFuture<LivingEntity> getNearest(Execution execution, Entity livingEntity, Location location) {
        CompletableFuture<LivingEntity> completableFuture = new CompletableFuture<>();
        SkillsLibrary.getFoliaHacks().runASAP(location, () -> {
            World world = location.getWorld();
            List<Entity> entities = new ArrayList<>(world.getNearbyEntities(location, radius, radius, radius));
            entities.removeIf((entity -> !(entity instanceof LivingEntity)));
            if (entities.isEmpty()) {
                return;
            }
            SkillsLibrary.getFoliaHacks().runASAP(livingEntity, () -> {
                CompletableFuture[] futures = entities
                        .stream()
                        .map((entity) -> getConditions().ANDConditions(execution, livingEntity, false, entity))
                        .toArray(CompletableFuture[]::new);
                CompletableFuture.allOf(
                        futures
                ).thenAccept((result) -> {
                    List<Entity> filteredEntities = new ArrayList<>();
                    for (int i = 0; i < futures.length; i++) {
                        Entity entity = entities.get(i);
                        // This is always true, we've just lost the generic information due to the stream
                        CompletableFuture<Boolean> future = (CompletableFuture<Boolean>) futures[i];
                        try {
                            if (future.get()) {
                                filteredEntities.add(entity);
                            }
                        } catch (InterruptedException | ExecutionException e) {
                            SkillsLibrary.getInstance().getLogger().severe("This should never happen. Contact the developer of SkillsLibrary if you see this error.");
                        }
                    }
                    completableFuture.complete((LivingEntity) Collections.min(filteredEntities, Comparator.comparingDouble(entity -> entity.getLocation().distanceSquared(location))));
                });
            });
        });
        return completableFuture;
    }

}
