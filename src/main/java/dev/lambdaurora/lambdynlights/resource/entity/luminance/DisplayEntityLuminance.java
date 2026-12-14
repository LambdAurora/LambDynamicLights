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
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lambdaurora.lambdynlights.api.entity.luminance.EntityLuminanceProviders;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Range;

/// Provides the luminance value of a display entity.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 4.0.0
public record DisplayEntityLuminance(LuminanceProvider<Entity> luminance) implements LuminanceProvider<Entity> {
	public static final MapCodec<DisplayEntityLuminance> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
					EntityLuminanceProviders.CODEC
							.fieldOf("luminance")
							.forGetter(DisplayEntityLuminance::luminance)
			).apply(instance, DisplayEntityLuminance::new)
	);

	@Override
	public MapCodec<DisplayEntityLuminance> type() {
		return CODEC;
	}

	@Override
	public @Range(from = 0, to = 15) int getLuminance(Context<Entity> context) {
		if (context.source() instanceof Display display && display.getPackedBrightnessOverride() == -1) {
			return this.luminance.getLuminance(context);
		}

		return 0;
	}

	/// Provides the luminance value of a block display entity.
	public static final class BlockDisplayLuminance implements LuminanceProvider<Entity> {
		public static final BlockDisplayLuminance INSTANCE = new BlockDisplayLuminance();
		public static final MapCodec<BlockDisplayLuminance> CODEC = MapCodec.unit(INSTANCE);

		private BlockDisplayLuminance() {}

		@Override
		public MapCodec<BlockDisplayLuminance> type() {
			return CODEC;
		}

		@Override
		public @Range(from = 0, to = 15) int getLuminance(Context<Entity> context) {
			if (context.source() instanceof Display.BlockDisplay display)
				return display.getBlockState().getLightEmission();
			return 0;
		}
	}

	/// Provides the luminance value of an item display entity.
	public static final class ItemDisplayLuminance implements LuminanceProvider<Entity> {
		public static final ItemDisplayLuminance INSTANCE = new ItemDisplayLuminance();
		public static final MapCodec<ItemDisplayLuminance> CODEC = MapCodec.unit(INSTANCE);

		private ItemDisplayLuminance() {}

		@Override
		public MapCodec<ItemDisplayLuminance> type() {
			return CODEC;
		}

		@Override
		public @Range(from = 0, to = 15) int getLuminance(Context<Entity> context) {
			if (context instanceof Display.ItemDisplay display)
				return context.itemLightSourceManager().getLuminance(context.forItem(display.getItemStack()));
			return 0;
		}
	}
}
