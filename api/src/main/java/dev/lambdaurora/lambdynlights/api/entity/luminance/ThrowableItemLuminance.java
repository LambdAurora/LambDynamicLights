/*
 * Copyright © 2025 LambdAurora <email@lambdaurora.dev>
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
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import org.jetbrains.annotations.Range;

/// Provides the luminance value derived from the item of a throwable item projectile.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 4.0.2
public final class ThrowableItemLuminance implements LuminanceProvider<Entity> {
	public static final ThrowableItemLuminance INSTANCE = new ThrowableItemLuminance();
	public static final MapCodec<ThrowableItemLuminance> CODEC = MapCodec.unit(INSTANCE);

	private ThrowableItemLuminance() {}

	@Override
	public MapCodec<ThrowableItemLuminance> type() {
		return CODEC;
	}

	@Override
	public @Range(from = 0, to = 15) int getLuminance(Context<Entity> context) {
		if (context.source() instanceof ThrowableItemProjectile tip) {
			return context.itemLightSourceManager().getLuminance(context.forItem(tip.getItem()));
		}

		return 0;
	}
}
