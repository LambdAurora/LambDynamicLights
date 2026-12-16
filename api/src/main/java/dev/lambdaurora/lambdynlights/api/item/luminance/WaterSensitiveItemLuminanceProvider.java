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
import dev.lambdaurora.lambdynlights.api.luminance.WaterSensitiveLuminanceProvider;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Contract;

import java.util.ArrayList;
import java.util.List;

/// Provides a conditional luminance value depending on whether the item is in or out of water.
///
/// @param outOfWater the luminance value if the item is out of water
/// @param inWater the luminance value if the item is in water
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record WaterSensitiveItemLuminanceProvider(
		LuminanceProvider<ItemStack> outOfWater,
		LuminanceProvider<ItemStack> inWater
) implements WaterSensitiveLuminanceProvider<ItemStack> {
	public static final MapCodec<WaterSensitiveItemLuminanceProvider> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
					ItemLuminanceProviders.CODEC
							.optionalFieldOf("out_of_water", new ValueLuminanceProvider<>(0))
							.forGetter(WaterSensitiveItemLuminanceProvider::outOfWater),
					ItemLuminanceProviders.CODEC
							.optionalFieldOf("in_water", new ValueLuminanceProvider<>(0))
							.forGetter(WaterSensitiveItemLuminanceProvider::inWater)
			).apply(instance, WaterSensitiveItemLuminanceProvider::new)
	);

	@Override
	public MapCodec<WaterSensitiveItemLuminanceProvider> type() {
		return CODEC;
	}

	/// Creates a new [WaterSensitiveItemLuminanceProvider] builder.
	///
	/// @return the builder
	public static Builder builder() {
		return new Builder();
	}

	/// Represents a builder for creating new [WaterSensitiveItemLuminanceProvider] instances.
	public static final class Builder {
		private final List<LuminanceProvider<ItemStack>> outOfWater = new ArrayList<>();
		private final List<LuminanceProvider<ItemStack>> inWater = new ArrayList<>();

		/// Adds the given luminance values to use in the case the item is out of water.
		///
		/// @param luminances the luminance values if the item is out of water
		/// @return `this`
		@SafeVarargs
		@Contract("_ -> this")
		public final Builder outOfWater(LuminanceProvider<ItemStack>... luminances) {
			this.outOfWater.addAll(List.of(luminances));
			return this;
		}

		/// Adds the given luminance values to use in the case the item is out of water.
		///
		/// @param luminances the luminance values if the item is out of water
		/// @return `this`
		@Contract("_ -> this")
		public Builder outOfWater(List<LuminanceProvider<ItemStack>> luminances) {
			this.outOfWater.addAll(luminances);
			return this;
		}

		/// Adds the given luminance values to use in the case the item is in water.
		///
		/// @param luminances the luminance values if the item is in water
		/// @return `this`
		@SafeVarargs
		@Contract("_ -> this")
		public final Builder inWater(LuminanceProvider<ItemStack>... luminances) {
			this.inWater.addAll(List.of(luminances));
			return this;
		}

		/// Adds the given luminance values to use in the case the item is in water.
		///
		/// @param luminances the luminance values if the item is in water
		/// @return `this`
		@Contract("_ -> this")
		public Builder inWater(List<LuminanceProvider<ItemStack>> luminances) {
			this.inWater.addAll(luminances);
			return this;
		}

		/// Builds the resulting [WaterSensitiveItemLuminanceProvider].
		///
		/// @return the resulting [WaterSensitiveItemLuminanceProvider]
		public WaterSensitiveItemLuminanceProvider build() {
			return new WaterSensitiveItemLuminanceProvider(new ItemListLuminanceProvider(this.outOfWater), new ItemListLuminanceProvider(this.inWater));
		}
	}
}
