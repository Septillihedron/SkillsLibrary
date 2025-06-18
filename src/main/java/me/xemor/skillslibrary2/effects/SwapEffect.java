package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;

@JsonTypeData(value = "SWAP", description = "Swaps the position of the user and target entity")
public class SwapEffect extends Effect implements TargetEffect {

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        Location location1 = entity.getLocation();
        entity.teleport(target);
        target.teleport(location1);
    }
}
