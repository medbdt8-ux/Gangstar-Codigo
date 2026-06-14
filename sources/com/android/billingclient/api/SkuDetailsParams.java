package com.android.billingclient.api;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class SkuDetailsParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f6027b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f6028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f6029b;

        /* synthetic */ Builder(zzdb zzdbVar) {
        }

        @NonNull
        public SkuDetailsParams build() {
            String str = this.f6028a;
            if (str == null) {
                throw new IllegalArgumentException("SKU type must be set");
            }
            if (this.f6029b == null) {
                throw new IllegalArgumentException("SKU list must be set");
            }
            SkuDetailsParams skuDetailsParams = new SkuDetailsParams();
            skuDetailsParams.f6026a = str;
            skuDetailsParams.f6027b = this.f6029b;
            return skuDetailsParams;
        }

        @NonNull
        public Builder setSkusList(@NonNull List<String> list) {
            this.f6029b = new ArrayList(list);
            return this;
        }

        @NonNull
        public Builder setType(@NonNull String str) {
            this.f6028a = str;
            return this;
        }
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    @NonNull
    public String getSkuType() {
        return this.f6026a;
    }

    @NonNull
    public List<String> getSkusList() {
        return this.f6027b;
    }
}
