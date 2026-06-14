package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes6.dex */
final class zzgtf extends zzgth {
    zzgtf(k0 k0Var, zzgtq zzgtqVar) {
        super(k0Var, zzgtqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgth
    final /* synthetic */ void zze(Object obj) {
        zzk((k0) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgth
    final /* bridge */ /* synthetic */ Object zzf(Object obj, Object obj2) throws Exception {
        zzgtq zzgtqVar = (zzgtq) obj;
        k0 k0VarZza = zzgtqVar.zza(obj2);
        zzgmd.zzl(k0VarZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgtqVar);
        return k0VarZza;
    }
}
