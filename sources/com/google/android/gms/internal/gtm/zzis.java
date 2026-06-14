package com.google.android.gms.internal.gtm;

import android.os.Bundle;

/* JADX INFO: loaded from: classes6.dex */
final class zzis extends com.google.android.gms.tagmanager.zzci {
    final /* synthetic */ zzje zza;

    zzis(zzje zzjeVar) {
        this.zza = zzjeVar;
    }

    @Override // com.google.android.gms.tagmanager.zzcj
    public final void zze(String str, String str2, Bundle bundle, long j10) {
        if (str.endsWith("+gtm")) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 4);
        sb2.append(str);
        sb2.append("+gtm");
        this.zza.zzh.execute(new zzir(this, str2, bundle, sb2.toString(), j10, str));
    }
}
