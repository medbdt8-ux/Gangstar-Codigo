package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzgdl implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;
    private final zzifq zzc;
    private final zzifq zzd;
    private final zzifq zze;

    private zzgdl(zzifq zzifqVar, zzifq zzifqVar2, zzifq zzifqVar3, zzifq zzifqVar4, zzifq zzifqVar5) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
        this.zzc = zzifqVar3;
        this.zzd = zzifqVar4;
        this.zze = zzifqVar5;
    }

    public static zzgdl zza(zzifq zzifqVar, zzifq zzifqVar2, zzifq zzifqVar3, zzifq zzifqVar4, zzifq zzifqVar5) {
        return new zzgdl(zzifqVar, zzifqVar2, zzifqVar3, zzifqVar4, zzifqVar5);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzgdk((zzauc) this.zza.zzb(), (zzgcd) this.zzb.zzb(), (Map) this.zzc.zzb(), (DisplayMetrics) this.zzd.zzb(), (zzgjd) this.zze.zzb());
    }
}
