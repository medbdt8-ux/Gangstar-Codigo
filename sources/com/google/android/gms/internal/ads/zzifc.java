package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class zzifc {
    final LinkedHashMap zza;

    zzifc(int i10) {
        this.zza = zzife.zzc(i10);
    }

    final zzifc zza(Object obj, zzifq zzifqVar) {
        zzifp.zza(obj, "key");
        zzifp.zza(zzifqVar, IronSourceConstants.EVENTS_PROVIDER);
        this.zza.put(obj, zzifqVar);
        return this;
    }
}
