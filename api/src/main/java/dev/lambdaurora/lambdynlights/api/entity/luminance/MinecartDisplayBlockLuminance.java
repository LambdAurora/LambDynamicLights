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
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import org.jetbrains.annotations.Range;

/// Provides the luminance value from a Minecart's display block.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 4.0.0
public final class MinecartDisplayBlockLuminance implements LuminanceProvider<Entity> {
	public static final MinecartDisplayBlockLuminance INSTANCE = new MinecartDisplayBlockLuminance();
	public static final MapCodec<MinecartDisplayBlockLuminance> CODEC = MapCodec.unit(INSTANCE);

	private MinecartDisplayBlockLuminance() {}

	@Override
	public MapCodec<MinecartDisplayBlockLuminance> type() {
		return CODEC;
	}

	@Override
	public @Range(from = 0, to = 15) int getLuminance(Context<Entity> context) {
		if (context.source() instanceof AbstractMinecart minecart) {
			return minecart.getDisplayBlockState().getLightEmission();
		}

		return 0;
	}
}
