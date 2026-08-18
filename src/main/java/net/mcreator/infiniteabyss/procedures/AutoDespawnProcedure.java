package net.mcreator.infiniteabyss.procedures;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
public class AutoDespawnProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)3) == 1 && !entity.level().isClientSide()) {
            entity.discard();
        }
    }
}
