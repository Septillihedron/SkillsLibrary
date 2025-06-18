package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.SoundData;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

@JsonTypeData(value = "SOUND", description = "Plays a sound at the location or at the location of the user or target entity")
public class SoundEffect extends Effect implements EntityEffect, TargetEffect, ComplexLocationEffect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The sound data")
    private SoundData sound;

    @Override
    public void useEffect(Execution execution, Entity entity) {
        playSound(entity.getLocation());
    }

    @Override
    public void useEffect(Execution execution, Entity livingEntity, Entity target) {
        playSound(target.getLocation());
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Location location) {
        playSound(location);
    }

    private void playSound(Location location) {
        location.getWorld().playSound(location, sound.sound(), sound.volume(), sound.pitch());
    }
}
