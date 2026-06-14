package com.android.billingclient.api;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class QueryProductDetailsParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.zzbt f6013a;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.gms.internal.play_billing.zzbt f6014a;

        /* synthetic */ Builder(zzcy zzcyVar) {
        }

        @NonNull
        public QueryProductDetailsParams build() {
            if (this.f6014a != null) {
                return new QueryProductDetailsParams(this, null);
            }
            throw new IllegalArgumentException("Product list must be set to a non empty list.");
        }

        @NonNull
        public Builder setProductList(@NonNull List<Product> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            for (Product product : list) {
                if (!"play_pass_subs".equals(product.zzb())) {
                    hashSet.add(product.zzb());
                }
            }
            if (hashSet.size() > 1) {
                throw new IllegalArgumentException("All products should be of the same product type.");
            }
            this.f6014a = com.google.android.gms.internal.play_billing.zzbt.zzj(list);
            return this;
        }
    }

    public static class Product {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f6015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f6016b;

        public static class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f6017a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f6018b;

            /* synthetic */ Builder(zzcy zzcyVar) {
            }

            @NonNull
            public Product build() {
                if ("first_party".equals(this.f6018b)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.f6017a == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                }
                if (this.f6018b != null) {
                    return new Product(this, null);
                }
                throw new IllegalArgumentException("Product type must be provided.");
            }

            @NonNull
            public Builder setProductId(@NonNull String str) {
                this.f6017a = str;
                return this;
            }

            @NonNull
            public Builder setProductType(@NonNull String str) {
                this.f6018b = str;
                return this;
            }
        }

        /* synthetic */ Product(Builder builder, zzcy zzcyVar) {
            this.f6015a = builder.f6017a;
            this.f6016b = builder.f6018b;
        }

        @NonNull
        public static Builder newBuilder() {
            return new Builder(null);
        }

        @NonNull
        public final String zza() {
            return this.f6015a;
        }

        @NonNull
        public final String zzb() {
            return this.f6016b;
        }
    }

    /* synthetic */ QueryProductDetailsParams(Builder builder, zzcy zzcyVar) {
        this.f6013a = builder.f6014a;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    public final com.google.android.gms.internal.play_billing.zzbt zza() {
        return this.f6013a;
    }

    @NonNull
    public final String zzb() {
        return ((Product) this.f6013a.get(0)).zzb();
    }
}
