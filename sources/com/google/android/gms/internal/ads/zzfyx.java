package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class zzfyx implements zzfyr {
    private final int zza;
    private final byte[] zzb;

    zzfyx(int i10, byte[] bArr) {
        this.zza = i10;
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzfyr
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfyr
    public final String zzb() throws IOException {
        return new String(this.zzb);
    }
}
