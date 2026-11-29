package com.tresher.powergridcompat.fluid;

import net.minecraft.resources.ResourceLocation;
import com.tresher.powergridcompat.powergrid_compat;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.joml.Vector3f;

public class ModFluidTypes {
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES,powergrid_compat.MOD_ID);

    public static final ResourceLocation WATER_STILL_RL = ResourceLocation.withDefaultNamespace("block/lava_still");
    public static final ResourceLocation WATER_FLOWING_RL = ResourceLocation.withDefaultNamespace("block/lava_flow");
    public static final ResourceLocation DESTABILIZED_REDSTONE_OVERLAY_RL = ResourceLocation.fromNamespaceAndPath(powergrid_compat.MOD_ID,"misc/in_liquid_empty");//путь игнорится, там null

    public static final DeferredHolder<FluidType, BaseFluidType> DESTABILIZED_REDSTONE_FLUID_TYPE=register("destabilized_redstone_fluid",
            FluidType.Properties.create()
                    //.motionScale(8 / 3000f)
                    .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL_LAVA)
                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY_LAVA)
                    .lightLevel(2)
                    .density(1400)
                    .viscosity(5)
                    .rarity(Rarity.UNCOMMON)
    );
    private static DeferredHolder<FluidType, BaseFluidType> register(String name,FluidType.Properties properties){
        return FLUID_TYPES.register(name, ()-> new BaseFluidType(WATER_STILL_RL,WATER_FLOWING_RL,DESTABILIZED_REDSTONE_OVERLAY_RL,
                0xFFA6110A ,new Vector3f(125f/255f,13f/255f,7f/255f),properties));//new Vector3f(166f/255f,17f/255f,10f/255f)
    }

    public static void register(IEventBus eventBus){
        FLUID_TYPES.register(eventBus);
    }
}
