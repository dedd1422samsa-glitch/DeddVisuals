package com.example.client

import com.example.client.gui.ClickGuiScreen
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
import net.minecraft.client.option.KeyBinding
import net.minecraft.client.util.InputUtil
import org.lwjgl.glfw.GLFW
import org.slf4j.LoggerFactory

object DeddVisualsClient : ClientModInitializer {

    const val MOD_ID = "deddvisuals"
    val LOGGER = LoggerFactory.getLogger(MOD_ID)

    private lateinit var openGuiKey: KeyBinding

    override fun onInitializeClient() {
        LOGGER.info("[DeddVisuals] Initializing client...")

        openGuiKey = KeyBindingHelper.registerKeyBinding(
            KeyBinding(
                "key.deddvisuals.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.deddvisuals"
            )
        )

        ClientTickEvents.END_CLIENT_TICK.register { client ->
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(ClickGuiScreen())
                }
            }
        }

        LOGGER.info("[DeddVisuals] Ready.")
    }
}
