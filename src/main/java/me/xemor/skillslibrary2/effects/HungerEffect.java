package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;
import org.bukkit.entity.HumanEntity;

@JsonTypeData(value = "HUNGER", description = "Modifies the hunger value of the user or target entity")
public class HungerEffect extends ModifyEffect implements EntityEffect, TargetEffect {

	@Override
	public void useEffect(Execution execution, Entity entity) {
		if (entity instanceof HumanEntity) {
			((HumanEntity) entity).setFoodLevel((int) changeValue(execution, ((HumanEntity) entity).getFoodLevel()));
		}
	}

	@Override
	public void useEffect(Execution execution, Entity entity, Entity target) {
		SkillsLibrary.getFoliaHacks().runASAP(target, () -> useEffect(execution, target));
	}

}

