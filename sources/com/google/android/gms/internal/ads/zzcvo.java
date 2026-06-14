package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcvo implements com.google.android.gms.ads.internal.client.zza {
    private final zzcvs zza;
    private final zzfgn zzb;

    zzcvo(zzcvs zzcvsVar, zzfgn zzfgnVar) {
        this.zza = zzcvsVar;
        this.zzb = zzfgnVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        this.zza.zza(this.zzb.zzg);
    }
}
