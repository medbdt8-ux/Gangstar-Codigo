package com.google.android.gms.internal.gtm;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* JADX INFO: loaded from: classes6.dex */
final class zzix implements ComponentCallbacks2 {
    final /* synthetic */ zzje zza;

    zzix(zzje zzjeVar) {
        this.zza = zzjeVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 == 20) {
            this.zza.zzh.execute(new zziw(this));
        }
    }
}
