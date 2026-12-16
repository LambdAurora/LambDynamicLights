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
import dev.lambdaurora.lambdynlights.api.luminance.ListLuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/// Provides a luminance from a given list of luminance providers.
///
/// @param values the luminance providers
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record ItemListLuminanceProvider(List<LuminanceProvider<ItemStack>> values) implements ListLuminanceProvider<ItemStack> {
	public static final MapCodec<ItemListLuminanceProvider> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
					ItemLuminanceProviders.CODEC.listOf().fieldOf("values").forGetter(ItemListLuminanceProvider::values)
			).apply(instance, ItemListLuminanceProvider::new)
	);

	public ItemListLuminanceProvider {
		values = List.copyOf(values);
	}

	@Override
	public MapCodec<? extends LuminanceProvider<ItemStack>> type() {
		return CODEC;
	}
}
