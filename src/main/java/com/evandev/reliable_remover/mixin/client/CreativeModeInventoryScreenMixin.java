package com.evandev.reliable_remover.mixin.client;

//? if <1.19.3 {
/*import com.evandev.reliable_remover.config.ModConfig;
import com.evandev.reliable_remover.config.RuleManager;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeModeInventoryScreenMixin {
    @Shadow
    private float scrollOffs;

    @Inject(method = "selectTab", at = @At("TAIL"))
    private void reliable_remover$filterTab(CreativeModeTab tab, CallbackInfo ci) {
        if (tab != CreativeModeTab.TAB_HOTBAR) {
            this.reliable_remover$filterDisplayedItems();
        }
    }

    @Inject(method = "refreshSearchResults", at = @At("RETURN"))
    private void reliable_remover$filterSearch(CallbackInfo ci) {
        this.reliable_remover$filterDisplayedItems();
    }

    @Unique
    private void reliable_remover$filterDisplayedItems() {
        if (!ModConfig.get().removeItemsFromCreativeTabs) return;

        CreativeModeInventoryScreen.ItemPickerMenu menu = ((CreativeModeInventoryScreen) (Object) this).getMenu();
        if (menu.items.removeIf(RuleManager::isCreativeBlocked)) {
            this.scrollOffs = 0.0F;
            menu.scrollTo(0.0F);
        }
    }
}
*///?}
