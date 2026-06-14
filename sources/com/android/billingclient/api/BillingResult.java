package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class BillingResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5928c;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f5929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5930b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f5931c = "";

        /* synthetic */ Builder(zzci zzciVar) {
        }

        @NonNull
        public BillingResult build() {
            BillingResult billingResult = new BillingResult();
            billingResult.f5926a = this.f5929a;
            billingResult.f5927b = this.f5930b;
            billingResult.f5928c = this.f5931c;
            return billingResult;
        }

        @NonNull
        public Builder setDebugMessage(@NonNull String str) {
            this.f5931c = str;
            return this;
        }

        @NonNull
        @zzk
        public Builder setOnPurchasesUpdatedSubResponseCode(int i10) {
            this.f5930b = i10;
            return this;
        }

        @NonNull
        public Builder setResponseCode(int i10) {
            this.f5929a = i10;
            return this;
        }
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    @NonNull
    public String getDebugMessage() {
        return this.f5928c;
    }

    @zzk
    public int getOnPurchasesUpdatedSubResponseCode() {
        return this.f5927b;
    }

    public int getResponseCode() {
        return this.f5926a;
    }

    @NonNull
    public String toString() {
        return "Response Code: " + com.google.android.gms.internal.play_billing.zzc.zzk(this.f5926a) + ", Debug Message: " + this.f5928c;
    }
}
