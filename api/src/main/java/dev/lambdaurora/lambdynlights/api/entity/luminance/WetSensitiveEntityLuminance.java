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
import dev.lambdaurora.lambdynlights.api.luminance.WetSensitiveLuminanceProvider;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Contract;

import java.util.ArrayList;
import java.util.List;

/// Provides a conditional luminance value depending on whether the entity is wet or dry.
///
/// @param dry the luminance value if the entity is dry
/// @param wet the luminance value if the entity is wet
/// @author LambdAurora
/// @version 5.0.0
/// @since 4.1.0
public record WetSensitiveEntityLuminance(
		LuminanceProvider<Entity> dry,
		LuminanceProvider<Entity> wet
) implements WetSensitiveLuminanceProvider<Entity> {
	public static final MapCodec<WetSensitiveEntityLuminance> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
					EntityLuminanceProviders.CODEC
							.optionalFieldOf("dry", new ValueLuminanceProvider<>(0))
							.forGetter(WetSensitiveEntityLuminance::dry),
					EntityLuminanceProviders.CODEC
							.optionalFieldOf("wet", new ValueLuminanceProvider<>(0))
							.forGetter(WetSensitiveEntityLuminance::wet)
			).apply(instance, WetSensitiveEntityLuminance::new)
	);

	@Override
	public MapCodec<WetSensitiveEntityLuminance> type() {
		return CODEC;
	}

	/// Creates a new [WetSensitiveEntityLuminance] builder.
	///
	/// @return the builder
	public static Builder builder() {
		return new Builder();
	}

	/// Represents a builder for creating new [WetSensitiveEntityLuminance] instances.
	public static final class Builder {
		private final List<LuminanceProvider<Entity>> dry = new ArrayList<>();
		private final List<LuminanceProvider<Entity>> wet = new ArrayList<>();

		/// Adds the given luminance values to use in the case the entity is dry.
		///
		/// @param luminances the luminance values if the entity is dry
		/// @return `this`
		@SafeVarargs
		@Contract("_ -> this")
		public final Builder dry(LuminanceProvider<Entity>... luminances) {
			this.dry.addAll(List.of(luminances));
			return this;
		}

		/// Adds the given luminance values to use in the case the entity is dry.
		///
		/// @param luminances the luminance values if the entity is dry
		/// @return `this`
		@Contract("_ -> this")
		public Builder dry(List<LuminanceProvider<Entity>> luminances) {
			this.dry.addAll(luminances);
			return this;
		}

		/// Adds the given luminance values to use in the case the entity is wet.
		///
		/// @param luminances the luminance values if the entity is wet
		/// @return `this`
		@SafeVarargs
		@Contract("_ -> this")
		public final Builder wet(LuminanceProvider<Entity>... luminances) {
			this.wet.addAll(List.of(luminances));
			return this;
		}

		/// Adds the given luminance values to use in the case the entity is wet.
		///
		/// @param luminances the luminance values if the entity is wet
		/// @return `this`
		@Contract("_ -> this")
		public Builder wet(List<LuminanceProvider<Entity>> luminances) {
			this.wet.addAll(luminances);
			return this;
		}

		/// Builds the resulting [WetSensitiveEntityLuminance].
		///
		/// @return the resulting [WetSensitiveEntityLuminance]
		public WetSensitiveEntityLuminance build() {
			return new WetSensitiveEntityLuminance(new EntityListLuminanceProvider(this.dry), new EntityListLuminanceProvider(this.wet));
		}
	}
}
