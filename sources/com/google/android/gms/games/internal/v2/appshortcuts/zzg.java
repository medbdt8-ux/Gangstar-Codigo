package com.google.android.gms.games.internal.v2.appshortcuts;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
public class zzg {
    /* synthetic */ zzg(zzf zzfVar) {
    }

    public static zzg zzd(Context context) {
        return Build.VERSION.SDK_INT < 25 ? new zza() : new zze(context);
    }

    public void zzc() {
    }
}
