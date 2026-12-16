/*
 * Copyright © 2024 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lambdaurora.lambdynlights.api.item.luminance.ItemLuminanceProviders;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.ValueLuminanceProvider;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Range;

/// Represents an item light source.
///
/// @param predicate the predicate to select which items emit the given luminance
/// @param luminance the luminance to emit
/// @author LambdAurora
/// @version 5.0.0
/// @since 3.0.0
public record ItemLightSource(ItemPredicate predicate, LuminanceProvider<ItemStack> luminance) {
	public static final Codec<ItemLightSource> CODEC = RecordCodecBuilder.create(
			instance -> instance.group(
					ItemPredicate.CODEC.fieldOf("match").forGetter(ItemLightSource::predicate),
					ItemLuminanceProviders.CODEC.fieldOf("luminance").forGetter(ItemLightSource::luminance)
			).apply(instance, ItemLightSource::new)
	);

	public ItemLightSource(ItemPredicate predicate, @Range(from = 0, to = 15) int luminance) {
		this(predicate, new ValueLuminanceProvider<>(luminance));
	}

	/// Gets the luminance of the item.
	///
	/// @param context the luminance context
	/// @return the luminance value between `0` and `15`
	public @Range(from = 0, to = 15) int getLuminance(LuminanceProvider.Context<ItemStack> context) {
		if (this.predicate.test(context.source())) {
			return this.luminance.getLuminance(context);
		}

		return 0;
	}
}
