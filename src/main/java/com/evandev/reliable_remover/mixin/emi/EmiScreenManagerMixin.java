package com.evandev.reliable_remover.mixin.emi;

//? if <=1.21.1 {
/*import com.evandev.reliable_recipes.client.SharedToastOverlay;
import com.evandev.reliable_remover.client.Keybinds;
import com.evandev.reliable_remover.client.ServerCommands;
import com.evandev.reliable_remover.util.PlayerMessages;
import com.evandev.reliable_remover.config.ModConfig;
import com.moulberry.mixinconstraints.annotations.IfModLoaded;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.stack.EmiStackInteraction;
import dev.emi.emi.screen.EmiScreenManager;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@IfModLoaded("emi")
@Mixin(value = EmiScreenManager.class, remap = false)
public class EmiScreenManagerMixin {

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private static void reliable_remover$onKeyPressed(int keyCode, int scanCode, int modifiers, CallbackInfoReturnable<Boolean> cir) {
        if (Keybinds.EMI_DELETE_KEY.matches(keyCode, scanCode)) {
            EmiStackInteraction hovered = EmiApi.getHoveredStack(true);
            boolean devMode = ModConfig.get().enableEmiRemoval;
            if (!devMode && (EmiScreenManager.search.isFocused() || !(hovered instanceof EmiScreenManager.SidebarEmiStackInteraction))) return;

            if (hovered != null && !hovered.isEmpty()) {
                EmiIngredient ingredient = hovered.getStack();
                if (ingredient != null && !ingredient.getEmiStacks().isEmpty()) {
                    EmiStack emiStack = ingredient.getEmiStacks().get(0);
                    Identifier id = emiStack.getId();
                    if (id != null) {
                        Minecraft mc = Minecraft.getInstance();
                        if (mc.player != null) {
                            if (!mc.player.hasPermissions(2)) {
                                PlayerMessages.actionBar(mc.player, Component.translatable("toast.reliable_remover.permission_denied"));
                            } else if (!devMode) {
                                mc.player.sendSystemMessage(Component.translatable("toast.reliable_remover.dev_mode", "EMI"));
                            } else if (!ServerCommands.canRemoveItems()) {
                                PlayerMessages.actionBar(mc.player, Component.translatable("toast.reliable_remover.server_missing"));
                            } else {
                                //? if <1.19.3 {
                                /^mc.player.commandSigned("rremover remove " + id, null);
                                ^///?} else {
                                mc.player.connection.sendCommand("rremover remove " + id);
                                //?}

                                if (ModConfig.get().showEmiToast) {
                                    SharedToastOverlay.show(
                                            Component.literal("Item Deleted"),
                                            Component.literal(id.toString()),
                                            emiStack.getItemStack()
                                    );
                                }
                            }
                        }
                        cir.setReturnValue(true);
                    }
                }
            }
        }
    }
}
*///?}
