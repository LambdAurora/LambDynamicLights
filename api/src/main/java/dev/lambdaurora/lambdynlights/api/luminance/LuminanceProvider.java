/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.luminance;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import java.util.Map;
import java.util.Optional;

/// Represents the provider of a luminance value for a given target.
///
/// @param <T> the target type
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public interface LuminanceProvider<T> {
	MapCodec<? extends LuminanceProvider<T>> type();

	int getLuminance(Context<T> context);

	/// Represents the luminance provider context.
	///
	/// @param <T> the target type
	interface Context<T> {
		/// {@return the source of the luminance}
		T source();

		/// {@return the data component view}
		DataComponentGetter dataComponentView();

		/// {@return `true` if the source of the luminance is underwater, or `false` otherwise}
		boolean isUnderWater();

		/// {@return `true` if the source of the luminance is wet, or `false` otherwise}
		boolean isWet();

		/// {@return the luminance of the given item}
		/// @param stack the item
		int getItemLuminance(ItemStack stack);
	}

	final class Registry<T> {
		private final Map<Identifier, MapCodec<? extends LuminanceProvider<T>>> byName = new Object2ObjectOpenHashMap<>();
		private final Map<MapCodec<? extends LuminanceProvider<T>>, Identifier> byValue = new Reference2ObjectOpenHashMap<>();
		/// Represents the Codec of a luminance provider type.
		private final Codec<MapCodec<? extends LuminanceProvider<T>>> CODEC = Identifier.CODEC.flatXmap(
				name -> Optional.ofNullable(this.byName.get(name))
						.map(DataResult::success)
						.orElseGet(() -> DataResult.error(() -> "Unknown element name:" + name)),
				type -> Optional.ofNullable(this.byValue.get(type))
						.map(DataResult::success)
						.orElseGet(() -> DataResult.error(() -> "Unknown element type:" + type))
		);

		public Registry() {
			this.register("value", ValueLuminanceProvider.codec());
			this.register("block", BlockLuminanceProvider.codec());
		}

		/// {@return the codec of a luminance provider type}
		public Codec<MapCodec<? extends LuminanceProvider<T>>> codec() {
			return CODEC;
		}

		public <P extends LuminanceProvider<T>> MapCodec<P> register(Identifier id, MapCodec<P> codec) {
			this.byName.put(id, codec);
			this.byValue.put(codec, id);
			return codec;
		}

		private void register(String name, MapCodec<? extends LuminanceProvider<T>> codec) {
			this.register(Identifier.fromNamespaceAndPath("lambdynlights", name), codec);
		}
	}
}
