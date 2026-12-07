package lexwomy.verticalslabs.block;

import static net.minecraft.data.advancements.packs.VanillaHusbandryAdvancements.WAX_SCRAPING_TOOLS;
import static net.minecraft.world.level.block.Blocks.*;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Stream;
import lexwomy.verticalslabs.VerticalSlabs;
import lexwomy.verticalslabs.references.VerticalSlabBlockItemIds;
import lexwomy.verticalslabs.references.VerticalSlabBlockItemTagIds;
import net.fabricmc.fabric.api.advancement.v1.AdvancementEvents;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.OxidizableBlocksRegistry;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.predicates.BlockPredicate;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.predicates.LocationPredicate;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.ItemUsedOnLocationTrigger;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;
import net.minecraft.world.level.block.WeatheringCopperCollection;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import org.jetbrains.annotations.Nullable;

public class VerticalSlab {
  public static final Block VERTICAL_OAK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_OAK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(OAK_SLAB),
          ContextIntProviders.COOKING_TIME_WOOD_SLABS);

  public static final Block VERTICAL_SPRUCE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_SPRUCE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(SPRUCE_SLAB),
          ContextIntProviders.COOKING_TIME_WOOD_SLABS);

  public static final Block VERTICAL_BIRCH_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_BIRCH_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(BIRCH_SLAB),
          ContextIntProviders.COOKING_TIME_WOOD_SLABS);
  public static final Block VERTICAL_JUNGLE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_JUNGLE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(JUNGLE_SLAB),
          ContextIntProviders.COOKING_TIME_WOOD_SLABS);
  public static final Block VERTICAL_ACACIA_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_ACACIA_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(ACACIA_SLAB),
          ContextIntProviders.COOKING_TIME_WOOD_SLABS);
  public static final Block VERTICAL_DARK_OAK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_DARK_OAK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(DARK_OAK_SLAB),
          ContextIntProviders.COOKING_TIME_WOOD_SLABS);
  public static final Block VERTICAL_MANGROVE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_MANGROVE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(MANGROVE_SLAB),
          ContextIntProviders.COOKING_TIME_WOOD_SLABS);
  public static final Block VERTICAL_CHERRY_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_CHERRY_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(CHERRY_SLAB),
          ContextIntProviders.COOKING_TIME_WOOD_SLABS);
  public static final Block VERTICAL_PALE_OAK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_PALE_OAK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(PALE_OAK_SLAB),
          ContextIntProviders.COOKING_TIME_WOOD_SLABS);
  public static final Block VERTICAL_POPLAR_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_POPLAR_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(POPLAR_SLAB),
          ContextIntProviders.COOKING_TIME_WOOD_SLABS);
  public static final Block VERTICAL_BAMBOO_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_BAMBOO_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(BAMBOO_SLAB),
          ContextIntProviders.COOKING_TIME_WOOD_SLABS);
  public static final Block VERTICAL_BAMBOO_MOSAIC_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_BAMBOO_MOSAIC_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(BAMBOO_MOSAIC_SLAB),
          ContextIntProviders.COOKING_TIME_WOOD_SLABS);
  public static final Block VERTICAL_CRIMSON_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_CRIMSON_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(CRIMSON_SLAB));
  public static final Block VERTICAL_WARPED_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_WARPED_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(WARPED_SLAB));
  public static final Block VERTICAL_STONE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_STONE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(STONE_SLAB));
  public static final Block VERTICAL_SMOOTH_STONE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_SMOOTH_STONE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(SMOOTH_STONE_SLAB));
  public static final Block VERTICAL_COBBLESTONE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_COBBLESTONE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(COBBLESTONE_SLAB));
  public static final Block VERTICAL_MOSSY_COBBLESTONE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_MOSSY_COBBLESTONE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(MOSSY_COBBLESTONE_SLAB));
  public static final Block VERTICAL_STONE_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_STONE_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(STONE_BRICK_SLAB));
  public static final Block VERTICAL_MOSSY_STONE_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_MOSSY_STONE_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(MOSSY_STONE_BRICK_SLAB));
  public static final Block VERTICAL_GRANITE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_GRANITE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(GRANITE_SLAB));
  public static final Block VERTICAL_POLISHED_GRANITE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_POLISHED_GRANITE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(POLISHED_GRANITE_SLAB));
  public static final Block VERTICAL_DIORITE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_DIORITE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(DIORITE_SLAB));
  public static final Block VERTICAL_POLISHED_DIORITE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_POLISHED_DIORITE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(POLISHED_DIORITE_SLAB));
  public static final Block VERTICAL_ANDESITE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_ANDESITE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(ANDESITE_SLAB));
  public static final Block VERTICAL_POLISHED_ANDESITE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_POLISHED_ANDESITE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(POLISHED_ANDESITE_SLAB));
  public static final Block VERTICAL_COBBLED_DEEPSLATE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_COBBLED_DEEPSLATE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(COBBLED_DEEPSLATE_SLAB));
  public static final Block VERTICAL_POLISHED_DEEPSLATE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_POLISHED_DEEPSLATE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(POLISHED_DEEPSLATE_SLAB));
  public static final Block VERTICAL_DEEPSLATE_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_DEEPSLATE_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(DEEPSLATE_BRICK_SLAB));
  public static final Block VERTICAL_DEEPSLATE_TILE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_DEEPSLATE_TILE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(DEEPSLATE_TILE_SLAB));
  public static final Block VERTICAL_TUFF_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_TUFF_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(TUFF_SLAB));
  public static final Block VERTICAL_POLISHED_TUFF_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_POLISHED_TUFF_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(POLISHED_TUFF_SLAB));
  public static final Block VERTICAL_TUFF_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_TUFF_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(TUFF_BRICK_SLAB));
  public static final Block VERTICAL_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(BRICK_SLAB));
  public static final Block VERTICAL_MUD_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_MUD_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(MUD_BRICK_SLAB));
  public static final Block VERTICAL_RESIN_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_RESIN_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(RESIN_BRICK_SLAB));
  public static final Block VERTICAL_SANDSTONE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_SANDSTONE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(SANDSTONE_SLAB));
  public static final Block VERTICAL_SMOOTH_SANDSTONE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_SMOOTH_SANDSTONE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(SMOOTH_SANDSTONE_SLAB));
  public static final Block VERTICAL_CUT_SANDSTONE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_CUT_SANDSTONE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(CUT_SANDSTONE_SLAB));
  public static final Block VERTICAL_RED_SANDSTONE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_RED_SANDSTONE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(RED_SANDSTONE_SLAB));
  public static final Block VERTICAL_SMOOTH_RED_SANDSTONE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_SMOOTH_RED_SANDSTONE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(SMOOTH_RED_SANDSTONE_SLAB));
  public static final Block VERTICAL_CUT_RED_SANDSTONE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_CUT_RED_SANDSTONE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(CUT_RED_SANDSTONE_SLAB));

  public static final Block VERTICAL_CINNABAR_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_CINNABAR_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(CINNABAR_SLAB));
  public static final Block VERTICAL_POLISHED_CINNABAR_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_POLISHED_CINNABAR_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(POLISHED_CINNABAR_SLAB));
  public static final Block VERTICAL_CINNABAR_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_CINNABAR_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(CINNABAR_BRICK_SLAB));
  public static final Block VERTICAL_SULFUR_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_SULFUR_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(SULFUR_SLAB));
  public static final Block VERTICAL_POLISHED_SULFUR_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_POLISHED_SULFUR_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(POLISHED_SULFUR_SLAB));
  public static final Block VERTICAL_SULFUR_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_SULFUR_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(SULFUR_BRICK_SLAB));
  public static final Block VERTICAL_PRISMARINE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_PRISMARINE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(PRISMARINE_SLAB));
  public static final Block VERTICAL_PRISMARINE_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_PRISMARINE_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(PRISMARINE_BRICK_SLAB));
  public static final Block VERTICAL_DARK_PRISMARINE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_DARK_PRISMARINE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(DARK_PRISMARINE_SLAB));
  public static final Block VERTICAL_NETHER_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_NETHER_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(NETHER_BRICK_SLAB));
  public static final Block VERTICAL_RED_NETHER_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_RED_NETHER_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(RED_NETHER_BRICK_SLAB));
  public static final Block VERTICAL_BLACKSTONE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_BLACKSTONE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(BLACKSTONE_SLAB));
  public static final Block VERTICAL_POLISHED_BLACKSTONE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_POLISHED_BLACKSTONE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(POLISHED_BLACKSTONE_SLAB));
  public static final Block VERTICAL_POLISHED_BLACKSTONE_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_POLISHED_BLACKSTONE_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(POLISHED_BLACKSTONE_BRICK_SLAB));
  public static final Block VERTICAL_END_STONE_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_END_STONE_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(END_STONE_BRICK_SLAB));
  public static final Block VERTICAL_PURPUR_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_PURPUR_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(PURPUR_SLAB));
  public static final Block VERTICAL_QUARTZ_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_QUARTZ_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(QUARTZ_SLAB));
  public static final Block VERTICAL_SMOOTH_QUARTZ_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_SMOOTH_QUARTZ_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(SMOOTH_QUARTZ_SLAB));
  public static final Block VERTICAL_CALCITE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_CALCITE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy((CALCITE_SLAB)));
  public static final Block VERTICAL_POLISHED_CALCITE_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_POLISHED_CALCITE_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy((POLISHED_CALCITE_SLAB)));
  public static final Block VERTICAL_POLISHED_CALCITE_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_POLISHED_CALCITE_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy((POLISHED_CALCITE_BRICK_SLAB)));
  public static final Block VERTICAL_PACKED_ICE_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_PACKED_ICE_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(PACKED_ICE_BRICK_SLAB));
  public static final Block VERTICAL_SNOW_BRICK_SLAB =
      register(
          VerticalSlabBlockItemIds.VERTICAL_SNOW_BRICK_SLAB,
          VerticalSlabBlock::new,
          Properties.ofFullCopy(SNOW_BRICK_SLAB));
  public static final WeatheringCopperCollection<Block> VERTICAL_CUT_COPPER_SLAB =
      WeatheringCopperCollection.registerBlocks(
          VerticalSlabBlockItemIds.VERTICAL_CUT_COPPER_SLAB,
          VerticalSlab::register,
          (weatherState, properties) -> new VerticalSlabBlock(properties),
          OxidizableVerticalSlabBlock::new,
          weatherState -> Properties.ofFullCopy(CUT_COPPER_SLAB.weathering().pick(weatherState)));
  public static final ColorCollection<Block> VERTICAL_WOOL_SLAB =
      ColorCollection.registerBlocks(
          VerticalSlabBlockItemIds.VERTICAL_WOOL_SLAB,
          VerticalSlab::register,
          (color, properties) -> new VerticalSlabBlock(properties),
          colorState -> Properties.ofFullCopy(WOOL_SLAB.pick(colorState)));
  public static final ColorCollection<Block> VERTICAL_CONCRETE_SLAB =
      ColorCollection.registerBlocks(
          VerticalSlabBlockItemIds.VERTICAL_CONCRETE_SLAB,
          VerticalSlab::register,
          (color, properties) -> new VerticalSlabBlock(properties),
          colorState -> Properties.ofFullCopy(CONCRETE_SLAB.pick(colorState)));

  public static final CreativeModeTab VERTICAL_SLAB_GROUP =
      FabricCreativeModeTab.builder()
          .icon(() -> new ItemStack(VerticalSlab.VERTICAL_STONE_SLAB))
          .title(Component.translatable("itemGroup.vertical_slabs"))
          .displayItems(
              (params, output) ->
                  getAllVerticalSlabs().forEach(block -> output.accept(block.asItem())))
          .build();
  public static final ResourceKey<CreativeModeTab> VERTICAL_SLAB_GROUP_KEY =
      ResourceKey.create(
          BuiltInRegistries.CREATIVE_MODE_TAB.key(),
          Identifier.fromNamespaceAndPath(VerticalSlabs.MOD_ID, "item_group"));

  public static Stream<Block> getAllVerticalSlabs() {
    return Stream.of(
            getAllVerticalSlabsForBuildingBlocks(),
            getOrderedVerticalColoredSlabs(VERTICAL_WOOL_SLAB),
            getOrderedVerticalColoredSlabs(VERTICAL_CONCRETE_SLAB))
        .flatMap(s -> s);
  }

  @SuppressWarnings("unchecked")
  public static Stream<Block> getAllVerticalSlabsForBuildingBlocks() {
    return Stream.of(
            VERTICAL_OAK_SLAB,
            VERTICAL_SPRUCE_SLAB,
            VERTICAL_BIRCH_SLAB,
            VERTICAL_JUNGLE_SLAB,
            VERTICAL_ACACIA_SLAB,
            VERTICAL_DARK_OAK_SLAB,
            VERTICAL_MANGROVE_SLAB,
            VERTICAL_CHERRY_SLAB,
            VERTICAL_PALE_OAK_SLAB,
            VERTICAL_POPLAR_SLAB,
            VERTICAL_BAMBOO_SLAB,
            VERTICAL_BAMBOO_MOSAIC_SLAB,
            VERTICAL_CRIMSON_SLAB,
            VERTICAL_WARPED_SLAB,
            VERTICAL_STONE_SLAB,
            VERTICAL_COBBLESTONE_SLAB,
            VERTICAL_MOSSY_COBBLESTONE_SLAB,
            VERTICAL_SMOOTH_STONE_SLAB,
            VERTICAL_STONE_BRICK_SLAB,
            VERTICAL_MOSSY_STONE_BRICK_SLAB,
            VERTICAL_GRANITE_SLAB,
            VERTICAL_POLISHED_GRANITE_SLAB,
            VERTICAL_DIORITE_SLAB,
            VERTICAL_POLISHED_DIORITE_SLAB,
            VERTICAL_ANDESITE_SLAB,
            VERTICAL_POLISHED_ANDESITE_SLAB,
            VERTICAL_COBBLED_DEEPSLATE_SLAB,
            VERTICAL_POLISHED_DEEPSLATE_SLAB,
            VERTICAL_DEEPSLATE_BRICK_SLAB,
            VERTICAL_DEEPSLATE_TILE_SLAB,
            VERTICAL_TUFF_SLAB,
            VERTICAL_POLISHED_TUFF_SLAB,
            VERTICAL_TUFF_BRICK_SLAB,
            VERTICAL_BRICK_SLAB,
            VERTICAL_MUD_BRICK_SLAB,
            VERTICAL_RESIN_BRICK_SLAB,
            VERTICAL_SANDSTONE_SLAB,
            VERTICAL_SMOOTH_SANDSTONE_SLAB,
            VERTICAL_CUT_SANDSTONE_SLAB,
            VERTICAL_RED_SANDSTONE_SLAB,
            VERTICAL_SMOOTH_RED_SANDSTONE_SLAB,
            VERTICAL_CUT_RED_SANDSTONE_SLAB,
            VERTICAL_CINNABAR_SLAB,
            VERTICAL_POLISHED_CINNABAR_SLAB,
            VERTICAL_CINNABAR_BRICK_SLAB,
            VERTICAL_SULFUR_SLAB,
            VERTICAL_POLISHED_SULFUR_SLAB,
            VERTICAL_SULFUR_BRICK_SLAB,
            VERTICAL_PRISMARINE_SLAB,
            VERTICAL_PRISMARINE_BRICK_SLAB,
            VERTICAL_DARK_PRISMARINE_SLAB,
            VERTICAL_NETHER_BRICK_SLAB,
            VERTICAL_RED_NETHER_BRICK_SLAB,
            VERTICAL_BLACKSTONE_SLAB,
            VERTICAL_POLISHED_BLACKSTONE_SLAB,
            VERTICAL_POLISHED_BLACKSTONE_BRICK_SLAB,
            VERTICAL_END_STONE_BRICK_SLAB,
            VERTICAL_PURPUR_SLAB,
            VERTICAL_QUARTZ_SLAB,
            VERTICAL_SMOOTH_QUARTZ_SLAB,
            VERTICAL_CALCITE_SLAB,
            VERTICAL_POLISHED_CALCITE_SLAB,
            VERTICAL_POLISHED_CALCITE_BRICK_SLAB,
            VERTICAL_PACKED_ICE_BRICK_SLAB,
            VERTICAL_SNOW_BRICK_SLAB,
            VERTICAL_CUT_COPPER_SLAB.asList().stream())
        .flatMap(
            s -> {
              if (s instanceof Stream) return (Stream<Block>) s;
              return Stream.of((Block) s);
            });
  }

  public static Stream<Block> getOrderedVerticalColoredSlabs(
      ColorCollection<Block> colorCollection) {
    // Mirrored from CreativeModeTabs since for some reason this isn't the default ordering in the
    // code..
    List<DyeColor> gameplayColorOrder =
        List.of(
            DyeColor.WHITE,
            DyeColor.LIGHT_GRAY,
            DyeColor.GRAY,
            DyeColor.BLACK,
            DyeColor.BROWN,
            DyeColor.RED,
            DyeColor.ORANGE,
            DyeColor.YELLOW,
            DyeColor.LIME,
            DyeColor.GREEN,
            DyeColor.CYAN,
            DyeColor.LIGHT_BLUE,
            DyeColor.BLUE,
            DyeColor.PURPLE,
            DyeColor.MAGENTA,
            DyeColor.PINK);
    return gameplayColorOrder.stream().map(colorCollection::pick);
  }

  private static Block register(
      BlockItemId name,
      Function<BlockBehaviour.Properties, Block> blockFactory,
      BlockBehaviour.Properties properties) {
    return register(name, blockFactory, properties, null);
  }

  private static Block register(
      BlockItemId name,
      Function<BlockBehaviour.Properties, Block> blockFactory,
      BlockBehaviour.Properties properties,
      @Nullable ResourceKey<ContextIntProvider> burnTime) {
    Block block = blockFactory.apply(properties.setId(name.block()));

    Item.Properties itemProperties =
        new Item.Properties().setId(name.item()).useBlockDescriptionPrefix();
    if (burnTime != null) {
      itemProperties = itemProperties.cookingFuel(burnTime);
    }
    BlockItem blockItem = new BlockItem(block, itemProperties);
    Registry.register(BuiltInRegistries.ITEM, name.item(), blockItem);

    return Registry.register(BuiltInRegistries.BLOCK, name.block(), block);
  }

  public static void initialize() {
    Registry.register(
        BuiltInRegistries.CREATIVE_MODE_TAB, VERTICAL_SLAB_GROUP_KEY, VERTICAL_SLAB_GROUP);

    CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS)
        .register(
            (itemGroup) ->
                getAllVerticalSlabsForBuildingBlocks()
                    .forEach(block -> itemGroup.accept(block.asItem())));
    CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COLORED_BLOCKS)
        .register(
            itemGroup -> {
              getOrderedVerticalColoredSlabs(VERTICAL_WOOL_SLAB)
                  .forEach(block -> itemGroup.accept(block.asItem()));
              getOrderedVerticalColoredSlabs(VERTICAL_CONCRETE_SLAB)
                  .forEach(block -> itemGroup.accept(block.asItem()));
            });
    OxidizableBlocksRegistry.registerWeatheringCopperBlocks(VERTICAL_CUT_COPPER_SLAB);

    // Try to add vertical wooden slabs to flammables in fire block
    FlammableBlockRegistry.getDefaultInstance()
        .add(VerticalSlabBlockItemTagIds.VERTICAL_FLAMMABLE_SLABS.block(), 5, 20);

    // Modify wax on/off to include vertical cut copper slabs
    AdvancementEvents.MODIFY.register(
        ((id, builder, source, registries) -> {
          if (id.equals(Identifier.withDefaultNamespace("husbandry/wax_on"))
              || id.equals(Identifier.withDefaultNamespace("husbandry/wax_off"))) {
            boolean isWaxOn = id.equals(Identifier.withDefaultNamespace("husbandry/wax_on"));
            Criterion<ItemUsedOnLocationTrigger.TriggerInstance> verticalSlabCriteria =
                isWaxOn
                    ? ItemUsedOnLocationTrigger.TriggerInstance.itemUsedOnBlock(
                        LocationPredicate.Builder.location()
                            .setBlock(
                                BlockPredicate.Builder.block()
                                    .of(
                                        BuiltInRegistries.BLOCK,
                                        HoneycombItem.WAXABLES.get().keySet())),
                        ItemPredicate.Builder.item().of(BuiltInRegistries.ITEM, Items.HONEYCOMB))
                    : ItemUsedOnLocationTrigger.TriggerInstance.itemUsedOnBlock(
                        LocationPredicate.Builder.location()
                            .setBlock(
                                BlockPredicate.Builder.block()
                                    .of(
                                        BuiltInRegistries.BLOCK,
                                        HoneycombItem.WAXABLES.get().values())),
                        ItemPredicate.Builder.item()
                            .of(BuiltInRegistries.ITEM, WAX_SCRAPING_TOOLS));
            String criteriaName = isWaxOn ? "vertical_slabs_wax_on" : "vertical_slabs_wax_off";

            builder
                .addCriterion(criteriaName, verticalSlabCriteria)
                .requireCriterion(criteriaName)
                .requirements(
                    AdvancementRequirements.Strategy.OR.create(builder.getRequirements().names()));
          }
        }));
  }
}
