/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.luminance;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockState;

/// Provides the luminance value emitted by the given block state.
///
/// @param state the block state to get the luminance value from
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record BlockLuminanceProvider<T>(BlockState state) implements LuminanceProvider<T> {
	private static final MapCodec<BlockLuminanceProvider<?>> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
					BlockState.CODEC.fieldOf("state").forGetter(BlockLuminanceProvider::state)
			).apply(instance, BlockLuminanceProvider::new)
	);

	@SuppressWarnings("unchecked")
	public static <T> MapCodec<BlockLuminanceProvider<T>> codec() {
		return (MapCodec<BlockLuminanceProvider<T>>) (Object) CODEC;
	}

	@Override
	public MapCodec<? extends LuminanceProvider<T>> type() {
		return codec();
	}

	@Override
	public int getLuminance(Context<T> context) {
		return this.state().getLightEmission();
	}
}
