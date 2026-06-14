package io.odeeo.sdk.consent;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public enum ConsentType {
    Gdpr("Gdpr"),
    Ccpa("Ccpa");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f76704a;

    ConsentType(String str) {
        this.f76704a = str;
    }

    @NotNull
    public final String getValue() {
        return this.f76704a;
    }
}
