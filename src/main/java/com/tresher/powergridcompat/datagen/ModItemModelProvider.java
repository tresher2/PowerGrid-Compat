package com.tresher.powergridcompat.datagen;

import com.tresher.powergridcompat.powergrid_compat;
import com.tresher.powergridcompat.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, powergrid_compat.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

        basicItem(ModItems.DESTABILIZED_REDSTONE.get());
        basicItem(ModItems.MICROCONTROLLER.get());
        basicItem(ModItems.DESTABILIZED_REDSTONE_BUCKET.get());
        basicItem(ModItems.INCOMPLETE_MICROCONTROLLER.get());
    }
}
