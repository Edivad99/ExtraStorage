package edivad.extrastorage.setup;

import edivad.extrastorage.ExtraStorage;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {

  private static ModConfigSpec SERVER_SPEC;

  public static void registerConfig(ModContainer container) {
    var SERVER_BUILDER = new ModConfigSpec.Builder();
    SERVER_BUILDER.comment(ExtraStorage.MODNAME + "'s config");
    AdvancedCrafter.registerServerConfig(SERVER_BUILDER);

    SERVER_SPEC = SERVER_BUILDER.build();
    container.registerConfig(ModConfig.Type.SERVER, SERVER_SPEC);
  }

  private static <T> T getOrDefault(ModConfigSpec.ConfigValue<T> value) {
    return SERVER_SPEC.isLoaded() ? value.get() : value.getDefault();
  }

  public static class AdvancedCrafter {

    private static ModConfigSpec.IntValue BASE_ENERGY;
    private static ModConfigSpec.BooleanValue INCLUDE_PATTERN_ENERGY;

    public static int baseEnergy() {
      return getOrDefault(BASE_ENERGY);
    }

    public static boolean includePatternEnergy() {
      return getOrDefault(INCLUDE_PATTERN_ENERGY);
    }

    public static void registerServerConfig(ModConfigSpec.Builder SERVER_BUILDER) {
      SERVER_BUILDER.push("crafters");

      BASE_ENERGY = SERVER_BUILDER
          .comment("Indicates the minimum level of energy that the crafter consumes")
          .defineInRange("base_energy", 4, 1, 1000);

      INCLUDE_PATTERN_ENERGY = SERVER_BUILDER
          .comment("Include the amount of patterns in the crafter in your power consumption")
          .define("include_pattern_energy", true);

      SERVER_BUILDER.pop();
    }
  }
}
