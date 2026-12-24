package com.example.client.gui

import com.example.client.module.Category
import com.example.client.module.Module
import com.example.client.module.ModuleManager
import net.minecraft.client.gui.DrawContext
import net.minecraft.client.gui.screen.Screen
import net.minecraft.text.Text
import org.lwjgl.glfw.GLFW

class ClickGuiScreen : Screen(Text.literal("DeddVisuals")) {

    // Цвета в стиле Windows 10
    private val colorBg = 0xFFFFFFFF.toInt()
    private val colorHeader = 0xFFF3F3F3.toInt()
    private val colorBorder = 0xFFCCCCCC.toInt()
    private val colorText = 0xFF1A1A1A.toInt()
    private val colorAccent = 0xFF0078D7.toInt()
    private val colorHover = 0xFFE6E6E6.toInt()

    private var windowX = 40
    private var windowY = 40
    private val windowW = 420
    private val windowH = 260
    private val titleBarH = 28
    private val tabBarH = 26

    private var selectedCategory: Category = Category.RENDER

    private var dragging = false
    private var dragOffsetX = 0
    private var dragOffsetY = 0

    override fun init() {
        super.init()
        // Ничего не инициализируем — координаты сохраняются между открытиями.
    }

    override fun shouldPause() = false

    override fun render(context: DrawContext, mouseX: Int, mouseY: Int, delta: Float) {
        // Затемнение фона
        context.fill(0, 0, width, height, 0x80000000.toInt())

        // Основной фон окна
        context.fill(windowX, windowY, windowX + windowW, windowY + windowH, colorBg)

        // Шапка
        context.fill(windowX, windowY, windowX + windowW, windowY + titleBarH, colorHeader)

        // Тонкие рамки 1px
        drawBorder(context, windowX, windowY, windowW, windowH, colorBorder)
        drawLineHorizontal(context, windowX, windowY + titleBarH, windowW, colorBorder)

        // Заголовок
        context.drawText(textRenderer, "DeddVisuals", windowX + 8, windowY + 9, colorText, false)

        // Вкладки категорий
        var tabX = windowX + 8
        val tabY = windowY + titleBarH + 4
        val tabH = tabBarH - 8
        for (cat in Category.entries) {
            val label = cat.displayName
            val tw = textRenderer.getWidth(label) + 16
            val active = cat == selectedCategory
            val bg = if (active) colorAccent else colorHover
            context.fill(tabX, tabY, tabX + tw, tabY + tabH, bg)
            drawBorder(context, tabX, tabY, tw, tabH, colorBorder)
            val textColor = if (active) 0xFFFFFFFF.toInt() else colorText
            context.drawText(
                textRenderer, label,
                tabX + 8, tabY + (tabH - 8) / 2,
                textColor, false
            )
            tabX += tw + 4
        }

        // Список модулей выбранной категории
        val listX = windowX + 8
        var listY = windowY + titleBarH + tabBarH + 4
        val rowH = 22
        val rowW = windowW - 16

        for (module in ModuleManager.getByCategory(selectedCategory)) {
            val hovered = mouseX in listX..(listX + rowW) &&
                          mouseY in listY..(listY + rowH)
            val bg = when {
                module.enabled -> 0xFFEAF3FB.toInt() // лёгкий голубой оттенок
                hovered -> colorHover
                else -> colorBg
            }
            context.fill(listX, listY, listX + rowW, listY + rowH, bg)
            drawBorder(context, listX, listY, rowW, rowH, colorBorder)

            // Название модуля
            context.drawText(
                textRenderer, module.name,
                listX + 8, listY + (rowH - 8) / 2,
                colorText, false
            )

            // Кнопка-переключатель справа
            val btnW = 40
            val btnH = 16
            val btnX = listX + rowW - btnW - 6
            val btnY = listY + (rowH - btnH) / 2
            val btnBg = if (module.enabled) colorAccent else 0xFFE6E6E6.toInt()
            context.fill(btnX, btnY, btnX + btnW, btnY + btnH, btnBg)
            drawBorder(context, btnX, btnY, btnW, btnH, colorBorder)
            val label = if (module.enabled) "ON" else "OFF"
            val labelColor = if (module.enabled) 0xFFFFFFFF.toInt() else colorText
            val lw = textRenderer.getWidth(label)
            context.drawText(
                textRenderer, label,
                btnX + (btnW - lw) / 2, btnY + (btnH - 8) / 2,
                labelColor, false
            )

            listY += rowH + 2
            if (listY + rowH > windowY + windowH - 8) break
        }

        super.render(context, mouseX, mouseY, delta)
    }

    override fun mouseClicked(mouseX: Double, mouseY: Double, button: Int): Boolean {
        val mx = mouseX.toInt()
        val my = mouseY.toInt()

        // Перетаскивание за шапку
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT &&
            mx in windowX..(windowX + windowW) &&
            my in windowY..(windowY + titleBarH)
        ) {
            dragging = true
            dragOffsetX = mx - windowX
            dragOffsetY = my - windowY
            return true
        }

        // Клик по вкладкам
        var tabX = windowX + 8
        val tabY = windowY + titleBarH + 4
        val tabH = tabBarH - 8
        for (cat in Category.entries) {
            val label = cat.displayName
            val tw = textRenderer.getWidth(label) + 16
            if (mx in tabX..(tabX + tw) && my in tabY..(tabY + tabH)) {
                selectedCategory = cat
                return true
            }
            tabX += tw + 4
        }

        // Клик по строкам модулей
        val listX = windowX + 8
        var listY = windowY + titleBarH + tabBarH + 4
        val rowH = 22
        val rowW = windowW - 16
        for (module in ModuleManager.getByCategory(selectedCategory)) {
            if (mx in listX..(listX + rowW) && my in listY..(listY + rowH)) {
                module.toggle()
                return true
            }
            listY += rowH + 2
            if (listY + rowH > windowY + windowH - 8) break
        }

        return super.mouseClicked(mouseX, mouseY, button)
    }

    override fun mouseReleased(mouseX: Double, mouseY: Double, button: Int): Boolean {
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && dragging) {
            dragging = false
            return true
        }
        return super.mouseReleased(mouseX, mouseY, button)
    }

    override fun mouseDragged(
        mouseX: Double, mouseY: Double, button: Int,
        deltaX: Double, deltaY: Double
    ): Boolean {
        if (dragging && button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            windowX = (mouseX - dragOffsetX).toInt()
            windowY = (mouseY - dragOffsetY).toInt()
            return true
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY)
    }

    override fun keyPressed(keyCode: Int, scanCode: Int, modifiers: Int): Boolean {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            close()
            return true
        }
        if (keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            close()
            return true
        }
        return super.keyPressed(keyCode, scanCode, modifiers)
    }

    private fun drawBorder(ctx: DrawContext, x: Int, y: Int, w: Int, h: Int, color: Int) {
        ctx.fill(x, y, x + w, y + 1, color)                 // top
        ctx.fill(x, y + h - 1, x + w, y + h, color)         // bottom
        ctx.fill(x, y, x + 1, y + h, color)                 // left
        ctx.fill(x + w - 1, y, x + w, y + h, color)         // right
    }

    private fun drawLineHorizontal(ctx: DrawContext, x: Int, y: Int, w: Int, color: Int) {
        ctx.fill(x, y, x + w, y + 1, color)
    }
}
