package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
abstract class zzafr {
    protected final zzaem zza;

    protected zzafr(zzaem zzaemVar) {
        this.zza = zzaemVar;
    }

    protected abstract boolean zza(zzeg zzegVar) throws zzat;

    protected abstract boolean zzb(zzeg zzegVar, long j10) throws zzat;

    public final boolean zzf(zzeg zzegVar, long j10) throws zzat {
        return zza(zzegVar) && zzb(zzegVar, j10);
    }
}
