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
import net.minecraft.world.entity.decoration.ItemFrame;
import org.jetbrains.annotations.Range;

/// Provides the luminance value of an item frame.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 4.0.0
public final class ItemFrameLuminance implements LuminanceProvider<Entity> {
	public static final ItemFrameLuminance INSTANCE = new ItemFrameLuminance();
	public static final MapCodec<ItemFrameLuminance> CODEC = MapCodec.unit(INSTANCE);

	private ItemFrameLuminance() {}

	@Override
	public MapCodec<ItemFrameLuminance> type() {
		return CODEC;
	}

	@Override
	public @Range(from = 0, to = 15) int getLuminance(Context<Entity> context) {
		if (context.source() instanceof ItemFrame itemFrame) {
			return context.itemLightSourceManager().getLuminance(context.forItem(itemFrame.getItem()));
		}

		return 0;
	}
}
