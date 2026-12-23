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
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.MultiplyLuminanceProvider;
import net.minecraft.world.item.ItemStack;

/// Provides the value of a given luminance provider multiplied with a given factor.
///
/// @param value the luminance value to multiply
/// @param factor the multiplication factor
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record MultiplyItemLuminanceProvider(
		LuminanceProvider<ItemStack> value,
		float factor
) implements MultiplyLuminanceProvider<ItemStack> {
	public static final MapCodec<MultiplyItemLuminanceProvider> CODEC
			= MultiplyLuminanceProvider.makeCodec(ItemLuminanceProviders.CODEC, MultiplyItemLuminanceProvider::new);

	@Override
	public MapCodec<MultiplyItemLuminanceProvider> type() {
		return CODEC;
	}
}
