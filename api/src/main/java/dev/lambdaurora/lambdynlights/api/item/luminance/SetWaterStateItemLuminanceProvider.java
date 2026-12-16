/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.item.luminance;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.SetWaterStateLuminanceProvider;
import net.minecraft.world.item.ItemStack;

/// Provides the value of a given item luminance provider with a water state override.
///
/// @param value the luminance provider to use with the overridden water state
/// @param state the water state to override with
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record SetWaterStateItemLuminanceProvider(
		LuminanceProvider<ItemStack> value,
		State state
) implements SetWaterStateLuminanceProvider<ItemStack> {
	public static final MapCodec<SetWaterStateItemLuminanceProvider> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
					ItemLuminanceProviders.CODEC.fieldOf("value").forGetter(SetWaterStateItemLuminanceProvider::value),
					State.CODEC.fieldOf("state").forGetter(SetWaterStateItemLuminanceProvider::state)
			).apply(instance, SetWaterStateItemLuminanceProvider::new)
	);

	@Override
	public MapCodec<SetWaterStateItemLuminanceProvider> type() {
		return CODEC;
	}
}
