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
import dev.lambdaurora.lambdynlights.api.luminance.MatchingDataComponentLuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.ValueLuminanceProvider;
import net.minecraft.advancements.predicates.DataComponentMatchers;
import net.minecraft.world.entity.Entity;

/// Provides a luminance based on whether data components have matched a predicate.
///
/// @param predicate the data component matchers predicate
/// @param matched the luminance provider used if the data components matched
/// @param notMatched the luminance provider used if the data components did not match
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record MatchingDataComponentEntityLuminanceProvider(
		DataComponentMatchers predicate,
		LuminanceProvider<Entity> matched,
		LuminanceProvider<Entity> notMatched
) implements MatchingDataComponentLuminanceProvider<Entity> {
	public static final MapCodec<MatchingDataComponentEntityLuminanceProvider> CODEC
			= RecordCodecBuilder.mapCodec(instance -> instance.group(
			DataComponentMatchers.CODEC.fieldOf("predicate").forGetter(MatchingDataComponentEntityLuminanceProvider::predicate),
			EntityLuminanceProviders.CODEC.optionalFieldOf("matched", new ValueLuminanceProvider<>(0))
					.forGetter(MatchingDataComponentEntityLuminanceProvider::matched),
			EntityLuminanceProviders.CODEC.optionalFieldOf("not_matched", new ValueLuminanceProvider<>(0))
					.forGetter(MatchingDataComponentEntityLuminanceProvider::notMatched)
	).apply(instance, MatchingDataComponentEntityLuminanceProvider::new));

	@Override
	public MapCodec<MatchingDataComponentEntityLuminanceProvider> type() {
		return CODEC;
	}
}
