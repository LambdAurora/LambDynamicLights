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
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import org.jetbrains.annotations.Range;

/// Provides the luminance value derived from a falling block's luminance.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 4.0.0
public final class FallingBlockLuminance implements LuminanceProvider<Entity> {
	public static final FallingBlockLuminance INSTANCE = new FallingBlockLuminance();
	public static final MapCodec<FallingBlockLuminance> CODEC = MapCodec.unit(INSTANCE);

	private FallingBlockLuminance() {}

	@Override
	public MapCodec<FallingBlockLuminance> type() {
		return CODEC;
	}

	@Override
	public @Range(from = 0, to = 15) int getLuminance(Context<Entity> context) {
		if (context.source() instanceof FallingBlockEntity fallingBlock) {
			return fallingBlock.getBlockState().getLightEmission();
		}

		return 0;
	}
}
