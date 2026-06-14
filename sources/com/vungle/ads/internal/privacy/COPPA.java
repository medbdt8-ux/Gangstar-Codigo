package com.vungle.ads.internal.privacy;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public enum COPPA {
    COPPA_ENABLED(Boolean.TRUE),
    COPPA_DISABLED(Boolean.FALSE),
    COPPA_NOTSET(null);


    @Nullable
    private final Boolean value;

    COPPA(Boolean bool) {
        this.value = bool;
    }

    @Nullable
    public final Boolean getValue() {
        return this.value;
    }
}
