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
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ForgeModBlocks {

  public static final DeferredRegister<Block> BLOCKS =
      DeferredRegister.create(ForgeRegistries.BLOCKS, Constants.MOD_ID);

  public static final RegistryObject<Block> PUMPKIN_HEAD_COOKIE_JAR =
      BLOCKS.register(PumpkinHeadCookieJarBlock.ID, () -> ModBlocks.PUMPKIN_HEAD_COOKIE_JAR);

  public static final RegistryObject<Block> SHULKER_BOX_COOKIE_JAR =
      BLOCKS.register(ShulkerBoxCookieJarBlock.ID, () -> ModBlocks.SHULKER_BOX_COOKIE_JAR);

  public static final RegistryObject<Block> SKELETON_HEAD_COOKIE_JAR =
      BLOCKS.register(SkeletonHeadCookieJarBlock.ID, () -> ModBlocks.SKELETON_HEAD_COOKIE_JAR);

  public static final RegistryObject<Block> TNT_COOKIE_JAR =
      BLOCKS.register(TntCookieJarBlock.ID, () -> ModBlocks.TNT_COOKIE_JAR);

  public static final RegistryObject<Block> VANILLA_BEAN_CROP =
      BLOCKS.register("vanilla_bean_crop", () -> ModBlocks.VANILLA_BEAN_CROP);

  public static final RegistryObject<Block> GINGER_CROP =
      BLOCKS.register("ginger_crop", () -> ModBlocks.GINGER_CROP);

  public static final RegistryObject<Block> GINGERBREAD_BLOCK =
      BLOCKS.register("gingerbread_block", () -> ModBlocks.GINGERBREAD_BLOCK);

  public static final RegistryObject<Block> GINGERBREAD_STAIRS =
      BLOCKS.register("gingerbread_stairs", () -> ModBlocks.GINGERBREAD_STAIRS);

  public static final RegistryObject<Block> GINGERBREAD_SLAB =
      BLOCKS.register("gingerbread_slab", () -> ModBlocks.GINGERBREAD_SLAB);

  public static final RegistryObject<Block> GINGERBREAD_DOOR =
      BLOCKS.register("gingerbread_door", () -> ModBlocks.GINGERBREAD_DOOR);

  public static final RegistryObject<Block> GINGERBREAD_TRAPDOOR =
      BLOCKS.register("gingerbread_trapdoor", () -> ModBlocks.GINGERBREAD_TRAPDOOR);

  public static final RegistryObject<Block> GINGERBREAD_FENCE =
      BLOCKS.register("gingerbread_fence", () -> ModBlocks.GINGERBREAD_FENCE);

  public static final RegistryObject<Block> GINGERBREAD_FENCE_GATE =
      BLOCKS.register("gingerbread_fence_gate", () -> ModBlocks.GINGERBREAD_FENCE_GATE);

  public static final RegistryObject<Block> FROSTED_GINGERBREAD_BLOCK =
      BLOCKS.register("frosted_gingerbread_block", () -> ModBlocks.FROSTED_GINGERBREAD_BLOCK);

  public static final RegistryObject<Block> FROSTED_GINGERBREAD_STAIRS =
      BLOCKS.register("frosted_gingerbread_stairs", () -> ModBlocks.FROSTED_GINGERBREAD_STAIRS);

  public static final RegistryObject<Block> FROSTED_GINGERBREAD_SLAB =
      BLOCKS.register("frosted_gingerbread_slab", () -> ModBlocks.FROSTED_GINGERBREAD_SLAB);

  public static final RegistryObject<Block> CHOCOLATE_DRIP_GINGERBREAD_BLOCK =
      BLOCKS.register(
          "chocolate_drip_gingerbread_block", () -> ModBlocks.CHOCOLATE_DRIP_GINGERBREAD_BLOCK);

  public static final RegistryObject<Block> CHOCOLATE_DRIP_GINGERBREAD_STAIRS =
      BLOCKS.register(
          "chocolate_drip_gingerbread_stairs", () -> ModBlocks.CHOCOLATE_DRIP_GINGERBREAD_STAIRS);

  public static final RegistryObject<Block> CHOCOLATE_DRIP_GINGERBREAD_SLAB =
      BLOCKS.register(
          "chocolate_drip_gingerbread_slab", () -> ModBlocks.CHOCOLATE_DRIP_GINGERBREAD_SLAB);

  public static final RegistryObject<Block> CANDY_CORN_BLOCK =
      BLOCKS.register("candy_corn_block", () -> ModBlocks.CANDY_CORN_BLOCK);

  public static final RegistryObject<Block> HALLOWEEN_CANDY_BOWL =
      BLOCKS.register(HalloweenCandyBowlBlock.ID, () -> ModBlocks.HALLOWEEN_CANDY_BOWL);

  public static final RegistryObject<Block> GLOWING_CHOCOLATE_PUMPKIN =
      BLOCKS.register(
          GlowingChocolatePumpkinBlock.ID, () -> ModBlocks.GLOWING_CHOCOLATE_PUMPKIN);

  public static final RegistryObject<Block> LICORICE_BLOCK =
      BLOCKS.register("licorice_block", () -> ModBlocks.LICORICE_BLOCK);

  public static final RegistryObject<Block> LICORICE_STAIRS =
      BLOCKS.register("licorice_stairs", () -> ModBlocks.LICORICE_STAIRS);

  public static final RegistryObject<Block> LICORICE_SLAB =
      BLOCKS.register("licorice_slab", () -> ModBlocks.LICORICE_SLAB);

  public static final RegistryObject<Block> LICORICE_FENCE =
      BLOCKS.register("licorice_fence", () -> ModBlocks.LICORICE_FENCE);

  public static final RegistryObject<Block> LICORICE_FENCE_GATE =
      BLOCKS.register("licorice_fence_gate", () -> ModBlocks.LICORICE_FENCE_GATE);

  public static final RegistryObject<Block> GHOST_MARSHMALLOW_BLOCK =
      BLOCKS.register("ghost_marshmallow_block", () -> ModBlocks.GHOST_MARSHMALLOW_BLOCK);

  public static final RegistryObject<Block> CURSED_CAKE =
      BLOCKS.register(CursedCakeBlock.ID, () -> ModBlocks.CURSED_CAKE);

  public static final RegistryObject<Block> DARK_CHOCOLATE_BRICKS =
      BLOCKS.register("dark_chocolate_bricks", () -> ModBlocks.DARK_CHOCOLATE_BRICKS);

  public static final RegistryObject<Block> DARK_CHOCOLATE_BRICK_STAIRS =
      BLOCKS.register(
          "dark_chocolate_brick_stairs", () -> ModBlocks.DARK_CHOCOLATE_BRICK_STAIRS);

  public static final RegistryObject<Block> DARK_CHOCOLATE_BRICK_SLAB =
      BLOCKS.register("dark_chocolate_brick_slab", () -> ModBlocks.DARK_CHOCOLATE_BRICK_SLAB);

  public static final RegistryObject<Block> DARK_CHOCOLATE_DOOR =
      BLOCKS.register("dark_chocolate_door", () -> ModBlocks.DARK_CHOCOLATE_DOOR);

  public static final RegistryObject<Block> DARK_CHOCOLATE_TRAPDOOR =
      BLOCKS.register("dark_chocolate_trapdoor", () -> ModBlocks.DARK_CHOCOLATE_TRAPDOOR);

  public static final RegistryObject<Block> DARK_CHOCOLATE_FENCE =
      BLOCKS.register("dark_chocolate_fence", () -> ModBlocks.DARK_CHOCOLATE_FENCE);

  public static final RegistryObject<Block> DARK_CHOCOLATE_FENCE_GATE =
      BLOCKS.register("dark_chocolate_fence_gate", () -> ModBlocks.DARK_CHOCOLATE_FENCE_GATE);

  public static final RegistryObject<Block> SUGAR_GLASS =
      BLOCKS.register("sugar_glass", () -> ModBlocks.SUGAR_GLASS);

  public static final RegistryObject<Block> SUGAR_GLASS_PANE =
      BLOCKS.register("sugar_glass_pane", () -> ModBlocks.SUGAR_GLASS_PANE);

  public static final RegistryObject<Block> CANDY_CORN_GLASS =
      BLOCKS.register("candy_corn_glass", () -> ModBlocks.CANDY_CORN_GLASS);

  public static final RegistryObject<Block> CANDY_CORN_GLASS_PANE =
      BLOCKS.register("candy_corn_glass_pane", () -> ModBlocks.CANDY_CORN_GLASS_PANE);

  public static final RegistryObject<Block> HAUNTED_SUGAR_GLASS =
      BLOCKS.register("haunted_sugar_glass", () -> ModBlocks.HAUNTED_SUGAR_GLASS);

  public static final RegistryObject<Block> HAUNTED_SUGAR_GLASS_PANE =
      BLOCKS.register("haunted_sugar_glass_pane", () -> ModBlocks.HAUNTED_SUGAR_GLASS_PANE);

  public static final RegistryObject<Block> CHOCOLATE_SPIDERWEB_GLASS =
      BLOCKS.register("chocolate_spiderweb_glass", () -> ModBlocks.CHOCOLATE_SPIDERWEB_GLASS);

  public static final RegistryObject<Block> CHOCOLATE_SPIDERWEB_GLASS_PANE =
      BLOCKS.register(
          "chocolate_spiderweb_glass_pane", () -> ModBlocks.CHOCOLATE_SPIDERWEB_GLASS_PANE);

  public static final RegistryObject<Block> BLACK_CAT_STATUE =
      BLOCKS.register(BlackCatStatueBlock.ID, () -> ModBlocks.BLACK_CAT_STATUE);

  public static final RegistryObject<Block> GRAVESTONE_STATUE =
      BLOCKS.register(HalloweenStatueBlock.GRAVESTONE_ID, () -> ModBlocks.GRAVESTONE_STATUE);

  public static final RegistryObject<Block> GOLEM_STATUE =
      BLOCKS.register(HalloweenStatueBlock.GOLEM_ID, () -> ModBlocks.GOLEM_STATUE);

  public static final RegistryObject<Block> VAMPIRE_STATUE =
      BLOCKS.register(HalloweenStatueBlock.VAMPIRE_ID, () -> ModBlocks.VAMPIRE_STATUE);

  public static final RegistryObject<Block> WEREWOLF_STATUE =
      BLOCKS.register(HalloweenStatueBlock.WEREWOLF_ID, () -> ModBlocks.WEREWOLF_STATUE);

  private ForgeModBlocks() {}

  public static void register(final IEventBus eventBus) {
    BLOCKS.register(eventBus);
  }
}
