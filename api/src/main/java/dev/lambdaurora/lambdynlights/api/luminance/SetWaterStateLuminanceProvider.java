/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.luminance;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Util;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.stream.Stream;

/// Provides the value of a given luminance provider with a water state override.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public interface SetWaterStateLuminanceProvider<T> extends LuminanceProvider<T> {
	static <T, L extends SetWaterStateLuminanceProvider<T>> MapCodec<L> makeCodec(
			Codec<LuminanceProvider<T>> luminanceProviderCodec,
			BiFunction<LuminanceProvider<T>, State, L> factory
	) {
		return RecordCodecBuilder.mapCodec(
				instance -> instance.group(
						luminanceProviderCodec.fieldOf("value").forGetter(SetWaterStateLuminanceProvider::value),
						State.CODEC.fieldOf("state").forGetter(SetWaterStateLuminanceProvider::state)
				).apply(instance, factory)
		);
	}

	/// {@return the luminance provider to use with the overridden water state}
	LuminanceProvider<T> value();

	/// {@return the water state to override with}
	State state();

	@Override
	default int getLuminance(Context<T> context) {
		return this.value().getLuminance(context.withWaterState(this.state().underWater, this.state().wet));
	}

	/// Represents whether the source should always be considered dry, wet, or underwater.
	enum State {
		DRY(false, false),
		WET(true, false),
		UNDERWATER(true, true);

		private static final Map<String, State> BY_NAME = Util.make(
				() -> Stream.of(values()).collect(HashMap::new, (map, type) -> map.put(type.getName(), type), HashMap::putAll)
		);
		public static final Codec<State> CODEC = Codec.stringResolver(State::getName, State::byName);

		private final String name = this.name().toLowerCase();
		private final boolean wet;
		private final boolean underWater;

		State(boolean wet, boolean underWater) {
			this.wet = wet;
			this.underWater = underWater;
		}

		/// {@return the name of this `State` value}
		public String getName() {
			return this.name;
		}

		/// {@return the `State` value from its name}
		///
		/// @param name the name of the `State` value
		public static State byName(String name) {
			return BY_NAME.get(name);
		}
	}
}
