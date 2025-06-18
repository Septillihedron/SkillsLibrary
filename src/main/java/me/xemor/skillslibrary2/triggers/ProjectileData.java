package me.xemor.skillslibrary2.triggers;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;

@JsonTypeData(value = "DAMAGEDBYPROJECTILE", description = "Triggers when an entity damages the user. \nIf the damaging entity is a projectile, the target entity will be set as the source of the projectile. \nOtherwise, The target entity will be set as the damaging entity")
@JsonTypeData(value = "DAMAGEDENTITYWITHPROJECTILE", description = "Triggers when the user damages an entity directly or with a projectile. \nThe target entity will be set as the damaged entity")
@JsonTypeData(value = "PROJECTILECOMBAT", description = "Acts like the DAMAGEDBYPROJECTILE and DAMAGEDENTITYWITHPROJECTILE triggers combined")
public class ProjectileData extends TriggerData {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("If true, will only trigger if the damaging entity is a projectile")
    private boolean onlyProjectiles = false;

    public boolean onlyProjectiles() {
        return onlyProjectiles;
    }
}
