package com.example.client.module

abstract class Module(
    val name: String,
    val category: Category,
    var enabled: Boolean = false
) {
    open fun onEnable() {}
    open fun onDisable() {}
    open fun onTick() {}

    fun toggle() {
        enabled = !enabled
        if (enabled) onEnable() else onDisable()
    }
}

enum class Category(val displayName: String) {
    RENDER("Render"),
    HUD("HUD"),
    MISC("Misc")
}
