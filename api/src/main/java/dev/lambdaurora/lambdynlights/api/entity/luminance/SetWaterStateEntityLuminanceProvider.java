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
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.SetWaterStateLuminanceProvider;
import net.minecraft.world.entity.Entity;

/// Provides the value of a given entity luminance provider with a water state override.
///
/// @param value the luminance provider to use with the overridden water state
/// @param state the water state to override with
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record SetWaterStateEntityLuminanceProvider(
		LuminanceProvider<Entity> value,
		State state
) implements SetWaterStateLuminanceProvider<Entity> {
	public static final MapCodec<SetWaterStateEntityLuminanceProvider> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
					EntityLuminanceProviders.CODEC.fieldOf("value").forGetter(SetWaterStateEntityLuminanceProvider::value),
					State.CODEC.fieldOf("state").forGetter(SetWaterStateEntityLuminanceProvider::state)
			).apply(instance, SetWaterStateEntityLuminanceProvider::new)
	);

	@Override
	public MapCodec<SetWaterStateEntityLuminanceProvider> type() {
		return CODEC;
	}
}
