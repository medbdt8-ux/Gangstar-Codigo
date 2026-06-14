package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
final class zzhvx {
    private final Object zza;
    private final int zzb;

    zzhvx(Object obj, int i10) {
        this.zza = obj;
        this.zzb = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhvx)) {
            return false;
        }
        zzhvx zzhvxVar = (zzhvx) obj;
        return this.zza == zzhvxVar.zza && this.zzb == zzhvxVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
