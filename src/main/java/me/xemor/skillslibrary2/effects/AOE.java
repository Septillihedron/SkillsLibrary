package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import me.xemor.skillslibrary2.execution.Expression;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

import java.util.Collection;

@JsonTypeData(value = "AOE", description = "Acts like a trigger. \nTriggers for every entity in the range. \nThe target entity will be set to the entity this trigger triggers for")
public class AOE extends WrapperEffect implements EntityEffect, TargetEffect, ComplexLocationEffect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("Half the side length of the box")
    private Expression radius = new Expression(5);

    @Override
    public void useEffect(Execution execution, Entity skillEntity, Location location) {
        double finalRadius = radius.result(execution, skillEntity);
        Collection<Entity> entities = location.getWorld().getNearbyEntities(location, finalRadius, finalRadius, finalRadius);
        for (Entity entity : entities) {
            if (entity != skillEntity) {
                handleEffects(execution, skillEntity);
                handleEffects(execution, skillEntity, entity);
            }
        }
    }

    @Override
    public void useEffect(Execution execution, Entity entity) {
        useEffect(execution, entity, entity.getLocation());
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        useEffect(execution, entity, target.getLocation());
    }
}
