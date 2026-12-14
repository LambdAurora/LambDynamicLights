/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.entity.luminance;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lambdaurora.lambdynlights.api.luminance.ListLuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import net.minecraft.world.entity.Entity;

import java.util.List;

/// Provides a luminance from a given list of luminance providers.
///
/// @param values the luminance providers
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record EntityListLuminanceProvider(List<LuminanceProvider<Entity>> values) implements ListLuminanceProvider<Entity> {
	public static final MapCodec<EntityListLuminanceProvider> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
					EntityLuminanceProviders.UNIT_CODEC.listOf().fieldOf("values").forGetter(EntityListLuminanceProvider::values)
			).apply(instance, EntityListLuminanceProvider::new)
	);

	public EntityListLuminanceProvider {
		values = List.copyOf(values);
	}

	@Override
	public MapCodec<? extends LuminanceProvider<Entity>> type() {
		return CODEC;
	}
}
