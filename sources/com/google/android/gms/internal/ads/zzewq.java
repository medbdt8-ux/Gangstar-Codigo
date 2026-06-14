package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes6.dex */
public final class zzewq implements zzeya {

    @Nullable
    private final Bundle zza;

    zzewq(@Nullable Bundle bundle) {
        this.zza = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final k0 zza() {
        return zzgui.zza(new zzewr(this.zza));
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 30;
    }
}
