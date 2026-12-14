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
import net.minecraft.world.entity.monster.Enderman;
import org.jetbrains.annotations.Range;

/// Provides the luminance value of an enderman.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 4.0.0
public final class EndermanLuminance implements LuminanceProvider<Entity> {
	public static final EndermanLuminance INSTANCE = new EndermanLuminance();
	public static final MapCodec<EndermanLuminance> CODEC = MapCodec.unit(INSTANCE);

	private EndermanLuminance() {}

	@Override
	public MapCodec<EndermanLuminance> type() {
		return CODEC;
	}

	@Override
	public @Range(from = 0, to = 15) int getLuminance(Context<Entity> context) {
		if (context.source() instanceof Enderman enderman && enderman.getCarriedBlock() != null) {
			return enderman.getCarriedBlock().getLightEmission();
		}

		return 0;
	}
}
