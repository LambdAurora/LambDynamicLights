/*
 * Copyright © 2024 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.luminance;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import org.jetbrains.annotations.Range;

import java.util.function.BiFunction;

/// Provides a conditional luminance value depending on whether the source is in or out of water.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public interface WaterSensitiveLuminanceProvider<T> extends LuminanceProvider<T> {
	static <T, L extends WaterSensitiveLuminanceProvider<T>> MapCodec<L> makeCodec(
			Codec<LuminanceProvider<T>> luminanceProviderCodec,
			BiFunction<LuminanceProvider<T>, LuminanceProvider<T>, L> factory
	) {
		return RecordCodecBuilder.mapCodec(
				instance -> instance.group(
						luminanceProviderCodec
								.optionalFieldOf("out_of_water", new ValueLuminanceProvider<>(0))
								.forGetter(WaterSensitiveLuminanceProvider::outOfWater),
						luminanceProviderCodec
								.optionalFieldOf("in_water", new ValueLuminanceProvider<>(0))
								.forGetter(WaterSensitiveLuminanceProvider::inWater)
				).apply(instance, factory)
		);
	}

	/// {@return the luminance value if the source is out of water}
	LuminanceProvider<T> outOfWater();

	/// {@return the luminance value if the source is in water}
	LuminanceProvider<T> inWater();

	@Override
	default @Range(from = 0, to = 15) int getLuminance(Context<T> context) {
		boolean submergedInWater = context.isUnderWater();

		if (submergedInWater) {
			return this.inWater().getLuminance(context);
		} else {
			return this.outOfWater().getLuminance(context);
		}
	}
}
