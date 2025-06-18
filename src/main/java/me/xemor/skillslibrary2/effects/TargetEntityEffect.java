package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Mob;

@JsonTypeData(value = "TARGET", description = "If the user is a mob, sets the target of the user to the target entity")
public class TargetEntityEffect extends Effect implements TargetEffect {

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        if (entity instanceof Mob mob && target instanceof LivingEntity livingTarget) {
            mob.setTarget(livingTarget);
        }
    }

}
