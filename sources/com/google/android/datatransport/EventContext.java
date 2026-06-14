package com.google.android.datatransport;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.b;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class EventContext {

    public static abstract class a {
        @NonNull
        public abstract EventContext build();

        @NonNull
        public abstract a setExperimentIdsClear(byte[] bArr);

        @NonNull
        public abstract a setExperimentIdsEncrypted(byte[] bArr);

        @NonNull
        public abstract a setPseudonymousId(String str);
    }

    public static a builder() {
        return new b.C0291b();
    }

    @Nullable
    public abstract byte[] getExperimentIdsClear();

    @Nullable
    public abstract byte[] getExperimentIdsEncrypted();

    @Nullable
    public abstract String getPseudonymousId();
}
