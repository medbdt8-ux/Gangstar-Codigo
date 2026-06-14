package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes6.dex */
final class zzwb implements zzwi {
    private final zzwi[] zza;

    zzwb(zzwi... zzwiVarArr) {
        this.zza = zzwiVarArr;
    }

    @Override // com.google.android.gms.internal.gtm.zzwi
    public final zzwh zzb(Class<?> cls) {
        zzwi[] zzwiVarArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            zzwi zzwiVar = zzwiVarArr[i10];
            if (zzwiVar.zzc(cls)) {
                return zzwiVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }

    @Override // com.google.android.gms.internal.gtm.zzwi
    public final boolean zzc(Class<?> cls) {
        zzwi[] zzwiVarArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            if (zzwiVarArr[i10].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
