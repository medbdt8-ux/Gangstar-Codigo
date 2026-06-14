package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzavf extends zzhwo implements zzhya {
    private static final zzavf zze;
    private static volatile zzhyh zzf;
    private int zza;
    private long zzb;
    private long zzc;
    private long zzd;

    static {
        zzavf zzavfVar = new zzavf();
        zze = zzavfVar;
        zzhwo.zzbu(zzavf.class, zzavfVar);
    }

    private zzavf() {
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzavf();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzave(bArr);
        }
        if (iOrdinal == 5) {
            return zze;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzf;
        if (zzhwjVar == null) {
            synchronized (zzavf.class) {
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
