/*
 * Copyright © 2024 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.entity.luminance;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.ValueLuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.WaterSensitiveLuminanceProvider;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Contract;

import java.util.ArrayList;
import java.util.List;

/// Provides a conditional luminance value depending on whether the entity is in or out of water.
///
/// @param outOfWater the luminance value if the entity is out of water
/// @param inWater the luminance value if the entity is in water
/// @author LambdAurora
/// @version 5.0.0
/// @since 4.1.0
public record WaterSensitiveEntityLuminance(
		LuminanceProvider<Entity> outOfWater,
		LuminanceProvider<Entity> inWater
) implements WaterSensitiveLuminanceProvider<Entity> {
	public static final MapCodec<WaterSensitiveEntityLuminance> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
					EntityLuminanceProviders.CODEC
							.optionalFieldOf("out_of_water", new ValueLuminanceProvider<>(0))
							.forGetter(WaterSensitiveEntityLuminance::outOfWater),
					EntityLuminanceProviders.CODEC
							.optionalFieldOf("in_water", new ValueLuminanceProvider<>(0))
							.forGetter(WaterSensitiveEntityLuminance::inWater)
			).apply(instance, WaterSensitiveEntityLuminance::new)
	);

	@Override
	public MapCodec<WaterSensitiveEntityLuminance> type() {
		return CODEC;
	}

	/// Creates a new [WaterSensitiveEntityLuminance] builder.
	///
	/// @return the builder
	public static Builder builder() {
		return new Builder();
	}

	/// Represents a builder for creating new [WaterSensitiveEntityLuminance] instances.
	public static final class Builder {
		private final List<LuminanceProvider<Entity>> outOfWater = new ArrayList<>();
		private final List<LuminanceProvider<Entity>> inWater = new ArrayList<>();

		/// Adds the given luminance values to use in the case the entity is out of water.
		///
		/// @param luminances the luminance values if the entity is out of water
		/// @return `this`
		@SafeVarargs
		@Contract("_ -> this")
		public final Builder outOfWater(LuminanceProvider<Entity>... luminances) {
			this.outOfWater.addAll(List.of(luminances));
			return this;
		}

		/// Adds the given luminance values to use in the case the entity is out of water.
		///
		/// @param luminances the luminance values if the entity is out of water
		/// @return `this`
		@Contract("_ -> this")
		public Builder outOfWater(List<LuminanceProvider<Entity>> luminances) {
			this.outOfWater.addAll(luminances);
			return this;
		}

		/// Adds the given luminance values to use in the case the entity is in water.
		///
		/// @param luminances the luminance values if the entity is in water
		/// @return `this`
		@SafeVarargs
		@Contract("_ -> this")
		public final Builder inWater(LuminanceProvider<Entity>... luminances) {
			this.inWater.addAll(List.of(luminances));
			return this;
		}

		/// Adds the given luminance values to use in the case the entity is in water.
		///
		/// @param luminances the luminance values if the entity is in water
		/// @return `this`
		@Contract("_ -> this")
		public Builder inWater(List<LuminanceProvider<Entity>> luminances) {
			this.inWater.addAll(luminances);
			return this;
		}

		/// Builds the resulting [WaterSensitiveEntityLuminance].
		///
		/// @return the resulting [WaterSensitiveEntityLuminance]
		public WaterSensitiveEntityLuminance build() {
			return new WaterSensitiveEntityLuminance(new EntityListLuminanceProvider(this.outOfWater), new EntityListLuminanceProvider(this.inWater));
		}
	}
}
