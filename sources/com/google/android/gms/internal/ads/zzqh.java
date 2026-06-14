package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public interface zzqh {
    void zzA();

    default void zzB() {
    }

    void zza(zzqe zzqeVar);

    default void zzb(@Nullable zzpc zzpcVar) {
    }

    default void zzc(zzdc zzdcVar) {
    }

    boolean zzd(zzv zzvVar);

    int zze(zzv zzvVar);

    default zzpl zzf(zzv zzvVar) {
        throw null;
    }

    long zzg(boolean z10);

    void zzh(zzv zzvVar, int i10, @Nullable int[] iArr) throws zzqc;

    void zzi();

    void zzj();

    boolean zzk(ByteBuffer byteBuffer, long j10, int i10) throws zzqg, zzqd;

    void zzl() throws zzqg;

    boolean zzm();

    boolean zzn();

    void zzo(zzav zzavVar);

    zzav zzp();

    void zzq(boolean z10);

    void zzr(zzd zzdVar);

    void zzs(int i10);

    void zzt(zze zzeVar);

    default void zzu(@Nullable AudioDeviceInfo audioDeviceInfo) {
    }

    long zzv();

    @RequiresApi(29)
    default void zzw(int i10, int i11) {
    }

    void zzx(float f10);

    void zzy();

    void zzz();
}
