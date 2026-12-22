package lexwomy.verticalslabs.data;

import static net.minecraft.data.recipes.RecipeProvider.getConversionRecipeName;
import static net.minecraft.data.recipes.RecipeProvider.getHasName;

import java.util.List;
import lexwomy.verticalslabs.block.VerticalSlab;
import lexwomy.verticalslabs.references.VerticalSlabBlockItemIds;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.data.recipes.*;
import net.minecraft.references.BlockItemId;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WeatheringCopper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

// A recipe will be generated for every block in stonecutterInputs if stonecuttable,
// while a generic crafting recipe will be generated for the input block
public record VerticalSlabDetails(
    @NotNull String slabName,
    @NotNull BlockItemId slabId,
    @NotNull Block slab,
    @NotNull Block textureSource,
    @NotNull VerticalSlabBlockModelGenerator verticalSlabBlockModelGenerator,
    @Nullable List<Block> craftingRecipeInput,
    @Nullable List<Block> stonecutterRecipeInputs,
    @Nullable List<ResourceCondition> resourceConditions) {

  public VerticalSlabDetails(
      @NotNull String slabName,
      @NotNull BlockItemId slabId,
      @NotNull Block slab,
      @NotNull Block textureSource,
      @NotNull VerticalSlabBlockModelGenerator verticalSlabBlockModelGenerator,
      @Nullable List<Block> craftingRecipeInput,
      @Nullable List<Block> stonecutterRecipeInputs) {
    this(
        slabName,
        slabId,
        slab,
        textureSource,
        verticalSlabBlockModelGenerator,
        craftingRecipeInput,
        stonecutterRecipeInputs,
        null);
  }

  public VerticalSlabDetails(
      @NotNull String slabName,
      @NotNull BlockItemId slabId,
      @NotNull Block slab,
      @NotNull Block textureSource,
      @NotNull VerticalSlabBlockModelGenerator verticalSlabBlockModelGenerator,
      @Nullable List<Block> craftingRecipeInput) {
    this(
        slabName,
        slabId,
        slab,
        textureSource,
        verticalSlabBlockModelGenerator,
        craftingRecipeInput,
        null,
        null);
  }

  public VerticalSlabDetails(
      @NotNull String slabName,
      @NotNull BlockItemId slabId,
      @NotNull Block slab,
      @NotNull Block textureSource,
      @NotNull VerticalSlabBlockModelGenerator verticalSlabBlockModelGenerator) {
    this(slabName, slabId, slab, textureSource, verticalSlabBlockModelGenerator, null, null, null);
  }

  public static VerticalSlabDetails createFromCutCopperCollection(
      @NotNull String slabName,
      @NotNull WeatheringCopper.WeatherState weatherState,
      boolean waxed) {
    if (!waxed) {
      return new VerticalSlabDetails(
          slabName,
          VerticalSlabBlockItemIds.VERTICAL_CUT_COPPER_SLAB.weathering().pick(weatherState),
          VerticalSlab.VERTICAL_CUT_COPPER_SLAB.weathering().pick(weatherState),
          Blocks.CUT_COPPER.weathering().pick(weatherState),
          BottomTopBasedBlockModelGenerator.simpleUVLockedBlockModel(),
          List.of(Blocks.CUT_COPPER.weathering().pick(weatherState)),
          List.of(
              Blocks.COPPER_BLOCK.weathering().pick(weatherState),
              Blocks.CUT_COPPER.weathering().pick(weatherState)));
    } else {
      return new VerticalSlabDetails(
          slabName,
          VerticalSlabBlockItemIds.VERTICAL_CUT_COPPER_SLAB.waxed().pick(weatherState),
          VerticalSlab.VERTICAL_CUT_COPPER_SLAB.waxed().pick(weatherState),
          Blocks.CUT_COPPER.weathering().pick(weatherState),
          BottomTopBasedBlockModelGenerator.simpleUVLockedBlockModel(),
          List.of(Blocks.CUT_COPPER.waxed().pick(weatherState)),
          List.of(
              Blocks.COPPER_BLOCK.waxed().pick(weatherState),
              Blocks.CUT_COPPER.waxed().pick(weatherState)));
    }
  }

  public static VerticalSlabDetails createFromWoolCollection(
      @NotNull String slabName, @NotNull DyeColor color) {
    return new VerticalSlabDetails(
        slabName,
        VerticalSlabBlockItemIds.VERTICAL_WOOL_SLAB.pick(color),
        VerticalSlab.VERTICAL_WOOL_SLAB.pick(color),
        Blocks.WOOL.pick(color),
        BottomTopBasedBlockModelGenerator.simpleUVLockedBlockModel(),
        List.of(Blocks.WOOL.pick(color)));
  }

  public static VerticalSlabDetails createFromConcreteCollection(
      @NotNull String slabName, @NotNull DyeColor color) {
    return new VerticalSlabDetails(
        slabName,
        VerticalSlabBlockItemIds.VERTICAL_CONCRETE_SLAB.pick(color),
        VerticalSlab.VERTICAL_CONCRETE_SLAB.pick(color),
        Blocks.CONCRETE.pick(color),
        BottomTopBasedBlockModelGenerator.simpleUVLockedBlockModel(),
        List.of(Blocks.CONCRETE.pick(color)),
        List.of(Blocks.CONCRETE.pick(color)));
  }

  public void generateBlockModels(BlockModelGenerators blockModelGenerators) {
    this.verticalSlabBlockModelGenerator.generateBlockModels(
        this.slab, this.textureSource, blockModelGenerators);
  }

  public void generateRecipes(
      RecipeProvider recipeProvider,
      RecipeOutput recipeOutput,
      ConditionWrapper<RecipeOutput> conditionWrapper) {
    if (this.craftingRecipeInput != null) {
      ShapedRecipeBuilder slabRecipe =
          recipeProvider
              .shaped(RecipeCategory.BUILDING_BLOCKS, this.slab, 6)
              .define('#', Ingredient.of(this.craftingRecipeInput.stream()))
              .pattern("#")
              .pattern("#")
              .pattern("#");
      this.craftingRecipeInput.forEach(
          ingredient ->
              slabRecipe.unlockedBy(getHasName(ingredient), recipeProvider.has(ingredient)));
      RecipeOutput output = recipeOutput;
      if (this.resourceConditions != null) {
        output =
            conditionWrapper.withConditions(
                recipeOutput, this.resourceConditions.toArray(ResourceCondition[]::new));
      }
      slabRecipe.save(output);
    }
    if (this.stonecutterRecipeInputs != null) {
      this.stonecutterRecipeInputs.forEach(
          stonecutterRecipeInput -> {
            SingleItemRecipeBuilder stonecutterRecipe =
                SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(stonecutterRecipeInput),
                        RecipeCategory.BUILDING_BLOCKS,
                        this.slab,
                        2)
                    .unlockedBy(
                        getHasName(stonecutterRecipeInput),
                        recipeProvider.has(stonecutterRecipeInput));
            RecipeOutput output = recipeOutput;
            if (this.resourceConditions != null) {
              output =
                  conditionWrapper.withConditions(
                      recipeOutput, this.resourceConditions.toArray(ResourceCondition[]::new));
            }
            stonecutterRecipe.save(
                output,
                getConversionRecipeName(this.slab, stonecutterRecipeInput) + "_stonecutting");
          });
    }
  }

  public void generateTranslation(FabricLanguageProvider.TranslationBuilder translationBuilder) {
    translationBuilder.add(this.slab, this.slabName);
  }
}
