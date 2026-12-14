/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.entity.luminance;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.cubemob.AbstractCubeMob;
import org.jetbrains.annotations.Range;

/// Provides a luminance value depending on the squish of a cube mob entity.
///
/// @param lowSquishLuminance the luminance to provide under the given squish threshold
/// @param highSquishLuminance the luminance to provide above the given squish threshold
/// @param threshold the squish threshold
/// @author LambdAurora
/// @version 5.0.0
/// @since 4.11.0
public record CubeMobSquishLuminance(
		LuminanceProvider<Entity> lowSquishLuminance,
		LuminanceProvider<Entity> highSquishLuminance,
		float threshold
) implements LuminanceProvider<Entity> {
	public static final MapCodec<CubeMobSquishLuminance> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
					EntityLuminanceProviders.CODEC.fieldOf("low").forGetter(CubeMobSquishLuminance::lowSquishLuminance),
					EntityLuminanceProviders.CODEC.fieldOf("high").forGetter(CubeMobSquishLuminance::highSquishLuminance),
					Codec.FLOAT.fieldOf("threshold").forGetter(CubeMobSquishLuminance::threshold)
			).apply(instance, CubeMobSquishLuminance::new)
	);

	@Override
	public MapCodec<CubeMobSquishLuminance> type() {
		return CODEC;
	}

	@Override
	public @Range(from = 0, to = 15) int getLuminance(Context<Entity> context) {
		if (context.source() instanceof AbstractCubeMob slime) {
			if (slime.squish > threshold) return this.highSquishLuminance.getLuminance(context);
			else return this.lowSquishLuminance.getLuminance(context);
		}

		return 0;
	}
}
