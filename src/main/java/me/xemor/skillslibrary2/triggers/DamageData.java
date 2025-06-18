package me.xemor.skillslibrary2.triggers;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.comparison.SetData;
import me.xemor.configurationdata.JsonTypeData;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.event.entity.EntityDamageEvent;

@JsonTypeData(value = "DAMAGED", description = "Triggers when the user gets damaged")
public class DamageData extends TriggerData {

    @JsonPropertyWithDefault
    @JsonAlias("causes")
    @JsonPropertyDescription("The causes of damage. Defaults to all damage causes")
    private SetData<EntityDamageEvent.DamageCause> damageCauses;

    public SetData<EntityDamageEvent.DamageCause> getDamageCauses() {
        return damageCauses;
    }


}
