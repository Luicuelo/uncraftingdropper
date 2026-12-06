package es.luiscuesta.uncraftingdropper.common.blocks;


import es.luiscuesta.uncraftingdropper.common.libs.LibBlockNames;
import es.luiscuesta.uncraftingdropper.common.tileentity.UncraftHelper;
import net.minecraft.block.material.Material;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.awt.*;
import java.util.List;

public class Stn_BlockUncraftingdropper extends BlockUncraftingdropper {

    private static final int TIER = 1;
    private static final String textFormating = TextFormatting.DARK_GRAY + "Basic Uncrafting";


    public Stn_BlockUncraftingdropper() {

        super(LibBlockNames.UNCRAFTINGDROPPER, Material.ROCK);
        setHardness(3.0F);
        setResistance(8.0f);
    }

    @Override
    protected String getTextFormating() {
        return textFormating;
    }

    public int getTier() {
        return TIER;
    }

    @Override
    public Color getColour() {
        // Gray color for stone
        return new Color(128, 128, 128);
    }

}