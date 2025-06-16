package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;

@JsonTypeName("REMOVEENTITY")
public class RemoveEntityEffect extends Effect implements EntityEffect, TargetEffect {

    @Override
    public void useEffect(Execution execution, Entity entity) {
        entity.remove();
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        target.remove();
    }
}
