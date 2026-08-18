package net.mcreator.infiniteabyss.util;

import net.minecraft.world.item.Tier;
public class TierUtils {
    public static int getTierLevel(Tier tier) {
        if (tier == null) return 0;
        int uses = tier.getUses();
        if (uses >= 2000) return 5;
        if (uses >= 1500) return 4;
        if (uses >= 500) return 3;
        if (uses >= 200) return 2;
        if (uses >= 100) return 1;
        return 0;
    }
}
