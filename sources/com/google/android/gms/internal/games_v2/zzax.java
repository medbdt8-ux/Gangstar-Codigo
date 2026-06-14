package com.google.android.gms.internal.games_v2;

import android.app.Application;
import androidx.compose.animation.core.a;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class zzax {
    private static final AtomicReference zza = new AtomicReference();

    public static zzav zza(Application application) {
        AtomicReference atomicReference = zza;
        zzav zzavVar = (zzav) atomicReference.get();
        if (zzavVar != null) {
            return zzavVar;
        }
        zzg zzgVarZza = zzi.zza();
        zzgVarZza.zza(9);
        zzgVarZza.zzb(application.getPackageName());
        zzi zziVarZzc = zzgVarZza.zzc();
        com.google.android.gms.games.internal.zzg zzgVarZzb = com.google.android.gms.games.internal.zzg.zzb(application);
        zzbl zzblVar = new zzbl(application, zzgVarZzb, com.google.android.gms.games.internal.v2.resolution.zzb.zza(), new zzbp(application, zzgVarZzb, new zzaw(application, zziVarZzc)));
        while (!a.a(atomicReference, null, zzblVar) && atomicReference.get() == null) {
        }
        return (zzav) Preconditions.checkNotNull((zzav) zza.get());
    }
}
