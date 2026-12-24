package com.example.client.hud

import com.example.client.module.impl.Watermark
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback
import net.minecraft.client.MinecraftClient
import net.minecraft.client.gui.DrawContext

object HudOverlay {
    private const val COLOR_BG = 0xFFF3F3F3.toInt()
    private const val COLOR_BORDER = 0xFFCCCCCC.toInt()
    private const val COLOR_TEXT = 0xFF1A1A1A.toInt()

    fun register() {
        HudRenderCallback.EVENT.register { context, _ ->
            if (!Watermark.enabled) return@register
            val client = MinecraftClient.getInstance()
            if (client.player == null) return@register

            val text = "DeddVisuals"
            val tr = client.textRenderer
            val padX = 6
            val padY = 4
            val tw = tr.getWidth(text)
            val w = tw + padX * 2
            val h = 8 + padY * 2

            val x = 6
            val y = 6

            context.fill(x, y, x + w, y + h, COLOR_BG)
            drawBorder(context, x, y, w, h, COLOR_BORDER)
            context.drawText(tr, text, x + padX, y + padY, COLOR_TEXT, false)
        }
    }

    private fun drawBorder(ctx: DrawContext, x: Int, y: Int, w: Int, h: Int, color: Int) {
        ctx.fill(x, y, x + w, y + 1, color)
        ctx.fill(x, y + h - 1, x + w, y + h, color)
        ctx.fill(x, y, x + 1, y + h, color)
        ctx.fill(x + w - 1, y, x + w, y + h, color)
    }
}
