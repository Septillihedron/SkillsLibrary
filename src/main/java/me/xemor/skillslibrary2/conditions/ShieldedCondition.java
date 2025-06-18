package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

@JsonTypeData(value = "SHIELDED", description = "Checks if the user is blocking")
public class ShieldedCondition extends Condition implements EntityCondition {

    @Override
    public boolean isTrue(Execution execution, Entity entity) {
        if (entity instanceof Player player) {
            return player.isBlocking();
        }
        return false;
    }
}
