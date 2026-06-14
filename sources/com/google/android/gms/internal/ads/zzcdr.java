package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes6.dex */
public interface zzcdr extends zzciq, zzcit, zzbot {
    Context getContext();

    void setBackgroundColor(int i10);

    void zzA(int i10);

    void zzB(int i10);

    @Nullable
    zzcdg zzdr();

    void zzds(boolean z10);

    @Nullable
    zzcie zzh();

    @Nullable
    zzbfg zzi();

    @Nullable
    Activity zzj();

    @Nullable
    com.google.android.gms.ads.internal.zza zzk();

    void zzl();

    String zzm();

    @Nullable
    String zzn();

    void zzo(int i10);

    int zzp();

    zzbfh zzq();

    @Nullable
    zzcfe zzr(String str);

    VersionInfoParcel zzs();

    void zzt(String str, zzcfe zzcfeVar);

    void zzu(boolean z10, long j10);

    void zzv(int i10);

    void zzw(zzcie zzcieVar);

    int zzx();

    int zzy();

    void zzz();
}
