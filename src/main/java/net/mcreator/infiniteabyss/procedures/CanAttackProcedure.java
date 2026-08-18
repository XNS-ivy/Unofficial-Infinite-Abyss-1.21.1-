package net.mcreator.infiniteabyss.procedures;

import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.Entity;

public class CanAttackProcedure {
    public static boolean execute(Entity entity) {
        if (entity == null) {
            return false;
        }
        return !entity.getType().is(EntityTypeTags.UNDEAD);
    }
}
