/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.debug;

import dev.lambdaurora.lambdynlights.LambDynLights;
import dev.lambdaurora.lambdynlights.LambDynLightsConstants;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.debug.DebugGroup;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;

/// Represents the LambDynamicLights debug entries.
///
/// @author LambdAurora
/// @version 4.14.0
/// @since 4.14.0
@Environment(EnvType.CLIENT)
public final class LambDynLightsDebugEntries {
	public static final DebugGroup DEBUG_GROUP = DebugGroup.Builder.titled(
					Component.literal(LambDynLightsConstants.MOD_CONTAINER.getName()).withStyle(ChatFormatting.LIGHT_PURPLE)
			)
			.withAccentColor(TextColor.LIGHT_PURPLE.getValue())
			.build();

	public static void bootstrap(WritableRegistry<DebugScreenEntry> registry) {
		Registry.register(registry, LambDynLights.id("dynamic_light_sources"), new DynamicLightSourcesDebugEntry());
		Registry.register(registry, LambDynLights.id("spatial_lookup"), new SpatialLookupDebugEntry());
		Registry.register(registry, LambDynLights.id("chunk_rebuild_scheduler"), new ChunkRebuildSchedulerDebugEntry());
		Registry.register(registry, LambDynLights.id("dynamic_light_at_feet"), new DynamicLightAtFeetDebugEntry());
	}
}
