package net.mcreator.infiniteabyss.procedures;

import net.minecraft.world.entity.Entity;
public class FireCrystalEntityWalksOnTheBlockProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        entity.igniteForSeconds(5);
    }
}
