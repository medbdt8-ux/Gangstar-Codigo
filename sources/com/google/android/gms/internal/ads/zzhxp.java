package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
final class zzhxp implements zzhxx {
    private final zzhxx[] zza;

    zzhxp(zzhxx... zzhxxVarArr) {
        this.zza = zzhxxVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzhxx
    public final boolean zzb(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.zza[i10].zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzhxx
    public final zzhxw zzc(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            zzhxx zzhxxVar = this.zza[i10];
            if (zzhxxVar.zzb(cls)) {
                return zzhxxVar.zzc(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
