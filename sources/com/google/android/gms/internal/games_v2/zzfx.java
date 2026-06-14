package com.google.android.gms.internal.games_v2;

/* JADX INFO: loaded from: classes6.dex */
final class zzfx extends zzfs {
    private final zzfz zza;

    zzfx(zzfz zzfzVar, int i10) {
        super(zzfzVar.size(), i10);
        this.zza = zzfzVar;
    }

    @Override // com.google.android.gms.internal.games_v2.zzfs
    protected final Object zza(int i10) {
        return this.zza.get(i10);
    }
}
