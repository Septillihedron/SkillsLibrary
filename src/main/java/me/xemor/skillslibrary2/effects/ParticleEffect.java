package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.CompulsoryJsonProperty;
import me.xemor.configurationdata.particles.ParticleData;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;

@JsonTypeData(value = "PARTICLE", description = "Spawns particles")
public class ParticleEffect extends Effect implements EntityEffect, TargetEffect, LocationEffect {

    @CompulsoryJsonProperty
    @JsonPropertyDescription("The data of the particles to spawn")
    private ParticleData particleData;

    @Override
    public void useEffect(Execution execution, Entity entity) {
        if (entity instanceof LivingEntity livingEntity) {
            particleData.spawnParticle(livingEntity);
        }
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Location location) {
        particleData.spawnParticle(location);
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        if (target instanceof LivingEntity livingEntity) {
            particleData.spawnParticle(livingEntity);
        }
    }
}