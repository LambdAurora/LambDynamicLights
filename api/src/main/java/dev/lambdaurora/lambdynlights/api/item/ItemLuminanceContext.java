/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.item;

import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.world.item.ItemStack;

/// Represents the luminance context for items.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public record ItemLuminanceContext(
		ItemStack source,
		boolean isUnderWater,
		boolean isWet,
		ItemLightSourceManager itemLightSourceManager
) implements LuminanceProvider.Context<ItemStack> {
	@Override
	public DataComponentGetter dataComponentView() {
		return this.source;
	}
}
