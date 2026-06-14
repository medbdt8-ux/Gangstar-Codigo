package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class zzeri implements zzexy {

    @Nullable
    @VisibleForTesting
    final ArrayList zza;

    public zzeri(@Nullable ArrayList arrayList) {
        this.zza = arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzexy
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        zzfhc.zzg(((zzcxq) obj).zza, "android_permissions", this.zza);
    }
}
