package com.example.client.mixin

import com.example.client.module.impl.NoHurtCam
import net.minecraft.client.render.GameRenderer
import net.minecraft.client.util.math.MatrixStack
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo

@Mixin(GameRenderer.class)
class GameRendererMixin {

    @Inject(method = ["tiltViewWhenHurt"], at = [At("HEAD")], cancellable = true)
    private fun deddvisuals$tiltViewWhenHurt(
        matrices: MatrixStack,
        f: Float,
        ci: CallbackInfo
    ) {
        if (NoHurtCam.enabled) ci.cancel()
    }
}
