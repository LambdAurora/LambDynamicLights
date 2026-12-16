/*
 * Copyright © 2024 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.item.luminance;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.ValueLuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.WetSensitiveLuminanceProvider;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Contract;

import java.util.ArrayList;
import java.util.List;

/// Provides a conditional luminance value depending on whether the item is wet or dry.
///
/// @param dry the luminance value if the item is dry
/// @param wet the luminance value if the item is wet
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record WetSensitiveItemLuminanceProvider(
		LuminanceProvider<ItemStack> dry,
		LuminanceProvider<ItemStack> wet
) implements WetSensitiveLuminanceProvider<ItemStack> {
	public static final MapCodec<WetSensitiveItemLuminanceProvider> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
					ItemLuminanceProviders.CODEC
							.optionalFieldOf("dry", new ValueLuminanceProvider<>(0))
							.forGetter(WetSensitiveItemLuminanceProvider::dry),
					ItemLuminanceProviders.CODEC
							.optionalFieldOf("wet", new ValueLuminanceProvider<>(0))
							.forGetter(WetSensitiveItemLuminanceProvider::wet)
			).apply(instance, WetSensitiveItemLuminanceProvider::new)
	);

	@Override
	public MapCodec<WetSensitiveItemLuminanceProvider> type() {
		return CODEC;
	}

	/// Creates a new [WetSensitiveItemLuminanceProvider] builder.
	///
	/// @return the builder
	public static Builder builder() {
		return new Builder();
	}

	/// Represents a builder for creating new [WetSensitiveItemLuminanceProvider] instances.
	public static final class Builder {
		private final List<LuminanceProvider<ItemStack>> dry = new ArrayList<>();
		private final List<LuminanceProvider<ItemStack>> wet = new ArrayList<>();

		/// Adds the given luminance values to use in the case the item is dry.
		///
		/// @param luminances the luminance values if the item is dry
		/// @return `this`
		@SafeVarargs
		@Contract("_ -> this")
		public final Builder dry(LuminanceProvider<ItemStack>... luminances) {
			this.dry.addAll(List.of(luminances));
			return this;
		}

		/// Adds the given luminance values to use in the case the item is dry.
		///
		/// @param luminances the luminance values if the item is dry
		/// @return `this`
		@Contract("_ -> this")
		public Builder dry(List<LuminanceProvider<ItemStack>> luminances) {
			this.dry.addAll(luminances);
			return this;
		}

		/// Adds the given luminance values to use in the case the item is wet.
		///
		/// @param luminances the luminance values if the item is wet
		/// @return `this`
		@SafeVarargs
		@Contract("_ -> this")
		public final Builder wet(LuminanceProvider<ItemStack>... luminances) {
			this.wet.addAll(List.of(luminances));
			return this;
		}

		/// Adds the given luminance values to use in the case the item is wet.
		///
		/// @param luminances the luminance values if the item is wet
		/// @return `this`
		@Contract("_ -> this")
		public Builder wet(List<LuminanceProvider<ItemStack>> luminances) {
			this.wet.addAll(luminances);
			return this;
		}

		/// Builds the resulting [WetSensitiveItemLuminanceProvider].
		///
		/// @return the resulting [WetSensitiveItemLuminanceProvider]
		public WetSensitiveItemLuminanceProvider build() {
			return new WetSensitiveItemLuminanceProvider(new ItemListLuminanceProvider(this.dry), new ItemListLuminanceProvider(this.wet));
		}
	}
}
