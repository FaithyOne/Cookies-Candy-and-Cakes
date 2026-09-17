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

package de.markusbordihn.cookiescandyandcakes.item;

import de.markusbordihn.cookiescandyandcakes.block.BlackCatStatueBlock;
import de.markusbordihn.cookiescandyandcakes.block.CursedCakeBlock;
import de.markusbordihn.cookiescandyandcakes.block.FabricModBlocks;
import de.markusbordihn.cookiescandyandcakes.block.GlowingChocolatePumpkinBlock;
import de.markusbordihn.cookiescandyandcakes.block.HalloweenCandyBowlBlock;
import de.markusbordihn.cookiescandyandcakes.block.HalloweenStatueBlock;
import de.markusbordihn.cookiescandyandcakes.block.PumpkinHeadCookieJarBlock;
import de.markusbordihn.cookiescandyandcakes.block.ShulkerBoxCookieJarBlock;
import de.markusbordihn.cookiescandyandcakes.block.SkeletonHeadCookieJarBlock;
import de.markusbordihn.cookiescandyandcakes.block.TntCookieJarBlock;
import de.markusbordihn.cookiescandyandcakes.registry.ModBlockItems;
import java.util.function.Supplier;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;

public class FabricModBlockItems {

  private FabricModBlockItems() {}

