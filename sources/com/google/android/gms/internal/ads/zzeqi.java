package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.audiomob.sdk.data.responses.TimeValue;

/* JADX INFO: loaded from: classes6.dex */
public final class zzeqi implements zzexy {

    @Nullable
    private final String zza;

    public zzeqi(@Nullable String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzexy
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        ((zzcxq) obj).zza.putString(TimeValue.UNIT_MILLISECOND, this.zza);
    }
}
