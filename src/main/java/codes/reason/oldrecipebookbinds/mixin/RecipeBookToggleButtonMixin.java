package codes.reason.oldrecipebookbinds.mixin;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(targets = "net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen$RecipeBookToggleButton")
public abstract class RecipeBookToggleButtonMixin extends AbstractWidget {

    private RecipeBookToggleButtonMixin(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Override
    public boolean isHighlighted() {
        return this.isHovered() || this.isFocused();
    }

}
