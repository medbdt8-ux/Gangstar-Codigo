package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface zzada {
    boolean zza(zzadb zzadbVar) throws IOException;

    default List zzb() {
        return zzgpe.zzi();
    }

    void zzc(zzadd zzaddVar);

    int zzd(zzadb zzadbVar, zzaea zzaeaVar) throws IOException;

    void zze(long j10, long j11);

    default zzada zzf() {
        return this;
    }
}
