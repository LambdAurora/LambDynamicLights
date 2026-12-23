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

/// Provides a conditional luminance value depending on whether the source is wet or dry.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public interface WetSensitiveLuminanceProvider<T> extends LuminanceProvider<T> {
	static <T, L extends WetSensitiveLuminanceProvider<T>> MapCodec<L> makeCodec(
			Codec<LuminanceProvider<T>> luminanceProviderCodec,
			BiFunction<LuminanceProvider<T>, LuminanceProvider<T>, L> factory
	) {
		return RecordCodecBuilder.mapCodec(
				instance -> instance.group(
						luminanceProviderCodec
								.optionalFieldOf("dry", new ValueLuminanceProvider<>(0))
								.forGetter(WetSensitiveLuminanceProvider::dry),
						luminanceProviderCodec
								.optionalFieldOf("wet", new ValueLuminanceProvider<>(0))
								.forGetter(WetSensitiveLuminanceProvider::wet)
				).apply(instance, factory)
		);
	}

	/// {@return the luminance value if the source is dry}
	LuminanceProvider<T> dry();

	/// {@return the luminance value if the source is wet}
	LuminanceProvider<T> wet();

	@Override
	default @Range(from = 0, to = 15) int getLuminance(Context<T> context) {
		if (context.isWet()) {
			return this.wet().getLuminance(context);
		} else {
			return this.dry().getLuminance(context);
		}
	}
}
