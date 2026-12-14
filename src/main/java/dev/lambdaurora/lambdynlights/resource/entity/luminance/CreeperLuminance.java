/*
 * Copyright © 2024 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.resource.entity.luminance;

import com.mojang.serialization.MapCodec;
import dev.lambdaurora.lambdynlights.LambDynLights;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Creeper;
import org.jetbrains.annotations.Range;

/// Provides the luminance value of a creeper.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 4.0.0
public final class CreeperLuminance implements LuminanceProvider<Entity> {
	public static final CreeperLuminance INSTANCE = new CreeperLuminance();
	public static final MapCodec<CreeperLuminance> CODEC = MapCodec.unit(INSTANCE);

	private CreeperLuminance() {}

	@Override
	public MapCodec<CreeperLuminance> type() {
		return CODEC;
	}

	@Override
	public @Range(from = 0, to = 15) int getLuminance(Context<Entity> context) {
		int luminance = 0;

		if (context.source() instanceof Creeper creeper) {
			if (creeper.getSwelling(0.f) > 0.001) {
				luminance = switch (LambDynLights.get().config.getCreeperLightingMode()) {
					case OFF -> 0;
					case SIMPLE -> 10;
					case FANCY -> (int) (creeper.getSwelling(0.f) * 10.0);
				};
			}
		}

		return luminance;
	}
}
