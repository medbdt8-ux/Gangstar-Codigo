package com.google.android.gms.internal.games_v2;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzab {
    private final Handler zza;
    private boolean zzc;
    final Object zzb = new Object();
    private final HashMap zzd = new HashMap();

    public zzab(Looper looper, int i10) {
        this.zza = new zzfl(looper);
    }

    static /* bridge */ /* synthetic */ void zzb(zzab zzabVar) {
        synchronized (zzabVar.zzb) {
            zzabVar.zzc = false;
            zzabVar.zzd();
        }
    }

    protected abstract void zza(String str, int i10);

    public final void zzc(String str, int i10) {
        synchronized (this.zzb) {
            try {
                if (!this.zzc) {
                    this.zzc = true;
                    this.zza.postDelayed(new zzaa(this), 1000L);
                }
                AtomicInteger atomicInteger = (AtomicInteger) this.zzd.get(str);
                if (atomicInteger == null) {
                    atomicInteger = new AtomicInteger();
                    this.zzd.put(str, atomicInteger);
                }
                atomicInteger.addAndGet(i10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzd() {
        synchronized (this.zzb) {
            try {
                for (Map.Entry entry : this.zzd.entrySet()) {
                    zza((String) entry.getKey(), ((AtomicInteger) entry.getValue()).get());
                }
                this.zzd.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
