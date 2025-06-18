package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;

import java.util.concurrent.CompletableFuture;

@JsonTypeData(value = "WRAPPER", description = "Checks if all inside conditions are true")
public abstract class WrapperCondition extends Condition {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The conditions to check")
    private ConditionList conditions = new ConditionList();

    public CompletableFuture<Boolean> handleConditions(Execution execution, Entity entity, Object... objects) {
        return conditions.ANDConditions(execution, entity, false, objects);
    }

    public ConditionList getConditions() {
        return conditions;
    }
}
