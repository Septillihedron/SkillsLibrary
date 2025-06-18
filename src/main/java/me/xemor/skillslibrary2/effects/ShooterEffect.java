package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;
import org.bukkit.projectiles.ProjectileSource;

@JsonTypeData(value = "SHOOTER", description = "Acts like a trigger. \nTriggers for the target entity. \nThe new target entity will be set as the source of the projectile if the old target entity is a projectile, otherwise the target entity will remain the same")
public class ShooterEffect extends WrapperEffect implements TargetEffect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("If true, only triggers if the original target entity is a projectile. If false, keep the target entity the same")
    private boolean onlyProjectiles = true;

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        if (target instanceof Projectile projectile) {
            ProjectileSource shooter = projectile.getShooter();
            handleEffects(execution, entity);
            handleEffects(execution, entity, shooter);
        }
        else if (!onlyProjectiles) {
            handleEffects(execution, entity);
            handleEffects(execution, entity, target);
        }
    }
}
