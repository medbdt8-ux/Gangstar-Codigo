package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfzl {
    private final zzifb zza;
    private final zzifb zzb;
    private final ExecutorService zzc;
    private final zzifb zzd;
    private k0 zze = null;

    zzfzl(zzifb zzifbVar, zzifb zzifbVar2, ExecutorService executorService, zzifb zzifbVar3) {
        this.zza = zzifbVar;
        this.zzb = zzifbVar2;
        this.zzc = executorService;
        this.zzd = zzifbVar3;
    }

    public final synchronized k0 zza() {
        try {
            k0 k0Var = this.zze;
            if (k0Var != null) {
                return k0Var;
            }
            Set set = (Set) this.zzb.zzb();
            ArrayList arrayList = new ArrayList(set.size());
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((zzfzj) it.next()).zza());
            }
            zzgjd zzgjdVar = (zzgjd) this.zzd.zzb();
            k0 k0VarZzk = zzgui.zzk(zzgui.zzm(arrayList), zzfzk.zza, this.zzc);
            zzgjdVar.zze(2, k0VarZzk);
            this.zze = k0VarZzk;
            Iterator it2 = ((Set) this.zza.zzb()).iterator();
            while (it2.hasNext()) {
                ((zzfzj) it2.next()).zza();
            }
            k0 k0Var2 = this.zze;
            if (k0Var2 != null) {
                return k0Var2;
            }
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized k0 zzb() {
        k0 k0Var;
        k0Var = this.zze;
        if (k0Var == null) {
            throw null;
        }
        return k0Var;
    }
}
