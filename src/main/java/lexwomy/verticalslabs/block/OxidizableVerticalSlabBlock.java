package lexwomy.verticalslabs.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class OxidizableVerticalSlabBlock extends VerticalSlabBlock implements WeatheringCopper {
  private final WeatheringCopper.WeatherState oxidationLevel;

  public OxidizableVerticalSlabBlock(
      WeatheringCopper.WeatherState oxidationLevel, BlockBehaviour.Properties settings) {
    super(settings);
    this.oxidationLevel = oxidationLevel;
  }


  protected void randomTick(
      BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
    this.changeOverTime(state, world, pos, random);
  }

  protected boolean isRandomlyTicking(BlockState state) {
    return WeatheringCopper.getNext(state.getBlock()).isPresent();
  }

  public WeatheringCopper.WeatherState getAge() {
    return this.oxidationLevel;
  }
}
