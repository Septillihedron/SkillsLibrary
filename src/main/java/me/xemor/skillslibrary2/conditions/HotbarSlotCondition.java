package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.comparison.RangeData;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;
import org.bukkit.entity.HumanEntity;

@JsonTypeData(value = "HOTBARSLOT", description = "Checks if the held item/main hand in in a range of hotbar slots")
public class HotbarSlotCondition extends Condition implements EntityCondition {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The range of slots it could be in")
    private RangeData slot;

    @Override
    public boolean isTrue(Execution execution, Entity entity) {
        if (entity instanceof HumanEntity humanEntity) {
            return slot.isInRange(humanEntity.getInventory().getHeldItemSlot());
        }
        return false;
    }
}
