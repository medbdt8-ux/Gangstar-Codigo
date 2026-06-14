package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzair implements zzada {
    private static final byte[] zza;
    private static final zzv zzb;
    private long zzA;
    private long zzB;

    @Nullable
    private zzaiq zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private boolean zzG;
    private boolean zzH;
    private zzadd zzI;
    private zzaem[] zzJ;
    private zzaem[] zzK;
    private boolean zzL;
    private long zzM;
    private final zzakg zzc;
    private final int zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzeg zzg;
    private final zzeg zzh;
    private final zzeg zzi;
    private final byte[] zzj;
    private final zzeg zzk;
    private final zzagc zzl;
    private final zzeg zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private final zzfq zzp;
    private final zzacp zzq;
    private zzgpe zzr;
    private int zzs;
    private int zzt;
    private long zzu;
    private int zzv;

    @Nullable
    private zzeg zzw;
    private long zzx;
    private int zzy;
    private long zzz;

    static {
        int i10 = zzain.zza;
        zza = new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
        zzt zztVar = new zzt();
        zztVar.zzm("application/x-emsg");
        zzb = zztVar.zzM();
    }

    @Deprecated
    public zzair() {
        this(zzakg.zza, 32, null, null, zzgpe.zzi(), null);
    }

    private final void zzh() {
        this.zzs = 0;
        this.zzv = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        r7 = zzm(r9.zzb);
        r8 = r9.zzd(androidx.media3.extractor.mp4.Atom.TYPE_mvex);
        r8.getClass();
        r15 = new android.util.SparseArray();
        r8 = r8.zzb;
        r10 = r8.size();
        r14 = r2;
        r16 = -9223372036854775807L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004b, code lost:
    
        if (r14 >= r10) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        r1 = (com.google.android.gms.internal.ads.zzev) r8.get(r14);
        r5 = r1.zzd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
    
        if (r5 != 1953654136) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        r1 = r1.zza;
        r1.zzh(r11);
        r1 = android.util.Pair.create(java.lang.Integer.valueOf(r1.zzB()), new com.google.android.gms.internal.ads.zzail(r1.zzB() - 1, r1.zzB(), r1.zzB(), r1.zzB()));
        r15.put(((java.lang.Integer) r1.first).intValue(), (com.google.android.gms.internal.ads.zzail) r1.second);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0097, code lost:
    
        if (r5 != 1835362404) goto L357;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0099, code lost:
    
        r1 = r1.zza;
        r1.zzh(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a6, code lost:
    
        if (com.google.android.gms.internal.ads.zzaik.zza(r1.zzB()) != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a8, code lost:
    
        r4 = r1.zzz();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ac, code lost:
    
        r16 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00af, code lost:
    
        r4 = r1.zzJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b4, code lost:
    
        r14 = r14 + r6;
        r11 = 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b8, code lost:
    
        r1 = r9.zzd(androidx.media3.extractor.mp4.Atom.TYPE_meta);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00bf, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c1, code lost:
    
        r1 = com.google.android.gms.internal.ads.zzaik.zze(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c6, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c7, code lost:
    
        r4 = new com.google.android.gms.internal.ads.zzads();
        r5 = r9.zzc(androidx.media3.extractor.mp4.Atom.TYPE_udta);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d3, code lost:
    
        if (r5 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d5, code lost:
    
        r14 = com.google.android.gms.internal.ads.zzaik.zzc(r5);
        r4.zza(r14);
        r5 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x07e1, code lost:
    
        zzh();
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x07e4, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00de, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00df, code lost:
    
        r10 = r9.zzc(androidx.media3.extractor.mp4.Atom.TYPE_mvhd);
        r10.getClass();
        r11 = new com.google.android.gms.internal.ads.zzao[r6];
        r11[r2] = com.google.android.gms.internal.ads.zzaik.zzd(r10.zza);
        r8 = new com.google.android.gms.internal.ads.zzap(-9223372036854775807L, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0102, code lost:
    
        if ((r0.zzd & 16) == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0104, code lost:
    
        r14 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0106, code lost:
    
        r14 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0107, code lost:
    
        r7 = r15;
        r9 = com.google.android.gms.internal.ads.zzaik.zzb(r9, r4, r16, r7, r14, false, new com.google.android.gms.internal.ads.zzaim(r0), false);
        r10 = r9.size();
        r11 = r0.zzf;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0129, code lost:
    
        if (r11.size() != 0) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x012b, code lost:
    
        r12 = com.google.android.gms.internal.ads.zzaiu.zza(r9);
        r13 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0130, code lost:
    
        if (r13 >= r10) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0132, code lost:
    
        r14 = (com.google.android.gms.internal.ads.zzaji) r9.get(r13);
        r15 = r14.zza;
        r2 = r0.zzI;
        r3 = r15.zzb;
        r2 = r2.zzu(r13, r3);
        r18 = r7;
        r6 = r15.zze;
        r20 = r9;
        r9 = r15.zzg;
        r21 = r10;
        r10 = r9.zza();
        r10.zzl(r12);
        com.google.android.gms.internal.ads.zzait.zzb(r3, r4, r10);
        com.google.android.gms.internal.ads.zzait.zza(r3, r1, r10, r9.zzl, r5, r8);
        r3 = r15.zza;
        r11.put(r3, new com.google.android.gms.internal.ads.zzaiq(r2, r14, zzn(r18, r3), r10.zzM()));
        r0.zzA = java.lang.Math.max(r0.zzA, r6);
        r13 = r13 + 1;
        r7 = r18;
        r9 = r20;
        r10 = r21;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x018b, code lost:
    
        r0.zzI.zzv();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x019d, code lost:
    
        if (r11.size() != r10) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x019f, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01a1, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01a2, code lost:
    
        com.google.android.gms.internal.ads.zzgmd.zzh(r1);
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01a6, code lost:
    
        if (r1 >= r10) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01a8, code lost:
    
        r4 = (com.google.android.gms.internal.ads.zzaji) r9.get(r1);
        r5 = r4.zza.zza;
        ((com.google.android.gms.internal.ads.zzaiq) r11.get(r5)).zza(r4, zzn(r7, r5));
        r1 = r1 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x025b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzi(long r57) throws com.google.android.gms.internal.ads.zzat {
        /*
            Method dump skipped, instruction units count: 2021
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzair.zzi(long):void");
    }

    private static int zzj(int i10) throws zzat {
        if (i10 >= 0) {
            return i10;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 27);
        sb2.append("Unexpected negative value: ");
        sb2.append(i10);
        throw zzat.zzb(sb2.toString(), null);
    }

    private static void zzk(zzeg zzegVar, int i10, zzajh zzajhVar) throws zzat {
        zzegVar.zzh(i10 + 8);
        int iZzB = zzegVar.zzB();
        int i11 = zzaik.zza;
        if ((iZzB & 1) != 0) {
            throw zzat.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iZzB & 2) != 0;
        int iZzH = zzegVar.zzH();
        if (iZzH == 0) {
            Arrays.fill(zzajhVar.zzl, 0, zzajhVar.zze, false);
            return;
        }
        int i12 = zzajhVar.zze;
        if (iZzH != i12) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(iZzH).length() + 58 + String.valueOf(i12).length());
            sb2.append("Senc sample count ");
            sb2.append(iZzH);
            sb2.append(" is different from fragment sample count");
            sb2.append(i12);
            throw zzat.zzb(sb2.toString(), null);
        }
        Arrays.fill(zzajhVar.zzl, 0, iZzH, z10);
        zzajhVar.zza(zzegVar.zzd());
        zzeg zzegVar2 = zzajhVar.zzn;
        zzegVar.zzm(zzegVar2.zzi(), 0, zzegVar2.zze());
        zzegVar2.zzh(0);
        zzajhVar.zzo = false;
    }

    private static Pair zzl(zzeg zzegVar, long j10) throws zzat {
        long jZzJ;
        long jZzJ2;
        zzegVar.zzh(8);
        int iZza = zzaik.zza(zzegVar.zzB());
        zzegVar.zzk(4);
        long jZzz = zzegVar.zzz();
        if (iZza == 0) {
            jZzJ = zzegVar.zzz();
            jZzJ2 = zzegVar.zzz();
        } else {
            jZzJ = zzegVar.zzJ();
            jZzJ2 = zzegVar.zzJ();
        }
        long j11 = jZzJ;
        long j12 = j10 + jZzJ2;
        long jZzt = zzep.zzt(j11, 1000000L, jZzz, RoundingMode.DOWN);
        zzegVar.zzk(2);
        int iZzt = zzegVar.zzt();
        int[] iArr = new int[iZzt];
        long[] jArr = new long[iZzt];
        long[] jArr2 = new long[iZzt];
        long[] jArr3 = new long[iZzt];
        long j13 = jZzt;
        int i10 = 0;
        long j14 = j11;
        while (i10 < iZzt) {
            int iZzB = zzegVar.zzB();
            if ((Integer.MIN_VALUE & iZzB) != 0) {
                throw zzat.zzb("Unhandled indirect reference", null);
            }
            long jZzz2 = zzegVar.zzz();
            iArr[i10] = iZzB & Integer.MAX_VALUE;
            jArr[i10] = j12;
            jArr3[i10] = j13;
            long j15 = j14 + jZzz2;
            long[] jArr4 = jArr3;
            long[] jArr5 = jArr2;
            int i11 = iZzt;
            int[] iArr2 = iArr;
            long jZzt2 = zzep.zzt(j15, 1000000L, jZzz, RoundingMode.DOWN);
            jArr5[i10] = jZzt2 - jArr4[i10];
            zzegVar.zzk(4);
            j12 += (long) iArr2[i10];
            i10++;
            iArr = iArr2;
            jArr2 = jArr5;
            jArr = jArr;
            iZzt = i11;
            jArr3 = jArr4;
            j14 = j15;
            j13 = jZzt2;
        }
        return Pair.create(Long.valueOf(jZzt), new zzaco(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015d  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.android.gms.internal.ads.zzq zzm(java.util.List r18) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzair.zzm(java.util.List):com.google.android.gms.internal.ads.zzq");
    }

    private static final zzail zzn(SparseArray sparseArray, int i10) {
        if (sparseArray.size() == 1) {
            return (zzail) sparseArray.valueAt(0);
        }
        zzail zzailVar = (zzail) sparseArray.get(i10);
        zzailVar.getClass();
        return zzailVar;
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final boolean zza(zzadb zzadbVar) throws IOException {
        zzaeh zzaehVarZza = zzaje.zza(zzadbVar);
        this.zzr = zzaehVarZza != null ? zzgpe.zzj(zzaehVarZza) : zzgpe.zzi();
        return zzaehVarZza == null;
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final /* synthetic */ List zzb() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final void zzc(zzadd zzaddVar) {
        int i10;
        int i11 = this.zzd;
        if ((i11 & 32) == 0) {
            zzaddVar = new zzakj(zzaddVar, this.zzc);
        }
        this.zzI = zzaddVar;
        zzh();
        zzaem[] zzaemVarArr = new zzaem[2];
        this.zzJ = zzaemVarArr;
        int i12 = 100;
        int i13 = 0;
        if ((i11 & 4) != 0) {
            zzaemVarArr[0] = this.zzI.zzu(100, 5);
            i10 = 1;
            i12 = 101;
        } else {
            i10 = 0;
        }
        zzaem[] zzaemVarArr2 = (zzaem[]) zzep.zzb(this.zzJ, i10);
        this.zzJ = zzaemVarArr2;
        for (zzaem zzaemVar : zzaemVarArr2) {
            zzaemVar.zzu(zzb);
        }
        List list = this.zze;
        this.zzK = new zzaem[list.size()];
        while (i13 < this.zzK.length) {
            zzaem zzaemVarZzu = this.zzI.zzu(i12, 3);
            zzaemVarZzu.zzu((zzv) list.get(i13));
            this.zzK[i13] = zzaemVarZzu;
            i13++;
            i12++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01f5, code lost:
    
        if (com.google.android.gms.internal.ads.zzas.zze(r14.zzk, "video/hevc") == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f8, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0200, code lost:
    
        if (((r19 & 126) >> 1) != 39) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0202, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0204, code lost:
    
        r21 = r8;
        r38 = r10;
        r8 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x020a, code lost:
    
        r36.zzH = r4;
        r9.zzz(r15, r2);
        r36.zzE += r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0214, code lost:
    
        if (r2 <= 0) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0218, code lost:
    
        if (r36.zzG != false) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0221, code lost:
    
        if (com.google.android.gms.internal.ads.zzfm.zzc(r7, 4, r2, r3.zzg) == false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0223, code lost:
    
        r36.zzG = true;
        r10 = r38;
        r2 = r8;
        r8 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x022e, code lost:
    
        r10 = r38;
        r2 = r8;
        r8 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x023d, code lost:
    
        throw com.google.android.gms.internal.ads.zzat.zzb("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x023e, code lost:
    
        r21 = r8;
        r38 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0245, code lost:
    
        if (r36.zzH == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0247, code lost:
    
        r2 = r36.zzi;
        r2.zza(r4);
        r37.zzc(r2.zzi(), 0, r36.zzF);
        r9.zzz(r2, r36.zzF);
        r4 = r36.zzF;
        r8 = com.google.android.gms.internal.ads.zzfm.zza(r2.zzi(), r2.zze());
        r2.zzh(0);
        r2.zzf(r8);
        r8 = r3.zzg.zzq;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0274, code lost:
    
        if (r8 != (-1)) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0276, code lost:
    
        r8 = r36.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x027c, code lost:
    
        if (r8.zzb() == 0) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x027e, code lost:
    
        r8.zza(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0282, code lost:
    
        r10 = r36.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0288, code lost:
    
        if (r10.zzb() == r8) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x028a, code lost:
    
        r10.zza(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x028d, code lost:
    
        r8 = r36.zzp;
        r8.zzc(r11, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0298, code lost:
    
        if ((r5.zzg() & 4) == 0) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x029a, code lost:
    
        r8.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x029e, code lost:
    
        r4 = r9.zzy(r37, r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02a4, code lost:
    
        r36.zzE += r4;
        r36.zzF -= r4;
        r10 = r38;
        r8 = r21;
        r2 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02b5, code lost:
    
        r1 = r5.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02bb, code lost:
    
        if (r36.zzG != false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02bd, code lost:
    
        r1 = r1 | androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02c0, code lost:
    
        r23 = r1;
        r1 = r5.zzj();
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02c6, code lost:
    
        if (r1 == null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02c8, code lost:
    
        r26 = r1.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02cd, code lost:
    
        r26 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02cf, code lost:
    
        r9.zzx(r11, r23, r36.zzD, 0, r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02dc, code lost:
    
        r1 = r36.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02e2, code lost:
    
        if (r1.isEmpty() != false) goto L401;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02e4, code lost:
    
        r1 = (com.google.android.gms.internal.ads.zzaip) r1.removeFirst();
        r2 = r36.zzy;
        r3 = r1.zzc;
        r36.zzy = r2 - r3;
        r6 = r1.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02f5, code lost:
    
        if (r1.zzb == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02f7, code lost:
    
        r6 = r6 + r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02f8, code lost:
    
        r1 = r36.zzJ;
        r2 = r1.length;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02fc, code lost:
    
        if (r4 >= r2) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02fe, code lost:
    
        r1[r4].zzx(r6, 1, r3, r36.zzy, null);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0316, code lost:
    
        if (r5.zzh() != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0318, code lost:
    
        r36.zzC = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x031b, code lost:
    
        r1 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x031c, code lost:
    
        r36.zzs = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x031f, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x05d3, code lost:
    
        throw com.google.android.gms.internal.ads.zzat.zzc("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0094, code lost:
    
        r8 = "video/avc";
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009a, code lost:
    
        if (r36.zzs != 3) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009c, code lost:
    
        r36.zzD = r5.zzf();
        r3 = r5.zzd.zza.zzg.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ae, code lost:
    
        if (java.util.Objects.equals(r3, "video/avc") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b0, code lost:
    
        java.util.Objects.equals(r3, "video/hevc");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b3, code lost:
    
        r36.zzG = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b9, code lost:
    
        if (r5.zzf >= r5.zzi) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00bb, code lost:
    
        r37.zzf(r36.zzD);
        r1 = r5.zzj();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c4, code lost:
    
        if (r1 != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c7, code lost:
    
        r3 = r5.zzb;
        r4 = r3.zzn;
        r1 = r1.zzd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cd, code lost:
    
        if (r1 == 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cf, code lost:
    
        r4.zzk(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d8, code lost:
    
        if (r3.zzb(r5.zzf) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00da, code lost:
    
        r4.zzk(r4.zzt() * r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e6, code lost:
    
        if (r5.zzh() != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e8, code lost:
    
        r36.zzC = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ea, code lost:
    
        r1 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f3, code lost:
    
        if (r5.zzd.zza.zzh != r4) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f5, code lost:
    
        r36.zzD -= 8;
        r37.zzf(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010c, code lost:
    
        if (androidx.media3.common.MimeTypes.AUDIO_AC4.equals(r5.zzd.zza.zzg.zzo) == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x010e, code lost:
    
        r36.zzE = r5.zzi(r36.zzD, 7);
        r3 = r36.zzD;
        r11 = r36.zzk;
        com.google.android.gms.internal.ads.zzace.zzc(r3, r11);
        r5.zza.zzz(r11, 7);
        r3 = r36.zzE + 7;
        r36.zzE = r3;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x012a, code lost:
    
        r9 = 0;
        r3 = r5.zzi(r36.zzD, 0);
        r36.zzE = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0133, code lost:
    
        r36.zzD += r3;
        r36.zzs = 4;
        r36.zzF = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013d, code lost:
    
        r3 = r5.zzd.zza;
        r9 = r5.zza;
        r11 = r5.zzd();
        r13 = r3.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0149, code lost:
    
        if (r13 != 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x014b, code lost:
    
        r2 = r36.zzE;
        r3 = r36.zzD;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014f, code lost:
    
        if (r2 >= r3) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0151, code lost:
    
        r36.zzE += r9.zzy(r37, r3 - r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015d, code lost:
    
        r15 = r36.zzh;
        r7 = r15.zzi();
        r7[0] = 0;
        r7[r4 ? 1 : 0] = 0;
        r7[2] = 0;
        r10 = 4 - r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0173, code lost:
    
        if (r36.zzE >= r36.zzD) goto L405;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0175, code lost:
    
        r4 = r36.zzF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0177, code lost:
    
        if (r4 != 0) goto L406;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x017c, code lost:
    
        if (r36.zzK.length > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0180, code lost:
    
        if (r36.zzG != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0183, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0185, code lost:
    
        r4 = com.google.android.gms.internal.ads.zzfm.zzb(r3.zzg);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0194, code lost:
    
        if ((r13 + r4) <= (r36.zzD - r36.zzE)) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0197, code lost:
    
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0199, code lost:
    
        r37.zzc(r7, r10, r13 + r2);
        r15.zzh(0);
        r14 = r15.zzB();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a6, code lost:
    
        if (r14 < 0) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a8, code lost:
    
        r36.zzF = r14 - r2;
        r14 = r36.zzg;
        r14.zzh(0);
        r9.zzz(r14, 4);
        r36.zzE += 4;
        r36.zzD += r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01c1, code lost:
    
        if (r36.zzK.length <= 0) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01c3, code lost:
    
        if (r2 <= 0) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01c5, code lost:
    
        r14 = r3.zzg;
        r19 = r7[4];
        r4 = com.google.android.gms.internal.ads.zzfm.zza;
        r4 = r14.zzo;
        r38 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d3, code lost:
    
        if (java.util.Objects.equals(r4, r8) != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01db, code lost:
    
        if (com.google.android.gms.internal.ads.zzas.zze(r14.zzk, r8) == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01de, code lost:
    
        r21 = r8;
        r8 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01e2, code lost:
    
        r21 = r8;
        r8 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e7, code lost:
    
        if ((r19 & 31) == 6) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ed, code lost:
    
        if (java.util.Objects.equals(r4, "video/hevc") != false) goto L104;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzada
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzd(com.google.android.gms.internal.ads.zzadb r37, com.google.android.gms.internal.ads.zzaea r38) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2007
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzair.zzd(com.google.android.gms.internal.ads.zzadb, com.google.android.gms.internal.ads.zzaea):int");
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final void zze(long j10, long j11) {
        SparseArray sparseArray = this.zzf;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((zzaiq) sparseArray.valueAt(i10)).zzc();
        }
        this.zzo.clear();
        this.zzy = 0;
        this.zzp.zzd();
        this.zzz = j11;
        this.zzn.clear();
        zzh();
    }

    final /* synthetic */ void zzg(long j10, zzeg zzegVar) {
        zzacn.zza(j10, zzegVar, this.zzK);
    }

    public zzair(zzakg zzakgVar, int i10, @Nullable zzem zzemVar, @Nullable zzajf zzajfVar, List list, @Nullable zzaem zzaemVar) {
        this.zzc = zzakgVar;
        this.zzd = i10;
        this.zze = Collections.unmodifiableList(list);
        this.zzl = new zzagc();
        this.zzm = new zzeg(16);
        this.zzg = new zzeg(zzfm.zza);
        this.zzh = new zzeg(6);
        this.zzi = new zzeg();
        byte[] bArr = new byte[16];
        this.zzj = bArr;
        this.zzk = new zzeg(bArr);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzr = zzgpe.zzi();
        this.zzA = -9223372036854775807L;
        this.zzz = -9223372036854775807L;
        this.zzB = -9223372036854775807L;
        this.zzI = zzadd.zza;
        this.zzJ = new zzaem[0];
        this.zzK = new zzaem[0];
        this.zzp = new zzfq(new zzfp() { // from class: com.google.android.gms.internal.ads.zzaio
            @Override // com.google.android.gms.internal.ads.zzfp
            public final /* synthetic */ void zza(long j10, zzeg zzegVar) {
                this.zza.zzg(j10, zzegVar);
            }
        });
        this.zzq = new zzacp();
        this.zzM = -1L;
    }
}
