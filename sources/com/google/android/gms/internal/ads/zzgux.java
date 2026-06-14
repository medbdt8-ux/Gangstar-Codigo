package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgtb;
import com.ironsource.C3411b4;

/* JADX INFO: loaded from: classes6.dex */
final class zzgux extends zzgtb.zzf implements Runnable {
    private final Runnable zza;

    zzgux(Runnable runnable) {
        runnable.getClass();
        this.zza = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.run();
        } catch (Throwable th) {
            zzb(th);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgtb
    protected final String zzd() {
        String string = this.zza.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 7);
        sb2.append("task=[");
        sb2.append(string);
        sb2.append(C3411b4.j.f36702e);
        return sb2.toString();
    }
}
