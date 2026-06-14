package com.google.android.gms.games.internal;

/* JADX INFO: loaded from: classes5.dex */
public final class zzj {
    private boolean zza = false;
    private boolean zzb = false;
    private boolean zzc = false;

    private zzj() {
    }

    public final zzj zza(boolean z10) {
        this.zzc = true;
        return this;
    }

    public final zzj zzb(boolean z10) {
        this.zza = true;
        return this;
    }

    public final zzj zzc(boolean z10) {
        this.zzb = true;
        return this;
    }

    public final zzl zzd() {
        return new zzl(this);
    }

    /* synthetic */ zzj(zzi zziVar) {
    }
}
