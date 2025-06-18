package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;

import java.util.concurrent.CompletableFuture;

@JsonTypeData(value = "WEATHER", description = "Checks if the world that the user is in has a storm")
public class WeatherCondition extends Condition implements EntityCondition, LocationCondition {

    @Override
    public boolean isTrue(Execution execution, Entity boss) {
        World world = boss.getWorld();
        return world.hasStorm();
    }

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Location location) {
        return SkillsLibrary.getFoliaHacks().runASAP(location, () -> location.getWorld().hasStorm());
    }
}
