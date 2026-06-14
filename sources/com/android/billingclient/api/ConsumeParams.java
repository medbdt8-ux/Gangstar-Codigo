package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ConsumeParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5932a;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f5933a;

        /* synthetic */ Builder(zzck zzckVar) {
        }

        @NonNull
        public ConsumeParams build() {
            String str = this.f5933a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            ConsumeParams consumeParams = new ConsumeParams(null);
            consumeParams.f5932a = str;
            return consumeParams;
        }

        @NonNull
        public Builder setPurchaseToken(@NonNull String str) {
            this.f5933a = str;
            return this;
        }
    }

    /* synthetic */ ConsumeParams(zzck zzckVar) {
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    @NonNull
    public String getPurchaseToken() {
        return this.f5932a;
    }
}
