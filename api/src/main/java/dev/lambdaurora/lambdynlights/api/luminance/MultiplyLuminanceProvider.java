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
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import org.jetbrains.annotations.Range;

import java.util.function.BiFunction;

/// Provides the value of a given luminance provider multiplied with a given factor.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public interface MultiplyLuminanceProvider<T> extends LuminanceProvider<T> {
	static <T, L extends MultiplyLuminanceProvider<T>> MapCodec<L> makeCodec(
			Codec<LuminanceProvider<T>> luminanceProviderCodec,
			BiFunction<LuminanceProvider<T>, Float, L> factory
	) {
		return RecordCodecBuilder.mapCodec(
				instance -> instance.group(
						luminanceProviderCodec
								.fieldOf("value")
								.forGetter(MultiplyLuminanceProvider::value),
						Codec.FLOAT
								.fieldOf("factor")
								.forGetter(MultiplyLuminanceProvider::factor)
				).apply(instance, factory)
		);
	}

	/// {@return the luminance value to multiply}
	LuminanceProvider<T> value();

	/// {@return the multiplication factor}
	float factor();

	@Override
	default @Range(from = 0, to = 15) int getLuminance(Context<T> context) {
		return (int) Math.clamp(this.value().getLuminance(context) * this.factor(), 0.f, 15.f);
	}
}
