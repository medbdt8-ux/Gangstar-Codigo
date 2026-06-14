package io.odeeo.sdk.consent;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public enum ConsentStringSource {
    Function("function"),
    Device("device"),
    None("");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f76702a;

    ConsentStringSource(String str) {
        this.f76702a = str;
    }

    @NotNull
    public final String getValue() {
        return this.f76702a;
    }
}
