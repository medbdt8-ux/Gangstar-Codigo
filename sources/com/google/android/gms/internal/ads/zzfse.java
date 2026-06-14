package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes6.dex */
@VisibleForTesting
final class zzfse implements zzfsh {
    private static final zzauz zza;

    static {
        zzauc zzaucVarZzj = zzauz.zzj();
        zzaucVarZzj.zzo(ExifInterface.LONGITUDE_EAST);
        zza = (zzauz) zzaucVarZzj.zzbu();
    }

    zzfse() {
    }

    @Override // com.google.android.gms.internal.ads.zzfsh
    public final zzauz zza() {
        return zza;
    }
}
