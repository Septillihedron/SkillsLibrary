package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.comparison.SetData;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Material;
import org.bukkit.entity.Entity;

import java.util.concurrent.CompletableFuture;

@JsonTypeData(value = "INBLOCK", description = "Checks if the user or target entity is in one of the listed blocks")
public class InBlockCondition extends Condition implements EntityCondition, TargetCondition {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The list of blocks")
    private SetData<Material> blocks = new SetData<>();

    @Override
    public boolean isTrue(Execution execution, Entity boss) {
        return inBlock(boss);
    }

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Entity target) {
        return SkillsLibrary.getFoliaHacks().runASAP(target, () -> inBlock(target));
    }

    public boolean inBlock(Entity entity) {
        return blocks.inSet(entity.getLocation().getBlock().getType());
    }
}
