package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzatv extends zzhwo implements zzhya {
    private static final zzatv zzg;
    private static volatile zzhyh zzh;
    private int zza;
    private boolean zzb;
    private int zzc = 5000;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;

    static {
        zzatv zzatvVar = new zzatv();
        zzg = zzatvVar;
        zzhwo.zzbu(zzatv.class, zzatvVar);
    }

    private zzatv() {
    }

    public static zzatv zzg() {
        return zzg;
    }

    public final boolean zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zzc;
    }

    public final boolean zzc() {
        return this.zzd;
    }

    public final boolean zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zzg, "\u0004\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001ဇ\u0000\u0003င\u0001\u0004ဇ\u0002\u0005ဇ\u0003\u0006ဇ\u0004", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new zzatv();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzatu(bArr);
        }
        if (iOrdinal == 5) {
            return zzg;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzh;
        if (zzhwjVar == null) {
            synchronized (zzatv.class) {
                try {
                    zzhwjVar = zzh;
                    if (zzhwjVar == null) {
                        zzhwjVar = new zzhwj(zzg);
                        zzh = zzhwjVar;
                    }
                } finally {
                }
            }
        }
        return zzhwjVar;
    }

    public final boolean zze() {
        return this.zzf;
    }
}
