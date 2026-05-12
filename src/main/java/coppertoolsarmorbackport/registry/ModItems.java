package coppertoolsarmorbackport.registry;

import coppertoolsarmorbackport.CopperToolsArmorBackportMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.AxeItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.MiningToolItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.SwordItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class ModItems {
	public static final Item COPPER_HELMET = register(
		"copper_helmet",
		new ArmorItem(ModArmorMaterial.COPPER, ArmorItem.Type.HELMET, new Item.Settings().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(ModArmorMaterial.BASE_DURABILITY)))
	);
	public static final Item COPPER_CHESTPLATE = register(
		"copper_chestplate",
		new ArmorItem(ModArmorMaterial.COPPER, ArmorItem.Type.CHESTPLATE, new Item.Settings().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(ModArmorMaterial.BASE_DURABILITY)))
	);
	public static final Item COPPER_LEGGINGS = register(
		"copper_leggings",
		new ArmorItem(ModArmorMaterial.COPPER, ArmorItem.Type.LEGGINGS, new Item.Settings().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(ModArmorMaterial.BASE_DURABILITY)))
	);
	public static final Item COPPER_BOOTS = register(
		"copper_boots",
		new ArmorItem(ModArmorMaterial.COPPER, ArmorItem.Type.BOOTS, new Item.Settings().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(ModArmorMaterial.BASE_DURABILITY)))
	);
	public static final Item COPPER_SWORD = register(
		"copper_sword",
		new SwordItem(ModToolMaterial.COPPER_SWORD, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.COPPER_SWORD, 3, -2.4F)))
	);
	public static final Item COPPER_PICKAXE = register(
		"copper_pickaxe",
		new PickaxeItem(ModToolMaterial.COPPER, new Item.Settings().attributeModifiers(MiningToolItem.createAttributeModifiers(ModToolMaterial.COPPER, 1.0F, -2.8F)))
	);
	public static final Item COPPER_SHOVEL = register(
		"copper_shovel",
		new ShovelItem(ModToolMaterial.COPPER, new Item.Settings().attributeModifiers(MiningToolItem.createAttributeModifiers(ModToolMaterial.COPPER, 1.0F, -3.0F)))
	);
	public static final Item COPPER_HOE = register(
		"copper_hoe",
		new HoeItem(ModToolMaterial.COPPER_HOE, new Item.Settings().attributeModifiers(MiningToolItem.createAttributeModifiers(ModToolMaterial.COPPER_HOE, 0.0F, -2.0F)))
	);
	public static final Item COPPER_AXE = register(
		"copper_axe",
		new AxeItem(ModToolMaterial.COPPER_AXE, new Item.Settings().attributeModifiers(MiningToolItem.createAttributeModifiers(ModToolMaterial.COPPER_AXE, 1.0F, -3.2F)))
	);
	public static final Item COPPER_NUGGET = register("copper_nugget", new Item(new Item.Settings()));

	public static final ItemGroup COPPER_BACKPORT_GROUP = Registry.register(
		Registries.ITEM_GROUP,
		id("copper_backport"),
		FabricItemGroup.builder()
			.displayName(Text.translatable("itemGroup." + CopperToolsArmorBackportMod.MOD_ID + ".copper_backport"))
			.icon(() -> new ItemStack(COPPER_HELMET))
			.entries((context, entries) -> {
				entries.add(COPPER_HELMET);
				entries.add(COPPER_CHESTPLATE);
				entries.add(COPPER_LEGGINGS);
				entries.add(COPPER_BOOTS);
				entries.add(COPPER_SWORD);
				entries.add(COPPER_PICKAXE);
				entries.add(COPPER_SHOVEL);
				entries.add(COPPER_HOE);
				entries.add(COPPER_AXE);
				entries.add(COPPER_NUGGET);
			})
			.build()
	);

	private ModItems() {
	}

	public static void register() {
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> entries.add(COPPER_NUGGET));
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
			entries.add(COPPER_HELMET);
			entries.add(COPPER_CHESTPLATE);
			entries.add(COPPER_LEGGINGS);
			entries.add(COPPER_BOOTS);
			entries.add(COPPER_SWORD);
			entries.add(COPPER_AXE);
		});
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
			entries.add(COPPER_PICKAXE);
			entries.add(COPPER_SHOVEL);
			entries.add(COPPER_HOE);
		});
	}

	private static Item register(String path, Item item) {
		return Registry.register(Registries.ITEM, id(path), item);
	}

	private static Identifier id(String path) {
		return Identifier.of(CopperToolsArmorBackportMod.MOD_ID, path);
	}
}
