package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzhqk implements zzgwl {
    private zzhqk(zzgwl zzgwlVar, byte[] bArr, byte[] bArr2) {
    }

    public static zzgwl zzb(zzhei zzheiVar) throws GeneralSecurityException {
        zzhfw zzhfwVarZzc = zzheiVar.zzc(zzgvr.zza());
        return new zzhqk((zzgwl) zzhdw.zza().zzc(zzhfwVarZzc.zzg(), zzgwl.class).zza(zzhfwVarZzc.zzb()), zzhql.zzc(zzhfwVarZzc), zzhql.zzd(zzhfwVarZzc));
    }

    @Override // com.google.android.gms.internal.ads.zzgwl
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
