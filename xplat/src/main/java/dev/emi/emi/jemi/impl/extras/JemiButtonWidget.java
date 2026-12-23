package dev.emi.emi.jemi.impl.extras;

import java.util.Collection;
import java.util.List;
import java.util.function.Function;

import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.placement.HorizontalAlignment;
import mezz.jei.api.gui.placement.VerticalAlignment;
import mezz.jei.api.gui.widgets.ICycleButtonWidget;
import mezz.jei.api.gui.widgets.IRecipeWidgetTooltipCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.inventory.tooltip.TooltipComponent;

/**
 * EMI does not render buttons added to JEI recipe extras, this only satisfies the JEI API.
 */
public class JemiButtonWidget<T> implements ICycleButtonWidget<T> {
	private final List<T> values;
	private T value;
	private int x, y;
	private final int width, height;

	public JemiButtonWidget(int width, int height, List<T> values, T initialValue) {
		this.width = width;
		this.height = height;
		this.values = List.copyOf(values);
		this.value = initialValue;
	}

	@Override
	public ICycleButtonWidget<T> setMessage(Function<T, Component> valueText) {
		return this;
	}

	@Override
	public ICycleButtonWidget<T> setIcon(Function<T, IDrawable> valueIcon) {
		return this;
	}

	@Override
	public T getValue() {
		return value;
	}

	@Override
	public ICycleButtonWidget<T> setValue(T value) {
		if (!values.isEmpty() && !values.contains(value)) {
			throw new IllegalArgumentException("Value is not one of the cycle button values");
		}
		this.value = value;
		return this;
	}

	@Override
	public ICycleButtonWidget<T> setMessage(Component message) {
		return this;
	}

	@Override
	public ICycleButtonWidget<T> setIcon(IDrawable icon) {
		return this;
	}

	@Override
	public ICycleButtonWidget<T> setActive(boolean active) {
		return this;
	}

	@Override
	public ICycleButtonWidget<T> setVisible(boolean visible) {
		return this;
	}

	@Override
	public ICycleButtonWidget<T> setTooltip(FormattedText tooltip) {
		return this;
	}

	@Override
	public ICycleButtonWidget<T> setTooltip(Collection<? extends FormattedText> tooltip) {
		return this;
	}

	@Override
	public ICycleButtonWidget<T> setTooltip(TooltipComponent tooltip) {
		return this;
	}

	@Override
	public ICycleButtonWidget<T> setTooltip(IRecipeWidgetTooltipCallback tooltipCallback) {
		return this;
	}

	@Override
	public ICycleButtonWidget<T> setPosition(int xPos, int yPos) {
		this.x = xPos;
		this.y = yPos;
		return this;
	}

	@Override
	public ICycleButtonWidget<T> setPosition(int areaX, int areaY, int areaWidth, int areaHeight,
			HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment) {
		return setPosition(areaX + horizontalAlignment.getXPos(areaWidth, width),
			areaY + verticalAlignment.getYPos(areaHeight, height));
	}

	@Override
	public int getWidth() {
		return width;
	}

	@Override
	public int getHeight() {
		return height;
	}
}
