package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzhdo {
    final Map zza = new HashMap();
    final Map zzb = new HashMap();

    private zzhdo() {
    }

    public final zzhdo zza(Enum r22, Object obj) {
        this.zza.put(r22, obj);
        this.zzb.put(obj, r22);
        return this;
    }

    public final zzhdp zzb() {
        return new zzhdp(Collections.unmodifiableMap(this.zza), Collections.unmodifiableMap(this.zzb), null);
    }

    /* synthetic */ zzhdo(byte[] bArr) {
    }
}
