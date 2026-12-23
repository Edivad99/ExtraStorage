package edivad.extrastorage.data.advancements;

import java.util.function.Consumer;
import edivad.edivadlib.tools.TranslationsAdvancement;
import edivad.extrastorage.ExtraStorage;
import edivad.extrastorage.autocrafting.advancedautocrafter.CrafterTier;
import edivad.extrastorage.setup.ESBlocks;
import edivad.extrastorage.tools.Translations;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.criterion.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.ItemLike;

public class ExtraStorageAdvancements implements AdvancementSubProvider {

  @Override
  public void generate(HolderLookup.Provider provider, Consumer<AdvancementHolder> consumer) {
    save(consumer, "refinedstorage:autocrafting", "iron_crafter",
        ESBlocks.CRAFTER.get(CrafterTier.IRON).get(), Translations.IRON_CRAFTER, AdvancementType.CHALLENGE);
    save(consumer, "refinedstorage:exporting", "advanced_exporter",
        ESBlocks.ADVANCED_EXPORTER.get(), Translations.ADVANCED_EXPORTER, AdvancementType.GOAL);
    save(consumer, "refinedstorage:importing", "advanced_importer",
        ESBlocks.ADVANCED_IMPORTER.get(), Translations.ADVANCED_IMPORTER, AdvancementType.GOAL);
  }

  private static void save(Consumer<AdvancementHolder> consumer, String parent, String name, ItemLike item,
      TranslationsAdvancement translations, AdvancementType type) {
    Advancement.Builder.advancement()
        .parent(AdvancementSubProvider.createPlaceholder(parent))
        .display(
            item,
            Component.translatable(translations.title()),
            Component.translatable(translations.desc()),
            null,
            type,
            true, false, false)
        .addCriterion("inv_changed", InventoryChangeTrigger.TriggerInstance.hasItems(item))
        .save(consumer, ExtraStorage.rl(name));
  }
}
