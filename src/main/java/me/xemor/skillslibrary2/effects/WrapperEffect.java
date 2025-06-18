package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.conditions.ConditionList;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;

@JsonTypeData(value = "WRAPPER", description = "Acts like a trigger")
public abstract class WrapperEffect extends Effect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The list of conditions")
    private ConditionList conditions = new ConditionList();
    @JsonPropertyWithDefault
    @JsonPropertyDescription("The list of effects")
    private EffectList effects = new EffectList();

    public void handleEffects(Execution execution, Entity entity, Object... objects) {
        conditions.ANDConditions(execution, entity, false, objects).thenApply((b) -> {
            if (b) effects.handleExactEffects(execution, entity, objects);
            return b;
        });
    }

    public ConditionList getConditions() {
        return conditions;
    }

    public EffectList getEffects() {
        return effects;
    }
}
