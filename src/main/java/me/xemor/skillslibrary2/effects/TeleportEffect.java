package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;

@JsonTypeName("TELEPORT")
public class TeleportEffect extends Effect implements TargetEffect, ComplexLocationEffect {

    @Override
    public void useEffect(Execution execution, Entity entity, Location location) {
        entity.teleport(location);
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        entity.teleport(target);
    }
}
