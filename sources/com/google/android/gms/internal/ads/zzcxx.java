package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcxx {
    private final Context zza;
    private final zzfgn zzb;
    private final Bundle zzc;

    @Nullable
    private final zzfgg zzd;

    @Nullable
    private final zzcxp zze;

    @Nullable
    private final zzehp zzf;
    private final int zzg;

    /* synthetic */ zzcxx(zzcxw zzcxwVar, byte[] bArr) {
        this.zza = zzcxwVar.zzi();
        this.zzb = zzcxwVar.zzj();
        this.zzc = zzcxwVar.zzk();
        this.zzd = zzcxwVar.zzl();
        this.zze = zzcxwVar.zzm();
        this.zzf = zzcxwVar.zzn();
        this.zzg = zzcxwVar.zzo();
    }

    final zzcxw zza() {
        zzcxw zzcxwVar = new zzcxw();
        zzcxwVar.zza(this.zza);
        zzcxwVar.zzb(this.zzb);
        zzcxwVar.zzc(this.zzc);
        zzcxwVar.zzd(this.zze);
        zzcxwVar.zzg(this.zzf);
        return zzcxwVar;
    }

    final zzfgn zzb() {
        return this.zzb;
    }

    @Nullable
    final zzfgg zzc() {
        return this.zzd;
    }

    @Nullable
    final Bundle zzd() {
        return this.zzc;
    }

    @Nullable
    final zzcxp zze() {
        return this.zze;
    }

    final Context zzf(Context context) {
        return this.zza;
    }

    final zzehp zzg(String str) {
        zzehp zzehpVar = this.zzf;
        return zzehpVar != null ? zzehpVar : new zzehp(str);
    }

    final int zzh() {
        return this.zzg;
    }
}
