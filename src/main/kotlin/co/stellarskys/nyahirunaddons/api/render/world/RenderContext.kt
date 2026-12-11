package co.stellarskys.nyahirunaddons.api.render.world

import co.stellarskys.stella.api.zenith.Zenith.cam
import com.mojang.blaze3d.vertex.PoseStack
import com.mojang.blaze3d.vertex.VertexConsumer
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext
import net.minecraft.client.Camera
import net.minecraft.client.renderer.SubmitNodeCollector
import net.minecraft.client.renderer.rendertype.RenderType
import org.joml.Matrix4f

data class RenderContext(val matrixStack: PoseStack, val collector: SubmitNodeCollector, val camera: Camera) {
    fun submit(layer: RenderType, draw: (Matrix4f, VertexConsumer) -> Unit) {
        collector.submitCustomGeometry(matrixStack, layer) { pose, buffer ->
            draw(pose.pose(), buffer)
        }
    }

    companion object {
        fun fromContext(ctx: LevelRenderContext): RenderContext {
            return RenderContext(ctx.poseStack(), ctx.submitNodeCollector(), cam)
        }
    }
}