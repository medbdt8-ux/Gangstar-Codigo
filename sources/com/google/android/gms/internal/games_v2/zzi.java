package com.google.android.gms.internal.games_v2;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class zzi implements Api.ApiOptions.Optional {
    public final int zza;

    @Nullable
    public final String zzb;

    /* synthetic */ zzi(int i10, String str, zzh zzhVar) {
        this.zza = i10;
        this.zzb = str;
    }

    public static zzg zza() {
        return new zzg(null);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzi)) {
            return false;
        }
        zzi zziVar = (zzi) obj;
        return this.zza == zziVar.zza && Objects.equal(this.zzb, zziVar.zzb);
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zza), this.zzb);
    }
}
