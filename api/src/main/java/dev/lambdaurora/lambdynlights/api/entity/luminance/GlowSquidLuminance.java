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
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.squid.GlowSquid;
import org.jetbrains.annotations.Range;

/// Provides the luminance value of a glow squid.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 4.1.0
public final class GlowSquidLuminance implements LuminanceProvider<Entity> {
	public static final GlowSquidLuminance INSTANCE = new GlowSquidLuminance();
	public static final MapCodec<GlowSquidLuminance> CODEC = MapCodec.unit(INSTANCE);

	private GlowSquidLuminance() {}

	@Override
	public MapCodec<GlowSquidLuminance> type() {
		return CODEC;
	}

	@Override
	public @Range(from = 0, to = 15) int getLuminance(Context<Entity> context) {
		if (context.source() instanceof GlowSquid glowSquid) {
			return (int) Mth.clampedLerp(0.f, 12.f, 1.f - glowSquid.getDarkTicksRemaining() / 10.f);
		}

		return 0;
	}
}
