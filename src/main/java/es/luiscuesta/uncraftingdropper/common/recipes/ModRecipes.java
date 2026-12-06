package es.luiscuesta.uncraftingdropper.common.recipes;

import es.luiscuesta.uncraftingdropper.common.blocks.ModBlocks;
import es.luiscuesta.uncraftingdropper.common.libs.LibBlockNames;
import es.luiscuesta.uncraftingdropper.common.libs.LibMisc;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraftforge.registries.IForgeRegistry;


public class ModRecipes {


    public static void initializeRecipes(IForgeRegistry<IRecipe> registry) {
        registerOreDict();
        registerDropperRecipes(registry);
    }

    private static void registerOreDict() {      
    }

    /**
     * Registers the recipes of the five droppers.
     * 1.12.2 has no JSON recipes: they must be created from code, the files
     * that 1.13+ reads from data/&lt;mod&gt;/recipes are ignored here.
     */
    private static void registerDropperRecipes(IForgeRegistry<IRecipe> registry) {
        register(registry, LibBlockNames.UNCRAFTINGDROPPER,
                new ItemStack(ModBlocks.uncraftingdropper),
                "SSS", "SXS", "SSS",
                'S', new ItemStack(Blocks.COBBLESTONE),
                'X', new ItemStack(Blocks.CRAFTING_TABLE));

        register(registry, LibBlockNames.IRN_UNCRAFTINGDROPPER,
                new ItemStack(ModBlocks.irn_uncraftingdropper),
                "SSS", "SXS", "SBS",
                'S', new ItemStack(Items.IRON_INGOT),
                'B', new ItemStack(Blocks.IRON_BLOCK),
                'X', new ItemStack(ModBlocks.uncraftingdropper));

        register(registry, LibBlockNames.GLD_UNCRAFTINGDROPPER,
                new ItemStack(ModBlocks.gld_uncraftingdropper),
                "SSS", "SXS", "SBS",
                'S', new ItemStack(Items.GOLD_INGOT),
                'B', new ItemStack(Blocks.GOLD_BLOCK),
                'X', new ItemStack(ModBlocks.irn_uncraftingdropper));

        register(registry, LibBlockNames.DMD_UNCRAFTINGDROPPER,
                new ItemStack(ModBlocks.dmd_uncraftingdropper),
                "SSS", "SXS", "SSS",
                'S', new ItemStack(Items.DIAMOND),
                'X', new ItemStack(ModBlocks.gld_uncraftingdropper));

        register(registry, LibBlockNames.EMR_UNCRAFTINGDROPPER,
                new ItemStack(ModBlocks.emr_uncraftingdropper),
                "SSS", "SXS", "SSS",
                'S', new ItemStack(Items.EMERALD),
                'X', new ItemStack(ModBlocks.dmd_uncraftingdropper));
    }

    private static void register(IForgeRegistry<IRecipe> registry, String name, ItemStack result, Object... recipe) {
        ResourceLocation id = new ResourceLocation(LibMisc.MOD_ID, name);
        ShapedOreRecipe shaped = new ShapedOreRecipe(id, result, recipe);
        shaped.setRegistryName(id);
        registry.register(shaped);
    }

}
