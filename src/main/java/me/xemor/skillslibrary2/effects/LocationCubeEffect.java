package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.execution.Execution;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

@JsonTypeData(value = "LOCATIONCUBE", description = "Acts like a trigger. \nTriggers for every location in the cube around the user or target entity. \nThe location will be set as the location the trigger triggers for")
public class LocationCubeEffect extends WrapperEffect implements EntityEffect, ComplexLocationEffect, TargetEffect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("Distance from the center to the vertical size of the cube")
    private int verticalRadius = 0;
    @JsonPropertyWithDefault
    @JsonPropertyDescription("Distance from the center to the horizontal size of the cube")
    private int horizontalRadius = 0;
    @JsonPropertyWithDefault
    @JsonPropertyDescription("The offset from the original location")
    private Vector offset = new Vector(0, 0, 0);

    @Override
    public void useEffect(Execution execution, Entity entity, Location location) {
        Location cubeCentre = location.add(offset);
        for (int i = -horizontalRadius; i <= horizontalRadius; i++) {
            for (int j = -horizontalRadius; j <= horizontalRadius; j++) {
                for (int k = -verticalRadius; k <= verticalRadius; k++) {
                    handleEffects(execution, entity, cubeCentre.clone().add(i, k, j));
                }
            }
        }
    }

    @Override
    public void useEffect(Execution execution, Entity entity) {
        useEffect(execution, entity, entity.getLocation());
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        useEffect(execution, entity, target.getLocation());
    }
}
