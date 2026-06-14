package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.f;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class ExperimentIds {

    public static abstract class a {
        @NonNull
        public abstract ExperimentIds build();

        @NonNull
        public abstract a setClearBlob(@Nullable byte[] bArr);

        @NonNull
        public abstract a setEncryptedBlob(@Nullable byte[] bArr);
    }

    @NonNull
    public static a builder() {
        return new f.b();
    }

    @Nullable
    public abstract byte[] getClearBlob();

    @Nullable
    public abstract byte[] getEncryptedBlob();
}
