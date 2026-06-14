package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
final class zzgpc extends zzgnd {
    private final zzgpe zza;

    zzgpc(zzgpe zzgpeVar, int i10) {
        super(zzgpeVar.size(), i10);
        this.zza = zzgpeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgnd
    protected final Object zza(int i10) {
        return this.zza.get(i10);
    }
}
