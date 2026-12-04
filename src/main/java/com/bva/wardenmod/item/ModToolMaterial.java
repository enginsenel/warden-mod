package com.bva.wardenmod.item;

import java.util.function.Supplier;
import net.minecraft.block.Block;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;

/**
 * Alet malzemeleri.
 * WARDEN : netherite'ten güçlü (kılıç 10 hasar, 3000 dayanıklılık)
 * PLATIN : elmastan güçlü (kılıç 9 hasar, 1800 dayanıklılık)
 */
public enum ModToolMaterial implements ToolMaterial {
	WARDEN(3000, 11.0f, 6.0f, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 20, () -> Ingredient.ofItems(ModItems.WARDEN_OZU)),
	PLATIN(1800, 8.5f, 5.0f, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 18, () -> Ingredient.ofItems(ModItems.PLATIN_KULCESI));

	private final int durability;
	private final float speed;
	private final float damage;
	private final TagKey<Block> inverseTag;
	private final int enchantability;
	private final Supplier<Ingredient> repair;

	ModToolMaterial(int durability, float speed, float damage, TagKey<Block> inverseTag, int enchantability,
			Supplier<Ingredient> repair) {
		this.durability = durability;
		this.speed = speed;
		this.damage = damage;
		this.inverseTag = inverseTag;
		this.enchantability = enchantability;
		this.repair = repair;
	}

	@Override
	public int getDurability() {
		return durability;
	}

	@Override
	public float getMiningSpeedMultiplier() {
		return speed;
	}

	@Override
	public float getAttackDamage() {
		return damage;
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
		return repair.get();
	}
}
