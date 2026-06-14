package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes6.dex */
public final class zzehl implements zzehk {

    @VisibleForTesting
    public final zzehk zza;
    private final zzglu zzb;

    public zzehl(zzehk zzehkVar, zzglu zzgluVar) {
        this.zza = zzehkVar;
        this.zzb = zzgluVar;
    }

    @Override // com.google.android.gms.internal.ads.zzehk
    public final boolean zza(zzfgf zzfgfVar, zzffu zzffuVar) {
        return this.zza.zza(zzfgfVar, zzffuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzehk
    public final k0 zzb(zzfgf zzfgfVar, zzffu zzffuVar) {
        return zzgui.zzk(this.zza.zzb(zzfgfVar, zzffuVar), this.zzb, zzcbv.zza);
    }
}
