package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import java.util.concurrent.CompletableFuture;

@JsonTypeData(value = {"FLY", "FLYING"}, description = "Checks if the user or target entity is flying")
public class FlyingCondition extends Condition implements EntityCondition, TargetCondition {

    @Override
    public boolean isTrue(Execution execution, Entity entity) {
        if (entity instanceof Player player) {
            return player.isFlying();
        }
        return false;
    }

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Entity target) {
        return SkillsLibrary.getFoliaHacks().runASAP(target, () -> isTrue(execution, target));
    }
}
