package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzibp extends zzhwo implements zzhya {
    private static final zzibp zze;
    private static volatile zzhyh zzf;
    private int zza;
    private int zzb;
    private zzhvi zzc;
    private zzhvi zzd;

    static {
        zzibp zzibpVar = new zzibp();
        zze = zzibpVar;
        zzhwo.zzbu(zzibp.class, zzibpVar);
    }

    private zzibp() {
        zzhvi zzhviVar = zzhvi.zzb;
        this.zzc = zzhviVar;
        this.zzd = zzhviVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzibp();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzibo(bArr);
        }
        if (iOrdinal == 5) {
            return zze;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzf;
        if (zzhwjVar == null) {
            synchronized (zzibp.class) {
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
