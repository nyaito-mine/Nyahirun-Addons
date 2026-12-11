package co.stellarskys.nyahirunaddons.api.render.world

import net.minecraft.client.renderer.rendertype.LayeringTransform
//? if < 26.3 {
import net.minecraft.client.renderer.rendertype.OutputTarget
//? }
import net.minecraft.client.renderer.rendertype.RenderSetup
import net.minecraft.client.renderer.rendertype.RenderType

object ApiRenderLayers {
    val LINES = RenderType.create(
        "lines",
        RenderSetup.builder(ApiRenderPipelines.LINES)
            /*? if >= 26.3 {*/ /*.setOitPipelines(ApiRenderPipelines.OIT_LINES) *//*? }*/
            .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
            //? if < 26.3 {
            .setOutputTarget(OutputTarget.ITEM_ENTITY_TARGET)
            //? }
            .createRenderSetup()
    )

    val LINES_DEPTH = RenderType.create(
        "lines_through_walls",
        RenderSetup.builder(ApiRenderPipelines.LINES_DEPTH)
            /*? if >= 26.3 {*/ /*.setOitPipelines(ApiRenderPipelines.OIT_LINES_DEPTH) *//*? }*/
            //? if < 26.3 {
            .setOutputTarget(OutputTarget.ITEM_ENTITY_TARGET)
            //? }
            .createRenderSetup()
    )

    val FILLED: RenderType = RenderType.create(
        "filled",
        RenderSetup.builder(ApiRenderPipelines.FILLED)
            /*? if >= 26.3 {*/ /*.setOitPipelines(ApiRenderPipelines.OIT_FILLED) *//*? }*/
            .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
            .sortOnUpload()
            .createRenderSetup()
    )

    val FILLED_DEPTH: RenderType = RenderType.create(
        "filled_through_walls",
        RenderSetup.builder(ApiRenderPipelines.FILLED_DEPTH)
            /*? if >= 26.3 {*/ /*.setOitPipelines(ApiRenderPipelines.OIT_FILLED_DEPTH) *//*? }*/
            .sortOnUpload()
            .createRenderSetup()
    )
}