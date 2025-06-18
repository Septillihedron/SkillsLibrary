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
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;

import java.util.concurrent.CompletableFuture;

@JsonTypeData(value = "LIGHT", description = "Checks the light level")
public class LightCondition extends Condition implements EntityCondition, TargetCondition, LocationCondition {

    @JsonPropertyWithDefault
    @JsonAlias("checkNaturalLight")
    @JsonPropertyDescription("Whether to check for natural/sky light")
    private boolean checkNatural = true;
    @JsonPropertyWithDefault
    @JsonAlias("checkBlockLight")
    @JsonPropertyDescription("Whether to check for block light")
    private boolean checkBlocks = true;
    @JsonPropertyWithDefault
    @JsonAlias("light")
    @JsonPropertyDescription("The range of light levels to compare against")
    private RangeData lightRange = new RangeData();

    @Override
    public boolean isTrue(Execution execution, Entity entity) {
        return isLight(entity.getLocation());
    }

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Entity target) {
        return isTrue(execution, entity, target.getLocation());
    }

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Location location) {
        return SkillsLibrary.getFoliaHacks().runASAP(location, () -> isLight(location));
    }

    public boolean isLight(Location location) {
        Block blockAt = location.getWorld().getBlockAt(location);
        byte light;
        if (checkNatural && checkBlocks) {
            light = blockAt.getLightLevel();
        }
        else if (checkNatural) {
            light = blockAt.getLightFromSky();
        } else if (checkBlocks) {
            light = blockAt.getLightFromBlocks();
        }
        else {
            return true;
        }
        return lightRange.isInRange(light);
    }
}
