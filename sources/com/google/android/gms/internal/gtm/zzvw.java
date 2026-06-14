package com.google.android.gms.internal.gtm;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class zzvw extends zzvy {
    /* synthetic */ zzvw(zzvv zzvvVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.gtm.zzvy
    final <L> List<L> zza(Object obj, long j10) {
        zzvh zzvhVar = (zzvh) zzxy.zzf(obj, j10);
        if (zzvhVar.zzc()) {
            return zzvhVar;
        }
        int size = zzvhVar.size();
        zzvh zzvhVarZzd = zzvhVar.zzd(size == 0 ? 10 : size + size);
        zzxy.zzs(obj, j10, zzvhVarZzd);
        return zzvhVarZzd;
    }

    @Override // com.google.android.gms.internal.gtm.zzvy
    final void zzb(Object obj, long j10) {
        ((zzvh) zzxy.zzf(obj, j10)).zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.google.android.gms.internal.gtm.zzvh, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // com.google.android.gms.internal.gtm.zzvy
    final <E> void zzc(Object obj, Object obj2, long j10) {
        zzvh zzvhVar = (zzvh) zzxy.zzf(obj, j10);
        ?? r62 = (zzvh) zzxy.zzf(obj2, j10);
        int size = zzvhVar.size();
        int size2 = r62.size();
        ?? r02 = zzvhVar;
        r02 = zzvhVar;
        if (size > 0 && size2 > 0) {
            boolean zZzc = zzvhVar.zzc();
            ?? Zzd = zzvhVar;
            if (!zZzc) {
                Zzd = zzvhVar.zzd(size2 + size);
            }
            Zzd.addAll(r62);
            r02 = Zzd;
        }
        if (size > 0) {
            r62 = r02;
        }
        zzxy.zzs(obj, j10, r62);
    }

    private zzvw() {
        super(null);
    }
}
