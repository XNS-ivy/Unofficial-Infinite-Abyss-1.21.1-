package net.mcreator.infiniteabyss.procedures;

import net.minecraft.world.entity.Entity;
public class SeventhLayerMoltenDeepstoneEntityWalksOnTheBlockProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        entity.igniteForSeconds(3);
    }
}
