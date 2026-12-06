//? if fabric {

package dev.tr7zw.exordium;

import dev.tr7zw.exordium.update.UpdateChecker;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;

public class ExordiumMod extends ExordiumModBase implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        super.onInitialize();
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> UpdateChecker.check());
    }

}
//? }
