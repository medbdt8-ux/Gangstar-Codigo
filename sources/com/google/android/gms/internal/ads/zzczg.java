package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class zzczg extends zzdem {
    private boolean zzb;

    public zzczg(Set set) {
        super(set);
        this.zzb = false;
    }

    public final synchronized void zza() {
        if (this.zzb) {
            return;
        }
        zzs(zzczf.zza);
        this.zzb = true;
    }
}
