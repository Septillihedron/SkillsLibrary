package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.comparison.RangeData;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

import java.util.concurrent.CompletableFuture;

@JsonTypeData(value = "DISTANCE", description = "Checks if the distance between the user and target entity is in the range")
public class DistanceCondition extends Condition implements TargetCondition, LocationCondition {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The distance range in blocks")
    private RangeData distance = new RangeData();

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Entity target) {
        return SkillsLibrary.getFoliaHacks().runASAP(target, () -> isTrue(execution, entity, target.getLocation()));
    }

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Location location) {
        CompletableFuture<Boolean> future = new CompletableFuture<>();
        SkillsLibrary.getFoliaHacks().runASAP(entity, () -> {
            Location entityLocation = entity.getLocation();
            future.complete(distance.isInRange(entityLocation.distance(location)));
        });
        return future;
    }
}
