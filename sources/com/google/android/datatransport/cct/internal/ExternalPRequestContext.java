package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.g;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class ExternalPRequestContext {

    public static abstract class a {
        @NonNull
        public abstract ExternalPRequestContext build();

        @NonNull
        public abstract a setOriginAssociatedProductId(@Nullable Integer num);
    }

    @NonNull
    public static a builder() {
        return new g.b();
    }

    @Nullable
    public abstract Integer getOriginAssociatedProductId();
}
