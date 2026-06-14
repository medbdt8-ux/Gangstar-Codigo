package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzgvf extends zzgup {
    final /* synthetic */ zzgvh zza;
    private final zzgtp zzb;

    zzgvf(zzgvh zzgvhVar, zzgtp zzgtpVar) {
        Objects.requireNonNull(zzgvhVar);
        this.zza = zzgvhVar;
        this.zzb = zzgtpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgup
    final /* bridge */ /* synthetic */ Object zza() throws Exception {
        zzgtp zzgtpVar = this.zzb;
        k0 k0VarZza = zzgtpVar.zza();
        zzgmd.zzl(k0VarZza, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgtpVar);
        return k0VarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzgup
    final String zzc() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgup
    final boolean zzd() {
        return this.zza.isDone();
    }

    @Override // com.google.android.gms.internal.ads.zzgup
    final /* synthetic */ void zzf(Object obj) {
        this.zza.zzk((k0) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgup
    final void zzg(Throwable th) {
        this.zza.zzb(th);
    }
}
