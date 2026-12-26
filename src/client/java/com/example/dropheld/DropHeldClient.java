package com.example.dropheld;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;

public class DropHeldClient implements ClientModInitializer {
	// Klawisz X. Nazwa tłumaczenia jest w assets/dropheld/lang/*.json
	private static final KeyMapping DROP_HELD_KEY = new KeyMapping(
			"key.dropheld.drop_held",
			InputConstants.Type.KEYSYM,
			InputConstants.KEY_X,
			KeyMapping.Category.MISC
	);

	@Override
	public void onInitializeClient() {
		KeyBindingHelper.registerKeyBinding(DROP_HELD_KEY);

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (DROP_HELD_KEY.consumeClick()) {
				if (client.player != null) {
					// true = wyrzuć cały stos z ręki (tak jak Ctrl+Q w grze)
					client.player.drop(true);
				}
			}
		});
	}
}
