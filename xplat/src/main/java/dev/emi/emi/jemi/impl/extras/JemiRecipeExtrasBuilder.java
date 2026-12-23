package dev.emi.emi.jemi.impl.extras;

import java.util.List;
import java.util.function.Consumer;

import com.google.common.collect.Lists;

import dev.emi.emi.api.render.EmiTexture;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotDrawablesView;
import mezz.jei.api.gui.inputs.IJeiGuiEventListener;
import mezz.jei.api.gui.inputs.IJeiInputHandler;
import mezz.jei.api.gui.placement.IPlaceable;
import mezz.jei.api.gui.widgets.IButtonWidget;
import mezz.jei.api.gui.widgets.ICycleButtonWidget;
import mezz.jei.api.gui.widgets.IDrawableWidget;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.gui.widgets.IRecipeWidget;
import mezz.jei.api.gui.widgets.IScrollBoxWidget;
import mezz.jei.api.gui.widgets.IScrollGridWidget;
import mezz.jei.api.gui.widgets.ISlottedRecipeWidget;
import mezz.jei.api.gui.widgets.ITextWidget;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;

@SuppressWarnings("removal")
public class JemiRecipeExtrasBuilder implements IRecipeExtrasBuilder {
	public IRecipeSlotDrawablesView slots;
	public List<IJeiInputHandler> inputHandlers = Lists.newArrayList();
	public List<IJeiGuiEventListener> eventListeners = Lists.newArrayList();
	public List<JemiWidgetBuilder> widgets = Lists.newArrayList();
	public List<JemiTextWidget> textWidgets = Lists.newArrayList();
	public List<JemiScrollGridWidget> scrollGrids = Lists.newArrayList();

	public JemiRecipeExtrasBuilder(IRecipeSlotDrawablesView slots) {
		this.slots = slots;
	}

	@Override
	public IRecipeSlotDrawablesView getRecipeSlots() {
		return slots;
	}

	@Override
	public void addDrawable(IDrawable drawable, int xPos, int yPos) {
		addDrawable(drawable).setPosition(xPos, yPos);
	}

	@Override
	public IPlaceable<?> addDrawable(IDrawable drawable) {
		return addDrawableWidget(drawable);
	}

	@Override
	public IDrawableWidget addDrawableWidget(IDrawable drawable) {
		return addEmi(new JemiWidgetBuilder(drawable.getWidth(), drawable.getHeight(), (self, holder) -> {
			holder.addDrawable(self.x, self.y, drawable.getWidth(), drawable.getHeight(), (raw, mouseX, mouseY, delta) -> {
				drawable.draw(raw);
			});
		}));
	}

	@Override
	public IDrawableWidget addTooltipArea(int xPos, int yPos, int width, int height) {
		// Draws nothing; the tooltip set on the returned widget is what makes the area useful
		IDrawableWidget widget = addEmi(new JemiWidgetBuilder(width, height, (self, holder) -> {
		}));
		return widget.setPosition(xPos, yPos);
	}

	@Override
	public void addWidget(IRecipeWidget widget) {
		addEmi(new JemiWidgetBuilder(0, 0, (self, holder) -> {
			holder.addDrawable(self.x, self.y, 0, 0, (raw, mouseX, mouseY, delta) -> {
				widget.drawWidget(raw, mouseX, mouseY);
			});
			// Tooltip not implemented as JEI widgets have no bounds
		}));
	}

	@Override
	public void addSlottedWidget(ISlottedRecipeWidget widget, List<IRecipeSlotDrawable> slots) {
		// EMI's understanding of slots doesn't mesh with this
		addWidget(widget);
	}

	@Override
	public void addInputHandler(IJeiInputHandler inputHandler) {
		inputHandlers.add(inputHandler);
	}

	@Override
	public void addGuiEventListener(IJeiGuiEventListener guiEventListener) {
		eventListeners.add(guiEventListener);
	}

	@Override
	public IScrollBoxWidget addScrollBoxWidget(int width, int height, int xPos, int yPos) {
		return new JemiScrollBoxWidget(xPos, yPos, width, height);
	}

	@Override
	public IScrollGridWidget addScrollGridWidget(List<IRecipeSlotDrawable> slots, int columns, int visibleRows) {
		JemiScrollGridWidget grid = new JemiScrollGridWidget(slots, 0, 0, columns, visibleRows);
		scrollGrids.add(grid);
		return grid;
	}

	@Override
	public IPlaceable<?> addRecipeArrow() {
		return addRecipeArrowWidget();
	}

	@Override
	public IDrawableWidget addRecipeArrowWidget() {
		return addEmiTexture(EmiTexture.EMPTY_ARROW);
	}

	@Override
	public IPlaceable<?> addRecipePlusSign() {
		return addRecipePlusSignWidget();
	}

	@Override
	public IDrawableWidget addRecipePlusSignWidget() {
		return addEmiTexture(EmiTexture.PLUS);
	}

	@Override
	public IPlaceable<?> addAnimatedRecipeArrow(int ticksPerCycle) {
		return addAnimatedRecipeArrowWidget(ticksPerCycle);
	}

	@Override
	public IDrawableWidget addAnimatedRecipeArrowWidget(int ticksPerCycle) {
		return addAnimatedEmiTexture(EmiTexture.EMPTY_ARROW, EmiTexture.FULL_ARROW, ticksPerCycle * 1000 / 20, true, false, false);
	}

	@Override
	public IPlaceable<?> addAnimatedRecipeFlame(int cookTime) {
		return addAnimatedRecipeFlameWidget(cookTime);
	}

	@Override
	public IDrawableWidget addAnimatedRecipeFlameWidget(int cookTime) {
		return addAnimatedEmiTexture(EmiTexture.EMPTY_FLAME, EmiTexture.FULL_FLAME, cookTime * 1000 / 20, false, true, true);
	}

	@Override
	public ITextWidget addText(List<FormattedText> text, int maxWidth, int maxHeight) {
		JemiTextWidget widget = new JemiTextWidget(text, maxWidth, maxHeight);
		textWidgets.add(widget);
		return widget;
	}

	@Override
	public IButtonWidget<?> addButton(int width, int height, Runnable onPress) {
		// EMI does not render buttons in JEI recipe extras
		return new JemiButtonWidget<>(width, height, List.of(), null);
	}

	@Override
	public <T> ICycleButtonWidget<T> addCycleButton(List<T> values, T initialValue, int width, int height,
			Consumer<T> onValueChanged) {
		// EMI does not render buttons in JEI recipe extras
		return new JemiButtonWidget<>(width, height, values, initialValue);
	}

	@Override
	public ITextWidget addCookingExperienceText(float experience, int maxWidth, int maxHeight) {
		return addText(List.of(Component.translatable("gui.jei.category.smelting.experience", experience)), maxWidth, maxHeight);
	}

	private IDrawableWidget addEmiTexture(EmiTexture texture) {
		return addEmi(new JemiWidgetBuilder(texture.width, texture.height, (self, holder) -> {
			holder.addTexture(texture, self.x, self.y);
		}));
	}

	private IDrawableWidget addAnimatedEmiTexture(EmiTexture texture, EmiTexture animated, int time, boolean horizontal, boolean endToStart, boolean fullToEmpty) {
		return addEmi(new JemiWidgetBuilder(texture.width, texture.height, (self, holder) -> {
			holder.addTexture(texture, self.x, self.y);
			holder.addAnimatedTexture(animated, self.x, self.y, time, horizontal, endToStart, fullToEmpty);
		}));
	}

	private IDrawableWidget addEmi(JemiWidgetBuilder builder) {
		widgets.add(builder);
		return builder;
	}
}
