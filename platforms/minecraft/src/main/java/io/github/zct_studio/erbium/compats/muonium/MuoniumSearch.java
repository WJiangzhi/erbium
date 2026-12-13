// SPDX-License-Identifier: MPL-2.0
// Copyright (c) 2026 ZCT Studio

package io.github.zct_studio.erbium.compats.muonium;

import net.minecraft.client.KeyMapping;

public final class MuoniumSearch {
    private MuoniumSearch() {}

    public static boolean isSearch(KeyMapping mapping) {
        return mapping != null && "key.muonium.quick_search".equals(mapping.getName());
    }

    public static void toggle() {
        try {
            Class.forName("com.muoniumplayer.core.screens.ncm.IslandSearchOverlay")
                .getMethod("toggle").invoke(null);
        } catch (ReflectiveOperationException | LinkageError failure) {
            System.getLogger("Erbium").log(System.Logger.Level.WARNING,
                "Could not activate MuoniumPlayer search", failure);
        }
    }
}
