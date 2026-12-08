package dev.svrt.domiirl.just_end_anchor.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.svrt.domiirl.just_end_anchor.common.blocks.EndAnchorBlock;
import dev.svrt.domiirl.just_end_anchor.common.entities.EndAnchorBlockEntity;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
//? if >=1.21.9 {
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.world.phys.Vec3;
//?} else {
/*import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.TheEndPortalRenderer;
*///?}
//? if >=1.21.5 && <1.21.9 {
/*import net.minecraft.world.phys.Vec3;
*///?}
//? if >=1.21.11 {
import net.minecraft.client.renderer.rendertype.RenderTypes;
//?} else if >=1.21.9 {
/*import net.minecraft.client.renderer.RenderType;
*///?}
//? if >=26.1 {
import net.minecraft.client.renderer.state.level.CameraRenderState;
//?} else if >=1.21.9 {
/*import net.minecraft.client.renderer.state.CameraRenderState;
*///?}

// Draws the end portal surface into the window of a charged anchor's top face
//? if >=1.21.9 {
public class EndAnchorBlockEntityRenderer implements BlockEntityRenderer<EndAnchorBlockEntity, EndAnchorBlockEntityRenderer.State> {

	public EndAnchorBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
	}

	@Override
	public State createRenderState() {
		return new State();
	}

	@Override
	public void extractRenderState(EndAnchorBlockEntity blockEntity, State state, float partialTick, Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {
		BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTick, cameraPosition, crumblingOverlay);
		state.showTop = showsTop(blockEntity);
	}

	@Override
	public void submit(State state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
		if (state.showTop) {
			//? if >=1.21.11 {
			collector.submitCustomGeometry(poseStack, RenderTypes.endPortal(), EndAnchorBlockEntityRenderer::addTop);
			//?} else {
			/*collector.submitCustomGeometry(poseStack, RenderType.endPortal(), EndAnchorBlockEntityRenderer::addTop);
			*///?}
		}
	}

	public static class State extends BlockEntityRenderState {
		boolean showTop;
	}
//?} else {
/*public class EndAnchorBlockEntityRenderer extends TheEndPortalRenderer<EndAnchorBlockEntity> {

	public EndAnchorBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	//? if >=1.21.5 {
	public void render(EndAnchorBlockEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource buffers, int light, int overlay, Vec3 cameraPosition) {
	//?} else {
	/^public void render(EndAnchorBlockEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource buffers, int light, int overlay) {
	^///?}
		if (showsTop(blockEntity)) {
			addTop(poseStack.last(), buffers.getBuffer(this.renderType()));
		}
	}
*///?}

	private static boolean showsTop(EndAnchorBlockEntity blockEntity) {
		return blockEntity.getBlockState().getValue(EndAnchorBlock.CHARGE) > 0 && blockEntity.shouldRenderFace(Direction.UP);
	}

	private static void addTop(PoseStack.Pose pose, VertexConsumer consumer) {
		vertex(pose, consumer, 0.1238F, 0.8762F);
		vertex(pose, consumer, 0.8762F, 0.8762F);
		vertex(pose, consumer, 0.8762F, 0.1238F);
		vertex(pose, consumer, 0.1238F, 0.1238F);
	}

	private static void vertex(PoseStack.Pose pose, VertexConsumer consumer, float x, float z) {
		//? if >=1.21 {
		consumer.addVertex(pose, x, 1.0F, z);
		//?} else {
		/*consumer.vertex(pose.pose(), x, 1.0F, z).endVertex();
		*///?}
	}

}
