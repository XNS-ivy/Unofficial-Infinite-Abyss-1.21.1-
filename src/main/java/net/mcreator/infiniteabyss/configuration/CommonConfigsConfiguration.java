package net.mcreator.infiniteabyss.configuration;

import net.neoforged.neoforge.common.ModConfigSpec;

public class CommonConfigsConfiguration {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.ConfigValue<Boolean> FIRST_LOAD_MESSAGE;

    static {
        BUILDER.push("Infinite Abyss configs");
        FIRST_LOAD_MESSAGE = BUILDER.comment("Show warning about getting the mod from unsafe sites on first world load").define("Do first load message", true);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
