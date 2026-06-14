package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class QueryPurchasesParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6022a;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f6023a;

        /* synthetic */ Builder(zzda zzdaVar) {
        }

        @NonNull
        public QueryPurchasesParams build() {
            if (this.f6023a != null) {
                return new QueryPurchasesParams(this, null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        @NonNull
        public Builder setProductType(@NonNull String str) {
            this.f6023a = str;
            return this;
        }
    }

    /* synthetic */ QueryPurchasesParams(Builder builder, zzda zzdaVar) {
        this.f6022a = builder.f6023a;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    @NonNull
    public final String zza() {
        return this.f6022a;
    }
}
