package me.xemor.skillslibrary2.triggers;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.comparison.SetData;
import me.xemor.configurationdata.JsonTypeData;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.event.block.Action;

@JsonTypeData(value = "INTERACT", description = "Triggers when the user interacts with a block or air")
public class InteractData extends TriggerData {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The interactions that will trigger this trigger")
    private SetData<Action> actions;

    public boolean hasAction(Action action) {
        return actions.inSet(action);
    }

}
