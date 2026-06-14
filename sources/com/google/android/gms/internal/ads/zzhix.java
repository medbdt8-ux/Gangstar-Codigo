package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzhix extends zzhwo implements zzhya {
    private static final zzhix zze;
    private static volatile zzhyh zzf;
    private int zza;
    private int zzb;
    private zzhjb zzc;
    private zzhkq zzd;

    static {
        zzhix zzhixVar = new zzhix();
        zze = zzhixVar;
        zzhwo.zzbu(zzhix.class, zzhixVar);
    }

    private zzhix() {
    }

    public static zzhix zzd(zzhvi zzhviVar, zzhvy zzhvyVar) throws zzhxd {
        return (zzhix) zzhwo.zzbT(zze, zzhviVar, zzhvyVar);
    }

    public static zzhiw zze() {
        return (zzhiw) zze.zzbn();
    }

    public static zzhyh zzg() {
        return zze.zzbd();
    }

    public final int zza() {
        return this.zzb;
    }

    public final zzhjb zzb() {
        zzhjb zzhjbVar = this.zzc;
        return zzhjbVar == null ? zzhjb.zze() : zzhjbVar;
    }

    public final zzhkq zzc() {
        zzhkq zzhkqVar = this.zzd;
        return zzhkqVar == null ? zzhkq.zzg() : zzhkqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzhix();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzhiw(bArr);
        }
        if (iOrdinal == 5) {
            return zze;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzf;
        if (zzhwjVar == null) {
            synchronized (zzhix.class) {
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

    final /* synthetic */ void zzh(zzhjb zzhjbVar) {
        zzhjbVar.getClass();
        this.zzc = zzhjbVar;
        this.zza |= 1;
    }

    final /* synthetic */ void zzi(zzhkq zzhkqVar) {
        zzhkqVar.getClass();
        this.zzd = zzhkqVar;
        this.zza |= 2;
    }
}
