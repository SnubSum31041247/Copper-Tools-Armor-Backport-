package coppertoolsarmorbackport.registry;

import coppertoolsarmorbackport.CopperToolsArmorBackportMod;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

public final class ModArmorMaterial {
	public static final int BASE_DURABILITY = 121;
	public static final RegistryEntry<ArmorMaterial> COPPER = register("copper", createCopperMaterial());

	private ModArmorMaterial() {
	}

	private static RegistryEntry<ArmorMaterial> register(String path, ArmorMaterial material) {
		return Registry.registerReference(Registries.ARMOR_MATERIAL, Identifier.of(CopperToolsArmorBackportMod.MOD_ID, path), material);
	}

	private static ArmorMaterial createCopperMaterial() {
		Map<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
		defense.put(ArmorItem.Type.BOOTS, 1);
		defense.put(ArmorItem.Type.LEGGINGS, 3);
		defense.put(ArmorItem.Type.CHESTPLATE, 4);
		defense.put(ArmorItem.Type.HELMET, 2);
		defense.put(ArmorItem.Type.BODY, 4);

		Supplier<Ingredient> repairIngredient = () -> Ingredient.ofItems(net.minecraft.item.Items.COPPER_INGOT);

		return new ArmorMaterial(
			defense,
			8,
			SoundEvents.ITEM_ARMOR_EQUIP_CHAIN,
			repairIngredient,
			List.of(new ArmorMaterial.Layer(Identifier.of(CopperToolsArmorBackportMod.MOD_ID, "copper"))),
			0.0F,
			0.0F
		);
	}
}
