package com.tresher.powergridcompat;

import com.tresher.powergridcompat.block.ModBlocks;
import com.tresher.powergridcompat.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB=
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, powergrid_compat.MOD_ID);

    public static final Supplier<CreativeModeTab> POWERGRID_COMPAT_MOD_TAB = CREATIVE_MODE_TAB.register("powergrid_compat_mod_tab",
            () -> CreativeModeTab.builder()
                    //.withTabsBefore(ResourceLocation.fromNamespaceAndPath(OreSources.MOD_ID,"предыдущее имени окно,но тут его нет"))
                    .icon(()->new ItemStack(ModItems.DESTABILIZED_REDSTONE_BUCKET.get()))
                    .title(Component.translatable("creativetab.powergrid_compat.powergrid_compat_mod"))
                    .displayItems((itemDisplayParametrs, output)->{
                        output.accept(ModItems.DESTABILIZED_REDSTONE_BUCKET);
                        output.accept(ModItems.DESTABILIZED_REDSTONE);
                        output.accept(ModItems.MICROCONTROLLER);


                        /*if (ModList.get().isLoaded("create"))
                            output.accept(ModBlocks.ZINC_SOURCE_BLOCK.get());
                        output.accept(ModItems.STAGEEDITOR);*/
                    })
                    .build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
