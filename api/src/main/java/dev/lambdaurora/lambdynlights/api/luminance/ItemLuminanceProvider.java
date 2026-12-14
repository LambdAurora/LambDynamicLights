/*
 * Copyright © 2024 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.luminance;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Range;

/// Provides the luminance value of a given item.
///
/// @param item the item to derive the luminance value from
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record ItemLuminanceProvider<T>(ItemStack item) implements LuminanceProvider<T> {
	private static final MapCodec<ItemLuminanceProvider<?>> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
					ItemStack.CODEC.fieldOf("item").forGetter(ItemLuminanceProvider::item)
			).apply(instance, ItemLuminanceProvider::new)
	);

	@SuppressWarnings("unchecked")
	public static <T> MapCodec<ItemLuminanceProvider<T>> codec() {
		return (MapCodec<ItemLuminanceProvider<T>>) (Object) CODEC;
	}

	@Override
	public MapCodec<ItemLuminanceProvider<T>> type() {
		return codec();
	}

	@Override
	public @Range(from = 0, to = 15) int getLuminance(Context<T> context) {
		return context.itemLightSourceManager().getLuminance(context.forItem(this.item));
	}
}
