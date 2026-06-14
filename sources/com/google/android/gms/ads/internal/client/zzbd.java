package com.google.android.gms.ads.internal.client;

import com.google.android.gms.internal.ads.zzbed;
import com.google.android.gms.internal.ads.zzbem;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzbes;

/* JADX INFO: loaded from: classes5.dex */
public final class zzbd {
    private static final zzbd zza = new zzbd();
    private final zzbem zzb;
    private final zzben zzc;
    private final zzbes zzd;
    private final zzbed zze;

    protected zzbd() {
        zzbem zzbemVar = new zzbem();
        zzben zzbenVar = new zzben();
        zzbes zzbesVar = new zzbes();
        zzbed zzbedVar = new zzbed();
        this.zzb = zzbemVar;
        this.zzc = zzbenVar;
        this.zzd = zzbesVar;
        this.zze = zzbedVar;
    }

    public static zzben zza() {
        return zza.zzc;
    }

    public static zzbem zzb() {
        return zza.zzb;
    }

    public static zzbes zzc() {
        return zza.zzd;
    }

    public static zzbed zzd() {
        return zza.zze;
    }
}
