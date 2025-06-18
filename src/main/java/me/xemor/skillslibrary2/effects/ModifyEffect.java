package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import me.xemor.skillslibrary2.execution.Expression;
import org.bukkit.entity.Entity;
import org.bukkit.persistence.PersistentDataHolder;

import java.util.Map;

@JsonTypeData(value = "MODIFY", description = "Modifies a variable, either user defined or not")
public abstract class ModifyEffect extends Effect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The operation to do")
    private Operation operation = Operation.SET;
    @JsonPropertyWithDefault
    @JsonPropertyDescription("The number on the right side of the operation")
    protected Expression value = new Expression(1);

    public double changeValue(Execution execution, double oldValue) {
        return changeValue(execution, oldValue, Map.of());
    }

    public double changeValue(Execution execution, double oldValue, Entity entity) {
        return changeValue(execution, oldValue, Map.of("self", entity));
    }

    public double changeValue(Execution execution, double oldValue, Entity entity, Entity other) {
        return changeValue(execution, oldValue, Map.of("self", entity, "other", other));
    }

    public double changeValue(Execution execution, double oldValue, Map<String, PersistentDataHolder> modeToHolder) {
        return switch (operation) {
            case ADD -> oldValue + value.result(execution, modeToHolder);
            case SUBTRACT -> oldValue - value.result(execution, modeToHolder);
            case MULTIPLY -> oldValue * value.result(execution, modeToHolder);
            case DIVIDE -> oldValue / value.result(execution, modeToHolder);
            case SET -> value.result(execution, modeToHolder);
        };
    }

    public enum Operation {
        ADD, SUBTRACT, MULTIPLY, DIVIDE, SET;
    }

    public Operation getOperation() {
        return operation;
    }
}
