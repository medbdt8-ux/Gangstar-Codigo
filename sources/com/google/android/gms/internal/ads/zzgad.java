package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzgad implements zzgtq {
    final /* synthetic */ zzgai zza;

    zzgad(zzgai zzgaiVar) {
        Objects.requireNonNull(zzgaiVar);
        this.zza = zzgaiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgtq
    public final /* bridge */ /* synthetic */ k0 zza(Object obj) throws Exception {
        zzgab zzgabVar = (zzgab) obj;
        if (zzgabVar != null) {
            return zzgui.zza(zzgabVar);
        }
        zzgai zzgaiVar = this.zza;
        zzgaiVar.zza().zzb(51);
        return zzgaiVar.zzd(2);
    }
}
