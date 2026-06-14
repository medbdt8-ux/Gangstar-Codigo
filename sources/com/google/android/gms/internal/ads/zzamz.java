package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
public final class zzamz implements zzamq {
    private final zzant zza;
    private String zzb;
    private zzaem zzc;
    private zzamy zzd;
    private boolean zze;
    private long zzl;
    private final boolean[] zzf = new boolean[3];
    private final zzanh zzg = new zzanh(32, 128);
    private final zzanh zzh = new zzanh(33, 128);
    private final zzanh zzi = new zzanh(34, 128);
    private final zzanh zzj = new zzanh(39, 128);
    private final zzanh zzk = new zzanh(40, 128);
    private long zzm = -9223372036854775807L;
    private final zzeg zzn = new zzeg();

    public zzamz(zzant zzantVar, String str) {
        this.zza = zzantVar;
    }

    private final void zzf(long j10, int i10, int i11, long j11) {
        this.zzd.zzb(j10, i10, i11, j11, this.zze);
        if (!this.zze) {
            this.zzg.zzc(i11);
            this.zzh.zzc(i11);
            this.zzi.zzc(i11);
        }
        this.zzj.zzc(i11);
        this.zzk.zzc(i11);
    }

    private final void zzg(byte[] bArr, int i10, int i11) {
        this.zzd.zzc(bArr, i10, i11);
        if (!this.zze) {
            this.zzg.zzd(bArr, i10, i11);
            this.zzh.zzd(bArr, i10, i11);
            this.zzi.zzd(bArr, i10, i11);
        }
        this.zzj.zzd(bArr, i10, i11);
        this.zzk.zzd(bArr, i10, i11);
    }

