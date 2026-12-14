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

package de.markusbordihn.cookiescandyandcakes.gametest;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import de.markusbordihn.cookiescandyandcakes.Constants;
import de.markusbordihn.cookiescandyandcakes.block.GlazedGingerbreadBlock;
import de.markusbordihn.cookiescandyandcakes.item.BakingTrayItem;
import de.markusbordihn.cookiescandyandcakes.item.FormCutterItem;
import de.markusbordihn.cookiescandyandcakes.item.IngredientItem;
import de.markusbordihn.cookiescandyandcakes.item.MoldItem;
import de.markusbordihn.cookiescandyandcakes.registry.ModBlocks;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;

public class GameTestHelpers {

  private static final String[] LANGUAGES = {"en_us", "de_de"};

  private GameTestHelpers() {}

  public static void assertTrue(GameTestHelper helper, String message, boolean condition) {
    if (condition) {
      helper.succeed();
    } else {
      helper.fail(message);
    }
  }

  public static void assertNotNull(GameTestHelper helper, String message, Object object) {
    assertTrue(helper, message, object != null);
  }

  public static void assertGlazedGingerbreadStacking(GameTestHelper helper) {
    BlockPos lowerBlock = new BlockPos(1, 1, 1);
    BlockPos upperBlock = lowerBlock.above();

    helper.setBlock(lowerBlock, ModBlocks.FROSTED_GINGERBREAD_BLOCK);
    helper.setBlock(upperBlock, ModBlocks.CHOCOLATE_DRIP_GINGERBREAD_BLOCK);
    helper.assertBlockProperty(lowerBlock, GlazedGingerbreadBlock.COVERED, true);

    helper.destroyBlock(upperBlock);
    helper.assertBlockProperty(lowerBlock, GlazedGingerbreadBlock.COVERED, false);
    helper.succeed();
  }

  public static void assertToolsReturnedAfterCrafting(GameTestHelper helper) {
    ServerLevel level = helper.getLevel();
    List<String> failures = new ArrayList<>();
    int checkedRecipes = 0;

    for (RecipeHolder<CraftingRecipe> holder :
        level.getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING)) {
      if (holder.id().getNamespace().equals(Constants.MOD_ID)
          && checkToolRemainders(holder, level, failures)) {
        checkedRecipes++;
      }
    }

    if (checkedRecipes == 0) {
      helper.fail("No crafting recipes with tools found");
    }
    failOnErrors(helper, "Tools not returned after crafting", failures);
    helper.succeed();
  }

  public static void assertBlocksArePlaceableAndDropLoot(GameTestHelper helper) {
    ServerLevel level = helper.getLevel();
    BlockPos blockPos = new BlockPos(1, 1, 1);
    List<String> failures = new ArrayList<>();

    for (Block block : BuiltInRegistries.BLOCK) {
      String name = BuiltInRegistries.BLOCK.getKey(block).toString();
      if (name.startsWith(Constants.MOD_ID + ":")) {
        checkBlock(helper, level, blockPos, block, name, failures);
      }
    }

    failOnErrors(helper, "Block problems", failures);
    helper.succeed();
  }

  private static void checkBlock(
      GameTestHelper helper,
      ServerLevel level,
      BlockPos blockPos,
      Block block,
      String name,
      List<String> failures) {
    helper.setBlock(blockPos, block);
    if (!helper.getBlockState(blockPos).is(block)) {
      failures.add(name + " cannot be placed");
    }
    helper.setBlock(blockPos, Blocks.AIR);

    if (!(block instanceof CropBlock) && block.asItem() == Items.AIR) {
      failures.add(name + " has no item");
    }
    if (block.getLootTable() != BuiltInLootTables.EMPTY
        && level.getServer().reloadableRegistries().getLootTable(block.getLootTable())
            == LootTable.EMPTY) {
      failures.add(name + " has no loot table");
    }
  }

  public static void assertTranslationsAreComplete(GameTestHelper helper) {
    List<String> failures = new ArrayList<>();

    for (String language : LANGUAGES) {
      JsonObject translations = loadTranslations(language);
      if (translations == null) {
        failures.add(language + " file is missing");
      } else {
        checkItemTranslations(translations, language, failures);
      }
    }

    failOnErrors(helper, "Missing translations", failures);
    helper.succeed();
  }

  private static boolean checkToolRemainders(
      RecipeHolder<CraftingRecipe> holder, ServerLevel level, List<String> failures) {
    CraftingRecipe recipe = holder.value();
    CraftingInput input = createCraftingInput(recipe);
    List<Item> tools =
        input.items().stream().map(ItemStack::getItem).filter(GameTestHelpers::isTool).toList();
    if (tools.isEmpty()) {
      return false;
    }

    String recipeName = holder.id().getPath();
    if (!recipe.matches(input, level)) {
      failures.add(recipeName + " does not match its own ingredients");
      return true;
    }

    NonNullList<ItemStack> remainingItems = recipe.getRemainingItems(input);
    for (Item tool : tools.stream().distinct().toList()) {
      long expected = tools.stream().filter(tool::equals).count();
      long returned = remainingItems.stream().filter(stack -> stack.is(tool)).count();
      if (returned != expected) {
        failures.add(
            String.format(
                "%s returns %dx %s instead of %d",
                recipeName, returned, BuiltInRegistries.ITEM.getKey(tool).getPath(), expected));
      }
    }
    return true;
  }

  private static CraftingInput createCraftingInput(CraftingRecipe recipe) {
    List<ItemStack> items = new ArrayList<>();
    for (Ingredient ingredient : recipe.getIngredients()) {
      ItemStack[] matchingItems = ingredient.getItems();
      items.add(matchingItems.length > 0 ? matchingItems[0].copy() : ItemStack.EMPTY);
    }
    if (recipe instanceof ShapedRecipe shapedRecipe) {
      return CraftingInput.of(shapedRecipe.getWidth(), shapedRecipe.getHeight(), items);
    }
    return CraftingInput.of(items.size(), 1, items);
  }

  private static boolean isTool(Item item) {
    return item instanceof MoldItem
        || item instanceof FormCutterItem
        || item instanceof BakingTrayItem;
  }

  private static boolean hasDescriptionTooltip(Item item) {
    return isTool(item) || item instanceof IngredientItem;
  }

  private static JsonObject loadTranslations(String language) {
    String path = "/assets/" + Constants.MOD_ID + "/lang/" + language + ".json";
    try (InputStream inputStream = GameTestHelpers.class.getResourceAsStream(path)) {
      if (inputStream == null) {
        return null;
      }
      return JsonParser.parseReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))
          .getAsJsonObject();
    } catch (IOException e) {
      return null;
    }
  }

  private static void checkItemTranslations(
      JsonObject translations, String language, List<String> failures) {
    for (Item item : BuiltInRegistries.ITEM) {
      if (BuiltInRegistries.ITEM.getKey(item).getNamespace().equals(Constants.MOD_ID)) {
        checkTranslation(translations, language, item.getDescriptionId(), failures);
        if (hasDescriptionTooltip(item)) {
          checkTranslation(translations, language, item.getDescriptionId() + ".desc", failures);
        }
      }
    }
  }

  private static void checkTranslation(
      JsonObject translations, String language, String key, List<String> failures) {
    if (!translations.has(key)) {
      failures.add(language + ": " + key);
    }
  }

  private static void failOnErrors(GameTestHelper helper, String title, List<String> failures) {
    if (!failures.isEmpty()) {
      helper.fail(title + " (" + failures.size() + "): " + String.join(", ", failures));
    }
  }
}
