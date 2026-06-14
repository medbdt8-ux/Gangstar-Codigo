package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzezv implements zzeya {
    public zzezv(zzcay zzcayVar, zzgus zzgusVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final k0 zza() {
        final k0 k0VarZza = zzgui.zza(null);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzgt)).booleanValue()) {
            k0VarZza = zzgui.zza(null);
        }
        final k0 k0VarZza2 = zzgui.zza(null);
        return zzgui.zzo(k0VarZza, k0VarZza2).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzezu
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new zzezw((String) k0VarZza.get(), (String) k0VarZza2.get());
            }
        }, zzcbv.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 47;
    }
}
