package com.google.android.gms.internal.ads;

import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public final class zzghb implements zzifh {
    private final zzifq zza;

    private zzghb(zzifq zzifqVar) {
        this.zza = zzifqVar;
    }

    public static zzghb zza(zzifq zzifqVar) {
        return new zzghb(zzifqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new File(new File((File) this.zza.zzb(), "dgd"), "pmtd");
    }
}
