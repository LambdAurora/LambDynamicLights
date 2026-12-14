/*
 * Copyright © 2024 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.entity.luminance;

import com.mojang.serialization.MapCodec;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import org.jetbrains.annotations.Range;

/// Provides the luminance value of an item entity.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 4.0.0
public final class ItemEntityLuminance implements LuminanceProvider<Entity> {
	public static final ItemEntityLuminance INSTANCE = new ItemEntityLuminance();
	public static final MapCodec<ItemEntityLuminance> CODEC = MapCodec.unit(INSTANCE);

	private ItemEntityLuminance() {}

	@Override
	public MapCodec<ItemEntityLuminance> type() {
		return CODEC;
	}

	@Override
	public @Range(from = 0, to = 15) int getLuminance(Context<Entity> context) {
		if (context.source() instanceof ItemEntity itemEntity) {
			return context.itemLightSourceManager().getLuminance(context.forItem(itemEntity.getItem()));
		}

		return 0;
	}
}
