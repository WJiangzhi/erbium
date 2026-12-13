// SPDX-License-Identifier: MPL-2.0
// Copyright (c) 2026 ZCT Studio

package io.github.zct_studio.erbium.mixin;

import io.github.zct_studio.erbium.compats.muonium.MuoniumSearch;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "com.muoniumplayer.MuoniumPlayerClient", remap = false)
abstract class MuoniumSearchMixin {
    @Redirect(method = "onClientTick", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/KeyMapping;consumeClick()Z"), require = 0)
    private boolean erbium$searchClick(KeyMapping mapping) {
        if (MuoniumSearch.isSearch(mapping)) {
            while (mapping.consumeClick()) {}
            return false;
        }
        return mapping.consumeClick();
    }
}
