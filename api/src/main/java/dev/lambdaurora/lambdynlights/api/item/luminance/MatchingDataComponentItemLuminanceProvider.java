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
import dev.lambdaurora.lambdynlights.api.luminance.MatchingDataComponentLuminanceProvider;
import net.minecraft.advancements.predicates.DataComponentMatchers;
import net.minecraft.world.item.ItemStack;

/// Provides a luminance based on whether data components have matched a predicate.
///
/// @param predicate the data component matchers predicate
/// @param matched the luminance provider used if the data components matched
/// @param notMatched the luminance provider used if the data components did not match
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record MatchingDataComponentItemLuminanceProvider(
		DataComponentMatchers predicate,
		LuminanceProvider<ItemStack> matched,
		LuminanceProvider<ItemStack> notMatched
) implements MatchingDataComponentLuminanceProvider<ItemStack> {
	public static final MapCodec<MatchingDataComponentItemLuminanceProvider> CODEC
			= MatchingDataComponentLuminanceProvider.makeCodec(ItemLuminanceProviders.CODEC, MatchingDataComponentItemLuminanceProvider::new);

	@Override
	public MapCodec<MatchingDataComponentItemLuminanceProvider> type() {
		return CODEC;
	}
}
