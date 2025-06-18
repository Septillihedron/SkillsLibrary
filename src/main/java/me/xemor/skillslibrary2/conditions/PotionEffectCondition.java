package me.xemor.skillslibrary2.conditions;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.CompulsoryJsonProperty;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.comparison.RangeData;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.concurrent.CompletableFuture;

@JsonTypeData(value = "POTIONEFFECT", description = "Checks whether the user or target entity has the potion effect")
public class PotionEffectCondition extends Condition implements EntityCondition, TargetCondition {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The range of potion potency to check against")
    private RangeData potency = new RangeData();
    @JsonPropertyWithDefault
    @JsonPropertyDescription("The range of potion duration to check against (in seconds)")
    private RangeData duration = new RangeData();
    @CompulsoryJsonProperty
    @JsonPropertyDescription("The type of potion to check. If not specified, it will check for any type of potion")
    private PotionEffectType effect = null;

    @Override
    public boolean isTrue(Execution execution, Entity entity) {
        if (entity instanceof LivingEntity livingEntity) {
            for (PotionEffect potionEffect : livingEntity.getActivePotionEffects()) {
                if (potionEffect.getType() == effect || effect == null) {
                    if (potency.isInRange(potionEffect.getAmplifier())) {
                        if (duration.isInRange((double) potionEffect.getDuration() / 20)) {
                            return true;
                        }
                    }
                }
            };
        }
        return false;
    }

    @Override
    public CompletableFuture<Boolean> isTrue(Execution execution, Entity entity, Entity target) {
        return SkillsLibrary.getFoliaHacks().runASAP(target, () -> isTrue(execution, target));
    }
}
