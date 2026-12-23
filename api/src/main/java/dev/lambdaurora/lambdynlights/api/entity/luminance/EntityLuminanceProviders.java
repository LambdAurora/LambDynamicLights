/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of LambDynamicLights.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.lambdynlights.api.entity.luminance;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import dev.lambdaurora.lambdynlights.api.luminance.LuminanceProvider;
import dev.lambdaurora.lambdynlights.api.luminance.ValueLuminanceProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

import java.util.List;
import java.util.function.Function;

/// Handles registration and codec dispatch of entity luminance providers.
///
/// @author LambdAurora
/// @version 5.0.0
/// @since 5.0.0
public final class EntityLuminanceProviders {
	public static final LuminanceProvider.Registry<Entity> REGISTRY = new LuminanceProvider.Registry<>();

	static final Codec<LuminanceProvider<Entity>> UNIT_CODEC = Codec.withAlternative(
			REGISTRY.codec().dispatch(LuminanceProvider::type, Function.identity()),
			ValueLuminanceProvider.<Entity>directCodec()
	);
	/// Represents the Codec of an entity luminance provider.
	public static final Codec<LuminanceProvider<Entity>> CODEC = Codec.withAlternative(
			UNIT_CODEC,
			UNIT_CODEC.listOf().xmap(EntityListLuminanceProvider::new, List::of)
	);

	static {
		register("values", EntityListLuminanceProvider.CODEC);
		register("multiply", MultiplyEntityLuminanceProvider.CODEC);
		register("water_sensitive", WaterSensitiveEntityLuminance.CODEC);
		register("wet_sensitive", WetSensitiveEntityLuminance.CODEC);
		register("set_water_state", SetWaterStateEntityLuminanceProvider.CODEC);
		register("data_components_matchers", MatchingDataComponentEntityLuminanceProvider.CODEC);

		register("arrow/derived_from_self_item", ArrowItemDerivedLuminance.CODEC);
		register("cube_mob_squish", CubeMobSquishLuminance.CODEC);
		register("enderman", EndermanLuminance.CODEC);
		register("falling_block", FallingBlockLuminance.CODEC);
		register("glow_squid", GlowSquidLuminance.CODEC);
		register("item_entity", ItemEntityLuminance.CODEC);
		register("item_frame", ItemFrameLuminance.CODEC);
		register("minecart/display_block", MinecartDisplayBlockLuminance.CODEC);
		register("projectile/throwable_item", ThrowableItemLuminance.CODEC);
	}

	private static <P extends LuminanceProvider<Entity>> void register(String name, MapCodec<P> codec) {
		REGISTRY.register(Identifier.fromNamespaceAndPath("lambdynlights", name), codec);
	}
}
