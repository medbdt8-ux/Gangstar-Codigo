package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzhpo {
    static {
        int i10 = zzhlv.zza;
        try {
            zza();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zzhol.zzc();
        zzhop.zzc();
        zzhnj.zza(true);
        zzhpb.zza(true);
        zzhpn.zza(true);
        if (zzhcz.zza()) {
            return;
        }
        zzhnr.zza(true);
    }
}
