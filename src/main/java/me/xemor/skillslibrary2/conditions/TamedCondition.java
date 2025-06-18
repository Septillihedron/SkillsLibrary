package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Tameable;

import java.util.concurrent.CompletableFuture;

@JsonTypeData(value = "TAMED", description = "Checks if the target entity is tamed")
public class TamedCondition extends Condition implements TargetCondition {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("If true, also checks if the user is the owner")
    private boolean checkOwner = true;

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Entity target) {
        if (target instanceof Tameable tameable) {
            if (checkOwner) return SkillsLibrary.getFoliaHacks().runASAP(entity, () -> entity.equals(tameable.getOwner()));
            else return SkillsLibrary.getFoliaHacks().runASAP(tameable, tameable::isTamed);
        }
        return CompletableFuture.completedFuture(false);
    }

}
