package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class QueryPurchaseHistoryParams {

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f6021a;

        /* synthetic */ Builder(zzcz zzczVar) {
        }

        @NonNull
        public QueryPurchaseHistoryParams build() {
            if (this.f6021a != null) {
                return new QueryPurchaseHistoryParams(this, null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        @NonNull
        public Builder setProductType(@NonNull String str) {
            this.f6021a = str;
            return this;
        }
    }

    /* synthetic */ QueryPurchaseHistoryParams(Builder builder, zzcz zzczVar) {
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }
}
