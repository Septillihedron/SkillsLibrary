package me.xemor.skillslibrary2.triggers;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.comparison.SetData;
import me.xemor.configurationdata.JsonTypeData;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.potion.PotionEffectType;

import java.util.Set;
import java.util.stream.Collectors;

@JsonTypeData(value = "POTIONEFFECT", description = "Triggers when a potion effect is applied to the user")
public class PotionEffectTriggerData extends TriggerData {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The potion effects that will trigger this trigger")
    private SetData<PotionEffectType> types = new SetData<>();
    @JsonPropertyWithDefault
    @JsonPropertyDescription("The list of potion effect causes to check (ex. ARROW, BEACON)")
    private SetData<EntityPotionEffectEvent.Cause> causes;
    @JsonPropertyWithDefault
    @JsonPropertyDescription("The list of potion effect actions to check (ex. ADDED, CHANGED)")
    private SetData<EntityPotionEffectEvent.Action> actions;

    public boolean potionInSet(PotionEffectType effectType) {
        return types.inSet(effectType);
    }

    public boolean causeInSet(EntityPotionEffectEvent.Cause cause) {
        return causes.inSet(cause);
    }

    public boolean actionInSet(EntityPotionEffectEvent.Action action) {
        return actions.inSet(action);
    }
}
