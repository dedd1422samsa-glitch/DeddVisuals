package com.example.client.module

import com.example.client.module.impl.Fullbright
import com.example.client.module.impl.Watermark

object ModuleManager {
    val modules: MutableList<Module> = mutableListOf()

    fun init() {
        modules += Fullbright
        modules += Watermark
        // сюда добавляются остальные модули
    }

    fun getByCategory(category: Category): List<Module> =
        modules.filter { it.category == category }

    fun tick() {
        modules.filter { it.enabled }.forEach { it.onTick() }
    }
}
