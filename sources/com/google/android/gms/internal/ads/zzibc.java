package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzibc extends zzhwo implements zzhya {
    private static final zzibc zzf;
    private static volatile zzhyh zzg;
    private int zza;
    private zzibb zzc;
    private long zzd;
    private String zzb = "";
    private String zze = "";

    static {
        zzibc zzibcVar = new zzibc();
        zzf = zzibcVar;
        zzhwo.zzbu(zzibc.class, zzibcVar);
    }

    private zzibc() {
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဂ\u0002\u0004ဈ\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new zzibc();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zziaz(bArr);
        }
        if (iOrdinal == 5) {
            return zzf;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzg;
        if (zzhwjVar == null) {
            synchronized (zzibc.class) {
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
