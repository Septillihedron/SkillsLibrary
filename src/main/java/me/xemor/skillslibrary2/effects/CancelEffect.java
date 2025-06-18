package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;

@JsonTypeData(value = "CANCEL", description = "Cancels the event that triggered this effect")
public class CancelEffect extends Effect implements EntityEffect {
    @Override
    public void useEffect(Execution execution, Entity entity) {
        execution.setCancelled(true);
    }
}
