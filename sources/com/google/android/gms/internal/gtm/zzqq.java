package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzqq {
    private final Integer zza;
    private final Object zzb;
    private final List<Integer> zzc = new ArrayList();
    private boolean zzd = false;

    public zzqq(int i10, Object obj) {
        this.zza = Integer.valueOf(i10);
        this.zzb = obj;
    }

    public final zzqq zza(int i10) {
        this.zzc.add(Integer.valueOf(i10));
        return this;
    }

    public final zzqq zzb(boolean z10) {
        this.zzd = true;
        return this;
    }

    public final zzqs zzc() {
        Preconditions.checkNotNull(this.zza);
        Preconditions.checkNotNull(this.zzb);
        return new zzqs(this.zza, this.zzb, this.zzc, this.zzd, null);
    }
}
