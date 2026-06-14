package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzhca extends zzhcb {
    public zzhca(byte[] bArr) throws GeneralSecurityException {
        super(bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzhcb
    final zzhbz zza(byte[] bArr, int i10) throws InvalidKeyException {
        return new zzhby(bArr, i10);
    }
}
