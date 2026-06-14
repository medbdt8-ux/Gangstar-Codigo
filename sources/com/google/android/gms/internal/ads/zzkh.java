package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.work.WorkRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzkh implements Handler.Callback, zzur, zzyq, zzld, zzhy, zzlh, zzhp, zzaax {
    private static final long zza = zzep.zzp(WorkRequest.MIN_BACKOFF_MILLIS);
    private zzlv zzA;
    private boolean zzC;
    private boolean zzD;

    @Nullable
    private zzkg zzE;
    private int zzF;
    private zzlf zzG;
    private zzke zzH;
    private boolean zzI;
    private boolean zzK;
    private boolean zzL;
    private boolean zzN;
    private boolean zzQ;
    private int zzR;

    @Nullable
    private zzkg zzS;
    private long zzT;
    private long zzU;
    private int zzV;
    private boolean zzW;

    @Nullable
    private zzib zzX;
    private zzil zzZ;
    private boolean zzab;
    private final zzhu zzad;
    private final zzlr[] zzb;
    private final zzlp[] zzc;
    private final boolean[] zzd;
    private final zzyr zze;
    private final zzys zzf;
    private final zzkl zzg;
    private final zzza zzh;
    private final zzdm zzi;
    private final zzlg zzj;
    private final Looper zzk;
    private final zzbe zzl;
    private final zzbd zzm;
    private final long zzn;
    private final zzhz zzo;
    private final ArrayList zzp;
    private final zzdc zzq;
    private final zzkf zzr;
    private final zzks zzs;
    private final zzle zzt;
    private final long zzu;
    private final zzpc zzv;
    private final zzmi zzw;
    private final zzdm zzx;
    private final boolean zzy;
    private final zzhq zzz;
    private long zzaa = -9223372036854775807L;
    private int zzO = 0;
    private boolean zzP = false;
    private boolean zzJ = false;
    private float zzac = 1.0f;
    private zzlu zzB = zzlu.zza;
    private long zzY = -9223372036854775807L;
    private long zzM = -9223372036854775807L;

    public zzkh(Context context, zzln[] zzlnVarArr, zzln[] zzlnVarArr2, zzyr zzyrVar, zzys zzysVar, zzkl zzklVar, zzza zzzaVar, int i10, boolean z10, zzmi zzmiVar, zzlv zzlvVar, zzhu zzhuVar, long j10, boolean z11, boolean z12, Looper looper, zzdc zzdcVar, zzkf zzkfVar, zzpc zzpcVar, @Nullable zzlg zzlgVar, zzil zzilVar, final zzaax zzaaxVar) {
        this.zzr = zzkfVar;
        this.zze = zzyrVar;
        this.zzf = zzysVar;
        this.zzg = zzklVar;
        this.zzh = zzzaVar;
        int i11 = 0;
        this.zzA = zzlvVar;
        this.zzad = zzhuVar;
        this.zzu = j10;
        this.zzq = zzdcVar;
        this.zzv = zzpcVar;
        this.zzZ = zzilVar;
        this.zzw = zzmiVar;
        this.zzn = zzklVar.zzf(zzpcVar);
        zzklVar.zzg(zzpcVar);
        zzbf zzbfVar = zzbf.zza;
        zzlf zzlfVarZza = zzlf.zza(zzysVar);
        this.zzG = zzlfVarZza;
        this.zzH = new zzke(zzlfVarZza);
        int length = zzlnVarArr.length;
        this.zzc = new zzlp[2];
        this.zzd = new boolean[2];
        zzlo zzloVarZzg = zzyrVar.zzg();
        this.zzb = new zzlr[2];
        boolean z13 = false;
        for (int i12 = 2; i11 < i12; i12 = 2) {
            zzlnVarArr[i11].zzc(i11, zzpcVar, zzdcVar);
            this.zzc[i11] = zzlnVarArr[i11].zzb();
            this.zzc[i11].zzv(zzloVarZzg);
            zzln zzlnVar = zzlnVarArr2[i11];
            if (zzlnVar != null) {
                zzlnVar.zzc(i11, zzpcVar, zzdcVar);
                z13 = true;
            }
            this.zzb[i11] = new zzlr(zzlnVarArr[i11], zzlnVarArr2[i11], i11);
            i11++;
        }
        this.zzy = z13;
        this.zzo = new zzhz(this, zzdcVar);
        this.zzp = new ArrayList();
        this.zzl = new zzbe();
        this.zzm = new zzbd();
        zzyrVar.zzr(this, zzzaVar);
        this.zzW = true;
        zzdm zzdmVarZzd = zzdcVar.zzd(looper, null);
        this.zzx = zzdmVarZzd;
        this.zzs = new zzks(zzmiVar, zzdmVarZzd, new zzka(this), zzilVar);
        this.zzt = new zzle(this, zzmiVar, zzdmVarZzd, zzpcVar);
        zzlg zzlgVar2 = new zzlg(null);
        this.zzj = zzlgVar2;
        Looper looperZza = zzlgVar2.zza();
        this.zzk = looperZza;
        zzdm zzdmVarZzd2 = zzdcVar.zzd(looperZza, this);
        this.zzi = zzdmVarZzd2;
        this.zzz = new zzhq(context, looperZza, this);
        zzdmVarZzd2.zzd(35, new zzaax() { // from class: com.google.android.gms.internal.ads.zzjw
            @Override // com.google.android.gms.internal.ads.zzaax
            public final /* synthetic */ void zzcS(long j11, long j12, zzv zzvVar, MediaFormat mediaFormat) {
                this.zza.zzcS(j11, j12, zzvVar, mediaFormat);
            }
        }).zza();
    }

    private final void zzA(IOException iOException, int i10) {
        zzks zzksVar = this.zzs;
        zzib zzibVarZza = zzib.zza(iOException, i10);
        zzkp zzkpVarZzm = zzksVar.zzm();
        if (zzkpVarZzm != null) {
            zzibVarZza = zzibVarZza.zzd(zzkpVarZzm.zzg.zza);
        }
        zzdt.zzf("ExoPlayerImplInternal", "Playback error", zzibVarZza);
        zzW(false, false);
        this.zzG = this.zzG.zzf(zzibVarZza);
    }

    private final void zzB(int i10) {
        zzlf zzlfVar = this.zzG;
        if (zzlfVar.zze != i10) {
            if (i10 != 2) {
                this.zzY = -9223372036854775807L;
            }
            this.zzG = zzlfVar.zze(i10);
        }
    }

    private final void zzC() {
        this.zzH.zzb(this.zzG);
        if (this.zzH.zzd()) {
            this.zzr.zza(this.zzH);
            this.zzH = new zzke(this.zzG);
        }
    }

    private final void zzD(float f10) throws zzib {
        this.zzac = f10;
        float fZza = f10 * this.zzz.zza();
        int i10 = 0;
        while (true) {
            zzlr[] zzlrVarArr = this.zzb;
            if (i10 >= 2) {
                return;
            }
            zzlrVarArr[i10].zzL(fZza);
            i10++;
        }
    }

    private final void zzE(boolean z10, int i10, boolean z11, int i11) throws zzib {
        this.zzH.zza(z11 ? 1 : 0);
        zzG(z10, i10, i11);
    }

    private final void zzF() throws zzib {
        zzlf zzlfVar = this.zzG;
        zzG(zzlfVar.zzl, zzlfVar.zzn, zzlfVar.zzm);
    }

    private final void zzG(boolean z10, int i10, int i11) throws zzib {
        zzH(z10, this.zzz.zzc(z10, this.zzG.zze), i10, i11);
    }

    private final void zzH(boolean z10, int i10, int i11, int i12) throws zzib {
        boolean z11;
        if (!z10) {
            z11 = false;
        } else if (i10 != -1) {
            z11 = true;
        } else {
            i10 = -1;
            z11 = false;
        }
        if (i10 == -1) {
            i12 = 2;
        } else if (i12 == 2) {
            i12 = 1;
        }
        boolean z12 = this.zzC;
        if (i10 == 0) {
            i11 = 1;
        } else if (i11 == 1) {
            i11 = z12 ? 4 : 0;
        }
        zzlf zzlfVar = this.zzG;
        if (zzlfVar.zzl == z11 && zzlfVar.zzn == i11 && zzlfVar.zzm == i12) {
            return;
        }
        this.zzG = zzlfVar.zzi(z11, i12, i11);
        zzaC(false, false);
        zzks zzksVar = this.zzs;
        for (zzkp zzkpVarZzm = zzksVar.zzm(); zzkpVarZzm != null; zzkpVarZzm = zzkpVarZzm.zzp()) {
            for (zzyk zzykVar : zzkpVarZzm.zzr().zzc) {
            }
        }
        if (!zzax()) {
            zzK();
            zzL();
            boolean z13 = this.zzG.zzp;
            zzksVar.zzf(this.zzT);
            return;
        }
        int i13 = this.zzG.zze;
        if (i13 == 3) {
            this.zzo.zza();
            zzJ();
            this.zzi.zzh(2);
        } else if (i13 == 2) {
            this.zzi.zzh(2);
        }
    }

    private final void zzI(boolean z10) throws zzib {
        zzuu zzuuVar = this.zzs.zzm().zzg.zza;
        long jZzT = zzT(zzuuVar, this.zzG.zzs, true, false);
        if (jZzT != this.zzG.zzs) {
            zzlf zzlfVar = this.zzG;
            this.zzG = zzao(zzuuVar, jZzT, zzlfVar.zzc, zzlfVar.zzd, z10, 5);
        }
    }

    private final void zzJ() throws zzib {
        zzkp zzkpVarZzm = this.zzs.zzm();
        if (zzkpVarZzm == null) {
            return;
        }
        zzys zzysVarZzr = zzkpVarZzm.zzr();
        int i10 = 0;
        while (true) {
            zzlr[] zzlrVarArr = this.zzb;
            if (i10 >= 2) {
                return;
            }
            if (zzysVarZzr.zza(i10)) {
                zzlrVarArr[i10].zzv();
            }
            i10++;
        }
    }

    private final void zzK() throws zzib {
        this.zzo.zzb();
        int i10 = 0;
        while (true) {
            zzlr[] zzlrVarArr = this.zzb;
            if (i10 >= 2) {
                return;
            }
            zzlrVarArr[i10].zzw();
            i10++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a9, code lost:
    
        r13 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzL() throws com.google.android.gms.internal.ads.zzib {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkh.zzL():void");
    }

    private final void zzM(zzav zzavVar) {
        this.zzi.zzk(16);
        this.zzo.zzi(zzavVar);
    }

    private final void zzN(final int i10, final boolean z10) {
        boolean[] zArr = this.zzd;
        if (zArr[i10] != z10) {
            zArr[i10] = z10;
            this.zzx.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzjx
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzu(i10, z10);
                }
            });
        }
    }

    private final long zzO(zzbf zzbfVar, Object obj, long j10) {
        int i10 = zzbfVar.zzo(obj, this.zzm).zzc;
        zzbe zzbeVar = this.zzl;
        zzbfVar.zzb(i10, zzbeVar, 0L);
        if (zzbeVar.zzf == -9223372036854775807L || !zzbeVar.zzb() || !zzbeVar.zzi) {
            return -9223372036854775807L;
        }
        long j11 = zzbeVar.zzg;
        String str = zzep.zza;
        return zzep.zzq((j11 == -9223372036854775807L ? System.currentTimeMillis() : j11 + SystemClock.elapsedRealtime()) - zzbeVar.zzf) - j10;
    }

    private final boolean zzP(zzbf zzbfVar, zzuu zzuuVar) {
        if (!zzuuVar.zzb() && !zzbfVar.zzg()) {
            int i10 = zzbfVar.zzo(zzuuVar.zza, this.zzm).zzc;
            zzbe zzbeVar = this.zzl;
            zzbfVar.zzb(i10, zzbeVar, 0L);
            if (zzbeVar.zzb() && zzbeVar.zzi && zzbeVar.zzf != -9223372036854775807L) {
                return true;
            }
        }
        return false;
    }

    private final void zzQ(long j10) {
        if (zzw()) {
            jMin = this.zzG.zze != 3 ? zza : 1000L;
            zzlr[] zzlrVarArr = this.zzb;
            for (int i10 = 0; i10 < 2; i10++) {
                jMin = Math.min(jMin, zzep.zzp(zzlrVarArr[i10].zzk(this.zzT, this.zzU)));
            }
            if (this.zzG.zzj()) {
                zzks zzksVar = this.zzs;
                if ((zzksVar.zzm() != null ? zzksVar.zzm().zzp() : null) != null) {
                    if (this.zzT + (zzep.zzq(jMin) * this.zzG.zzo.zzb) >= r0.zzc()) {
                        jMin = Math.min(jMin, zza);
                    }
                }
            }
        } else if (this.zzG.zze != 3 || zzax()) {
            jMin = zza;
        }
        this.zzi.zzj(2, j10 + jMin);
    }

    private final void zzR(zzkg zzkgVar, boolean z10) throws Throwable {
        long jLongValue;
        long j10;
        boolean z11;
        zzuu zzuuVar;
        boolean z12;
        long j11;
        long jZzk;
        long jZzS;
        long j12;
        zzlf zzlfVar;
        int i10;
        this.zzH.zza(z10 ? 1 : 0);
        if (this.zzD) {
            if (this.zzE != null) {
                this.zzF++;
            }
            this.zzE = zzkgVar;
            return;
        }
        zzbf zzbfVar = this.zzG.zza;
        int i11 = this.zzO;
        boolean z13 = this.zzP;
        zzbe zzbeVar = this.zzl;
        zzbd zzbdVar = this.zzm;
        Pair pairZzaD = zzaD(zzbfVar, zzkgVar, true, i11, z13, zzbeVar, zzbdVar);
        if (pairZzaD == null) {
            Pair pairZzY = zzY(this.zzG.zza);
            zzuuVar = (zzuu) pairZzY.first;
            jLongValue = ((Long) pairZzY.second).longValue();
            z11 = !this.zzG.zza.zzg();
            j10 = -9223372036854775807L;
        } else {
            Object obj = pairZzaD.first;
            jLongValue = ((Long) pairZzaD.second).longValue();
            long j13 = zzkgVar.zzc;
            j10 = j13 == -9223372036854775807L ? -9223372036854775807L : jLongValue;
            zzuu zzuuVarZzy = this.zzs.zzy(this.zzG.zza, obj, jLongValue);
            if (zzuuVarZzy.zzb()) {
                this.zzG.zza.zzo(zzuuVarZzy.zza, zzbdVar);
                if (zzbdVar.zzd(zzuuVarZzy.zzb) == zzuuVarZzy.zzc) {
                    zzbdVar.zzj();
                }
                jLongValue = 0;
                zzuuVar = zzuuVarZzy;
                z11 = true;
            } else {
                z11 = j13 == -9223372036854775807L;
                zzuuVar = zzuuVarZzy;
            }
        }
        try {
            if (this.zzG.zza.zzg()) {
                this.zzS = zzkgVar;
            } else if (pairZzaD == null) {
                if (this.zzG.zze != 1) {
                    zzB(4);
                }
                zzX(false, true, false, true);
            } else {
                try {
                    if (zzuuVar.equals(this.zzG.zzb)) {
                        zzkp zzkpVarZzm = this.zzs.zzm();
                        if (zzkpVarZzm == null || !zzkpVarZzm.zze || jLongValue == 0) {
                            jZzk = jLongValue;
                        } else {
                            zzus zzusVar = zzkpVarZzm.zza;
                            long j14 = zzbeVar.zzm;
                            if (this.zzC && j14 != -9223372036854775807L) {
                                Double d10 = this.zzB.zzc;
                            }
                            jZzk = zzusVar.zzk(jLongValue, this.zzA);
                        }
                        if (zzep.zzp(jZzk) == zzep.zzp(this.zzG.zzs) && ((i10 = (zzlfVar = this.zzG).zze) == 2 || i10 == 3)) {
                            z12 = z11;
                            j12 = zzlfVar.zzs;
                        }
                        this.zzG = zzao(zzuuVar, j12, j10, j12, z12, 2);
                    }
                    jZzk = jLongValue;
                    zzlf zzlfVar2 = this.zzG;
                    zzbf zzbfVar2 = zzlfVar2.zza;
                    zzag(zzbfVar2, zzuuVar, zzbfVar2, zzlfVar2.zzb, j10, true);
                    j12 = jZzS;
                    this.zzG = zzao(zzuuVar, j12, j10, j12, z12, 2);
                } catch (Throwable th) {
                    th = th;
                    j11 = jZzS;
                    this.zzG = zzao(zzuuVar, j11, j10, j11, z12, 2);
                    throw th;
                }
                this.zzD = this.zzC;
                jZzS = zzS(zzuuVar, jZzk, this.zzG.zze == 4);
                z12 = z11 | (jLongValue != jZzS);
            }
            z12 = z11;
            j12 = jLongValue;
            this.zzG = zzao(zzuuVar, j12, j10, j12, z12, 2);
        } catch (Throwable th2) {
            th = th2;
            z12 = z11;
            j11 = jLongValue;
        }
    }

    private final long zzS(zzuu zzuuVar, long j10, boolean z10) throws zzib {
        zzks zzksVar = this.zzs;
        return zzT(zzuuVar, j10, zzksVar.zzm() != zzksVar.zzn(), z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final long zzT(com.google.android.gms.internal.ads.zzuu r10, long r11, boolean r13, boolean r14) throws com.google.android.gms.internal.ads.zzib {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkh.zzT(com.google.android.gms.internal.ads.zzuu, long, boolean, boolean):long");
    }

    private final void zzU(long j10, boolean z10) throws zzib {
        zzkp zzkpVarZzm = this.zzs.zzm();
        long jZza = j10 + (zzkpVarZzm == null ? MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US : zzkpVarZzm.zza());
        this.zzT = jZza;
        this.zzo.zzc(jZza);
        zzlr[] zzlrVarArr = this.zzb;
        for (int i10 = 0; i10 < 2; i10++) {
            zzlrVarArr[i10].zzE(zzkpVarZzm, this.zzT, z10);
        }
        for (zzkp zzkpVarZzm2 = r0.zzm(); zzkpVarZzm2 != null; zzkpVarZzm2 = zzkpVarZzm2.zzp()) {
            for (zzyk zzykVar : zzkpVarZzm2.zzr().zzc) {
            }
        }
    }

    private final void zzV() throws zzib {
        int i10 = 0;
        while (true) {
            zzlr[] zzlrVarArr = this.zzb;
            if (i10 >= 2) {
                return;
            }
            zzlrVarArr[i10].zzz(this.zzC ? this.zzB : null);
            i10++;
        }
    }

    private final void zzW(boolean z10, boolean z11) {
        zzX(z10 || !this.zzQ, false, true, false);
        this.zzH.zza(z11 ? 1 : 0);
        this.zzg.zzc(this.zzv);
        this.zzz.zzc(this.zzG.zzl, 1);
        zzB(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0096 A[PHI: r2 r7 r9
      0x0096: PHI (r2v2 com.google.android.gms.internal.ads.zzuu) = (r2v1 com.google.android.gms.internal.ads.zzuu), (r2v6 com.google.android.gms.internal.ads.zzuu) binds: [B:25:0x006b, B:27:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0096: PHI (r7v3 long) = (r7v2 long), (r7v11 long) binds: [B:25:0x006b, B:27:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0096: PHI (r9v2 long) = (r9v1 long), (r9v5 long) binds: [B:25:0x006b, B:27:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00db A[PHI: r3
      0x00db: PHI (r3v3 com.google.android.gms.internal.ads.zzbf) = 
      (r3v2 com.google.android.gms.internal.ads.zzbf)
      (r3v2 com.google.android.gms.internal.ads.zzbf)
      (r3v11 com.google.android.gms.internal.ads.zzbf)
      (r3v11 com.google.android.gms.internal.ads.zzbf)
     binds: [B:31:0x00a3, B:33:0x00a7, B:35:0x00b8, B:37:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzX(boolean r35, boolean r36, boolean r37, boolean r38) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkh.zzX(boolean, boolean, boolean, boolean):void");
    }

    private final Pair zzY(zzbf zzbfVar) {
        long j10 = 0;
        if (zzbfVar.zzg()) {
            return Pair.create(zzlf.zzb(), 0L);
        }
        int iZzk = zzbfVar.zzk(this.zzP);
        zzbe zzbeVar = this.zzl;
        zzbd zzbdVar = this.zzm;
        Pair pairZzm = zzbfVar.zzm(zzbeVar, zzbdVar, iZzk, -9223372036854775807L);
        zzuu zzuuVarZzy = this.zzs.zzy(zzbfVar, pairZzm.first, 0L);
        long jLongValue = ((Long) pairZzm.second).longValue();
        if (zzuuVarZzy.zzb()) {
            zzbfVar.zzo(zzuuVarZzy.zza, zzbdVar);
            if (zzuuVarZzy.zzc == zzbdVar.zzd(zzuuVarZzy.zzb)) {
                zzbdVar.zzj();
            }
        } else {
            j10 = jLongValue;
        }
        return Pair.create(zzuuVarZzy, Long.valueOf(j10));
    }

    private final void zzZ(zzbf zzbfVar, zzbf zzbfVar2) {
        if (zzbfVar.zzg() && zzbfVar2.zzg()) {
            return;
        }
        ArrayList arrayList = this.zzp;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            Object obj = ((zzkd) arrayList.get(size)).zzb;
            String str = zzep.zza;
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzaA, reason: merged with bridge method [inline-methods] */
    public final boolean zzw() {
        if (!this.zzC) {
            return false;
        }
        boolean z10 = this.zzB.zzg;
        return true;
    }

    private static boolean zzaB(zzlf zzlfVar, zzbd zzbdVar) {
        zzuu zzuuVar = zzlfVar.zzb;
        zzbf zzbfVar = zzlfVar.zza;
        return zzbfVar.zzg() || zzbfVar.zzo(zzuuVar.zza, zzbdVar).zzf;
    }

    private final void zzaC(boolean z10, boolean z11) {
        this.zzL = z10;
        long jElapsedRealtime = -9223372036854775807L;
        if (z10 && !z11) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.zzM = jElapsedRealtime;
    }

    @Nullable
    private static Pair zzaD(zzbf zzbfVar, zzkg zzkgVar, boolean z10, int i10, boolean z11, zzbe zzbeVar, zzbd zzbdVar) {
        Pair pairZzm;
        zzbf zzbfVar2 = zzkgVar.zza;
        if (zzbfVar.zzg()) {
            return null;
        }
        zzbf zzbfVar3 = true == zzbfVar2.zzg() ? zzbfVar : zzbfVar2;
        try {
            pairZzm = zzbfVar3.zzm(zzbeVar, zzbdVar, zzkgVar.zzb, zzkgVar.zzc);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (zzbfVar.equals(zzbfVar3)) {
            return pairZzm;
        }
        if (zzbfVar.zze(pairZzm.first) != -1) {
            return (zzbfVar3.zzo(pairZzm.first, zzbdVar).zzf && zzbfVar3.zzb(zzbdVar.zzc, zzbeVar, 0L).zzn == zzbfVar3.zze(pairZzm.first)) ? zzbfVar.zzm(zzbeVar, zzbdVar, zzbfVar.zzo(pairZzm.first, zzbdVar).zzc, zzkgVar.zzc) : pairZzm;
        }
        int iZzr = zzr(zzbeVar, zzbdVar, i10, z11, pairZzm.first, zzbfVar3, zzbfVar);
        if (iZzr != -1) {
            return zzbfVar.zzm(zzbeVar, zzbdVar, iZzr, -9223372036854775807L);
        }
        return null;
    }

    private static final void zzaE(zzlj zzljVar) throws zzib {
        zzljVar.zzh();
        try {
            zzljVar.zza().zzx(zzljVar.zzc(), zzljVar.zze());
        } finally {
            zzljVar.zzi(true);
        }
    }

    private static final boolean zzaF(@Nullable zzkp zzkpVar) {
        if (zzkpVar != null) {
            try {
                if (zzkpVar.zze) {
                    zzwk[] zzwkVarArr = zzkpVar.zzc;
                    for (int i10 = 0; i10 < 2; i10++) {
                        zzwk zzwkVar = zzwkVarArr[i10];
                        if (zzwkVar != null) {
                            zzwkVar.zzc();
                        }
                    }
                } else {
                    zzkpVar.zza.zzc();
                }
                if (zzkpVar.zzg() != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    private final void zzaa() throws zzib {
        int i10 = 0;
        while (true) {
            zzlr[] zzlrVarArr = this.zzb;
            if (i10 >= 2) {
                this.zzaa = -9223372036854775807L;
                return;
            }
            int iZzd = zzlrVarArr[i10].zzd();
            zzlrVarArr[i10].zzA(this.zzo);
            zzN(i10, false);
            this.zzR -= iZzd;
            i10++;
        }
    }

    private final void zzab() {
        if (this.zzy && zzaz()) {
            zzlr[] zzlrVarArr = this.zzb;
            for (int i10 = 0; i10 < 2; i10++) {
                zzlr zzlrVar = zzlrVarArr[i10];
                int iZzd = zzlrVar.zzd();
                zzlrVar.zzC(this.zzo);
                this.zzR -= iZzd - zzlrVar.zzd();
            }
            this.zzaa = -9223372036854775807L;
        }
    }

    private final void zzac() throws zzib {
        zzad();
        zzI(true);
    }

    private final void zzad() throws zzib {
        zzhz zzhzVar = this.zzo;
        float f10 = zzhzVar.zzj().zzb;
        zzks zzksVar = this.zzs;
        zzkp zzkpVarZzm = zzksVar.zzm();
        zzkp zzkpVarZzn = zzksVar.zzn();
        zzys zzysVar = null;
        boolean z10 = true;
        while (zzkpVarZzm != null && zzkpVarZzm.zze) {
            zzlf zzlfVar = this.zzG;
            zzys zzysVarZzk = zzkpVarZzm.zzk(f10, zzlfVar.zza, zzlfVar.zzl);
            zzys zzysVar2 = zzkpVarZzm == zzksVar.zzm() ? zzysVarZzk : zzysVar;
            zzys zzysVarZzr = zzkpVarZzm.zzr();
            boolean z11 = false;
            if (zzysVarZzr != null) {
                zzyk[] zzykVarArr = zzysVarZzk.zzc;
                if (zzysVarZzr.zzc.length == zzykVarArr.length) {
                    for (int i10 = 0; i10 < zzykVarArr.length; i10++) {
                        if (zzysVarZzk.zzb(zzysVarZzr, i10)) {
                        }
                    }
                    if (zzkpVarZzm != zzkpVarZzn) {
                        z11 = true;
                    }
                    z10 &= z11;
                    zzkpVarZzm = zzkpVarZzm.zzp();
                    zzysVar = zzysVar2;
                }
            }
            int i11 = 2;
            if (z10) {
                zzkp zzkpVarZzm2 = zzksVar.zzm();
                int iZzs = zzksVar.zzs(zzkpVarZzm2) & 1;
                zzlr[] zzlrVarArr = this.zzb;
                boolean[] zArr = new boolean[2];
                zzysVar2.getClass();
                long jZzm = zzkpVarZzm2.zzm(zzysVar2, this.zzG.zzs, 1 == iZzs, zArr);
                zzlf zzlfVar2 = this.zzG;
                boolean z12 = (zzlfVar2.zze == 4 || jZzm == zzlfVar2.zzs) ? false : true;
                zzlf zzlfVar3 = this.zzG;
                zzkp zzkpVar = zzkpVarZzm2;
                this.zzG = zzao(zzlfVar3.zzb, jZzm, zzlfVar3.zzc, zzlfVar3.zzd, z12, 5);
                if (z12) {
                    zzU(jZzm, true);
                }
                zzab();
                i11 = 2;
                boolean[] zArr2 = new boolean[2];
                int i12 = 0;
                while (i12 < 2) {
                    int iZzd = zzlrVarArr[i12].zzd();
                    zArr2[i12] = zzlrVarArr[i12].zzM();
                    zzkp zzkpVar2 = zzkpVar;
                    zzlrVarArr[i12].zzD(zzkpVar2.zzc[i12], zzhzVar, this.zzT, zArr[i12]);
                    if (iZzd - zzlrVarArr[i12].zzd() > 0) {
                        zzN(i12, false);
                    }
                    this.zzR -= iZzd - zzlrVarArr[i12].zzd();
                    i12++;
                    zzkpVar = zzkpVar2;
                }
                zzaq(zArr2, this.zzT);
                zzkpVar.zzh = true;
            } else {
                zzksVar.zzs(zzkpVarZzm);
                if (zzkpVarZzm.zze) {
                    long jMax = Math.max(zzkpVarZzm.zzg.zzb, this.zzT - zzkpVarZzm.zza());
                    if (this.zzy && zzaz() && zzksVar.zzo() == zzkpVarZzm) {
                        zzab();
                    }
                    zzkpVarZzm.zzl(zzysVarZzk, jMax, false);
                }
            }
            zzas(true);
            if (this.zzG.zze != 4) {
                zzam();
                zzL();
                this.zzi.zzh(i11);
                return;
            }
            return;
        }
    }

    private final boolean zzae() {
        zzkp zzkpVarZzm = this.zzs.zzm();
        long j10 = zzkpVarZzm.zzg.zze;
        if (!zzkpVarZzm.zze) {
            return false;
        }
        if (j10 == -9223372036854775807L || this.zzG.zzs < j10) {
            return true;
        }
        return !zzax();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0232  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzaf(com.google.android.gms.internal.ads.zzbf r32, boolean r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1072
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkh.zzaf(com.google.android.gms.internal.ads.zzbf, boolean):void");
    }

    private final void zzag(zzbf zzbfVar, zzuu zzuuVar, zzbf zzbfVar2, zzuu zzuuVar2, long j10, boolean z10) throws zzib {
        if (!zzP(zzbfVar, zzuuVar)) {
            zzav zzavVar = zzuuVar.zzb() ? zzav.zza : this.zzG.zzo;
            if (this.zzo.zzj().equals(zzavVar)) {
                return;
            }
            zzM(zzavVar);
            zzal(this.zzG.zzo, zzavVar.zzb, false, false);
            return;
        }
        Object obj = zzuuVar.zza;
        zzbd zzbdVar = this.zzm;
        int i10 = zzbfVar.zzo(obj, zzbdVar).zzc;
        zzbe zzbeVar = this.zzl;
        zzbfVar.zzb(i10, zzbeVar, 0L);
        zzhu zzhuVar = this.zzad;
        zzaf zzafVar = zzbeVar.zzj;
        String str = zzep.zza;
        zzhuVar.zza(zzafVar);
        if (j10 != -9223372036854775807L) {
            zzhuVar.zzb(zzO(zzbfVar, obj, j10));
            return;
        }
        if (!Objects.equals(!zzbfVar2.zzg() ? zzbfVar2.zzb(zzbfVar2.zzo(zzuuVar2.zza, zzbdVar).zzc, zzbeVar, 0L).zzb : null, zzbeVar.zzb) || z10) {
            zzhuVar.zzb(-9223372036854775807L);
        }
    }

    private final long zzah(zzkp zzkpVar) {
        if (zzkpVar == null) {
            return 0L;
        }
        long jZza = zzkpVar.zza();
        if (zzkpVar.zze) {
            int i10 = 0;
            while (true) {
                zzlr[] zzlrVarArr = this.zzb;
                if (i10 >= 2) {
                    break;
                }
                if (zzlrVarArr[i10].zzp(zzkpVar)) {
                    long jZzf = zzlrVarArr[i10].zzf(zzkpVar);
                    if (jZzf == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    jZza = Math.max(jZzf, jZza);
                }
                i10++;
            }
        }
        return jZza;
    }

    private final void zzai() {
        zzks zzksVar = this.zzs;
        zzksVar.zzt();
        zzkp zzkpVarZzl = zzksVar.zzl();
        if (zzkpVarZzl != null) {
            if (!zzkpVarZzl.zzd || zzkpVarZzl.zze) {
                zzus zzusVar = zzkpVarZzl.zza;
                if (zzusVar.zzn()) {
                    return;
                }
                if (this.zzg.zzj(this.zzv, this.zzG.zza, zzkpVarZzl.zzg.zza, zzkpVarZzl.zze ? zzusVar.zzi() : 0L)) {
                    if (!zzkpVarZzl.zzd) {
                        zzkpVarZzl.zzt(this, zzkpVarZzl.zzg.zzb);
                        return;
                    }
                    zzkm zzkmVar = new zzkm();
                    zzkmVar.zza(this.zzT - zzkpVarZzl.zza());
                    zzkmVar.zzb(this.zzo.zzj().zzb);
                    zzkmVar.zzc(this.zzM);
                    zzkpVarZzl.zzj(new zzkn(zzkmVar, null));
                }
            }
        }
    }

    private final void zzaj() {
        zzkp zzkpVarZzm = this.zzs.zzm();
        boolean z10 = false;
        if (zzkpVarZzm != null && zzkpVarZzm.zzg.zzi && this.zzJ) {
            z10 = true;
        }
        this.zzK = z10;
    }

    private final void zzak(zzav zzavVar, boolean z10) throws zzib {
        zzal(zzavVar, zzavVar.zzb, true, z10);
    }

    private final void zzal(zzav zzavVar, float f10, boolean z10, boolean z11) throws zzib {
        int i10;
        if (z10) {
            if (z11) {
                this.zzH.zza(1);
            }
            zzlf zzlfVar = this.zzG;
            this.zzG = new zzlf(zzlfVar.zza, zzlfVar.zzb, zzlfVar.zzc, zzlfVar.zzd, zzlfVar.zze, zzlfVar.zzf, zzlfVar.zzg, zzlfVar.zzh, zzlfVar.zzi, zzlfVar.zzj, zzlfVar.zzk, zzlfVar.zzl, zzlfVar.zzm, zzlfVar.zzn, zzavVar, zzlfVar.zzq, zzlfVar.zzr, zzlfVar.zzs, zzlfVar.zzt, false);
        }
        float f11 = zzavVar.zzb;
        zzkp zzkpVarZzm = this.zzs.zzm();
        while (true) {
            i10 = 0;
            if (zzkpVarZzm == null) {
                break;
            }
            zzyk[] zzykVarArr = zzkpVarZzm.zzr().zzc;
            int length = zzykVarArr.length;
            while (i10 < length) {
                zzyk zzykVar = zzykVarArr[i10];
                i10++;
            }
            zzkpVarZzm = zzkpVarZzm.zzp();
        }
        zzlr[] zzlrVarArr = this.zzb;
        while (i10 < 2) {
            zzlrVarArr[i10].zzm(f10, f11);
            i10++;
        }
    }

    private final void zzam() {
        long jZza;
        long jZza2;
        zzks zzksVar;
        boolean zZzh;
        zzks zzksVar2 = this.zzs;
        if (zzaF(zzksVar2.zzk())) {
            zzkp zzkpVarZzk = zzksVar2.zzk();
            long jZzau = zzau(zzkpVarZzk.zzg());
            if (zzkpVarZzk == zzksVar2.zzm()) {
                jZza = this.zzT;
                jZza2 = zzkpVarZzk.zza();
            } else {
                jZza = this.zzT - zzkpVarZzk.zza();
                jZza2 = zzkpVarZzk.zzg.zzb;
            }
            zzksVar = zzksVar2;
            zzkk zzkkVar = new zzkk(this.zzv, this.zzG.zza, zzkpVarZzk.zzg.zza, jZza - jZza2, jZzau, this.zzo.zzj().zzb, this.zzG.zzl, this.zzL, zzP(this.zzG.zza, zzkpVarZzk.zzg.zza) ? this.zzad.zze() : -9223372036854775807L, this.zzM);
            zzkl zzklVar = this.zzg;
            zZzh = zzklVar.zzh(zzkkVar);
            zzkp zzkpVarZzm = zzksVar.zzm();
            if (!zZzh && zzkpVarZzm.zze && jZzau < 500000 && this.zzn > 0) {
                zzkpVarZzm.zza.zzf(this.zzG.zzs, false);
                zZzh = zzklVar.zzh(zzkkVar);
            }
        } else {
            zzksVar = zzksVar2;
            zZzh = false;
        }
        this.zzN = zZzh;
        if (zZzh) {
            zzkp zzkpVarZzk2 = zzksVar.zzk();
            zzkpVarZzk2.getClass();
            zzkm zzkmVar = new zzkm();
            zzkmVar.zza(this.zzT - zzkpVarZzk2.zza());
            zzkmVar.zzb(this.zzo.zzj().zzb);
            zzkmVar.zzc(this.zzM);
            zzkpVarZzk2.zzj(new zzkn(zzkmVar, null));
        }
        zzan();
    }

    private final void zzan() {
        zzkp zzkpVarZzk = this.zzs.zzk();
        boolean z10 = true;
        if (!this.zzN && (zzkpVarZzk == null || !zzkpVarZzk.zza.zzn())) {
            z10 = false;
        }
        zzlf zzlfVar = this.zzG;
        if (z10 != zzlfVar.zzg) {
            this.zzG = zzlfVar.zzg(z10);
        }
    }

    @CheckResult
    private final zzlf zzao(zzuu zzuuVar, long j10, long j11, long j12, boolean z10, int i10) {
        List listZzi;
        zzwv zzwvVar;
        zzys zzysVar;
        zzkp zzkpVarZzm;
        int i11 = 0;
        this.zzW = (!this.zzW && j10 == this.zzG.zzs && zzuuVar.equals(this.zzG.zzb)) ? false : true;
        zzaj();
        zzlf zzlfVar = this.zzG;
        zzwv zzwvVar2 = zzlfVar.zzh;
        zzys zzysVar2 = zzlfVar.zzi;
        List list = zzlfVar.zzj;
        if (this.zzt.zzb()) {
            zzks zzksVar = this.zzs;
            zzkp zzkpVarZzm2 = zzksVar.zzm();
            zzwv zzwvVarZzq = zzkpVarZzm2 == null ? zzwv.zza : zzkpVarZzm2.zzq();
            zzys zzysVarZzr = zzkpVarZzm2 == null ? this.zzf : zzkpVarZzm2.zzr();
            zzyk[] zzykVarArr = zzysVarZzr.zzc;
            zzgpb zzgpbVar = new zzgpb();
            boolean z11 = false;
            for (zzyk zzykVar : zzykVarArr) {
                if (zzykVar != null) {
                    zzap zzapVar = zzykVar.zzb(0).zzl;
                    if (zzapVar == null) {
                        zzgpbVar.zzf(new zzap(-9223372036854775807L, new zzao[0]));
                    } else {
                        zzgpbVar.zzf(zzapVar);
                        z11 = true;
                    }
                }
            }
            zzgpe zzgpeVarZzi = z11 ? zzgpbVar.zzi() : zzgpe.zzi();
            if (zzkpVarZzm2 != null) {
                zzkq zzkqVar = zzkpVarZzm2.zzg;
                if (zzkqVar.zzc != j11) {
                    zzkpVarZzm2.zzg = zzkqVar.zzb(j11);
                }
            }
            if (zzksVar.zzm() == zzksVar.zzn() && (zzkpVarZzm = zzksVar.zzm()) != null) {
                zzys zzysVarZzr2 = zzkpVarZzm.zzr();
                while (true) {
                    zzlr[] zzlrVarArr = this.zzb;
                    if (i11 >= 2) {
                        break;
                    }
                    if (zzysVarZzr2.zza(i11)) {
                        if (zzlrVarArr[i11].zze() != 1) {
                            break;
                        }
                        int i12 = zzysVarZzr2.zzb[i11].zzb;
                    }
                    i11++;
                }
            }
            listZzi = zzgpeVarZzi;
            zzwvVar = zzwvVarZzq;
            zzysVar = zzysVarZzr;
        } else if (zzuuVar.equals(this.zzG.zzb)) {
            listZzi = list;
            zzwvVar = zzwvVar2;
            zzysVar = zzysVar2;
        } else {
            zzysVar = this.zzf;
            zzwvVar = zzwv.zza;
            listZzi = zzgpe.zzi();
        }
        if (z10) {
            this.zzH.zzc(i10);
        }
        return this.zzG.zzc(zzuuVar, j10, j11, j12, zzat(), zzwvVar, zzysVar, listZzi);
    }

    private final void zzap() throws zzib {
        zzaq(new boolean[2], this.zzs.zzn().zzc());
    }

    private final void zzaq(boolean[] zArr, long j10) throws zzib {
        zzlr[] zzlrVarArr;
        zzkp zzkpVarZzn = this.zzs.zzn();
        zzys zzysVarZzr = zzkpVarZzn.zzr();
        int i10 = 0;
        while (true) {
            zzlrVarArr = this.zzb;
            if (i10 >= 2) {
                break;
            }
            if (!zzysVarZzr.zza(i10)) {
                zzlrVarArr[i10].zzG();
            }
            i10++;
        }
        for (int i11 = 0; i11 < 2; i11++) {
            if (zzysVarZzr.zza(i11) && !zzlrVarArr[i11].zzp(zzkpVarZzn)) {
                zzar(zzkpVarZzn, i11, zArr[i11], j10);
            }
        }
    }

    private final void zzar(zzkp zzkpVar, int i10, boolean z10, long j10) throws zzib {
        zzlr zzlrVar = this.zzb[i10];
        if (zzlrVar.zzM()) {
            return;
        }
        boolean z11 = zzkpVar == this.zzs.zzm();
        zzys zzysVarZzr = zzkpVar.zzr();
        zzlq zzlqVar = zzysVarZzr.zzb[i10];
        zzyk zzykVar = zzysVarZzr.zzc[i10];
        boolean z12 = zzax() && this.zzG.zze == 3;
        boolean z13 = !z10 && z12;
        this.zzR++;
        zzlrVar.zzx(zzlqVar, zzykVar, zzkpVar.zzc[i10], this.zzT, z13, z11, j10, zzkpVar.zza(), zzkpVar.zzg.zza, this.zzo);
        zzlrVar.zzy(11, new zzjv(this), zzkpVar);
        if (z12 && z11) {
            zzlrVar.zzv();
        }
    }

    private final void zzas(boolean z10) {
        zzkp zzkpVarZzk = this.zzs.zzk();
        zzuu zzuuVar = zzkpVarZzk == null ? this.zzG.zzb : zzkpVarZzk.zzg.zza;
        boolean zEquals = this.zzG.zzk.equals(zzuuVar);
        if (!zEquals) {
            this.zzG = this.zzG.zzh(zzuuVar);
        }
        zzlf zzlfVar = this.zzG;
        zzlfVar.zzq = zzkpVarZzk == null ? zzlfVar.zzs : zzkpVarZzk.zzf();
        this.zzG.zzr = zzat();
        if ((!zEquals || z10) && zzkpVarZzk != null && zzkpVarZzk.zze) {
            zzaw(zzkpVarZzk.zzg.zza, zzkpVarZzk.zzq(), zzkpVarZzk.zzr());
        }
    }

    private final long zzat() {
        return zzau(this.zzG.zzq);
    }

    private final long zzau(long j10) {
        zzkp zzkpVarZzk = this.zzs.zzk();
        if (zzkpVarZzk == null) {
            return 0L;
        }
        return Math.max(0L, j10 - (this.zzT - zzkpVarZzk.zza()));
    }

    private final long zzav(zzkp zzkpVar) {
        zzgmd.zzh(zzkpVar.zze);
        return (long) ((zzkpVar.zzc() - this.zzT) / this.zzo.zzj().zzb);
    }

    private final void zzaw(zzuu zzuuVar, zzwv zzwvVar, zzys zzysVar) {
        long jZza;
        long jZza2;
        zzks zzksVar = this.zzs;
        zzkp zzkpVarZzk = zzksVar.zzk();
        zzkpVarZzk.getClass();
        if (zzkpVarZzk == zzksVar.zzm()) {
            jZza = this.zzT;
            jZza2 = zzkpVarZzk.zza();
        } else {
            jZza = this.zzT - zzkpVarZzk.zza();
            jZza2 = zzkpVarZzk.zzg.zzb;
        }
        this.zzg.zzb(new zzkk(this.zzv, this.zzG.zza, zzuuVar, jZza - jZza2, zzau(zzkpVarZzk.zzf()), this.zzo.zzj().zzb, this.zzG.zzl, this.zzL, zzP(this.zzG.zza, zzkpVarZzk.zzg.zza) ? this.zzad.zze() : -9223372036854775807L, this.zzM), zzwvVar, zzysVar.zzc);
    }

    private final boolean zzax() {
        zzlf zzlfVar = this.zzG;
        return zzlfVar.zzl && zzlfVar.zzn == 0;
    }

    private final void zzay(int i10) throws Throwable {
        zzlr zzlrVar = this.zzb[i10];
        try {
            zzkp zzkpVarZzm = this.zzs.zzm();
            if (zzkpVarZzm == null) {
                throw null;
            }
            zzlrVar.zzu(zzkpVarZzm);
        } catch (IOException e10) {
            e = e10;
            zzlrVar.zze();
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzlrVar.zze();
            throw e;
        }
    }

    private final boolean zzaz() {
        if (!this.zzy) {
            return false;
        }
        zzlr[] zzlrVarArr = this.zzb;
        for (int i10 = 0; i10 < 2; i10++) {
            if (zzlrVarArr[i10].zzc()) {
                return true;
            }
        }
        return false;
    }

    static int zzr(zzbe zzbeVar, zzbd zzbdVar, int i10, boolean z10, Object obj, zzbf zzbfVar, zzbf zzbfVar2) {
        Object obj2 = zzbfVar.zzb(zzbfVar.zzo(obj, zzbdVar).zzc, zzbeVar, 0L).zzb;
        for (int i11 = 0; i11 < zzbfVar2.zza(); i11++) {
            if (zzbfVar2.zzb(i11, zzbeVar, 0L).zzb.equals(obj2)) {
                return i11;
            }
        }
        int iZze = zzbfVar.zze(obj);
        int iZzc = zzbfVar.zzc();
        int iZzl = iZze;
        int i12 = 0;
        int iZze2 = -1;
        while (true) {
            if (i12 >= iZzc || iZze2 != -1) {
                break;
            }
            iZzl = zzbfVar.zzl(iZzl, zzbdVar, zzbeVar, i10, z10);
            if (iZzl == -1) {
                iZze2 = -1;
                break;
            }
            iZze2 = zzbfVar2.zze(zzbfVar.zzf(iZzl));
            i12++;
        }
        if (iZze2 == -1) {
            return -1;
        }
        return zzbfVar2.zzd(iZze2, zzbdVar, false).zzc;
    }

    static final /* synthetic */ void zzz(zzlj zzljVar) {
        try {
            zzaE(zzljVar);
        } catch (zzib e10) {
            zzdt.zzf("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
            throw new RuntimeException(e10);
        }
    }

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0913: MOVE (r13 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]), block:B:479:0x0912 */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0843 A[Catch: IOException -> 0x0029, zztu -> 0x002d, zzgc -> 0x0031, zzat -> 0x0035, zzrr -> 0x0039, RuntimeException -> 0x084b, zzib -> 0x084f, LOOP:12: B:418:0x0841->B:419:0x0843, LOOP_END, TryCatch #27 {zzib -> 0x084f, RuntimeException -> 0x084b, blocks: (B:442:0x0896, B:456:0x08bc, B:466:0x08f4, B:413:0x0826, B:415:0x0838, B:417:0x083e, B:419:0x0843, B:425:0x0855, B:427:0x085c, B:428:0x085f, B:429:0x0868, B:431:0x086c, B:433:0x0872, B:434:0x0877, B:441:0x0895), top: B:712:0x0826 }] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x085c A[Catch: IOException -> 0x0029, zztu -> 0x002d, zzgc -> 0x0031, zzat -> 0x0035, zzrr -> 0x0039, RuntimeException -> 0x084b, zzib -> 0x084f, TryCatch #27 {zzib -> 0x084f, RuntimeException -> 0x084b, blocks: (B:442:0x0896, B:456:0x08bc, B:466:0x08f4, B:413:0x0826, B:415:0x0838, B:417:0x083e, B:419:0x0843, B:425:0x0855, B:427:0x085c, B:428:0x085f, B:429:0x0868, B:431:0x086c, B:433:0x0872, B:434:0x0877, B:441:0x0895), top: B:712:0x0826 }] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x086c A[Catch: IOException -> 0x0029, zztu -> 0x002d, zzgc -> 0x0031, zzat -> 0x0035, zzrr -> 0x0039, RuntimeException -> 0x084b, zzib -> 0x084f, TryCatch #27 {zzib -> 0x084f, RuntimeException -> 0x084b, blocks: (B:442:0x0896, B:456:0x08bc, B:466:0x08f4, B:413:0x0826, B:415:0x0838, B:417:0x083e, B:419:0x0843, B:425:0x0855, B:427:0x085c, B:428:0x085f, B:429:0x0868, B:431:0x086c, B:433:0x0872, B:434:0x0877, B:441:0x0895), top: B:712:0x0826 }] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:383:0x07a2
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:282)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:65)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleMessage(android.os.Message r45) {
        /*
            Method dump skipped, instruction units count: 3324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkh.handleMessage(android.os.Message):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final void zza(float f10) {
        this.zzi.zzh(34);
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final void zzb(int i10) {
        this.zzi.zze(33, i10, 0).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzhy
    public final void zzc(zzav zzavVar) {
        this.zzi.zzd(16, zzavVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final void zzcS(long j10, long j11, zzv zzvVar, @Nullable MediaFormat mediaFormat) {
        if (this.zzD) {
            this.zzi.zzc(37).zza();
        }
    }

    public final void zzd() {
        this.zzi.zzc(29).zza();
    }

    public final void zze(boolean z10, int i10, int i11) {
        this.zzi.zze(1, z10 ? 1 : 0, (i11 << 4) | 1).zza();
    }

    public final void zzf(zzbf zzbfVar, int i10, long j10) {
        this.zzi.zzd(3, new zzkg(zzbfVar, i10, j10)).zza();
    }

    public final void zzg(zzlu zzluVar) {
        this.zzi.zzd(38, zzluVar).zza();
    }

    public final void zzh() {
        this.zzi.zzc(6).zza();
    }

    public final void zzi(zzd zzdVar, boolean z10) {
        this.zzi.zzf(31, 0, 0, zzdVar).zza();
    }

    public final void zzj(float f10) {
        this.zzi.zzd(32, Float.valueOf(f10)).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzlh
    public final void zzk(zzlj zzljVar) {
        if (!this.zzI && this.zzk.getThread().isAlive()) {
            this.zzi.zzd(14, zzljVar).zza();
        } else {
            zzdt.zzc("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            zzljVar.zzi(false);
        }
    }

    public final boolean zzl(@Nullable Object obj, long j10) {
        if (this.zzI || !this.zzk.getThread().isAlive()) {
            return true;
        }
        zzdf zzdfVar = new zzdf(this.zzq);
        this.zzi.zzd(30, new Pair(obj, zzdfVar)).zza();
        if (j10 != -9223372036854775807L) {
            return zzdfVar.zze(j10);
        }
        return true;
    }

    public final boolean zzm() {
        if (this.zzI || !this.zzk.getThread().isAlive()) {
            return true;
        }
        this.zzI = true;
        zzdf zzdfVar = new zzdf(this.zzq);
        this.zzi.zzd(7, zzdfVar).zza();
        return zzdfVar.zze(this.zzu);
    }

    public final Looper zzn() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final void zzo() {
        zzdm zzdmVar = this.zzi;
        zzdmVar.zzk(2);
        zzdmVar.zzh(22);
    }

    @Override // com.google.android.gms.internal.ads.zzur
    public final void zzp(zzus zzusVar) {
        this.zzi.zzd(8, zzusVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzyq
    public final void zzq() {
        this.zzi.zzh(10);
    }

    @Override // com.google.android.gms.internal.ads.zzwl
    public final /* bridge */ /* synthetic */ void zzs(zzwm zzwmVar) {
        this.zzi.zzd(9, (zzus) zzwmVar).zza();
    }

    final /* synthetic */ zzkp zzt(zzkq zzkqVar, long j10) {
        zzyv zzyvVarZze = this.zzg.zze(this.zzv);
        long j11 = this.zzZ.zzb;
        zzys zzysVar = this.zzf;
        zzle zzleVar = this.zzt;
        return new zzkp(this.zzc, j10, this.zze, zzyvVarZze, zzleVar, zzkqVar, zzysVar, -9223372036854775807L);
    }

    final /* synthetic */ void zzu(int i10, boolean z10) {
        this.zzw.zzB(i10, this.zzb[i10].zze(), z10);
    }

    final /* synthetic */ void zzv(int i10) {
        this.zzw.zzW(i10);
    }

    final /* synthetic */ zzdm zzx() {
        return this.zzi;
    }

    public final void zzy(List list, int i10, long j10, zzwn zzwnVar) {
        this.zzi.zzd(17, new zzkb(list, zzwnVar, i10, j10, null)).zza();
    }
}
