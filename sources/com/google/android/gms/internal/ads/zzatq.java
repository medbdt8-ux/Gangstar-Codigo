package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzatq extends zzhwo implements zzhya {
    private static final zzatq zzc;
    private static volatile zzhyh zzd;
    private int zza;
    private int zzb = 2;

    static {
        zzatq zzatqVar = new zzatq();
        zzc = zzatqVar;
        zzhwo.zzbu(zzatq.class, zzatqVar);
    }

    private zzatq() {
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zzc, "\u0004\u0001\u0000\u0001\u001b\u001b\u0001\u0000\u0000\u0000\u001b᠌\u0000", new Object[]{"zza", "zzb", zzatr.zza});
        }
        if (iOrdinal == 3) {
            return new zzatq();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzatp(bArr);
        }
        if (iOrdinal == 5) {
            return zzc;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzd;
        if (zzhwjVar == null) {
            synchronized (zzatq.class) {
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
