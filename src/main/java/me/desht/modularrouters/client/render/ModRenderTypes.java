package me.desht.modularrouters.client.render;

import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.LineRenderPipelineVariant;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;

public class ModRenderTypes {
    public static final float THICK_LINE = 10.0f;
    public static final float THIN_LINE = 3.0f;

    public static final RenderType BEAM_LINE = RenderType.create(
            "beam_line_thin",
            RenderSetup.builder(stage -> RenderPipelines.lines(
                            new RenderPipelines.LinesParameters(LineRenderPipelineVariant.TRANSLUCENT_NO_DEPTH_WRITE, stage)))
                    .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
                    .createRenderSetup()
    );

    public static final RenderType BLOCK_HILIGHT_FACE = RenderType.create(
            "block_hilight_face",
            RenderSetup.nonOitBuilder(ModRenderPipelines.DEBUG_QUADS_NO_DEPTH)
                    .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
                    .createRenderSetup()
            );

    public static final RenderType BLOCK_HILIGHT_LINE = RenderType.create(
            "block_hilight_line",
            RenderSetup.nonOitBuilder(ModRenderPipelines.LINES_NO_DEPTH)
                    .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
                    .createRenderSetup()
    );
}
