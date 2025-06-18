package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;

@JsonTypeData(value = "SWITCHEROO", description = "Acts like a trigger. \nThe target entity will be set as the original user.\n the user will be set as the original target entity")
public class SwitcherooWrapperEffect extends WrapperEffect implements TargetEffect {

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        handleEffects(execution, target, entity);
        handleEffects(execution, target);
    }

}
