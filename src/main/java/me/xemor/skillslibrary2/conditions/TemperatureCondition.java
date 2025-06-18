package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonAlias;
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

@JsonTypeData(value = "TEMPERATURE", description = "Checks if the location or the location of the user or target entity is in the range")
public class TemperatureCondition extends Condition implements EntityCondition, TargetCondition, LocationCondition {

    @JsonPropertyWithDefault
    @JsonAlias("temperature")
    @JsonPropertyDescription("The range of temperature, from -1 to 1")
    private RangeData temperatureRange;

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Location location) {
        return SkillsLibrary.getFoliaHacks().runASAP(location, () -> temperatureRange.isInRange(location.getBlock().getTemperature()));
    }

    @Override
    public boolean isTrue(Execution execution, Entity entity) {
        return temperatureRange.isInRange(entity.getLocation().getBlock().getTemperature());
    }

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Entity target) {
        return isTrue(execution, entity, target.getLocation());
    }

}
