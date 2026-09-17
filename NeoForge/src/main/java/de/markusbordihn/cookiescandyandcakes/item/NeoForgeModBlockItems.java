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

import de.markusbordihn.cookiescandyandcakes.Constants;
import de.markusbordihn.cookiescandyandcakes.block.BlackCatStatueBlock;
import de.markusbordihn.cookiescandyandcakes.block.CursedCakeBlock;
import de.markusbordihn.cookiescandyandcakes.block.GlowingChocolatePumpkinBlock;
import de.markusbordihn.cookiescandyandcakes.block.HalloweenCandyBowlBlock;
import de.markusbordihn.cookiescandyandcakes.block.HalloweenStatueBlock;
import de.markusbordihn.cookiescandyandcakes.block.NeoForgeModBlocks;
import de.markusbordihn.cookiescandyandcakes.block.PumpkinHeadCookieJarBlock;
import de.markusbordihn.cookiescandyandcakes.block.ShulkerBoxCookieJarBlock;
import de.markusbordihn.cookiescandyandcakes.block.SkeletonHeadCookieJarBlock;
import de.markusbordihn.cookiescandyandcakes.block.TntCookieJarBlock;
import de.markusbordihn.cookiescandyandcakes.registry.ModBlockItems;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class NeoForgeModBlockItems {

  public static final DeferredRegister<Item> BLOCK_ITEMS =
      DeferredRegister.create(Registries.ITEM, Constants.MOD_ID);

  private NeoForgeModBlockItems() {}

  public static void register(final IEventBus eventBus) {
    BLOCK_ITEMS.register(eventBus);
    ModBlockItems.PUMPKIN_HEAD_COOKIE_JAR =
        registerBlockItem(
            PumpkinHeadCookieJarBlock.ID,
            () ->
                new CookieJarItem(
                    NeoForgeModBlocks.PUMPKIN_HEAD_COOKIE_JAR.get(), new Item.Properties()));
    ModBlockItems.SHULKER_BOX_COOKIE_JAR =
        registerBlockItem(
            ShulkerBoxCookieJarBlock.ID,
            () ->
                new CookieJarItem(
                    NeoForgeModBlocks.SHULKER_BOX_COOKIE_JAR.get(), new Item.Properties()));
    ModBlockItems.TNT_COOKIE_JAR =
        registerBlockItem(
            TntCookieJarBlock.ID,
            () -> new CookieJarItem(NeoForgeModBlocks.TNT_COOKIE_JAR.get(), new Item.Properties()));
    ModBlockItems.GINGERBREAD_BLOCK =
        registerBlockItem(
            "gingerbread_block",
            () -> new BlockItem(NeoForgeModBlocks.GINGERBREAD_BLOCK.get(), new Item.Properties()));
    ModBlockItems.GINGERBREAD_STAIRS =
        registerBlockItem(
            "gingerbread_stairs",
            () ->
                new BlockItem(NeoForgeModBlocks.GINGERBREAD_STAIRS.get(), new Item.Properties()));
    ModBlockItems.GINGERBREAD_SLAB =
        registerBlockItem(
            "gingerbread_slab",
            () -> new BlockItem(NeoForgeModBlocks.GINGERBREAD_SLAB.get(), new Item.Properties()));
    ModBlockItems.GINGERBREAD_DOOR =
        registerBlockItem(
            "gingerbread_door",
            () ->
                new DoubleHighBlockItem(
                    NeoForgeModBlocks.GINGERBREAD_DOOR.get(), new Item.Properties()));
    ModBlockItems.GINGERBREAD_TRAPDOOR =
        registerBlockItem(
            "gingerbread_trapdoor",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.GINGERBREAD_TRAPDOOR.get(), new Item.Properties()));
    ModBlockItems.GINGERBREAD_FENCE =
        registerBlockItem(
            "gingerbread_fence",
            () ->
                new BlockItem(NeoForgeModBlocks.GINGERBREAD_FENCE.get(), new Item.Properties()));
    ModBlockItems.GINGERBREAD_FENCE_GATE =
        registerBlockItem(
            "gingerbread_fence_gate",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.GINGERBREAD_FENCE_GATE.get(), new Item.Properties()));
    ModBlockItems.FROSTED_GINGERBREAD_BLOCK =
        registerBlockItem(
            "frosted_gingerbread_block",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.FROSTED_GINGERBREAD_BLOCK.get(), new Item.Properties()));
    ModBlockItems.FROSTED_GINGERBREAD_STAIRS =
        registerBlockItem(
            "frosted_gingerbread_stairs",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.FROSTED_GINGERBREAD_STAIRS.get(), new Item.Properties()));
    ModBlockItems.FROSTED_GINGERBREAD_SLAB =
        registerBlockItem(
            "frosted_gingerbread_slab",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.FROSTED_GINGERBREAD_SLAB.get(), new Item.Properties()));
    ModBlockItems.CHOCOLATE_DRIP_GINGERBREAD_BLOCK =
        registerBlockItem(
            "chocolate_drip_gingerbread_block",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.CHOCOLATE_DRIP_GINGERBREAD_BLOCK.get(),
                    new Item.Properties()));
    ModBlockItems.CHOCOLATE_DRIP_GINGERBREAD_STAIRS =
        registerBlockItem(
            "chocolate_drip_gingerbread_stairs",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.CHOCOLATE_DRIP_GINGERBREAD_STAIRS.get(),
                    new Item.Properties()));
    ModBlockItems.CHOCOLATE_DRIP_GINGERBREAD_SLAB =
        registerBlockItem(
            "chocolate_drip_gingerbread_slab",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.CHOCOLATE_DRIP_GINGERBREAD_SLAB.get(),
                    new Item.Properties()));
    ModBlockItems.CANDY_CORN_BLOCK =
        registerBlockItem(
            "candy_corn_block",
            () -> new BlockItem(NeoForgeModBlocks.CANDY_CORN_BLOCK.get(), new Item.Properties()));
    ModBlockItems.HALLOWEEN_CANDY_BOWL =
        registerBlockItem(
            HalloweenCandyBowlBlock.ID,
            () ->
                new BlockItem(
                    NeoForgeModBlocks.HALLOWEEN_CANDY_BOWL.get(), new Item.Properties()));
    ModBlockItems.GLOWING_CHOCOLATE_PUMPKIN =
        registerBlockItem(
            GlowingChocolatePumpkinBlock.ID,
            () ->
                new BlockItem(
                    NeoForgeModBlocks.GLOWING_CHOCOLATE_PUMPKIN.get(), new Item.Properties()));
    ModBlockItems.LICORICE_BLOCK =
        registerBlockItem(
            "licorice_block",
            () -> new BlockItem(NeoForgeModBlocks.LICORICE_BLOCK.get(), new Item.Properties()));
    ModBlockItems.LICORICE_STAIRS =
        registerBlockItem(
            "licorice_stairs",
            () -> new BlockItem(NeoForgeModBlocks.LICORICE_STAIRS.get(), new Item.Properties()));
    ModBlockItems.LICORICE_SLAB =
        registerBlockItem(
            "licorice_slab",
            () -> new BlockItem(NeoForgeModBlocks.LICORICE_SLAB.get(), new Item.Properties()));
    ModBlockItems.LICORICE_FENCE =
        registerBlockItem(
            "licorice_fence",
            () -> new BlockItem(NeoForgeModBlocks.LICORICE_FENCE.get(), new Item.Properties()));
    ModBlockItems.LICORICE_FENCE_GATE =
        registerBlockItem(
            "licorice_fence_gate",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.LICORICE_FENCE_GATE.get(), new Item.Properties()));
    ModBlockItems.GHOST_MARSHMALLOW_BLOCK =
        registerBlockItem(
            "ghost_marshmallow_block",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.GHOST_MARSHMALLOW_BLOCK.get(), new Item.Properties()));
    ModBlockItems.CURSED_CAKE =
        registerBlockItem(
            CursedCakeBlock.ID,
            () -> new BlockItem(NeoForgeModBlocks.CURSED_CAKE.get(), new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_BRICKS =
        registerBlockItem(
            "dark_chocolate_bricks",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.DARK_CHOCOLATE_BRICKS.get(), new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_BRICK_STAIRS =
        registerBlockItem(
            "dark_chocolate_brick_stairs",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.DARK_CHOCOLATE_BRICK_STAIRS.get(), new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_BRICK_SLAB =
        registerBlockItem(
            "dark_chocolate_brick_slab",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.DARK_CHOCOLATE_BRICK_SLAB.get(), new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_DOOR =
        registerBlockItem(
            "dark_chocolate_door",
            () ->
                new DoubleHighBlockItem(
                    NeoForgeModBlocks.DARK_CHOCOLATE_DOOR.get(), new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_TRAPDOOR =
        registerBlockItem(
            "dark_chocolate_trapdoor",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.DARK_CHOCOLATE_TRAPDOOR.get(), new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_FENCE =
        registerBlockItem(
            "dark_chocolate_fence",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.DARK_CHOCOLATE_FENCE.get(), new Item.Properties()));
    ModBlockItems.DARK_CHOCOLATE_FENCE_GATE =
        registerBlockItem(
            "dark_chocolate_fence_gate",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.DARK_CHOCOLATE_FENCE_GATE.get(), new Item.Properties()));
    ModBlockItems.SUGAR_GLASS =
        registerBlockItem(
            "sugar_glass",
            () -> new BlockItem(NeoForgeModBlocks.SUGAR_GLASS.get(), new Item.Properties()));
    ModBlockItems.SUGAR_GLASS_PANE =
        registerBlockItem(
            "sugar_glass_pane",
            () -> new BlockItem(NeoForgeModBlocks.SUGAR_GLASS_PANE.get(), new Item.Properties()));
    ModBlockItems.CANDY_CORN_GLASS =
        registerBlockItem(
            "candy_corn_glass",
            () ->
                new BlockItem(NeoForgeModBlocks.CANDY_CORN_GLASS.get(), new Item.Properties()));
    ModBlockItems.CANDY_CORN_GLASS_PANE =
        registerBlockItem(
            "candy_corn_glass_pane",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.CANDY_CORN_GLASS_PANE.get(), new Item.Properties()));
    ModBlockItems.HAUNTED_SUGAR_GLASS =
        registerBlockItem(
            "haunted_sugar_glass",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.HAUNTED_SUGAR_GLASS.get(), new Item.Properties()));
    ModBlockItems.HAUNTED_SUGAR_GLASS_PANE =
        registerBlockItem(
            "haunted_sugar_glass_pane",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.HAUNTED_SUGAR_GLASS_PANE.get(), new Item.Properties()));
    ModBlockItems.CHOCOLATE_SPIDERWEB_GLASS =
        registerBlockItem(
            "chocolate_spiderweb_glass",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.CHOCOLATE_SPIDERWEB_GLASS.get(), new Item.Properties()));
    ModBlockItems.CHOCOLATE_SPIDERWEB_GLASS_PANE =
        registerBlockItem(
            "chocolate_spiderweb_glass_pane",
            () ->
                new BlockItem(
                    NeoForgeModBlocks.CHOCOLATE_SPIDERWEB_GLASS_PANE.get(),
                    new Item.Properties()));
    ModBlockItems.BLACK_CAT_STATUE =
        registerBlockItem(
            BlackCatStatueBlock.ID,
            () -> new BlockItem(NeoForgeModBlocks.BLACK_CAT_STATUE.get(), new Item.Properties()));
    ModBlockItems.GRAVESTONE_STATUE =
        registerBlockItem(
            HalloweenStatueBlock.GRAVESTONE_ID,
            () -> new BlockItem(NeoForgeModBlocks.GRAVESTONE_STATUE.get(), new Item.Properties()));
    ModBlockItems.GOLEM_STATUE =
        registerBlockItem(
            HalloweenStatueBlock.GOLEM_ID,
            () -> new BlockItem(NeoForgeModBlocks.GOLEM_STATUE.get(), new Item.Properties()));
    ModBlockItems.VAMPIRE_STATUE =
        registerBlockItem(
            HalloweenStatueBlock.VAMPIRE_ID,
            () -> new BlockItem(NeoForgeModBlocks.VAMPIRE_STATUE.get(), new Item.Properties()));
    ModBlockItems.WEREWOLF_STATUE =
        registerBlockItem(
            HalloweenStatueBlock.WEREWOLF_ID,
            () -> new BlockItem(NeoForgeModBlocks.WEREWOLF_STATUE.get(), new Item.Properties()));
    ModBlockItems.SKELETON_HEAD_COOKIE_JAR =
        registerBlockItem(
            SkeletonHeadCookieJarBlock.ID,
            () ->
                new CookieJarItem(
                    NeoForgeModBlocks.SKELETON_HEAD_COOKIE_JAR.get(), new Item.Properties()));
  }

  private static Supplier<BlockItem> registerBlockItem(
      String name, Supplier<BlockItem> blockItemSupplier) {
    return BLOCK_ITEMS.register(name, blockItemSupplier);
  }
}
