package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.facebook.internal.security.CertificateUtil;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcfn extends zzcfe implements zzcdh {
    public static final /* synthetic */ int zzd = 0;
    private zzcdi zze;
    private String zzf;
    private boolean zzg;
    private boolean zzh;
    private zzcew zzi;
    private long zzj;
    private long zzk;

    public zzcfn(zzcdr zzcdrVar, zzcdq zzcdqVar) {
        super(zzcdrVar);
        zzcgg zzcggVar = new zzcgg(zzcdrVar.getContext(), zzcdqVar, (zzcdr) this.zzc.get(), null);
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh("ExoPlayerAdapter initialized.");
        this.zze = zzcggVar;
        zzcggVar.zzs(this);
    }

    protected static final String zzc(String str) {
        return "cache:".concat(String.valueOf(com.google.android.gms.ads.internal.util.client.zzf.zzf(str)));
    }

    private final void zzd(long j10) {
        com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfl
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws Throwable {
                this.zza.zzb();
            }
        }, j10);
    }

    private static String zzx(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + length + 1 + String.valueOf(message).length());
        sb2.append(str);
        sb2.append("/");
        sb2.append(canonicalName);
        sb2.append(CertificateUtil.DELIMITER);
        sb2.append(message);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzcfe, com.google.android.gms.common.api.Releasable
    public final void release() {
        zzcdi zzcdiVar = this.zze;
        if (zzcdiVar != null) {
            zzcdiVar.zzs(null);
            this.zze.zzt();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcdh
    public final void zzD() {
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Precache onRenderedFirstFrame");
    }

    public final zzcdi zza() {
        synchronized (this) {
            this.zzh = true;
            notify();
        }
        this.zze.zzs(null);
        zzcdi zzcdiVar = this.zze;
        this.zze = null;
        return zzcdiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ void zzb() throws Throwable {
        String str;
        zzcfn zzcfnVar;
        zzcfn zzcfnVar2;
        long jLongValue;
        long jIntValue;
        boolean zBooleanValue;
        zzcfn zzcfnVar3;
        long j10;
        long j11;
        String str2;
        zzcfn zzcfnVar4;
        long j12;
        String strZzc = zzc(this.zzf);
        try {
            jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzS)).longValue() * 1000;
            jIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzv)).intValue();
            zzbel zzbelVar = zzbeu.zzch;
            zzbes zzbesVarZzc = com.google.android.gms.ads.internal.client.zzbd.zzc();
            zBooleanValue = ((Boolean) zzbesVarZzc.zzd(zzbelVar)).booleanValue();
            try {
            } catch (Throwable th) {
                th = th;
                zzcfnVar = zBooleanValue;
                str = zzbesVarZzc;
            }
        } catch (Exception e10) {
            e = e10;
            str = strZzc;
            zzcfnVar = this;
        }
        synchronized (this) {
            try {
                if (com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis() - this.zzj > jLongValue) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(jLongValue).length() + 27);
                    sb2.append("Timeout reached. Limit: ");
                    sb2.append(jLongValue);
                    sb2.append(" ms");
                    throw new IOException(sb2.toString());
                }
                if (this.zzg) {
                    throw new IOException("Abort requested before buffering finished. ");
                }
                if (!this.zzh) {
                    if (!this.zze.zzB()) {
                        throw new IOException("ExoPlayer was released during preloading.");
                    }
                    long jZzH = this.zze.zzH();
                    if (jZzH > 0) {
                        long jZzN = this.zze.zzN();
                        if (jZzN != this.zzk) {
                            try {
                                j11 = jIntValue;
                                str2 = strZzc;
                            } catch (Throwable th2) {
                                th = th2;
                                str2 = strZzc;
                                zzcfnVar4 = this;
                            }
                            try {
                                zzm(this.zzf, strZzc, jZzN, jZzH, jZzN > 0, zBooleanValue ? this.zze.zzI() : -1L, zBooleanValue ? this.zze.zzJ() : -1L, zBooleanValue ? this.zze.zzK() : -1L, zzcdi.zzP(), zzcdi.zzQ());
                                zzcfnVar4 = this;
                                j10 = jZzN;
                                try {
                                    zzcfnVar4.zzk = j10;
                                    j12 = jZzH;
                                    zzcfnVar4 = zzcfnVar4;
                                } catch (Throwable th3) {
                                    th = th3;
                                    str = str2;
                                    zzcfnVar = zzcfnVar4;
                                    try {
                                        throw th;
                                    } catch (Exception e11) {
                                        e = e11;
                                        String str3 = zzcfnVar.zzf;
                                        String message = e.getMessage();
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 34 + String.valueOf(message).length());
                                        sb3.append("Failed to preload url ");
                                        sb3.append(str3);
                                        sb3.append(" Exception: ");
                                        sb3.append(message);
                                        String string = sb3.toString();
                                        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                                        com.google.android.gms.ads.internal.util.client.zzo.zzi(string);
                                        com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "VideoStreamExoPlayerCache.preload");
                                        release();
                                        zzcfnVar.zzq(zzcfnVar.zzf, str, "error", zzx("error", e));
                                        zzcfnVar2 = zzcfnVar;
                                        com.google.android.gms.ads.internal.zzt.zzB().zzd(zzcfnVar2.zzi);
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                zzcfnVar4 = this;
                                str = str2;
                                zzcfnVar = zzcfnVar4;
                                throw th;
                            }
                        } else {
                            j10 = jZzN;
                            j11 = jIntValue;
                            str2 = strZzc;
                            zzcfnVar4 = this;
                            j12 = jZzH;
                        }
                        if (j10 >= j12) {
                            zzcfnVar4.zzp(zzcfnVar4.zzf, str2, j12);
                            zzcfnVar2 = zzcfnVar4;
                        } else {
                            long jZzO = zzcfnVar4.zze.zzO();
                            zzcfnVar3 = zzcfnVar4;
                            if (jZzO >= j11) {
                                zzcfnVar3 = zzcfnVar4;
                                if (j10 > 0) {
                                    zzcfnVar2 = zzcfnVar4;
                                }
                            }
                        }
                    } else {
                        zzcfnVar3 = this;
                    }
                    zzcfnVar3.zzd(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzT)).longValue());
                    return;
                }
                zzcfnVar2 = this;
                com.google.android.gms.ads.internal.zzt.zzB().zzd(zzcfnVar2.zzi);
            } catch (Throwable th5) {
                th = th5;
                str = strZzc;
                zzcfnVar = this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcfe
    public final boolean zze(String str) {
        return zzf(str, new String[]{str});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.google.android.gms.internal.ads.zzcdr] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.google.android.gms.internal.ads.zzcfe, com.google.android.gms.internal.ads.zzcfn] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.google.android.gms.internal.ads.zzcfn] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.gms.internal.ads.zzcfe] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11, types: [int] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.StringBuilder] */
    @Override // com.google.android.gms.internal.ads.zzcfe
    public final boolean zzf(String str, String[] strArr) throws Throwable {
        ?? r62;
        String str2;
        ?? r52;
        Clock clock;
        long j10;
        long j11;
        ?? r63;
        ?? r53;
        String str3;
        String str4;
        long j12;
        long j13;
        long j14;
        String str5;
        long j15;
        ?? r15 = this;
        ?? r13 = str;
        r15.zzf = r13;
        String strZzc = zzc(str);
        String str6 = " ms";
        String str7 = "Timeout reached. Limit: ";
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i10 = 0; i10 < strArr.length; i10++) {
                uriArr[i10] = Uri.parse(strArr[i10]);
            }
            r15.zze.zzq(uriArr, r15.zzb);
            ?? r02 = (zzcdr) r15.zzc.get();
            if (r02 != 0) {
                r02.zzt(strZzc, r15);
            }
            Clock clockZzk = com.google.android.gms.ads.internal.zzt.zzk();
            long jCurrentTimeMillis = clockZzk.currentTimeMillis();
            long jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzT)).longValue();
            long jLongValue2 = ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzS)).longValue() * 1000;
            long jIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzv)).intValue();
            boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzch)).booleanValue();
            long j16 = -1;
            long j17 = jLongValue2;
            r13 = r13;
            r15 = r15;
            while (true) {
                synchronized (this) {
                    try {
                        if (clockZzk.currentTimeMillis() - jCurrentTimeMillis > j17) {
                            long j18 = j17;
                            StringBuilder sb2 = new StringBuilder(String.valueOf(j18).length() + 27);
                            sb2.append(str7);
                            sb2.append(j18);
                            sb2.append(str6);
                            throw new IOException(sb2.toString());
                        }
                        if (r15.zzg) {
                            throw new IOException("Abort requested before buffering finished. ");
                        }
                        if (r15.zzh) {
                            break;
                        }
                        if (!r15.zze.zzB()) {
                            throw new IOException("ExoPlayer was released during preloading.");
                        }
                        String str8 = str6;
                        String str9 = str7;
                        long jZzH = r15.zze.zzH();
                        if (jZzH > 0) {
                            long jZzN = r15.zze.zzN();
                            if (jZzN != j16) {
                                try {
                                    j10 = jIntValue;
                                    j13 = j17;
                                    long j19 = jZzH;
                                    j14 = jLongValue;
                                    clock = clockZzk;
                                    str3 = str9;
                                    str4 = str8;
                                    str5 = strZzc;
                                    try {
                                        zzm(str, strZzc, jZzN, j19, jZzN > 0, zBooleanValue ? r15.zze.zzI() : -1L, zBooleanValue ? r15.zze.zzJ() : -1L, zBooleanValue ? r15.zze.zzK() : -1L, zzcdi.zzP(), zzcdi.zzQ());
                                        j16 = jZzN;
                                        j15 = jZzH;
                                        r63 = j19;
                                    } catch (Throwable th) {
                                        th = th;
                                        r52 = this;
                                        r62 = str;
                                        str2 = str5;
                                        try {
                                            throw th;
                                        } catch (Exception e10) {
                                            e = e10;
                                            String message = e.getMessage();
                                            ?? sb3 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length());
                                            sb3.append("Failed to preload url ");
                                            sb3.append(r62);
                                            sb3.append(" Exception: ");
                                            sb3.append(message);
                                            String string = sb3.toString();
                                            int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                                            com.google.android.gms.ads.internal.util.client.zzo.zzi(string);
                                            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "VideoStreamExoPlayerCache.preload");
                                            release();
                                            r52.zzq(r62, str2, "error", zzx("error", e));
                                            return false;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    str5 = strZzc;
                                }
                            } else {
                                clock = clockZzk;
                                j10 = jIntValue;
                                j13 = j17;
                                j14 = jLongValue;
                                str5 = strZzc;
                                str3 = str9;
                                str4 = str8;
                                j15 = jZzH;
                                r63 = j17;
                            }
                            r53 = (jZzN > j15 ? 1 : (jZzN == j15 ? 0 : -1));
                            if (r53 >= 0) {
                                zzp(str, str5, j15);
                            } else {
                                try {
                                    zzcfn zzcfnVar = this;
                                    r63 = str;
                                    str2 = str5;
                                    if (zzcfnVar.zze.zzO() < j10 || jZzN <= 0) {
                                        j12 = j14;
                                        r53 = zzcfnVar;
                                        j11 = j13;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    r52 = r53;
                                    r62 = r63;
                                    throw th;
                                }
                            }
                        } else {
                            clock = clockZzk;
                            j10 = jIntValue;
                            j11 = j17;
                            r63 = r13;
                            str2 = strZzc;
                            r53 = r15;
                            str3 = str9;
                            str4 = str8;
                            j12 = jLongValue;
                        }
                        try {
                            r53.wait(j12);
                        } catch (InterruptedException unused) {
                            throw new IOException("Wait interrupted.");
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r62 = r13;
                        str2 = strZzc;
                        r52 = r15;
                    }
                }
                str7 = str3;
                jLongValue = j12;
                r15 = r53;
                r13 = r63;
                strZzc = str2;
                str6 = str4;
                jIntValue = j10;
                j17 = j11;
                clockZzk = clock;
            }
            return true;
        } catch (Exception e11) {
            e = e11;
            r62 = r13;
            str2 = strZzc;
            r52 = r15;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcfe
    public final boolean zzg(String str, String[] strArr, zzcew zzcewVar) {
        this.zzf = str;
        this.zzi = zzcewVar;
        String strZzc = zzc(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i10 = 0; i10 < strArr.length; i10++) {
                uriArr[i10] = Uri.parse(strArr[i10]);
            }
            this.zze.zzq(uriArr, this.zzb);
            zzcdr zzcdrVar = (zzcdr) this.zzc.get();
            if (zzcdrVar != null) {
                zzcdrVar.zzt(strZzc, this);
            }
            this.zzj = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
            this.zzk = -1L;
            zzd(0L);
            return true;
        } catch (Exception e10) {
            String message = e10.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length());
            sb2.append("Failed to preload url ");
            sb2.append(str);
            sb2.append(" Exception: ");
            sb2.append(message);
            String string = sb2.toString();
            int i11 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(string);
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e10, "VideoStreamExoPlayerCache.preload");
            release();
            zzq(str, strZzc, "error", zzx("error", e10));
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcfe
    public final void zzh(int i10) {
        this.zze.zzG(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcfe
    public final void zzi(int i10) {
        this.zze.zzF(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcfe
    public final void zzj(int i10) {
        this.zze.zzy(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcfe
    public final void zzk(int i10) {
        this.zze.zzz(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcfe
    public final void zzl() {
        synchronized (this) {
            this.zzg = true;
            notify();
            release();
        }
        String str = this.zzf;
        if (str != null) {
            zzq(this.zzf, zzc(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcdh
    public final void zzr(final boolean z10, final long j10) {
        final zzcdr zzcdrVar = (zzcdr) this.zzc.get();
        if (zzcdrVar != null) {
            zzcbv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfm
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcdrVar.zzu(z10, j10);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcdh
    public final void zzs(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzcdh
    public final void zzt(int i10, int i11) {
    }

    @Override // com.google.android.gms.internal.ads.zzcdh
    public final void zzu(String str, Exception exc) {
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Precache error", exc);
        com.google.android.gms.ads.internal.zzt.zzh().zzh(exc, "VideoStreamExoPlayerCache.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzcdh
    public final void zzv(String str, Exception exc) {
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Precache exception", exc);
        com.google.android.gms.ads.internal.zzt.zzh().zzh(exc, "VideoStreamExoPlayerCache.onException");
    }
}
