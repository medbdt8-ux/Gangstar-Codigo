package com.android.billingclient.api;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountIdentifiers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5864b;

    AccountIdentifiers(String str, String str2) {
        this.f5863a = str;
        this.f5864b = str2;
    }

    @Nullable
    public String getObfuscatedAccountId() {
        return this.f5863a;
    }

    @Nullable
    public String getObfuscatedProfileId() {
        return this.f5864b;
    }
}
