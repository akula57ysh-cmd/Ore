package com.example.orelighting;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.block.Block;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class OreLightingMod implements ClientModInitializer {
	public static volatile boolean enabled = false;

	private static final Map<Block, Boolean> CACHE = new ConcurrentHashMap<>();
	private static KeyBinding toggleKey;

	@Override
	public void onInitializeClient() {
		toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.orelighting.toggle",
				InputUtil.Type.KEYSYM,
				GLFW.GLFW_KEY_X,
				"category.orelighting"
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (toggleKey.wasPressed()) {
				enabled = !enabled;
				client.chunkCullingEnabled = !enabled;
				if (client.worldRenderer != null) {
					client.worldRenderer.reload();
				}
				if (client.player != null) {
					if (enabled) {
						client.player.addStatusEffect(new StatusEffectInstance(
								StatusEffects.NIGHT_VISION, 1_000_000, 0, false, false, false));
					} else {
						client.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
					}
					client.player.sendMessage(
							Text.literal("Ore Lighting: " + (enabled ? "ON" : "OFF")), true);
				}
			}
		});
	}

	public static boolean isTarget(Block block) {
		return CACHE.computeIfAbsent(block, b -> {
			String path = Registries.BLOCK.getId(b).getPath();
			return path.endsWith("_ore")
					|| path.equals("ancient_debris")
					|| path.equals("lava")
					|| path.equals("spawner")
					|| path.equals("chest");
		});
	}
}
