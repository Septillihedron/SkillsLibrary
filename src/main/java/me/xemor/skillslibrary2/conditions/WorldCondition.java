package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.comparison.SetData;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

import java.util.concurrent.CompletableFuture;

@JsonTypeData(value = "WORLD", description = "Checks if the world that the user, target entity, or location is in is one of the listed worlds")
public class WorldCondition extends Condition implements EntityCondition, TargetCondition, LocationCondition {

    @JsonPropertyWithDefault
    private SetData<String> worlds = new SetData<>();

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Location location) {
        return SkillsLibrary.getFoliaHacks().runASAP(location, () -> worlds.inSet(location.getWorld().getName()));
    }

    @Override
    public boolean isTrue(Execution execution, Entity entity) {
        return worlds.inSet(entity.getWorld().getName());
    }

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Entity target) {
        return SkillsLibrary.getFoliaHacks().runASAP(target, () -> worlds.inSet(target.getWorld().getName()));
    }
}
