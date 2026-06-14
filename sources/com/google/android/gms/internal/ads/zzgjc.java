package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzgjc implements zzguf {
    final /* synthetic */ zzgjb zza;

    zzgjc(zzgjd zzgjdVar, zzgjb zzgjbVar) {
        this.zza = zzgjbVar;
        Objects.requireNonNull(zzgjdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzguf
    public final void zza(Throwable th) {
        zzgjb zzgjbVar = this.zza;
        zzgjbVar.zzb(th);
        zzgjbVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzguf
    public final void zzb(Object obj) {
        this.zza.zzc();
    }
}
