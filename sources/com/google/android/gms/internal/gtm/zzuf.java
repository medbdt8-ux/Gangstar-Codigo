package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes6.dex */
public final class zzuf extends zzuz<zzuf, zzuc> implements zzwl {
    private static final zzuf zza;
    private int zze;
    private long zzh;
    private long zzi;
    private double zzj;
    private byte zzm = 2;
    private zzvh<zzue> zzf = zzwu.zze();
    private String zzg = "";
    private zztd zzk = zztd.zzb;
    private String zzl = "";

    static {
        zzuf zzufVar = new zzuf();
        zza = zzufVar;
        zzuz.zzak(zzuf.class, zzufVar);
    }

    private zzuf() {
    }

    @Override // com.google.android.gms.internal.gtm.zzuz
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i11 == 2) {
            return new zzwv(zza, "\u0001\u0007\u0000\u0001\u0002\b\u0007\u0000\u0001\u0001\u0002Л\u0003ဈ\u0000\u0004ဃ\u0001\u0005ဂ\u0002\u0006က\u0003\u0007ည\u0004\bဈ\u0005", new Object[]{"zze", "zzf", zzue.class, "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new zzuf();
        }
        zztq zztqVar = null;
        if (i11 == 4) {
            return new zzuc(zztqVar);
        }
        if (i11 == 5) {
            return zza;
        }
        this.zzm = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
