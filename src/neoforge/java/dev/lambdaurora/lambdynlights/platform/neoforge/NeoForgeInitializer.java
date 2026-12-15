/*
 * Copyright © 2025 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.platform.neoforge;

import dev.lambdaurora.lambdynlights.LambDynLightsConstants;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.AddClientReloadListenersEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.event.AddPackFindersEvent;

@Mod(value = LambDynLightsConstants.NAMESPACE, dist = Dist.CLIENT)
public class NeoForgeInitializer {
	public NeoForgeInitializer(ModContainer nativeContainer, IEventBus modBus) {
		nativeContainer.registerExtensionPoint(IConfigScreenFactory.class, NeoForgeConfigScreenProvider.INSTANCE);

		modBus.addListener(AddClientReloadListenersEvent.class, event -> {
			for (var entry : NeoForgePlatform.INSTANCE.reloaders) {
				event.addListener(entry.id(), entry.reloader());

				for (var dependency : entry.dependencies()) {
					event.addDependency(dependency, entry.id());
				}
			}
		});

		modBus.addListener(AddPackFindersEvent.class, event -> {
			for (var pack : NeoForgePlatform.INSTANCE.builtinPacks) {
				event.addPackFinders(
						pack.id().withPrefix("resourcepacks/"),
						PackType.CLIENT_RESOURCES,
						pack.displayName(),
						PackSource.BUILT_IN,
						false,
						Pack.Position.TOP
				);
			}
		});
	}
}
