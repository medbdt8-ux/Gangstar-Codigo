package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfmc extends zzhwo implements zzhya {
    private static final zzfmc zzb;
    private static volatile zzhyh zzc;
    private String zza = "";

    static {
        zzfmc zzfmcVar = new zzfmc();
        zzb = zzfmcVar;
        zzhwo.zzbu(zzfmc.class, zzfmcVar);
    }

    private zzfmc() {
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zza"});
        }
        if (iOrdinal == 3) {
            return new zzfmc();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzfmb(bArr);
        }
        if (iOrdinal == 5) {
            return zzb;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzc;
        if (zzhwjVar == null) {
            synchronized (zzfmc.class) {
                try {
                    zzhwjVar = zzc;
                    if (zzhwjVar == null) {
                        zzhwjVar = new zzhwj(zzb);
                        zzc = zzhwjVar;
                    }
                } finally {
                }
            }
        }
        return zzhwjVar;
    }
}
