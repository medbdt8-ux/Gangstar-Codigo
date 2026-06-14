package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfpx {

    @SuppressLint({"StaticFieldLeak"})
    private static final zzfpx zza = new zzfpx();
    private Context zzb;

    private zzfpx() {
    }

    public static zzfpx zza() {
        return zza;
    }

    public final Context zzb() {
        return this.zzb;
    }

    public final void zzc(Context context) {
        this.zzb = context != null ? context.getApplicationContext() : null;
    }
}
