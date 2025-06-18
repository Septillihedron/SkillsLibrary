package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;

@JsonTypeData(value = "GLIDING", description = "Sets the gliding mode of the user or target entity (works even if an Elytra is not equipped)")
public class GlidingEffect extends Effect implements EntityEffect, TargetEffect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("Whether to start or stop the gliding")
    private boolean glide = true;

    @Override
    public void useEffect(Execution execution, Entity entity) {
        if (entity instanceof LivingEntity livingEntity) {
            livingEntity.setGliding(glide);
        }
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        if (target instanceof LivingEntity livingTarget) {
            SkillsLibrary.getFoliaHacks().runASAP(target, () -> livingTarget.setGliding(glide));
        }
    }
}
