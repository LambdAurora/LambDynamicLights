/*
 * Copyright © 2025 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.data;

import dev.lambdaurora.lambdynlights.api.item.ItemLightSource;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

/**
 * Provides the means to generate item light source JSON files via data-generation.
 *
 * @author LambdAurora, Thomas Glasser
 * @version 5.0.0
 * @since 4.1.0
 */
public abstract class ItemLightSourceDataProvider
		extends LightSourceDataProvider<ItemLightSource, ItemLightSourceDataProvider.Context> {
	public ItemLightSourceDataProvider(
			PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryProvider, String defaultNamespace
	) {
		super(packOutput, registryProvider, defaultNamespace, "item", ItemLightSource.CODEC);
	}

	@Override
	protected ItemLightSourceDataProvider.Context createContext(HolderLookup.Provider lookupProvider) {
		return new Context(lookupProvider);
	}

	/**
	 * Represents the data-generation context.
	 */
	protected class Context extends LightSourceDataProvider<ItemLightSource, Context>.Context {
		protected Context(HolderLookup.Provider lookupProvider) {
			super(lookupProvider);
		}

		/**
		 * Adds a new item light source to this provider.
		 *
		 * @param key the identifier of the JSON file
		 * @param predicate the predicate to select which items emit the given luminance
		 * @param luminance the luminance to emit
		 * @see #add(String, ItemPredicate, LuminanceProvider)
		 */
		public void add(
				Identifier key,
				ItemPredicate predicate, LuminanceProvider<ItemStack> luminance
		) {
			this.add(key, new ItemLightSource(predicate, luminance));
		}

		/**
		 * Adds a new item light source to this provider.
		 *
		 * @param key the name of the JSON file within the default namespace
		 * @param predicate the predicate to select which items emit the given luminance
		 * @param luminance the luminance to emit
		 * @see #add(Identifier, ItemPredicate, LuminanceProvider)
		 */
		public void add(
				String key,
				ItemPredicate predicate, LuminanceProvider<ItemStack> luminance
		) {
			this.add(this.idOf(key), predicate, luminance);
		}

		/**
		 * Adds a new item light source to this provider.
		 *
		 * @param key the name of the JSON file
		 * @param luminance the luminance to emit
		 * @param items the items which emit the given luminance
		 * @see #add(String, LuminanceProvider, ItemLike...)
		 * @see #add(ItemLike, LuminanceProvider)
		 */
		public void add(
				Identifier key,
				LuminanceProvider<ItemStack> luminance, ItemLike... items
		) {
			this.add(key, ItemPredicate.Builder.item().of(this.itemLookup(), items).build(), luminance);
		}

		/**
		 * Adds a new item light source to this provider.
		 *
		 * @param key the name of the JSON file within the default namespace
		 * @param luminance the luminance to emit
		 * @param items the items which emit the given luminance
		 * @see #add(Identifier, LuminanceProvider, ItemLike...)
		 * @see #add(ItemLike, LuminanceProvider)
		 */
		public void add(
				String key,
				LuminanceProvider<ItemStack> luminance, ItemLike... items
		) {
			this.add(this.idOf(key), luminance, items);
		}

		/**
		 * Adds a new item light source to this provider.
		 * <p>
		 * The key is derived from the item's identifier following the rules of {@link #deriveId(Identifier)}.
		 *
		 * @param item the item which emits the given luminance
		 * @param luminance the luminance to emit
		 * @see #add(Identifier, LuminanceProvider, ItemLike...)
		 * @see #add(String, LuminanceProvider, ItemLike...)
		 */
		@SuppressWarnings("deprecation")
		public void add(ItemLike item, LuminanceProvider<ItemStack> luminance) {
			var itemId = item.asItem().builtInRegistryHolder().key().identifier();
			this.add(this.deriveId(itemId), luminance, item);
		}

		/**
		 * Adds a new item light source to this provider.
		 *
		 * @param key the name of the JSON file within the default namespace
		 * @param tag the tag that selects the items which emit the given luminance
		 * @param luminance the luminance to emit
		 * @see #add(String, TagKey, LuminanceProvider)
		 * @see #add(TagKey, LuminanceProvider)
		 */
		public void add(
				Identifier key,
				TagKey<Item> tag, LuminanceProvider<ItemStack> luminance
		) {
			this.add(key, ItemPredicate.Builder.item().of(this.itemLookup(), tag).build(), luminance);
		}

		/**
		 * Adds a new item light source to this provider.
		 *
		 * @param key the name of the JSON file within the default namespace
		 * @param tag the tag that selects the items which emit the given luminance
		 * @param luminance the luminance to emit
		 * @see #add(Identifier, TagKey, LuminanceProvider)
		 * @see #add(TagKey, LuminanceProvider)
		 */
		public void add(
				String key,
				TagKey<Item> tag, LuminanceProvider<ItemStack> luminance
		) {
			this.add(this.idOf(key), tag, luminance);
		}

		/**
		 * Adds a new item light source to this provider.
		 * <p>
		 * The key is derived from the tag's identifier following the rules of {@link #deriveId(Identifier)}.
		 *
		 * @param tag the tag that selects the items which emit the given luminance
		 * @param luminance the luminance to emit
		 * @see #add(Identifier, TagKey, LuminanceProvider)
		 * @see #add(String, TagKey, LuminanceProvider)
		 */
		public void add(TagKey<Item> tag, LuminanceProvider<ItemStack> luminance) {
			this.add(this.deriveId(tag.location()), tag, luminance);
		}
	}
}
