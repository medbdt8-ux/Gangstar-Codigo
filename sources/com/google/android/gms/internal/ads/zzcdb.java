package com.google.android.gms.internal.ads;

import com.ironsource.C3500g8;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzcdb implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzcdf zzb;

    zzcdb(zzcdf zzcdfVar, boolean z10) {
        this.zza = z10;
        Objects.requireNonNull(zzcdfVar);
        this.zzb = zzcdfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzI("windowVisibilityChanged", new String[]{C3500g8.f37205k, String.valueOf(this.zza)});
    }
}
