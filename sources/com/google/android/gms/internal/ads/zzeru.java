package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.k0;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzeru implements zzeya {
    private final zzgus zza;
    private final VersionInfoParcel zzb;

    zzeru(VersionInfoParcel versionInfoParcel, zzgus zzgusVar) {
        this.zzb = versionInfoParcel;
        this.zza = zzgusVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final k0 zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzert
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 54;
    }

    final /* synthetic */ zzerv zzc() {
        return zzerv.zzc(this.zzb);
    }
}
