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

import de.markusbordihn.cookiescandyandcakes.Constants;
import de.markusbordihn.cookiescandyandcakes.registry.ModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

public class FabricModBlocks {

  public static final Block PUMPKIN_HEAD_COOKIE_JAR =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, PumpkinHeadCookieJarBlock.ID),
          ModBlocks.PUMPKIN_HEAD_COOKIE_JAR);

  public static final Block SHULKER_BOX_COOKIE_JAR =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, ShulkerBoxCookieJarBlock.ID),
          ModBlocks.SHULKER_BOX_COOKIE_JAR);

  public static final Block SKELETON_HEAD_COOKIE_JAR =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, SkeletonHeadCookieJarBlock.ID),
          ModBlocks.SKELETON_HEAD_COOKIE_JAR);

  public static final Block TNT_COOKIE_JAR =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, TntCookieJarBlock.ID),
          ModBlocks.TNT_COOKIE_JAR);

  public static final Block VANILLA_BEAN_CROP =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "vanilla_bean_crop"),
          ModBlocks.VANILLA_BEAN_CROP);

  public static final Block GINGER_CROP =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "ginger_crop"),
          ModBlocks.GINGER_CROP);

  public static final Block GINGERBREAD_BLOCK =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "gingerbread_block"),
          ModBlocks.GINGERBREAD_BLOCK);

  public static final Block GINGERBREAD_STAIRS =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "gingerbread_stairs"),
          ModBlocks.GINGERBREAD_STAIRS);

  public static final Block GINGERBREAD_SLAB =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "gingerbread_slab"),
          ModBlocks.GINGERBREAD_SLAB);

  public static final Block GINGERBREAD_DOOR =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "gingerbread_door"),
          ModBlocks.GINGERBREAD_DOOR);

  public static final Block GINGERBREAD_TRAPDOOR =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "gingerbread_trapdoor"),
          ModBlocks.GINGERBREAD_TRAPDOOR);

  public static final Block GINGERBREAD_FENCE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "gingerbread_fence"),
          ModBlocks.GINGERBREAD_FENCE);

  public static final Block GINGERBREAD_FENCE_GATE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "gingerbread_fence_gate"),
          ModBlocks.GINGERBREAD_FENCE_GATE);

  public static final Block FROSTED_GINGERBREAD_BLOCK =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "frosted_gingerbread_block"),
          ModBlocks.FROSTED_GINGERBREAD_BLOCK);

  public static final Block FROSTED_GINGERBREAD_STAIRS =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "frosted_gingerbread_stairs"),
          ModBlocks.FROSTED_GINGERBREAD_STAIRS);

  public static final Block FROSTED_GINGERBREAD_SLAB =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "frosted_gingerbread_slab"),
          ModBlocks.FROSTED_GINGERBREAD_SLAB);

  public static final Block CHOCOLATE_DRIP_GINGERBREAD_BLOCK =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(
              Constants.MOD_ID, "chocolate_drip_gingerbread_block"),
          ModBlocks.CHOCOLATE_DRIP_GINGERBREAD_BLOCK);

  public static final Block CHOCOLATE_DRIP_GINGERBREAD_STAIRS =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(
              Constants.MOD_ID, "chocolate_drip_gingerbread_stairs"),
          ModBlocks.CHOCOLATE_DRIP_GINGERBREAD_STAIRS);

  public static final Block CHOCOLATE_DRIP_GINGERBREAD_SLAB =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(
              Constants.MOD_ID, "chocolate_drip_gingerbread_slab"),
          ModBlocks.CHOCOLATE_DRIP_GINGERBREAD_SLAB);

  public static final Block CANDY_CORN_BLOCK =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "candy_corn_block"),
          ModBlocks.CANDY_CORN_BLOCK);

  public static final Block HALLOWEEN_CANDY_BOWL =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, HalloweenCandyBowlBlock.ID),
          ModBlocks.HALLOWEEN_CANDY_BOWL);

  public static final Block GLOWING_CHOCOLATE_PUMPKIN =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, GlowingChocolatePumpkinBlock.ID),
          ModBlocks.GLOWING_CHOCOLATE_PUMPKIN);

  public static final Block LICORICE_BLOCK =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "licorice_block"),
          ModBlocks.LICORICE_BLOCK);

  public static final Block LICORICE_STAIRS =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "licorice_stairs"),
          ModBlocks.LICORICE_STAIRS);

  public static final Block LICORICE_SLAB =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "licorice_slab"),
          ModBlocks.LICORICE_SLAB);

  public static final Block LICORICE_FENCE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "licorice_fence"),
          ModBlocks.LICORICE_FENCE);

  public static final Block LICORICE_FENCE_GATE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "licorice_fence_gate"),
          ModBlocks.LICORICE_FENCE_GATE);

  public static final Block GHOST_MARSHMALLOW_BLOCK =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "ghost_marshmallow_block"),
          ModBlocks.GHOST_MARSHMALLOW_BLOCK);

  public static final Block CURSED_CAKE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, CursedCakeBlock.ID),
          ModBlocks.CURSED_CAKE);

  public static final Block DARK_CHOCOLATE_BRICKS =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "dark_chocolate_bricks"),
          ModBlocks.DARK_CHOCOLATE_BRICKS);

  public static final Block DARK_CHOCOLATE_BRICK_STAIRS =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "dark_chocolate_brick_stairs"),
          ModBlocks.DARK_CHOCOLATE_BRICK_STAIRS);

  public static final Block DARK_CHOCOLATE_BRICK_SLAB =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "dark_chocolate_brick_slab"),
          ModBlocks.DARK_CHOCOLATE_BRICK_SLAB);

  public static final Block DARK_CHOCOLATE_DOOR =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "dark_chocolate_door"),
          ModBlocks.DARK_CHOCOLATE_DOOR);

  public static final Block DARK_CHOCOLATE_TRAPDOOR =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "dark_chocolate_trapdoor"),
          ModBlocks.DARK_CHOCOLATE_TRAPDOOR);

  public static final Block DARK_CHOCOLATE_FENCE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "dark_chocolate_fence"),
          ModBlocks.DARK_CHOCOLATE_FENCE);

  public static final Block DARK_CHOCOLATE_FENCE_GATE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "dark_chocolate_fence_gate"),
          ModBlocks.DARK_CHOCOLATE_FENCE_GATE);

  public static final Block SUGAR_GLASS =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "sugar_glass"),
          ModBlocks.SUGAR_GLASS);

  public static final Block SUGAR_GLASS_PANE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "sugar_glass_pane"),
          ModBlocks.SUGAR_GLASS_PANE);

  public static final Block CANDY_CORN_GLASS =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "candy_corn_glass"),
          ModBlocks.CANDY_CORN_GLASS);

  public static final Block CANDY_CORN_GLASS_PANE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "candy_corn_glass_pane"),
          ModBlocks.CANDY_CORN_GLASS_PANE);

  public static final Block HAUNTED_SUGAR_GLASS =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "haunted_sugar_glass"),
          ModBlocks.HAUNTED_SUGAR_GLASS);

  public static final Block HAUNTED_SUGAR_GLASS_PANE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "haunted_sugar_glass_pane"),
          ModBlocks.HAUNTED_SUGAR_GLASS_PANE);

  public static final Block CHOCOLATE_SPIDERWEB_GLASS =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "chocolate_spiderweb_glass"),
          ModBlocks.CHOCOLATE_SPIDERWEB_GLASS);

  public static final Block CHOCOLATE_SPIDERWEB_GLASS_PANE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(
              Constants.MOD_ID, "chocolate_spiderweb_glass_pane"),
          ModBlocks.CHOCOLATE_SPIDERWEB_GLASS_PANE);

  public static final Block BLACK_CAT_STATUE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, BlackCatStatueBlock.ID),
          ModBlocks.BLACK_CAT_STATUE);

  public static final Block GRAVESTONE_STATUE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, HalloweenStatueBlock.GRAVESTONE_ID),
          ModBlocks.GRAVESTONE_STATUE);

  public static final Block GOLEM_STATUE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, HalloweenStatueBlock.GOLEM_ID),
          ModBlocks.GOLEM_STATUE);

  public static final Block VAMPIRE_STATUE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, HalloweenStatueBlock.VAMPIRE_ID),
          ModBlocks.VAMPIRE_STATUE);

  public static final Block WEREWOLF_STATUE =
      Registry.register(
          BuiltInRegistries.BLOCK,
          ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, HalloweenStatueBlock.WEREWOLF_ID),
          ModBlocks.WEREWOLF_STATUE);

  private FabricModBlocks() {}

  public static void register() {
    // Blocks are registered in static initialization
  }
}
