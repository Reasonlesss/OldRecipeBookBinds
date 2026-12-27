package codes.reason.oldrecipebookbinds.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.inventory.SlotGroup;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({SlotWidget.class, SlotGroup.class})
public abstract class SlotFocusMixin extends AbstractWidget {

    private SlotFocusMixin(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Override
    public boolean shouldTakeFocusAfterInteraction() {
        return !(Minecraft.getInstance().gui.screen() instanceof AbstractRecipeBookScreen<?>);
    }

}
