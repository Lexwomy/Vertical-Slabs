package lexwomy.verticalslabs.references;

import static lexwomy.verticalslabs.VerticalSlabs.identifier;

import net.minecraft.tags.BlockItemTagId;

public class VerticalSlabBlockItemTagIds {
  public static final BlockItemTagId VERTICAL_SLABS = createBlockItemTagId("vertical_slabs");
  public static final BlockItemTagId VERTICAL_WOODEN_SLABS =
      createBlockItemTagId("vertical_wooden_slabs");
  public static final BlockItemTagId VERTICAL_WOOL_SLABS =
      createBlockItemTagId("vertical_wool_slabs");
  public static final BlockItemTagId VERTICAL_CONCRETE_SLABS =
      createBlockItemTagId("vertical_concrete_slabs");
  public static final BlockItemTagId VERTICAL_MINEABLE_SLABS =
      createBlockItemTagId("vertical_mineable_slabs");
  public static final BlockItemTagId VERTICAL_FLAMMABLE_SLABS =
      createBlockItemTagId("vertical_flammable_slabs");
  public static final BlockItemTagId VERTICAL_SHOVELABLE_SLABS =
      createBlockItemTagId("vertical_shovelable_slabs");

  public static BlockItemTagId createBlockItemTagId(final String path) {
    return BlockItemTagId.create(identifier(path), identifier(path));
  }

  public static void initialize() {}
  ;
}
