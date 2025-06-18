package me.xemor.skillslibrary2.effects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonTypeName;
import me.xemor.configurationdata.JsonPropertyWithDefault;
import me.xemor.configurationdata.JsonTypeData;
import me.xemor.skillslibrary2.SkillsLibrary;
import me.xemor.skillslibrary2.execution.Execution;
import me.xemor.skillslibrary2.execution.Expression;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;

@JsonTypeData(value = {"BLOCKENTITY", "WEB"}, description = "Change the block at target entity for a duration of time, then change it back. Same as WEB")
public class BlockEntityEffect extends Effect implements TargetEffect {

    @JsonPropertyWithDefault
    @JsonPropertyDescription("The duration of time that the block will be there in ticks. If less than 0, the block will not change back")
    private Expression durationInTicks = new Expression(-1);
    @JsonPropertyWithDefault
    @JsonPropertyDescription("The block to change to")
    private Material blockToPlace = Material.COBWEB;

    @JsonCreator
    public BlockEntityEffect(
        @JsonPropertyDescription("The duration of time that the block will be there in seconds (1 is 20 ticks). If less than 0, the block will not change back")
        Expression duration,
        @JsonPropertyDescription("The block to change to")
        Material blockToPlace
    ) {
        if (duration != null) this.durationInTicks = duration.apply((result) -> result * 20);
        if (blockToPlace != null) this.blockToPlace = blockToPlace;
    }

    @Override
    public void useEffect(Execution execution, Entity entity, Entity target) {
        Location location = target.getLocation();
        World world = location.getWorld();
        Block block = world.getBlockAt(location);
        Material originalType = block.getType();
        block.setType(blockToPlace, false);
        double calculatedDurationInTicks = durationInTicks.result(execution, entity, target);
        if (calculatedDurationInTicks >= 0) {
            SkillsLibrary.getScheduling().entitySpecificScheduler(target).runDelayed(() -> {
                    block.setType(originalType, false);
            }, () -> {}, Math.round(calculatedDurationInTicks));
        }
    }
}
