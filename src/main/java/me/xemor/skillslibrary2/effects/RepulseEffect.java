package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

@JsonTypeData(value = "REPULSE", description = "Repulse the target entity")
public class RepulseEffect extends Effect implements TargetEffect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The speed to repulse the target entity. Positive value means away from the user. Negative value means into the user")
    private double velocity = 1.0;
    @JsonPropertyWithDefault
    @JsonPropertyDescription("Whether to add velocity or set it")
    private boolean add = false;

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        repulse(entity, target);
    }

    public void repulse(Entity boss, Entity target) {
        Vector repulseVelocity = target.getLocation().subtract(boss.getLocation()).toVector().normalize().multiply(velocity);
        if (Double.isNaN(repulseVelocity.lengthSquared())) {
            return;
        }
        if (add) {
            target.setVelocity(target.getVelocity().add(repulseVelocity));
        }
        else {
            target.setVelocity(repulseVelocity);
        }
    }
}
