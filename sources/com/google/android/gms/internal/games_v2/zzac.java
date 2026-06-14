package com.google.android.gms.internal.games_v2;

import androidx.compose.animation.core.a;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzac {
    private final AtomicReference zza = new AtomicReference();

    protected abstract zzab zza();

    public final void zzb() {
        zzab zzabVar = (zzab) this.zza.get();
        if (zzabVar != null) {
            zzabVar.zzd();
        }
    }

    public final void zzc(String str, int i10) {
        zzab zzabVar = (zzab) this.zza.get();
        if (zzabVar == null) {
            zzab zzabVarZza = zza();
            AtomicReference atomicReference = this.zza;
            while (true) {
                if (a.a(atomicReference, null, zzabVarZza)) {
                    zzabVar = zzabVarZza;
                    break;
                } else if (atomicReference.get() != null) {
                    zzabVar = (zzab) this.zza.get();
                    break;
                }
            }
        }
        zzabVar.zzc(str, i10);
    }
}
