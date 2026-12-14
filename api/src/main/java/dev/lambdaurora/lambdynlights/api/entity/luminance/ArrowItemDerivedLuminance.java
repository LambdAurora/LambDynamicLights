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
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import org.jetbrains.annotations.Range;

/// Provides the luminance value derived from the item of an arrow projectile.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 4.0.0
public final class ArrowItemDerivedLuminance implements LuminanceProvider<Entity> {
	public static final ArrowItemDerivedLuminance INSTANCE = new ArrowItemDerivedLuminance();
	public static final MapCodec<ArrowItemDerivedLuminance> CODEC = MapCodec.unit(INSTANCE);

	private ArrowItemDerivedLuminance() {}

	@Override
	public MapCodec<ArrowItemDerivedLuminance> type() {
		return CODEC;
	}

	@Override
	public @Range(from = 0, to = 15) int getLuminance(Context<Entity> context) {
		if (context.source() instanceof AbstractArrow arrow) {
			return context.itemLightSourceManager().getLuminance(context.forItem(arrow.getPickupItemStackOrigin()));
		}

		return 0;
	}
}
