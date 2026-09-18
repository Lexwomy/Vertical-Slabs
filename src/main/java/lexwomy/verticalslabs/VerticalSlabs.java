package lexwomy.verticalslabs;


import lexwomy.verticalslabs.block.VerticalSlab;
import lexwomy.verticalslabs.references.VerticalSlabBlockItemIds;
import net.fabricmc.api.ModInitializer;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.ItemUsedOnLocationTrigger;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockItemTagId;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VerticalSlabs implements ModInitializer {
  // This logger is used to write text to the console and the log file.
  // It is considered best practice to use your mod id as the logger's name.
  // That way, it's clear which mod wrote info, warnings, and errors.
  public static final Logger LOGGER = LoggerFactory.getLogger("vertical_slabs");
  public static final String MOD_ID = "vertical_slabs";
  public static final BlockItemTagId VERTICAL_SLABS = createBlockItemTagId("vertical_slabs");
  public static final BlockItemTagId VERTICAL_WOODEN_SLABS =
      createBlockItemTagId("vertical_wooden_slabs");
  public static final BlockItemTagId VERTICAL_MINEABLE_SLABS =
      createBlockItemTagId("vertical_mineable_slabs");
  public static final BlockItemTagId VERTICAL_FLAMMABLE_SLABS =
      createBlockItemTagId("vertical_flammable_slabs");

  @Nullable
  public static Criterion<ItemUsedOnLocationTrigger.TriggerInstance>
      VERTICAL_SLABS_WAX_ON_CRITERION;

  @Nullable
  public static Criterion<ItemUsedOnLocationTrigger.TriggerInstance>
      VERTICAL_SLABS_WAX_OFF_CRITERION;

  public static BlockItemTagId createBlockItemTagId(final String path) {
    return BlockItemTagId.create(identifier(path), identifier(path));
  }

  public static BlockItemId createBlockItemId(final String name) {
    return BlockItemId.create(identifier(name), identifier(name));
  }

  public static Identifier identifier(String path) {
    return Identifier.fromNamespaceAndPath(MOD_ID, path);
  }

  @Override
  public void onInitialize() {
    // This code runs as soon as Minecraft is in a mod-load-ready state.
    // However, some things (like resources) may still be uninitialized.
    // Proceed with mild caution.
    VerticalSlabBlockItemIds.initialize();
    VerticalSlab.initialize();
  }
}
