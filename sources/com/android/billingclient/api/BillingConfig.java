package com.android.billingclient.api;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@zzi
public final class BillingConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5901a;

    BillingConfig(String str) {
        this.f5901a = new JSONObject(str).optString("countryCode");
    }

    @NonNull
    public String getCountryCode() {
        return this.f5901a;
    }
}
