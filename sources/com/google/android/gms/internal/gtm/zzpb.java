package com.google.android.gms.internal.gtm;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzpb extends zzjv {
    private final com.google.android.gms.tagmanager.zzcp zza;
    private final zzhy zzb;

    public zzpb(com.google.android.gms.tagmanager.zzcp zzcpVar, zzhy zzhyVar) {
        this.zza = zzcpVar;
        this.zzb = zzhyVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z10;
        boolean z11 = true;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        if (length == 1) {
            z10 = true;
        } else if (length == 2) {
            length = 2;
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        zzqw<?> zzqwVar = length > 1 ? zzqwVarArr[1] : zzra.zze;
        zzra zzraVar = zzra.zze;
        if (zzqwVar != zzraVar && !(zzqwVar instanceof zzre)) {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        zzgx zzgxVarZza = this.zzb.zza();
        try {
            this.zza.zzc(zzgxVarZza.zzc(), ((zzrh) zzqwVarArr[0]).zzk(), zzqwVar != zzraVar ? zzri.zza(((zzre) zzqwVar).zzi()) : null, zzgxVarZza.currentTimeMillis());
        } catch (RemoteException e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            zzhl.zza(strValueOf.length() != 0 ? "Error calling measurement proxy:".concat(strValueOf) : new String("Error calling measurement proxy:"));
        }
        return zzra.zze;
    }
}
