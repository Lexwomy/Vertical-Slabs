import java.lang.reflect.Method;
import java.util.List;
import lexwomy.verticalslabs.block.VerticalSlab;
import lexwomy.verticalslabs.block.VerticalSlabBlock;
import lexwomy.verticalslabs.block.VerticalSlabType;
import net.fabricmc.fabric.api.gametest.v1.CustomTestMethodInvoker;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class VerticalSlabsPlacementGameTest implements CustomTestMethodInvoker {
  private static final Block TEST_SLAB = VerticalSlab.VERTICAL_STONE_SLAB;
  private static final List<SidePlacementTestCase> SIDE_PLACEMENT_TEST_CASES =
      List.of(
          new SidePlacementTestCase(new BlockPos(2, 0, 0), new Vec3(0, 0, -0.5), Direction.NORTH),
          new SidePlacementTestCase(new BlockPos(0, 0, 2), new Vec3(-0.5, 0, 0), Direction.WEST),
          new SidePlacementTestCase(new BlockPos(2, 0, 4), new Vec3(0, 0, 0.5), Direction.SOUTH),
          new SidePlacementTestCase(new BlockPos(4, 0, 2), new Vec3(0.5, 0, 0), Direction.EAST));

  private static Player setUpPlayer(GameTestHelper context, ItemStack itemStack) {
    Player player = context.makeMockPlayer(GameType.CREATIVE);
    GameType.CREATIVE.updatePlayerAbilities(player.getAbilities());
    player.getAbilities().flying = true;
    player.setItemInHand(InteractionHand.MAIN_HAND, itemStack);
    return player;
  }

  private static void placeBlock(Vec3 hit, Direction normal, BlockPos absolutePos, Player player) {
    player
        .getItemInHand(InteractionHand.MAIN_HAND)
        .useOn(
            new UseOnContext(
                player,
                InteractionHand.MAIN_HAND,
                new BlockHitResult(hit, normal, absolutePos, false)));
  }

  private static BlockState makeBlockState(
      Direction facing, VerticalSlabType type, boolean waterlogged) {
    return TEST_SLAB
        .defaultBlockState()
        .setValue(VerticalSlabBlock.FACING, facing)
        .setValue(VerticalSlabBlock.TYPE, type)
        .setValue(VerticalSlabBlock.WATERLOGGED, waterlogged);
  }

  @GameTest
  public void testSidePlacement(GameTestHelper context) {
    ItemStack testItemStack = new ItemStack(TEST_SLAB);
    BlockPos relativeCenterPos = new BlockPos(2, 1, 2);
    BlockPos absoluteCenterPos = context.absolutePos(relativeCenterPos);
    context.setBlock(relativeCenterPos, Blocks.STONE);
    context.assertBlockPresent(Blocks.STONE, relativeCenterPos);

    Player player = setUpPlayer(context, testItemStack);

    for (SidePlacementTestCase testCase : SIDE_PLACEMENT_TEST_CASES) {
      BlockPos absolutePlayerPos = context.absolutePos(testCase.playerPos());
      player.teleportTo(
          absolutePlayerPos.getX(), absolutePlayerPos.getY(), absolutePlayerPos.getZ());
      player.setYRot(testCase.normal().getOpposite().toYRot());
      placeBlock(
          Vec3.atCenterOf(absoluteCenterPos).add(testCase.offset()),
          testCase.normal(),
          absoluteCenterPos,
          player);

      BlockState expected = makeBlockState(testCase.normal(), VerticalSlabType.BOTTOM, false);
      BlockPos relativePlacedPos = relativeCenterPos.relative(testCase.normal());
      context.assertBlockState(relativePlacedPos, expected);

      placeBlock(
          Vec3.atCenterOf(absoluteCenterPos).add(testCase.offset()).add(testCase.offset()),
          testCase.normal(),
          absoluteCenterPos,
          player);

      expected = expected.setValue(VerticalSlabBlock.TYPE, VerticalSlabType.DOUBLE);
      context.assertBlockState(relativePlacedPos, expected);
    }

    context.succeed();
  }

  @GameTest
  public void testTopPlacement(GameTestHelper context) {
    ItemStack testItemStack = new ItemStack(TEST_SLAB);
    BlockPos relativeCenterPos = new BlockPos(0, 0, 0);
    BlockPos absoluteCenterPos = context.absolutePos(relativeCenterPos);
    BlockPos relativePlacedPos = relativeCenterPos.relative(Direction.UP);
    context.setBlock(relativeCenterPos, Blocks.STONE);
    context.assertBlockPresent(Blocks.STONE, relativeCenterPos);

    Player player = setUpPlayer(context, testItemStack);
    player.teleportTo(
        absoluteCenterPos.getX(), absoluteCenterPos.getY() + 2, absoluteCenterPos.getZ());

    for (Direction facing :
        List.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST)) {
      BlockState bottomExpected =
          makeBlockState(facing.getOpposite(), VerticalSlabType.BOTTOM, false);
      BlockState topExpected = makeBlockState(facing.getOpposite(), VerticalSlabType.TOP, false);
      BlockState doubleExpected =
          makeBlockState(facing.getOpposite(), VerticalSlabType.DOUBLE, false);
      player.setYRot(facing.toYRot());
      for (double d : List.of(0.25, -0.25)) {
        placeBlock(
            Vec3.atCenterOf(absoluteCenterPos)
                .add(d * facing.getStepX(), 0.5, d * facing.getStepZ()),
            Direction.UP,
            absoluteCenterPos,
            player);

        context.assertBlockState(relativePlacedPos, d == 0.25 ? bottomExpected : topExpected);

        placeBlock(
            Vec3.atCenterOf(absoluteCenterPos)
                .add(-d * facing.getStepX(), 0.5, d * facing.getStepZ()),
            Direction.UP,
            absoluteCenterPos,
            player);

        context.assertBlockState(relativePlacedPos, doubleExpected);

        context.setBlock(relativePlacedPos, Blocks.AIR);
      }
    }
    context.succeed();
  }

  @GameTest
  public void testAdjacentPlacement(GameTestHelper context) {
    ItemStack testItemStack = new ItemStack(TEST_SLAB);
    BlockPos relativeCenterPos = new BlockPos(2, 2, 2);
    BlockPos absoluteCenterPos = context.absolutePos(relativeCenterPos);
    BlockState expectedSlabState = makeBlockState(Direction.NORTH, VerticalSlabType.BOTTOM, false);

    context.setBlock(relativeCenterPos, expectedSlabState);
    context.assertBlockPresent(VerticalSlab.VERTICAL_STONE_SLAB, relativeCenterPos);

    Player player = setUpPlayer(context, testItemStack);
    player.setYRot(Direction.SOUTH.toYRot());

    for (Direction normal : List.of(Direction.UP, Direction.EAST, Direction.DOWN, Direction.WEST)) {
      BlockPos relativePlacedPos = relativeCenterPos.relative(normal);
      placeBlock(
          Vec3.atCenterOf(absoluteCenterPos)
              .add(0.5 * normal.getStepX(), 0.5 * normal.getStepY(), 0.25),
          normal,
          absoluteCenterPos,
          player);

      context.assertBlockState(relativePlacedPos, expectedSlabState);
    }

    context.succeed();
  }

  @Override
  public void invokeTestMethod(GameTestHelper helper, Method method)
      throws ReflectiveOperationException {
    method.invoke(this, helper);
  }

  private record SidePlacementTestCase(BlockPos playerPos, Vec3 offset, Direction normal) {}
}
