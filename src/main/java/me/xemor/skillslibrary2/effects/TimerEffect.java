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

import java.util.concurrent.atomic.AtomicInteger;


/*
    This class was originally written by Creeves
 */
@JsonTypeData(value = "TIMER", description = "Acts like a trigger. \nTriggers for a number of times with a period and initial delay. \nTarget items will be forwarded")
public class TimerEffect extends WrapperEffect implements EntityEffect, TargetEffect, ComplexLocationEffect, ItemStackEffect {

    @JsonPropertyWithDefault
    @JsonAlias("delay")
    @JsonPropertyDescription("The initial delay in seconds (1 is 20 ticks)")
    private Duration ticksDelay = new Duration(1.0);
    @JsonPropertyWithDefault
    @JsonPropertyDescription("The delay between triggers in seconds (1 is 20 ticks)")
    private Duration period = new Duration(1.0);
    @JsonPropertyWithDefault
    @JsonAlias("numberOfRepeats")
    @JsonPropertyDescription("The number of times this trigger will trigger")
    private int repeats = 1;

    @Override
    public void useEffect(Execution execution, Entity entity) {
        AtomicInteger count = new AtomicInteger();
        SkillsLibrary.getFoliaHacks().getScheduling().entitySpecificScheduler(entity)
                .runAtFixedRate(
                        (task) -> {
                            handleEffects(execution, entity);
                            if (count.addAndGet(1) >= repeats) {
                                task.cancel();
                            }
                        },
                        () -> {},
                        ticksDelay.getDurationInTicks().orElse(1L),
                        period.getDurationInTicks().orElse(1L)
                );
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        AtomicInteger count = new AtomicInteger();
        SkillsLibrary.getFoliaHacks().getScheduling().entitySpecificScheduler(target)
                .runAtFixedRate(
                        (task) -> {
                            handleEffects(execution, entity, target);
                            if (count.addAndGet(1) >= repeats) {
                                task.cancel();
                            }
                        },
                        () -> {},
                        ticksDelay.getDurationInTicks().orElse(1L),
                        period.getDurationInTicks().orElse(1L)
                );
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Location location) {
        AtomicInteger count = new AtomicInteger();
        SkillsLibrary.getFoliaHacks().getScheduling().regionSpecificScheduler(location)
                .runAtFixedRate(
                        (task) -> {
                            handleEffects(execution, entity, location);
                            if (count.addAndGet(1) >= repeats) {
                                task.cancel();
                            }
                        },
                        ticksDelay.getDurationInTicks().orElse(1L),
                        period.getDurationInTicks().orElse(1L)
                );
    }

    @Override
    public void useEffect(Execution execution, Entity entity, ItemStack item) {
        AtomicInteger count = new AtomicInteger();
        SkillsLibrary.getFoliaHacks().getScheduling().entitySpecificScheduler(entity)
                .runAtFixedRate(
                        (task) -> {
                            handleEffects(execution, entity, item);
                            if (count.addAndGet(1) >= repeats) {
                                task.cancel();
                            }
                        },
                        () -> {},
                        ticksDelay.getDurationInTicks().orElse(1L),
                        period.getDurationInTicks().orElse(1L)
                );
    }
}