package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.comparison.RangeData;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;

@JsonTypeData(value = "TIME", description = "Checks the relative in-game time (time of day) of the world that the player is in against the range. Measured in milli-hours or hours*1000")
public class TimeCondition extends Condition implements EntityCondition {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("A range for time")
    private RangeData time = new RangeData();

    @Override
    public boolean isTrue(Execution execution, Entity entity) {
        long time = entity.getWorld().getTime();
        return this.time.isInRange(time);
    }
}
