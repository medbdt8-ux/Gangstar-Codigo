package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
final class zzgvc implements Runnable {
    zzgve zza;

    zzgvc(zzgve zzgveVar) {
        this.zza = zzgveVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k0 k0VarZzf;
        zzgve zzgveVar = this.zza;
        if (zzgveVar == null || (k0VarZzf = zzgveVar.zzf()) == null) {
            return;
        }
        this.zza = null;
        if (k0VarZzf.isDone()) {
            zzgveVar.zzk(k0VarZzf);
            return;
        }
        try {
            ScheduledFuture scheduledFutureZzx = zzgveVar.zzx();
            zzgveVar.zzy(null);
            String string = "Timed out";
            if (scheduledFutureZzx != null) {
                try {
                    long jAbs = Math.abs(scheduledFutureZzx.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(jAbs).length() + 55);
                        sb2.append("Timed out");
                        sb2.append(" (timeout delayed by ");
                        sb2.append(jAbs);
                        sb2.append(" ms after scheduled time)");
                        string = sb2.toString();
                    }
                } catch (Throwable th) {
                    zzgveVar.zzb(new zzgvd(string, null));
                    throw th;
                }
            }
            String string2 = k0VarZzf.toString();
            StringBuilder sb3 = new StringBuilder(string.length() + 2 + string2.length());
            sb3.append(string);
            sb3.append(": ");
            sb3.append(string2);
            zzgveVar.zzb(new zzgvd(sb3.toString(), null));
        } finally {
            k0VarZzf.cancel(true);
        }
    }
}
