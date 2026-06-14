package com.google.android.gms.internal.ads;

import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class zzwj implements zzaem {
    private boolean zzB;
    private final zzwe zza;

    @Nullable
    private final zzrz zzd;

    @Nullable
    private final zzru zze;

    @Nullable
    private zzwi zzf;

    @Nullable
    private zzv zzg;

    @Nullable
    private zzrs zzh;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private boolean zzw;

    @Nullable
    private zzv zzz;
    private final zzwf zzb = new zzwf();
    private int zzi = 1000;
    private long[] zzj = new long[1000];
    private long[] zzk = new long[1000];
    private long[] zzn = new long[1000];
    private int[] zzm = new int[1000];
    private int[] zzl = new int[1000];
    private zzael[] zzo = new zzael[1000];
    private final zzwq zzc = new zzwq(zzwg.zza);
    private long zzt = Long.MIN_VALUE;
    private long zzu = Long.MIN_VALUE;
    private long zzv = Long.MIN_VALUE;
    private boolean zzy = true;
    private boolean zzx = true;
    private boolean zzA = true;

    protected zzwj(zzyv zzyvVar, @Nullable zzrz zzrzVar, @Nullable zzru zzruVar) {
        this.zzd = zzrzVar;
        this.zze = zzruVar;
        this.zza = new zzwe(zzyvVar);
    }

    private final synchronized void zzA() {
        this.zzs = 0;
        this.zza.zzb();
    }

    private final synchronized int zzB(zzkj zzkjVar, zzhh zzhhVar, boolean z10, boolean z11, zzwf zzwfVar) {
        try {
            zzhhVar.zzd = false;
            if (!zzH()) {
                if (!z11 && !this.zzw) {
                    zzv zzvVar = this.zzz;
                    if (zzvVar == null || (!z10 && zzvVar == this.zzg)) {
                        return -3;
                    }
                    zzI(zzvVar, zzkjVar);
                    return -5;
                }
                zzhhVar.zzg(4);
                zzhhVar.zze = Long.MIN_VALUE;
                return -4;
            }
            zzv zzvVar2 = ((zzwh) this.zzc.zza(this.zzq + this.zzs)).zza;
            if (!z10 && zzvVar2 == this.zzg) {
                int iZzM = zzM(this.zzs);
                if (!zzJ(iZzM)) {
                    zzhhVar.zzd = true;
                    return -3;
                }
                zzhhVar.zzg(this.zzm[iZzM]);
                if (this.zzs == this.zzp - 1 && (z11 || this.zzw)) {
                    zzhhVar.zzh(536870912);
                }
                zzhhVar.zze = this.zzn[iZzM];
                zzwfVar.zza = this.zzl[iZzM];
                zzwfVar.zzb = this.zzk[iZzM];
                zzwfVar.zzc = this.zzo[iZzM];
                return -4;
            }
            zzI(zzvVar2, zzkjVar);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized boolean zzC(zzv zzvVar) {
        try {
            this.zzy = false;
            if (Objects.equals(zzvVar, this.zzz)) {
                return false;
            }
            zzwq zzwqVar = this.zzc;
            if (zzwqVar.zzf() || !((zzwh) zzwqVar.zzc()).zza.equals(zzvVar)) {
                this.zzz = zzvVar;
            } else {
                this.zzz = ((zzwh) zzwqVar.zzc()).zza;
            }
            boolean z10 = this.zzA;
            zzv zzvVar2 = this.zzz;
            this.zzA = z10 & zzas.zzd(zzvVar2.zzo, zzvVar2.zzk);
            this.zzB = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized long zzD(long j10, boolean z10, boolean z11) {
        int i10;
        try {
            int i11 = this.zzp;
            if (i11 != 0) {
                long[] jArr = this.zzn;
                int i12 = this.zzr;
                if (j10 >= jArr[i12]) {
                    if (z11 && (i10 = this.zzs) != i11) {
                        i11 = i10 + 1;
                    }
                    int iZzK = zzK(i12, i11, j10, false);
                    if (iZzK != -1) {
                        return zzL(iZzK);
                    }
                }
            }
            return -1L;
        } finally {
        }
    }

    private final synchronized long zzE() {
        int i10 = this.zzp;
        if (i10 == 0) {
            return -1L;
        }
        return zzL(i10);
    }

    private final void zzF() {
        if (this.zzh != null) {
            this.zzh = null;
            this.zzg = null;
        }
    }

    private final synchronized void zzG(long j10, int i10, long j11, int i11, @Nullable zzael zzaelVar) {
        try {
            int i12 = this.zzp;
            if (i12 > 0) {
                int iZzM = zzM(i12 - 1);
                zzgmd.zza(this.zzk[iZzM] + ((long) this.zzl[iZzM]) <= j11);
            }
            this.zzw = (536870912 & i10) != 0;
            this.zzv = Math.max(this.zzv, j10);
            int iZzM2 = zzM(this.zzp);
            this.zzn[iZzM2] = j10;
            this.zzk[iZzM2] = j11;
            this.zzl[iZzM2] = i11;
            this.zzm[iZzM2] = i10;
            this.zzo[iZzM2] = zzaelVar;
            this.zzj[iZzM2] = 0;
            zzwq zzwqVar = this.zzc;
            if (zzwqVar.zzf() || !((zzwh) zzwqVar.zzc()).zza.equals(this.zzz)) {
                zzv zzvVar = this.zzz;
                if (zzvVar == null) {
                    throw null;
                }
                zzwqVar.zzb(this.zzq + this.zzp, new zzwh(zzvVar, zzry.zzb, null));
            }
            int i13 = this.zzp + 1;
            this.zzp = i13;
            int i14 = this.zzi;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                long[] jArr3 = new long[i15];
                int[] iArr = new int[i15];
                int[] iArr2 = new int[i15];
                zzael[] zzaelVarArr = new zzael[i15];
                int i16 = this.zzr;
                int i17 = i14 - i16;
                System.arraycopy(this.zzk, i16, jArr2, 0, i17);
                System.arraycopy(this.zzn, this.zzr, jArr3, 0, i17);
                System.arraycopy(this.zzm, this.zzr, iArr, 0, i17);
                System.arraycopy(this.zzl, this.zzr, iArr2, 0, i17);
                System.arraycopy(this.zzo, this.zzr, zzaelVarArr, 0, i17);
                System.arraycopy(this.zzj, this.zzr, jArr, 0, i17);
                int i18 = this.zzr;
                System.arraycopy(this.zzk, 0, jArr2, i17, i18);
                System.arraycopy(this.zzn, 0, jArr3, i17, i18);
                System.arraycopy(this.zzm, 0, iArr, i17, i18);
                System.arraycopy(this.zzl, 0, iArr2, i17, i18);
                System.arraycopy(this.zzo, 0, zzaelVarArr, i17, i18);
                System.arraycopy(this.zzj, 0, jArr, i17, i18);
                this.zzk = jArr2;
                this.zzn = jArr3;
                this.zzm = iArr;
                this.zzl = iArr2;
                this.zzo = zzaelVarArr;
                this.zzj = jArr;
                this.zzr = 0;
                this.zzi = i15;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final boolean zzH() {
        return this.zzs != this.zzp;
    }

    private final void zzI(zzv zzvVar, zzkj zzkjVar) {
        zzv zzvVar2 = this.zzg;
        zzq zzqVar = zzvVar2 == null ? null : zzvVar2.zzs;
        this.zzg = zzvVar;
        zzq zzqVar2 = zzvVar.zzs;
        zzrz zzrzVar = this.zzd;
        zzkjVar.zzb = zzvVar.zzb(zzrzVar.zzb(zzvVar));
        zzkjVar.zza = this.zzh;
        if (zzvVar2 == null || !Objects.equals(zzqVar, zzqVar2)) {
            zzrs zzrsVarZza = zzrzVar.zza(this.zze, zzvVar);
            this.zzh = zzrsVarZza;
            zzkjVar.zza = zzrsVarZza;
        }
    }

    private final boolean zzJ(int i10) {
        if (this.zzh != null) {
            return (this.zzm[i10] & 1073741824) != 0 ? false : false;
        }
        return true;
    }

    private final int zzK(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.zzn[i10];
            if (j11 > j10) {
                break;
            }
            if (!z10 || (this.zzm[i10] & 1) != 0) {
                i12 = i13;
                if (j11 == j10) {
                    break;
                }
            }
            i10++;
            if (i10 == this.zzi) {
                i10 = 0;
            }
        }
        return i12;
    }

    @GuardedBy("this")
    private final long zzL(int i10) {
        long j10 = this.zzu;
        long jMax = Long.MIN_VALUE;
        if (i10 != 0) {
            int iZzM = zzM(i10 - 1);
            for (int i11 = 0; i11 < i10; i11++) {
                jMax = Math.max(jMax, this.zzn[iZzM]);
                if ((this.zzm[iZzM] & 1) != 0) {
                    break;
                }
                iZzM--;
                if (iZzM == -1) {
                    iZzM = this.zzi - 1;
                }
            }
        }
        this.zzu = Math.max(j10, jMax);
        this.zzp -= i10;
        int i12 = this.zzq + i10;
        this.zzq = i12;
        int i13 = this.zzr + i10;
        this.zzr = i13;
        int i14 = this.zzi;
        if (i13 >= i14) {
            this.zzr = i13 - i14;
        }
        int i15 = this.zzs - i10;
        this.zzs = i15;
        if (i15 < 0) {
            this.zzs = 0;
        }
        this.zzc.zzd(i12);
        if (this.zzp != 0) {
            return this.zzk[this.zzr];
        }
        int i16 = this.zzr;
        if (i16 == 0) {
            i16 = this.zzi;
        }
        int i17 = i16 - 1;
        return this.zzk[i17] + ((long) this.zzl[i17]);
    }

    private final int zzM(int i10) {
        int i11 = this.zzr + i10;
        int i12 = this.zzi;
        return i11 < i12 ? i11 : i11 - i12;
    }

    @CallSuper
    public final void zza() {
        zzb(true);
        zzF();
    }

    @CallSuper
    public final void zzb(boolean z10) {
        this.zza.zza();
        this.zzp = 0;
        this.zzq = 0;
        this.zzr = 0;
        this.zzs = 0;
        this.zzx = true;
        this.zzt = Long.MIN_VALUE;
        this.zzu = Long.MIN_VALUE;
        this.zzv = Long.MIN_VALUE;
        this.zzw = false;
        this.zzc.zze();
        if (z10) {
            this.zzz = null;
            this.zzy = true;
            this.zzA = true;
        }
    }

    public final void zzc(long j10) {
        this.zzt = j10;
    }

    public final int zzd() {
        return this.zzq + this.zzp;
    }

    @CallSuper
    public final void zze() {
        zzs();
        zzF();
    }

    @CallSuper
    public final void zzf() throws IOException {
        zzrs zzrsVar = this.zzh;
        if (zzrsVar != null) {
            throw zzrsVar.zza();
        }
    }

    public final int zzg() {
        return this.zzq;
    }

    public final int zzh() {
        return this.zzq + this.zzs;
    }

    @Nullable
    public final synchronized zzv zzi() {
        if (this.zzy) {
            return null;
        }
        return this.zzz;
    }

    public final synchronized long zzj() {
        return this.zzv;
    }

    public final synchronized boolean zzk() {
        return this.zzw;
    }

    @CallSuper
    public final synchronized boolean zzl(boolean z10) {
        boolean z11 = true;
        if (zzH()) {
            if (((zzwh) this.zzc.zza(this.zzq + this.zzs)).zza != this.zzg) {
                return true;
            }
            return zzJ(zzM(this.zzs));
        }
        if (!z10 && !this.zzw) {
            zzv zzvVar = this.zzz;
            if (zzvVar == null) {
                z11 = false;
            } else if (zzvVar == this.zzg) {
                return false;
            }
        }
        return z11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r9 != 0) goto L14;
     */
    @androidx.annotation.CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzm(com.google.android.gms.internal.ads.zzkj r9, com.google.android.gms.internal.ads.zzhh r10, int r11, boolean r12) {
        /*
            r8 = this;
            r0 = r11 & 2
            r1 = 1
            if (r0 == 0) goto L7
            r5 = r1
            goto L9
        L7:
            r0 = 0
            r5 = r0
        L9:
            com.google.android.gms.internal.ads.zzwf r0 = r8.zzb
            r2 = r8
            r3 = r9
            r4 = r10
            r6 = r12
            r7 = r0
            int r9 = r2.zzB(r3, r4, r5, r6, r7)
            r12 = -4
            if (r9 != r12) goto L3b
            boolean r9 = r10.zzb()
            if (r9 != 0) goto L2a
            r9 = r11 & 1
            r11 = r11 & 4
            if (r11 != 0) goto L32
            if (r9 == 0) goto L2c
            com.google.android.gms.internal.ads.zzwe r9 = r8.zza
            r9.zzd(r10, r0)
        L2a:
            r9 = r12
            goto L3b
        L2c:
            com.google.android.gms.internal.ads.zzwe r9 = r8.zza
            r9.zzc(r10, r0)
            goto L35
        L32:
            if (r9 == 0) goto L35
            goto L2a
        L35:
            int r9 = r8.zzs
            int r9 = r9 + r1
            r8.zzs = r9
            return r12
        L3b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwj.zzm(com.google.android.gms.internal.ads.zzkj, com.google.android.gms.internal.ads.zzhh, int, boolean):int");
    }

    public final synchronized boolean zzn(int i10) {
        zzA();
        int i11 = this.zzq;
        if (i10 >= i11 && i10 <= this.zzp + i11) {
            this.zzt = Long.MIN_VALUE;
            this.zzs = i10 - i11;
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0019, B:11:0x0023, B:13:0x0028, B:15:0x002e, B:17:0x0036, B:20:0x003d, B:30:0x0057, B:27:0x0049), top: B:37:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0019, B:11:0x0023, B:13:0x0028, B:15:0x002e, B:17:0x0036, B:20:0x003d, B:30:0x0057, B:27:0x0049), top: B:37:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0019, B:11:0x0023, B:13:0x0028, B:15:0x002e, B:17:0x0036, B:20:0x003d, B:30:0x0057, B:27:0x0049), top: B:37:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean zzo(long r11, boolean r13) {
        /*
            r10 = this;
            monitor-enter(r10)
            r10.zzA()     // Catch: java.lang.Throwable -> L40
            int r0 = r10.zzs     // Catch: java.lang.Throwable -> L40
            int r2 = r10.zzM(r0)     // Catch: java.lang.Throwable -> L40
            boolean r1 = r10.zzH()     // Catch: java.lang.Throwable -> L40
            r7 = 0
            if (r1 == 0) goto L60
            long[] r1 = r10.zzn     // Catch: java.lang.Throwable -> L40
            r3 = r1[r2]     // Catch: java.lang.Throwable -> L40
            int r1 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r1 < 0) goto L60
            long r3 = r10.zzv     // Catch: java.lang.Throwable -> L40
            int r1 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            r8 = 1
            if (r1 <= 0) goto L23
            if (r13 == 0) goto L60
            r13 = r8
        L23:
            boolean r1 = r10.zzA     // Catch: java.lang.Throwable -> L40
            r9 = -1
            if (r1 == 0) goto L49
            int r1 = r10.zzp     // Catch: java.lang.Throwable -> L40
            int r1 = r1 - r0
            r0 = r7
        L2c:
            if (r0 >= r1) goto L44
            long[] r3 = r10.zzn     // Catch: java.lang.Throwable -> L40
            r4 = r3[r2]     // Catch: java.lang.Throwable -> L40
            int r3 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r3 >= 0) goto L42
            int r2 = r2 + 1
            int r3 = r10.zzi     // Catch: java.lang.Throwable -> L40
            if (r2 != r3) goto L3d
            r2 = r7
        L3d:
            int r0 = r0 + 1
            goto L2c
        L40:
            r11 = move-exception
            goto L62
        L42:
            r1 = r0
            goto L54
        L44:
            if (r13 == 0) goto L47
            goto L54
        L47:
            r1 = r9
            goto L54
        L49:
            int r13 = r10.zzp     // Catch: java.lang.Throwable -> L40
            int r3 = r13 - r0
            r6 = 1
            r1 = r10
            r4 = r11
            int r1 = r1.zzK(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L40
        L54:
            if (r1 != r9) goto L57
            goto L60
        L57:
            r10.zzt = r11     // Catch: java.lang.Throwable -> L40
            int r11 = r10.zzs     // Catch: java.lang.Throwable -> L40
            int r11 = r11 + r1
            r10.zzs = r11     // Catch: java.lang.Throwable -> L40
            monitor-exit(r10)
            return r8
        L60:
            monitor-exit(r10)
            return r7
        L62:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L40
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwj.zzo(long, boolean):boolean");
    }

    public final synchronized int zzp(long j10, boolean z10) {
        int i10 = this.zzs;
        int iZzM = zzM(i10);
        if (zzH() && j10 >= this.zzn[iZzM]) {
            if (j10 > this.zzv && z10) {
                return this.zzp - i10;
            }
            int iZzK = zzK(iZzM, this.zzp - i10, j10, true);
            if (iZzK == -1) {
                return 0;
            }
            return iZzK;
        }
        return 0;
    }

    public final synchronized void zzq(int i10) {
        boolean z10 = false;
        if (i10 >= 0) {
            try {
                if (this.zzs + i10 <= this.zzp) {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzgmd.zza(z10);
        this.zzs += i10;
    }

    public final void zzr(long j10, boolean z10, boolean z11) {
        this.zza.zze(zzD(j10, false, z11));
    }

    public final void zzs() {
        this.zza.zze(zzE());
    }

    public final void zzt(@Nullable zzwi zzwiVar) {
        this.zzf = zzwiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaem
    public final void zzu(zzv zzvVar) {
        boolean zZzC = zzC(zzvVar);
        zzwi zzwiVar = this.zzf;
        if (zzwiVar == null || !zZzC) {
            return;
        }
        zzwiVar.zzy(zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaem
    public final int zzv(zzj zzjVar, int i10, boolean z10, int i11) throws IOException {
        return this.zza.zzg(zzjVar, i10, z10);
    }

    @Override // com.google.android.gms.internal.ads.zzaem
    public final void zzw(zzeg zzegVar, int i10, int i11) {
        this.zza.zzh(zzegVar, i10);
    }

    @Override // com.google.android.gms.internal.ads.zzaem
    public final void zzx(long j10, int i10, int i11, int i12, @Nullable zzael zzaelVar) {
        if (this.zzx) {
            if ((i10 & 1) == 0) {
                return;
            } else {
                this.zzx = false;
            }
        }
        if (this.zzA) {
            if (j10 < this.zzt) {
                return;
            }
            if ((i10 & 1) == 0) {
                if (!this.zzB) {
                    zzdt.zzc("SampleQueue", "Overriding unexpected non-sync sample for format: ".concat(String.valueOf(this.zzz)));
                    this.zzB = true;
                }
                i10 |= 1;
            }
        }
        int i13 = i10;
        zzG(j10, i13, (this.zza.zzf() - ((long) i11)) - ((long) i12), i11, zzaelVar);
    }
}
