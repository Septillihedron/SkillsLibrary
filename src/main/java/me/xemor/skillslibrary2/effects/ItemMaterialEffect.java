package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;

@JsonTypeData(value = "ITEMMATERIAL", description = "Changes the item type in a slot")
public class ItemMaterialEffect extends Effect implements ItemStackEffect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The material to change it to")
    private Material material;

    @Override
    public void useEffect(Execution execution, Entity entity, ItemStack item) {
        SkillsLibrary.getFoliaHacks().runASAP(entity, () -> {
            item.setType(material);
        });
    }
}
