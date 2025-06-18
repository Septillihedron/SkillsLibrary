package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.CompulsoryJsonProperty;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;

@JsonTypeData(value = "GIVEITEM", description = "Gives the user or target entity an item")
public class GiveItemEffect extends Effect implements EntityEffect, TargetEffect {

    @CompulsoryJsonProperty
    @JsonPropertyDescription("The item to give")
    private ItemStack item;
    @JsonPropertyWithDefault
    @JsonPropertyDescription("If true, drops the items that did not fit into the inventory")
    private boolean dropIfFull = true;

    @Override
    public void useEffect(Execution execution, Entity entity) {
        giveItem(entity);
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        SkillsLibrary.getFoliaHacks().runASAP(target, () -> giveItem(target));
    }

    public void giveItem(Entity entity) {
        if (entity instanceof InventoryHolder inventoryHolder) {
            Inventory inventory = inventoryHolder.getInventory();
            HashMap<Integer, ItemStack> leftovers = inventory.addItem(item);
            if (dropIfFull) {
                World world = entity.getWorld();
                for (ItemStack item : leftovers.values()) {
                    world.dropItem(entity.getLocation(), item);
                }
            }
        }
    }
}
