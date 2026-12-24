package com.example.client.module.impl

import com.example.client.module.Category
import com.example.client.module.Module

object Watermark : Module("Watermark", Category.HUD) {
    // Рендер выполняется в HudOverlay — флаг enabled читается оттуда.
}
