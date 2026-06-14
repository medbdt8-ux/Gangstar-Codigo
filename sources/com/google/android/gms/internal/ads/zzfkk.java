package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzfkk {
    private static final k0 zza = zzgui.zza(null);
    private final zzgus zzb;
    private final ScheduledExecutorService zzc;
    private final zzfkl zzd;

    public zzfkk(zzgus zzgusVar, ScheduledExecutorService scheduledExecutorService, zzfkl zzfklVar) {
        this.zzb = zzgusVar;
        this.zzc = scheduledExecutorService;
        this.zzd = zzfklVar;
    }

    public final zzfkj zza(Object obj, k0 k0Var) {
        return new zzfkj(this, obj, null, k0Var, Collections.singletonList(k0Var), k0Var, null);
    }

    public final zzfkb zzb(Object obj, k0... k0VarArr) {
        return new zzfkb(this, obj, Arrays.asList(k0VarArr), null);
    }

    protected abstract String zzc(Object obj);

    final /* synthetic */ zzgus zze() {
        return this.zzb;
    }

    final /* synthetic */ ScheduledExecutorService zzf() {
        return this.zzc;
    }

    final /* synthetic */ zzfkl zzg() {
        return this.zzd;
    }
}
