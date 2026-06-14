package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzhks extends zzhwo implements zzhya {
    private static final zzhks zze;
    private static volatile zzhyh zzf;
    private int zza;
    private zzhku zzb;
    private int zzc;
    private int zzd;

    static {
        zzhks zzhksVar = new zzhks();
        zze = zzhksVar;
        zzhwo.zzbu(zzhks.class, zzhksVar);
    }

    private zzhks() {
    }

    public static zzhks zzd(zzhvi zzhviVar, zzhvy zzhvyVar) throws zzhxd {
        return (zzhks) zzhwo.zzbT(zze, zzhviVar, zzhvyVar);
    }

    public static zzhkr zze() {
        return (zzhkr) zze.zzbn();
    }

    public static zzhks zzg() {
        return zze;
    }

    public final zzhku zza() {
        zzhku zzhkuVar = this.zzb;
        return zzhkuVar == null ? zzhku.zzd() : zzhkuVar;
    }

    public final int zzb() {
        return this.zzc;
    }

    public final int zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    protected final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhwo.zzbv(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzhks();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzhkr(bArr);
        }
        if (iOrdinal == 5) {
            return zze;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhyh zzhwjVar = zzf;
        if (zzhwjVar == null) {
            synchronized (zzhks.class) {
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

    final /* synthetic */ void zzh(zzhku zzhkuVar) {
        zzhkuVar.getClass();
        this.zzb = zzhkuVar;
        this.zza |= 1;
    }

    final /* synthetic */ void zzi(int i10) {
        this.zzc = i10;
    }
}
