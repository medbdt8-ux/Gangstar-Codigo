package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzezz implements zzeya {
    final zzgus zza;
    final List zzb;

    public zzezz(zzbee zzbeeVar, zzgus zzgusVar, List list) {
        this.zza = zzgusVar;
        this.zzb = list;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final k0 zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzezy
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new zzfaa(this.zza.zzb);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 48;
    }
}
