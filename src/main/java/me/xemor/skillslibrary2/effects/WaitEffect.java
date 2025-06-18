package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.Duration;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;

@JsonTypeData(value = "WAIT", description = "Acts like a trigger. \nWaits a duration of time before it triggers")
public class WaitEffect extends WrapperEffect implements EntityEffect, TargetEffect, ComplexLocationEffect, ItemStackEffect {

    @JsonPropertyWithDefault
    @JsonAlias("delay")
    @JsonPropertyDescription("The delay time in seconds (1 is 20 ticks)")
    private Duration ticksDelay = new Duration(20D);

    @Override
    public void useEffect(Execution execution, Entity entity) {
        SkillsLibrary.getFoliaHacks().getScheduling().entitySpecificScheduler(entity).runDelayed(
                () -> handleEffects(execution, entity),
                () -> {},
                ticksDelay.getDurationInTicks().orElse(1L)
        );
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        SkillsLibrary.getFoliaHacks().getScheduling().entitySpecificScheduler(target).runDelayed(
                () -> handleEffects(execution, entity, target),
                () -> {},
                ticksDelay.getDurationInTicks().orElse(1L)
        );
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Location location) {
        SkillsLibrary.getFoliaHacks().getScheduling().regionSpecificScheduler(location).runDelayed(
                () -> handleEffects(execution, entity, location),
                ticksDelay.getDurationInTicks().orElse(1L)
        );
    }

    @Override
    public void useEffect(Execution execution, Entity entity, ItemStack item) {
        SkillsLibrary.getFoliaHacks().getScheduling().entitySpecificScheduler(entity).runDelayed(
                () -> handleEffects(execution, entity, item),
                () -> {},
                ticksDelay.getDurationInTicks().orElse(1L)
        );
    }
}
