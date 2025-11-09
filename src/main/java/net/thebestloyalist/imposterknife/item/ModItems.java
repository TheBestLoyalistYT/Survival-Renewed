package net.thebestloyalist.imposterknife.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.item.*;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.thebestloyalist.imposterknife.ImposterKnife;
import net.thebestloyalist.imposterknife.item.ModToolMaterials;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class ModItems {

    public static final Item GRASS_THREADS = registerItem("grass_threads", Item::new);
    public static final Item FLINT_SHARD = registerItem("flint_shard", Item::new);

    public static final Item FLINT_DAGGER = registerItem("flint_dagger",
            setting -> new Item(setting.sword(ModToolMaterials.FLINT_DAGGER, 3, -0.8f)));

    public static final Item FLINT_AXE = registerItem("flint_axe",
            setting -> new Item(setting.axe(ModToolMaterials.FLINT_AXE, 4, -2.9f)));

    public static final Item FLINT_PICKAXE = registerItem("flint_pickaxe",
            setting -> new Item(setting.pickaxe(ModToolMaterials.FLINT_PICKAXE, 1, -2.4f)));

    public static final Item FLINT_SHOVEL = registerItem("flint_shovel",
            setting -> new Item(setting.shovel(ModToolMaterials.FLINT_SHOVEL, 2, -2.4f)));

    public static final Item FLINT_SIFT = registerItem("flint_sift",
            setting -> new Item(setting.shovel(ModToolMaterials.FLINT_SIFT, 1, -3.2f)));


    public static final Item FLINT_AND_THREAD_CHESTPLATE = registerItem("flint_and_thread_chestplate",
            setting -> new Item(setting.armor(ModArmorMaterials.INSTANCE, EquipmentType.CHESTPLATE)));

    public static final Item FLINT_AND_THREAD_LEGGINGS = registerItem("flint_and_thread_leggings",
            setting -> new Item(setting.armor(ModArmorMaterials.INSTANCE, EquipmentType.LEGGINGS)));

    public static final Item FLINT_AND_THREAD_BOOTS = registerItem("flint_and_thread_boots",
            setting -> new Item(setting.armor(ModArmorMaterials.INSTANCE, EquipmentType.BOOTS)));


    private static Item registerItem(String name, Function<Item.Settings, Item> function) {
        return Registry.register(Registries.ITEM, Identifier.of(ImposterKnife.MOD_ID, name),
                function.apply(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(ImposterKnife.MOD_ID, name)))));
    }
    public static void registerModItems() {
        ImposterKnife.LOGGER.info("Registering Mod Items for " + ImposterKnife.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(FLINT_DAGGER);
            entries.add(FLINT_AXE);
            entries.add(FLINT_PICKAXE);
            entries.add(FLINT_PICKAXE);
            entries.add(FLINT_SHOVEL);
        });
    }
}