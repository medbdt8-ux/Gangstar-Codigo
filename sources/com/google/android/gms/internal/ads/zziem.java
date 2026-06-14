package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zziem extends zzhwo implements zzhya {
    private static final zziem zzd;
    private static volatile zzhyh zze;
    private int zza;
    private String zzb = "";
    private zzhxa zzc = zzhwo.zzbM();

    static {
        zziem zziemVar = new zziem();
        zzd = zziemVar;
        zzhwo.zzbu(zziem.class, zziemVar);
    }

    private zziem() {
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zza", "zzb", "zzc", zziek.class});
        }
        if (iOrdinal == 3) {
            return new zziem();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zziel(bArr);
        }
        if (iOrdinal == 5) {
            return zzd;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zze;
        if (zzhwjVar == null) {
            synchronized (zziem.class) {
                try {
                    zzhwjVar = zze;
                    if (zzhwjVar == null) {
                        zzhwjVar = new zzhwj(zzd);
                        zze = zzhwjVar;
                    }
                } finally {
                }
            }
        }
        return zzhwjVar;
    }
}
