package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzdgz {
    private final List zza;
    private final zzfng zzb;

    @Nullable
    private final com.google.android.gms.ads.internal.util.client.zzv zzc;
    private boolean zzd;

    public zzdgz(zzffu zzffuVar, zzfng zzfngVar) {
        this.zza = zzffuVar.zzp;
        this.zzb = zzfngVar;
        this.zzc = zzffuVar.zzax;
    }

    public final void zza() {
        if (this.zzd) {
            return;
        }
        this.zzb.zza(this.zza, this.zzc);
        this.zzd = true;
    }
}
