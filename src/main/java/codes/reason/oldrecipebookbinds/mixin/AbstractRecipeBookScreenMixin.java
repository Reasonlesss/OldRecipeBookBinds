package codes.reason.oldrecipebookbinds.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractRecipeBookScreen.class)
public abstract class AbstractRecipeBookScreenMixin {

    @Shadow
    protected abstract boolean tryRepeatLastRecipe(boolean useMaxItems);

    @WrapMethod(method = "keyPressed")
    private boolean handleRecipeBookKeys(KeyEvent event, Operation<Boolean> original) {
        Screen screen = (Screen) (Object) this;

        boolean isComponent = screen.getFocused() instanceof RecipeBookComponent<?>;
        boolean searchBoxSelected = screen.isInputCaptured();

        if (isNavigation(event) && isComponent && !searchBoxSelected) {
            return false;
        }
        if (event.isSelection() && !searchBoxSelected) {
            if (this.tryRepeatLastRecipe(event.hasShiftDown())) {
                return true;
            }
        }
        if ((event.isCycleFocus() || event.isUp() || event.isDown()) && searchBoxSelected) {
            return false;
        }

        return original.call(event);
    }

    @Inject(method = "keyPressed", at = @At("RETURN"))
    private void focusToggleButtonOnly(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (isNavigation(event) && !cir.getReturnValue()) {
            Screen screen = (Screen) (Object) this;
            for (GuiEventListener child : screen.children()) {
                // RecipeBookButton is private and extends ImageButton
                // it's also the only ImageButton in the screen so
                // this is fine until mojank decides to add another to
                // the screen for no reason whatsoever
                if (child instanceof ImageButton) {
                    screen.setFocused(child);
                    break;
                }
            }
        }
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"))
    private void unfocusSearchBoxOnClick(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> cir) {
        Screen screen = (Screen) (Object) this;
        if (screen.getFocused() instanceof RecipeBookComponent<?> recipeBook && recipeBook.capturesInput()) {
            recipeBook.setFocused(false);
        }
    }

    @Unique
    private static boolean isNavigation(KeyEvent event) {
        return event.isCycleFocus()
                || event.isUp()
                || event.isDown()
                || event.isLeft()
                || event.isRight();
    }

}
