package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzidi extends zzhwo implements zzhya {
    private static final zzidi zzc;
    private static volatile zzhyh zzd;
    private int zza;
    private String zzb = "";

    static {
        zzidi zzidiVar = new zzidi();
        zzc = zzidiVar;
        zzhwo.zzbu(zzidi.class, zzidiVar);
    }

    private zzidi() {
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new zzidi();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzidh(bArr);
        }
        if (iOrdinal == 5) {
            return zzc;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzd;
        if (zzhwjVar == null) {
            synchronized (zzidi.class) {
                try {
                    zzhwjVar = zzd;
                    if (zzhwjVar == null) {
                        zzhwjVar = new zzhwj(zzc);
                        zzd = zzhwjVar;
                    }
                } finally {
                }
            }
        }
        return zzhwjVar;
    }
}
