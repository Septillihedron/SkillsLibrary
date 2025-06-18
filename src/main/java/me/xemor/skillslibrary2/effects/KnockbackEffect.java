package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import me.xemor.skillslibrary2.execution.Expression;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

@JsonTypeData(value = "KNOCKBACK", description = "Applies a velocity to the target entity in the direction that the user is looking as the direction")
public class KnockbackEffect extends Effect implements TargetEffect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The number to multiply the velocity by or set the velocity to. See `overwriteCurrentVelocity`")
    private Expression multiplier = new Expression(1.0);
    @JsonPropertyWithDefault
    @JsonPropertyDescription("If true, sets the velocity. If false, multiplies original velocity")
    private boolean overwriteCurrentVelocity = true;

    @Override
    public void useEffect(Execution exe, Entity livingEntity, Entity target) {
        SkillsLibrary.getFoliaHacks().runASAP(livingEntity, () -> {
            Location location = livingEntity.getLocation();
            if (livingEntity instanceof Player player) {
                location = player.getEyeLocation();
            }
            Vector knockback = location.getDirection().clone().multiply(multiplier.result(exe, livingEntity, target));
            SkillsLibrary.getFoliaHacks().runASAP(target, () -> {
                if (overwriteCurrentVelocity) target.setVelocity(knockback);
                else target.setVelocity(target.getVelocity().add(knockback));
            });
        });
    }
}
