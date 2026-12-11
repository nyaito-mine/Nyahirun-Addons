package co.stellarskys.nyahirunaddons.api.render.world

import co.stellarskys.nyahirunaddons.NyahirunAddons
import com.mojang.blaze3d.pipeline.RenderPipeline
import net.minecraft.client.renderer.RenderPipelines
import net.minecraft.resources.Identifier
import java.util.Optional

//? if >= 26.3 {
/*import com.mojang.blaze3d.pipeline.BlendFunction
import com.mojang.blaze3d.pipeline.ColorTargetState
import net.minecraft.client.renderer.oit.OitPipelineSet
*///? }

object ApiRenderPipelines {
    //? if >= 26.3 {
    /*private val translucent = ColorTargetState(BlendFunction.TRANSLUCENT)
    *///? }

    val LINES: RenderPipeline = RenderPipelines.register(
        RenderPipeline.builder(RenderPipelines.LINES_SNIPPET)
            .withLocation(id( "lines"))
            /*? if >= 26.3 {*/ /*.withColorTargetState(translucent) *//*? }*/
            .withCull(false)
            .build()
    )

    val LINES_DEPTH: RenderPipeline = RenderPipelines.register(
        RenderPipeline.builder(RenderPipelines.LINES_SNIPPET)
            .withLocation(id( "lines_depth"))
            /*? if >= 26.3 {*/ /*.withColorTargetState(translucent) *//*? }*/
            .withDepthStencilState(Optional.empty())
            .withCull(false)
            .build()
    )

    val FILLED: RenderPipeline = RenderPipelines.register(
        RenderPipeline.builder(RenderPipelines.DEBUG_FILLED_SNIPPET)
            .withLocation(id("filled"))
            /*? if >= 26.3 {*/ /*.withColorTargetState(translucent) *//*? }*/
            .withCull(false)
            .build()
    )

    val FILLED_DEPTH: RenderPipeline = RenderPipelines.register(
        RenderPipeline.builder(RenderPipelines.DEBUG_FILLED_SNIPPET)
            .withLocation(id("filled_depth"))
            /*? if >= 26.3 {*/ /*.withColorTargetState(translucent) *//*? }*/
            .withDepthStencilState(Optional.empty())
            .withCull(false)
            .build()
    )

    //? if >= 26.3 {
    /*val OIT_LINES: OitPipelineSet = RenderPipelines.register(
        OitPipelineSet.builder("nyahirunaddons_lines", RenderPipeline.builder(RenderPipelines.OIT_LINES_SNIPPET).withCull(false))
            .build()
    )

    val OIT_LINES_DEPTH: OitPipelineSet = RenderPipelines.register(
        OitPipelineSet.builder("nyahirunaddons_lines_depth", RenderPipeline.builder(RenderPipelines.OIT_LINES_SNIPPET).withCull(false))
            .withoutDepthTest()
            .build()
    )

    val OIT_FILLED: OitPipelineSet = RenderPipelines.register(
        OitPipelineSet.builder("nyahirunaddons_filled", RenderPipeline.builder(RenderPipelines.OIT_DEBUG_FILLED_SNIPPET).withCull(false))
            .build()
    )

    val OIT_FILLED_DEPTH: OitPipelineSet = RenderPipelines.register(
        OitPipelineSet.builder("nyahirunaddons_filled_depth", RenderPipeline.builder(RenderPipelines.OIT_DEBUG_FILLED_SNIPPET).withCull(false))
            .withoutDepthTest()
            .build()
    )
    *///? }

    private fun id(path: String) = Identifier.fromNamespaceAndPath(NyahirunAddons.NAMESPACE, path)
}