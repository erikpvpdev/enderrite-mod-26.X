package code.erikdev.enderrite.datagen;

import code.erikdev.enderrite.EnderriteMod;
import code.erikdev.enderrite.item.EnderriteItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;


public class EnderriteAdvancements extends AdvancementSubProvider {
    protected EnderriteAdvancements(BootstrapContext<Advancement> output) {
        super(output);
    }

    @Override
    public void generate() {
        var items = output.lookup(Registries.ITEM);
        var blocks = output.lookup(Registries.BLOCK);
            AdvancementHolder root = Advancement.Builder.advancement()
                    .rootDisplay(
                            EnderriteItems.ENDERRITE.get(),
                            Component.translatable("advancements.enderrite.root.title"),
                            Component.translatable("advancements.enderrite.root.description"),
                            Identifier.withDefaultNamespace("block/enderrite_block"),
                            AdvancementType.TASK,
                            false,
                            false,
                            false
                    )
                    .addCriterion("has_enderrite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, EnderriteItems.ENDERRITE.asItem())))
                    .save(output, Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, "enderrite/root"));

            AdvancementHolder Root = Advancement.Builder.advancement()
                    .rootDisplay(
                            EnderriteItems.ENDERRITE_SWORD.get(),
                            Component.translatable("advancements.enderrite.sword.title"),
                            Component.translatable("advancements.enderrite.sword.description"),
                            Identifier.withDefaultNamespace("block/enderrite_block"),
                            AdvancementType.TASK,
                            false,
                            false,
                            false
                    )
                    .addCriterion("has_enderrite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, EnderriteItems.ENDERRITE.asItem())))
                    .save(output, Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, "enderrite/sword"));

        }
    }

