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
import net.minecraft.advancements.predicates.DataComponentMatchers;

/// Provides a luminance based on whether data components have matched a predicate.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public interface MatchingDataComponentLuminanceProvider<T> extends LuminanceProvider<T> {
	static <T, L extends MatchingDataComponentLuminanceProvider<T>> MapCodec<L> makeCodec(
			Codec<LuminanceProvider<T>> luminanceProviderCodec,
			Factory<T, L> factory
	) {
		return RecordCodecBuilder.mapCodec(
				instance -> instance.group(
						DataComponentMatchers.CODEC.fieldOf("predicate").forGetter(MatchingDataComponentLuminanceProvider::predicate),
						luminanceProviderCodec.optionalFieldOf("matched", new ValueLuminanceProvider<>(0))
								.forGetter(MatchingDataComponentLuminanceProvider::matched),
						luminanceProviderCodec.optionalFieldOf("not_matched", new ValueLuminanceProvider<>(0))
								.forGetter(MatchingDataComponentLuminanceProvider::notMatched)
				).apply(instance, factory::create)
		);
	}

	/// {@return the data component matchers predicate}
	DataComponentMatchers predicate();

	/// {@return the luminance provider used if the data components matched}
	LuminanceProvider<T> matched();

	/// {@return the luminance provider used if the data components did not match}
	LuminanceProvider<T> notMatched();

	@Override
	default int getLuminance(Context<T> context) {
		return this.predicate().test(context.dataComponentView())
				? this.matched().getLuminance(context)
				: this.notMatched().getLuminance(context);
	}

	interface Factory<T, L extends MatchingDataComponentLuminanceProvider<T>> {
		L create(DataComponentMatchers predicate, LuminanceProvider<T> matched, LuminanceProvider<T> notMatched);
	}
}
