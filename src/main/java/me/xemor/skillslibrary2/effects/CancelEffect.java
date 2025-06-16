package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;

@JsonTypeName("CANCEL")
public class CancelEffect extends Effect implements EntityEffect {
    @Override
    public void useEffect(Execution execution, Entity entity) {
        execution.setCancelled(true);
    }
}
