package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zziay extends zzhwo implements zzhya {
    private static final zziay zzc;
    private static volatile zzhyh zzd;
    private int zza;
    private String zzb = "";

    static {
        zziay zziayVar = new zziay();
        zzc = zziayVar;
        zzhwo.zzbu(zziay.class, zziayVar);
    }

    private zziay() {
    }

    public static zziax zzc() {
        return (zziax) zzc.zzbn();
    }

    final /* synthetic */ void zzd(String str) {
        this.zza |= 1;
        this.zzb = str;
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
            return new zziay();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zziax(bArr);
        }
        if (iOrdinal == 5) {
            return zzc;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzd;
        if (zzhwjVar == null) {
            synchronized (zziay.class) {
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
