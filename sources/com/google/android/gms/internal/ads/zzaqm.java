package com.google.android.gms.internal.ads;

import java.io.File;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzaqm implements zzaqp {
    final /* synthetic */ File zza;

    zzaqm(zzaqq zzaqqVar, File file) {
        this.zza = file;
        Objects.requireNonNull(zzaqqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final File zza() {
        return this.zza;
    }
}
