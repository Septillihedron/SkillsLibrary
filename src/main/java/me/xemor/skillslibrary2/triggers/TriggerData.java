package me.xemor.skillslibrary2.triggers;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import me.xemor.configurationdata.CompulsoryJsonProperty;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.configurationdata.SchemaDiscouraged;
import me.xemor.skillslibrary2.conditions.Condition;
import me.xemor.skillslibrary2.conditions.ConditionList;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type", visible = true)
@JsonTypeData(value = "BECOMEVEHICLE", description = "Triggers when an entity enters the user, thus using the user as a vehicle. \nThe target entity will be set as the entering entity")
@JsonTypeData(value = "BLOCKBREAK", description = "Triggers when the user breaks a block. \nThe location will be set as the location of the broken block")
@JsonTypeData(value = "CHANGEMAINHAND", description = "Triggers when the user changes where the main hand slot is (i.e. scrolls or hits a number). \nThe item will be set as the item in the new slot")
@JsonTypeData(value = "COMBAT", description = "Triggers when the user damages an entity or gets damaged by an entity. \nThe target entity will be set as the damaged entity or the damaging entity respectively")
@JsonTypeData(value = "CONSUME", description = "Triggers when the user consumed an item")
@JsonTypeData(value = "DAMAGEDBYENTITY", description = "Triggers when an entity damages the user. \nThe target entity will be set as the damaging entity")
@JsonTypeData(value = "DAMAGEDENTITY", description = "Triggers when the user damage an entity. \nThe target entity will be set as the damaged entity")
@JsonTypeData(value = "DEATH", description = "Triggers when the user is killed. \nThe target entity will be set as the killer if it exist")
@JsonTypeData(value = "ENTERVEHICLE", description = "Triggers when the user enters a vehicle. \nThe target entity will be set as the vehicle")
@JsonTypeData(value = "EQUIPARMOR", description = "Triggers when the user equips an armour. \nThe item will be set as the equiped item")
@JsonTypeData(value = "EXITVEHICLE", description = "Triggers when the user exits a vehicle. \nThe target entity will be set as the vehicle")
@JsonTypeData(value = "INTERACTENTITY", description = "Triggers when the user right clicks an entity. \nThe target entity will be set as the interacted entity")
@JsonTypeData(value = "KILL", description = "Triggers when the user kills an entity. \nThe target entity will be set as the killed entity")
@JsonTypeData(value = "LAUNCHPROJECTILE", description = "Triggers when the user launched a projectile. \nThe target entity will be set as the launched projectile")
@JsonTypeData(value = "MOVE", description = "Triggers when the user moves. \nThe location will be set as the location the user moves to")
@JsonTypeData(value = "PLAYERJOIN", description = "Triggers when the user joins the server")
@JsonTypeData(value = "PLAYERJUMP", description = "Triggers when the user jumps")
@JsonTypeData(value = "PLAYERQUIT", description = "Triggers when the user exits the server")
@JsonTypeData(value = "PROJECTILEHIT", description = "Triggers when a projectile shot by the user landed and/or hits an entity. \nThe target entity will be set as the projectile")
@JsonTypeData(value = "RIPTIDE", description = "Triggers when the user activates the riptide enchantment")
@JsonTypeData(value = "SNEAK", description = "Triggers when the user sneaks")
@JsonTypeData(value = "SPAWN", description = "Triggers when the user spawns")
@JsonTypeData(value = "SPRINT", description = "Triggers when the user starts or stops sprinting")
@JsonTypeData(value = "SWAPHANDS", description = "Triggers when the user swaps hands")
@JsonTypeData(value = "TAME", description = "Triggers when the user tames an entity. \nThe target entity will be set as the tamed entity")
@JsonTypeData(value = "TARGET", description = "Triggers when the user targets an entity. \nThe target entity will be set as the target")
@JsonTypeData(value = "TARGETED", description = "Triggers when the user is targeted by an entity. \nThe target entity will be set as the entity that targeted the user")
@JsonTypeData(value = "TOGGLEGLIDE", description = "Triggers when the user glides or unglides")
@JsonTypeData(value = "TOTEM", description = "Triggers when the user activates a totem. \nThe target entity will be set as the killer of the user")
public class TriggerData {

    @JsonPropertyWithDefault
    @SchemaDiscouraged
    private ConditionList conditions = new ConditionList();
    @CompulsoryJsonProperty
    private String type;

    public void addConditions(ConditionList conditionList) {
        for (Condition condition : conditionList) conditions.appendCondition(condition);
    }

    public ConditionList getConditions() {
        return conditions;
    }

    public TriggerId getTriggerId() {
        return Trigger.getTrigger(type);
    }

}
