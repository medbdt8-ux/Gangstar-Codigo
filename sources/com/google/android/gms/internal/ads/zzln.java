package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface zzln extends zzli {
    String zzS();

    default long zzT(long j10, long j11) {
        if (zze() != 1) {
            return WorkRequest.MIN_BACKOFF_MILLIS;
        }
        if (zzY() || zzZ()) {
            return 1000000L;
        }
        return WorkRequest.MIN_BACKOFF_MILLIS;
    }

    default boolean zzU(long j10) {
        return false;
    }

    default void zzV(float f10, float f11) throws zzib {
    }

    default void zzW() {
    }

    void zzX(long j10, long j11) throws zzib;

    boolean zzY();

    boolean zzZ();

    int zza();

    zzlp zzb();

    void zzc(int i10, zzpc zzpcVar, zzdc zzdcVar);

    void zzcY() throws zzib;

    void zzcZ(zzv[] zzvVarArr, zzwk zzwkVar, long j10, long j11, zzuu zzuuVar) throws zzib;

    @Nullable
    zzko zzd();

    @Nullable
    zzwk zzda();

    boolean zzdb();

    int zze();

    void zzf(zzlq zzlqVar, zzv[] zzvVarArr, zzwk zzwkVar, long j10, boolean z10, boolean z11, long j11, long j12, zzuu zzuuVar) throws zzib;

    long zzk();

    void zzl();

    boolean zzm();

    void zzn() throws IOException;

    void zzo(zzbf zzbfVar);

    void zzp(long j10, boolean z10) throws zzib;

    void zzq();

    void zzr();

    void zzs();

    default void zzt() {
    }
}
