package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.audiomob.sdk.data.responses.TimeValue;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfaf {
    private final zzbxj zza;
    private final int zzb;

    public zzfaf(zzbxj zzbxjVar, int i10) {
        this.zza = zzbxjVar;
        this.zzb = i10;
    }

    public final String zza() {
        return this.zza.zzd;
    }

    public final String zzb() {
        return zzgmu.zza(this.zza.zza.getString(TimeValue.UNIT_MILLISECOND));
    }

    @Nullable
    public final PackageInfo zzc() {
        return this.zza.zzf;
    }

    public final List zzd() {
        return this.zza.zze;
    }

    public final String zze() {
        return this.zza.zzh;
    }

    public final int zzf() {
        return this.zzb;
    }

    final boolean zzg() {
        return this.zza.zzk;
    }

    final boolean zzh() {
        return this.zza.zzl;
    }

    final int zzi() {
        Bundle bundle = this.zza.zza.getBundle("extras");
        if (bundle != null && !bundle.isEmpty()) {
            switch (bundle.getString("query_info_type", "")) {
            }
            return -1;
        }
        return -1;
    }

    final int zzj() {
        return this.zza.zzo;
    }
}
