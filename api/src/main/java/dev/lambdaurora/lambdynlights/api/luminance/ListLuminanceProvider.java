/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.luminance;

import java.util.List;

/// Provides a luminance from a given list of luminance providers.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public interface ListLuminanceProvider<T> extends LuminanceProvider<T> {
	/// {@return the luminance providers}
	List<? extends LuminanceProvider<T>> values();

	@Override
	default int getLuminance(Context<T> context) {
		int luminance = 0;

		for (var luminanceSource : this.values()) {
			int value = luminanceSource.getLuminance(context);

			if (value > luminance) {
				luminance = value;
			}
		}

		return luminance;
	}
}
