package com.vungle.ads.internal.privacy;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public enum PrivacyConsent {
    UNKNOWN("unknown"),
    OPT_IN("opted_in"),
    OPT_OUT("opted_out");


    @NotNull
    private final String value;

    PrivacyConsent(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