  public static void register() {
    ModBlockItems.PUMPKIN_HEAD_COOKIE_JAR =
        registerBlockItem(
            PumpkinHeadCookieJarBlock.ID,
            () ->
                new CookieJarItem(FabricModBlocks.PUMPKIN_HEAD_COOKIE_JAR, new Item.Properties()));
    ModBlockItems.SHULKER_BOX_COOKIE_JAR =
        registerBlockItem(
            ShulkerBoxCookieJarBlock.ID,
            () -> new CookieJarItem(FabricModBlocks.SHULKER_BOX_COOKIE_JAR, new Item.Properties()));
    ModBlockItems.SKELETON_HEAD_COOKIE_JAR =
        registerBlockItem(
            SkeletonHeadCookieJarBlock.ID,
            () ->
                new CookieJarItem(FabricModBlocks.SKELETON_HEAD_COOKIE_JAR, new Item.Properties()));
    ModBlockItems.TNT_COOKIE_JAR =
        registerBlockItem(
            TntCookieJarBlock.ID,
            () -> new CookieJarItem(FabricModBlocks.TNT_COOKIE_JAR, new Item.Properties()));
    ModBlockItems.GINGERBREAD_BLOCK =
        registerBlockItem(
            "gingerbread_block",
            () -> new BlockItem(FabricModBlocks.GINGERBREAD_BLOCK, new Item.Properties()));
    ModBlockItems.GINGERBREAD_STAIRS =
        registerBlockItem(
            "gingerbread_stairs",
            () -> new BlockItem(FabricModBlocks.GINGERBREAD_STAIRS, new Item.Properties()));
    ModBlockItems.GINGERBREAD_SLAB =
        registerBlockItem(
            "gingerbread_slab",
            () -> new BlockItem(FabricModBlocks.GINGERBREAD_SLAB, new Item.Properties()));
    ModBlockItems.GINGERBREAD_DOOR =
        registerBlockItem(
            "gingerbread_door",
            () -> new DoubleHighBlockItem(FabricModBlocks.GINGERBREAD_DOOR, new Item.Properties()));
    ModBlockItems.GINGERBREAD_TRAPDOOR =
        registerBlockItem(
            "gingerbread_trapdoor",
            () -> new BlockItem(FabricModBlocks.GINGERBREAD_TRAPDOOR, new Item.Properties()));
    ModBlockItems.GINGERBREAD_FENCE =
        registerBlockItem(
            "gingerbread_fence",
            () -> new BlockItem(FabricModBlocks.GINGERBREAD_FENCE, new Item.Properties()));
    ModBlockItems.GINGERBREAD_FENCE_GATE =
        registerBlockItem(
            "gingerbread_fence_gate",
            () -> new BlockItem(FabricModBlocks.GINGERBREAD_FENCE_GATE, new Item.Properties()));
    ModBlockItems.FROSTED_GINGERBREAD_BLOCK =
        registerBlockItem(
            "frosted_gingerbread_block",
            () -> new BlockItem(FabricModBlocks.FROSTED_GINGERBREAD_BLOCK, new Item.Properties()));
    ModBlockItems.FROSTED_GINGERBREAD_STAIRS =
        registerBlockItem(
            "frosted_gingerbread_stairs",
            () -> new BlockItem(FabricModBlocks.FROSTED_GINGERBREAD_STAIRS, new Item.Properties()));
    ModBlockItems.FROSTED_GINGERBREAD_SLAB =
        registerBlockItem(
            "frosted_gingerbread_slab",
            () -> new BlockItem(FabricModBlocks.FROSTED_GINGERBREAD_SLAB, new Item.Properties()));
    ModBlockItems.CHOCOLATE_DRIP_GINGERBREAD_BLOCK =
        registerBlockItem(
            "chocolate_drip_gingerbread_block",
            () ->
                new BlockItem(
                    FabricModBlocks.CHOCOLATE_DRIP_GINGERBREAD_BLOCK, new Item.Properties()));
    ModBlockItems.CHOCOLATE_DRIP_GINGERBREAD_STAIRS =
        registerBlockItem(
            "chocolate_drip_gingerbread_stairs",
            () ->
                new BlockItem(
                    FabricModBlocks.CHOCOLATE_DRIP_GINGERBREAD_STAIRS, new Item.Properties()));
    ModBlockItems.CHOCOLATE_DRIP_GINGERBREAD_SLAB =
        registerBlockItem(
            "chocolate_drip_gingerbread_slab",
            () ->
                new BlockItem(
                    FabricModBlocks.CHOCOLATE_DRIP_GINGERBREAD_SLAB, new Item.Properties()));
    ModBlockItems.CANDY_CORN_BLOCK =
        registerBlockItem(
            "candy_corn_block",
            () -> new BlockItem(FabricModBlocks.CANDY_CORN_BLOCK, new Item.Properties()));
    ModBlockItems.HALLOWEEN_CANDY_BOWL =
        registerBlockItem(
            HalloweenCandyBowlBlock.ID,
            () -> new BlockItem(FabricModBlocks.HALLOWEEN_CANDY_BOWL, new Item.Properties()));
    ModBlockItems.GLOWING_CHOCOLATE_PUMPKIN =
        registerBlockItem(
            GlowingChocolatePumpkinBlock.ID,
            () ->
                new BlockItem(
                    FabricModBlocks.GLOWING_CHOCOLATE_PUMPKIN, new Item.Properties()));
    ModBlockItems.LICORICE_BLOCK =
        registerBlockItem(
            "licorice_block",
            () -> new BlockItem(FabricModBlocks.LICORICE_BLOCK, new Item.Properties()));
    ModBlockItems.LICORICE_STAIRS =
        registerBlockItem(
            "licorice_stairs",
            () -> new BlockItem(FabricModBlocks.LICORICE_STAIRS, new Item.Properties()));
    ModBlockItems.LICORICE_SLAB =
        registerBlockItem(
            "licorice_slab",
            () -> new BlockItem(FabricModBlocks.LICORICE_SLAB, new Item.Properties()));
    ModBlockItems.LICORICE_FENCE =
        registerBlockItem(
            "licorice_fence",
            () -> new BlockItem(FabricModBlocks.LICORICE_FENCE, new Item.Properties()));
    ModBlockItems.LICORICE_FENCE_GATE =
        registerBlockItem(
            "licorice_fence_gate",
            () -> new BlockItem(FabricModBlocks.LICORICE_FENCE_GATE, new Item.Properties()));
    ModBlockItems.GHOST_MARSHMALLOW_BLOCK =
        registerBlockItem(
            "ghost_marshmallow_block",
            () ->
                new BlockItem(FabricModBlocks.GHOST_MARSHMALLOW_BLOCK, new Item.Properties()));
    ModBlockItems.CURSED_CAKE =
        registerBlockItem(
            CursedCakeBlock.ID,
            () -> new BlockItem(FabricModBlocks.CURSED_CAKE, new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_BRICKS =
        registerBlockItem(
            "dark_chocolate_bricks",
            () -> new BlockItem(FabricModBlocks.DARK_CHOCOLATE_BRICKS, new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_BRICK_STAIRS =
        registerBlockItem(
            "dark_chocolate_brick_stairs",
            () ->
                new BlockItem(
                    FabricModBlocks.DARK_CHOCOLATE_BRICK_STAIRS, new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_BRICK_SLAB =
        registerBlockItem(
            "dark_chocolate_brick_slab",
            () ->
                new BlockItem(FabricModBlocks.DARK_CHOCOLATE_BRICK_SLAB, new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_DOOR =
        registerBlockItem(
            "dark_chocolate_door",
            () ->
                new DoubleHighBlockItem(
                    FabricModBlocks.DARK_CHOCOLATE_DOOR, new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_TRAPDOOR =
        registerBlockItem(
            "dark_chocolate_trapdoor",
            () -> new BlockItem(FabricModBlocks.DARK_CHOCOLATE_TRAPDOOR, new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_FENCE =
        registerBlockItem(
            "dark_chocolate_fence",
            () -> new BlockItem(FabricModBlocks.DARK_CHOCOLATE_FENCE, new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_FENCE_GATE =
        registerBlockItem(
            "dark_chocolate_fence_gate",
            () -> new BlockItem(FabricModBlocks.DARK_CHOCOLATE_FENCE_GATE, new Item.Properties()));
    ModBlockItems.SUGAR_GLASS =
        registerBlockItem(
            "sugar_glass",
            () -> new BlockItem(FabricModBlocks.SUGAR_GLASS, new Item.Properties()));
    ModBlockItems.SUGAR_GLASS_PANE =
        registerBlockItem(
            "sugar_glass_pane",
            () -> new BlockItem(FabricModBlocks.SUGAR_GLASS_PANE, new Item.Properties()));
    ModBlockItems.CANDY_CORN_GLASS =
        registerBlockItem(
            "candy_corn_glass",
            () -> new BlockItem(FabricModBlocks.CANDY_CORN_GLASS, new Item.Properties()));
    ModBlockItems.CANDY_CORN_GLASS_PANE =
        registerBlockItem(
            "candy_corn_glass_pane",
            () -> new BlockItem(FabricModBlocks.CANDY_CORN_GLASS_PANE, new Item.Properties()));
    ModBlockItems.HAUNTED_SUGAR_GLASS =
        registerBlockItem(
            "haunted_sugar_glass",
            () -> new BlockItem(FabricModBlocks.HAUNTED_SUGAR_GLASS, new Item.Properties()));
    ModBlockItems.HAUNTED_SUGAR_GLASS_PANE =
        registerBlockItem(
            "haunted_sugar_glass_pane",
            () -> new BlockItem(FabricModBlocks.HAUNTED_SUGAR_GLASS_PANE, new Item.Properties()));
    ModBlockItems.CHOCOLATE_SPIDERWEB_GLASS =
        registerBlockItem(
            "chocolate_spiderweb_glass",
            () -> new BlockItem(FabricModBlocks.CHOCOLATE_SPIDERWEB_GLASS, new Item.Properties()));
    ModBlockItems.CHOCOLATE_SPIDERWEB_GLASS_PANE =
        registerBlockItem(
            "chocolate_spiderweb_glass_pane",
            () ->
                new BlockItem(
                    FabricModBlocks.CHOCOLATE_SPIDERWEB_GLASS_PANE, new Item.Properties()));
    ModBlockItems.BLACK_CAT_STATUE =
        registerBlockItem(
            BlackCatStatueBlock.ID,
            () -> new BlockItem(FabricModBlocks.BLACK_CAT_STATUE, new Item.Properties()));
    ModBlockItems.GRAVESTONE_STATUE =
        registerBlockItem(
            HalloweenStatueBlock.GRAVESTONE_ID,
            () -> new BlockItem(FabricModBlocks.GRAVESTONE_STATUE, new Item.Properties()));
    ModBlockItems.GOLEM_STATUE =
        registerBlockItem(
            HalloweenStatueBlock.GOLEM_ID,
            () -> new BlockItem(FabricModBlocks.GOLEM_STATUE, new Item.Properties()));
    ModBlockItems.VAMPIRE_STATUE =
        registerBlockItem(
            HalloweenStatueBlock.VAMPIRE_ID,
            () -> new BlockItem(FabricModBlocks.VAMPIRE_STATUE, new Item.Properties()));
    ModBlockItems.WEREWOLF_STATUE =
        registerBlockItem(
            HalloweenStatueBlock.WEREWOLF_ID,
            () -> new BlockItem(FabricModBlocks.WEREWOLF_STATUE, new Item.Properties()));
  }

  private static Supplier<BlockItem> registerBlockItem(
      final String name, final Supplier<BlockItem> blockItemSupplier) {
    BlockItem blockItem = blockItemSupplier.get();
    Registry.register(BuiltInRegistries.ITEM, ModBlockItems.getBlockItemId(name), blockItem);
    return () -> blockItem;
  }
}
