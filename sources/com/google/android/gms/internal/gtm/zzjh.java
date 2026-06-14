package com.google.android.gms.internal.gtm;

import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
final class zzjh implements Runnable {
    final /* synthetic */ zzji zza;

    zzjh(zzji zzjiVar) {
        this.zza = zzjiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.zza.isEmpty()) {
            zzhl.zze("TagManagerBackend dispatch called without loaded container.");
            return;
        }
        Iterator it = this.zza.zza.values().iterator();
        while (it.hasNext()) {
            ((zzgq) it.next()).zzs();
        }
    }
}
