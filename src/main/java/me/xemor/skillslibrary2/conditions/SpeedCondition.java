package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.comparison.RangeData;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

import java.util.concurrent.CompletableFuture;

@JsonTypeData(value = "SPEED", description = "Checks whether the speed of the user or target entity is in the range")
public class SpeedCondition extends Condition implements EntityCondition, TargetCondition {

    @JsonPropertyWithDefault
    @JsonAlias("speed")
    @JsonPropertyDescription("The speed range to check againts")
    private RangeData speedRange;

    @Override
    public boolean isTrue(Execution execution, Entity entity) {
        double speed = entity.getVelocity().distance(new Vector(0, 0, 0));
        return this.speedRange.isInRange(speed);
    }

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Entity target) {
        return SkillsLibrary.getFoliaHacks().runASAP(target, () -> isTrue(execution, target));
    }
}
