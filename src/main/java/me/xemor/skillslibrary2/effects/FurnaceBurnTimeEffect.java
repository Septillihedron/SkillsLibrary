package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Location;
import org.bukkit.block.BlockState;
import org.bukkit.block.Furnace;
import org.bukkit.entity.Entity;

@JsonTypeData(value = "FURNACEBURNTIME", description = "Modifies a furnace's burn time")
public class FurnaceBurnTimeEffect extends ModifyEffect implements LocationEffect {

    @Override
    public void useEffect(Execution execution, Entity entity, Location location) {
        SkillsLibrary.getFoliaHacks().runASAP(location, () -> {
            BlockState state = location.getBlock().getState();
            if (state instanceof Furnace furnace) {
                short newFurnaceBurnTime = (short) Math.round(changeValue(execution, furnace.getBurnTime()));
                if (newFurnaceBurnTime >= 0) {
                    furnace.setBurnTime(newFurnaceBurnTime);
                }
            }
        });
    }
}
