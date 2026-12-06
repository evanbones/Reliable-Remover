package com.evandev.reliable_remover.mixin.gallery;

//? if (forge || neoforge) && >=1.20 && <=1.21.1 {
/*import com.evandev.reliable_remover.config.RuleManager;
import com.moulberry.mixinconstraints.annotations.IfModLoaded;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.decoration.PaintingVariant;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Pseudo
@IfModLoaded("gallery")
@Mixin(targets = "com.teamabnormals.gallery.common.inventory.PaintingSelectorMenu", remap = false)
public abstract class PaintingSelectorMenuMixin {
    @Shadow
    public List<Holder<PaintingVariant>> paintings;

    @Shadow
    public List<Holder<PaintingVariant>> allPaintings;

    @Inject(method = "setupPaintingLists", at = @At("RETURN"))
    private void reliable_remover$hideRemovedPaintings(CallbackInfo ci) {
        this.allPaintings = this.allPaintings.stream().filter(variant -> !RuleManager.isPaintingBlocked(variant)).toList();
        this.paintings = List.copyOf(this.allPaintings);
    }

    @Inject(method = "setSelectedPainting(Lnet/minecraft/core/Holder;)V", at = @At("HEAD"), cancellable = true)
    private void reliable_remover$rejectRemovedPainting(Holder<PaintingVariant> variant, CallbackInfo ci) {
        if (RuleManager.isPaintingBlocked(variant)) ci.cancel();
    }
}
*///?}
