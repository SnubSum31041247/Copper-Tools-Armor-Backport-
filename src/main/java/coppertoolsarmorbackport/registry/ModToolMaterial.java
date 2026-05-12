package coppertoolsarmorbackport.registry;

import net.minecraft.block.Block;
import net.minecraft.item.Items;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;

public record ModToolMaterial(
	TagKey<Block> inverseTag,
	int durability,
	float miningSpeed,
	float attackDamage,
	int enchantability,
	Ingredient repairIngredient
) implements ToolMaterial {
	public static final ToolMaterial COPPER = new ModToolMaterial(
		BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
		191,
		5.0F,
		1.0F,
		13,
		Ingredient.ofItems(Items.COPPER_INGOT)
	);

	public static final ToolMaterial COPPER_SWORD = new ModToolMaterial(
		BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
		191,
		1.5F,
		2.0F,
		13,
		Ingredient.ofItems(Items.COPPER_INGOT)
	);

	public static final ToolMaterial COPPER_AXE = new ModToolMaterial(
		BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
		191,
		5.0F,
		7.0F,
		13,
		Ingredient.ofItems(Items.COPPER_INGOT)
	);

	public static final ToolMaterial COPPER_HOE = new ModToolMaterial(
		BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
		191,
		5.0F,
		0.0F,
		13,
		Ingredient.ofItems(Items.COPPER_INGOT)
	);

	@Override
	public int getDurability() {
		return durability;
	}

	@Override
	public float getMiningSpeedMultiplier() {
		return miningSpeed;
	}

	@Override
	public float getAttackDamage() {
		return attackDamage;
	}

	@Override
	public TagKey<Block> getInverseTag() {
		return inverseTag;
	}

	@Override
	public int getEnchantability() {
		return enchantability;
	}

	@Override
	public Ingredient getRepairIngredient() {
		return repairIngredient;
	}
}
