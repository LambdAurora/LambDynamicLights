/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.entity.luminance;

import com.mojang.serialization.MapCodec;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.MultiplyLuminanceProvider;
import net.minecraft.world.entity.Entity;

/// Provides the value of a given luminance provider multiplied with a given factor.
///
/// @param value the luminance value to multiply
/// @param factor the multiplication factor
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record MultiplyEntityLuminanceProvider(
		LuminanceProvider<Entity> value,
		float factor
) implements MultiplyLuminanceProvider<Entity> {
	public static final MapCodec<MultiplyEntityLuminanceProvider> CODEC
			= MultiplyLuminanceProvider.makeCodec(EntityLuminanceProviders.CODEC, MultiplyEntityLuminanceProvider::new);

	@Override
	public MapCodec<MultiplyEntityLuminanceProvider> type() {
		return CODEC;
	}
}
