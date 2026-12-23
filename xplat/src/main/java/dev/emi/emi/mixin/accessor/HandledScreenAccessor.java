package dev.emi.emi.mixin.accessor;

import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractContainerScreen.class)
public interface HandledScreenAccessor {
	
	@Invoker("getHoveredSlot")
	SlotWidget invokeGetHoveredSlot();

	@Accessor("leftPos")
	int getX();

	@Accessor("topPos")
	int getY();

	@Accessor("topPos")
	void setY(int y);

	@Accessor("imageWidth")
	int getBackgroundWidth();

	@Accessor("imageHeight")
	int getBackgroundHeight();
}
