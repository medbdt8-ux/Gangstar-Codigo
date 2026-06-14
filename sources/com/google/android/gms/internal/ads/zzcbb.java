package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcbb {
    public final k0 zza(Context context, int i10) {
        zzcca zzccaVar = new zzcca();
        com.google.android.gms.ads.internal.client.zzbb.zza();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzy(context)) {
            zzcbv.zza.execute(new zzcba(this, context, zzccaVar));
        }
        return zzccaVar;
    }
}
