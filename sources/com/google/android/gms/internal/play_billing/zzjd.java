package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes6.dex */
public final class zzjd extends zzfi implements zzgm {
    private static final zzjd zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        zzjd zzjdVar = new zzjd();
        zzb = zzjdVar;
        zzfi.zzw(zzjd.class, zzjdVar);
    }

    private zzjd() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzfi
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzfi.zzt(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", zzjc.zza, "zzf"});
        }
        if (i11 == 3) {
            return new zzjd();
        }
        zzje zzjeVar = null;
        if (i11 == 4) {
            return new zzjb(zzjeVar);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
