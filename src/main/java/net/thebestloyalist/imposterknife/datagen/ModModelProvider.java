package net.thebestloyalist.imposterknife.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.BlockStateModelGenerator;
import net.minecraft.client.data.ItemModelGenerator;
import net.minecraft.client.data.Models;
import net.thebestloyalist.imposterknife.blocks.ModBlocks;
import net.thebestloyalist.imposterknife.item.ModArmorMaterials;
import net.thebestloyalist.imposterknife.item.ModItems;


public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {

        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {

        itemModelGenerator.register(ModItems.GRASS_THREADS, Models.GENERATED);
        itemModelGenerator.register(ModItems.FLINT_SHARD, Models.GENERATED);
        itemModelGenerator.register(ModItems.FLINT_SIFT, Models.GENERATED);
        itemModelGenerator.register(ModItems.FLINT_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.FLINT_DAGGER, Models.HANDHELD);
        itemModelGenerator.register(ModItems.FLINT_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.FLINT_SHOVEL, Models.HANDHELD);

        itemModelGenerator.registerArmor(ModItems.FLINT_AND_THREAD_CHESTPLATE, ModArmorMaterials.FLINT_AND_THREAD_KEY, ItemModelGenerator.CHESTPLATE_TRIM_ID_PREFIX, false);
        itemModelGenerator.registerArmor(ModItems.FLINT_AND_THREAD_LEGGINGS, ModArmorMaterials.FLINT_AND_THREAD_KEY, ItemModelGenerator.LEGGINGS_TRIM_ID_PREFIX, false);
        itemModelGenerator.registerArmor(ModItems.FLINT_AND_THREAD_BOOTS, ModArmorMaterials.FLINT_AND_THREAD_KEY, ItemModelGenerator.BOOTS_TRIM_ID_PREFIX, false);
    }

}
