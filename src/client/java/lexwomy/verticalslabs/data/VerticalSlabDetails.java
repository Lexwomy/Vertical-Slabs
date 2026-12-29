package lexwomy.verticalslabs.data;

import static net.minecraft.data.recipes.RecipeProvider.getConversionRecipeName;
import static net.minecraft.data.recipes.RecipeProvider.getHasName;

import java.util.List;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

// A recipe will be generated for every block in stonecutterInputs if stonecuttable,
// while a generic crafting recipe will be generated for the input block
public record VerticalSlabDetails(
    @NotNull String slabName,
    @NotNull Block slab,
    @NotNull Block textureSource,
    @NotNull VerticalSlabBlockModelGenerator verticalSlabBlockModelGenerator,
    @Nullable List<Block> craftingRecipeInput,
    @Nullable List<Block> stonecutterRecipeInputs,
    @Nullable List<ResourceCondition> resourceConditions) {

  public VerticalSlabDetails(
      @NotNull String slabName,
      @NotNull Block slab,
      @NotNull Block textureSource,
      @NotNull VerticalSlabBlockModelGenerator verticalSlabBlockModelGenerator,
      @Nullable List<Block> craftingRecipeInput) {
    this(
        slabName,
        slab,
        textureSource,
        verticalSlabBlockModelGenerator,
        craftingRecipeInput,
        null,
        null);
  }

  public VerticalSlabDetails(
      @NotNull String slabName,
      @NotNull Block slab,
      @NotNull Block textureSource,
      @NotNull VerticalSlabBlockModelGenerator verticalSlabBlockModelGenerator) {
    this(slabName, slab, textureSource, verticalSlabBlockModelGenerator, null, null, null);
  }

  public VerticalSlabDetails(
      @NotNull String slabName,
      @NotNull Block slab,
      @NotNull Block textureSource,
      @NotNull VerticalSlabBlockModelGenerator verticalSlabBlockModelGenerator,
      @Nullable List<Block> craftingRecipeInput,
      @Nullable List<Block> stonecutterRecipeInputs) {
    this(
        slabName,
        slab,
        textureSource,
        verticalSlabBlockModelGenerator,
        craftingRecipeInput,
        stonecutterRecipeInputs,
        null);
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
                output, this.resourceConditions.toArray(ResourceCondition[]::new));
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