    private final void zzh(long j10, int i10, int i11, long j11) {
        this.zzd.zzd(j10, i10, this.zze);
        if (!this.zze) {
            zzanh zzanhVar = this.zzg;
            zzanhVar.zze(i11);
            zzanh zzanhVar2 = this.zzh;
            zzanhVar2.zze(i11);
            zzanh zzanhVar3 = this.zzi;
            zzanhVar3.zze(i11);
            if (zzanhVar.zzb() && zzanhVar2.zzb() && zzanhVar3.zzb()) {
                String str = this.zzb;
                int i12 = zzanhVar.zzb;
                byte[] bArr = new byte[zzanhVar2.zzb + i12 + zzanhVar3.zzb];
                System.arraycopy(zzanhVar.zza, 0, bArr, 0, i12);
                System.arraycopy(zzanhVar2.zza, 0, bArr, zzanhVar.zzb, zzanhVar2.zzb);
                System.arraycopy(zzanhVar3.zza, 0, bArr, zzanhVar.zzb + zzanhVar2.zzb, zzanhVar3.zzb);
                String strZzb = null;
                zzfg zzfgVarZzf = zzfm.zzf(zzanhVar2.zza, 3, zzanhVar2.zzb, null);
                zzfb zzfbVar = zzfgVarZzf.zzb;
                if (zzfbVar != null) {
                    int i13 = zzfbVar.zzf;
                    int[] iArr = zzfbVar.zze;
                    int i14 = zzfbVar.zzd;
                    strZzb = zzdd.zzb(zzfbVar.zza, zzfbVar.zzb, zzfbVar.zzc, i14, iArr, i13);
                }
                zzt zztVar = new zzt();
                zztVar.zza(str);
                zztVar.zzl(MimeTypes.VIDEO_MP2T);
                zztVar.zzm("video/hevc");
                zztVar.zzj(strZzb);
                zztVar.zzt(zzfgVarZzf.zze);
                zztVar.zzu(zzfgVarZzf.zzf);
                zztVar.zzv(zzfgVarZzf.zzg);
                zztVar.zzw(zzfgVarZzf.zzh);
                zzh zzhVar = new zzh();
                zzhVar.zza(zzfgVarZzf.zzk);
                zzhVar.zzb(zzfgVarZzf.zzl);
                zzhVar.zzc(zzfgVarZzf.zzm);
                zzhVar.zze(zzfgVarZzf.zzc + 8);
                zzhVar.zzf(zzfgVarZzf.zzd + 8);
                zztVar.zzC(zzhVar.zzg());
                zztVar.zzz(zzfgVarZzf.zzi);
                zztVar.zzo(zzfgVarZzf.zzj);
                zztVar.zzD(zzfgVarZzf.zza + 1);
                zztVar.zzp(Collections.singletonList(bArr));
                zzv zzvVarZzM = zztVar.zzM();
                this.zzc.zzu(zzvVarZzM);
                int i15 = zzvVarZzM.zzq;
                zzgmd.zzh(i15 != -1);
                this.zza.zzb(i15);
                this.zze = true;
            }
        }
        zzanh zzanhVar4 = this.zzj;
        if (zzanhVar4.zze(i11)) {
            int iZza = zzfm.zza(zzanhVar4.zza, zzanhVar4.zzb);
            zzeg zzegVar = this.zzn;
            zzegVar.zzb(zzanhVar4.zza, iZza);
            zzegVar.zzk(5);
            this.zza.zzc(j11, zzegVar);
        }
        zzanh zzanhVar5 = this.zzk;
        if (zzanhVar5.zze(i11)) {
            int iZza2 = zzfm.zza(zzanhVar5.zza, zzanhVar5.zzb);
            zzeg zzegVar2 = this.zzn;
            zzegVar2.zzb(zzanhVar5.zza, iZza2);
            zzegVar2.zzk(5);
            this.zza.zzc(j11, zzegVar2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamq
    public final void zza() {
        this.zzl = 0L;
        this.zzm = -9223372036854775807L;
        zzfm.zzi(this.zzf);
        this.zzg.zza();
        this.zzh.zza();
        this.zzi.zza();
        this.zzj.zza();
        this.zzk.zza();
        this.zza.zze();
        zzamy zzamyVar = this.zzd;
        if (zzamyVar != null) {
            zzamyVar.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamq
    public final void zzb(zzadd zzaddVar, zzaoe zzaoeVar) {
        zzaoeVar.zza();
        this.zzb = zzaoeVar.zzc();
        zzaem zzaemVarZzu = zzaddVar.zzu(zzaoeVar.zzb(), 2);
        this.zzc = zzaemVarZzu;
        this.zzd = new zzamy(zzaemVarZzu);
        this.zza.zza(zzaddVar, zzaoeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzamq
    public final void zzc(long j10, int i10) {
        this.zzm = j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    @Override // com.google.android.gms.internal.ads.zzamq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzd(com.google.android.gms.internal.ads.zzeg r19) {
        /*
            r18 = this;
            r7 = r18
            r8 = 3
            com.google.android.gms.internal.ads.zzaem r0 = r7.zzc
            r0.getClass()
            java.lang.String r0 = com.google.android.gms.internal.ads.zzep.zza
        La:
            int r0 = r19.zzd()
            if (r0 <= 0) goto L7c
            int r0 = r19.zzg()
            int r9 = r19.zze()
            byte[] r10 = r19.zzi()
            long r1 = r7.zzl
            int r3 = r19.zzd()
            long r3 = (long) r3
            long r1 = r1 + r3
            r7.zzl = r1
            com.google.android.gms.internal.ads.zzaem r1 = r7.zzc
            int r2 = r19.zzd()
            r11 = r19
            r1.zzz(r11, r2)
        L31:
            if (r0 >= r9) goto La
            boolean[] r1 = r7.zzf
            int r1 = com.google.android.gms.internal.ads.zzfm.zzh(r10, r0, r9, r1)
            if (r1 == r9) goto L79
            int r2 = r1 + 3
            r2 = r10[r2]
            r2 = r2 & 126(0x7e, float:1.77E-43)
            if (r1 <= 0) goto L4d
            int r3 = r1 + (-1)
            r4 = r10[r3]
            if (r4 != 0) goto L4d
            r1 = 4
            r13 = r1
            r12 = r3
            goto L4f
        L4d:
            r12 = r1
            r13 = r8
        L4f:
            int r1 = r12 - r0
            if (r1 <= 0) goto L56
            r7.zzg(r10, r0, r12)
        L56:
            int r14 = r9 - r12
            long r3 = r7.zzl
            long r5 = (long) r14
            long r15 = r3 - r5
            if (r1 >= 0) goto L62
            int r0 = -r1
        L60:
            r4 = r0
            goto L64
        L62:
            r0 = 0
            goto L60
        L64:
            int r17 = r2 >> 1
            long r5 = r7.zzm
            r0 = r18
            r1 = r15
            r3 = r14
            r0.zzh(r1, r3, r4, r5)
            long r5 = r7.zzm
            r4 = r17
            r0.zzf(r1, r3, r4, r5)
            int r0 = r12 + r13
            goto L31
        L79:
            r7.zzg(r10, r0, r9)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzamz.zzd(com.google.android.gms.internal.ads.zzeg):void");
    }

    @Override // com.google.android.gms.internal.ads.zzamq
    public final void zze(boolean z10) {
        this.zzc.getClass();
        String str = zzep.zza;
        if (z10) {
            this.zza.zzd();
            zzh(this.zzl, 0, 0, this.zzm);
            zzf(this.zzl, 0, 48, this.zzm);
        }
    }
}
