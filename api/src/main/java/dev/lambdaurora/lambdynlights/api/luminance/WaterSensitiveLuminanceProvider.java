/*
 * Copyright © 2024 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.luminance;

import org.jetbrains.annotations.Range;

/// Provides a conditional luminance value depending on whether the source is in or out of water.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public interface WaterSensitiveLuminanceProvider<T> extends LuminanceProvider<T> {
	/// {@return the luminance value if the source is out of water}
	LuminanceProvider<T> outOfWater();

	/// {@return the luminance value if the source is in water}
	LuminanceProvider<T> inWater();

	@Override
	default @Range(from = 0, to = 15) int getLuminance(Context<T> context) {
		boolean submergedInWater = context.isUnderWater();

		if (submergedInWater) {
			return this.inWater().getLuminance(context);
		} else {
			return this.outOfWater().getLuminance(context);
		}
	}
}
