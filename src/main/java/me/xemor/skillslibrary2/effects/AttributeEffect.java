package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;

@JsonTypeData(value = "ATTRIBUTE", description = "Modifies an attribute owned by the user or target entity")
public class AttributeEffect extends ModifyEffect implements EntityEffect, TargetEffect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The attribute to modify. The name of the attribute should exclude the \"GENERIC_\" prefix")
    private Attribute attribute = null;

    @Override
    public void useEffect(Execution execution, Entity entity) {
        if (entity instanceof LivingEntity livingEntity) {
            applyAttributes(execution, livingEntity);
        }
    }

    public void applyAttributes(Execution execution, LivingEntity entity) {
        AttributeInstance attributeInstance = entity.getAttribute(attribute);
        attributeInstance.setBaseValue(changeValue(execution, attributeInstance.getBaseValue(), entity));
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        if (target instanceof LivingEntity targetLivingEntity) {
            SkillsLibrary.getFoliaHacks().runASAP(targetLivingEntity, () -> {
                AttributeInstance attributeInstance = targetLivingEntity.getAttribute(attribute);
                attributeInstance.setBaseValue(changeValue(execution, attributeInstance.getBaseValue(), entity, targetLivingEntity));
            });
        }
    }
}
