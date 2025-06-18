package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;

import java.util.concurrent.CompletableFuture;

@JsonTypeData(value = "SHOOTER", description = "Checks whether the shooter of the `OTHER` entity is the `SELF` entity")
public class ShooterCondition extends Condition implements TargetCondition {

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Entity target) {
        if (target instanceof Projectile projectile) {
            return SkillsLibrary.getFoliaHacks().runASAP(entity, () -> entity.equals(projectile.getShooter()));
        }
        return CompletableFuture.completedFuture(false);
    }
}
