package eu.hmlabs.mods.attributepvphelperreforged;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import eu.hmlabs.mods.attributepvphelperreforged.handler.CombatAssistant;

public class ExampleModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			CombatAssistant.tick((Minecraft) (Object) client);
		});
	}
}