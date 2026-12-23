/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.item.luminance;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.ValueLuminanceProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.function.Function;

/// Handles registration and codec dispatch of item luminance providers.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public final class ItemLuminanceProviders {
	public static final LuminanceProvider.Registry<ItemStack> REGISTRY = new LuminanceProvider.Registry<>();

	static final Codec<LuminanceProvider<ItemStack>> UNIT_CODEC = Codec.withAlternative(
			REGISTRY.codec().dispatch(LuminanceProvider::type, Function.identity()),
			ValueLuminanceProvider.<ItemStack>directCodec()
	);
	/// Represents the Codec of an item luminance provider.
	public static final Codec<LuminanceProvider<ItemStack>> CODEC = Codec.withAlternative(
			UNIT_CODEC,
			UNIT_CODEC.listOf().xmap(ItemListLuminanceProvider::new, List::of)
	);

	static {
		register("values", ItemListLuminanceProvider.CODEC);
		register("multiply", MultiplyItemLuminanceProvider.CODEC);
		register("water_sensitive", WaterSensitiveItemLuminanceProvider.CODEC);
		register("wet_sensitive", WetSensitiveItemLuminanceProvider.CODEC);
		register("set_water_state", SetWaterStateItemLuminanceProvider.CODEC);
		register("data_components_matchers", MatchingDataComponentItemLuminanceProvider.CODEC);

		register("block_self", BlockSelfItemLuminanceProvider.CODEC);
	}

	private static void register(String name, MapCodec<? extends LuminanceProvider<ItemStack>> codec) {
		REGISTRY.register(Identifier.fromNamespaceAndPath("lambdynlights", name), codec);
	}
}
