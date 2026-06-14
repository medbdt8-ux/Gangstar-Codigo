package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzauf extends zzhwo implements zzhya {
    private static final zzauf zzc;
    private static volatile zzhyh zzd;
    private int zza;
    private int zzb;

    static {
        zzauf zzaufVar = new zzauf();
        zzc = zzaufVar;
        zzhwo.zzbu(zzauf.class, zzaufVar);
    }

    private zzauf() {
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zza", "zzb", zzaui.zza});
        }
        if (iOrdinal == 3) {
            return new zzauf();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzaue(bArr);
        }
        if (iOrdinal == 5) {
            return zzc;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzd;
        if (zzhwjVar == null) {
            synchronized (zzauf.class) {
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
