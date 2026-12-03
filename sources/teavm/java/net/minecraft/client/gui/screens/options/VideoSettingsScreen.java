package net.minecraft.client.gui.screens.options;

import com.mojang.blaze3d.vertex.PoseStack;

import net.lax1dude.eaglercraft.v2_6.adapter.EaglerGuiImpl;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;

/**
 * Browser video settings backed by the renderer's horizontal section range.
 */
public class VideoSettingsScreen extends Screen {

        private static final int TITLE_Y = 8;
        private static final int SLIDER_WIDTH = 300;
        private static final int FOOTER_HEIGHT = 33;

        private final Screen lastScreen;
        private final Options options;

        public VideoSettingsScreen(Screen lastScreen, Options options) {
                this.lastScreen = lastScreen;
                this.options = options;
        }

        @Override
        protected void init() {
                int centerX = this.width / 2;
                int sliderY = TITLE_Y + 9 + 17;
                this.addRenderableWidget(new RenderDistanceSlider(
                                centerX - SLIDER_WIDTH / 2, sliderY,
                                SLIDER_WIDTH, Button.HEIGHT, this.options));
                this.addRenderableWidget(new Button(centerX - 100,
                                this.height - FOOTER_HEIGHT + 6, 200, Button.HEIGHT,
                                "Done", button -> this.onClose()));
        }

        @Override
        public void render(PoseStack poseStack, int mouseX, int mouseY, float partialTick) {
                EaglerGuiImpl.drawSpriteTiled("gui/menu_background",
                                0, 0, this.width, this.height, 0, 0, 32);

                int titleWidth = EaglerGuiImpl.widthOf("Video Settings");
                EaglerGuiImpl.drawText("Video Settings",
                                this.width / 2 - titleWidth / 2.0f, TITLE_Y, 0xFFFFFFFF, true);

                super.render(poseStack, mouseX, mouseY, partialTick);
        }

        @Override
        public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
                if (keyCode == 1 && this.shouldCloseOnEsc()) {
                        this.onClose();
                        return true;
                }
                return super.keyPressed(keyCode, scanCode, modifiers);
        }

        @Override
        public void onClose() {
                if (this.minecraft != null) {
                        this.minecraft.setScreen(this.lastScreen);
                }
        }

        @Override
        public boolean isPauseScreen() {
                return true;
        }

        private static class RenderDistanceSlider extends AbstractSliderButton {

                private static final int MIN_DISTANCE = 2;
                private static final int MAX_DISTANCE = 16;

                private final Options options;

                RenderDistanceSlider(int x, int y, int width, int height, Options options) {
                        super(x, y, width, height, toNormalized(options.getRenderDistance()));
                        this.options = options;
                }

                private static double toNormalized(int distance) {
                        return (double) (distance - MIN_DISTANCE)
                                        / (double) (MAX_DISTANCE - MIN_DISTANCE);
                }

                @Override
                protected String displayString() {
                        return "Render Distance: " + this.options.getRenderDistance() + " chunks";
                }

                @Override
                protected void applyValue() {
                        int distance = MIN_DISTANCE + (int) Math.round(
                                        this.value * (double) (MAX_DISTANCE - MIN_DISTANCE));
                        if (distance != this.options.getRenderDistance()) {
                                this.options.setRenderDistance(distance);
                                this.options.save();
                        }
                }

                @Override
                public String getTelemetryId() {
                        return "renderdistance";
                }
        }
}
