package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.util.RayTraceResult;

import java.util.concurrent.CompletableFuture;

@JsonTypeData(value = "VISIBILITY", description = "Checks if the user has a direct line of sight to the target entity")
public class VisibilityCondition extends Condition implements TargetCondition {

    @JsonPropertyWithDefault
    @JsonAlias("distance")
    @JsonPropertyDescription("The maximum distance to the target entity")
    private double maxDistance = 16;

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Entity target) {
        return SkillsLibrary.getFoliaHacks().runASAP(entity, () -> {
            Location location = entity.getLocation();
            World world = location.getWorld();
            RayTraceResult rayTraceResult = world.rayTraceEntities(location, target.getLocation().subtract(location).toVector(), maxDistance, (other) -> target == other);
            return rayTraceResult.getHitEntity() != null;
        });
    }

}
