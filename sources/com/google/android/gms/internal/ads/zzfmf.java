package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfmf extends zzhwo implements zzhya {
    private static final zzfmf zzb;
    private static volatile zzhyh zzc;
    private boolean zza;

    static {
        zzfmf zzfmfVar = new zzfmf();
        zzb = zzfmfVar;
        zzhwo.zzbu(zzfmf.class, zzfmfVar);
    }

    private zzfmf() {
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"zza"});
        }
        if (iOrdinal == 3) {
            return new zzfmf();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzfme(bArr);
        }
        if (iOrdinal == 5) {
            return zzb;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzc;
        if (zzhwjVar == null) {
            synchronized (zzfmf.class) {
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
