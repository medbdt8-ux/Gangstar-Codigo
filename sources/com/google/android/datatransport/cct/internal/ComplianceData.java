package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.e;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class ComplianceData {

    public enum ProductIdOrigin {
        NOT_SET(0),
        EVENT_OVERRIDE(5);


        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final SparseArray f20539c;
        private final int value;

        static {
            ProductIdOrigin productIdOrigin = NOT_SET;
            ProductIdOrigin productIdOrigin2 = EVENT_OVERRIDE;
            SparseArray sparseArray = new SparseArray();
            f20539c = sparseArray;
            sparseArray.put(0, productIdOrigin);
            sparseArray.put(5, productIdOrigin2);
        }

        ProductIdOrigin(int i10) {
            this.value = i10;
        }

        @Nullable
        public static ProductIdOrigin forNumber(int i10) {
            return (ProductIdOrigin) f20539c.get(i10);
        }

        public int getValue() {
            return this.value;
        }
    }

    public static abstract class a {
        @NonNull
        public abstract ComplianceData build();

        @NonNull
        public abstract a setPrivacyContext(@Nullable ExternalPrivacyContext externalPrivacyContext);

        @NonNull
        public abstract a setProductIdOrigin(@Nullable ProductIdOrigin productIdOrigin);
    }

    @NonNull
    public static a builder() {
        return new e.b();
    }

    @Nullable
    public abstract ExternalPrivacyContext getPrivacyContext();

    @Nullable
    public abstract ProductIdOrigin getProductIdOrigin();
}
