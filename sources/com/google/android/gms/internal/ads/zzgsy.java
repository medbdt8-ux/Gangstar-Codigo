package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes6.dex */
final class zzgsy extends zzgta {
    zzgsy(k0 k0Var, Class cls, zzgtq zzgtqVar) {
        super(k0Var, cls, zzgtqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgta
    final /* synthetic */ void zze(Object obj) {
        zzk((k0) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgta
    final /* bridge */ /* synthetic */ Object zzf(Object obj, Throwable th) throws Exception {
        zzgtq zzgtqVar = (zzgtq) obj;
        k0 k0VarZza = zzgtqVar.zza(th);
        zzgmd.zzl(k0VarZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgtqVar);
        return k0VarZza;
    }
}
