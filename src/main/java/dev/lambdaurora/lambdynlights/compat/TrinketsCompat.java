/*
 * Copyright © 2024 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.compat;

import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import eu.pb4.trinkets.api.TrinketsApi;
import net.minecraft.world.entity.LivingEntity;

/// Represents the Trinkets compatibility layer.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 3.1.4
final class TrinketsCompat implements CompatLayer {
	@Override
	public int getLivingEntityLuminanceFromItems(LuminanceProvider.Context<LivingEntity> context) {
		int luminance = 0;
		var component = TrinketsApi.getAttachment(context.source());

		for (var equipped : component.allEquipped(false)) {
			luminance = Math.max(luminance, context.itemLightSourceManager().getLuminance(context.forItem(equipped.get())));

			if (luminance >= 15) {
				break;
			}
		}

		return luminance;
	}
}
