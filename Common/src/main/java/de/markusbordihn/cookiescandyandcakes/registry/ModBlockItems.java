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

import de.markusbordihn.cookiescandyandcakes.Constants;
import java.util.function.Supplier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;

public class ModBlockItems {

  // Cookie Jar Block Items
  public static Supplier<BlockItem> PUMPKIN_HEAD_COOKIE_JAR;
  public static Supplier<BlockItem> SHULKER_BOX_COOKIE_JAR;
  public static Supplier<BlockItem> SKELETON_HEAD_COOKIE_JAR;
  public static Supplier<BlockItem> TNT_COOKIE_JAR;

  // Food Block Items
  public static Supplier<BlockItem> GINGERBREAD_BLOCK;
  public static Supplier<BlockItem> GINGERBREAD_STAIRS;
  public static Supplier<BlockItem> GINGERBREAD_SLAB;
  public static Supplier<BlockItem> GINGERBREAD_DOOR;
  public static Supplier<BlockItem> GINGERBREAD_TRAPDOOR;
  public static Supplier<BlockItem> GINGERBREAD_FENCE;
  public static Supplier<BlockItem> GINGERBREAD_FENCE_GATE;
  public static Supplier<BlockItem> FROSTED_GINGERBREAD_BLOCK;
  public static Supplier<BlockItem> FROSTED_GINGERBREAD_STAIRS;
  public static Supplier<BlockItem> FROSTED_GINGERBREAD_SLAB;
  public static Supplier<BlockItem> CHOCOLATE_DRIP_GINGERBREAD_BLOCK;
  public static Supplier<BlockItem> CHOCOLATE_DRIP_GINGERBREAD_STAIRS;
  public static Supplier<BlockItem> CHOCOLATE_DRIP_GINGERBREAD_SLAB;
  public static Supplier<BlockItem> CANDY_CORN_BLOCK;
  public static Supplier<BlockItem> HALLOWEEN_CANDY_BOWL;
  public static Supplier<BlockItem> GLOWING_CHOCOLATE_PUMPKIN;
  public static Supplier<BlockItem> LICORICE_BLOCK;
  public static Supplier<BlockItem> LICORICE_STAIRS;
  public static Supplier<BlockItem> LICORICE_SLAB;
  public static Supplier<BlockItem> LICORICE_FENCE;
  public static Supplier<BlockItem> LICORICE_FENCE_GATE;
  public static Supplier<BlockItem> GHOST_MARSHMALLOW_BLOCK;
  public static Supplier<BlockItem> CURSED_CAKE;
  public static Supplier<BlockItem> DARK_CHOCOLATE_BRICKS;
  public static Supplier<BlockItem> DARK_CHOCOLATE_BRICK_STAIRS;
  public static Supplier<BlockItem> DARK_CHOCOLATE_BRICK_SLAB;
  public static Supplier<BlockItem> DARK_CHOCOLATE_DOOR;
  public static Supplier<BlockItem> DARK_CHOCOLATE_TRAPDOOR;
  public static Supplier<BlockItem> DARK_CHOCOLATE_FENCE;
  public static Supplier<BlockItem> DARK_CHOCOLATE_FENCE_GATE;
  public static Supplier<BlockItem> SUGAR_GLASS;
  public static Supplier<BlockItem> SUGAR_GLASS_PANE;
  public static Supplier<BlockItem> CANDY_CORN_GLASS;
  public static Supplier<BlockItem> CANDY_CORN_GLASS_PANE;
  public static Supplier<BlockItem> HAUNTED_SUGAR_GLASS;
  public static Supplier<BlockItem> HAUNTED_SUGAR_GLASS_PANE;
  public static Supplier<BlockItem> CHOCOLATE_SPIDERWEB_GLASS;
  public static Supplier<BlockItem> CHOCOLATE_SPIDERWEB_GLASS_PANE;
  public static Supplier<BlockItem> BLACK_CAT_STATUE;
  public static Supplier<BlockItem> GRAVESTONE_STATUE;
  public static Supplier<BlockItem> GOLEM_STATUE;
  public static Supplier<BlockItem> VAMPIRE_STATUE;
  public static Supplier<BlockItem> WEREWOLF_STATUE;

  private ModBlockItems() {}

  public static ResourceLocation getBlockItemId(final String name) {
    return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, name);
  }
}
