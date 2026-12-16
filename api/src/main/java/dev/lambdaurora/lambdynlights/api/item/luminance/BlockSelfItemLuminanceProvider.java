/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.item.luminance;

import com.mojang.serialization.MapCodec;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

/// Represents the item luminance value that's derived from the block the item represents.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public final class BlockSelfItemLuminanceProvider implements LuminanceProvider<ItemStack> {
	public static final BlockSelfItemLuminanceProvider INSTANCE = new BlockSelfItemLuminanceProvider();
	public static final MapCodec<BlockSelfItemLuminanceProvider> CODEC = MapCodec.unit(INSTANCE);

	@Override
	public MapCodec<BlockSelfItemLuminanceProvider> type() {
		return CODEC;
	}

	@Override
	public int getLuminance(Context<ItemStack> context) {
		return Block.byItem(context.source().getItem()).defaultBlockState().getLightEmission();
	}
}
