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
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jspecify.annotations.Nullable;

/// Represents the dynamic light at feet debug entry.
///
/// @author LambdAurora
/// @version 4.14.0
/// @since 4.14.0
@Environment(EnvType.CLIENT)
public final class DynamicLightAtFeetDebugEntry implements DebugScreenEntry {
	@Override
	public void display(DebugScreenDisplayer displayer, @Nullable Level serverOrClientLevel, @Nullable LevelChunk clientChunk, @Nullable LevelChunk serverChunk) {
		var player = Minecraft.getInstance().player;

		if (player != null) {
			displayer.addFactToGroup(LambDynLightsDebugEntries.DEBUG_GROUP, "Dynamic Light At Feet",
					debugFact -> debugFact.formattedValue("%.3f", LambDynLights.get().engine.getDynamicLightLevel(player.blockPosition()))
			);
		}
	}
}
