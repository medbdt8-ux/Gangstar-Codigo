package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes6.dex */
final class zzgtm extends zzgtl {
    private static final AtomicReferenceFieldUpdater zza = AtomicReferenceFieldUpdater.newUpdater(zzgto.class, Set.class, "seenExceptionsField");
    private static final AtomicIntegerFieldUpdater zzb = AtomicIntegerFieldUpdater.newUpdater(zzgto.class, "remainingField");

    private zzgtm() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgtl
    final void zza(zzgto zzgtoVar, Set set, Set set2) {
        androidx.concurrent.futures.a.a(zza, zzgtoVar, null, set2);
    }

    @Override // com.google.android.gms.internal.ads.zzgtl
    final int zzb(zzgto zzgtoVar) {
        return zzb.decrementAndGet(zzgtoVar);
    }

    /* synthetic */ zzgtm(byte[] bArr) {
        super(null);
    }
}
