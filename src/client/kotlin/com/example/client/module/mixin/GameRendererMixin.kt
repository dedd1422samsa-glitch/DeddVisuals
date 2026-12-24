package com.example.client.mixin

import com.example.client.module.impl.NoHurtCam
import net.minecraft.client.render.GameRenderer
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable

@Mixin(GameRenderer.class)
class GameRendererMixin {

    // В 1.21.x метод называется getFov(...) / либо в Camera есть bobView.
    // Tilt при уроне в ванильном коде находится в GameRenderer#tiltViewWhenHurt.
    @Inject(method = ["tiltViewWhenHurt"], at = [At("HEAD")], cancellable = true)
    private fun deddvisuals\$tiltViewWhenHurt(
        matrices: net.minecraft.client.util.math.MatrixStack,
        f: Float,
        ci: CallbackInfoReturnable<*>
    ) {
        if (NoHurtCam.enabled) ci.returnValue = null
    }
}
