package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.h;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class ExternalPrivacyContext {

    public static abstract class a {
        @NonNull
        public abstract ExternalPrivacyContext build();

        @NonNull
        public abstract a setPrequest(@Nullable ExternalPRequestContext externalPRequestContext);
    }

    @NonNull
    public static a builder() {
        return new h.b();
    }

    @Nullable
    public abstract ExternalPRequestContext getPrequest();
}
