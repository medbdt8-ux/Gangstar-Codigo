package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzhhg {
    static {
        int i10 = zzhlv.zza;
        try {
            zza();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zzhhm.zzc();
        zzhgu.zzc();
        zzhhb.zza(true);
        if (zzhcz.zza()) {
            return;
        }
        zzhgo.zza(true);
    }
}
