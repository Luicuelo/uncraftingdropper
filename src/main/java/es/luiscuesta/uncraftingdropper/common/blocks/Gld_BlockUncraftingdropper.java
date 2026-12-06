package es.luiscuesta.uncraftingdropper.common.blocks;

import es.luiscuesta.uncraftingdropper.common.libs.LibBlockNames;
import es.luiscuesta.uncraftingdropper.common.tileentity.UncraftHelper;
import net.minecraft.block.material.Material;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.awt.*;
import java.util.List;

public class Gld_BlockUncraftingdropper extends BlockUncraftingdropper {


    private static final int TIER = 3;
    private static final String textFormating = TextFormatting.GOLD + "Improved Uncrafting";

    public Gld_BlockUncraftingdropper() {

        super(LibBlockNames.GLD_UNCRAFTINGDROPPER, Material.IRON);
        setHardness(3.0F);
        setResistance(8.0f);
    }

    @Override
    protected String getTextFormating() {
        return textFormating;
    }

    @Override
    public Color getColour() {
        // Gold/yellow color
        return new Color(255, 215, 0);
    }

    public int getTier() {
        return TIER;
    }

}