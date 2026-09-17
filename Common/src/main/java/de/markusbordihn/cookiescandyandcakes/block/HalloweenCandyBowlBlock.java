/*
 * Copyright 2025 Markus Bordihn
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
 * associated documentation files (the "Software"), to deal in the Software without restriction,
 * including without limitation the rights to use, copy, modify, merge, publish, distribute,
 * sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or
 * substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
 * NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */

package de.markusbordihn.cookiescandyandcakes.block;

import com.mojang.serialization.MapCodec;
import de.markusbordihn.cookiescandyandcakes.registry.ModItems;
import de.markusbordihn.cookiescandyandcakes.registry.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class HalloweenCandyBowlBlock extends Block {

  public static final String ID = "halloween_candy_bowl";
  public static final MapCodec<HalloweenCandyBowlBlock> CODEC =
      simpleCodec(HalloweenCandyBowlBlock::new);
  public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
  public static final BooleanProperty FILLED = BooleanProperty.create("filled");

  private static final VoxelShape SHAPE =
      Shapes.or(
          Block.box(3.0, 0.0, 3.0, 13.0, 2.0, 13.0),
          Block.box(2.0, 2.0, 2.0, 14.0, 5.0, 14.0));

  public HalloweenCandyBowlBlock(final Properties properties) {
    super(properties);
    registerDefaultState(
        stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(FILLED, true));
  }

  @Override
  protected MapCodec<? extends Block> codec() {
    return CODEC;
  }

  @Override
  protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
    builder.add(FACING, FILLED);
  }

  @Override
  public BlockState getStateForPlacement(BlockPlaceContext context) {
    return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
  }

  @Override
  protected VoxelShape getShape(
      BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
    return SHAPE;
  }

  @Override
  protected InteractionResult useWithoutItem(
      BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
    if (!state.getValue(FILLED)) {
      return InteractionResult.PASS;
    }

    if (!level.isClientSide) {
      Item candy = getRandomCandy(level);
      ItemStack candyStack = new ItemStack(candy);
      if (!player.addItem(candyStack)) {
        Block.popResource(level, pos.above(), candyStack);
      }
      level.setBlock(pos, state.setValue(FILLED, false), Block.UPDATE_ALL);
      level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5F, 1.0F);
      level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
    }
    return InteractionResult.SUCCESS;
  }

  @Override
  protected ItemInteractionResult useItemOn(
      ItemStack itemStack,
      BlockState state,
      Level level,
      BlockPos pos,
      Player player,
      InteractionHand hand,
      BlockHitResult hitResult) {
    if (state.getValue(FILLED) || !itemStack.is(ModTags.CANDIES)) {
      return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    if (!level.isClientSide) {
      itemStack.consume(1, player);
      level.setBlock(pos, state.setValue(FILLED, true), Block.UPDATE_ALL);
      level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5F, 1.2F);
      level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
    }
    return ItemInteractionResult.SUCCESS;
  }

  private static Item getRandomCandy(final Level level) {
    return switch (level.getRandom().nextInt(8)) {
      case 0 -> ModItems.APPLE_CANDY;
      case 1 -> ModItems.CHOCOLATE_CANDY;
      case 2 -> ModItems.CHORUS_CANDY;
      case 3 -> ModItems.GLOW_BERRY_CANDY;
      case 4 -> ModItems.GOLDEN_CANDY;
      case 5 -> ModItems.MELON_CANDY;
      case 6 -> ModItems.PUMPKIN_CANDY;
      default -> ModItems.SWEET_BERRY_CANDY;
    };
  }
}
