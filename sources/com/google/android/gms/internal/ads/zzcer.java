package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
final class zzcer extends zzarb {
    static final zzcer zzb = new zzcer();

    zzcer() {
    }

    @Override // com.google.android.gms.internal.ads.zzarb
    public final zzarf zza(String str, byte[] bArr, String str2) {
        return "moov".equals(str) ? new zzarh() : "mvhd".equals(str) ? new zzari() : new zzarj(str);
    }
}
