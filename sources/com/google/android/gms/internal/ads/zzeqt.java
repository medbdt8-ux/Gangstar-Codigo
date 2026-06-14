package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes6.dex */
public final class zzeqt implements zzexy {
    private final Bundle zza;

    @VisibleForTesting
    zzeqt(Bundle bundle) {
        this.zza = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzexy
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        Bundle bundle = this.zza;
        zzcxq zzcxqVar = (zzcxq) obj;
        if (bundle.isEmpty()) {
            return;
        }
        zzcxqVar.zza.putBundle("installed_adapter_data", bundle);
    }
}
