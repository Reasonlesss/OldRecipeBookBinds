package codes.reason.oldrecipebookbinds.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.InputType;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(KeyboardHandler.class)
public abstract class KeyboardHandlerMixin {

    @WrapWithCondition(
            method = "keyPress",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;setLastInputType(Lnet/minecraft/client/InputType;)V")
    )
    private boolean dontSetKeyboardInputType(Minecraft minecraft, InputType type) {
        return !(minecraft.gui.screen() instanceof AbstractRecipeBookScreen<?>);
    }

}
