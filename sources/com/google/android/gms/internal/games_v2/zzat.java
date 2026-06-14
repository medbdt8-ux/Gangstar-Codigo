package com.google.android.gms.internal.games_v2;

import android.app.Application;
import androidx.compose.animation.core.a;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class zzat {
    private static final AtomicReference zza = new AtomicReference();
    private final zzas zzb;
    private final zzav zzc;

    zzat(Application application, zzav zzavVar) {
        this.zzb = new zzas(this, application, null);
        this.zzc = zzavVar;
    }

    static zzat zza(Application application) {
        AtomicReference atomicReference = zza;
        zzat zzatVar = (zzat) atomicReference.get();
        if (zzatVar != null) {
            return zzatVar;
        }
        zzat zzatVar2 = new zzat(application, zzax.zza(application));
        while (!a.a(atomicReference, null, zzatVar2) && atomicReference.get() == null) {
        }
        return (zzat) Preconditions.checkNotNull((zzat) zza.get());
    }

    public final void zzc() {
        zzfg.zza("AutomaticGamesAuthenticator", "startWatching()");
        zzas.zza(this.zzb);
    }
}
