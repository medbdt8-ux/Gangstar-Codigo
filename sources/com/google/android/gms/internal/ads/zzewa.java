package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.k0;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzewa implements zzeya {
    private final zzgus zza;
    private final zzfgn zzb;

    @Nullable
    private final PackageInfo zzc;
    private final com.google.android.gms.ads.internal.util.zzg zzd;

    public zzewa(zzgus zzgusVar, zzfgn zzfgnVar, @Nullable PackageInfo packageInfo, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zza = zzgusVar;
        this.zzb = zzfgnVar;
        this.zzc = packageInfo;
        this.zzd = zzgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final k0 zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzevz
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 26;
    }

    final /* synthetic */ zzewb zzc() {
        return new zzewb(this.zzb, this.zzc, this.zzd);
    }
}
