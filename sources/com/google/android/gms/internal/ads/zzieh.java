package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzieh extends zzhwo implements zzhya {
    private static final zzieh zzf;
    private static volatile zzhyh zzg;
    private int zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private zzhxa zze = zzhwo.zzbM();

    static {
        zzieh zziehVar = new zzieh();
        zzf = zziehVar;
        zzhwo.zzbu(zzieh.class, zziehVar);
    }

    private zzieh() {
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004\u001a", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new zzieh();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzieg(bArr);
        }
        if (iOrdinal == 5) {
            return zzf;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzg;
        if (zzhwjVar == null) {
            synchronized (zzieh.class) {
                try {
                    zzhwjVar = zzg;
                    if (zzhwjVar == null) {
                        zzhwjVar = new zzhwj(zzf);
                        zzg = zzhwjVar;
                    }
                } finally {
                }
            }
        }
        return zzhwjVar;
    }
}
