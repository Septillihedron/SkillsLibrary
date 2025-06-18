package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import me.xemor.skillslibrary2.execution.Expression;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageEvent;

@JsonTypeData(value = "DAMAGE", description = "Damages the user or the target entity")
public class DamageEffect extends Effect implements TargetEffect, EntityEffect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The amount damage that will be dealt")
    private Expression damage = new Expression(5);
    @JsonPropertyWithDefault
    @JsonPropertyDescription("The type of damage that will be dealt")
    private EntityDamageEvent.DamageCause damageCause = EntityDamageEvent.DamageCause.CUSTOM;
    @JsonPropertyWithDefault
    @JsonPropertyDescription("Whether to make the damage come from the user, thus triggering things like thorns")
    private boolean shouldTriggerEvents = false;

    @Override
    public void useEffect(Execution exe, Entity entity, Entity target) {
        double calculatedDamage = damage.result(exe, entity, target);
        if (target instanceof LivingEntity livingTarget) {
            if (shouldTriggerEvents) livingTarget.damage(calculatedDamage, entity);
            else livingTarget.damage(calculatedDamage);
            livingTarget.setLastDamageCause(new EntityDamageEvent(entity, damageCause, calculatedDamage));
        }
    }

    @Override
    public void useEffect(Execution exe, Entity entity) {
        double calculatedDamage = damage.result(exe, entity);
        if (entity instanceof LivingEntity livingEntity) {
            livingEntity.damage(calculatedDamage);
            livingEntity.setLastDamageCause(new EntityDamageEvent(livingEntity, damageCause, calculatedDamage));
        }
    }
}
