package com.android.billingclient.api;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@zzh
public final class ExternalOfferReportingDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5934a;

    ExternalOfferReportingDetails(String str) {
        this.f5934a = new JSONObject(str).optString("externalTransactionToken");
    }

    @NonNull
    public String getExternalTransactionToken() {
        return this.f5934a;
    }
}
