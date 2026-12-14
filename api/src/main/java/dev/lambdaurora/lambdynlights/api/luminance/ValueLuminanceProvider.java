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
import net.minecraft.util.Brightness;

/// Provides a direct luminance value.
///
/// @param luminance the luminance value
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record ValueLuminanceProvider<T>(int luminance) implements LuminanceProvider<T> {
	private static final Codec<ValueLuminanceProvider<?>> DIRECT_CODEC = Brightness.LIGHT_VALUE_CODEC.xmap(
			ValueLuminanceProvider::new,
			ValueLuminanceProvider::luminance
	);
	private static final MapCodec<ValueLuminanceProvider<?>> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
					Brightness.LIGHT_VALUE_CODEC.fieldOf("value").forGetter(ValueLuminanceProvider::luminance)
			).apply(instance, ValueLuminanceProvider::new)
	);

	@SuppressWarnings("unchecked")
	public static <T> Codec<ValueLuminanceProvider<T>> directCodec() {
		return (Codec<ValueLuminanceProvider<T>>) (Object) DIRECT_CODEC;
	}

	@SuppressWarnings("unchecked")
	public static <T> MapCodec<ValueLuminanceProvider<T>> codec() {
		return (MapCodec<ValueLuminanceProvider<T>>) (Object) CODEC;
	}

	@Override
	public MapCodec<? extends LuminanceProvider<T>> type() {
		return codec();
	}

	@Override
	public int getLuminance(Context<T> context) {
		return this.luminance;
	}
}
