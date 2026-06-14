package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzceu implements Runnable {
    final /* synthetic */ zzcew zza;

    zzceu(zzcew zzcewVar) {
        Objects.requireNonNull(zzcewVar);
        this.zza = zzcewVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.ads.internal.zzt.zzB().zzd(this.zza);
    }
}
