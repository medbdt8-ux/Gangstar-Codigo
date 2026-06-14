package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.media3.extractor.mp4.Atom;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class zzaiz implements zzada {
    public static final /* synthetic */ int zza = 0;
    private int zzA;

    @Nullable
    private zzafz zzB;
    private final zzakg zzb;
    private final int zzc;
    private final zzeg zzd;
    private final zzeg zze;
    private final zzeg zzf;
    private final zzeg zzg;
    private final ArrayDeque zzh;
    private final zzajd zzi;
    private final List zzj;
    private zzgpe zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzo;

    @Nullable
    private zzeg zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private int zzt;
    private boolean zzu;
    private boolean zzv;
    private long zzw;
    private zzadd zzx;
    private zzaiy[] zzy;

    @Nullable
    private long[][] zzz;

    static {
        int i10 = zzaiv.zza;
    }

    @Deprecated
    public zzaiz() {
        this(zzakg.zza, 16);
    }

    static /* synthetic */ long zzg(zzaji zzajiVar, long j10, long j11) {
        int iZzk = zzk(zzajiVar, j10);
        return iZzk == -1 ? j11 : Math.min(zzajiVar.zzc[iZzk], j11);
    }

    private final void zzi() {
        this.zzl = 0;
        this.zzo = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzj(long j10) throws zzat {
        zzap zzapVar;
        List list;
        int i10;
        int i11;
        ArrayDeque arrayDeque;
        zzads zzadsVar;
        zzap zzapVar2;
        zzap zzapVar3;
        ArrayList arrayList;
        int i12;
        int i13 = 0;
        int i14 = 1;
        while (true) {
            ArrayDeque arrayDeque2 = this.zzh;
            if (arrayDeque2.isEmpty() || ((zzeu) arrayDeque2.peek()).zza != j10) {
                break;
            }
            zzeu zzeuVar = (zzeu) arrayDeque2.pop();
            if (zzeuVar.zzd == 1836019574) {
                zzeu zzeuVarZzd = zzeuVar.zzd(Atom.TYPE_meta);
                new ArrayList();
                zzap zzapVarZze = zzeuVarZzd != null ? zzaik.zze(zzeuVarZzd) : null;
                ArrayList arrayList2 = new ArrayList();
                boolean z10 = this.zzA == i14 ? i14 : i13;
                zzads zzadsVar2 = new zzads();
                zzev zzevVarZzc = zzeuVar.zzc(Atom.TYPE_udta);
                if (zzevVarZzc != null) {
                    zzap zzapVarZzc = zzaik.zzc(zzevVarZzc);
                    zzadsVar2.zza(zzapVarZzc);
                    zzapVar = zzapVarZzc;
                } else {
                    zzapVar = null;
                }
                zzev zzevVarZzc2 = zzeuVar.zzc(Atom.TYPE_mvhd);
                zzevVarZzc2.getClass();
                zzao[] zzaoVarArr = new zzao[i14];
                zzaoVarArr[i13] = zzaik.zzd(zzevVarZzc2.zza);
                ArrayList arrayList3 = arrayList2;
                zzap zzapVar4 = new zzap(-9223372036854775807L, zzaoVarArr);
                int i15 = this.zzc;
                zzads zzadsVar3 = zzadsVar2;
                zzap zzapVar5 = zzapVar;
                List listZzb = zzaik.zzb(zzeuVar, zzadsVar2, -9223372036854775807L, null, i14 != (i15 & 1) ? i13 : i14, z10, zzaiw.zza, false);
                String strZza = zzaiu.zza(listZzb);
                long jMax = -9223372036854775807L;
                int i16 = 0;
                int i17 = 0;
                int size = -1;
                while (i16 < listZzb.size()) {
                    zzaji zzajiVar = (zzaji) listZzb.get(i16);
                    if (zzajiVar.zzb == 0) {
                        zzadsVar = zzadsVar3;
                        arrayDeque = arrayDeque2;
                        list = listZzb;
                        i11 = i16;
                        i10 = i17;
                        zzapVar3 = zzapVar5;
                        i12 = i14;
                        arrayList = arrayList3;
                    } else {
                        zzajf zzajfVar = zzajiVar.zza;
                        list = listZzb;
                        zzadd zzaddVar = this.zzx;
                        i10 = i17 + 1;
                        int i18 = zzajfVar.zzb;
                        zzaiy zzaiyVar = new zzaiy(zzajfVar, zzajiVar, zzaddVar.zzu(i17, i18));
                        i11 = i16;
                        long j11 = zzajfVar.zze;
                        if (j11 == -9223372036854775807L) {
                            j11 = zzajiVar.zzh;
                        }
                        arrayDeque = arrayDeque2;
                        zzaem zzaemVar = zzaiyVar.zzc;
                        jMax = Math.max(jMax, j11);
                        zzv zzvVar = zzajfVar.zzg;
                        String str = zzvVar.zzo;
                        int i19 = "audio/true-hd".equals(str) ? zzajiVar.zze * 16 : zzajiVar.zze + 30;
                        zzt zztVarZza = zzvVar.zza();
                        zztVarZza.zzn(i19);
                        if (i18 == 2) {
                            int i20 = zzvVar.zzf;
                            if ((i15 & 8) != 0) {
                                i20 |= size == -1 ? 1 : 2;
                            }
                            zztVarZza.zzg(i20);
                            i18 = 2;
                        }
                        zzait.zzb(i18, zzadsVar3, zztVarZza);
                        zzap zzapVar6 = zzvVar.zzl;
                        List list2 = this.zzj;
                        if (list2.isEmpty()) {
                            zzadsVar = zzadsVar3;
                            zzapVar3 = zzapVar5;
                            zzapVar2 = null;
                        } else {
                            zzadsVar = zzadsVar3;
                            zzapVar2 = new zzap(list2);
                            zzapVar3 = zzapVar5;
                        }
                        zzait.zza(i18, zzapVarZze, zztVarZza, zzapVar6, zzapVar2, zzapVar3, zzapVar4);
                        zztVarZza.zzl(strZza);
                        if (Objects.equals(str, "audio/mpeg")) {
                            zzaiyVar.zzf = zztVarZza.zzM();
                        } else {
                            zzaemVar.zzu(zztVarZza.zzM());
                        }
                        if (i18 == 2 && size == -1) {
                            size = arrayList3.size();
                        }
                        arrayList = arrayList3;
                        arrayList.add(zzaiyVar);
                        i12 = 1;
                    }
                    i16 = i11 + 1;
                    arrayList3 = arrayList;
                    i14 = i12;
                    zzapVar5 = zzapVar3;
                    listZzb = list;
                    i17 = i10;
                    arrayDeque2 = arrayDeque;
                    zzadsVar3 = zzadsVar;
                }
                ArrayDeque arrayDeque3 = arrayDeque2;
                int i21 = -1;
                zzaiy[] zzaiyVarArr = (zzaiy[]) arrayList3.toArray(new zzaiy[0]);
                this.zzy = zzaiyVarArr;
                int length = zzaiyVarArr.length;
                long[][] jArr = new long[length][];
                int[] iArr = new int[length];
                long[] jArr2 = new long[length];
                boolean[] zArr = new boolean[length];
                for (int i22 = 0; i22 < zzaiyVarArr.length; i22++) {
                    jArr[i22] = new long[zzaiyVarArr[i22].zzb.zzb];
                    jArr2[i22] = zzaiyVarArr[i22].zzb.zzf[0];
                }
                int i23 = 0;
                long j12 = 0;
                int i24 = 0;
                while (i24 < zzaiyVarArr.length) {
                    long j13 = Long.MAX_VALUE;
                    int i25 = i21;
                    for (int i26 = i23; i26 < zzaiyVarArr.length; i26++) {
                        if (!zArr[i26]) {
                            long j14 = jArr2[i26];
                            if (j14 <= j13) {
                                i25 = i26;
                                j13 = j14;
                            }
                        }
                    }
                    int i27 = iArr[i25];
                    long[] jArr3 = jArr[i25];
                    jArr3[i27] = j12;
                    zzaji zzajiVar2 = zzaiyVarArr[i25].zzb;
                    zzaiy[] zzaiyVarArr2 = zzaiyVarArr;
                    long j15 = jMax;
                    j12 += (long) zzajiVar2.zzd[i27];
                    int i28 = i27 + 1;
                    iArr[i25] = i28;
                    if (i28 < jArr3.length) {
                        jArr2[i25] = zzajiVar2.zzf[i28];
                    } else {
                        zArr[i25] = true;
                        i24++;
                    }
                    zzaiyVarArr = zzaiyVarArr2;
                    jMax = j15;
                    i21 = -1;
                    i23 = 0;
                }
                i14 = 1;
                this.zzz = jArr;
                this.zzx.zzv();
                this.zzx.zzw(new zzaix(jMax, this.zzy, size));
                arrayDeque3.clear();
                this.zzl = 2;
            } else if (!arrayDeque2.isEmpty()) {
                ((zzeu) arrayDeque2.peek()).zzb(zzeuVar);
            }
            i13 = 0;
        }
        if (this.zzl != 2) {
            zzi();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzk(zzaji zzajiVar, long j10) {
        int iZza = zzajiVar.zza(j10);
        return iZza == -1 ? zzajiVar.zzb(j10) : iZza;
    }

    private static int zzl(int i10) {
        if (i10 != 1751476579) {
            return i10 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final boolean zza(zzadb zzadbVar) throws IOException {
        zzaeh zzaehVarZzb = zzaje.zzb(zzadbVar, (this.zzc & 2) != 0);
        this.zzk = zzaehVarZzb != null ? zzgpe.zzj(zzaehVarZzb) : zzgpe.zzi();
        return zzaehVarZzb == null;
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final /* synthetic */ List zzb() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final void zzc(zzadd zzaddVar) {
        if ((this.zzc & 16) == 0) {
            zzaddVar = new zzakj(zzaddVar, this.zzb);
        }
        this.zzx = zzaddVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01f0, code lost:
    
        if (java.util.Objects.equals(r2.zzo, r7.zzb) != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01f2, code lost:
    
        r2 = r2.zza();
        r4 = r7.zzb;
        r4.getClass();
        r2.zzm(r4);
        r2 = r2.zzM();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0202, code lost:
    
        r5.zzu(r2);
        r3.zzf = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0209, code lost:
    
        if (r6 == null) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x020b, code lost:
    
        r6.zzb(r34);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x020e, code lost:
    
        r2 = r33.zzs;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0210, code lost:
    
        if (r2 >= r10) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0212, code lost:
    
        r2 = r5.zzy(r34, r10 - r2, false);
        r33.zzr += r2;
        r33.zzs += r2;
        r33.zzt -= r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0229, code lost:
    
        r7 = r14.zzf[r9];
        r1 = r14.zzg[r9];
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0233, code lost:
    
        if (r33.zzu != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r35.zza != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0235, code lost:
    
        r1 = r1 | androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0238, code lost:
    
        if (r6 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x023a, code lost:
    
        r6.zzc(r5, r7, r1, r10, 0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x024f, code lost:
    
        if ((r9 + 1) != r14.zzb) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0251, code lost:
    
        r6.zzd(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0256, code lost:
    
        r5.zzx(r7, r1, r10, 0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0265, code lost:
    
        r3.zze++;
        r33.zzq = -1;
        r33.zzr = 0;
        r33.zzs = 0;
        r33.zzt = 0;
        r33.zzu = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0279, code lost:
    
        r35.zza = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x027c, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x027d, code lost:
    
        r5 = r33.zzn - ((long) r33.zzo);
        r9 = r34.zzn() + r5;
        r3 = r33.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        zzi();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x028b, code lost:
    
        if (r3 == null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x028d, code lost:
    
        r34.zzc(r3.zzi(), r33.zzo, (int) r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0299, code lost:
    
        if (r33.zzm != 1718909296) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x029b, code lost:
    
        r33.zzv = true;
        r3.zzh(8);
        r5 = zzl(r3.zzB());
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02a9, code lost:
    
        if (r5 == 0) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02ac, code lost:
    
        r3.zzk(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02b4, code lost:
    
        if (r3.zzd() <= 0) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02b6, code lost:
    
        r5 = zzl(r3.zzB());
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02be, code lost:
    
        if (r5 == 0) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02c1, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02c2, code lost:
    
        r33.zzA = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02c4, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02c6, code lost:
    
        r5 = r33.zzh;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02cc, code lost:
    
        if (r5.isEmpty() != false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02ce, code lost:
    
        ((com.google.android.gms.internal.ads.zzeu) r5.peek()).zza(new com.google.android.gms.internal.ads.zzev(r33.zzm, r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02e1, code lost:
    
        if (r33.zzv != false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r7 = r34.zzn();
        r14 = r33.zzq;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02e8, code lost:
    
        if (r33.zzm != 1835295092) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02ea, code lost:
    
        r33.zzA = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02f2, code lost:
    
        if (r5 >= android.support.v4.media.session.PlaybackStateCompat.ACTION_SET_REPEAT_MODE) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02f4, code lost:
    
        r34.zzf((int) r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02f9, code lost:
    
        r35.zza = r34.zzn() + r5;
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0301, code lost:
    
        zzj(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0304, code lost:
    
        if (r3 == false) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r14 != (-1)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0309, code lost:
    
        if (r33.zzl == 2) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x030b, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        r21 = r6;
        r28 = r21;
        r26 = -1;
        r27 = -1;
        r19 = Long.MAX_VALUE;
        r22 = Long.MAX_VALUE;
        r24 = Long.MAX_VALUE;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        r3 = r33.zzy;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        if (r14 >= r3.length) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
    
        r3 = r3[r14];
        r9 = r3.zze;
        r3 = r3.zzb;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r9 != r3.zzb) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        r29 = r3.zzc[r9];
        r3 = r33.zzz;
        r3.getClass();
        r31 = r3[r14][r9];
        r29 = r29 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        if (r29 < 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (r29 < android.support.v4.media.session.PlaybackStateCompat.ACTION_SET_REPEAT_MODE) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006f, code lost:
    
        r3 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
    
        if (r3 != 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0074, code lost:
    
        if (r28 != 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
    
        r5 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        if (r3 != r5) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
    
        if (r29 >= r24) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        r28 = r3;
        r27 = r14;
        r24 = r29;
        r22 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0089, code lost:
    
        r28 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008d, code lost:
    
        if (r31 >= r19) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008f, code lost:
    
        r21 = r3;
        r26 = r14;
        r19 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0095, code lost:
    
        r14 = r14 + r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0099, code lost:
    
        if (r19 == Long.MAX_VALUE) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009b, code lost:
    
        if (r21 == 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a4, code lost:
    
        if (r22 < (r19 + 10485760)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a6, code lost:
    
        r14 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a9, code lost:
    
        r14 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ab, code lost:
    
        r33.zzq = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ad, code lost:
    
        if (r14 != (-1)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b2, code lost:
    
        r3 = r33.zzy[r14];
        r5 = r3.zzc;
        r9 = r3.zze;
        r14 = r3.zzb;
        r12 = r14.zzc[r9] + r33.zzw;
        r4 = r14.zzd;
        r17 = r4[r9];
        r6 = r3.zzd;
        r7 = (r12 - r7) + ((long) r33.zzr);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d4, code lost:
    
        if (r7 < 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00db, code lost:
    
        if (r7 < android.support.v4.media.session.PlaybackStateCompat.ACTION_SET_REPEAT_MODE) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e1, code lost:
    
        r2 = r3.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e6, code lost:
    
        if (r2.zzh != 1) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e8, code lost:
    
        r7 = r7 + 8;
        r17 = r17 - 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ed, code lost:
    
        r10 = r17;
        r34.zzf((int) r7);
        r7 = r2.zzg;
        r8 = r7.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00fd, code lost:
    
        if (java.util.Objects.equals(r8, "video/avc") != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ff, code lost:
    
        java.util.Objects.equals(r8, "video/hevc");
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0104, code lost:
    
        r33.zzu = true;
        r2 = r2.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0109, code lost:
    
        if (r2 == 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x010b, code lost:
    
        r8 = r33.zze;
        r12 = r8.zzi();
        r12[0] = 0;
        r12[1] = 0;
        r12[2] = 0;
        r13 = 4 - r2;
        r10 = r10 + r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011f, code lost:
    
        if (r33.zzs >= r10) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0121, code lost:
    
        r11 = r33.zzt;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0123, code lost:
    
        if (r11 != 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0127, code lost:
    
        if (r33.zzu != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0129, code lost:
    
        r16 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0135, code lost:
    
        if ((com.google.android.gms.internal.ads.zzfm.zzb(r7) + r2) > (r4[r9] - r33.zzr)) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0137, code lost:
    
        r4 = com.google.android.gms.internal.ads.zzfm.zzb(r7);
        r11 = r2 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013e, code lost:
    
        r11 = r2;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0141, code lost:
    
        r16 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0144, code lost:
    
        r34.zzc(r12, r13, r11);
        r33.zzr += r11;
        r8.zzh(0);
        r15 = r8.zzB();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0154, code lost:
    
        if (r15 < 0) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0156, code lost:
    
        r33.zzt = r15 - r4;
        r15 = r33.zzd;
        r15.zzh(0);
        r5.zzz(r15, 4);
        r33.zzs += 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0167, code lost:
    
        if (r4 <= 0) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0169, code lost:
    
        r5.zzz(r8, r4);
        r33.zzs += r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r7 == r6) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0175, code lost:
    
        if (com.google.android.gms.internal.ads.zzfm.zzc(r12, 4, r4, r7) == false) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0177, code lost:
    
        r33.zzu = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x017a, code lost:
    
        r4 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0184, code lost:
    
        throw com.google.android.gms.internal.ads.zzat.zzb("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0185, code lost:
    
        r16 = r4;
        r11 = r5.zzy(r34, r11, false);
        r33.zzr += r11;
        r33.zzs += r11;
        r33.zzt -= r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a2, code lost:
    
        if (androidx.media3.common.MimeTypes.AUDIO_AC4.equals(r8) == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a6, code lost:
    
        if (r33.zzs != 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r7 == 2) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a8, code lost:
    
        r2 = r33.zzf;
        com.google.android.gms.internal.ads.zzace.zzc(r10, r2);
        r4 = 7;
        r5.zzz(r2, 7);
        r33.zzs += 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b7, code lost:
    
        r4 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01b8, code lost:
    
        r10 = r10 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01bc, code lost:
    
        if (r3.zzf == null) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01c4, code lost:
    
        if (java.util.Objects.equals(r8, "audio/mpeg") == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01c6, code lost:
    
        r2 = r3.zzf;
        r4 = r33.zzf;
        r4.zza(4);
        r34.zzi(r4.zzi(), 0, 4);
        r34.zzl();
        r7 = new com.google.android.gms.internal.ads.zzadw();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e6, code lost:
    
        if (r7.zza(r4.zzB()) == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r33.zzi.zzb(r34, r35, r33.zzj);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzada
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzd(com.google.android.gms.internal.ads.zzadb r34, com.google.android.gms.internal.ads.zzaea r35) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaiz.zzd(com.google.android.gms.internal.ads.zzadb, com.google.android.gms.internal.ads.zzaea):int");
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final void zze(long j10, long j11) {
        this.zzh.clear();
        this.zzo = 0;
        this.zzq = -1;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = 0;
        this.zzu = false;
        if (j10 == 0) {
            if (this.zzl != 3) {
                zzi();
                return;
            } else {
                this.zzi.zza();
                this.zzj.clear();
                return;
            }
        }
        for (zzaiy zzaiyVar : this.zzy) {
            zzaji zzajiVar = zzaiyVar.zzb;
            int iZza = zzajiVar.zza(j11);
            if (iZza == -1) {
                iZza = zzajiVar.zzb(j11);
            }
            zzaiyVar.zze = iZza;
            zzaen zzaenVar = zzaiyVar.zzd;
            if (zzaenVar != null) {
                zzaenVar.zza();
            }
        }
    }

    public zzaiz(zzakg zzakgVar, int i10) {
        this.zzb = zzakgVar;
        this.zzc = i10;
        this.zzk = zzgpe.zzi();
        this.zzl = (i10 & 4) != 0 ? 3 : 0;
        this.zzi = new zzajd();
        this.zzj = new ArrayList();
        this.zzg = new zzeg(16);
        this.zzh = new ArrayDeque();
        this.zzd = new zzeg(zzfm.zza);
        this.zze = new zzeg(6);
        this.zzf = new zzeg();
        this.zzq = -1;
        this.zzx = zzadd.zza;
        this.zzy = new zzaiy[0];
    }
}
