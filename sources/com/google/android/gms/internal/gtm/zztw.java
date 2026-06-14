package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes6.dex */
public final class zztw extends zzuv<zztw, zztr> implements zzwl {
    private static final zztw zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private int zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzn;
    private boolean zzp;
    private byte zzr = 2;
    private zzvh<zztv> zzm = zzwu.zze();
    private boolean zzo = true;
    private zzvh<zzuf> zzq = zzwu.zze();

    static {
        zztw zztwVar = new zztw();
        zze = zztwVar;
        zzuz.zzak(zztw.class, zztwVar);
    }

    private zztw() {
    }

    public static zztw zze() {
        return zze;
    }

    @Override // com.google.android.gms.internal.gtm.zzuz
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzr);
        }
        if (i11 == 2) {
            return new zzwv(zze, "\u0001\u000b\u0000\u0001\u0001ϧ\u000b\u0000\u0002\u0001\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဇ\u0004\u0005ဇ\u0003\u0006ဌ\u0002\nဇ\u0005\u000b\u001b\fဇ\u0006\rဇ\u0007\u000eဇ\bϧЛ", new Object[]{"zzf", "zzg", zzts.zza, "zzh", "zzk", "zzj", "zzi", zztt.zza, "zzl", "zzm", zztv.class, "zzn", "zzo", "zzp", "zzq", zzuf.class});
        }
        if (i11 == 3) {
            return new zztw();
        }
        zztq zztqVar = null;
        if (i11 == 4) {
            return new zztr(zztqVar);
        }
        if (i11 == 5) {
            return zze;
        }
        this.zzr = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
