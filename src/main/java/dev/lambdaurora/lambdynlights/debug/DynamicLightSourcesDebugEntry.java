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
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jspecify.annotations.Nullable;

/// Represents the dynamic light sources debug entry.
///
/// @author LambdAurora
/// @version 4.14.0
/// @since 4.14.0
@Environment(EnvType.CLIENT)
public final class DynamicLightSourcesDebugEntry implements DebugScreenEntry {
	@Override
	public void display(DebugScreenDisplayer displayer, @Nullable Level serverOrClientLevel, @Nullable LevelChunk clientChunk, @Nullable LevelChunk serverChunk) {
		var mod = LambDynLights.get();

		int sourceUpdatedLastTick = 0;

		if (mod.chunkRebuildScheduler() != null) {
			sourceUpdatedLastTick = mod.chunkRebuildScheduler().getSourceUpdatedLastTick();
		}

		var builder = new StringBuilder();
		builder.append(mod.getLightSourcesCount())
				.append(" (Occupying ")
				.append(mod.engine.getLastEntryCount())
				.append('/')
				.append(mod.engine.getSize())
				.append(" ; Updated: ")
				.append(sourceUpdatedLastTick);

		if (!mod.config.getDynamicLightsMode().isEnabled()) {
			builder.append(" ; ");
			builder.append(ChatFormatting.RED);
			builder.append("Disabled");
			builder.append(ChatFormatting.RESET);
		}

		builder.append(')');
		displayer.addFactToGroup(LambDynLightsDebugEntries.DEBUG_GROUP, "Dynamic Light Sources", debugFact -> debugFact.text(builder.toString()));
	}
}
