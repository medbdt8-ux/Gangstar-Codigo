package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
@zzn
public final class PendingPurchasesParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5940b;

    @zzn
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f5941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5942b;

        private Builder() {
        }

        @NonNull
        public PendingPurchasesParams build() {
            if (!this.f5941a) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            return new PendingPurchasesParams(true, this.f5942b);
        }

        @NonNull
        public Builder enableOneTimeProducts() {
            this.f5941a = true;
            return this;
        }

        @NonNull
        public Builder enablePrepaidPlans() {
            this.f5942b = true;
            return this;
        }
    }

    private PendingPurchasesParams(boolean z10, boolean z11) {
        this.f5939a = z10;
        this.f5940b = z11;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    boolean a() {
        return this.f5939a;
    }

    boolean b() {
        return this.f5940b;
    }
}
