package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zziek extends zzhwo implements zzhya {
    private static final zziek zze;
    private static volatile zzhyh zzf;
    private int zza;
    private String zzb = "";
    private int zzc;
    private int zzd;

    static {
        zziek zziekVar = new zziek();
        zze = zziekVar;
        zzhwo.zzbu(zziek.class, zziekVar);
    }

    private zziek() {
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"zza", "zzb", "zzc", zzien.zza, "zzd"});
        }
        if (iOrdinal == 3) {
            return new zziek();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zziej(bArr);
        }
        if (iOrdinal == 5) {
            return zze;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzf;
        if (zzhwjVar == null) {
            synchronized (zziek.class) {
                try {
                    zzhwjVar = zzf;
                    if (zzhwjVar == null) {
                        zzhwjVar = new zzhwj(zze);
                        zzf = zzhwjVar;
                    }
                } finally {
                }
            }
        }
        return zzhwjVar;
    }
}
