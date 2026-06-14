package com.android.billingclient.api;

import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public final class InAppMessageResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5938b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface InAppMessageResponseCode {
        public static final int NO_ACTION_NEEDED = 0;
        public static final int SUBSCRIPTION_STATUS_UPDATED = 1;
    }

    public InAppMessageResult(int i10, @Nullable String str) {
        this.f5937a = i10;
        this.f5938b = str;
    }

    @Nullable
    public String getPurchaseToken() {
        return this.f5938b;
    }

    public int getResponseCode() {
        return this.f5937a;
    }
}
