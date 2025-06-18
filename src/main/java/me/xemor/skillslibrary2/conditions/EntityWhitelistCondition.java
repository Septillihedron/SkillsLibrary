package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@JsonTypeData(value = "ENTITY", description = "Checks the target entity against this whitelist/blacklist")
public class EntityWhitelistCondition extends Condition implements EntityCondition, TargetCondition {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("If true, the entities property will whitelist. If false, the entities property will blacklist")
    private boolean whitelist = true;
    @JsonPropertyWithDefault
    @JsonPropertyDescription("If true, the entities property will whitelist. If false, the entities property will blacklist")
    private Set<EntityType> entities = new HashSet<>();

    @Override
    public boolean isTrue(Execution execution, Entity entity) {
        boolean contained = entities.contains(entity.getType());
        return whitelist == contained;
    }

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Entity target) {
        return SkillsLibrary.getFoliaHacks().runASAP(target, () -> isTrue(execution, target));
    }
}
