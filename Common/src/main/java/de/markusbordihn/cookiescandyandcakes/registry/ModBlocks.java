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

package de.markusbordihn.cookiescandyandcakes.registry;

import de.markusbordihn.cookiescandyandcakes.block.DarkChocolateBrickStairsBlock;
import de.markusbordihn.cookiescandyandcakes.block.DarkChocolateDoorBlock;
import de.markusbordihn.cookiescandyandcakes.block.DarkChocolateTrapDoorBlock;
import de.markusbordihn.cookiescandyandcakes.block.BlackCatStatueBlock;
import de.markusbordihn.cookiescandyandcakes.block.CursedCakeBlock;
import de.markusbordihn.cookiescandyandcakes.block.GlowingChocolatePumpkinBlock;
import de.markusbordihn.cookiescandyandcakes.block.GlazedGingerbreadBlock;
import de.markusbordihn.cookiescandyandcakes.block.GingerCropBlock;
import de.markusbordihn.cookiescandyandcakes.block.GingerbreadDoorBlock;
import de.markusbordihn.cookiescandyandcakes.block.GingerbreadStairsBlock;
import de.markusbordihn.cookiescandyandcakes.block.GingerbreadTrapDoorBlock;
import de.markusbordihn.cookiescandyandcakes.block.HalloweenCandyBowlBlock;
import de.markusbordihn.cookiescandyandcakes.block.HalloweenStatueBlock;
import de.markusbordihn.cookiescandyandcakes.block.LicoriceStairsBlock;
import de.markusbordihn.cookiescandyandcakes.block.PumpkinHeadCookieJarBlock;
import de.markusbordihn.cookiescandyandcakes.block.ShulkerBoxCookieJarBlock;
import de.markusbordihn.cookiescandyandcakes.block.SkeletonHeadCookieJarBlock;
import de.markusbordihn.cookiescandyandcakes.block.TntCookieJarBlock;
import de.markusbordihn.cookiescandyandcakes.block.VanillaBeanCropBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SlimeBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StainedGlassBlock;
import net.minecraft.world.level.block.StainedGlassPaneBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class ModBlocks {

  public static final PumpkinHeadCookieJarBlock PUMPKIN_HEAD_COOKIE_JAR =
      new PumpkinHeadCookieJarBlock(
          BlockBehaviour.Properties.of()
              .mapColor(MapColor.COLOR_ORANGE)
              .strength(0.3F)
              .sound(SoundType.WOOD)
              .noOcclusion());
  public static final ShulkerBoxCookieJarBlock SHULKER_BOX_COOKIE_JAR =
      new ShulkerBoxCookieJarBlock(
          BlockBehaviour.Properties.of()
              .mapColor(MapColor.COLOR_PURPLE)
              .strength(2.0F)
              .sound(SoundType.STONE)
              .noOcclusion());
  public static final TntCookieJarBlock TNT_COOKIE_JAR =
      new TntCookieJarBlock(
          BlockBehaviour.Properties.of()
              .mapColor(MapColor.FIRE)
              .strength(0.3F)
              .sound(SoundType.GRASS)
              .noOcclusion());
  public static final SkeletonHeadCookieJarBlock SKELETON_HEAD_COOKIE_JAR =
      new SkeletonHeadCookieJarBlock(
          BlockBehaviour.Properties.of()
              .mapColor(MapColor.TERRACOTTA_WHITE)
              .strength(0.3F)
              .sound(SoundType.BONE_BLOCK)
              .noOcclusion());
  public static final VanillaBeanCropBlock VANILLA_BEAN_CROP =
      new VanillaBeanCropBlock(
          BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)
              .mapColor(MapColor.PLANT)
              .noCollission()
              .randomTicks()
              .instabreak()
              .sound(SoundType.CROP)
              .pushReaction(PushReaction.DESTROY));
  public static final GingerCropBlock GINGER_CROP =
      new GingerCropBlock(
          BlockBehaviour.Properties.ofFullCopy(Blocks.CARROTS)
              .mapColor(MapColor.PLANT)
              .noCollission()
              .randomTicks()
              .instabreak()
              .sound(SoundType.CROP)
              .pushReaction(PushReaction.DESTROY));
  public static final Block GINGERBREAD_BLOCK =
      new Block(
          BlockBehaviour.Properties.of()
              .mapColor(MapColor.COLOR_BROWN)
              .strength(0.5F)
              .sound(SoundType.WOOL));
  public static final StairBlock GINGERBREAD_STAIRS =
      new GingerbreadStairsBlock(
          GINGERBREAD_BLOCK.defaultBlockState(),
          BlockBehaviour.Properties.ofFullCopy(GINGERBREAD_BLOCK));
  public static final SlabBlock GINGERBREAD_SLAB =
      new SlabBlock(BlockBehaviour.Properties.ofFullCopy(GINGERBREAD_BLOCK));
  public static final DoorBlock GINGERBREAD_DOOR =
      new GingerbreadDoorBlock(
          BlockSetType.OAK,
          BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR)
              .mapColor(MapColor.COLOR_BROWN)
              .sound(SoundType.WOOL));
  public static final TrapDoorBlock GINGERBREAD_TRAPDOOR =
      new GingerbreadTrapDoorBlock(
          BlockSetType.OAK,
          BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR)
              .mapColor(MapColor.COLOR_BROWN)
              .sound(SoundType.WOOL));
  public static final FenceBlock GINGERBREAD_FENCE =
      new FenceBlock(
          BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE)
              .mapColor(MapColor.COLOR_BROWN)
              .sound(SoundType.WOOL));
  public static final FenceGateBlock GINGERBREAD_FENCE_GATE =
      new FenceGateBlock(
          WoodType.OAK,
          BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE)
              .mapColor(MapColor.COLOR_BROWN)
              .sound(SoundType.WOOL));
  public static final GlazedGingerbreadBlock FROSTED_GINGERBREAD_BLOCK =
      new GlazedGingerbreadBlock(BlockBehaviour.Properties.ofFullCopy(GINGERBREAD_BLOCK));
  public static final StairBlock FROSTED_GINGERBREAD_STAIRS =
      new GingerbreadStairsBlock(
          FROSTED_GINGERBREAD_BLOCK.defaultBlockState(),
          BlockBehaviour.Properties.ofFullCopy(FROSTED_GINGERBREAD_BLOCK));
  public static final SlabBlock FROSTED_GINGERBREAD_SLAB =
      new SlabBlock(BlockBehaviour.Properties.ofFullCopy(FROSTED_GINGERBREAD_BLOCK));
  public static final GlazedGingerbreadBlock CHOCOLATE_DRIP_GINGERBREAD_BLOCK =
      new GlazedGingerbreadBlock(BlockBehaviour.Properties.ofFullCopy(GINGERBREAD_BLOCK));
  public static final StairBlock CHOCOLATE_DRIP_GINGERBREAD_STAIRS =
      new GingerbreadStairsBlock(
          CHOCOLATE_DRIP_GINGERBREAD_BLOCK.defaultBlockState(),
          BlockBehaviour.Properties.ofFullCopy(CHOCOLATE_DRIP_GINGERBREAD_BLOCK));
  public static final SlabBlock CHOCOLATE_DRIP_GINGERBREAD_SLAB =
      new SlabBlock(BlockBehaviour.Properties.ofFullCopy(CHOCOLATE_DRIP_GINGERBREAD_BLOCK));
  public static final Block CANDY_CORN_BLOCK =
      new Block(
          BlockBehaviour.Properties.of()
              .mapColor(MapColor.COLOR_ORANGE)
              .strength(0.5F)
              .sound(SoundType.HONEY_BLOCK));
  public static final HalloweenCandyBowlBlock HALLOWEEN_CANDY_BOWL =
      new HalloweenCandyBowlBlock(
          BlockBehaviour.Properties.of()
              .mapColor(MapColor.COLOR_BLACK)
              .strength(0.4F)
              .sound(SoundType.STONE)
              .noOcclusion());
  public static final GlowingChocolatePumpkinBlock GLOWING_CHOCOLATE_PUMPKIN =
      new GlowingChocolatePumpkinBlock(
          BlockBehaviour.Properties.of()
              .mapColor(MapColor.COLOR_BROWN)
              .strength(0.5F)
              .sound(SoundType.WOOL)
              .lightLevel(state -> 12));
  public static final Block LICORICE_BLOCK =
      new Block(
          BlockBehaviour.Properties.of()
              .mapColor(MapColor.COLOR_BLACK)
              .strength(0.5F)
              .sound(SoundType.HONEY_BLOCK));
  public static final StairBlock LICORICE_STAIRS =
      new LicoriceStairsBlock(
          LICORICE_BLOCK.defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(LICORICE_BLOCK));
  public static final SlabBlock LICORICE_SLAB =
      new SlabBlock(BlockBehaviour.Properties.ofFullCopy(LICORICE_BLOCK));
  public static final FenceBlock LICORICE_FENCE =
      new FenceBlock(BlockBehaviour.Properties.ofFullCopy(LICORICE_BLOCK));
  public static final FenceGateBlock LICORICE_FENCE_GATE =
      new FenceGateBlock(
          WoodType.DARK_OAK, BlockBehaviour.Properties.ofFullCopy(LICORICE_BLOCK));
  public static final SlimeBlock GHOST_MARSHMALLOW_BLOCK =
      new SlimeBlock(
          BlockBehaviour.Properties.ofFullCopy(Blocks.SLIME_BLOCK)
              .mapColor(MapColor.TERRACOTTA_WHITE)
              .sound(SoundType.WOOL)
              .noOcclusion());
  public static final CursedCakeBlock CURSED_CAKE =
      new CursedCakeBlock(
          BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE)
              .mapColor(MapColor.COLOR_PURPLE)
              .lightLevel(state -> 3));
  public static final Block DARK_CHOCOLATE_BRICKS =
      new Block(
          BlockBehaviour.Properties.of()
              .mapColor(MapColor.COLOR_BROWN)
              .strength(0.7F)
              .sound(SoundType.WOOL));
  public static final StairBlock DARK_CHOCOLATE_BRICK_STAIRS =
      new DarkChocolateBrickStairsBlock(
          DARK_CHOCOLATE_BRICKS.defaultBlockState(),
          BlockBehaviour.Properties.ofFullCopy(DARK_CHOCOLATE_BRICKS));
  public static final SlabBlock DARK_CHOCOLATE_BRICK_SLAB =
      new SlabBlock(BlockBehaviour.Properties.ofFullCopy(DARK_CHOCOLATE_BRICKS));
  public static final DoorBlock DARK_CHOCOLATE_DOOR =
      new DarkChocolateDoorBlock(
          BlockSetType.DARK_OAK,
          BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_DOOR)
              .mapColor(MapColor.COLOR_BROWN)
              .sound(SoundType.WOOL));
  public static final TrapDoorBlock DARK_CHOCOLATE_TRAPDOOR =
      new DarkChocolateTrapDoorBlock(
          BlockSetType.DARK_OAK,
          BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_TRAPDOOR)
              .mapColor(MapColor.COLOR_BROWN)
              .sound(SoundType.WOOL));
  public static final FenceBlock DARK_CHOCOLATE_FENCE =
      new FenceBlock(
          BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_FENCE)
              .mapColor(MapColor.COLOR_BROWN)
              .sound(SoundType.WOOL));
  public static final FenceGateBlock DARK_CHOCOLATE_FENCE_GATE =
      new FenceGateBlock(
          WoodType.DARK_OAK,
          BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_FENCE_GATE)
              .mapColor(MapColor.COLOR_BROWN));
  public static final StainedGlassBlock SUGAR_GLASS =
      new StainedGlassBlock(
          DyeColor.ORANGE, BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_STAINED_GLASS));
  public static final StainedGlassPaneBlock SUGAR_GLASS_PANE =
      new StainedGlassPaneBlock(
          DyeColor.ORANGE,
          BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_STAINED_GLASS_PANE));
  public static final StainedGlassBlock CANDY_CORN_GLASS =
      new StainedGlassBlock(
          DyeColor.ORANGE, BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_STAINED_GLASS));
  public static final StainedGlassPaneBlock CANDY_CORN_GLASS_PANE =
      new StainedGlassPaneBlock(
          DyeColor.ORANGE,
          BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_STAINED_GLASS_PANE));
  public static final StainedGlassBlock HAUNTED_SUGAR_GLASS =
      new StainedGlassBlock(
          DyeColor.PURPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_STAINED_GLASS));
  public static final StainedGlassPaneBlock HAUNTED_SUGAR_GLASS_PANE =
      new StainedGlassPaneBlock(
          DyeColor.PURPLE,
          BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_STAINED_GLASS_PANE));
  public static final StainedGlassBlock CHOCOLATE_SPIDERWEB_GLASS =
      new StainedGlassBlock(
          DyeColor.BROWN, BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_STAINED_GLASS));
  public static final StainedGlassPaneBlock CHOCOLATE_SPIDERWEB_GLASS_PANE =
      new StainedGlassPaneBlock(
          DyeColor.BROWN,
          BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_STAINED_GLASS_PANE));
  public static final BlackCatStatueBlock BLACK_CAT_STATUE =
      new BlackCatStatueBlock(
          BlockBehaviour.Properties.of()
              .mapColor(MapColor.COLOR_BLACK)
              .strength(0.8F)
              .sound(SoundType.WOOL)
              .noOcclusion());
  public static final HalloweenStatueBlock GRAVESTONE_STATUE = createStoneStatue();
  public static final HalloweenStatueBlock GOLEM_STATUE = createStoneStatue();
  public static final HalloweenStatueBlock VAMPIRE_STATUE = createStoneStatue();
  public static final HalloweenStatueBlock WEREWOLF_STATUE = createStoneStatue();

  private static HalloweenStatueBlock createStoneStatue() {
    return new HalloweenStatueBlock(
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_GRAY)
            .strength(1.5F)
            .sound(SoundType.STONE)
            .noOcclusion());
  }

  private ModBlocks() {}
}
