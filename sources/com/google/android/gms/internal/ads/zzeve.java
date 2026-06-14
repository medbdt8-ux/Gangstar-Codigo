package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzeve implements zzeya {
    private final zzgus zza;
    private final zzfgn zzb;

    zzeve(zzgus zzgusVar, zzfgn zzfgnVar) {
        this.zza = zzgusVar;
        this.zzb = zzfgnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final k0 zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzevd
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 21;
    }

    final /* synthetic */ zzevf zzc() {
        return new zzevf("requester_type_2".equals(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzc(this.zzb.zzd)));
    }
}
