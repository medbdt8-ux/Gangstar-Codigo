package com.google.android.gms.internal.measurement;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzgl {

    @Nullable
    @GuardedBy("GservicesDelegateSupplier.class")
    private static zzgk zza;

    public static synchronized zzgk zza() {
        try {
            if (zza == null) {
                zza(new zzgn());
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    private static synchronized void zza(zzgk zzgkVar) {
        if (zza == null) {
            zza = zzgkVar;
        } else {
            throw new IllegalStateException("init() already called");
        }
    }
}
