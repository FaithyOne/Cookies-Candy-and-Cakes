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
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class CursedCakeBlock extends CakeBlock {

  public static final String ID = "cursed_cake";
  public static final MapCodec<CakeBlock> CODEC = simpleCodec(CursedCakeBlock::new);

  public CursedCakeBlock(final Properties properties) {
    super(properties);
  }

  @Override
  public MapCodec<CakeBlock> codec() {
    return CODEC;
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
    // Candle cakes require their own registered block variants. Keep this cake cursed instead of
    // letting vanilla replace it with a normal candle cake.
    return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
  }

  @Override
  protected InteractionResult useWithoutItem(
      BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
    InteractionResult result = super.useWithoutItem(state, level, pos, player, hitResult);
    if (!level.isClientSide && result.consumesAction()) {
      applyRandomEffect(level, player);
    }
    return result;
  }

  private static void applyRandomEffect(final Level level, final Player player) {
    MobEffectInstance effect =
        switch (level.getRandom().nextInt(6)) {
          case 0 -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 20, 0);
          case 1 -> new MobEffectInstance(MobEffects.NIGHT_VISION, 30 * 20, 0);
          case 2 -> new MobEffectInstance(MobEffects.REGENERATION, 5 * 20, 0);
          case 3 -> new MobEffectInstance(MobEffects.CONFUSION, 15 * 20, 0);
          case 4 -> new MobEffectInstance(MobEffects.DARKNESS, 10 * 20, 0);
          default -> new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 15 * 20, 0);
        };
    player.addEffect(effect);
  }
}
