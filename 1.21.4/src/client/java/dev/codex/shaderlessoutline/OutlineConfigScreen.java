package dev.codex.shaderlessoutline;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntSupplier;

public final class OutlineConfigScreen extends Screen {
	private final Screen parent;

	public OutlineConfigScreen(Screen parent) {
		super(Component.translatable("shaderless_outline.config.title"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		int x = this.width / 2 - 100;
		int y = this.height / 2 - 82;
		addRenderableWidget(new IntSlider(x, y, Component.literal("R"), 0, 255, () -> OutlineConfig.get().red, v -> OutlineConfig.get().red = v));
		addRenderableWidget(new IntSlider(x, y + 24, Component.literal("G"), 0, 255, () -> OutlineConfig.get().green, v -> OutlineConfig.get().green = v));
		addRenderableWidget(new IntSlider(x, y + 48, Component.literal("B"), 0, 255, () -> OutlineConfig.get().blue, v -> OutlineConfig.get().blue = v));
		addRenderableWidget(new IntSlider(
			x, y + 72, Component.translatable("shaderless_outline.config.thickness"), 2, 20,
			() -> Math.round(OutlineConfig.get().thickness * 2.0F), v -> OutlineConfig.get().thickness = v / 2.0F,
			OutlineConfigScreen::formatHalfPixels
		));
		addRenderableWidget(Button.builder(Component.translatable("controls.reset"), b -> {
			OutlineConfig.reset();
			clearWidgets();
			init();
		}).bounds(this.width / 2 - 100, y + 112, 96, 20).build());
		addRenderableWidget(Button.builder(Component.translatable("gui.done"), b -> onClose())
			.bounds(this.width / 2 + 4, y + 112, 96, 20).build());
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
		super.render(graphics, mouseX, mouseY, delta);
		graphics.drawCenteredString(this.font, this.title, this.width / 2, this.height / 2 - 112, 0xFFFFFFFF);
		OutlineConfig.Data cfg = OutlineConfig.get();
		int color = 0xFF000000 | cfg.red << 16 | cfg.green << 8 | cfg.blue;
		int left = this.width / 2 + 118;
		int top = this.height / 2 - 62;
		for (int i = 0; i < Math.ceil(cfg.thickness); i++) {
			graphics.renderOutline(left - i, top - i, 54 + i * 2, 54 + i * 2, color);
		}
	}

	@Override
	public void onClose() {
		OutlineConfig.save();
		if (this.minecraft != null) this.minecraft.setScreen(parent);
	}

	private static final class IntSlider extends AbstractSliderButton {
		private final Component label;
		private final int min;
		private final int max;
		private final IntSupplier getter;
		private final IntConsumer setter;
		private final IntFunction<String> formatter;

		private IntSlider(int x, int y, Component label, int min, int max, IntSupplier getter, IntConsumer setter) {
			this(x, y, label, min, max, getter, setter, Integer::toString);
		}

		private IntSlider(int x, int y, Component label, int min, int max, IntSupplier getter, IntConsumer setter, IntFunction<String> formatter) {
			super(x, y, 200, 20, Component.empty(), (getter.getAsInt() - min) / (double)(max - min));
			this.label = label;
			this.min = min;
			this.max = max;
			this.getter = getter;
			this.setter = setter;
			this.formatter = formatter;
			updateMessage();
		}

		@Override
		protected void updateMessage() {
			setMessage(Component.literal(label.getString() + ": " + formatter.apply(getter.getAsInt())));
		}

		@Override
		protected void applyValue() {
			setter.accept((int)Math.round(min + value * (max - min)));
			updateMessage();
		}
	}

	private static String formatHalfPixels(int halfPixels) {
		return halfPixels % 2 == 0 ? Integer.toString(halfPixels / 2) : halfPixels / 2 + ".5";
	}
}
